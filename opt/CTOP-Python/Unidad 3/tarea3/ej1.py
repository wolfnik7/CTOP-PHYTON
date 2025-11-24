# Autor: Francsico Javier Bailón Garcia
# Fecha: 14/11/2025
# Descripción: Este programa solicita tres números enteros al usuario y determina cuál de ellos es el mayor.

# Ejemplo de entrada/salida:
# Introduce el primer número entero: 10
# Introduce el segundo número entero: 5
# Introduce el tercer número entero: 20
# El número mayor de los tres es: 20

try:
    #  Variables de Entrada
    # num1: Almacena el primer número entero introducido por el usuario.
    num1 = int(input("Introduce el primer número entero: "))
    # num2: Almacena el segundo número entero introducido por el usuario.
    num2 = int(input("Introduce el segundo número entero: "))
    # num3: Almacena el tercer número entero introducido por el usuario.
    num3 = int(input("Introduce el tercer número entero: "))

    #  Proceso de Comparación
    # Se utiliza una estructura if-elif-else para encontrar el número mayor.
    if num1 >= num2 and num1 >= num3:
        # Si num1 es mayor o igual a los otros dos, es el mayor.
        mayor = num1
    elif num2 >= num1 and num2 >= num3:
        # Si num2 es mayor o igual a los otros dos, es el mayor.
        mayor = num2
    else:
        # Si no se cumplen las condiciones anteriores, num3 es el mayor.
        mayor = num3

    #  Salida
    # Se imprime el resultado.
    print(f"El número mayor de los tres es: {mayor}")

except ValueError:
    #  Manejo de Errores
    # Si el usuario introduce un valor que no es un número entero,
    # se captura la excepción y se muestra un mensaje de error.
    print("Error: Por favor, introduce solo números enteros válidos.")
