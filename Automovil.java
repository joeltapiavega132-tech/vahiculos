public class Automovil extends Vehiculo{

    private  double cilindraje;
    private int numPasajeros;

    public Automovil(double torque, String marca, String modelo, String placa, double cilindraje, int numPasajeros) {
        super(torque, 4, marca, modelo, placa);
        this.cilindraje = cilindraje;
        this.numPasajeros = numPasajeros;
    }

    public double getCilindraje() {return cilindraje;}
    public void setCilindraje(double cilindraje) {this.cilindraje = cilindraje;}
    public int getNumPasajeros() {return numPasajeros;}
    public void setNumPasajeros(int numPasajeros) {this.numPasajeros = numPasajeros;}

    @Override
    public double calcularAceleracion() {

        double aceleracion = cilindraje / getTorque() *2;
        setAceleracion(aceleracion);
        return getAceleracion();
    }

    @Override
    public double calcularConsumo() {
        double consumo =  calcularAceleracion() * numPasajeros;
        setConsumoConbustible(consumo);
        return  getConsumoConbustible();
    }
}
