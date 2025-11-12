using System;

public abstract class Vehiculo
{
    protected string placa;
    protected string marca;
    protected string color;
    protected bool papeles;
    protected int reparaciones;
    protected double precio;
    protected float kilometraje;

 
    public Vehiculo(string placa, int reparaciones, string marca, string color, bool papeles, float kilometraje)
    {
        this.placa = placa;
        this.reparaciones = reparaciones;
        this.marca = marca;
        this.color = color;
        this.papeles = papeles;
        this.kilometraje = kilometraje;
    }


    public abstract void conducir();
}

class Carro : Vehiculo
{

    public string Propietario { get; set; }
    public int Modelo { get; set; }
    public double MantenimientoAnual { get; set; }
    private bool tieneAireAcondicionado;
    private float nivelSuspension;

    public Carro(string propietario, int modelo) : base("123trd", 0, "Toyota", "Rojo", true, 122223f)
    {
        this.Modelo = modelo;
        this.Propietario = propietario;
        this.tieneAireAcondicionado = true;
        this.nivelSuspension = 5.5f;
        this.MantenimientoAnual = 500000;
    }

    
    public override void conducir()
    {
        Console.WriteLine("Prendiendo motores");
    }

    public void CambiarColor(string nuevoColor)
    {
        color = nuevoColor;
        Console.WriteLine($"El color del carro ahora es {color}.");
    }

    public void EstablecerPrecio(double nuevoPrecio)
    {
        precio = nuevoPrecio;
        Console.WriteLine($"El precio del carro es ahora {precio}.");
    }

    public void ActualizarPropietario(string nuevoPropietario)
    {
        Propietario = nuevoPropietario;
        Console.WriteLine($"Nuevo propietario: {Propietario}");
    }
    public void MostrarKilometraje()
    {
        Console.WriteLine($"El kilometraje actual del carro es {kilometraje} km.");
    }
}

class Moto : Vehiculo
{
   
    public string Propietario { get; set; }
    public int Modelo { get; set; }
    public float NivelAceite { get; set; }
    public double VelocidadMaxima { get; set; }

   
    public Moto(string propietario, int modelo) : base("123trd", 0, "Yamaha", "Negro", true, 9113333f)
    {
        this.Propietario = propietario;
        this.Modelo = modelo;
        this.NivelAceite = 4.5f;
        this.VelocidadMaxima = 120.0;
    }

    
    public override void conducir()
    {
        Console.WriteLine("Prendiendo motores");
    }

    public void CambiarNivelAceite(float nuevoNivel)
    {
        NivelAceite = nuevoNivel;
        Console.WriteLine($"Nivel de aceite actualizado a {NivelAceite}L.");
    }

    public void MostrarInfoMoto()
    {
        Console.WriteLine($"Moto Modelo: {Modelo}, Propietario: {Propietario}, Velocidad Máxima: {VelocidadMaxima}");
    }


}

class Bus : Vehiculo
{
  
    public string Color { get; set; }
    public string TipoDeBus { get; set; }
    public string TipoDeRuta { get; set; }
    private bool tieneBaños;
    private bool tienePantallas;
    private float capacidadPasajeros;

    public Bus(string color, string tipoDeBus, string tipoDeRuta, float capacidadPasajeros)
    : base("123trd", 0, "comotor", color, true, 1234332f)
    {
        this.Color = color;
        this.TipoDeBus = tipoDeBus;
        this.TipoDeRuta = tipoDeRuta;
        this.capacidadPasajeros = capacidadPasajeros;
        this.tieneBaños = false;
        this.tienePantallas = false;
    }

    public override void conducir()
    {
        Console.WriteLine("Empezamos la ruta...");
    }

    public void ActualizarTipoRuta(string nuevaRuta)
    {
        TipoDeRuta = nuevaRuta;
        Console.WriteLine($"El tipo de ruta es ahora: {TipoDeRuta}.");
    }

    public void CambiarPantallas(bool estadoPantallas)
    {
        tienePantallas = estadoPantallas;
        Console.WriteLine($"Pantallas del bus: {(tienePantallas ? "Sí" : "No")}");
    }

    public void MostrarInfoBus()
    {
        Console.WriteLine($"Bus de color {Color}, tipo {TipoDeBus}, capacidad {capacidadPasajeros} pasajeros.");
    }

}

class Camion : Vehiculo
{

    public string propietario { get; set; }
    public int modelo { get; set; }
    public double capacidadCarga { get; set; }
    private bool tieneRemolque;

    public Camion(string propietario, int modelo)
    : base("123trd", 0, "Mercedes-Benz", "Azul", true, 223344f)
    {
        this.propietario = propietario;
        this.modelo = modelo;
        this.tieneRemolque = false;
        this.capacidadCarga = 20000.0;
    }

   
    public override void conducir()
    {
        Console.WriteLine("Preparando carga...");
    }
    public void EstablecerCapacidadCarga(double nuevaCapacidad)
    {
        capacidadCarga = nuevaCapacidad;
        Console.WriteLine($"La capacidad de carga es ahora {capacidadCarga} kg.");
    }

    public void ActivarRemolque(bool estadoRemolque)
    {
        tieneRemolque = estadoRemolque;
        Console.WriteLine($"El camión {(tieneRemolque ? "tiene" : "no tiene")} remolque.");
    }

    public void MostrarInfoCamion()
    {
        Console.WriteLine($"Camión de modelo {modelo}, propietario: {propietario}, capacidad de carga: {capacidadCarga} kg.");
    }

    public void RealizarInspeccion()
    {
        Console.WriteLine("El camión ha pasado la inspección técnica.");
    }
}

class DatosVehiculo
{
    static void Main(string[] args)
    {
        Carro miCarro = new Carro("Juan Perez", 2020);
        miCarro.conducir();

        Moto miMoto = new Moto("Ana Gomez", 2019);
        miMoto.conducir();

        Bus miBus = new Bus("Amarillo", "Urbano", "Ciudad", 50);
        miBus.conducir();

        Camion miCamion = new Camion("Carlos Lopez", 2018);
        miCamion.conducir();
    }
}
