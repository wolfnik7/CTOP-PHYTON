<?php

$nombre_cookie = "usuario";
$valor_cookie = "alumno123";
$expiracion = time() + (7 * 24 * 60 * 60);


setcookie($nombre_cookie, $valor_cookie, $expiracion, "/");


$fecha_expiracion = date("Y-m-d", $expiracion);
?>
<!DOCTYPE html>
<html>
<head>
    <title>Establecer Cookie</title>
</head>
<body>
<h1>Cookie Establecida</h1>
<p>Se ha establecido la cookie con los siguientes datos:</p>
<ul>
    <li><strong>Nombre:</strong> <?php echo $nombre_cookie; ?></li>
    <li><strong>Valor:</strong> <?php echo $valor_cookie; ?></li>
    <li><strong>Expiracion:</strong> <?php echo $fecha_expiracion; ?> (7 dias desde hoy)</li>
</ul>
<p><a href="leer_cookie.php">Ir a leer la cookie</a></p>
<p><strong>Nota:</strong> Recarga esta pagina o visita leer_cookie.php para ver la cookie en accion.</p>
</body>
</html>
