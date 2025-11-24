
let hoy = new Date();
let finDeAnio = new Date(hoy.getFullYear(), 11, 31);

let diferenciaMs = finDeAnio - hoy;
let diasRestantes = Math.ceil(diferenciaMs / (1000 * 60 * 60 * 24));

console.log(`Faltan ${diasRestantes} días para el final del año.`);
