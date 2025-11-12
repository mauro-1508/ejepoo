
public abstract class Vehiculo {
    protected String placa;
    protected String marca;
    protected String color;
    protected boolean papeles;
    protected int reparaciones;
    protected double precio;
    protected float kilometraje;

    public Vehiculo(String placa, int reparaciones, String marca, String color,
                    boolean papeles, float kilometraje, double precio) {
        this.placa = placa;
        this.reparaciones = reparaciones;
        this.marca = marca;
        this.color = color;
        this.papeles = papeles;
        this.kilometraje = kilometraje;
        this.precio = precio;
    }


    public void setColor(String color) { 
        this.color = color; 
    }
    public void setPrecio(double precio) { 
        this.precio = precio; 
    }
    public float getKilometraje() { 
        return kilometraje; 
    }

    public abstract void conducir();
}

class Carro extends Vehiculo {
    public String propietario;
    public int modelo;
    public double mantenimientoAnual;
    private boolean tieneAireAcondicionado;
    private float nivelSuspension;

    public Carro(String placa, String marca, String color, boolean papeles,
                 float kilometraje, int reparaciones, double precio,
                 String propietario, int modelo, float nivelSuspension,
                 double mantenimientoAnual, boolean tieneAireAcondicionado)
        {
        super(placa, reparaciones, marca, color, papeles, kilometraje, precio);
        this.propietario = propietario;
        this.modelo = modelo;
        this.nivelSuspension = nivelSuspension;
        this.mantenimientoAnual = mantenimientoAnual;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    @Override
    public void conducir() {
        System.out.println("Carro Prendiendo motores");
    }

    public void CambiarColor(String nuevoColor) {
        setColor(nuevoColor);
        System.out.println("El color del carro ahora es " + color);
    }

    public void EstablecerPrecio(double nuevoPrecio) {
        setPrecio(nuevoPrecio);
        System.out.println("El precio del carro es ahora " + precio);
    }

    public void ActualizarPropietario(String nuevoPropietario) {
        propietario = nuevoPropietario;
        System.out.println("Nuevo propietario: " + propietario);
    }

    public void MostrarKilometraje() {
        System.out.println("El kilometraje actual del carro es " + kilometraje );
    }
}

class Moto extends Vehiculo {
    public String propietario;
    public int modelo;
    public float nivelAceite;
    public double velocidadMaxima;

    public Moto(String placa, String marca, String color, boolean papeles,
                float kilometraje, int reparaciones, double precio,
                String propietario, int modelo, float nivelAceite, double velocidadMaxima) {
        super(placa, reparaciones, marca, color, papeles, kilometraje, precio);
        this.propietario = propietario;
        this.modelo = modelo;
        this.nivelAceite = nivelAceite;
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public void conducir() {
        System.out.println("Moto Prendiendo motores");
    }

    public void CambiarNivelAceite(float nuevoNivel) {
        nivelAceite = nuevoNivel;
        System.out.println("Nivel de aceite actualizado a " + nivelAceite );
    }

    public void MostrarInfoMoto() {
        System.out.println("Moto Modelo: " + modelo + ", Propietario: " + propietario +
                ", Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}

class Bus extends Vehiculo {
    public String colorPublico; 
    public String tipoDeBus;
    public String tipoDeRuta;
    private boolean tieneBanos;
    private boolean tienePantallas;
    private float capacidadPasajeros;

    public Bus(String placa, String marca, String color, boolean papeles,
               float kilometraje, int reparaciones, double precio,
               String tipoDeBus, String tipoDeRuta, boolean tieneBanos,
               boolean tienePantallas, float capacidadPasajeros) {
        super(placa, reparaciones, marca, color, papeles, kilometraje, precio);
        this.colorPublico = color;
        this.tipoDeBus = tipoDeBus;
        this.tipoDeRuta = tipoDeRuta;
        this.capacidadPasajeros = capacidadPasajeros;
        this.tieneBanos = tieneBanos;
        this.tienePantallas = tienePantallas;
    }

    @Override
    public void conducir() {
        System.out.println("Bus Empezamos la ruta");
    }

    public void ActualizarTipoRuta(String nuevaRuta) {
        tipoDeRuta = nuevaRuta;
        System.out.println("El tipo de ruta es ahora: " + tipoDeRuta);
    }

    public void CambiarPantallas(boolean estadoPantallas) {
        tienePantallas = estadoPantallas;
        System.out.println("Pantallas del bus: " + (tienePantallas ? "Sí" : "No"));
    }

    public void MostrarInfoBus() {
        System.out.println("Bus de color " + colorPublico + ", tipo " + tipoDeBus +
                ", capacidad " + capacidadPasajeros + " pasajeros.");
    }
}


class Camion extends Vehiculo {
    public String propietario;
    public int modelo;
    public double capacidadCarga;
    private boolean tieneRemolque;

    public Camion(String placa, String marca, String color, boolean papeles,
                  float kilometraje, int reparaciones, double precio,
                  String propietario, int modelo, double capacidadCarga, boolean tieneRemolque) {
        super(placa, reparaciones, marca, color, papeles, kilometraje, precio);
        this.propietario = propietario;
        this.modelo = modelo;
        this.capacidadCarga = capacidadCarga;
        this.tieneRemolque = tieneRemolque;
    }

    @Override
    public void conducir() {
        System.out.println("Camion Preparando carga");
    }

    public void EstablecerCapacidadCarga(double nuevaCapacidad) {
        capacidadCarga = nuevaCapacidad;
        System.out.println("La capacidad de carga es ahora " + capacidadCarga + " kg.");
    }

    public void ActivarRemolque(boolean estadoRemolque) {
        tieneRemolque = estadoRemolque;
        System.out.println("El camión " + (tieneRemolque ? "tiene" : "no tiene") + " remolque.");
    }

    public void MostrarInfoCamion() {
        System.out.println("Camión modelo " + modelo + ", propietario: " + propietario +
                ", capacidad de carga: " + capacidadCarga + " kg.");
    }

    public void RealizarInspeccion() {
        System.out.println("El camión ha pasado la inspección técnica.");
    }
}


class DatosVehiculo {

    public static void main(String[] args) {
        Carro miCarro = new Carro(
                "ABC123", "Toyota", "Rojo", true,
                15230.5f, 1, 68000_000, 
                "Juan Perez", 2020, 0.7f, 1_500_000, true
        );
        miCarro.conducir();
        miCarro.CambiarColor("Azul");
        miCarro.EstablecerPrecio(70000_000);
        miCarro.MostrarKilometraje();

        Moto miMoto = new Moto(
                "XYZ45D", "Yamaha", "Negro", true,
                8030.0f, 0, 18_000_000,
                "Ana Gomez", 2019, 1.2f, 160.0
        );
        miMoto.conducir();
        miMoto.CambiarNivelAceite(1.0f);
        miMoto.MostrarInfoMoto();


        Bus miBus = new Bus(
                "BUS900", "Chevrolet", "Amarillo", true,
                120_000f, 4, 350_000_000,
                "Urbano", "Ciudad", true, false, 50f
        );
        miBus.conducir();
        miBus.CambiarPantallas(true);
        miBus.MostrarInfoBus();

        Camion miCamion = new Camion(
                "CMN777", "Volvo", "Blanco", true,
                250_500f, 3, 420_000_000,
                "Carlos Lopez", 2018, 20_000.0, false
        );
        miCamion.conducir();
        miCamion.EstablecerCapacidadCarga(22_500.0);
        miCamion.ActivarRemolque(true);
        miCamion.MostrarInfoCamion();
        miCamion.RealizarInspeccion();
    }
}
