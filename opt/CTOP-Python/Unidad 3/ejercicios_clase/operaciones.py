
def sumar(a, b):
    return a + b

def restar(a, b):
    return a - b

def multiplicar(a, b):
    return a * b

def dividir(a, b):
    if b == 0:
        print("No se puede dividir por cero.")
    return a / b


if __name__ == "__main__":
    print("Este módulo solo debe ser importado, no ejecutado directamente")
