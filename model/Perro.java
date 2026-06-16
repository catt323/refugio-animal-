package model;
import interfaces.Adoptable;
import interfaces.Entrenable;
public class Perro extends Mascota implements Adoptable, Entrenable{
    public Perro(String nombre,int edad){ super(nombre,edad); }
    public void hacerSonido(){ System.out.println(nombre + " dice: Guau"); }
    public String datosAdopcion(){ return "Perro " + nombre + " listo para adopcion"; }
    public void entrenar(){ System.out.println(nombre + " ha sido entrenado"); }
}
