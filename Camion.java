public class Camion extends Vehiculo{

    private double tonelaje;

    public Camion(String placa, String marca, double torque, int numLlantas, String modelo, double tonelaje) {
        super(torque, numLlantas, marca, modelo, placa);
        this.tonelaje = tonelaje;
    }

    public double getTonelaje() {return tonelaje;}
    public void setTonelaje(double tonelaje) {this.tonelaje = tonelaje;}

    @Override
    public double calcularAceleracion() {
        Double aceleracion = getTorque() / tonelaje * 5;
        setAceleracion(aceleracion);
        return getAceleracion();
    }

    @Override
    public double calcularConsumo() {

        double consumo = calcularAceleracion() * tonelaje / 2;
        setConsumoConbustible(consumo);
        return getConsumoConbustible();
    }
}
