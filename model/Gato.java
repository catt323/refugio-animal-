package model;
import interfaces.Adoptable;
public class Gato extends Mascota implements Adoptable{
    public Gato(String nombre,int edad){ super(nombre,edad); }
    public void hacerSonido(){ System.out.println(nombre + " dice: Miau"); }
    public String datosAdopcion(){ return "Gato " + nombre + " disponible para adopcion"; }
}
