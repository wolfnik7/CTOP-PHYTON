<?php
session_start();

// Placeholder for user data (in a real app, this would come from a database)
// For demonstration, we'll use an array to store users.
if (!isset($_SESSION['users'])) {
    $_SESSION['users'] = [
        'admin@correo.com' => [
            'password' => password_hash('adminpass', PASSWORD_DEFAULT),
            'rol' => 'admin',
            'nombre' => 'Administrador'
        ]
    ];
}

$users = &$_SESSION['users'];
$message = '';

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    if (isset($_POST['register_submit'])) {
        // Registration logic
        $nombre = $_POST['nombre'];
        $email = $_POST['email'];
        $password = $_POST['password'];
        $rol = $_POST['rol'];

        if (empty($nombre) || empty($email) || empty($password)) {
            $message = "Por favor, completa todos los campos para registrarte.";
        } elseif (isset($users[$email])) {
            $message = "El email ya está registrado.";
        } else {
            $password_hash = password_hash($password, PASSWORD_DEFAULT);
            $users[$email] = [
                'password' => $password_hash,
                'rol' => $rol,
                'nombre' => $nombre
            ];
            $message = "Registro exitoso para: " . htmlspecialchars($nombre);
        }

    } elseif (isset($_POST['login_submit'])) {
        // Login logic
        $email = $_POST['email'];
        $password = $_POST['password'];

        if (empty($email) || empty($password)) {
            $message = "Por favor, completa email y contraseña para iniciar sesión.";
        } elseif (isset($users[$email]) && password_verify($password, $users[$email]['password'])) {
            $_SESSION['email'] = $email;
            $_SESSION['rol'] = $users[$email]['rol'];
            $_SESSION['nombre'] = $users[$email]['nombre'];
            // Redirect to a protected page based on role
            header("Location: admin.php"); // Example redirect
            exit;
        } else {
            $message = "Email o contraseña incorrectos.";
        }
    }
}
?>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Acceso Unificado</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; background-color: #f0f2f5; }
        .form-container { background-color: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1); width: 300px; }
        h2 { text-align: center; color: #333; }
        .form-input { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; color: #555; }
        input[type='text'], input[type='email'], input[type='password'], select { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .buttons { display: flex; justify-content: space-between; }
        input[type='submit'] { background-color: #007bff; color: white; padding: 10px 15px; border: none; border-radius: 4px; cursor: pointer; flex-grow: 1; margin: 0 5px; }
        input[type='submit']:hover { background-color: #0056b3; }
        .message { text-align: center; margin-top: 15px; color: #d9534f; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Acceso de Usuario</h2>
        <form method="post" action="index.php">
            <div class="form-input">
                <label>Nombre (solo para registro):</label>
                <input type="text" name="nombre">
            </div>
            <div class="form-input">
                <label>Email:</label>
                <input type="email" name="email" required>
            </div>
            <div class="form-input">
                <label>Contraseña:</label>
                <input type="password" name="password" required>
            </div>
            <div class="form-input">
                <label>Rol (solo para registro):</label>
                <select name="rol">
                    <option value="usuario">Usuario</option>
                    <option value="editor">Editor</option>
                    <option value="admin">Admin</option>
                </select>
            </div>
            <div class="buttons">
                <input type="submit" name="login_submit" value="Iniciar Sesión">
                <input type="submit" name="register_submit" value="Registrar">
            </div>
        </form>
        <?php if (!empty($message)): ?>
            <p class="message"><?php echo $message; ?></p>
        <?php endif; ?>
    </div>
</body>
</html>