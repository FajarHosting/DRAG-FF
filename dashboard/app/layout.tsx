import type { Metadata } from "next";
import "./globals.css";
export const metadata: Metadata = {
  title: "FF DRAG BOOSTER",
  description: "Universal Android performance companion for Free Fire players."
};
export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return <html lang="id"><body>{children}</body></html>;
}
