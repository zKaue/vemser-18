import Chapter from "../../components/Chapter";

export default function Page() {
  return (
    <Chapter number={1} sources={{
      "Manual do TypeScript": "https://www.typescriptlang.org/docs/handbook/2/basic-types.html",
      "TypeScript no Vite": "https://vite.dev/guide/features.html#typescript"
    }}>
      <h2>O que muda na transpilação?</h2>
      <p>Transpilar é transformar código de uma linguagem ou versão em outra. Ao gerar JavaScript, o compilador remove as anotações de tipo do TypeScript e pode adaptar a sintaxe à versão de JavaScript escolhida.</p>
      <h2>Antes · TypeScript</h2>
      <pre><code>{`function dobro(valor: number): number {
  return valor * 2;
}

dobro(4);`}</code></pre>
      <h2>Depois · JavaScript</h2>
      <pre><code>{`function dobro(valor) {
  return valor * 2;
}

dobro(4); // 8`}</code></pre>
      <p>As duas anotações <code>number</code> descrevem a entrada e a saída da função. A multiplicação continua no código que o navegador executa.</p>
      <h2>Quem verifica os tipos?</h2>
      <p>O Vite transpila os arquivos durante o desenvolvimento. Para verificar os tipos separadamente, use <code>tsc --noEmit</code>. Ele sinaliza uma chamada como <code>dobro(&quot;quatro&quot;)</code> sem gerar arquivos. Se essa chamada chegar ao JavaScript, a multiplicação produzirá <code>NaN</code>.</p>
    </Chapter>
  );
}
