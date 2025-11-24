# Autor: Francsico Javier Bailón Garcia
# Fecha: 14/11/2025
# Descripción: Este programa  pide dos números y una operación (+, -, *, /) al usuario.

# Ejemplo de entrada/salida:
# Introduce el primer número: 10
# Introduce el segundo número: 5
# Introduce la operación a realizar (+, -, *, /): *
# El resultado de 10 * 5 es: 50

try:
    #  Variables de Entrada
    # num1: Almacena el primer número (puede ser entero o flotante).
    num1 = float(input("Introduce el primer número: "))
    # num2: Almacena el segundo número (puede ser entero o flotante).
    num2 = float(input("Introduce el segundo número: "))
    # operacion: Almacena el símbolo de la operación matemática a realizar.
    operacion = input("Introduce la operación a realizar (+, -, *, /): ")

    # Proceso de Cálculo
    # Se utiliza una estructura if-elif-else para determinar qué operación realizar.
    if operacion == '+':
        resultado = num1 + num2
        print(f"El resultado de {num1} + {num2} es: {resultado}")
    elif operacion == '-':
        resultado = num1 - num2
        print(f"El resultado de {num1} - {num2} es: {resultado}")
    elif operacion == '*':
        resultado = num1 * num2
        print(f"El resultado de {num1} * {num2} es: {resultado}")
    elif operacion == '/':
        # Se comprueba si el divisor es cero para evitar un error.
        if num2 != 0:
            resultado = num1 / num2
            print(f"El resultado de {num1} / {num2} es: {resultado}")
        else:
            #  Salida de Error Específico
            print("Error: No es posible dividir por cero.")
    else:
        #  Salida de Error para Operación Inválida
        print("Error: Operación no válida. Por favor, elige entre +, -, *, /.")

except ValueError:
    #  Manejo de Errores de Entrada
    # Se captura la excepción si el usuario no introduce valores numéricos.
    print("Error: Debes introducir valores numéricos válidos.")
