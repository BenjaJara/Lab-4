public class Gato extends Mascota {
    private boolean esDelInterior;

    public Gato(String nombre, int edad, boolean esDelInterior) {
        super(nombre, edad);
        this.esDelInterior = esDelInterior;
    }

    @Override
    public void hacerSonido() {
        System.out.println("El gato maúlla: miau");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Es de interior: " + (esDelInterior ? "Sí" : "No"));
    }
}