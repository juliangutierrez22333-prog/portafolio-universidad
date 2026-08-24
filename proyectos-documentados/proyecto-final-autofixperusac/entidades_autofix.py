class Vehiculo:
    def __init__(self, placa, marca, modelo):
        self.placa = placa
        self.marca = marca
        self.modelo = modelo

    def obtenerHistorial(self):
        pass

class OrdenTrabajo:
    def __init__(self, id_orden, fecha):
        self.id_orden = id_orden
        self.fecha = fecha
        self.estado = "Pendiente"

    def calcularCosto(self):
        pass
