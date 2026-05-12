public abstract class Vehiculo {

    private double torque;
    private int numLlantas;
    private String marca;
    private double consumoConbustible;
    private String modelo;
    private String placa;
    private double aceleracion;


    public Vehiculo(double torque, int numLlantas, String marca, String modelo, String placa) {
        this.torque = torque;
        this.numLlantas = numLlantas;
        this.marca = marca;

        this.modelo = modelo;
        this.placa = placa;

    }


    public abstract double calcularAceleracion();
    public abstract double calcularConsumo();

    public String getPlaca() {return placa;}
    public void setPlaca(String placa) {this.placa = placa;}
    public String getModelo() {return modelo;}
    public void setModelo(String modelo) {this.modelo = modelo;}
    public double getConsumoConbustible() {return consumoConbustible;}
    public void setConsumoConbustible(double consumoConbustible) {this.consumoConbustible = consumoConbustible;}
    public String getMarca() {return marca;}
    public void setMarca(String marca) {this.marca = marca;}
    public int getNumLlantas() {return numLlantas;}
    public void setNumLlantas(int numLlantas) {this.numLlantas = numLlantas;}
    public double getTorque() {return torque;}
    public void setTorque(double torque) {this.torque = torque;}
    public double getAceleracion() {return aceleracion;}
    public void setAceleracion(double aceleracion) {this.aceleracion = aceleracion;}

    @Override
    public String toString(){

        return "Placa: " + placa+
                "Marca: " + marca+
                "Modelo" + modelo +
                "Numero Llanas: " + numLlantas +
                "Aceleracion : " + aceleracion +
                " Consumo comb:" + consumoConbustible + '\n';
    }
}
