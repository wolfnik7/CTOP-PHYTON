<?php
if (session_status() == PHP_SESSION_NONE) {
    session_start();
}

function cerrar_sesion_segura() {
    session_unset();
    session_destroy();
}

$ip_valida = isset($_SESSION['user_ip']) && $_SESSION['user_ip'] === $_SERVER['REMOTE_ADDR'];

if (!isset($_SESSION['usuario']) || !$ip_valida) {
    cerrar_sesion_segura();
    if (!$ip_valida && isset($_SESSION['usuario'])) {
        header('Location: inicio_sesion.php?error=ip_changed');
    } else {
        header('Location: inicio_sesion.php');
    }
    exit();
}

$tiempo_inactividad = 30;
if (isset($_SESSION['ultimo_acceso']) && (time() - $_SESSION['ultimo_acceso'] > $tiempo_inactividad)) {
    cerrar_sesion_segura();
    header('Location: inicio_sesion.php?expirado=1');
    exit();
}

$_SESSION['ultimo_acceso'] = time();
