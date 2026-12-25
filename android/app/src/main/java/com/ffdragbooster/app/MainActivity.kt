package com.ffdragbooster.app

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import rikka.shizuku.Shizuku
import java.io.BufferedReader
import java.io.InputStreamReader

private val BG = Color(0xFF080D09)
private val PANEL = Color(0xFF141D17)
private val NEON = Color(0xFF91FF65)
private val MUTED = Color(0xFFAAB9AD)

class MainActivity : ComponentActivity() {
    private val permissionRequestCode = 7301
    private var status by mutableStateOf("Ready. Start Shizuku to enable local tuning.")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Screen(
                device = "${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL} • Android ${android.os.Build.VERSION.RELEASE}",
                status = status,
                onConnect = ::connectShizuku,
                onDeveloperOptions = ::openDeveloperOptions,
                onWifiSettings = ::openWifiSettings,
                onOpenShizuku = ::openShizuku,
                onApply = { preset -> runWorker { applyPreset(preset) } },
                onRestore = { runWorker { restoreSettings() } }
            )
        }
    }

    private fun runWorker(action: () -> String) {
        Thread {
            val result = try { action() } catch (e: Exception) {
                "Operation failed: ${e.message ?: "unknown error"}"
            }
            runOnUiThread { status = result }
        }.start()
    }

    private fun openDeveloperOptions() {
        try {
            startActivity(Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS))
            status = "Developer Options opened. Enable Wireless debugging manually if your Android version supports it."
        } catch (_: Exception) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
            status = "Settings opened. Find Developer Options manually."
        }
    }

    private fun openWifiSettings() {
        try {
            startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
            status = "Wi-Fi settings opened. Keep this device and pairing device on the same trusted network."
        } catch (_: Exception) {
            status = "Could not open Wi-Fi settings on this device. Open Settings manually."
        }
    }

    private fun openShizuku() {
        val launch = packageManager.getLaunchIntentForPackage("moe.shizuku.privileged.api")
        if (launch != null) {
            startActivity(launch)
            status = "Shizuku opened. Use its Pairing instructions for Wireless debugging, then start the service."
        } else {
            status = "Shizuku app not found. Install the official Shizuku app, then return here."
        }
    }

    private fun connectShizuku() {
        try {
            if (!Shizuku.pingBinder()) {
                status = "Shizuku service not running. Start it from the Shizuku app using Wireless Debugging."
                return
            }
            if (Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
                status = "Shizuku permission is already granted."
            } else {
                Shizuku.requestPermission(permissionRequestCode)
                status = "Approve the permission request shown by Shizuku."
            }
        } catch (e: Exception) {
            status = "Shizuku unavailable: ${e.message ?: "check setup"}"
        }
    }

    // This function receives only fixed commands authored in this app.
    private fun shell(command: String): String {
        if (!Shizuku.pingBinder() ||
            Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            return "Shizuku permission not granted."
        }
        val process = Shizuku.newProcess(arrayOf("sh", "-c", command), null, null)
        val stdout = BufferedReader(InputStreamReader(process.inputStream)).readText()
        val stderr = BufferedReader(InputStreamReader(process.errorStream)).readText()
        val exit = process.waitFor()
        return listOf(stdout.trim(), stderr.trim(), "exit=$exit")
            .filter { it.isNotBlank() }.joinToString("\n")
    }

    private fun applyPreset(preset: String): String {
        if (!Shizuku.pingBinder() ||
            Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            return "Connect Shizuku and approve its permission first."
        }

        val packages = listOf("com.dts.freefireth", "com.dts.freefiremax")
        val installed = packages.filter { pkg ->
            try { packageManager.getPackageInfo(pkg, 0); true }
            catch (_: PackageManager.NameNotFoundException) { false }
        }

        val backup = getSharedPreferences("settings_backup", MODE_PRIVATE)
        if (!backup.getBoolean("saved", false)) {
            val values = linkedMapOf(
                "window_animation_scale" to shell("settings get global window_animation_scale").substringBefore("\n"),
                "transition_animation_scale" to shell("settings get global transition_animation_scale").substringBefore("\n"),
                "animator_duration_scale" to shell("settings get global animator_duration_scale").substringBefore("\n"),
                "peak_refresh_rate" to shell("settings get system peak_refresh_rate").substringBefore("\n"),
                "min_refresh_rate" to shell("settings get system min_refresh_rate").substringBefore("\n"),
                "low_power" to shell("settings get global low_power").substringBefore("\n")
            )
            val editor = backup.edit()
            values.forEach { (key, value) -> editor.putString(key, value) }
            editor.putBoolean("saved", true).apply()
        }

        val commands = mutableListOf(
            "settings put global window_animation_scale 0",
            "settings put global transition_animation_scale 0",
            "settings put global animator_duration_scale 0",
            "settings put global low_power 0"
        )
        installed.forEach { pkg -> commands += "cmd game mode performance $pkg" }

        val log = commands.joinToString("\n\n") { cmd -> "$ $cmd\n${shell(cmd)}" }
        val description = when (preset) {
            "Balanced" -> "Balanced profile applied: conservative Android UI tuning."
            "Extreme" -> "Extreme profile requested. No overclocking or forced minimum refresh rate is used."
            else -> "Performance profile requested using supported Android commands."
        }
        return "$description\nDetected Free Fire packages: ${installed.ifEmpty { listOf("not detected") }.joinToString()}\n\n$log\n\nNote: OEM firmware may ignore or restrict some commands."
    }

    private fun restoreSettings(): String {
        if (!Shizuku.pingBinder() ||
            Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            return "Connect Shizuku and approve its permission first."
        }
        val prefs = getSharedPreferences("settings_backup", MODE_PRIVATE)
        if (!prefs.getBoolean("saved", false)) return "No backup found; nothing to restore."

        val commands = listOf(
            Triple("window_animation_scale", "global", prefs.getString("window_animation_scale", null)),
            Triple("transition_animation_scale", "global", prefs.getString("transition_animation_scale", null)),
            Triple("animator_duration_scale", "global", prefs.getString("animator_duration_scale", null)),
            Triple("peak_refresh_rate", "system", prefs.getString("peak_refresh_rate", null)),
            Triple("min_refresh_rate", "system", prefs.getString("min_refresh_rate", null)),
            Triple("low_power", "global", prefs.getString("low_power", null))
        )
        val results = commands.map { (key, namespace, value) ->
            val command = if (value.isNullOrBlank() || value == "null" || value.startsWith("exit=")) {
                "settings delete $namespace $key"
            } else {
                "settings put $namespace $key $value"
            }
            "$key: ${shell(command)}"
        }
        prefs.edit().clear().apply()
        return "Restore commands sent. Check device behavior after restoration.\n\n" + results.joinToString("\n")
    }

    @Composable
    private fun Screen(
        device: String,
        status: String,
        onConnect: () -> Unit,
        onDeveloperOptions: () -> Unit,
        onWifiSettings: () -> Unit,
        onOpenShizuku: () -> Unit,
        onApply: (String) -> Unit,
        onRestore: () -> Unit
    ) {
        var selected by remember { mutableStateOf("Performance") }
        MaterialTheme(colorScheme = darkColorScheme(
            primary = NEON, background = BG, surface = PANEL,
            onPrimary = BG, onBackground = Color.White, onSurface = Color.White
        )) {
            Column(
                Modifier.fillMaxSize().background(BG).verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("FF DRAG", color = NEON, fontSize = 29.sp, fontWeight = FontWeight.Black)
                        Text("BOOSTER", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Black)
                        Text("UNIVERSAL ANDROID PERFORMANCE", color = MUTED, fontSize = 10.sp)
                    }
                    Icon(Icons.Default.Bolt, null, tint = NEON, modifier = Modifier.size(48.dp))
                }
                Card(colors = CardDefaults.cardColors(containerColor = PANEL), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("DEVICE DETECTED", color = NEON, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text(device, fontWeight = FontWeight.SemiBold)
                        Text("Android 8+ • OEM support varies", color = MUTED, fontSize = 12.sp)
                    }
                }
                Text("SELECT PROFILE", color = NEON, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                listOf(
                    "Balanced" to "For entry-level devices",
                    "Performance" to "Recommended starting point",
                    "Extreme" to "Same safe commands; no overclocking"
                ).forEach { (name, description) ->
                    Card(
                        onClick = { selected = name },
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected == name) Color(0xFF203B28) else PANEL
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(name, fontWeight = FontWeight.Bold)
                                Text(description, color = MUTED, fontSize = 12.sp)
                            }
                            RadioButton(selected == name, onClick = { selected = name })
                        }
                    }
                }
                Text("WIRELESS DEBUGGING SETUP", color = NEON, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                OutlinedButton(onClick = onDeveloperOptions, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Settings, null)
                    Spacer(Modifier.width(8.dp))
                    Text("OPEN DEVELOPER OPTIONS")
                }
                OutlinedButton(onClick = onWifiSettings, modifier = Modifier.fillMaxWidth()) {
                    Spacer(Modifier.width(8.dp))
                    Text("OPEN WI-FI SETTINGS")
                }
                OutlinedButton(onClick = onOpenShizuku, modifier = Modifier.fillMaxWidth()) {
                    Spacer(Modifier.width(8.dp))
                    Text("OPEN SHIZUKU / PAIRING GUIDE")
                }
                Text("Pairing code and Wireless debugging must be handled manually in Android/Shizuku. This app cannot enable the security switch or pair silently.", color = MUTED, fontSize = 11.sp)
                Button(onClick = onConnect, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF29412F))) {
                    Icon(Icons.Default.Settings, null)
                    Spacer(Modifier.width(8.dp))
                    Text("CHECK SHIZUKU PERMISSION")
                }
                Button(onClick = { onApply(selected) }, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = NEON)) {
                    Icon(Icons.Default.Bolt, null, tint = BG)
                    Spacer(Modifier.width(8.dp))
                    Text("APPLY $selected BOOST", color = BG, fontWeight = FontWeight.Black)
                }
                OutlinedButton(onClick = onRestore, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Restore, null)
                    Spacer(Modifier.width(8.dp))
                    Text("RESTORE SETTINGS")
                }
                Card(colors = CardDefaults.cardColors(containerColor = PANEL), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Text("STATUS / LOG", color = NEON, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(status, color = MUTED, fontSize = 12.sp)
                    }
                }
                Text(
                    "NO AIM ASSIST • NO AUTO-HEADSHOT • NO RECOIL / HITBOX EDITS • NO GAME FILE CHANGES",
                    color = MUTED, fontSize = 10.sp
                )
            }
        }
    }
}
