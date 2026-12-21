import Link from "next/link";
import type { ReactNode } from "react";
import { chapters } from "../chapters";

type Props = { number: number; children: ReactNode; sources: Record<string, string> };

export default function Chapter({ number, children, sources }: Props) {
  const chapter = chapters[number - 1];
  const next = chapters[number];
  return (
    <main className="wrap py-10">
      <div className={`panel p-7 sm:p-10 ${chapter.color}`}>
        <div className="label mb-4">Capítulo 0{number} / 03</div>
        <h1 className="title">{chapter.title}</h1>
      </div>
      <article className="mx-auto max-w-3xl">
        {children}
        <h2>Fontes</h2>
        <div className="flex flex-wrap gap-4">
          {Object.entries(sources).map(([name,url]) => (
            <a key={url} href={url} className="underline underline-offset-4">{name} ↗</a>
          ))}
        </div>
        <Link href={next?.href ?? "/"} className="mt-10 inline-block rounded-lg bg-[#191923] px-5 py-3 font-bold text-white">
          {next ? "Próximo capítulo · " + next.name : "Voltar ao início"} →
        </Link>
      </article>
    </main>
  );
}
