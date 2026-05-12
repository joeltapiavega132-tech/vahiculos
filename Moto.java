public class Moto extends Vehiculo{

    private double cilindraje;

    public Moto(double torque, int numLlantas, String marca, double consumoConbustible, String modelo, String placa, double aceleracion, double cilindraje) {
        super(torque, 2, marca, modelo, placa);
        this.cilindraje = cilindraje;
    }

    @Override
    public double calcularAceleracion() {
        Double aceleracion = getAceleracion() + cilindraje *3;
        setAceleracion(aceleracion);
        return getAceleracion();
    }

    @Override
    public double calcularConsumo() {
        double consumo = calcularAceleracion() *2;
        setConsumoConbustible(consumo);
        return getConsumoConbustible();
    }
}
