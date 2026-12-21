print("Por favor, especifique dos numeros.")

try:
    numero1 = float(input("Introduzca el primer numero: "))
    numero2 = float(input("Introduzca el segundo numero: "))
    entrada_valida = True
except ValueError:
    print("Entrada invalida. Por favor, introduzca numeros validos.")

resultado_suma = numero1 + numero2
resultado_resta = numero1 - numero2
resultado_multiplicacion = numero1 * numero2

# Imprimir resultados
print("\n--- Resultados ---")
print(f"Suma: {numero1} + {numero2} = {resultado_suma}")
print(f"Resta: {numero1} - {numero2} = {resultado_resta}")
print(f"Multiplicacion: {numero1} * {numero2} = {resultado_multiplicacion}")