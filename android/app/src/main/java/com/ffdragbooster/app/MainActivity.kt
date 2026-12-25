package com.ffdragbooster.app

import android.content.Intent
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import android.view.Display
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BG = Color(0xFF080D09)
private val PANEL = Color(0xFF141D17)
private val NEON = Color(0xFF91FF65)
private val MUTED = Color(0xFFAAB9AD)

class MainActivity : ComponentActivity() {
    private var status by mutableStateOf("Ready • local device dashboard")
    private var selected by mutableStateOf("Full Auto")
    private var pairingCode by mutableStateOf("")
    private var pairingAddress by mutableStateOf("")
    private var pairingPort by mutableStateOf("")
    private var pairingState by mutableStateOf("Not paired")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleDeepLink(intent)
        setContent {
            Screen(
                device = "${Build.MANUFACTURER} ${Build.MODEL}",
                androidVersion = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
                refresh = "${windowManager.defaultDisplay.refreshRate.toInt()} Hz",
                thermal = thermalLabel(),
                powerSave = powerSaveLabel(),
                selected = selected,
                pairingAddress = pairingAddress,
                pairingPort = pairingPort,
                pairingCode = pairingCode,
                pairingState = pairingState,
                status = status,
                onSelect = { selected = it },
                onAddress = { pairingAddress = it },
                onPort = { pairingPort = it },
                onCode = { pairingCode = it },
                onOpenDeveloper = { openSettings(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS) },
                onOpenWireless = { openSettings(Settings.ACTION_WIFI_SETTINGS) },
                onPairHelp = { pairingState = "Pairing UI ready. Android ADB pairing transport is not bundled in this build."; status = pairingState },
                onActivate = { activateProfile() },
                onRestore = { status = "No system settings were modified by this build; nothing to restore." }
            )
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleDeepLink(intent)
    }

    private fun handleDeepLink(intent: Intent?) {
        val uri = intent?.data ?: return
        if (uri.scheme != "ffdragbooster") return
        when (uri.host) {
            "activate" -> {
                val requested = uri.getQueryParameter("profile")
                if (requested in listOf("Full Auto", "Single Shot", "Balanced", "Battery")) {
                    selected = requested!!
                    activateProfile()
                } else {
                    status = "Web activation request received. Choose a profile in the app."
                }
            }
            "restore" -> status = "Restore requested. This build has not changed protected system settings."
            "dashboard" -> status = "Opened from the web dashboard."
        }
    }

    private fun openSettings(action: String) {
        try { startActivity(Intent(action)) }
        catch (_: Exception) { startActivity(Intent(Settings.ACTION_SETTINGS)) }
    }

    private fun thermalLabel(): String {
        if (Build.VERSION.SDK_INT >= 29) {
            val pm = getSystemService(POWER_SERVICE) as PowerManager
            return when (pm.currentThermalStatus) {
                PowerManager.THERMAL_STATUS_NONE -> "Normal"
                PowerManager.THERMAL_STATUS_LIGHT -> "Light"
                PowerManager.THERMAL_STATUS_MODERATE -> "Moderate"
                PowerManager.THERMAL_STATUS_SEVERE -> "Severe"
                PowerManager.THERMAL_STATUS_CRITICAL -> "Critical"
                PowerManager.THERMAL_STATUS_EMERGENCY -> "Emergency"
                else -> "Unknown"
            }
        }
        return "Not exposed by Android version"
    }

    private fun powerSaveLabel(): String {
        val pm = getSystemService(POWER_SERVICE) as PowerManager
        return if (pm.isPowerSaveMode) "On" else "Off"
    }

    private fun activateProfile() {
        // Profiles are recommendations only in this no-privilege build.
        // Android apps cannot write protected global settings or execute ADB shell
        // commands without a privileged bridge, root, or an ADB implementation.
        status = when (selected) {
            "Full Auto" -> "Full Auto profile selected. Keep a stable in-game FPS; close heavy background apps and monitor temperature."
            "Single Shot" -> "Single Shot profile selected. Use a stable refresh rate and tune sensitivity inside Free Fire."
            "Balanced" -> "Balanced profile selected. Prioritize moderate graphics and thermal stability."
            else -> "Battery profile selected. Reduce screen brightness and avoid charging heat while playing."
        } + "\nNo protected system setting was changed. No aim, recoil, hitbox, or game data was modified."
    }

