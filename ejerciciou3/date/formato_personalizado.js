
let ahora = new Date();

let dia = String(ahora.getDate()).padStart(2, '0');
let mes = String(ahora.getMonth() + 1).padStart(2, '0');
let anio = ahora.getFullYear();

let horas = String(ahora.getHours()).padStart(2, '0');
let minutos = String(ahora.getMinutes()).padStart(2, '0');
let segundos = String(ahora.getSeconds()).padStart(2, '0');

console.log(`${dia}/${mes}/${anio} - ${horas}:${minutos}:${segundos}`);
