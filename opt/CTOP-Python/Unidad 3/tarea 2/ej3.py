def verificar_par_impar(numero):

    if numero % 2 == 0:
        return f"El número {numero} es par."
    else:
        return f"El número {numero} es impar."

# Ejercicio 3: Pruebas del programa verificador de números pares/impares

print("=" * 100)
print("PROGRAMA DE PRUEBAS - VERIFICADOR DE NÚMEROS PARES/IMPARES")
print("=" * 100)
print("\nRealiza tres pruebas introduciendo los siguientes tipos de números:")
print("  1. Un número par")
print("  2. Un número impar")
print("  3. Un número negativo o 0")
print("\n" + "-" * 100)

# Solicitar los tres números para las pruebas
numero1 = int(input("\nPrueba 1 - Introduce un número par: "))
numero2 = int(input("Prueba 2 - Introduce un número impar: "))
numero3 = int(input("Prueba 3 - Introduce un número negativo o 0: "))

# Función que replica el código del ejercicio 1
def verificar_par_impar(numero):
    if numero % 2 == 0:
        return f"El número {numero} es par."
    else:
        return f"El número {numero} es impar."

# Obtener los resultados obtenidos
resultado1 = verificar_par_impar(numero1)
resultado2 = verificar_par_impar(numero2)
resultado3 = verificar_par_impar(numero3)

# Calcular los resultados esperados
if numero1 % 2 == 0:
    esperado1 = f"El número {numero1} es par."
else:
    esperado1 = f"El número {numero1} es impar."

if numero2 % 2 == 0:
    esperado2 = f"El número {numero2} es par."
else:
    esperado2 = f"El número {numero2} es impar."

if numero3 % 2 == 0:
    esperado3 = f"El número {numero3} es par."
else:
    esperado3 = f"El número {numero3} es impar."

# Verificar si coinciden
coincide1 = "✔" if esperado1 == resultado1 else "✘"
coincide2 = "✔" if esperado2 == resultado2 else "✘"
coincide3 = "✔" if esperado3 == resultado3 else "✘"

# Mostrar la tabla de resultados
print("\n" + "=" * 100)
print("TABLA DE RESULTADOS DE LAS PRUEBAS")
print("=" * 100)
print(f"{'Número Introducido':<20} {'Resultado Esperado':<30} {'Resultado Obtenido':<30} {'¿Coincide?':<15}")
print("-" * 100)
print(f"{numero1:<20} {esperado1:<30} {resultado1:<30} {coincide1:<15}")
print(f"{numero2:<20} {esperado2:<30} {resultado2:<30} {coincide2:<15}")
print(f"{numero3:<20} {esperado3:<30} {resultado3:<30} {coincide3:<15}")
print("=" * 100)