    @Composable
    private fun Screen(
        device: String, androidVersion: String, refresh: String, thermal: String, powerSave: String,
        selected: String, pairingAddress: String, pairingPort: String, pairingCode: String,
        pairingState: String, status: String,
        onSelect: (String) -> Unit, onAddress: (String) -> Unit, onPort: (String) -> Unit,
        onCode: (String) -> Unit, onOpenDeveloper: () -> Unit, onOpenWireless: () -> Unit,
        onPairHelp: () -> Unit, onActivate: () -> Unit, onRestore: () -> Unit
    ) {
        MaterialTheme(colorScheme = darkColorScheme(primary = NEON, background = BG, surface = PANEL, onPrimary = BG)) {
            Column(
                Modifier.fillMaxSize().background(BG).verticalScroll(rememberScrollState()).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("FF DRAG", color = NEON, fontSize = 29.sp, fontWeight = FontWeight.Black)
                        Text("BOOSTER V3", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        Text("UNIVERSAL DEVICE COMPANION", color = MUTED, fontSize = 10.sp)
                    }
                    Icon(Icons.Default.Bolt, null, tint = NEON, modifier = Modifier.size(42.dp))
                }
                Card(colors = CardDefaults.cardColors(containerColor = PANEL)) {
                    Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("DEVICE STATUS", color = NEON, fontWeight = FontWeight.Bold)
                        Text(device, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("$androidVersion • Refresh: $refresh", color = MUTED, fontSize = 12.sp)
                        Text("Thermal: $thermal • Battery Saver: $powerSave", color = MUTED, fontSize = 12.sp)
                    }
                }
                Text("WIRELESS DEBUGGING SETUP", color = NEON, fontWeight = FontWeight.Bold)
                Text("Open Android settings and enable Wireless debugging yourself. Pairing requires a real ADB pairing client; entering a code in a text box alone does not pair the device.", color = MUTED, fontSize = 12.sp)
                OutlinedButton(onClick = onOpenDeveloper, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Settings, null); Spacer(Modifier.width(8.dp)); Text("OPEN DEVELOPER OPTIONS")
                }
                OutlinedButton(onClick = onOpenWireless, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Wifi, null); Spacer(Modifier.width(8.dp)); Text("OPEN WI-FI / WIRELESS DEBUGGING SETTINGS")
                }
                Text("PAIRING DETAILS (UI PREVIEW)", color = NEON, fontWeight = FontWeight.Bold)
                OutlinedTextField(pairingAddress, onAddress, label = { Text("Device IP address") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(pairingPort, onPort, label = { Text("Pairing port") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(pairingCode, onCode, label = { Text("Pairing code") }, modifier = Modifier.weight(1f), singleLine = true)
                }
                Text("Pairing status: $pairingState", color = MUTED, fontSize = 12.sp)
                OutlinedButton(onClick = onPairHelp, modifier = Modifier.fillMaxWidth()) { Text("CHECK PAIRING READINESS") }

                Text("PERFORMANCE PROFILE", color = NEON, fontWeight = FontWeight.Bold)
                listOf("Full Auto", "Single Shot", "Balanced", "Battery").forEach { name ->
                    Card(onClick = { onSelect(name) }, colors = CardDefaults.cardColors(containerColor = if (selected == name) Color(0xFF203B28) else PANEL)) {
                        Row(Modifier.fillMaxWidth().padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(name, modifier = Modifier.weight(1f), color = Color.White, fontWeight = FontWeight.Bold)
                            RadioButton(selected == name, onClick = { onSelect(name) })
                        }
                    }
                }
                Button(onClick = onActivate, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = NEON)) {
                    Icon(Icons.Default.Bolt, null, tint = BG); Spacer(Modifier.width(8.dp))
                    Text("ACTIVATE $selected PROFILE", color = BG, fontWeight = FontWeight.Black)
                }
                OutlinedButton(onClick = onRestore, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Restore, null); Spacer(Modifier.width(8.dp)); Text("RESTORE / RESET")
                }
                Card(colors = CardDefaults.cardColors(containerColor = PANEL)) {
                    Column(Modifier.padding(14.dp)) {
                        Text("LIVE STATUS", color = NEON, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(7.dp))
                        Text(status, color = MUTED, fontSize = 12.sp)
                    }
                }
                Text("No Shizuku dependency in this build. No game modification, recoil manipulation, aim assistance, touch injection, or anti-cheat bypass.", color = MUTED, fontSize = 10.sp)
            }
        }
    }
}
