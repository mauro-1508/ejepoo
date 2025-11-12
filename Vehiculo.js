function calcularCostoViaje(distanciaKm, tarifaPorKm) {
  return distanciaKm * tarifaPorKm;
}
function normalizarPlaca(placa) {
  return String(placa).trim().toUpperCase().replace(/\s+/g, "");
}
function promedio(numeros) {
  if (!Array.isArray(numeros) || numeros.length === 0) return 0;
  return numeros.reduce((a, b) => a + b, 0) / numeros.length;
}
function filtrarPorMarca(vehiculos, marca) {
  return vehiculos.filter(v => v.marca === marca);
}
function contarConPapeles(vehiculos) {
  return vehiculos.filter(v => v.papeles === true).length;
}

function version() { 
    return "ParkIA Mini JS v1.0"; 
}
function capacidadMaxima() { 
    return 500; 
}
function obtenerFranjaActual() {
  const h = new Date().getHours();
  if (h < 6) return 0; if (h < 12) return 1; if (h < 18) return 2; return 3;
}
function generarId() { 
    return Math.random().toString(36).slice(2, 10).toUpperCase(); 
}
function politicaVigente() { 
    return "Tarifa dinámica y uso obligatorio de TAG RFID"; 
}

class Vehiculo {
   // #sirve para los atributos privados
  #placa; #reparaciones; #precio; #kilometraje;
   // estos son atributos públicos
  marca; color; papeles;

  constructor(placa, reparaciones, marca, color, papeles, kilometraje) {
    
    this.#placa = placa;
    this.#reparaciones = reparaciones;
    this.marca = marca;
    this.color = color;
    this.papeles = papeles;
    this.#kilometraje = kilometraje;
    this.#precio = 0;
  }

  conducir(){
    console.log("Vehículo en movimiento");
  }

  get placa() { 
    return this.#placa; 
}
  set placa(p) { 
    this.#placa = normalizarPlaca(p); 

  }

  get reparaciones() { 
    return this.#reparaciones; 
}
  set reparaciones(n) { 
    this.#reparaciones = Math.max(0, Number(n) || 0); 
}

  get precio() {
     return this.#precio; 
    }
  set precio(v) { 
    this.#precio = Math.max(0, Number(v) || 0); 
}

  get kilometraje() { 
    return this.#kilometraje; 
}
  set kilometraje(km) { 
    this.#kilometraje = Math.max(0, Number(km) || 0); 
}


  marcarSalida() { 
    console.log(`${this.constructor.name} sale del parqueadero`); 
}
  estadoPapeles() { 
    console.log(`Papeles: ${this.papeles ? "Al día" : "Pendientes"}`); 
}

  actualizarKilometraje(nuevoKm) {
    this.kilometraje = nuevoKm;
    console.log(`Kilometraje actualizado a ${this.kilometraje} km`);
  }
  cambiarColor(nuevoColor) {
    this.color = nuevoColor;
    console.log(`Color cambiado a ${this.color}`);
  }

}

class Carro extends Vehiculo {
  #tieneAireAcondicionado; #nivelSuspension;

  propietario; modelo; mantenimientoAnual;

  constructor(propietario, modelo) {
    super("123TRD", 0, "Toyota", "Rojo", true, 122223);
    this.propietario = propietario;
    this.modelo = modelo;
    this.#tieneAireAcondicionado = true;
    this.#nivelSuspension = 5.5;
    this.mantenimientoAnual = 500000;
  }

  conducir() { 
    console.log("Carro prendiendo motores"); 
  }

  mostrarInfoCarro() {
    console.log(`Carro de ${this.propietario} | Modelo ${this.modelo}`);
  }
  mostrarKilometraje() { 
    console.log(`KM: ${this.kilometraje}`); 
}

