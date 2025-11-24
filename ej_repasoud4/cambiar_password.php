<?php
include 'verificar_token.php';
include 'csrf.php';
include 'datos_usuarios.php';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    validar_csrf_token($_POST['csrf_token']);

    $usuario = $_SESSION['usuario'];
    $current_password = $_POST['current_password'];
    $new_password = $_POST['new_password'];
    $confirm_password = $_POST['confirm_password'];

    if ($new_password !== $confirm_password) {
        die('Error: Las nuevas contraseñas no coinciden.');
    }

    if (isset($usuarios[$usuario])) {
        $contrasena_guardada = $usuarios[$usuario]['password'];

        if (password_verify($current_password, $contrasena_guardada)) {
            // La contraseña actual es correcta.
            // Aquí deberías actualizar la contraseña en tu base de datos o archivo.
            // Por simplicidad, este ejemplo no modifica el archivo datos_usuarios.php.
            echo 'Contraseña cambiada con éxito (simulación).';
            // En una aplicación real, aquí guardarías el nuevo hash:
            // $nuevo_hash = password_hash($new_password, PASSWORD_DEFAULT);
            // ...lógica para guardar $nuevo_hash en datos_usuarios.php...
        } else {
            die('Error: La contraseña actual es incorrecta.');
        }
    }
}
?>
<br>
<a href="perfil.php">Volver al perfil</a>
