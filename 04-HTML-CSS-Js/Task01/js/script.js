// A+ e A− mudam a fonte usada pelas medidas em rem no CSS.
const btnAumentar = document.getElementById("btn-aumentar-fonte");
const btnDiminuir = document.getElementById("btn-diminuir-fonte");
const textoTamanho = document.getElementById("tamanho-fonte");
let tamanhoFonte = 100;

function mudarTamanhoFonte(passo) {
  const novoTamanho = tamanhoFonte + passo;
  if (novoTamanho < 80 || novoTamanho > 200) return;

  tamanhoFonte = novoTamanho;
  document.documentElement.style.fontSize = tamanhoFonte + "%";
  textoTamanho.textContent = "Fonte: " + tamanhoFonte + "%";
  btnAumentar.setAttribute("aria-disabled", String(tamanhoFonte === 200));
  btnDiminuir.setAttribute("aria-disabled", String(tamanhoFonte === 80));
}

btnAumentar?.addEventListener("click", () => mudarTamanhoFonte(10));
btnDiminuir?.addEventListener("click", () => mudarTamanhoFonte(-10));

// O CSS muda as cores quando o corpo da página recebe esta classe.
const btnContraste = document.getElementById("btn-contraste");

btnContraste?.addEventListener("click", () => {
  const ligado = document.body.classList.toggle("alto-contraste");
  btnContraste.setAttribute("aria-pressed", String(ligado));
});

// O mesmo botão alterna o filtro do banner em cada página.
const btnFiltro = document.getElementById("btn-filtro-imagem");
const banner = document.getElementById("banner-atendimento");

btnFiltro?.addEventListener("click", () => {
  const ligado = banner.classList.toggle("preto-e-branco");
  btnFiltro.setAttribute("aria-pressed", String(ligado));
});

const anoAtual = document.getElementById("ano-atual");
anoAtual.textContent = new Date().getFullYear();

const formulario = document.getElementById("form-contato");

if (formulario) {
  const seletorPlano = document.getElementById("plano");
  const planoNaUrl = new URLSearchParams(window.location.search).get("plano");
  seletorPlano.value = planoNaUrl || "";

  if (seletorPlano.value) {
    document.getElementById("tipo-cotacao").checked = true;
  } else {
    seletorPlano.value = "";
  }

  // O navegador valida os campos e indica o primeiro erro.
  // Copiamos a mensagem para o texto ligado a cada campo.
  formulario.addEventListener("invalid", (evento) => {
    const campo = evento.target;
    const erro = document.getElementById(campo.name + "-erro");

    campo.setAttribute("aria-invalid", "true");
    erro.textContent = campo.validationMessage;
    erro.hidden = false;
  }, true);

  const resultado = document.getElementById("resultado-formulario");

  formulario.addEventListener("input", (evento) => {
    const campoEditado = evento.target;

    // Espaços extras não contam para o tamanho mínimo de nome e mensagem.
    if (campoEditado.minLength > 0) {
      const curto = campoEditado.value && campoEditado.value.trim().length < campoEditado.minLength;
      const aviso = curto ? "Digite pelo menos " + campoEditado.minLength + " caracteres." : "";
      campoEditado.setCustomValidity(aviso);
    }

    resultado.textContent = "";

    for (const campo of formulario.querySelectorAll('[aria-invalid="true"]')) {
      const erro = document.getElementById(campo.name + "-erro");
      erro.textContent = campo.validationMessage;
      erro.hidden = campo.validity.valid;

      if (campo.validity.valid) campo.removeAttribute("aria-invalid");
    }
  });

  formulario.addEventListener("submit", (evento) => {
    evento.preventDefault();
    formulario.reset();
    resultado.textContent = "Simulação concluída. Nenhum pedido foi enviado.";
  });

  document.getElementById("enviar").disabled = false;
}