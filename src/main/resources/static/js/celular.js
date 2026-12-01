/* Solo dígitos y largo máximo (maxlength) en celular, DNI/RUC y RUC. */
document.querySelectorAll("input[name=celular], input[name=documento], input[name=ruc]").forEach(function (campo) {
    var maximo = parseInt(campo.getAttribute("maxlength"), 10) || 9;
    campo.addEventListener("input", function () {
        campo.value = campo.value.replace(/\D/g, "").slice(0, maximo);
    });
});

/* Nombres de personas y razón social: no admiten números. */
document.querySelectorAll("input[name=nombre]:not([form]), input[name=razonSocial], input[name=contacto]").forEach(function (campo) {
    if (!campo.hasAttribute("pattern")) {
        return;
    }
    campo.addEventListener("input", function () {
        campo.value = campo.value.replace(/[0-9]/g, "");
    });
});
