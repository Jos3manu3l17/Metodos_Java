import java.util.Scanner;

public class caso37 {

    // Caso 37: Sistema inteligente de administración y monitoreo de ciudades inteligentes: Una ciudad con millones de habitantes necesita 
    // implementar un sistema inteligente capaz de integrar y controlar diferentes servicios urbanos como tránsito, seguridad, alumbrado público, 
    // consumo de agua, energía y recolección de residuos en tiempo real. El sistema debe recopilar información proveniente de sensores distribuidos 
    // en calles, edificios públicos, semáforos, estaciones de transporte y redes de servicios básicos para analizar el comportamiento de la ciudad 
    // de manera continua. La complejidad del problema radica en que todos los sistemas urbanos están conectados entre sí y cualquier falla puede 
    // afectar múltiples áreas simultáneamente. El programa debe analizar grandes volúmenes de datos para detectar congestiones vehiculares, fallas 
    // eléctricas, desperdicio de agua, acumulación excesiva de residuos o situaciones de inseguridad ciudadana. Cuando se identifique una anomalía, 
    // el sistema debe generar alertas automáticas y coordinar respuestas rápidas entre diferentes entidades gubernamentales. Además, el sistema debe 
    // optimizar el consumo energético mediante el control automático del alumbrado público y otros servicios urbanos según horarios y niveles de ocupación. 
    // También debe monitorear la calidad del aire, ruido ambiental y condiciones climáticas para evaluar el impacto ambiental de las actividades urbanas. 
    // Otro desafío importante consiste en coordinar servicios de emergencia, hospitales, policía y bomberos durante accidentes, desastres naturales o 
    // eventos masivos. El sistema también debe generar reportes estadísticos sobre movilidad urbana, seguridad, consumo de recursos y eficiencia operativa 
    // de la ciudad. La plataforma debe diseñarse de manera modular y escalable para permitir futuras integraciones con inteligencia artificial, vehículos autónomos, drones urbanos y sistemas predictivos capaces de anticipar problemas urbanos antes de que ocurran.

    public String monitorearTransito(int congestion) {
        if (congestion > 80) {
            return "Alerta: Congestión vehicular alta.";
        }
        return "Tránsito fluido.";
    }

    public String monitorearServicios(int energia, int basura) {
        String mensaje = "";
        if (energia > 500) {
            mensaje += "Optimizar alumbrado público. ";
        }
         else if (basura > 70) {
            mensaje += "Enviar recolección de residuos. ";
        }
        return mensaje.isEmpty() ? "Servicios funcionando correctamente." : mensaje;
    }

    public String monitorearAmbiente(String calidadAire) {
        if (calidadAire.equalsIgnoreCase("Mala")) {
            return "Alerta ambiental por mala calidad del aire.";
        }
        return "Calidad ambiental estable.";
    }

    public String monitorearSeguridad(boolean incidente) {
        return incidente ? "Incidente de seguridad reportado." : "Zona segura.";
    }

    public String coordinarEmergencias(boolean emergencia) {
        return emergencia ? "Coordinando policía, bomberos y hospitales." : "Sin emergencias activas.";
    }

    public String generarReporte(String t, String s, String a, String seg, String e) {
        return "\n--- REPORTE CIUDAD INTELIGENTE ---" +
               "\nTransito: " + t +
               "\nServicios: " + s +
               "\nAmbiente: " + a +
               "\nSeguridad: " + seg +
               "\nEmergencias: " + e;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        caso37 sistema = new caso37();

        System.out.println("Nivel de congestión (0-100):");
        int congestion = sc.nextInt();

        System.out.println("Consumo de energía:");
        int energia = sc.nextInt();

        System.out.println("Nivel de basura (0-100):");
        int basura = sc.nextInt();
        sc.nextLine();

        System.out.println("Calidad del aire (Buena/Mala):");
        String aire = sc.nextLine();

        System.out.println("¿Incidente de seguridad? (true/false):");
        boolean incidente = sc.nextBoolean();

        System.out.println("¿Emergencia activa? (true/false):");
        boolean emergencia = sc.nextBoolean();

        String t = sistema.monitorearTransito(congestion);
        String s = sistema.monitorearServicios(energia, basura);
        String a = sistema.monitorearAmbiente(aire);
        String seg = sistema.monitorearSeguridad(incidente);
        String e = sistema.coordinarEmergencias(emergencia);

        System.out.println(sistema.generarReporte(t, s, a, seg, e));
    }
}
