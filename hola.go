package main

import (
	"fmt"
)

/*
En Go no hay clases ni herencia tradicional
Usamos:
struct para datos
métodos con receptores
embedding composición para heredar campos y métodos
interfaces para métodos abstractos y polimorfismo
*/

type Vehiculo struct {
	placa         string
	marca         string
	color         string
	papeles       bool
	reparaciones  int
	precio        float64
	kilometraje   float32
}

func (v *Vehiculo) setColor(nuevo string) {
	 v.color = nuevo
}
func (v *Vehiculo) setPrecio(p float64)   {
	 v.precio = p 
	}
func (v Vehiculo) getKilometraje() float32 { 
	return v.kilometraje 
}

type Conducible interface {
	Conducir()
}

type Carro struct {
	Vehiculo

	Propietario          string
	Modelo               int
	MantenimientoAnual   float64
	tieneAireAcondicionado bool
	nivelSuspension      float32
}

func NewCarro(propietario string, modelo int) *Carro {
	return &Carro{
		Vehiculo: Vehiculo{
			placa:        "123trd",
			reparaciones: 0,
			marca:        "Toyota",
			color:        "Rojo",
			papeles:      true,
			kilometraje:  122223.0,
		},
		Propietario:            propietario,
		Modelo:                 modelo,
		tieneAireAcondicionado: true,
		nivelSuspension:        5.5,
		MantenimientoAnual:     500000,
	}
}

func (c *Carro) Conducir() {
	fmt.Println("Prendiendo motores")
}

func (c *Carro) CambiarColor(nuevoColor string) {
	c.setColor(nuevoColor)
	fmt.Printf("El color del carro ahora es %s.\n", c.color)
}

func (c *Carro) EstablecerPrecio(nuevoPrecio float64) {
	c.setPrecio(nuevoPrecio)
	fmt.Printf("El precio del carro es ahora %.2f.\n", c.precio)
}

func (c *Carro) ActualizarPropietario(nuevoPropietario string) {
	c.Propietario = nuevoPropietario
	fmt.Printf("Nuevo propietario: %s\n", c.Propietario)
}

func (c *Carro) MostrarKilometraje() {
	fmt.Printf("El kilometraje actual del carro es %.0f km.\n", c.getKilometraje())
}


type Moto struct {
	Vehiculo

	Propietario     string
	Modelo          int
	NivelAceite     float32
	VelocidadMaxima float64
}

func NewMoto(propietario string, modelo int) *Moto {
	return &Moto{
		Vehiculo: Vehiculo{
			placa:        "123trd",
			reparaciones: 0,
			marca:        "Yamaha",
			color:        "Negro",
			papeles:      true,
			kilometraje:  9113333.0,
		},
		Propietario:     propietario,
		Modelo:          modelo,
		NivelAceite:     4.5,
		VelocidadMaxima: 120.0,
	}
}

func (m *Moto) Conducir() {
	fmt.Println("Prendiendo motores")
}

func (m *Moto) CambiarNivelAceite(nuevoNivel float32) {
	m.NivelAceite = nuevoNivel
	fmt.Printf("Nivel de aceite actualizado a %.1fL.\n", m.NivelAceite)
}

func (m *Moto) MostrarInfoMoto() {
	fmt.Printf("Moto Modelo: %d, Propietario: %s, Velocidad Máxima: %.1f\n",
		m.Modelo, m.Propietario, m.VelocidadMaxima)
}

type Bus struct {
	Vehiculo

	Color           string
	TipoDeBus       string
	TipoDeRuta      string
	tieneBanos      bool
	tienePantallas  bool
	capacidadPasajeros float32
}

func NewBus(color, tipoDeBus, tipoDeRuta string, capacidadPasajeros float32) *Bus {
	return &Bus{
		Vehiculo: Vehiculo{
			placa:        "123trd",
			reparaciones: 0,
			marca:        "comotor",
			color:        color,
			papeles:      true,
			kilometraje:  1234332.0,
		},
		Color:              color,
		TipoDeBus:          tipoDeBus,
		TipoDeRuta:         tipoDeRuta,
		capacidadPasajeros: capacidadPasajeros,
		tieneBanos:         false,
		tienePantallas:     false,
	}
}

func (b *Bus) Conducir() {
	fmt.Println("Empezamos la ruta")
}

func (b *Bus) ActualizarTipoRuta(nuevaRuta string) {
	b.TipoDeRuta = nuevaRuta
	fmt.Printf("El tipo de ruta es ahora: %s.\n", b.TipoDeRuta)
}

func (b *Bus) CambiarPantallas(estado bool) {
	b.tienePantallas = estado
	if b.tienePantallas {
		fmt.Println("Pantallas del bus: Sí")
	} else {
		fmt.Println("Pantallas del bus: No")
	}
}

func (b *Bus) MostrarInfoBus() {
	fmt.Printf("Bus de color %s, tipo %s, capacidad %.0f pasajeros.\n",
		b.Color, b.TipoDeBus, b.capacidadPasajeros)
}


type Camion struct {
	Vehiculo

	propietario   string
	modelo        int
	capacidadCarga float64
	tieneRemolque bool
}

func NewCamion(propietario string, modelo int) *Camion {
	return &Camion{
		Vehiculo: Vehiculo{
			placa:        "123trd",
			reparaciones: 0,
			marca:        "Mercedes-Benz",
			color:        "Azul",
			papeles:      true,
			kilometraje:  223344.0,
		},
		propietario:    propietario,
		modelo:         modelo,
		tieneRemolque:  false,
		capacidadCarga: 20000.0,
	}
}

func (c *Camion) Conducir() {
	fmt.Println("Preparando carga")
}

func (c *Camion) EstablecerCapacidadCarga(nuevaCapacidad float64) {
	c.capacidadCarga = nuevaCapacidad
	fmt.Printf("La capacidad de carga es ahora %.0f kg.\n", c.capacidadCarga)
}

func (c *Camion) ActivarRemolque(estado bool) {
	c.tieneRemolque = estado
	if c.tieneRemolque {
		fmt.Println("El camión tiene remolque.")
	} else {
		fmt.Println("El camión no tiene remolque.")
	}
}

func (c *Camion) MostrarInfoCamion() {
	fmt.Printf("Camión de modelo %d, propietario: %s, capacidad de carga: %.0f kg.\n",
		c.modelo, c.propietario, c.capacidadCarga)
}

func (c *Camion) RealizarInspeccion() {
	fmt.Println("El camión ha pasado la inspección técnica.")
}

func main() {
	miCarro := NewCarro("Juan Perez", 2020)
	miCarro.Conducir()

	miMoto := NewMoto("Ana Gomez", 2024)
	miMoto.Conducir()

	miBus := NewBus("Amarillo", "Urbano", "Ciudad", 50)
	miBus.Conducir()

	miCamion := NewCamion("Carlos Lopez", 2018)
	miCamion.Conducir()
}
