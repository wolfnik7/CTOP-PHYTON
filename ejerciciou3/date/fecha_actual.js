
let ahora = new Date();

console.log("Fecha actual:");
console.log(`Año: ${ahora.getFullYear()}`);
console.log(`Mes: ${ahora.getMonth() + 1}`); // Se suma 1 porque los meses van de 0 a 11
console.log(`Día: ${ahora.getDate()}`);

console.log("\nHora actual:");
console.log(`Hora: ${ahora.getHours()}`);
console.log(`Minutos: ${ahora.getMinutes()}`);
console.log(`Segundos: ${ahora.getSeconds()}`);
