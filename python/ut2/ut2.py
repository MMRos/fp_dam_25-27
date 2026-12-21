from datetime import date


# Conforme actividades 1 y 4 (determinar si es mayor de edad, realizar una operación matemática y uso de try-except)
anio_actual = date.today().year

try:
    edad = int(input("Cuantos anyos tienes? "))
    if edad < 18:
        anios_restantes = 18 - edad
        mayoria_edad = anios_restantes + anio_actual
        print(f"Eres menor de edad. Tendras que esperar al {mayoria_edad}.")

    else:
        print("Eres mayor de edad.")

    # Actividad 4, doble explicito
    print(f"El doble de tu edad actual es {edad * 2}")

except ValueError:
    print("Definitivamente, no es un numero.")
    
# Conforme actividades 2 y 3, mostrará hasta el 5 solo, pero en lugar de porque finaliza orgánicamente es debido al break
for i in range(1, 11):
    print(i)
    if i == 5:
        print("Llegamos al 5, procedemos al break")
        break