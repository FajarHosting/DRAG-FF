export async function GET() {
 return Response.json({
  name: "FF DRAG BOOSTER V3",
  status: "online",
  dashboard: true,
  androidApkPublished: false,
  wirelessAdbPairing: "UI scaffold only; native ADB pairing transport must be integrated",
  deviceControlFromWeb: false,
  shizukuDependency: false
 });
}
