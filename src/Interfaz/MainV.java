package Interfaz;
import Negocio.Motocicleta;
import com.sun.source.tree.DoWhileLoopTree;
import Negocio.Propietario;
import Negocio.Vehiculo;
import Util.Utilitario;
import java.util.Scanner;
import java.util.List;

public class MainV {
    public static void main(String[] args) {
        Utilitario u = new Utilitario();
        Scanner sc = new Scanner(System.in);
        String cedula, nombre, telefono;
        String marca, modelo, tipo, traccion;
        int anio;
        double altura;
        String encendido;
        int opc;
        do{
            u.menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese el telefono: ");
                    telefono = sc.nextLine();
                    u.agregarDuenio(cedula,nombre,telefono);
                }break;
                case 2: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarDuenio(cedula);
                    if (p != null) {
                        System.out.println("Ingrese la marca: ");
                        marca = sc.nextLine();
                        System.out.println("Ingrese el modelo: ");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese tipo (color): ");
                        tipo = sc.nextLine();
                        System.out.println("Ingrese anio: ");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese traccion: ");
                        traccion = sc.nextLine();
                        u.agregarAutomovil(marca, modelo, anio, p, tipo, traccion);
                    }else{
                        System.out.println("Propietario no existe, por favor registrar");
                    }
                }break;
                case 3: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarDuenio(cedula);
                    if (p != null){
                        System.out.println("Ingrese la marca: ");
                        marca = sc.nextLine();
                        System.out.println("Ingrese el modelo: ");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese el anio: ");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese la altura: ");
                        altura = Double.parseDouble(sc.nextLine());
                        System.out.println("Ingrese encendido: ");
                        encendido = sc.nextLine();
                        u.agregarMotocicleta(marca, modelo, anio, p, altura, encendido);
                    } else {
                        System.out.println("Propietario no existe, por favor registrar");
                    }
                }break;
                case 4:{
                    if (u.listaVehiculos().length() == 0) {
                        System.out.println("No existen vehículos registrados.");
                    } else {
                        System.out.println("----Lista Propietarios----");
                        System.out.println(u.listaPropietarios());
                        System.out.println("----Lista Vehiculos----");
                        System.out.println(u.listaVehiculos());
                    }
                }break;
                case 5:{
                    if (u.listaVehiculos().length() == 0) {
                        System.out.println("No existen vehículos registrados.");
                    } else {
                        System.out.println("Ingrese la marca del vehiculo a buscar:");
                        marca = sc.nextLine();
                        List<Vehiculo> lista = u.buscarVehiculosMarca(marca);
                        if (lista.isEmpty()){
                            System.out.println("No se encontraron vehículos de la marca: " + marca);
                        } else {
                            System.out.println("Vehículos de marca " + marca + ":");
                            for (Vehiculo v : lista){
                                System.out.println(v);
                            }
                        }
                    }
                }break;
                case 6:{
                    if (u.listarAutomoviles().length() == 0) {
                        System.out.println("No existen automóviles registrados.");
                    } else {
                        System.out.println("----Lista de Automóviles----");
                        System.out.println(u.listarAutomoviles());
                    }
                }break;

                case 7:{
                    if (u.listaMotos().length() == 0) {
                        System.out.println("No existen motocicletas registradas.");
                    } else {
                        System.out.println("----Lista de Motocicletas----");
                        System.out.println(u.listaMotos());
                    }
                }break;

                case 8:{
                    if (u.listaMotos().length() == 0) {
                        System.out.println("No existen motocicletas registradas.");
                    } else {
                        System.out.println("Ingrese la marca de la moto:");
                        marca = sc.nextLine();

                        if (u.buscarMotomarca(marca).length() == 0) {
                            System.out.println("No hay motos registradas de esa marca, intente de nuevo");
                        } else {
                            System.out.println("\nMotocicletas encontradas:");
                            System.out.println(u.buscarMotomarca(marca));
                        }
                    }
                }break;

                case 9: {
                    // 1. Validar si NO hay vehículos registrados
                    if (u.listaVehiculos().length() == 0) {
                        System.out.println("No existen vehículos registrados. Registre uno antes de matricular.");
                        break;
                    }
                    System.out.println("Ingrese la marca: ");
                    marca = sc.nextLine();
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el anio: ");
                    anio = Integer.parseInt(sc.nextLine());
                    int valor = u.matricular(marca, anio, cedula);
                    if (valor != 0) {
                        System.out.println("Valor a pagar: " + valor);
                    }else{
                        System.out.println("No se encontro un vehiculo con esos datos");
                    }
                }break;

                case 10: {
                    System.out.println("Gracias por usar el programa :3");
                }break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opc != 10);
    }
}
