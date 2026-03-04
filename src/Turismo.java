import java.util.Map;
import java.util.Scanner;

public class Turismo extends Vehiculo{

    private int puertas;
    private boolean marchaAutomatica;

    public void setPuertas(){
        IO.println("Numero de puertas:");
        Scanner scannerPuertas = new Scanner(System.in);
        String puertas = scannerPuertas.nextLine();
        this.puertas = Integer.parseInt(puertas);
    }

    public void setMarchaAutomatica(){
        IO.println("La marcha del auto es automatica:(si/no)");
        Scanner scannermarcha = new Scanner(System.in);
        String marcha = scannermarcha.nextLine();
        this.marchaAutomatica = (marcha.equals("si")) ? true : false;
    }

    public int getPuertas(){return this.puertas;}
    public boolean getMarchaAutomatica(){return this.marchaAutomatica;}

    public  void setAtributos(){
        super.setAtributos();
        setPuertas();
        setMarchaAutomatica();
    }

    public Map<String, Object> getAtributos(){
        IO.println("Datos Turismo: ");
        super.getAtributos();
        datos.put("puertas",getPuertas());
        datos.put("marchaAutomatica",getMarchaAutomatica());

        IO.println("Puertas:" +datos.get("puertas"));
        IO.println("Marcha:" +datos.get("marchaAutomatica"));

        return this.datos;
    }
}
