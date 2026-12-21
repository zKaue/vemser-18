import Link from "next/link";
import { chapters } from "../chapters";

function Layers() {
  return (
    <svg viewBox="0 0 420 310" aria-hidden="true" className="hidden w-full max-w-md justify-self-end md:block" stroke="currentColor" strokeWidth="3" strokeLinejoin="round">
      <defs>
        <pattern id="dots" width="15" height="15" patternUnits="userSpaceOnUse">
          <circle cx="5" cy="5" r="1.3" stroke="none" fill="#aaa8a4" />
        </pattern>
      </defs>
      <rect y="28" width="420" height="248" fill="url(#dots)" stroke="none" />
      {["#ffb585", "#91e6cb", "#c5b5ff"].map((color,i) => (
        <g key={color} transform={`translate(210 ${215-i*66})`}>
          <path d="M-148 0L0 -68 148 0V14L0 82 -148 14Z" fill="#191923"/>
          <path d="M-148 0L0 -68 148 0 0 68Z" fill={color}/>
        </g>
      ))}
      <g transform="translate(210 83) scale(1 .65)" fill="none" strokeWidth="5">
        {[0,60,120].map(a => <ellipse key={a} rx="72" ry="27" transform={`rotate(${a})`} />)}
        <circle r="9" fill="currentColor" />
      </g>
      <path fill="#ffda68" d="M60 15Q61 43 87 44Q61 46 60 73Q57 46 32 44Q57 42 60 15ZM370 208Q371 229 392 230Q371 231 370 252Q368 231 348 230Q368 228 370 208Z"/>
    </svg>
  );
}

export default function Home() {
  return (
    <main className="wrap pb-16">
      <section className="grid items-center gap-5 py-12 md:grid-cols-[1.25fr_1fr]">
        <div>
          <p className="label mb-5">Guia de estudos / Front-end</p>
          <h1 className="title">React em <span className="inline-block bg-[#c5b5ff] px-2">3 capítulos</span></h1>
          <p className="mt-5 max-w-lg text-lg text-zinc-700">Do primeiro arquivo TypeScript às rotas do Next.js, acompanhe como o código chega ao navegador.</p>
        </div>
        <Layers />
      </section>
      <div className="grid gap-6 md:grid-cols-3">
        {chapters.map(({href, color, icon, title, intro}, i) => (
          <Link key={href} href={href} className={`panel p-6 transition-transform hover:-translate-y-1 ${color}`}>
            <div className="flex items-center justify-between">
              <span className="label">Capítulo 0{i+1}</span>
              <span aria-hidden className="rounded-full border-2 bg-white px-2 text-xl">→</span>
            </div>
            <div aria-hidden className="my-5 font-mono text-5xl font-bold">{icon}</div>
            <h2 className="mb-2 text-2xl font-black tracking-tight">{title}</h2>
            <p>{intro}</p>
          </Link>
        ))}
      </div>
    </main>
  );
}
