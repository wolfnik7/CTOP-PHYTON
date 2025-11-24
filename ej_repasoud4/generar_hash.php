<?php
// Este archivo te ayuda a crear un hash seguro para una contraseña.

// 1. Escribe aquí la contraseña que quieres convertir a hash.
$contrasena_en_texto_plano = '1234';

// 2. Esta línea convierte la contraseña a un hash seguro.
$hash_seguro = password_hash($contrasena_en_texto_plano, PASSWORD_DEFAULT);

// 3. Mostramos el hash en pantalla.
// El resultado que veas es el que debes copiar y pegar en 'datos_usuarios.php'.
echo "El hash para la contraseña '" . htmlspecialchars($contrasena_en_texto_plano) . "' es:<br><br>";
echo "<strong>" . htmlspecialchars($hash_seguro) . "</strong>";

?>
