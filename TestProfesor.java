package ejercicio05;

public class TestProfesor {
    public static void main(String[] args) {
        Profesor prof1 = new Profesor("Laura Gómez", 2400.50, "Informática");

        System.out.println("--- Información inicial ---");
        prof1.mostrarInformacion();

        System.out.println();
        System.out.println("--- Cambiando salario a 0 ---");
        prof1.setSalario(0);
        System.out.println("Nuevo salario: " + prof1.getSalario());

        System.out.println();
        System.out.println("--- Intentando salario negativo ---");
        try {
            prof1.setSalario(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada correctamente: " + e.getMessage());
        }

        System.out.println();
        System.out.println("--- Estado final ---");
        prof1.mostrarInformacion();
    }
}
