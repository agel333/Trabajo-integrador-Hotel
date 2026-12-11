/*
>>>> ANOTAR TODO LO QUE FALTE ANTES DE GUARDAR Y ENVIAR EL CODIGO A OTRA PERSONA <<<<

NOTAS:
- [HECHO] falta almacenar el saldo de los servicios al crear una reservacion
- [HECHO] falta "mostra lista de reservaciones" en gestion de reservaciones
- [HECHO] falta calculo de precios
- [HECHO] falta definir como vamos a mostrar el mapa. En forma de matriz o con dibujo ascii
- permititir remover seleccion de servicios al crear reservacion
- Se pueden crear dos servicios iguales y no deberia :)
- Agregar servicio no encontrado al borrarlo. Tambien informar que el servicio permanecera activo en las reservaciones que ya lo contrataron
- Corregir valores negativos
*/

import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    // Variables relacionadas a las habitaciones
    // Constantes: 3 pisos por edificio y habitaciones por piso
    static final int habitacionesSencilla = 4;
    static final int habitacionesDoble = 6;
    static final int habitacionesSuite = 5;

    // Precios por noche
    static final double PRECIO_SENCILLA = 800;
    static final double PRECIO_DOBLE = 1200;
    static final double PRECIO_SUITE = 2000;

    // true = ocupada, false = libre

    // Piso 1: Sencillas
    static boolean ocupadaSencilla[] = new boolean[habitacionesSencilla];
    static String huespedSencilla[] = new String[habitacionesSencilla];
    static int nochesSencilla[] = new int[habitacionesSencilla];
    static double saldoServiciosSencilla[] = new double[habitacionesSencilla];

    // Piso 2: Dobles
    static boolean ocupadaDoble[] = new boolean[habitacionesDoble];
    static String huespedDoble[] = new String[habitacionesDoble];
    static int nochesDoble[] = new int[habitacionesDoble];
    static double saldoServiciosDoble[] = new double[habitacionesDoble];

    // Piso 3: Suites
    static boolean ocupadaSuite[] = new boolean[habitacionesSuite];
    static String huespedSuite[] = new String[habitacionesSuite];
    static int nochesSuite[] = new int[habitacionesSuite];
    static double saldoServiciosSuite[] = new double[habitacionesSuite];

    //Guarda que servicios especificos tiene cada habitacion [habitacion][indiceServicio]
    static String serviciosDeSencilla[] = new String[habitacionesSencilla];
    static String serviciosDeDoble[] = new String[habitacionesDoble];
    static String serviciosDeSuite[] = new String[habitacionesSuite];

    // Variables relacionadas a las estadisticas del dia
    static int entradasDia = 0;
    static int salidasDia = 0;
    static double totalCobradoDia = 0;

    // Variables relacionadas a los servicios
    static int servicioID[] = new int[0];
    static double servicioPrecio[] = new double[0];
    static String servicioNombre[] = new String[0];


    public static void main(String[] args) {
        String user;
        String password;

        boolean sesionIniciada = false;

        // Inicio de sesion
        int intentos = 1;
        do {
            System.out.println("               Intentos: " + intentos + "/3");
            printEncabezado();
            System.out.println("Ingrese su usuario: ");
            System.out.print("> ");
            user = scan.nextLine();
            System.out.println("Ingrese su contraseña: ");
            System.out.print("> ");
            password = scan.nextLine();

            if (user.equals("admin") && password.equals("java123")){
                sesionIniciada = true;
                limpiar();
            } else{
                limpiar();
                System.out.println("      Usuario o Contraseña incorrecta");
                intentos++;
            }

            if (intentos>3){
                limpiar();
                printEncabezado();
                System.out.println("Numero de intentos maximo alcanzado");
                System.out.println("Contacte a un superior para acceder al sistema");
                return;
            }
        } while (!sesionIniciada);

        // Menu principal
        do {
            int opcionMenu;
            do {
                printEncabezado();
                System.out.println("              Menu principal");
                System.out.println("Ingrese una opcion:");
                System.out.println("[1] Gestionar reservaciones");
                System.out.println("[2] Gestionar servicios");
                System.out.println("[3] Ver mapa del hotel");
                System.out.println("[4] Salir");
                System.out.print("> ");
                opcionMenu = scan.nextInt();
                scan.nextLine();
                limpiar();

                if (!(opcionMenu>=1 && opcionMenu<=4)) {
                    System.out.println("             Opcion invalida");
                }
            } while (opcionMenu<1 || opcionMenu>4);

            switch (opcionMenu) {
                case 1:
                    gestionarReservaciones();
                    break;

                case 2:
                    gestionarServicios();
                    break;

                case 3: // Ver mapa
                    printEncabezado();
                    mostrarMapaHotel(1);
                    mostrarMapaHotel(2);
                    mostrarMapaHotel(3);
                    System.out.println("Presione enter para continuar.....");
                    scan.nextLine();
                    limpiar();
                    break;

                case 4: // Salir
                    int opcionSalir;
                    do {
                        printEncabezado();
                        System.out.println("¿Seguro que desea salir?");
                        System.out.println("[1] Si");
                        System.out.println("[2] No");
                        System.out.print("> ");
                        opcionSalir = scan.nextInt();
                        scan.nextLine();
                        limpiar();
                        if (opcionSalir == 1) {
                            sesionIniciada = false;
                        }
                    } while (opcionSalir<1 || opcionSalir>2);
                    break;
            }
        } while (sesionIniciada);
    }


    public static void gestionarReservaciones(){
        int opcionReservacion;

        do {
            do {
                printEncabezado();
                System.out.println("         Gestion de reservaciones");
                System.out.println("Seleccione una opcion: ");
                System.out.println("[1] Mostrar lista de reservaciones");
                System.out.println("[2] Crear reservacion");
                System.out.println("[3] Terminar reservacion");
                System.out.println("[4] Volver al menu principal");
                System.out.print("> ");
                opcionReservacion = scan.nextInt();
                scan.nextLine();
                limpiar();

                if (opcionReservacion < 1 || opcionReservacion > 4){
                    System.out.println("             Opcion invalida");
                }
            } while (opcionReservacion < 1 || opcionReservacion > 4);

            switch (opcionReservacion) {
                case 1: // mostrar lista de reservaciones
                    mostrarListaReservaciones();
                    break;
                case 2: // crear reservacion
                    crearReservacion();
                    break;
                case 3: // terminar reservacion
                    terminarReservacion();
                    break;
            }
        } while (opcionReservacion != 4);
    }
    public static void mostrarListaReservaciones() {
        int opcion;

        do {
            printEncabezado();
            System.out.println("         Lista de Reservaciones Activas");
            //System.out.println("Seleccione el numero del huesped para ver detalle");
            System.out.println("---------------------------------------------");

            // Arreglos paralelos temporales para mapear cada numero de lista a su cuarto
            int tipoLista[] = new int[habitacionesSencilla + habitacionesDoble + habitacionesSuite];
            int indiceLista[] = new int[tipoLista.length];
            int totalActivas = 0;

            for (int i = 0; i < habitacionesSencilla; i++) {
                if (ocupadaSencilla[i]) {
                    tipoLista[totalActivas] = 1;
                    indiceLista[totalActivas] = i;
                    totalActivas++;
                    System.out.println("[" + totalActivas + "] " + huespedSencilla[i] + " - Sencilla #" + (i + 1));
                }
            }
            for (int i = 0; i < habitacionesDoble; i++) {
                if (ocupadaDoble[i]) {
                    tipoLista[totalActivas] = 2;
                    indiceLista[totalActivas] = i;
                    totalActivas++;
                    System.out.println("[" + totalActivas + "] " + huespedDoble[i] + " - Doble #" + (i + 1));
                }
            }
            for (int i = 0; i < habitacionesSuite; i++) {
                if (ocupadaSuite[i]) {
                    tipoLista[totalActivas] = 3;
                    indiceLista[totalActivas] = i;
                    totalActivas++;
                    System.out.println("[" + totalActivas + "] " + huespedSuite[i] + " - Suite #" + (i + 1));
                }
            }

            if (totalActivas == 0) {
                System.out.println("      No hay reservaciones activas.");
                System.out.println("---------------------------------------------");
                System.out.println("Presione enter para volver.....");
                scan.nextLine();
                limpiar();
                return;
            }

            System.out.println("[0] Volver");
            System.out.print("> ");
            opcion = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (opcion >= 1 && opcion <= totalActivas) {
                mostrarDetalleReservacion(tipoLista[opcion - 1], indiceLista[opcion - 1]);
            } else if (opcion != 0) {
                System.out.println("             Opcion invalida");
            }
        } while (opcion != 0);
    }
    public static void mostrarDetalleReservacion(int tipo, int indice) {
        String huesped = "";
        int noches = 0;
        double tarifa = 0;
        double saldoServ = 0;
        String servs;
        String pisoTexto = "";

        if (tipo == 1) {
            huesped = huespedSencilla[indice];
            noches = nochesSencilla[indice];
            tarifa = PRECIO_SENCILLA;
            saldoServ = saldoServiciosSencilla[indice];
            servs = serviciosDeSencilla[indice];
            pisoTexto = "Piso 1 - Sencilla #" + (indice + 1);
        } else if (tipo == 2) {
            huesped = huespedDoble[indice];
            noches = nochesDoble[indice];
            tarifa = PRECIO_DOBLE;
            saldoServ = saldoServiciosDoble[indice];
            servs = serviciosDeDoble[indice];
            pisoTexto = "Piso 2 - Doble #" + (indice + 1);
        } else {
            huesped = huespedSuite[indice];
            noches = nochesSuite[indice];
            tarifa = PRECIO_SUITE;
            saldoServ = saldoServiciosSuite[indice];
            servs = serviciosDeSuite[indice];
            pisoTexto = "Piso 3 - Suite #" + (indice + 1);
        }

        double costoEstancia = noches * tarifa;
        double total = costoEstancia + saldoServ;

        int volver;
        do {
            printEncabezado();
            System.out.println("          Detalle de Reservacion");
            System.out.println("Huesped:    " + huesped);
            System.out.println("Habitacion: " + pisoTexto);
            System.out.println("Tiempo:     " + noches); //+ " noche(s) x $" + tarifa + " = $" + costoEstancia);

            System.out.println("Servicios adicionales: \n" + servs);


            System.out.println("\nSaldo Servicios: $" + saldoServ);
            System.out.println("Total Estimado:  $" + total);
            System.out.println("---------------------------------------------");
            System.out.println("[0] Volver a la lista");
            System.out.print("> ");
            volver = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (volver != 0) {
                System.out.println("             Opcion invalida");
            }
        } while (volver != 0);
    }
    public static void crearReservacion(){
        int tipoHabitacion;
        int opcionCuarto;
        String nombreReservacion;
        int diasReservacion;

        // ---- 1. Tipo de habitacion ----
        do {
            printEncabezado();
            System.out.println("Ingrese tipo de cuarto: ");
            System.out.println("[1] Sencilla");
            System.out.println("[2] Doble");
            System.out.println("[3] Suite");
            System.out.println("[4] Cancelar");
            System.out.print("> ");
            tipoHabitacion = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (tipoHabitacion < 1 || tipoHabitacion > 4){
                System.out.println("             Opcion invalida");
            }
        } while (tipoHabitacion < 1 || tipoHabitacion > 4);

        if (tipoHabitacion == 4) {
            return;
        }

        // ---- 2. Verificar que haya al menos una habitacion libre de ese tipo ----
        int limiteMenu = obtenerCantidadHabitaciones(tipoHabitacion);
        String nombreTipo = obtenerNombreTipo(tipoHabitacion);

        if (contarDisponibles(tipoHabitacion) == 0) {
            printEncabezado();
            System.out.println("No hay habitaciones " + nombreTipo + " disponibles.");
            System.out.println("Presione enter para continuar.....");
            scan.nextLine();
            limpiar();
            return;
        }

        // ---- 3. Seleccion de habitacion (valida rango y ocupacion) ----
        do {
            printEncabezado();
            System.out.println("Ingrese el numero de habitacion: ");
            for (int i = 0; i < limiteMenu; i++){
                String estado = habitacionOcupada(tipoHabitacion, i) ? " (Ocupada)" : "";
                System.out.println("[" + (i + 1) + "] " + nombreTipo + " " + (i + 1) + estado);
            }
            System.out.println("[0] Cancelar");
            System.out.print("> ");
            opcionCuarto = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (opcionCuarto == 0) {
                return;
            }

            if (opcionCuarto < 1 || opcionCuarto > limiteMenu) {
                System.out.println("             Opcion invalida");
            } else if (habitacionOcupada(tipoHabitacion, opcionCuarto - 1)) {
                System.out.println("      Esa habitacion ya esta ocupada");
            }
        } while (opcionCuarto < 1 || opcionCuarto > limiteMenu || habitacionOcupada(tipoHabitacion, opcionCuarto - 1));

        int indice = opcionCuarto - 1;

        // ---- 4. Datos del huesped ----
        do {
            printEncabezado();
            System.out.println("Ingrese el nombre del huesped: ");
            System.out.print("> ");
            nombreReservacion = scan.nextLine().trim();
            limpiar();
            if (nombreReservacion.isEmpty()) {
                System.out.println("      El nombre no puede estar vacio");
            }
        } while (nombreReservacion.isEmpty());

        do {
            printEncabezado();
            System.out.println("Ingrese los dias de reservacion: ");
            System.out.print("> ");
            diasReservacion = scan.nextInt();
            scan.nextLine();
            limpiar();
            if (diasReservacion < 1) {
                System.out.println("      Debe reservar al menos 1 dia");
            }
        } while (diasReservacion < 1);

        // ---- 5. Servicios adicionales (marcar / desmarcar) ----
        double saldoServicios=0;

        int seleccionServicio = 0;
        int opcionServicio[] = new int[servicioID.length];
        for (int i=0; i<servicioID.length; i++){
            opcionServicio[i] = i+1;
        }

        boolean seleccionados[] = new boolean[servicioID.length];
        do {
            printEncabezado();
            System.out.println("Seleccione los servicios adicionales: (0 para terminar)");
            saldoServicios = 0;

            int contador = 1;

            for (int i = 0; i < servicioID.length; i++) {
                if (servicioID[i] != 0) {

                    if (seleccionados[i]) {
                        saldoServicios += servicioPrecio[i];
                        System.out.println("[X] Nombre: " + servicioNombre[i] + " - $" + servicioPrecio[i]);
                    } else {
                        System.out.println("[" + contador + "] Nombre: " + servicioNombre[i] + " - $" + servicioPrecio[i]);
                    }

                    contador++;
                }
            }

            System.out.println("Total: $" + saldoServicios);
            System.out.print("> ");

            seleccionServicio = scan.nextInt();
            scan.nextLine();

            if (seleccionServicio > 0 && seleccionServicio < contador) {
                int indiceSeleccion = 0;
                int posicion = 0;

                for (int i = 0; i < servicioID.length; i++) {
                    if (servicioID[i] != 0) {
                        posicion++;

                        if (posicion == seleccionServicio) {
                            indiceSeleccion = i;
                            break;
                        }
                    }
                }

                seleccionados[indiceSeleccion] = !seleccionados[indiceSeleccion];
            }

            limpiar();

        } while (seleccionServicio != 0);

        String listaServicios = "";
        for (int i = 0; i < seleccionados.length; i++) {
            if (seleccionados[i]) {
                listaServicios += " - " + servicioNombre[i] + "\n";
            }
        }

        // ---- 6. Guardar la reservacion ----
        switch (tipoHabitacion) {
            case 1:
                ocupadaSencilla[indice] = true;
                huespedSencilla[indice] = nombreReservacion;
                nochesSencilla[indice] = diasReservacion;
                saldoServiciosSencilla[indice] = saldoServicios;
                serviciosDeSencilla[indice] = listaServicios;
                break;
            case 2:
                ocupadaDoble[indice] = true;
                huespedDoble[indice] = nombreReservacion;
                nochesDoble[indice] = diasReservacion;
                saldoServiciosDoble[indice] = saldoServicios;
                serviciosDeDoble[indice] = listaServicios;
                break;
            case 3:
                ocupadaSuite[indice] = true;
                huespedSuite[indice] = nombreReservacion;
                nochesSuite[indice] = diasReservacion;
                saldoServiciosSuite[indice] = saldoServicios;
                serviciosDeSuite[indice] = listaServicios;
                break;
        }

        entradasDia++;

        printEncabezado();
        System.out.println("Reservacion creada con exito");
        System.out.println("Huesped: " + nombreReservacion);
        System.out.println("Habitacion: " + nombreTipo + " " + opcionCuarto);
        System.out.println("Noches: " + diasReservacion);
        System.out.println("Saldo de servicios: $" + saldoServicios);
        System.out.println("\nPresione enter para continuar.....");
        scan.nextLine();
        limpiar();
    }
    public static void terminarReservacion() {
        int opcion;

        // Aca reutilice lo de la muestra de reservaciones
        int tipoLista[] = new int[habitacionesSencilla + habitacionesDoble + habitacionesSuite];
        int indiceLista[] = new int[tipoLista.length];
        int totalActivas = 0;

        do {
            printEncabezado();
            System.out.println("          Terminar Reservacion");

            // Mostrar habitaciones sencillas ocupadas
            for (int i = 0; i < habitacionesSencilla; i++) {
                if (ocupadaSencilla[i]) {
                    tipoLista[totalActivas] = 1;
                    indiceLista[totalActivas] = i;
                    totalActivas++;

                    System.out.println("[" + totalActivas + "] " + huespedSencilla[i] + " - Sencilla #" + (i + 1));
                }
            }

            // Mostrar habitaciones dobles ocupadas
            for (int i = 0; i < habitacionesDoble; i++) {
                if (ocupadaDoble[i]) {
                    tipoLista[totalActivas] = 2;
                    indiceLista[totalActivas] = i;
                    totalActivas++;

                    System.out.println("[" + totalActivas + "] " + huespedDoble[i] + " - Doble #" + (i + 1));
                }
            }

            // Mostrar suites ocupadas
            for (int i = 0; i < habitacionesSuite; i++) {
                if (ocupadaSuite[i]) {
                    tipoLista[totalActivas] = 3;
                    indiceLista[totalActivas] = i;
                    totalActivas++;

                    System.out.println("[" + totalActivas + "] "
                            + huespedSuite[i]
                            + " - Suite #" + (i + 1));
                }
            }

            // Verificar si existen reservaciones
            if (totalActivas == 0) {
                System.out.println("No hay reservaciones activas.");
                System.out.println("Presione enter para continuar.....");
                scan.nextLine();
                limpiar();
                return;
            }

            System.out.println("[0] Volver");
            System.out.print("> ");

            opcion = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (opcion >= 1 && opcion <= totalActivas) {

                int tipo = tipoLista[opcion - 1];
                int indice = indiceLista[opcion - 1];

                String huesped = "";
                String habitacion = "";
                String servicios = "";
                int noches = 0;
                double tarifa = 0;
                double saldoServicios = 0;

                // Obtener información de la reservación
                switch (tipo) {
                    case 1:
                        huesped = huespedSencilla[indice];
                        habitacion = "Piso 1 - Sencilla #" + (indice + 1);
                        noches = nochesSencilla[indice];
                        tarifa = PRECIO_SENCILLA;
                        saldoServicios = saldoServiciosSencilla[indice];
                        servicios = serviciosDeSencilla[indice];
                        break;

                    case 2:
                        huesped = huespedDoble[indice];
                        habitacion = "Piso 2 - Doble #" + (indice + 1);
                        noches = nochesDoble[indice];
                        tarifa = PRECIO_DOBLE;
                        saldoServicios = saldoServiciosDoble[indice];
                        servicios = serviciosDeDoble[indice];
                        break;

                    case 3:
                        huesped = huespedSuite[indice];
                        habitacion = "Piso 3 - Suite #" + (indice + 1);
                        noches = nochesSuite[indice];
                        tarifa = PRECIO_SUITE;
                        saldoServicios = saldoServiciosSuite[indice];
                        servicios = serviciosDeSuite[indice];
                        break;
                }

                // Calcular costos
                double subtotalHospedaje = noches * tarifa;
                double total = subtotalHospedaje + saldoServicios;

                int confirmar;

                // Mostrar información y desglose
                do {
                    printEncabezado();
                    System.out.println("            Detalles de salida");
                    System.out.println("---------------------------------------------");

                    System.out.println("Huesped:      " + huesped);
                    System.out.println("Habitacion:   " + habitacion);
                    System.out.println("Noches:       " + noches);

                    System.out.println("\n             Costos");
                    System.out.println("---------------------------------------------");

                    System.out.println("Hospedaje:");
                    System.out.println(noches + " noche(s) x $" + tarifa
                            + " = $" + subtotalHospedaje);

                    System.out.println("\nServicios adicionales:");

                    if (servicios != null && !servicios.isEmpty()) {
                        System.out.println(servicios);
                    } else {
                        System.out.println("Sin servicios adicionales");
                    }

                    System.out.println("Total servicios: $" + saldoServicios);
                    System.out.println("Subtotal hospedaje: $" + subtotalHospedaje);
                    System.out.println("Total servicios:    $" + saldoServicios);
                    System.out.println("---------------------------------------------");
                    System.out.println("TOTAL A PAGAR:      $" + total);
                    System.out.println("---------------------------------------------");

                    System.out.println("\n¿Confirmar salida del huesped?");
                    System.out.println("[1] Si, confirmar salida");
                    System.out.println("[2] No, cancelar");
                    System.out.print("> ");

                    confirmar = scan.nextInt();
                    scan.nextLine();
                    limpiar();

                    if (confirmar < 1 || confirmar > 2) {
                        System.out.println("             Opcion invalida");
                    }

                } while (confirmar < 1 || confirmar > 2);

                // Confirmar salida
                if (confirmar == 1) {

                    switch (tipo) {
                        case 1:
                            ocupadaSencilla[indice] = false;
                            huespedSencilla[indice] = null;
                            nochesSencilla[indice] = 0;
                            saldoServiciosSencilla[indice] = 0;
                            serviciosDeSencilla[indice] = "";
                            break;

                        case 2:
                            ocupadaDoble[indice] = false;
                            huespedDoble[indice] = null;
                            nochesDoble[indice] = 0;
                            saldoServiciosDoble[indice] = 0;
                            serviciosDeDoble[indice] = "";
                            break;

                        case 3:
                            ocupadaSuite[indice] = false;
                            huespedSuite[indice] = null;
                            nochesSuite[indice] = 0;
                            saldoServiciosSuite[indice] = 0;
                            serviciosDeSuite[indice] = "";
                            break;
                    }

                    // Actualizar estadísticas del día
                    salidasDia++;
                    totalCobradoDia += total;

                    printEncabezado();
                    System.out.println("       Salida registrada correctamente");
                    System.out.println("---------------------------------------------");
                    System.out.println("Huesped: " + huesped);
                    System.out.println("Total cobrado: $" + total);
                    System.out.println("---------------------------------------------");
                    System.out.println("Presione enter para continuar.....");
                    scan.nextLine();
                    limpiar();

                    return;
                }

            } else if (opcion != 0) {
                System.out.println("             Opcion invalida");
            }

        } while (opcion != 0);
    }

    public static int obtenerCantidadHabitaciones(int tipo){
        switch (tipo) {
            case 1: return habitacionesSencilla;
            case 2: return habitacionesDoble;
            default: return habitacionesSuite;
        }
    }
    public static String obtenerNombreTipo(int tipo){
        switch (tipo) {
            case 1: return "Sencilla";
            case 2: return "Doble";
            case 3: return "Suite";
        }
        return "1";
    }
    public static boolean habitacionOcupada(int tipo, int indice){
        switch (tipo) {
            case 1: return ocupadaSencilla[indice];
            case 2: return ocupadaDoble[indice];
            default: return ocupadaSuite[indice];
        }
    }
    public static int contarDisponibles(int tipo){
        int libres = 0;
        for (int i = 0; i < obtenerCantidadHabitaciones(tipo); i++){
            if (!habitacionOcupada(tipo, i)) libres++;
        }
        return libres;
    }


    public static void gestionarServicios(){
        int opcionGestion;
        do {
            do {
                printEncabezado();
                System.out.println("        Gestion de servicios");
                System.out.println("Ingrese una opcion:");
                System.out.println("[1] Mostrar servicios");
                System.out.println("[2] Crear servicio");
                System.out.println("[3] Eliminar servicio");
                System.out.println("[4] Volver al menu principal");
                System.out.print("> ");
                opcionGestion = scan.nextInt();
                scan.nextLine();
                limpiar();

                if (opcionGestion<1 || opcionGestion>4){
                    System.out.println("             Opcion invalida");
                }
            } while (opcionGestion < 1 || opcionGestion > 4);

            switch (opcionGestion) {
                case 1: // Mostrar servicios
                    printEncabezado();
                    System.out.println("             Lista de servicios");

                    for (int i=0; i< servicioID.length; i++){
                        if (servicioID[i] != 0) {
                            System.out.println("---- Servicio #" + servicioID[i] + " ----");
                            System.out.println("- Nombre: " + servicioNombre[i]);
                            System.out.println("- Precio: " + servicioPrecio[i]);
                        }
                    }
                    System.out.println("Presione enter para continuar.....");
                    scan.nextLine();
                    limpiar();
                    break;

                case 2: // Añadir nuevo servicio
                    crearServicio();
                    break;

                case 3: // Remover un servicio
                    eliminarServicio();
                    break;
            }
        } while (opcionGestion != 4);
    }
    public static void crearServicio() {
        String nombre;
        double precio;

        int servicioConfirmado;
        do {
            boolean nombreValido = true;

            do {
                printEncabezado();
                System.out.println("               Crear servicio");
                System.out.println("Ingrese el nombre del servicio: ");
                System.out.print("> ");

                nombre = scan.nextLine();
                limpiar();

                nombreValido = true;

                for (int i = 0; i < servicioNombre.length; i++) {
                    if (nombre.equalsIgnoreCase(servicioNombre[i])) {
                        System.out.println("       Ese nombre ya fue asignado");
                        nombreValido = false;
                        break;
                    }
                }

            } while (!nombreValido);

            do {
                printEncabezado();
                System.out.println("Ingrese un precio para el servicio: ");
                System.out.print("> ");
                precio = scan.nextDouble();
                limpiar();

                if (precio < 0){
                    System.out.println("   El precio debe ser mayor o igual a 0");
                }
            }while (precio<0);

            printEncabezado();
            System.out.println("\nDatos ingresados: ");
            System.out.println("Nombre del servicio: " + nombre);
            System.out.println("Costo del servicio: " + precio);

            System.out.println("\n¿Confirmar valores?");
            System.out.println("[1] Si");
            System.out.println("[2] No");
            System.out.print("> ");
            servicioConfirmado = scan.nextInt();
            scan.nextLine();
            limpiar();

            if (servicioConfirmado==1){

                int servicioIDTemp[] = new int[servicioID.length + 1];
                double servicioPrecioTemp[] = new double[servicioID.length + 1];
                String servicioNombreTemp[] = new String[servicioID.length + 1];

                for (int i=0; i<servicioID.length; i++){
                    servicioIDTemp[i] = servicioID[i];
                    servicioPrecioTemp[i] = servicioPrecio[i];
                    servicioNombreTemp[i] = servicioNombre[i];
                }

                servicioIDTemp[servicioIDTemp.length - 1] = servicioIDTemp.length;
                servicioPrecioTemp[servicioPrecioTemp.length - 1] = precio;
                servicioNombreTemp[servicioNombreTemp.length - 1] = nombre;

                servicioID = servicioIDTemp;
                servicioPrecio = servicioPrecioTemp;
                servicioNombre = servicioNombreTemp;
            }
            if (servicioConfirmado<1 || servicioConfirmado>2){
                System.out.println("             Opcion invalida");
            }
        } while (servicioConfirmado<1 || servicioConfirmado>2);
    }
    public static void eliminarServicio() {
        int opcionEliminar;
        boolean servicioEncontrado;

        do {
            printEncabezado();
            System.out.println("Ingrese el servicio que desea eliminar: ");

            for (int i = 0; i < servicioID.length; i++) {
                if (servicioID[i] != 0) {
                    System.out.println("[" + servicioID[i] + "] " + servicioNombre[i]);
                }
            }
            System.out.println("[0] Cancelar");

            System.out.print("> ");
            opcionEliminar = scan.nextInt();
            scan.nextLine();
            limpiar();

            servicioEncontrado = false;
            if (opcionEliminar == 0){
                servicioEncontrado = true;
            }

            for (int i = 0; i < servicioID.length; i++) {
                if (servicioID[i] == opcionEliminar && servicioID[i] != 0) {
                    servicioID[i] = 0;
                    servicioPrecio[i] = 0;
                    servicioNombre[i] = " ";

                    servicioEncontrado = true;

                    System.out.println("Servicio eliminado correctamente.");
                    break;
                }
            }

            if (!servicioEncontrado) {
                System.out.println("  El servicio no existe o ya fue eliminado");
            }


        } while (!servicioEncontrado);
    }


    public static void mostrarMapaHotel(int map){
        int habitacionesPorLinea;
        switch (map) {
            case 1:
                habitacionesPorLinea = habitacionesSencilla/2;
                System.out.println("     Piso 1: Habitaciones sencillas");
                for (int i = 1; i <= habitacionesSencilla; i++) {
                    System.out.print("H"+i+"  ");
                    if (i == habitacionesPorLinea){
                        System.out.println(" ");
                    }
                }
                break;
            case 2:
                habitacionesPorLinea = habitacionesDoble/2;
                System.out.println("      Piso 2: Habitaciones Dobles");
                for (int i = 1; i <= habitacionesDoble; i++) {
                    System.out.print("H"+i+"  ");
                    if (i == habitacionesPorLinea){
                        System.out.println(" ");
                    }
                }
                break;
            case 3:
                habitacionesPorLinea = habitacionesSuite/2;
                System.out.println("       Piso 3: Habitaciones Suite");
                for (int i = 1; i <= habitacionesSuite; i++) {
                    System.out.print("H"+i+"  ");
                    if (i == habitacionesPorLinea){
                        System.out.println(" ");
                    }
                }
                break;
        }
        System.out.println(" ");
    }
    public static void mostrarEstadisticasDia() {
        printEncabezado();
        System.out.println("           Estadisticas del dia");
        System.out.println("-------------------------------------------");

        System.out.println("Reservaciones creadas: " + entradasDia);
        System.out.println("Reservaciones terminadas: " + salidasDia);
        System.out.println("Total cobrado durante el dia: $" + totalCobradoDia);

        System.out.println("-------------------------------------------");
        System.out.println("Presione enter para continuar.....");
        scan.nextLine();
        limpiar();
    }

    public static void printEncabezado(){
        System.out.println("-------------- Hotel Trivago --------------");
    }
    public static void limpiar(){
        for (int i = 0; i<1000; i++){
            System.out.println(" ");
        }
    }
}
