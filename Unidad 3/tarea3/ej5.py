# Autor: Francsico Javier Bailón Garcia
# Fecha: 14/11/2025
# Descripción: Este programa calcula la suma de los números del 1 al 1,000,000 de dos maneras diferentes
#              (usando un bucle 'for' y la función 'sum()') y compara el tiempo de ejecución de cada método.

# Ejemplo de entrada/salida:
#  Versión con bucle for 
# Resultado: 500000500000
# Tiempo: 0.078... segundos
#
# ----Versión con sum() ----
# Resultado: 500000500000
# Tiempo: 0.015... segundos

import time

#  Versión con bucle for
print(" Versión con bucle for ")
# inicio: Registra el tiempo de inicio antes de la ejecución del bucle.
inicio = time.time()
# suma: Variable para acumular la suma de los números.
suma = 0

# Proceso: Bucle que itera desde 1 hasta 1,000,000.
for numero in range(1, 1000001):
    suma = suma + numero

# fin: Registra el tiempo de finalización después de la ejecución.
fin = time.time()

# Salida: Muestra el resultado de la suma y el tiempo total de ejecución.
print("Resultado:", suma)
print("Tiempo:", fin - inicio, "segundos\n")


#  Versión con la función sum()
print("----Versión con sum() ----")
# inicio: Registra el tiempo de inicio.
inicio = time.time()

# Proceso: La función sum() calcula directamente la suma de todos los elementos en el rango.
suma = sum(range(1, 1000001))

# fin: Registra el tiempo de finalización.
fin = time.time()

# Salida: Muestra el resultado y el tiempo de ejecución.
print("Resultado:", suma)
print("Tiempo:", fin - inicio, "segundos")
