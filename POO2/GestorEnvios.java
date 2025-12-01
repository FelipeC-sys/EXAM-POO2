public class GestorEnvios {
    
    Envio[] envios;
    int contador = 0;

    public GestorEnvios(int capacidad) {
        envios = new Envio[capacidad];
    }

    public void agregarEnvio(Envio e) {
        envios[contador] = e;
        contador++;
    }
}
