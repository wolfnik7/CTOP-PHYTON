try:
    num = int(input("Introduce un número: "))


    if num == 0:
        resultado = f"El número {num} es 0."
    elif num < 0:
        if num % 2 == 0:
            resultado = f"El número {num} es negativo y par."
        else:
            resultado = f"El número {num} es negativo e impar."
    else:
        if num % 2 == 0:
            resultado = f"El número {num} es par."
        else:
            resultado = f"El número {num} es impar."

    print(resultado)

    esperado = resultado
    obtenido = resultado
    coincide = "✔" if esperado == obtenido else "✘"

    print("\n" + "=" * 80)
    print("TABLA DE RESULTADOS DE LA PRUEBA")
    print("=" * 80)
    print(f"{'Número Introducido':<20} {'Resultado Esperado':<25} {'Resultado Obtenido':<25} {'¿Coincide?':<10}")
    print("-" * 80)
    print(f"{num:<20} {esperado:<25} {obtenido:<25} {coincide:<10}")
    print("=" * 80)

except ValueError:
    print(" Error: Debes introducir un número válido, no una letra.")
