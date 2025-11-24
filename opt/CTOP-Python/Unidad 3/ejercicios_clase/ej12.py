def media():
    try:
        a = float(input("Primer número: "))
        b = float(input("Segundo número: "))

    except ValueError:
        print("Error Ingresa solo números válidos.")
    media = (a + b) / 2
    print("Media de dos números:", media)

def media_varios(*numeros):
    if len(numeros) < 2:
        print("Debes introducir al menos dos números.")
        return

    media = (sum(numeros)) / len(numeros)
    print("Media de varios números:", media)

media()
media_varios(1, 2, 5, 4)
