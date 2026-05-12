import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {


    private Scanner sc;
    private BufferedReader br;

    public Sistema() {
        this.sc = new Scanner(System.in);
        this.br = new BufferedReader(new InputStreamReader(System.in));
    }


    public void crearFigura(){
        System.out.println("Seleccione una opcion:");
        System.out.println("1.Crear Auto");
        System.out.println("2.Crear moto: ");
        System.out.println("3.Crear camion: ");
        System.out.print(">> ");
        int opc = sc.nextInt();

        switch (opc){
            case 1:
                try {
                    System.out.print("Ingrese el modelo del auto: ");
                    String modelo = br.readLine();
                    System.out.print("Ingrese la marca del auto: ");
                    String marca = br.readLine();
                    System.out.print("Ingrese la placa del auto: ");
                    String placa = br.readLine();
                    System.out.print("Ingrese el torque del auto: ");
                    Double torque = Double.parseDouble(br.readLine());
                    System.out.print("Ingrese el cilindraje del auto: ");
                    Double cilindraje = Double.parseDouble(br.readLine());
                    System.out.print("Ingrese el num de pasajeros del auto: ");
                    int numPasajeos = Integer.parseInt(br.readLine());

                    Automovil a1 = new Automovil(torque, marca, modelo, placa, cilindraje, numPasajeos);

                }catch (IOException e) {
                    System.out.println(e + "Error de lectura");
                }

                break;
            case 2:
                break;
            case 3:
                break;
            default:
                System.out.println("No existe la opción");
                break;
        }

    }


}