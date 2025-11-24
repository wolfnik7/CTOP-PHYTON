<?php
// Definir los textos en ambos idiomas
$content = [
    'es' => [
        'title' => 'Bienvenido a Nuestro Sitio',
        'header' => 'Página de Inicio',
        'line1' => 'Este es un ejemplo de contenido en español.',
        'line2' => 'El idioma se guarda en una cookie persistente.',
        'select_lang' => 'Selecciona tu idioma:',
        'reset_lang' => 'Restablecer idioma',
        'submit' => 'Guardar Preferencia'
    ],
    'en' => [
        'title' => 'Welcome to Our Site',
        'header' => 'Homepage',
        'line1' => 'This is an example of content in English.',
        'line2' => 'The language is stored in a persistent cookie.',
        'select_lang' => 'Select your language:',
        'reset_lang' => 'Reset language',
        'submit' => 'Save Preference'
    ]
];

$lang = 'es'; // Idioma por defecto

// 1. Lógica para manejar el cambio de idioma o reseteo
if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    // Si se envía el formulario para establecer el idioma
    if (isset($_POST['lang']) && ($_POST['lang'] == 'es' || $_POST['lang'] == 'en')) {
        $selected_lang = $_POST['lang'];
        // Crear cookie con caducidad de 1 año
        setcookie('lang', $selected_lang, time() + (86400 * 365), '/');
        // Redirigir para limpiar el POST y mostrar la página con el nuevo idioma
        header("Location: index.php");
        exit();
    }
    // Si se hace clic en "Restablecer idioma"
    if (isset($_POST['reset_lang'])) {
        // Borrar la cookie
        setcookie('lang', '', time() - 3600, '/');
        // Redirigir para mostrar el selector de idioma
        header("Location: index.php");
        exit();
    }
}

// 2. Detectar la cookie de idioma al cargar la página
if (isset($_COOKIE['lang']) && ($_COOKIE['lang'] == 'es' || $_COOKIE['lang'] == 'en')) {
    $lang = $_COOKIE['lang'];
    $show_selector = false;
} else {
    $show_selector = true;
}

// Seleccionar el contenido a mostrar
$display_content = $content[$lang];

?>
<!DOCTYPE html>
<html lang="<?php echo $lang; ?>">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo $display_content['title']; ?></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <?php if ($show_selector): ?>
            <article>
                <hgroup>
                    <h1><?php echo $display_content['select_lang']; ?></h1>
                    <h2><?php echo $content['en']['select_lang']; ?></h2>
                </hgroup>
                <form method="post" action="index.php">
                    <select name="lang">
                        <option value="es">Español</option>
                        <option value="en">English</option>
                    </select>
                    <button type="submit"><?php echo $display_content['submit']; ?></button>
                </form>
            </article>
        <?php else: ?>
            <header>
                <h1><?php echo $display_content['header']; ?></h1>
            </header>
            <p><?php echo $display_content['line1']; ?></p>
            <p><?php echo $display_content['line2']; ?></p>
            
            <hr>

            <footer>
                <form method="post" action="index.php">
                    <button type="submit" name="reset_lang" class="secondary"> 
                        <?php echo $display_content['reset_lang']; ?>
                    </button>
                </form>
            </footer>
        <?php endif; ?>
    </main>
</body>
</html>
