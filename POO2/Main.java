public class Main {
    public static void main(String[] args) {
        GestorEnvios gestor = new GestorEnvios(4);

        gestor.agregarEnvio(new EnvioLocal("EL01", "Felipe  -", 12000, 15));
        gestor.agregarEnvio(new EnvioLocal("EL02", "Julieth -", 10000, 8));
        gestor.agregarEnvio(new EnvioInternacional("EI03", "Andres  -", 30000, 6000));
        gestor.agregarEnvio(new EnvioInternacional("EI04", "Silvana -", 35000, 8000));

        double total = 0;

        for (int i = 0; i < gestor.contador; i++) {
            Envio actual = gestor.envios[i]; 
            System.out.println(actual.obtenerDetalles());
            total += actual.calcularCostoTotal();
        }

        System.out.println(" Costo total: " + total);
    }
}
