package service;

import java.util.ArrayList;
import java.util.List;
import model.*;
import util.InputUtil;

public class RefugioService {

    private List<Cliente> clientes = new ArrayList<>();

    public void iniciar() {
        boolean salir = false;

        while(!salir){
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1. Crear cliente");
            System.out.println("2. Registrar mascota");
            System.out.println("3. Ver clientes y mascotas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            int op = InputUtil.leerInt();

            switch(op){
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 0 -> salir = true;
                default -> System.out.println("Opcion invalida");
            }
        }
    }

    private void crearCliente(){
        System.out.print("Nombre cliente: ");
        String nombre = InputUtil.leerTexto();

        clientes.add(new Cliente(nombre));
        System.out.println("Cliente registrado.");
    }

    private void registrarMascota(){

        if(clientes.isEmpty()){
            System.out.println("Primero registre un cliente.");
            return;
        }

        for(int i=0;i<clientes.size();i++){
            System.out.println((i+1)+". "+clientes.get(i).getNombre());
        }

        System.out.print("Seleccione cliente: ");
        int indice = InputUtil.leerInt()-1;

        if(indice < 0 || indice >= clientes.size()){
            System.out.println("Cliente invalido.");
            return;
        }

        Cliente cliente = clientes.get(indice);

        System.out.println("1. Perro");
        System.out.println("2. Gato");
        System.out.print("Tipo: ");
        int tipo = InputUtil.leerInt();

        System.out.print("Nombre mascota: ");
        String nombre = InputUtil.leerTexto();

        System.out.print("Edad: ");
        int edad = InputUtil.leerInt();

        Mascota mascota;

        if(tipo == 1){
            mascota = new Perro(nombre, edad);
        }else if(tipo == 2){
            mascota = new Gato(nombre, edad);
        }else{
            System.out.println("Tipo invalido.");
            return;
        }

        cliente.agregarMascota(mascota);
        System.out.println("Mascota registrada.");
    }

    private void mostrarDatos(){

        if(clientes.isEmpty()){
            System.out.println("No hay clientes.");
            return;
        }

        for(Cliente c : clientes){

            System.out.println("\nCliente: " + c.getNombre());

            if(c.getMascotas().isEmpty()){
                System.out.println("Sin mascotas.");
            }else{
                for(Mascota m : c.getMascotas()){
                    m.mostrarInfo();
                    m.hacerSonido();
                }
            }
        }
    }
}
