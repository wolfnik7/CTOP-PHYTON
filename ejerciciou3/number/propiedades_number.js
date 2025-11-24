const numero = 123.456;

console.log("Número:", numero);
console.log("A string:", numero.toString());
console.log("Con 2 decimales:", numero.toFixed(2));
console.log("En notación exponencial:", numero.toExponential());
console.log("En notación de precisión fija:", numero.toPrecision(4));

const noEsUnNumero = "abc";
console.log("¿Es 'abc' un número?", !isNaN(noEsUnNumero));