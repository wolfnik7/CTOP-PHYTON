<?php
// Funciones para la protección contra ataques CSRF (Cross-Site Request Forgery).

if (session_status() == PHP_SESSION_NONE) {
    session_start();
}

/**
 * Genera y almacena un token CSRF en la sesión si no existe uno.
 * Devuelve el token CSRF.
 *
 * @return string El token CSRF.
 */
function generar_csrf_token() {
    if (empty($_SESSION['csrf_token'])) {
        $_SESSION['csrf_token'] = bin2hex(random_bytes(32));
    }
    return $_SESSION['csrf_token'];
}

/**
 * Valida el token CSRF enviado desde un formulario.
 * Si el token no es válido, termina la ejecución.
 *
 * @param string $token_enviado El token recibido desde el formulario ($_POST).
 */
function validar_csrf_token($token_enviado) {
    if (!isset($_SESSION['csrf_token']) || !hash_equals($_SESSION['csrf_token'], $token_enviado)) {
        // El token no es válido. Podría ser un ataque CSRF.
        // Limpiamos la sesión y redirigimos por seguridad.
        session_unset();
        session_destroy();
        die('Error: Ataque CSRF detectado. La operación ha sido cancelada.');
    }
    // Después de una validación exitosa, es una buena práctica regenerar el token
    // para que no se pueda reutilizar en futuros envíos.
    unset($_SESSION['csrf_token']);
}
?>
