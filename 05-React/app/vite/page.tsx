import Chapter from "../../components/Chapter";

export default function Page() {
  return (
    <Chapter number={2} sources={{
      "Vite": "https://vite.dev/guide/",
      "React DOM": "https://react.dev/reference/react-dom/client/createRoot",
      "Versões do React": "https://react.dev/versions",
      "React Router": "https://reactrouter.com/home",
      "Rotas declarativas": "https://reactrouter.com/start/declarative/routing"
    }}>
      <h2>Como a aplicação começa?</h2>
      <p>O Vite fornece o servidor de desenvolvimento e gera os arquivos de produção. Em um projeto React com TypeScript, o navegador abre o HTML e carrega o módulo de entrada indicado nele.</p>
      <pre><code>{`index.html         → contém a div com id="root"
src/main.tsx       → inicia o React
src/App.tsx        → organiza a interface
src/index.css      → define os estilos globais
vite.config.ts     → configura o Vite e seus plugins`}</code></pre>
      <h2>React DOM · versão 19.3</h2>
      <p>O React DOM faz parte do React, criado pelo Facebook (hoje Meta). Ele conecta os componentes ao DOM, a árvore de elementos da página. Em <code>main.tsx</code>, criamos uma raiz dentro da div e pedimos que ela renderize o componente App.</p>
      <pre><code>{`import { createRoot } from "react-dom/client";
import App from "./App";
import "./index.css";

const root = createRoot(document.getElementById("root")!);
root.render(<App />);`}</code></pre>
      <h2>React Router · versão 8.5.5</h2>
      <p>Criado por Ryan Florence e Michael Jackson, o React Router é uma biblioteca opcional de navegação. No modo declarativo, BrowserRouter acompanha o endereço e Routes escolhe a rota correspondente. Em <code>App.tsx</code>, o link abaixo leva da página inicial à lista de aulas sem recarregar o documento.</p>
      <pre><code>{`import { BrowserRouter, Link, Route, Routes } from "react-router";

export default function App() {
  return (
    <BrowserRouter>
      <Link to="/">Início</Link>
      <Link to="/aulas">Aulas</Link>
      <Routes>
        <Route path="/" element={<h1>Início</h1>} />
        <Route path="/aulas" element={<h1>Aulas</h1>} />
      </Routes>
    </BrowserRouter>
  );
}`}</code></pre>
    </Chapter>
  );
}
