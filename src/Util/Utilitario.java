package Util;
import Negocio.Automovil;
import Negocio.Motocicleta;
import Negocio.Propietario;
import Negocio.Vehiculo;

import java.util.ArrayList;
import java.util.List;
public class Utilitario {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;
    public Utilitario() {
        propietarios = new ArrayList<>();
        vehiculos = new ArrayList<>();
    }
    public void agregarDuenio(String cedula, String nombre, String telefono) {
        Propietario p = buscarDuenio(cedula);
        if (p == null){
            propietarios.add(new Propietario(cedula, nombre, telefono));
        }else {
            System.out.println("Esa cedula ya existe");
        }

    }
    public void agregarAutomovil(String marca, String modelo, int anio, Propietario duenio, String tipo, String traccion){
        vehiculos.add(new Automovil(marca, modelo, anio, duenio, tipo, traccion));
    }
    public void agregarMotocicleta(String marca, String modelo, int anio, Propietario duenio, double altura, String encendido){
        vehiculos.add(new Motocicleta(marca, modelo, anio, duenio, altura, encendido));
    }
    public List<Vehiculo> buscarVehiculosMarca(String marca){
        List<Vehiculo> lista = new ArrayList<>();
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equals(marca)){
                lista.add(v);
            }
        }
        return lista;
    }
    public String listaPropietarios(){
        String lista = "";
        for (Propietario p: propietarios){
            lista+= p;
            lista+="\n";
        }
        return lista;
    }
    public StringBuilder listaVehiculos(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            sb.append(v);
            sb.append("\n");
        }
        return sb;
    }
    public StringBuilder listaMotos(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Motocicleta) {
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb;
    }
    public StringBuilder buscarMotomarca(String marca){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Motocicleta &&  v.getMarca().equalsIgnoreCase(marca)) {
                Motocicleta m = (Motocicleta)v;
                sb.append("\nPropietario: "+m.getDuenio().getNombre());
                sb.append("\nModelo: " +m.getModelo());
                sb.append("\nAnio: " +m.getAnio());
                sb.append("\nEncendido: " +m.getEncendido());
                sb.append("\n");
            }
        }
        return sb;
    }
    public StringBuilder listarAutomoviles(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Automovil) {
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb;
    }
    public Propietario buscarDuenio(String cedula){
        for(Propietario p: propietarios){
            if(p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    public int matricular (String marca, int anio, String cedula){
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equalsIgnoreCase(marca))
                if(v.getAnio()==anio)
                    if(v.getDuenio().getCedula().equals(cedula))
                        return v.matricular();

        }
        return 0;
    }

    public  void menu(){
        System.out.println("\n--------MENU GESTOR DE PROVEEDORES---------");
        System.out.println("1. Ingresar Propietarios");
        System.out.println("2. Agregar Automovil");
        System.out.println("3. Agregar Moto");
        System.out.println("4. Mostrar Vehiculos y Propietarios");
        System.out.println("5. Buscar Vehiculos x marca");
        System.out.println("6. Mostrar Automoviles");
        System.out.println("7. Mostrar Motos");
        System.out.println("8. Mostrar detalle Moto x marca (modelo, anio, encendido)");
        System.out.println("9. Matricular Vehiculo");
        System.out.println("10. Salir");
        System.out.println("Ingrese una opcion: ");
    }
}
