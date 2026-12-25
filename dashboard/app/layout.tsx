import "./globals.css";
export const metadata = { title: "FF DRAG BOOSTER V3", description: "Universal Android performance companion" };
export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
 return <html lang="en"><body>{children}</body></html>;
}
