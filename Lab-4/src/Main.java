public class Main {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Rex", 5, "Pastor Aleman");
        Gato miGato = new Gato("Luna", 3, true);

        System.out.println("--- Información del Perro ---");
        miPerro.mostrarInfo();
        miPerro.hacerSonido();

        System.out.println("\n--- Información del Gato ---");
        miGato.mostrarInfo();
        miGato.hacerSonido();
    }
}