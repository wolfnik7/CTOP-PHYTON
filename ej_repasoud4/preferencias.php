<?php
// Este archivo carga las preferencias del usuario (idioma y tema) desde las cookies.

// 1. INCLUIMOS EL ARCHIVO DE TEXTOS
include 'idiomas.php';

// 2. DETERMINAMOS EL IDIOMA
// Por defecto, el idioma es español ('es').
$idioma_actual = 'es';
// Si existe una cookie 'idioma' y su valor es 'en', cambiamos el idioma.
if (isset($_COOKIE['idioma']) && $_COOKIE['idioma'] === 'en') {
    $idioma_actual = 'en';
}

// Creamos una variable $txt que contendrá todos los textos en el idioma seleccionado.
// Esto nos permitirá acceder a los textos fácilmente, por ejemplo: $txt['bienvenido']
$txt = $textos[$idioma_actual];

// 3. DETERMINAMOS EL TEMA
// Por defecto, el tema es claro ('claro').
$tema_actual = 'claro';
// Si existe una cookie 'tema' y su valor es 'oscuro', cambiamos el tema.
if (isset($_COOKIE['tema']) && $_COOKIE['tema'] === 'oscuro') {
    $tema_actual = 'oscuro';
}

// 4. PROCESAMOS EL FORMULARIO DE PREFERENCIAS (SI SE HA ENVIADO)
// Comprobamos si se ha enviado el formulario para guardar las preferencias.
if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['guardar_prefs'])) {
    
    // Guardamos el idioma seleccionado en una cookie que durará 1 año.
    $idioma_seleccionado = $_POST['idioma'];
    setcookie('idioma', $idioma_seleccionado, time() + (86400 * 365), "/");

    // Guardamos el tema seleccionado en una cookie que durará 1 año.
    $tema_seleccionado = $_POST['tema'];
    setcookie('tema', $tema_seleccionado, time() + (86400 * 365), "/");

    // Redirigimos a la misma página para que los cambios se apliquen inmediatamente.
    // Esto evita que el formulario se reenvíe si el usuario recarga la página.
    header("Location: " . $_SERVER['PHP_SELF']);
    exit();
}
?>
