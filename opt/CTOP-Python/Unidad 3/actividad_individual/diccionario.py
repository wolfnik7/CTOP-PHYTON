
persona1 = {
    "nombre": "Francisco Javier",
    "edad": 22,
    "estudiante": True
}

persona2 = {
    "nombre": "Adrian",
    "edad": 18,
    "estudiante": True
}

persona3 = {
    "nombre": "Alejandro",
    "edad": 20,
    "estudiante": False
}

personas = [persona1, persona2, persona3]


for persona in personas:
    print("Nombre:", persona["nombre"])
    print("Edad:", persona["edad"])
    print("Estudiante:", persona["estudiante"])
    
   
    if persona["edad"] < 18:
        print("Eres menor de edad")
    elif persona["edad"] >= 18 and persona["edad"] <= 25:
        print("Eres muy joven")
    elif persona["edad"] >= 26 and persona["edad"] <= 40:
        print("Eres joven")
    else:
        print("Ya no eres joven")
    
    print('='*50)
