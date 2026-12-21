import Chapter from "../../components/Chapter";

export default function Page() {
  return (
    <Chapter number={3} sources={{
      "App Router": "https://nextjs.org/docs/app/getting-started/layouts-and-pages",
      "Pages Router": "https://nextjs.org/docs/pages",
      "Server e Client Components": "https://nextjs.org/docs/app/getting-started/server-and-client-components"
    }}>
      <h2>App Router</h2>
      <p>No Next.js, a estrutura de arquivos define as rotas. No App Router, cada pasta representa um segmento do caminho e o arquivo <code>page.tsx</code> torna a página acessível. Este guia usa um layout compartilhado para manter o cabeçalho e o rodapé durante a navegação.</p>
      <pre><code>{`app/
├── layout.tsx
├── page.tsx                → /
├── transpilacao/page.tsx   → /transpilacao
├── vite/page.tsx           → /vite
└── nextjs/page.tsx         → /nextjs`}</code></pre>
      <h2>Pages Router</h2>
      <p>No roteador original do Next.js, cada arquivo de página dentro de <code>pages</code> define uma rota. O arquivo <code>index.tsx</code> representa a raiz da pasta. Para compartilhar o cabeçalho entre páginas, podemos incluí-lo em <code>pages/_app.tsx</code>.</p>
      <pre><code>{`pages/index.tsx   → /
pages/vite.tsx    → /vite`}</code></pre>
      <h2>Server Component</h2>
      <p>No App Router, páginas e layouts são componentes de servidor por padrão. Eles podem buscar dados no servidor e gerar a interface durante a compilação ou a pedido do visitante. O componente Chapter deste guia recebe o número, as fontes e o conteúdo por props e monta o capítulo no servidor.</p>
      <h2>Client Component</h2>
      <p>Para usar estado, eventos de clique ou hooks como <code>usePathname</code>, marque a entrada do componente com <code>&quot;use client&quot;</code>. O Next.js pode gerar o HTML inicial no servidor. Depois, o React ativa a interatividade no navegador.</p>
      <pre><code>{`"use client";

import { usePathname } from "next/navigation";

export default function Caminho() {
  const caminho = usePathname();
  return <span>{caminho}</span>;
}`}</code></pre>
      <p>Nesta página, o hook retorna <code>/nextjs</code>. O cabeçalho compara esse valor com o destino de cada Link para destacar a seção atual.</p>
    </Chapter>
  );
}
