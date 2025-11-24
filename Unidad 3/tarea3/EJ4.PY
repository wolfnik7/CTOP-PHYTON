def area_rectangulo(base, altura):
    area = base * altura
    return area

base = float(input('Introduce la base: '))
altura = float(input('Introduce la altura: '))

area = area_rectangulo(base, altura)
print('El área es:', area)
