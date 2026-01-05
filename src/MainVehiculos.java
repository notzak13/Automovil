package intefaz;

import negocio.Propietario;
import negocio.Vehiculo;
import util.Util;

import java.util.List;
import java.util.Scanner;

public class MainVehiculos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Util u = new Util();
        int opcion;

        do {
            u.menu();
            System.out.print("Ingrese opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Cedula: ");
                    String ced = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    System.out.print("Telefono: ");
                    String tel = sc.nextLine();
                    u.agrgarPropietario(ced, nom, tel);
                    break;

                case 2:
                    System.out.print("Cedula propietario: ");
                    String cedAuto = sc.nextLine();
                    Propietario pAuto = u.buscarPropietario(cedAuto);
                    if (pAuto == null) {
                        System.out.println("Propietario no existe.");
                        break;
                    }
                    System.out.print("Marca: ");
                    String marcaA = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modeloA = sc.nextLine();
                    System.out.print("Año: ");
                    int anioA = sc.nextInt(); sc.nextLine();
                    System.out.print("Tipo automovil: ");
                    String tipo = sc.nextLine();
                    System.out.print("Traccion: ");
                    String traccion = sc.nextLine();

                    u.agregarAutomovil(marcaA, modeloA, anioA, pAuto, tipo, traccion);
                    break;

                case 3:
                    System.out.print("Cedula propietario: ");
                    String cedMoto = sc.nextLine();
                    Propietario pMoto = u.buscarPropietario(cedMoto);
                    if (pMoto == null) {
                        System.out.println("Propietario no existe.");
                        break;
                    }
                    System.out.print("Marca: ");
                    String marcaM = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modeloM = sc.nextLine();
                    System.out.print("Año: ");
                    int anioM = sc.nextInt(); sc.nextLine();
                    System.out.print("Altura: ");
                    int altura = sc.nextInt(); sc.nextLine();
                    System.out.print("Encendido: ");
                    String enc = sc.nextLine();

                    u.agregarMoto(marcaM, modeloM, anioM, pMoto, altura, enc);
                    break;

                case 4:
                    System.out.println(u.listarPropietarios());
                    break;

                case 5:
                    System.out.println(u.listarVehiculos());
                    break;

                case 6:
                    System.out.print("Cedula propietario: ");
                    String cedMat = sc.nextLine();
                    System.out.print("Marca vehiculo: ");
                    String marcaMat = sc.nextLine();
                    System.out.print("Año vehiculo: ");
                    int anioMat = sc.nextInt(); sc.nextLine();

                    int res = u.matricular(cedMat, marcaMat, anioMat);
                    if (res != -1) {
                        System.out.println("Vehiculo matriculado correctamente. Valor: " + res);
                    } else {
                        System.out.println("No se pudo matricular el vehiculo.");
                    }
                    break;

                case 7:
                    System.out.print("Marca a buscar: ");
                    String marcaBus = sc.nextLine();
                    List<Vehiculo> lista = u.buscarVehiculoMarca(marcaBus);
                    if (lista.isEmpty()) {
                        System.out.println("No existen vehiculos de esa marca.");
                    } else {
                        for (Vehiculo v : lista) {
                            System.out.println(v);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 8);
    }
}