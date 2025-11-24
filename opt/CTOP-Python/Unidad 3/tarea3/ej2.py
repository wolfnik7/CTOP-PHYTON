# Autor: Francsico Javier Bailón Garcia
# Fecha: 14/11/2025
# Descripción: Este programa solicita un número entero positivo al usuario y muestra todos los números desde 1 hasta ese número.

# Ejemplo de entrada/salida:
# Introduzca un número: 5
# 1
# 2
# 3
# 4
# 5

try:
    #  Variable de Entrada
    # num: Almacena el número entero positivo introducido por el usuario.
    num = int(input("Introduzca un número: "))

    #  Validación
    # Se comprueba si el número es positivo. Si no lo es, se podría mejorar mostrando un error.
    if num > 0:
        #  Proceso de Iteración
        # Se utiliza un bucle for para recorrer todos los números desde 1 hasta 'num'.
        # El rango se define como (1, num + 1) para incluir el propio número en la salida.
        for i in range(1, num + 1):
            #  Salida
            # Se imprime cada número en una nueva línea.
            print(i)
    else:
        # Mensaje para el caso de que el número no sea positivo.
        print("Error: Por favor, introduce un número entero positivo.")

except ValueError:
    #  Manejo de Errores
    # Si el usuario introduce un valor que no es un número entero,
    # se captura la excepción y se muestra un mensaje de error.
    print("Error: Introduce un valor numérico entero válido.")
