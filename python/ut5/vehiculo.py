class Vehiculo:
    """Representa un vehículo genérico."""
    def __init__(self, marca: str, modelo: str, anyo: int):
        self.marca = marca
        self.modelo = modelo
        self.anyo = anyo

    def arrancar(self):
        """Simula el encendido del vehículo."""
        print("brm, brm")

    def detener(self):
        """Simula su detención."""
        print("frenazo")

# Instancias de dos objetos clase Vehiculo.
coche_a = Vehiculo("Seat", "Panda", 1988)
coche_b = Vehiculo("Citroen", "ZX", 2002)

# Llamadas a sus atributos.
print(f"Coche a: {coche_a.marca} {coche_a.modelo} del {coche_a.anyo} \nCoche b: {coche_b.marca} {coche_b.modelo} del {coche_b.anyo}")

# Llamadas a sus métodos.
print("Métodos de coche a:")
coche_a.arrancar()
coche_a.detener()

print("Métodos de coche b:")
coche_b.arrancar()
coche_b.detener()
