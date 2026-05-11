import java.util.Scanner;

public class caso16 {

//     Caso 16: Sistema inteligente de gestión aeroportuaria y control de equipajes: 
// Un aeropuerto internacional con miles de pasajeros diarios necesita implementar 
// un sistema inteligente capaz de controlar el flujo de viajeros, coordinar vuelos 
// y administrar el transporte de equipajes en tiempo real. El sistema debe registrar 
// información sobre pasajeros, aerolíneas, horarios de vuelo, conexiones internacionales, 
// puertas de embarque y ubicación de maletas dentro de las terminales aéreas. El objetivo
// principal es optimizar las operaciones aeroportuarias y reducir retrasos, pérdidas de 
// equipaje y problemas de seguridad. La complejidad del sistema radica en que cada minuto 
// ocurren múltiples cambios operativos relacionados con retrasos climáticos, cancelaciones 
// de vuelos, cambios de puerta de embarque o saturación de pasajeros en determinadas áreas. 
// El programa debe analizar continuamente toda esta información para reorganizar automáticamente 
// horarios, rutas de equipaje y asignaciones de puertas de embarque sin afectar la operación 
// general del aeropuerto. 


    public String registrarPasajero(String nombre, String vuelo) {
        return "Pasajero " + nombre + " registrado en el vuelo " + vuelo;
    }

    public String gestionarVuelo(String vuelo, String puerta, boolean retrasoClimatico) {
        if (retrasoClimatico) {
            puerta = "Puerta B12 (cambio por clima)";
        }
        return "Vuelo " + vuelo + " asignado a " + puerta;
    }

    public String rastrearEquipaje(String codigoMaleta, String ubicacion) {
        if (!ubicacion.equalsIgnoreCase("Terminal correcta")) {
            return "Equipaje " + codigoMaleta + " en ubicación incorrecta: " + ubicacion;
        }
        return "Equipaje " + codigoMaleta + " en ubicación correcta.";
    }

    public String reorganizarOperacion(boolean saturacion) {
        if (saturacion) {
            return "Reorganización activada: reasignación de puertas por saturación.";
        }
        return "Operación estable.";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        caso16 sistema = new caso16();

        System.out.println("Nombre del pasajero:");
        String nombre = sc.nextLine();

        System.out.println("Número de vuelo:");
        String vuelo = sc.nextLine();

        System.out.println("Puerta asignada:");
        String puerta = sc.nextLine();

        System.out.println("¿Retraso climático? (true/false):");
        boolean clima = sc.nextBoolean();
        sc.nextLine();

        System.out.println("Código de maleta:");
        String maleta = sc.nextLine();

        System.out.println("Ubicación de maleta:");
        String ubicacion = sc.nextLine();

        System.out.println("¿Saturación de pasajeros? (true/false):");
        boolean saturacion = sc.nextBoolean();

        System.out.println(sistema.registrarPasajero(nombre, vuelo));
        System.out.println(sistema.gestionarVuelo(vuelo, puerta, clima));
        System.out.println(sistema.rastrearEquipaje(maleta, ubicacion));
        System.out.println(sistema.reorganizarOperacion(saturacion));
    }
}