<?php
// Incluir el catálogo para validar los productos
require 'catalog.php';

$cookie_name = 'cart';
$cart = [];

// 1. Leer el carrito existente desde la cookie
if (isset($_COOKIE[$cookie_name])) {
    $cart = json_decode($_COOKIE[$cookie_name], true);
}

// 2. Procesar la acción (añadir, quitar, etc.)
if ($_SERVER['REQUEST_METHOD'] == 'POST' && isset($_POST['action'])) {
    $product_id = isset($_POST['product_id']) ? (int)$_POST['product_id'] : 0;

    // Validar que el producto exista en el catálogo
    if (isset($products[$product_id])) {
        switch ($_POST['action']) {
            case 'add':
                $quantity = isset($_POST['quantity']) ? (int)$_POST['quantity'] : 1;
                if ($quantity > 0) {
                    if (isset($cart[$product_id])) {
                        $cart[$product_id]['quantity'] += $quantity;
                    } else {
                        $cart[$product_id] = [
                            'id' => $product_id,
                            'quantity' => $quantity
                        ];
                    }
                }
                break;

            case 'remove':
                if (isset($cart[$product_id])) {
                    unset($cart[$product_id]);
                }
                break;
            
            case 'update':
                $quantity = isset($_POST['quantity']) ? (int)$_POST['quantity'] : 0;
                if ($quantity > 0) {
                    if (isset($cart[$product_id])) {
                        $cart[$product_id]['quantity'] = $quantity;
                    }
                } else {
                    // Si la cantidad es 0 o menos, eliminar el producto
                    unset($cart[$product_id]);
                }
                break;
        }
    }

    // 3. Guardar el carrito actualizado en la cookie
    $cart_json = json_encode($cart);
    $cookie_size_limit = 4096; // Límite de 4KB para la cookie

    if (strlen($cart_json) > $cookie_size_limit) {
        // Si el carrito excede el límite, mostrar un mensaje y no guardar la cookie
        echo "<div class='container'><h2>Error: Carrito demasiado grande</h2><p>Tu carrito ha superado el límite de tamaño para ser guardado en una cookie. Por favor, inicia sesión para guardarlo de forma permanente.</p><a href='catalog.php'>Volver al catálogo</a></div>";
        exit(); // Detener la ejecución para no intentar guardar la cookie
    } else {
        // Guardar la cookie (temporal, de sesión)
        setcookie($cookie_name, $cart_json, 0, '/');
    }

    // 4. Redirigir para evitar reenvío de formulario
    // Si la acción fue 'add', redirigir al catálogo. Si fue 'remove' o 'update', al carrito.
    if ($_POST['action'] == 'add') {
        header("Location: catalog.php");
    } else {
        header("Location: mostrar_carrito.php");
    }
    exit();
}

// Si se accede directamente sin una acción, redirigir al catálogo
header("Location: catalog.php");
exit();
