import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) throws Exception {
        ArrayList<Dispositivo> dispositivos = new ArrayList<>();

        Lampada lampada = new Lampada("Sala", "Branca", 20);
        Termostato termo = new Termostato("Quarto", 20);
        Camera cam = new Camera("Entrada", true);

        dispositivos.add(lampada);
        dispositivos.add(termo);
        dispositivos.add(cam);

        for (Dispositivo tipoDispositivo : dispositivos) {

            tipoDispositivo.ligar();
            tipoDispositivo.exibirStatus();
            tipoDispositivo.funcionar();

        }
    }
}