  actualizarPropietario(nuevo) { 
    this.propietario = nuevo; console.log(`Nuevo propietario: ${this.propietario}`); 
}
  establecerModelo(nuevoModelo) { 
    this.modelo = nuevoModelo; 
    console.log(`Modelo actualizado: ${this.modelo}`); 
}
}

class Moto extends Vehiculo {
  propietario; modelo; nivelAceite; velocidadMaxima;

  constructor(propietario, modelo) {
    super("XYZ987", 0, "Yamaha", "Negro", true, 1113333);
    this.propietario = propietario;
    this.modelo = modelo;
    this.nivelAceite = 4.5;
    this.velocidadMaxima = 120.0;
  }

  conducir() { 
    console.log("Moto prendiendo motores"); 
  }
  mostrarInfoMoto() { 
    console.log(`Moto de ${this.propietario} | Modelo ${this.modelo}`); 
  }

  cambiarNivelAceite(nuevo) { 
    this.nivelAceite = Number(nuevo)||this.nivelAceite; 
    console.log(`Aceite: ${this.nivelAceite}`); 
}
  setVelocidadMaxima(v) { 
    this.velocidadMaxima = Number(v)||this.velocidadMaxima; 
    console.log(`VMax: ${this.velocidadMaxima}`); 
  }
}

class Bus extends Vehiculo {
  colorPublico; tipoDeBus; tipoDeRuta; #tieneBaños; #tienePantallas; capacidadPasajeros;

  constructor(color, tipoDeBus, tipoDeRuta, capacidadPasajeros) {
    super("BUS001", 0, "Comotor", color, true, 1234332);
    this.colorPublico = color;
    this.tipoDeBus = tipoDeBus;
    this.tipoDeRuta = tipoDeRuta;
    this.capacidadPasajeros = capacidadPasajeros;
    this.#tieneBaños = true;
    this.#tienePantallas = false;
  }

  conducir() { 
    console.log("Bus  empezamos la ruta"); 
  }
  mostrarInfoBus() { 
    console.log(`Bus ${this.tipoDeBus} ${this.colorPublico} | Cap: ${this.capacidadPasajeros}`); 
}

 
  setCapacidadPasajeros(n) { 
    this.capacidadPasajeros = Number(n)||this.capacidadPasajeros; 
    console.log(`Capacidad: ${this.capacidadPasajeros}`); 
}
  setPantallas(estado) { 
    this.#tienePantallas = !!estado; 
    console.log(`Pantallas: ${this.#tienePantallas?"Sí":"No"}`);
  }
}

class Camion extends Vehiculo {
  propietario; modelo; capacidadCarga; #tieneRemolque;

  constructor(propietario, modelo) {
    super("CARGA77", 0, "Mercedes-Benz", "Azul", true, 223344);
    this.propietario = propietario;
    this.modelo = modelo;
    this.#tieneRemolque = false;
    this.capacidadCarga = 20000.0;
  }

  conducir() { 
    console.log("Camión preparando carga"); 
  }
  mostrarInfoCamion() { 
    console.log(`Camión de ${this.propietario} | Modelo ${this.modelo}`); 
}


  setCapacidadCarga(kg) { 
    this.capacidadCarga = Number(kg)||this.capacidadCarga; console.log(`Carga: ${this.capacidadCarga} kg`); 
}
  setRemolque(estado) { 
    this.#tieneRemolque = !!estado; console.log(`Remolque: ${this.#tieneRemolque?"Sí":"No"}`); 
}
}

(function main() {
  const miCarro = new Carro("Juan Perez", 2025);
  const miMoto  = new Moto("Ana Gomez", 2014);
  const miBus   = new Bus("Amarillo", "Urbano", "Ciudad", 50);
  const miCamion= new Camion("Carlos Lopez", 2018);

  console.log(`el carro es de ${miCarro.propietario}`);
  console.log(`la moto es de ${miMoto.propietario}`);
  console.log(`el bus es de color ${miBus.colorPublico}`);
  console.log(`el camión es modelo ${miCamion.modelo}`);
  
})();
