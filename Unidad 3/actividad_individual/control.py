
numero = int(input("Introduce un número del 5 al 12: "))


if numero >= 5 and numero <= 12:
    print(f"\nTabla de multiplicar del {numero}:")
  
    
    for i in range(1, 11):
        resultado = numero * i
        print(f"{numero} x {i} = {resultado}")
else:
    print("Error: El número debe estar entre 5 y 12")

