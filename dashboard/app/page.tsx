const features = [
  ["⚡", "One-tap profiles", "Balanced, Performance, and device-aware safe settings."],
  ["📱", "Device-first", "Recommendations respect Android version and OEM limits."],
  ["🛡️", "Restore anytime", "The Android app backs up supported values before changing them."],
  ["📊", "Honest status", "See command results instead of fake boost percentages."]
];
export default function Home() {
  return <main className="shell">
    <nav className="nav"><div className="brand"><span>FF</span> DRAG BOOSTER</div><a href="#safety">SAFETY</a></nav>
    <section className="hero">
      <div className="eyebrow">UNIVERSAL ANDROID PERFORMANCE</div>
      <h1>PLAY SMOOTHER.<br/><em>STAY IN CONTROL.</em></h1>
      <p className="lead">A device-side performance companion for Free Fire players. No game-file edits, injected input, or fake headshot promises.</p>
      <div className="actions"><a className="primary" href="#features">EXPLORE FEATURES ↗</a><span className="pill">ANDROID COMPANION</span></div>
      <div className="console"><div className="console-top"><span>DEVICE PROFILE</span><span className="live">● SAFE MODE</span></div>
        <div className="console-grid"><div><small>PROFILE</small><strong>PERFORMANCE</strong></div><div><small>CONTROL</small><strong>LOCAL / APPROVED</strong></div><div><small>RESTORE</small><strong>AVAILABLE</strong></div></div>
        <p>Actual results depend on hardware, firmware, temperature, and game settings.</p>
      </div>
    </section>
    <section id="features" className="features"><div className="eyebrow">BUILT FOR MANY DEVICES</div><h2>TOOLS THAT RESPECT YOUR DEVICE.</h2>
      <div className="grid">{features.map(([icon,title,desc]) => <article className="tile" key={title}><div className="tile-icon">{icon}</div><h3>{title}</h3><p>{desc}</p></article>)}</div>
    </section>
    <section id="safety" className="safety"><div><div className="eyebrow">FAIR PLAY BY DESIGN</div><h2>NO CHEAT. JUST DEVICE CARE.</h2></div>
      <p>FF DRAG BOOSTER does not alter aim, recoil, damage, hitboxes, touch events, game memory, or anti-cheat systems. Wireless Debugging and Shizuku require approval by the device owner. This dashboard cannot control your phone remotely.</p>
    </section>
    <footer>© 2026 FF DRAG BOOSTER • COMMUNITY PERFORMANCE PROJECT</footer>
  </main>;
}
