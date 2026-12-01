// POPUP NOVO ALERTA
function novoAlerta() {
    document.getElementById("caixa-form-gerar-alerta").style.display = "flex";
    document.getElementsByClassName("form-overlay")[0].style.display = "flex";
}

function cancelarAlerta() {

    document.querySelectorAll("#caixa-form-gerar-alerta input, #caixa-form-gerar-alerta textarea").forEach(input => {
        input.value = "";
    });

    

    document.getElementById("caixa-form-gerar-alerta").style.display = "none";
    document.getElementsByClassName("form-overlay")[0].style.display = "none";
}
// /////////////////////////////////////////////////


document.addEventListener("DOMContentLoaded", function () {

    const erroCpf = /*[[${erroCpf}]]*/ null;

    if (erroCpf) {
        novoUsuario();
        alert(erroCpf);
    }

});


function novoUsuario() {
    document.getElementById("caixa-principal-add-usuario").style.display = "flex";
    document.getElementsByClassName("form-overlay")[0].style.display = "flex";
}

function cancelarUsuario() {
    document.getElementById("caixa-principal-add-usuario").style.display = "none";
    document.getElementsByClassName("form-overlay")[0].style.display = "none";
}

function gerarPdf() {
    document.getElementsByClassName("popup-pai")[0].style.display = "flex";
}

function cancelarPdf() {
    document.getElementsByClassName("popup-pai")[0].style.display = "none";
}