"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import { chapters } from "../chapters";

export default function Header() {
  const path = usePathname();
  return (
    <header className="border-b-2">
      <div className="wrap flex flex-wrap items-center justify-between gap-4 py-5">
        <Link href="/" className="flex items-center gap-2 text-2xl font-black tracking-tight">
          <span className="rounded-lg bg-[#191923] px-2 font-mono text-[#91e6cb]">&lt;/&gt;</span>
          Guia React
        </Link>
        <nav className="flex w-full justify-between gap-1 text-xs font-bold sm:w-auto sm:gap-5 sm:text-base">
          {[{href: "/", name: "Início"}, ...chapters].map(({href, name}) => (
            <Link key={href} href={href} aria-current={path === href ? "page" : undefined}
              className="rounded-md px-1 py-2 hover:underline aria-[current=page]:bg-[#c5b5ff] sm:px-3">
              {name}
            </Link>
          ))}
        </nav>
      </div>
    </header>
  );
}
