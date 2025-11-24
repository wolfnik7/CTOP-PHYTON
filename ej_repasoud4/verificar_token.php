<?php
// Este archivo verifica si el usuario está autenticado correctamente.

// Reanudamos la sesión si no está iniciada.
if (session_status() == PHP_SESSION_NONE) {
    session_start();
}

// Comprobamos si el token de la sesión coincide con el de la cookie.
$token_valido = isset($_SESSION['token']) && isset($_COOKIE['session_token']) && $_SESSION['token'] === $_COOKIE['session_token'];

// Si no hay un usuario en la sesión o el token no es válido, lo redirigimos.
if (!isset($_SESSION['usuario']) || !$token_valido) {
    // Antes de redirigir, destruimos la sesión por seguridad.
    session_unset();
    session_destroy();
    
    // Borramos la cookie del token.
    setcookie('session_token', '', time() - 3600, "/");

    // Redirigimos a la página de inicio de sesión.
    header('Location: inicio_sesion.php');
    exit();
}

// Comprobación de inactividad (opcional pero recomendado).
$tiempo_inactividad = 30; // 30 segundos
if (isset($_SESSION['ultimo_acceso']) && (time() - $_SESSION['ultimo_acceso'] > $tiempo_inactividad)) {
    session_unset();
    session_destroy();
    setcookie('session_token', '', time() - 3600, "/");
    header('Location: inicio_sesion.php?expirado=1');
    exit();
}

// Actualizamos el último acceso para mantener la sesión activa.
$_SESSION['ultimo_acceso'] = time();
?>
