<?php
// index.php

// Valores por defecto
$language = 'es';
$theme = 'light';

// Leer preferencias desde las cookies si existen
if (isset($_COOKIE['language'])) {
    $language = $_COOKIE['language'];
}
if (isset($_COOKIE['theme'])) {
    $theme = $_COOKIE['theme'];
}

// Procesar el formulario si se ha enviado
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Guardar las preferencias en cookies por un año
    $language = $_POST['language'];
    $theme = $_POST['theme'];
    setcookie('language', $language, time() + (365 * 24 * 60 * 60), "/");
    setcookie('theme', $theme, time() + (365 * 24 * 60 * 60), "/");
    // Recargar la página para que los cambios se apliquen en el body
    header('Location: index.php');
    exit;
}

// Textos según el idioma
$texts = [
    'es' => [
        'title' => 'Preferencias de Usuario',
        'heading' => 'Selecciona tus Preferencias',
        'language' => 'Idioma:',
        'theme' => 'Tema:',
        'light' => 'Claro',
        'dark' => 'Oscuro',
        'save' => 'Guardar Preferencias',
        'greeting' => 'Hola! Esta página está en español.'
    ],
    'en' => [
        'title' => 'User Preferences',
        'heading' => 'Select Your Preferences',
        'language' => 'Language:',
        'theme' => 'Theme:',
        'light' => 'Light',
        'dark' => 'Dark',
        'save' => 'Save Preferences',
        'greeting' => 'Hello! This page is in English.'
    ]
];

$current_text = $texts[$language];
?>
<!DOCTYPE html>
<html lang="<?php echo $language; ?>">
<head>
    <meta charset="UTF-8">
    <title><?php echo $current_text['title']; ?></title>
    <style>
        body.light {
            background-color: #ffffff;
            color: #000000;
        }
        body.dark {
            background-color: #333333;
            color: #ffffff;
        }
        .container {
            width: 50%;
            margin: 50px auto;
            padding: 20px;
            border: 1px solid #ccc;
        }
    </style>
</head>
<body class="<?php echo $theme; ?>">
    <div class="container">
        <h2><?php echo $current_text['heading']; ?></h2>
        <form action="index.php" method="post">
            <label for="language"><?php echo $current_text['language']; ?></label>
            <select id="language" name="language">
                <option value="es" <?php if ($language === 'es') echo 'selected'; ?>>Español</option>
                <option value="en" <?php if ($language === 'en') echo 'selected'; ?>>English</option>
            </select>
            <br><br>
            <label for="theme"><?php echo $current_text['theme']; ?></label>
            <select id="theme" name="theme">
                <option value="light" <?php if ($theme === 'light') echo 'selected'; ?>><?php echo $current_text['light']; ?></option>
                <option value="dark" <?php if ($theme === 'dark') echo 'selected'; ?>><?php echo $current_text['dark']; ?></option>
            </select>
            <br><br>
            <button type="submit"><?php echo $current_text['save']; ?></button>
        </form>
        <hr>
        <p><?php echo $current_text['greeting']; ?></p>
    </div>
</body>
</html>