def saludar(nombre):
    print(f"Hola, {nombre}")

saludar("Paco")

frutas = ["plátano", "manzana", "pera"]
for p in frutas:
	print(p)

agenda = {'nombre': 'Paco', 'edad': 22}
print(f"Buenas {agenda['nombre']}. ¿Tienes {agenda['edad']} años?")

agenda2 = "Marc Martínez Ros"
secciones = agenda2.split(" ")
print(secciones[1])