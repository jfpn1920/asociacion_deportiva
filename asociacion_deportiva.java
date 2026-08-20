import java.util.Scanner;
public class asociacion_deportiva {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[10];
        String[] tiposRegistro = new String[10];
        String[] deportes = new String[10];
        String[] categorias = new String[10];
        String[] entrenadores = new String[10];
        String[] edadesIntegrantes = new String[10];
        String[] fechasInscripcion = new String[10];
        String[] telefonos = new String[10];
        String[] logros = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //--------------------------------------------//
        //--|menu_principal_de_asociacion_deportiva|--//
        //--------------------------------------------//
        do {
            System.out.println("menu principal de asociacion deportiva");
            System.out.println("1) Registrar miembro o equipo");
            System.out.println("2) Editar registro");
            System.out.println("3) Listar registros");
            System.out.println("4) Buscar registro");
            System.out.println("5) Eliminar registro");
            System.out.println("6) Mostrar resumen");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //--------------------------------//
                //--|registrar_miembro_o_equipo|--//
                //--------------------------------//
                case 1:
                    if (total >= nombres.length) {
                        System.out.println("No hay espacio para registrar mas miembros o equipos.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro de miembro o equipo");
                    System.out.println("id del registro: " + id);
                    System.out.print("nombre del miembro o equipo: ");
                    nombres[total] = entrada.nextLine();
                    System.out.print("tipo de registro: ");
                    tiposRegistro[total] = entrada.nextLine();
                    System.out.print("deporte: ");
                    deportes[total] = entrada.nextLine();
                    System.out.print("categoria: ");
                    categorias[total] = entrada.nextLine();
                    System.out.print("entrenador: ");
                    entrenadores[total] = entrada.nextLine();
                    System.out.print("edad o cantidad de integrantes: ");
                    edadesIntegrantes[total] = entrada.nextLine();
                    System.out.print("fecha de inscripcion: ");
                    fechasInscripcion[total] = entrada.nextLine();
                    System.out.print("telefono: ");
                    telefonos[total] = entrada.nextLine();
                    System.out.print("logros: ");
                    logros[total] = entrada.nextLine();
                    System.out.print("estado: ");
                    estados[total] = entrada.nextLine();
                    total++;
                    System.out.println("Registro realizado correctamente.");
                    break;
                //---------------------//
                //--|editar_registro|--//
                //---------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen registros.");
                        break;
                    }
                    System.out.println("datos de los registros");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tiposRegistro[i] + " | Deporte: " + deportes[i] + " | Categoria: " + categorias[i] + " | Entrenador: " + entrenadores[i] + " | Edad o integrantes: " + edadesIntegrantes[i] + " | Fecha inscripcion: " + fechasInscripcion[i] + " | Telefono: " + telefonos[i] + " | Logros: " + logros[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del registro a editar: ");
                    int idEditar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEditar >= 1 && idEditar <= total) {
                        int posicion = idEditar - 1;
                        System.out.println("editar registro");
                        System.out.print("nuevo nombre: ");
                        nombres[posicion] = entrada.nextLine();
                        System.out.print("nuevo tipo de registro: ");
                        tiposRegistro[posicion] = entrada.nextLine();
                        System.out.print("nuevo deporte: ");
                        deportes[posicion] = entrada.nextLine();
                        System.out.print("nueva categoria: ");
                        categorias[posicion] = entrada.nextLine();
                        System.out.print("nuevo entrenador: ");
                        entrenadores[posicion] = entrada.nextLine();
                        System.out.print("nueva edad o cantidad de integrantes: ");
                        edadesIntegrantes[posicion] = entrada.nextLine();
                        System.out.print("nueva fecha de inscripcion: ");
                        fechasInscripcion[posicion] = entrada.nextLine();
                        System.out.print("nuevo telefono: ");
                        telefonos[posicion] = entrada.nextLine();
                        System.out.print("nuevos logros: ");
                        logros[posicion] = entrada.nextLine();
                        System.out.print("nuevo estado: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Registro actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //----------------------//
                //--|listar_registros|--//
                //----------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen registros.");
                    } else {
                        System.out.println("lista de registros deportivos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tiposRegistro[i] + " | Deporte: " + deportes[i] + " | Categoria: " + categorias[i] + " | Entrenador: " + entrenadores[i] + " | Edad o integrantes: " + edadesIntegrantes[i] + " | Fecha inscripcion: " + fechasInscripcion[i] + " | Telefono: " + telefonos[i] + " | Logros: " + logros[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //---------------------//
                //--|buscar_registro|--//
                //---------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen registros.");
                        break;
                    }
                    System.out.println("busqueda de registro");
                    System.out.print("ingresa el ID para buscar: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("datos del registro encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Nombre: " + nombres[posicion] + " | Tipo: " + tiposRegistro[posicion] + " | Deporte: " + deportes[posicion] + " | Categoria: " + categorias[posicion] + " | Entrenador: " + entrenadores[posicion] + " | Edad o integrantes: " + edadesIntegrantes[posicion] + " | Fecha inscripcion: " + fechasInscripcion[posicion] + " | Telefono: " + telefonos[posicion] + " | Logros: " + logros[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-----------------------//
                //--|eliminar_registro|--//
                //-----------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen registros.");
                        break;
                    }
                    System.out.println("datos de los registros");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tiposRegistro[i] + " | Deporte: " + deportes[i] + " | Categoria: " + categorias[i] + " | Entrenador: " + entrenadores[i] + " | Edad o integrantes: " + edadesIntegrantes[i] + " | Fecha inscripcion: " + fechasInscripcion[i] + " | Telefono: " + telefonos[i] + " | Logros: " + logros[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del registro a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            nombres[i] = nombres[i + 1];
                            tiposRegistro[i] = tiposRegistro[i + 1];
                            deportes[i] = deportes[i + 1];
                            categorias[i] = categorias[i + 1];
                            entrenadores[i] = entrenadores[i + 1];
                            edadesIntegrantes[i] = edadesIntegrantes[i + 1];
                            fechasInscripcion[i] = fechasInscripcion[i + 1];
                            telefonos[i] = telefonos[i + 1];
                            logros[i] = logros[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Registro eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|mostrar_resumen|--//
                //---------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen registros.");
                        break;
                    }
                    int activos = 0;
                    int inactivos = 0;
                    int suspendidos = 0;
                    int retirados = 0;
                    int otrosEstados = 0;
                    for (int i = 0; i < total; i++) {
                        if (estados[i].equalsIgnoreCase("Activo")) {
                            activos++;
                        } else if (estados[i].equalsIgnoreCase("Inactivo")) {
                            inactivos++;
                        } else if (estados[i].equalsIgnoreCase("Suspendido")) {
                            suspendidos++;
                        } else if (estados[i].equalsIgnoreCase("Retirado")) {
                            retirados++;
                        } else {
                            otrosEstados++;
                        }
                    }
                    String deporteMayor = deportes[0];
                    int cantidadDeporteMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadDeporte = 0;
                        for (int j = 0; j < total; j++) {
                            if (deportes[i].equalsIgnoreCase(deportes[j])) {
                                cantidadDeporte++;
                            }
                        }
                        if (cantidadDeporte > cantidadDeporteMayor) {
                            cantidadDeporteMayor = cantidadDeporte;
                            deporteMayor = deportes[i];
                        }
                    }
                    String categoriaMayor = categorias[0];
                    int cantidadCategoriaMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadCategoria = 0;
                        for (int j = 0; j < total; j++) {
                            if (categorias[i].equalsIgnoreCase(categorias[j])) {
                                cantidadCategoria++;
                            }
                        }
                        if (cantidadCategoria > cantidadCategoriaMayor) {
                            cantidadCategoriaMayor = cantidadCategoria;
                            categoriaMayor = categorias[i];
                        }
                    }
                    String entrenadorMayor = entrenadores[0];
                    int cantidadEntrenadorMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadEntrenador = 0;
                        for (int j = 0; j < total; j++) {
                            if (entrenadores[i].equalsIgnoreCase(entrenadores[j])) {
                                cantidadEntrenador++;
                            }
                        }
                        if (cantidadEntrenador > cantidadEntrenadorMayor) {
                            cantidadEntrenadorMayor = cantidadEntrenador;
                            entrenadorMayor = entrenadores[i];
                        }
                    }
                    String tipoMayor = tiposRegistro[0];
                    int cantidadTipoMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadTipo = 0;
                        for (int j = 0; j < total; j++) {
                            if (tiposRegistro[i].equalsIgnoreCase(tiposRegistro[j])) {
                                cantidadTipo++;
                            }
                        }
                        if (cantidadTipo > cantidadTipoMayor) {
                            cantidadTipoMayor = cantidadTipo;
                            tipoMayor = tiposRegistro[i];
                        }
                    }
                    String estadoMayor = estados[0];
                    int cantidadEstadoMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadEstado = 0;
                        for (int j = 0; j < total; j++) {
                            if (estados[i].equalsIgnoreCase(estados[j])) {
                                cantidadEstado++;
                            }
                        }
                        if (cantidadEstado > cantidadEstadoMayor) {
                            cantidadEstadoMayor = cantidadEstado;
                            estadoMayor = estados[i];
                        }
                    }
                    System.out.println("resumen de asociacion deportiva");
                    System.out.println("Registros totales: " + total);
                    System.out.println("Deporte mas frecuente: " + deporteMayor);
                    System.out.println("Categoria mas utilizada: " + categoriaMayor);
                    System.out.println("Entrenador con mas registros: " + entrenadorMayor);
                    System.out.println("Tipo de registro mas frecuente: " + tipoMayor);
                    System.out.println("Estado mas frecuente: " + estadoMayor);
                    System.out.println("Activos: " + activos);
                    System.out.println("Inactivos: " + inactivos);
                    System.out.println("Suspendidos: " + suspendidos);
                    System.out.println("Retirados: " + retirados);
                    System.out.println("Otros estados: " + otrosEstados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Asociacion Deportiva.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}