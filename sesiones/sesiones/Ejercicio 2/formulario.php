<?php
session_start();

if (isset($_SESSION['nombre'])) {

    echo "Hola " . htmlspecialchars($_SESSION['nombre']) . ", bienvenido de nuevo.";
} else {

    if ($_SERVER["REQUEST_METHOD"] == "POST" && !empty($_POST['nombre'])) {
        $_SESSION['nombre'] = $_POST['nombre'];
        echo "Hola " . htmlspecialchars($_SESSION['nombre']) . ", bienvenido de nuevo.";
    } else {

        echo '<form method="post">
                <label>Introduce tu nombre:</label>
                <input type="text" name="nombre" required>
                <input type="submit" value="Enviar">
              </form>';
    }
}
?>
