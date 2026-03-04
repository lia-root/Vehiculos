import java.util.Map;
import java.util.Scanner;

public class Furgoneta extends Vehiculo{
    private int carga;
    private int volumen;

    public void setCarga(){
        IO.println("Kg. de carga:");
        Scanner scannercarga = new Scanner(System.in);
        String carga = scannercarga.nextLine();
        this.carga = Integer.parseInt(carga);
    }
    public void setVolumen(){
        IO.println("Volumen:");
        Scanner scannervolumen = new Scanner(System.in);
        String volumen = scannervolumen.nextLine();
        this.volumen = Integer.parseInt(volumen);
    }
    public int getCarga(){return this.carga;}
    public int getVolumen(){return this.volumen;}

    public  void setAtributos(){
        super.setAtributos();
        setCarga();
        setVolumen();
    }

    public Map<String, Object> getAtributos(){
        IO.println("Datos Atributos: ");
        super.getAtributos();
        datos.put("carga",getCarga());
        datos.put("volumen",getVolumen());

        IO.println("Carga:" + datos.get("carga"));
        IO.println("Volumen:" +datos.get("volumen"));

        return this.datos;
    }
}
