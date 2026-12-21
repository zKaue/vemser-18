import Link from "next/link";

export default function Footer() {
  return (
    <footer className="mt-auto border-t-2">
      <div className="wrap flex justify-between py-6 text-sm font-bold">
        <span>Guia React</span>
        <Link className="hover:underline" href="/">Todos os capítulos ↗</Link>
      </div>
    </footer>
  );
}
