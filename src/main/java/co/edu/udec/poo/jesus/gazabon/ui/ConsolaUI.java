package co.edu.udec.poo.jesus.gazabon.ui;

import co.edu.udec.poo.jesus.gazabon.domain.model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class ConsolaUI {
    private final SistemaEncuestas sistema;
    private final Scanner sc = new Scanner(System.in);

    public ConsolaUI(SistemaEncuestas sistema) { this.sistema = sistema; }

    private String leer(String msg) { System.out.print(msg + ": "); return sc.nextLine().trim(); }

    public void iniciar() {
        int op;
        do {
            System.out.println("\n=== SISTEMA DE EMISORAS Y ENCUESTAS ===");
            System.out.println("1. Registrar radio\n2. Registrar compania productora\n3. Registrar persona (conductor/operador/productor)");
            System.out.println("4. Registrar programa\n5. Asignar persona a programa\n6. Registrar emision\n7. Registrar encuesta a emision");
            System.out.println("8. Consultar\n0. Salir");
            try { op = Integer.parseInt(leer("Opcion")); } catch (NumberFormatException e) { op = -1; }
            try {
                switch (op) {
                    case 1 -> registrarRadio();
                    case 2 -> registrarCompania();
                    case 3 -> registrarPersona();
                    case 4 -> registrarPrograma();
                    case 5 -> asignarPersona();
                    case 6 -> registrarEmision();
                    case 7 -> registrarEncuesta();
                    case 8 -> consultar();
                    case 0 -> System.out.println("Hasta luego.");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        } while (op != 0);
    }

    private void registrarRadio() {
        String n = leer("Nombre"); double f = Double.parseDouble(leer("Frecuencia"));
        TipoTransmision t = TipoTransmision.valueOf(leer("Tipo (AM/FM)").toUpperCase());
        sistema.registrarRadio(new Radio(n, f, t)); System.out.println("Radio registrada.");
    }

    private void registrarCompania() {
        CompaniaProductora c = new CompaniaProductora(leer("RFC"), leer("Nombre"));
        for (String t : leer("Telefonos (separados por coma)").split(",")) if (!t.isBlank()) c.agregarTelefono(t.trim());
        sistema.registrarCompania(c); System.out.println("Compania registrada.");
    }

    private void registrarPersona() {
        String tipo = leer("Tipo (C=conductor, O=operador, P=productor)").toUpperCase();
        String ced = leer("Cedula"), nom = leer("Nombre");
        CompaniaProductora c = sistema.buscarCompania(leer("RFC de su compania"));
        if (c == null) throw new IllegalArgumentException("Compania no existe");
        Persona p = switch (tipo) {
            case "C" -> new Conductor(ced, nom);
            case "O" -> new Operador(ced, nom);
            case "P" -> new Productor(ced, nom);
            default -> throw new IllegalArgumentException("Tipo invalido");
        };
        sistema.registrarPersona(p); c.agregarPersona(p); System.out.println("Persona registrada.");
        if (p instanceof Conductor cond) {
            String s = leer("Cedula de operador preferido (enter para omitir)");
            if (!s.isEmpty() && sistema.buscarPersona(s) instanceof Operador o) cond.agregarOperadorPreferido(o);
        }
    }

    private void registrarPrograma() {
        Radio r = sistema.buscarRadio(leer("Nombre de la radio del consorcio"));
        CompaniaProductora c = sistema.buscarCompania(leer("RFC de la productora del consorcio"));
        Consorcio cons = new Consorcio(r, c);
        String n = leer("Nombre del programa");
        GeneroPrograma g = GeneroPrograma.valueOf(leer("Genero (PERIODISTICO/DEPORTIVO/MUSICAL/CULTURAL/VARIEDADES)").toUpperCase());
        if (leer("Es de resumen? (s/n)").equalsIgnoreCase("s")) {
            ProgramaResumen pr = new ProgramaResumen(n, g, cons);
            for (String f : leer("Programas fuente (separados por coma)").split(",")) {
                Programa fuente = sistema.buscarPrograma(f.trim());
                if (fuente != null) pr.agregarFuente(fuente);
            }
            sistema.registrarPrograma(pr);
        } else sistema.registrarPrograma(new Programa(n, g, cons));
        System.out.println("Programa registrado. Asignale conductor, operador y productor (opcion 5).");
    }

    private void asignarPersona() {
        Programa p = sistema.buscarPrograma(leer("Programa"));
        if (p == null) throw new IllegalArgumentException("Programa no existe");
        Persona x = sistema.buscarPersona(leer("Cedula de la persona"));
        if (x instanceof Conductor c) p.agregarConductor(c);
        else if (x instanceof Operador o) p.agregarOperador(o);
        else if (x instanceof Productor pr) p.agregarProductor(pr, TipoProduccion.valueOf(leer("Tipo produccion (PERIODISTICA/COMERCIAL)").toUpperCase()));
        else throw new IllegalArgumentException("Persona no existe");
        System.out.println("Asignado. Equipo minimo completo: " + p.cumpleEquipoMinimo());
    }

    private void registrarEmision() {
        Radio r = sistema.buscarRadio(leer("Radio")); Programa p = sistema.buscarPrograma(leer("Programa"));
        if (r == null || p == null) throw new IllegalArgumentException("Radio o programa no existe");
        new Emision(LocalDate.parse(leer("Fecha (AAAA-MM-DD)")), LocalTime.parse(leer("Hora inicio (HH:MM)")),
                Integer.parseInt(leer("Duracion en minutos")), leer("Es repeticion? (s/n)").equalsIgnoreCase("s"), r, p);
        System.out.println("Emision registrada.");
    }

    private void registrarEncuesta() {
        Programa p = sistema.buscarPrograma(leer("Programa"));
        if (p == null || p.getEmisiones().isEmpty()) throw new IllegalArgumentException("Programa sin emisiones");
        for (int i = 0; i < p.getEmisiones().size(); i++) System.out.println(i + ") " + p.getEmisiones().get(i));
        Emision e = p.getEmisiones().get(Integer.parseInt(leer("Numero de emision")));
        e.registrarEncuesta(new Encuesta(Integer.parseInt(leer("Total encuestados")), Integer.parseInt(leer("Aprobaciones")),
                Integer.parseInt(leer("Rechazos")), Integer.parseInt(leer("Indiferencias"))));
        System.out.println("Encuesta registrada.");
    }

    private void consultar() {
        System.out.println("1. Radios\n2. Companias\n3. Programas\n4. Emisiones de una radio\n5. Encuestas de un programa");
        switch (leer("Opcion")) {
            case "1" -> sistema.listarRadios().forEach(System.out::println);
            case "2" -> sistema.listarCompanias().forEach(c -> { System.out.println(c + " tel:" + c.getTelefonos()); c.getPersonal().forEach(x -> System.out.println("   " + x)); });
            case "3" -> sistema.listarProgramas().forEach(p -> System.out.println(p + " | consorcio: " + p.getConsorcio() + " | conductores:" + p.getConductores().size()
                    + " operadores:" + p.getOperadores().size() + " productores:" + p.getProducciones().size()));
            case "4" -> { Radio r = sistema.buscarRadio(leer("Radio")); if (r != null) r.getEmisiones().forEach(System.out::println); }
            case "5" -> { Programa p = sistema.buscarPrograma(leer("Programa"));
                if (p != null) for (Emision e : p.getEmisiones()) if (e.getEncuesta() != null) {
                    Encuesta q = e.getEncuesta();
                    System.out.printf("%s -> total %d, aprobacion %.1f%%, rechazo %.1f%%, indiferencia %.1f%%%n", e.getFecha(), q.getTotalEncuestados(),
                            q.porcentajeAprobacion(), q.porcentajeRechazo(), q.porcentajeIndiferencia()); } }
            default -> System.out.println("Opcion invalida.");
        }
    }
}
