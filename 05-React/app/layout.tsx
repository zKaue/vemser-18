import type { ReactNode } from "react";
import Header from "../components/Header";
import Footer from "../components/Footer";
import "./globals.css";

export const metadata = { title: "Guia React | Fundamentos" };

export default function Layout({ children }: { children: ReactNode }) {
  return (
    <html lang="pt-BR">
      <body className="flex min-h-screen flex-col">
        <Header />
        {children}
        <Footer />
      </body>
    </html>
  );
}
