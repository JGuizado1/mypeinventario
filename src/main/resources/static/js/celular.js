/* Campos celular, DNI/RUC y RUC: solo dígitos y como máximo el largo (maxlength) del campo. */
document.querySelectorAll("input[name=celular], input[name=documento], input[name=ruc]").forEach(function (campo) {
    var maximo = parseInt(campo.getAttribute("maxlength"), 10) || 9;
    campo.addEventListener("input", function () {
        campo.value = campo.value.replace(/\D/g, "").slice(0, maximo);
    });
});
