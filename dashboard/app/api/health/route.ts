export async function GET() {
  return Response.json({
    name: "FF DRAG BOOSTER",
    status: "online",
    role: "informational-dashboard",
    deviceControl: false,
    note: "Device actions are local to the Android app and require user-approved Shizuku access."
  });
}
