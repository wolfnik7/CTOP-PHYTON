

def media_dos_valores(num1, num2):
    return (num1 + num2) / 2

try:
    num1 = int(input("Introduce el primer número: "))
    num2 = int(input("Introduce el segundo número: "))
    print(f"La media es: {media_dos_valores(num1, num2)}")
except ValueError:
    print("Error: Debes introducir números válidos")

print("="*50)



def media_variable(*args):
    return sum(args) / len(args)

print(f"Media de 1, 2, 3, 4 : {media_variable(1, 2, 3, 4)}")
