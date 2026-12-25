const features = [
  ["⚡", "One-tap profiles", "Balanced, Performance, and device-aware safe settings."],
  ["📱", "Device-first", "Recommendations respect Android version and OEM limits."],
  ["🛡️", "Restore anytime", "The Android app backs up supported values before changing them."],
  ["🔗", "Guided Shizuku setup", "Open Developer Options, Wi-Fi settings, and Shizuku pairing from the Android app."],
  ["📊", "Honest status", "See command results instead of fake boost percentages."]
];
export default function Home() {
  return <main className="shell">
    <nav className="nav"><div className="brand"><span>FF</span> DRAG BOOSTER</div><a href="#setup">SETUP</a></nav>
    <section className="hero">
      <div className="eyebrow">UNIVERSAL ANDROID PERFORMANCE</div>
      <h1>PLAY SMOOTHER.<br/><em>STAY IN CONTROL.</em></h1>
      <p className="lead">A device-side performance companion for Free Fire players. Guided Wireless Debugging and Shizuku setup, local one-tap profiles, and restore controls.</p>
      <div className="actions"><a className="primary" href="#setup">HOW TO ACTIVATE ↗</a><span className="pill">ANDROID COMPANION</span></div>
      <div className="console"><div className="console-top"><span>DEVICE PROFILE</span><span className="live">● LOCAL / USER APPROVED</span></div>
        <div className="console-grid"><div><small>PROFILE</small><strong>PERFORMANCE</strong></div><div><small>CONTROL</small><strong>ON DEVICE</strong></div><div><small>RESTORE</small><strong>AVAILABLE</strong></div></div>
        <p>Actual results depend on hardware, firmware, temperature, and game settings.</p>
      </div>
    </section>
    <section id="setup" className="features"><div className="eyebrow">ACTIVATION GUIDE</div><h2>PAIR ONCE. CONTROL LOCALLY.</h2>
      <div className="grid">
        <article className="tile"><div className="tile-icon">01</div><h3>Install Shizuku</h3><p>Install the official Shizuku app and open it on your Android device.</p></article>
        <article className="tile"><div className="tile-icon">02</div><h3>Enable Wireless debugging</h3><p>In Developer Options, enable Wireless debugging manually. Android may require you to enable Developer Options first.</p></article>
        <article className="tile"><div className="tile-icon">03</div><h3>Pair in Shizuku</h3><p>Follow Shizuku's pairing guide and enter the Android pairing code only in Shizuku.</p></article>
        <article className="tile"><div className="tile-icon">04</div><h3>Activate locally</h3><p>Start Shizuku, return to FF DRAG BOOSTER, approve permission, and choose a profile.</p></article>
      </div>
    </section>
    <section className="features"><div className="eyebrow">BUILT FOR MANY DEVICES</div><h2>TOOLS THAT RESPECT YOUR DEVICE.</h2>
      <div className="grid">{features.map(([icon,title,desc]) => <article className="tile" key={title}><div className="tile-icon">{icon}</div><h3>{title}</h3><p>{desc}</p></article>)}</div>
    </section>
    <section className="safety"><div><div className="eyebrow">FAIR PLAY BY DESIGN</div><h2>NO CHEAT. JUST DEVICE CARE.</h2></div>
      <p>The website is an informational guide only and cannot remotely control the phone. Wireless Debugging and Shizuku pairing require the device owner's manual action. The Android app does not alter aim, recoil, damage, hitboxes, touch events, game memory, game files, or anti-cheat systems.</p>
    </section>
    <footer>© 2026 FF DRAG BOOSTER • COMMUNITY PERFORMANCE PROJECT</footer>
  </main>;
}
