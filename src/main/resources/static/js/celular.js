/* Campo celular: solo admite dígitos y un máximo de 9 caracteres. */
document.querySelectorAll("input[name=celular]").forEach(function (campo) {
    campo.addEventListener("input", function () {
        campo.value = campo.value.replace(/\D/g, "").slice(0, 9);
    });
});
