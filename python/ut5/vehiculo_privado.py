class Vehiculo_privado:
    def __init__(self, marca: str, modelo: str, anyo: int):
            self.__marca = marca
            self.__modelo = modelo
            self.__anyo = anyo
    
    """Getters para los atributos privados de Vehiculo"""
    def get_marca(self):
        return self.__marca
    def get_modelo(self):
        return self.__modelo
    def get_anyo(self):
        return self.__anyo


    """Setters para los atributos privados de Vehiculo"""
    def set_marca(self, nueva_marca: str):
        if nueva_marca.strip():
            self.__marca = nueva_marca
        else:
            print("Error: La marca no puede estar vacía.")
        
    def set_modelo(self, nuevo_modelo: str):
        if nuevo_modelo.strip():
            self.__modelo = nuevo_modelo
        else:
            print("Error: El modelo no puede estar vacío.")
        
    def set_anyo(self, nuevo_anyo: int):
        if isinstance(nuevo_anyo, int) and nuevo_anyo > 0:
            self.__anyo = nuevo_anyo
        else:
            print("Error: El año no es válido.")


    def arrancar(self):
        """Simula el encendido del vehículo."""
        print("brm, brm")

    def detener(self):
        """Simula su detención."""
        print("frenazo")


class Coche(Vehiculo_privado):
    def __init__(self, marca: str, modelo: str, anyo: int, tipo_combustible: str): # Se agrega nuevo atributo (tipo_combustible)
        super().__init__(marca, modelo, anyo)
        self.__tipo_combustible = tipo_combustible

    """Se establecen los get y set."""
    def get_tipo_combustible(self):
        return self.__tipo_combustible

    def set_tipo_combustible(self, tipo_combustible: str):
        self.__tipo_combustible = tipo_combustible

    def repostar(self):
        """Método específico de la clase Coche."""
        print(f"Repostando {self.__tipo_combustible} en el {self.get_marca()} {self.get_modelo()}.")

"""Demostración de herencia."""
coche_a_privado = coche_ap = Coche("Hyundai", "Tucson", 2024, "gasoil")

coche_ap.arrancar()
coche_ap.repostar()
coche_ap.detener()

