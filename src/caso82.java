import java.util.Scanner;

public class caso82 {

    // Caso 82: Sistema inteligente de administración y monitoreo de redes de distribución de combustibles: 
    // Una empresa multinacional de combustibles necesita implementar un sistema inteligente capaz de controlar 
    // refinerías, oleoductos, estaciones de servicio y transporte de combustibles en diferentes regiones del país. 
    // El sistema debe registrar información sobre niveles de almacenamiento, presión de tuberías, consumo de combustible, 
    // rutas de distribución y funcionamiento de bombas industriales en tiempo real. La complejidad del problema radica 
    // en que cualquier fuga, explosión o interrupción en el suministro puede generar graves impactos económicos, 
    // ambientales y sociales. El programa debe analizar continuamente datos provenientes de sensores industriales para 
    // detectar fugas, cambios peligrosos de presión, contaminación de combustibles o fallas mecánicas en equipos de 
    // transporte y almacenamiento. Además, el sistema debe coordinar simultáneamente el abastecimiento de gasolina, 
    // diésel y otros derivados hacia miles de estaciones de servicio. También debe optimizar rutas logísticas y controlar 
    // inventarios para evitar desabastecimientos o pérdidas operativas. Otro desafío importante consiste en garantizar el 
    // cumplimiento de normas ambientales y protocolos de seguridad industrial durante el transporte y almacenamiento de 
    // sustancias inflamables. El sistema también debe detectar posibles robos de combustible o accesos no autorizados a 
    // instalaciones estratégicas. Asimismo, la plataforma debe generar reportes detallados sobre consumo energético, 
    // eficiencia logística, incidentes de seguridad y rentabilidad operativa. El diseño debe ser modular y escalable para 
    // permitir futuras integraciones con inteligencia artificial, sensores autónomos y sistemas predictivos avanzados de 
    // control energético. 

    public String controlarAlmacenamiento(int nivel) {
        if (nivel < 500) {
            return "Bajo nivel de almacenamiento. Riesgo de desabastecimiento.";
        }
        return "Almacenamiento estable.";
    }

    public String monitorearOleoductos(int presion) {
        if (presion > 100) {
            return "Posible fuga por alta presión en oleoducto.";
        }
        return "Presión normal en tuberías.";
    }

    public String gestionarEstaciones(int consumo) {
        if (consumo > 1000) {
            return "Enviar suministro urgente a estaciones.";
        }
        return "Consumo controlado en estaciones.";
    }

    public String optimizarRutas(boolean bloqueoRuta) {
        return bloqueoRuta ? "Recalculando rutas de distribución." : "Rutas operativas normales.";
    }

    public String validarSeguridad(boolean normaAmbiental) {
        return normaAmbiental ? "Cumple normas ambientales." : "⚠ Incumplimiento de normas ambientales.";
    }

    public String detectarAccesos(boolean accesoNoAutorizado) {
        return accesoNoAutorizado ? "⚠ Alerta: posible robo de combustible." : "Instalaciones seguras.";
    }

    public String generarReporte(String a, String o, String e, String r, String s, String ac) {
        return "\n--- REPORTE RED DE COMBUSTIBLES ---" +
               "\nAlmacenamiento: " + a +
               "\nOleoductos: " + o +
               "\nEstaciones: " + e +
               "\nRutas: " + r +
               "\nSeguridad ambiental: " + s +
               "\nAccesos: " + ac;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        caso82 sistema = new caso82();

        System.out.println("Nivel de almacenamiento:");
        int nivel = sc.nextInt();

        System.out.println("Presión de oleoducto:");
        int presion = sc.nextInt();

        System.out.println("Consumo en estaciones:");
        int consumo = sc.nextInt();

        System.out.println("¿Bloqueo en ruta? (true/false):");
        boolean bloqueo = sc.nextBoolean();

        System.out.println("¿Cumple norma ambiental? (true/false):");
        boolean norma = sc.nextBoolean();

        System.out.println("¿Acceso no autorizado? (true/false):");
        boolean acceso = sc.nextBoolean();

        String a = sistema.controlarAlmacenamiento(nivel);
        String o = sistema.monitorearOleoductos(presion);
        String e = sistema.gestionarEstaciones(consumo);
        String r = sistema.optimizarRutas(bloqueo);
        String s = sistema.validarSeguridad(norma);
        String ac = sistema.detectarAccesos(acceso);

        System.out.println(sistema.generarReporte(a, o, e, r, s, ac));
    }
}


