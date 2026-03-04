import java.util.Map;
import java.util.Scanner;

public class Deportivo extends Vehiculo{
    private int cilindrada;


    public void setCilindrada(){
        IO.println("Numero de cilindros:");
        Scanner scannercilindros = new Scanner(System.in);
        String cilindros = scannercilindros.nextLine();
        this.cilindrada = Integer.parseInt(cilindros);
    }

    public int getCilindrada(){return this.cilindrada;}

    public  void setAtributos(){
        super.setAtributos();
        setCilindrada();
    }

    public Map<String, Object> getAtributos(){
        IO.println("Datos Deportivo: ");
        super.getAtributos();
        datos.put("cilindros",getCilindrada());

        IO.println("Cilindrada:" + datos.get("cilindros"));

        return this.datos;
    }
}
