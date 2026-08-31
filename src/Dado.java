import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Dado {

    private int numero;
    private Random r = new Random(); // generador de números aleatorios

    public void lanzar() {
        numero = r.nextInt(6) + 1;
    }

    public void mostrar(JLabel lbl) {
        String rutaImagen = "imagenes/" + numero + ".jpg";
        ImageIcon imgDado = new ImageIcon(getClass().getResource(rutaImagen));
        lbl.setIcon(imgDado);
    }

    public int getNumero() {
        return numero;
    }

}
