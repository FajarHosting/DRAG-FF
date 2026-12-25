 "use client";
import { useState } from "react";

const profiles = [
  ["Full Auto","Prioritize consistent frame pacing and thermal awareness."],
  ["Single Shot","Keep a stable display mode and responsive device state."],
  ["Balanced","Balance performance, heat, and battery."],
  ["Battery","Reduce extra power use during longer sessions."]
] as const;

export default function Home() {
 const [profile,setProfile] = useState("Full Auto");
 const [appState,setAppState] = useState("App not connected");
 const [pairState,setPairState] = useState("Pairing has not been started");
 const [ip,setIp] = useState("");
 const [port,setPort] = useState("");
 const [code,setCode] = useState("");
 const [activation,setActivation] = useState("Not activated");
 const [isAndroid,setIsAndroid] = useState(false);

 function connectApp() {
   const ua = navigator.userAgent;
   const android = /Android/i.test(ua);
   setIsAndroid(android);
   if (!android) { setAppState("Open this dashboard on your Android phone, or install the Android APK."); return; }
   setAppState("Trying to open FF DRAG BOOSTER app…");
   window.location.href = "ffdragbooster://dashboard";
   window.setTimeout(() => setAppState("If the app did not open, install the APK first. The website cannot directly run Android system commands."), 1200);
 }
 function pairingPreview() {
   if (!ip.trim() || !port.trim() || !code.trim()) {
     setPairState("Enter IP, pairing port and pairing code from Android Wireless Debugging.");
     return;
   }
   setPairState("Details entered. This web page cannot perform ADB pairing; complete pairing in the native app when its ADB pairing transport is integrated.");
 }
 function activate() {
   setActivation(`Requested ${profile} profile. The web dashboard sent no system command. Open the native app to apply supported local actions.`);
   window.location.href = `ffdragbooster://activate?profile=${encodeURIComponent(profile)}`;
 }

 return <main className="shell">
  <nav className="nav"><div className="brand"><b>FF</b> DRAG BOOSTER <span className="status">V3</span></div><a href="#setup">SETUP / CONNECT</a></nav>
  <section className="hero">
   <div className="eyebrow">UNIVERSAL ANDROID PERFORMANCE COMPANION</div>
   <h1>ONE TAP TO<br/><em>YOUR DEVICE HUB.</em></h1>
   <p className="lead">A web dashboard paired with a native Android companion. Device actions run locally and require Android permission. No game modification or aim assistance.</p>
   <div className="actions">
    <a className="btn primary install" href="/ff-drag-booster.apk">↓ INSTALL ANDROID APK</a>
    <button className="btn secondary" onClick={connectApp}>OPEN INSTALLED APP ↗</button>
   </div>
   <p className="note">APK download becomes available after you publish a signed release at <code>dashboard/public/ff-drag-booster.apk</code>. Android will ask you to confirm installation.</p>
  </section>

  <section id="setup" className="panel">
   <div className="eyebrow">01 / CONNECT DEVICE</div><h2>Pairing & activation hub</h2>
   <p className="muted">No Shizuku dependency. Android Wireless Debugging pairing requires a native ADB pairing implementation. This V3 source includes the setup UI and deep-link handoff, but does not falsely report a successful pairing.</p>
   <div className="actions"><button className="btn secondary" onClick={connectApp}>OPEN ANDROID APP</button><button className="btn secondary" onClick={()=>setAppState("Open Android Settings → Developer options → Wireless debugging. User confirmation is required.")}>PAIRING INSTRUCTIONS</button></div>
   <p className="status">{appState}</p>
   <div className="row">
    <div><label className="note">Device IP address</label><input className="field" placeholder="192.168.x.x" value={ip} onChange={e=>setIp(e.target.value)}/></div>
    <div><label className="note">Pairing port</label><input className="field" placeholder="Pairing port" value={port} onChange={e=>setPort(e.target.value)}/></div>
   </div>
   <label className="note">Wireless debugging pairing code</label><input className="field" placeholder="6-digit pairing code" value={code} onChange={e=>setCode(e.target.value)} type="password"/>
   <button className="btn secondary" onClick={pairingPreview}>CHECK PAIRING DETAILS</button>
   <p className="note">{pairState}</p>
  </section>

  <section className="section">
   <div className="eyebrow">02 / PERFORMANCE PROFILES</div><h2>Choose your play profile</h2>
   <div className="grid">{profiles.map(([name,desc])=><button key={name} className={`profile ${profile===name?"active":""}`} onClick={()=>setProfile(name)}><strong>{name}</strong><p className="muted">{desc}</p></button>)}</div>
   <div className="actions"><button className="btn primary" onClick={activate}>⚡ ACTIVATE {profile.toUpperCase()}</button><button className="btn secondary" onClick={()=>{setActivation("Restore requested. This build has not changed protected system settings.");window.location.href="ffdragbooster://restore";}}>RESTORE SETTINGS</button></div>
   <p className="status">{activation}</p>
  </section>

  <section className="grid section">
   <article className="tile"><div className="eyebrow">DEVICE DETECTION</div><h3>Android-aware</h3><p className="muted">The native app reads model, Android version, refresh rate and thermal status using public APIs.</p></article>
   <article className="tile"><div className="eyebrow">LOCAL CONTROL</div><h3>Permission first</h3><p className="muted">The website cannot independently change system settings. Local actions require native app capability and user approval.</p></article>
   <article className="tile"><div className="eyebrow">FAIR PLAY</div><h3>No game tampering</h3><p className="muted">No recoil edits, aim assistance, touch injection, hitbox changes, game memory edits or anti-cheat bypass.</p></article>
  </section>
  <footer>FF DRAG BOOSTER V3 • Universal Android companion • Results vary by device and OEM.</footer>
 </main>;
}
