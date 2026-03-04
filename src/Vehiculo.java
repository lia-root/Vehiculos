import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Vehiculo {

    private String matricula;
    private String marca;
    private String modelo;
    private String color;
    private double tarifa;
    private boolean disponible;
    Map<String, Object> datos = new HashMap<>();

    public void settMatricula(){
        IO.println("Matricula de auto:");
        Scanner scannerMatricula= new Scanner(System.in);
        String matricula = scannerMatricula.nextLine();
        this.matricula = matricula;
    }
    public void setMarca(){
        IO.println("Marca de auto:");
        Scanner scannerMarca = new Scanner(System.in);
        String marca = scannerMarca.nextLine();
        this.marca = marca;
    }
    public void setModelo(){
        IO.println("Modelo de auto:");
        Scanner scannerModelo = new Scanner(System.in);
        String modelo = scannerModelo.nextLine();
        this.modelo = modelo;
    }
    public void setColor(){
        IO.println("Color de auto:");
        Scanner scannerColor = new Scanner(System.in);
        String color = scannerColor.nextLine();
        this.color = color;
    }
    public void setTarifa(double tarifa){
        this.tarifa = tarifa;
    }
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }

    public String getColor() {return this.color;}
    public String getMarca() {return this.marca;}
    public String getMatricula() {return this.matricula;}
    public String getModelo() {return this.modelo;}
    public double getTarifa(){return this.tarifa;}
    public boolean getDisponible(){return this.disponible;}

    public  void setAtributos(){
        IO.println("Registrando nuev@ vehiculo tipo: " + this.getClass().getSimpleName());
        settMatricula();
        setColor();
        setMarca();
        setModelo();
        IO.println("Tarifa de auto:");
        Scanner scannert = new Scanner(System.in);
        String t1 = scannert.nextLine();
        setTarifa(Double.parseDouble(t1));
        setDisponible(true);
    }
    public Map<String, Object> getAtributos(){
        datos.put("matricula",getMatricula());
        datos.put("marca",getMarca());
        datos.put("modelo",getModelo());
        datos.put("color",getColor());
        datos.put("tarifa",getTarifa());
        datos.put("disponible",getDisponible());

        IO.println("Matricula:" +datos.get("matricula"));
        IO.println("Marca:" +datos.get("marca"));
        IO.println("Modelo:" +datos.get("modelo"));
        IO.println("Color:" +datos.get("color"));
        IO.println("Tarifa:" +datos.get("tarifa"));
        String mensaje = (getDisponible()) ? "Disponible" : "No disponible";
        IO.println("Disponible:" +mensaje);

        return this.datos;
    }

}

