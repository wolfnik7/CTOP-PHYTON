const nombre = "Juan";
const apellido = "Pérez";

const nombreCompleto = nombre + " " + apellido;

console.log("Nombre completo:", nombreCompleto);

const frase = "Hola, ".concat(nombre, " ", apellido, ".");
console.log("Frase con concat:", frase);