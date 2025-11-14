package org.example;

import org.example.DAO.AtraccionesDAO;
import org.example.DAO.EntradasDAO;
import org.example.DAO.UsoAtraccionesDAO;
import org.example.DAO.VisitantesDAO;
import org.example.DAO.AtraccionesDAOImpl;
import org.example.DAO.EntradasDAOImpl;
import org.example.DAO.UsoAtraccionesDAOImpl;
import org.example.DAO.VisitantesDAOImpl;

import org.example.Model.Atracciones;
import org.example.Model.Entradas;
import org.example.Model.UsoAtracciones;
import org.example.Model.Visitantes;

import org.example.Util.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenu Principal (Gestión Parque de Diversiones):");
            System.out.println("\nSeleccione la tabla que desea gestionar:");
            System.out.println("1. Tabla Visitantes");
            System.out.println("2. Tabla Atracciones");
            System.out.println("3. Tabla Entradas");
            System.out.println("4. Tabla Uso de Atracciones");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opción no válida. Por favor, ingrese un número.");
                scanner.nextLine();
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        VisitantesDAO visitantesDAO = new VisitantesDAOImpl(connection);
                        int opc;

                        do {
                            System.out.println("\nMenu - Visitantes:");
                            System.out.println("1. Registrar Visitante");
                            System.out.println("2. Leer Visitante");
                            System.out.println("3. Actualizar Visitante");
                            System.out.println("4. Eliminar Visitante");
                            System.out.println("5. Listar Visitantes");
                            System.out.println("0. Volver al menú principal");
                            System.out.print("Elige una opción: ");

                            if (!scanner.hasNextInt()) {
                                System.out.println("Entrada no válida.");
                                scanner.nextLine();
                                opc = -1;
                                continue;
                            }
                            opc = scanner.nextInt();
                            scanner.nextLine();

                            switch (opc) {
                                case 1: // Registrar
                                    System.out.print("ID_Visitante: ");
                                    int idVisitante = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Nombre: ");
                                    String nombre = scanner.nextLine();
                                    System.out.print("Edad: ");
                                    int edad = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Direccion: ");
                                    String direccion = scanner.nextLine();

                                    Visitantes visitante = new Visitantes(idVisitante, nombre, edad, direccion);
                                    visitantesDAO.crear(visitante);
                                    System.out.println("Visitante registrado.");
                                    break;

                                case 2: // Leer
                                    System.out.print("Ingrese el ID del visitante: ");
                                    int idLeer = scanner.nextInt();
                                    scanner.nextLine();
                                    Visitantes vis = visitantesDAO.leer(idLeer);
                                    if (vis != null) {
                                        System.out.println(vis);
                                    } else {
                                        System.out.println("Visitante no encontrado.");
                                    }
                                    break;

                                case 3: // Actualizar
                                    System.out.print("ID del Visitante a actualizar: ");
                                    int idActualizar = scanner.nextInt();
                                    scanner.nextLine();
                                    Visitantes visActualizar = visitantesDAO.leer(idActualizar);
                                    if (visActualizar != null) {
                                        System.out.print("Nuevo nombre: ");
                                        visActualizar.setNombre(scanner.nextLine());
                                        System.out.print("Nueva edad: ");
                                        visActualizar.setEdad(scanner.nextInt());
                                        scanner.nextLine();
                                        System.out.print("Nueva dirección: ");
                                        visActualizar.setDireccion(scanner.nextLine());
                                        visitantesDAO.actualizar(visActualizar);
                                        System.out.println("Visitante actualizado.");
                                    } else {
                                        System.out.println("Visitante no encontrado.");
                                    }
                                    break;

                                case 4: // Eliminar
                                    System.out.print("Id del visitante a eliminar: ");
                                    int idEliminar = scanner.nextInt();
                                    scanner.nextLine();
                                    visitantesDAO.eliminar(idEliminar);
                                    System.out.println("Visitante eliminado.");
                                    break;

                                case 5: // Listar
                                    List<Visitantes> listaVisitantes = visitantesDAO.listar();
                                    if (listaVisitantes.isEmpty()) {
                                        System.out.println("No hay visitantes registrados.");
                                    } else {
                                        System.out.println("--- Lista de Visitantes ---");
                                        for (Visitantes v : listaVisitantes) {
                                            System.out.println(v);
                                        }
                                    }
                                    break;

                                case 0:
                                    System.out.println("Volviendo al menú principal...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (opc != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 2:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        AtraccionesDAO atraccionesDAO = new AtraccionesDAOImpl(connection);
                        int opc1;

                        do {
                            System.out.println("\nMenu - Atracciones:");
                            System.out.println("1. Registrar Atracción");
                            System.out.println("2. Leer Atracción");
                            System.out.println("3. Actualizar Atracción");
                            System.out.println("4. Eliminar Atracción");
                            System.out.println("5. Listar Atracciones");
                            System.out.println("0. Volver al menú principal");
                            System.out.print("Elige una opción: ");

                            if (!scanner.hasNextInt()) {
                                System.out.println("Entrada no válida.");
                                scanner.nextLine();
                                opc1 = -1;
                                continue;
                            }
                            opc1 = scanner.nextInt();
                            scanner.nextLine();

                            switch (opc1) {
                                case 1: // Registrar
                                    System.out.print("ID_Atraccion: ");
                                    int idAtraccion = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Nombre: ");
                                    String nombre = scanner.nextLine();
                                    System.out.print("Descripción: ");
                                    String descripcion = scanner.nextLine();
                                    System.out.print("Altura Mínima (double): ");
                                    double alturaMinima = scanner.nextDouble();
                                    System.out.print("Precio (double): ");
                                    double precio = scanner.nextDouble();
                                    scanner.nextLine();

                                    Atracciones atraccion = new Atracciones(idAtraccion, nombre, descripcion, alturaMinima, precio);
                                    atraccionesDAO.crear(atraccion);
                                    System.out.println("Atracción registrada.");
                                    break;

                                case 2: // Leer
                                    System.out.print("Ingrese el ID de la atracción: ");
                                    int idLeer = scanner.nextInt();
                                    scanner.nextLine();
                                    Atracciones atr = atraccionesDAO.leer(idLeer);
                                    if (atr != null) {
                                        System.out.println(atr);
                                    } else {
                                        System.out.println("Atracción no encontrada.");
                                    }
                                    break;

                                case 3: // Actualizar
                                    System.out.print("ID de la Atracción a actualizar: ");
                                    int idActualizar = scanner.nextInt();
                                    scanner.nextLine();
                                    Atracciones atrActualizar = atraccionesDAO.leer(idActualizar);
                                    if (atrActualizar != null) {
                                        System.out.print("Nuevo nombre: ");
                                        atrActualizar.setNombre(scanner.nextLine());
                                        System.out.print("Nueva descripción: ");
                                        atrActualizar.setDescripcion(scanner.nextLine());
                                        System.out.print("Nueva Altura Mínima (double): ");
                                        atrActualizar.setAlturaMinima(scanner.nextDouble());
                                        System.out.print("Nuevo Precio (double): ");
                                        atrActualizar.setPrecio(scanner.nextDouble());
                                        scanner.nextLine();
                                        atraccionesDAO.actualizar(atrActualizar);
                                        System.out.println("Atracción actualizada.");
                                    } else {
                                        System.out.println("Atracción no encontrada.");
                                    }
                                    break;

                                case 4: // Eliminar
                                    System.out.print("Id de la atracción a eliminar: ");
                                    int idEliminar = scanner.nextInt();
                                    scanner.nextLine();
                                    atraccionesDAO.eliminar(idEliminar);
                                    System.out.println("Atracción eliminada.");
                                    break;

                                case 5: // Listar
                                    List<Atracciones> listaAtracciones = atraccionesDAO.listar();
                                    if (listaAtracciones.isEmpty()) {
                                        System.out.println("No hay atracciones registradas.");
                                    } else {
                                        System.out.println("--- Lista de Atracciones ---");
                                        for (Atracciones a : listaAtracciones) {
                                            System.out.println(a);
                                        }
                                    }
                                    break;

                                case 0:
                                    System.out.println("Volviendo al menú principal...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (opc1 != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 3:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        EntradasDAO entradasDAO = new EntradasDAOImpl(connection);
                        int opc2;

                        do {
                            System.out.println("\nMenu - Entradas:");
                            System.out.println("1. Registrar Entrada");
                            System.out.println("2. Leer Entrada");
                            System.out.println("3. Actualizar Entrada");
                            System.out.println("4. Eliminar Entrada");
                            System.out.println("5. Listar Entradas");
                            System.out.println("0. Volver al menú principal");
                            System.out.print("Elige una opción: ");

                            if (!scanner.hasNextInt()) {
                                System.out.println("Entrada no válida.");
                                scanner.nextLine();
                                opc2 = -1;
                                continue;
                            }
                            opc2 = scanner.nextInt();
                            scanner.nextLine();

                            switch (opc2) {
                                case 1: // Registrar
                                    System.out.print("ID_Entrada: ");
                                    int idEntrada = scanner.nextInt();
                                    System.out.print("ID_Visitante: ");
                                    int idVisitante = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Fecha (YYYY-MM-DD): ");
                                    LocalDate fecha = LocalDate.parse(scanner.nextLine());
                                    System.out.print("Hora (HH:MM:SS): ");
                                    LocalTime hora = LocalTime.parse(scanner.nextLine());
                                    System.out.print("Precio (double): ");
                                    double precio = scanner.nextDouble();
                                    scanner.nextLine();

                                    Entradas entrada = new Entradas(idEntrada, idVisitante, fecha, hora, precio);
                                    entradasDAO.crear(entrada);
                                    System.out.println("Entrada registrada.");
                                    break;

                                case 2: // Leer
                                    System.out.print("Ingrese el ID de la entrada: ");
                                    int idLeer = scanner.nextInt();
                                    scanner.nextLine();
                                    Entradas ent = entradasDAO.leer(idLeer);
                                    if (ent != null) {
                                        System.out.println(ent);
                                    } else {
                                        System.out.println("Entrada no encontrada.");
                                    }
                                    break;

                                case 3: // Actualizar
                                    System.out.print("ID de la Entrada a actualizar: ");
                                    int idActualizar = scanner.nextInt();
                                    scanner.nextLine();
                                    Entradas entActualizar = entradasDAO.leer(idActualizar);
                                    if (entActualizar != null) {
                                        System.out.print("Nuevo ID_Visitante: ");
                                        entActualizar.setIDVisitante(scanner.nextInt());
                                        scanner.nextLine();
                                        System.out.print("Nueva Fecha (YYYY-MM-DD): ");
                                        entActualizar.setFecha(LocalDate.parse(scanner.nextLine()));
                                        System.out.print("Nueva Hora (HH:MM:SS): ");
                                        entActualizar.setHora(LocalTime.parse(scanner.nextLine()));
                                        System.out.print("Nuevo Precio (double): ");
                                        entActualizar.setPrecio(scanner.nextDouble());
                                        scanner.nextLine();
                                        entradasDAO.actualizar(entActualizar);
                                        System.out.println("Entrada actualizada.");
                                    } else {
                                        System.out.println("Entrada no encontrada.");
                                    }
                                    break;

                                case 4: // Eliminar
                                    System.out.print("Id de la entrada a eliminar: ");
                                    int idEliminar = scanner.nextInt();
                                    scanner.nextLine();
                                    entradasDAO.eliminar(idEliminar);
                                    System.out.println("Entrada eliminada.");
                                    break;

                                case 5: // Listar
                                    List<Entradas> listaEntradas = entradasDAO.listar();
                                    if (listaEntradas.isEmpty()) {
                                        System.out.println("No hay entradas registradas.");
                                    } else {
                                        System.out.println("--- Lista de Entradas ---");
                                        for (Entradas e : listaEntradas) {
                                            System.out.println(e);
                                        }
                                    }
                                    break;

                                case 0:
                                    System.out.println("Volviendo al menú principal...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (opc2 != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 4:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        UsoAtraccionesDAO usoAtraccionesDAO = new UsoAtraccionesDAOImpl(connection);
                        int opc3;

                        do {
                            System.out.println("\nMenu - Uso de Atracciones:");
                            System.out.println("1. Registrar Uso");
                            System.out.println("2. Leer Uso");
                            System.out.println("3. Actualizar Uso");
                            System.out.println("4. Eliminar Uso");
                            System.out.println("5. Listar Usos");
                            System.out.println("0. Volver al menú principal");
                            System.out.print("Elige una opción: ");

                            if (!scanner.hasNextInt()) {
                                System.out.println("Entrada no válida.");
                                scanner.nextLine();
                                opc3 = -1;
                                continue;
                            }
                            opc3 = scanner.nextInt();
                            scanner.nextLine();

                            switch (opc3) {
                                case 1: // Registrar
                                    System.out.print("ID_Uso: ");
                                    int idUso = scanner.nextInt();
                                    System.out.print("ID_Entrada: ");
                                    int idEntrada = scanner.nextInt();
                                    System.out.print("ID_Atraccion: ");
                                    int idAtraccion = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Fecha (YYYY-MM-DD): ");
                                    LocalDate fecha = LocalDate.parse(scanner.nextLine());
                                    System.out.print("Hora (HH:MM:SS): ");
                                    LocalTime hora = LocalTime.parse(scanner.nextLine());

                                    UsoAtracciones uso = new UsoAtracciones(idUso, idEntrada, idAtraccion, fecha, hora);
                                    usoAtraccionesDAO.crear(uso);
                                    System.out.println("Registro de uso completado.");
                                    break;

                                case 2: // Leer
                                    System.out.print("Ingrese el ID de uso: ");
                                    int idLeer = scanner.nextInt();
                                    scanner.nextLine();
                                    UsoAtracciones usoR = usoAtraccionesDAO.leer(idLeer);
                                    if (usoR != null) {
                                        System.out.println(usoR);
                                    } else {
                                        System.out.println("Registro de uso no encontrado.");
                                    }
                                    break;

                                case 3: // Actualizar
                                    System.out.print("ID del Uso a actualizar: ");
                                    int idActualizar = scanner.nextInt();
                                    scanner.nextLine();
                                    UsoAtracciones usoActualizar = usoAtraccionesDAO.leer(idActualizar);
                                    if (usoActualizar != null) {
                                        System.out.print("Nuevo ID_Entrada: ");
                                        usoActualizar.setIDEntrada(scanner.nextInt());
                                        System.out.print("Nuevo ID_Atraccion: ");
                                        usoActualizar.setIDAtraccion(scanner.nextInt());
                                        scanner.nextLine();
                                        System.out.print("Nueva Fecha (YYYY-MM-DD): ");
                                        usoActualizar.setFecha(LocalDate.parse(scanner.nextLine()));
                                        System.out.print("Nueva Hora (HH:MM:SS): ");
                                        usoActualizar.setHora(LocalTime.parse(scanner.nextLine()));
                                        usoAtraccionesDAO.actualizar(usoActualizar);
                                        System.out.println("Uso actualizado.");
                                    } else {
                                        System.out.println("Registro de uso no encontrado.");
                                    }
                                    break;

                                case 4: // Eliminar
                                    System.out.print("Id del uso a eliminar: ");
                                    int idEliminar = scanner.nextInt();
                                    scanner.nextLine();
                                    usoAtraccionesDAO.eliminar(idEliminar);
                                    System.out.println("Uso eliminado.");
                                    break;

                                case 5: // Listar
                                    List<UsoAtracciones> listaUsos = usoAtraccionesDAO.listar();
                                    if (listaUsos.isEmpty()) {
                                        System.out.println("No hay registros de uso.");
                                    } else {
                                        System.out.println("--- Lista de Usos ---");
                                        for (UsoAtracciones u : listaUsos) {
                                            System.out.println(u);
                                        }
                                    }
                                    break;

                                case 0:
                                    System.out.println("Volviendo al menú principal...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (opc3 != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 0:
                    System.out.println("Saliendo de la aplicación...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}