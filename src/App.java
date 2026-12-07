//importacion de la biblioteca de processing
import processing.core.PApplet;
public class App extends PApplet {

    // Variables globales
    int totalFilas = 5;
    int totalColumnas = 5;
    int totalRects;
    float[][] cuadradosVal;
    int espacio = 10;
    int espacioVentana = 50;
    float tamanoCuadro;
    public static void main(String[] args) {
        PApplet.main("App");
    }

    //Tamaño de la ventana
    @Override
    public void settings() {
        size(600, 600);
    }

    //Fondo cambiante de color
    public void setup() {
     totalRects = totalFilas * totalColumnas;

        cuadradosVal = new float[totalRects][5];

        float anchoDisponible =
                (width - 2 * espacioVentana -
                (totalColumnas - 1) * espacio) / totalColumnas;

        float altoDisponible =
                (height - 2 * espacioVentana -
                (totalFilas - 1) * espacio) / totalFilas;

        tamanoCuadro = min(anchoDisponible, altoDisponible);

        float inicioX = (width -
                (totalColumnas * tamanoCuadro +
                (totalColumnas - 1) * espacio)) / 2;

        float inicioY = (height -
                (totalFilas * tamanoCuadro +
                (totalFilas - 1) * espacio)) / 2;

        int i = 0;
        int contador = 0;

        while (i < totalFilas) {

            int j = 0;

            while (j < totalColumnas) {

                cuadradosVal[contador][0] =
                        inicioX + j * (tamanoCuadro + espacio);
                cuadradosVal[contador][1] =
                        inicioY + i * (tamanoCuadro + espacio);
                cuadradosVal[contador][2] = tamanoCuadro;
                cuadradosVal[contador][3] = tamanoCuadro;
                cuadradosVal[contador][4] = 8;

                contador++;
                j++;
            }

            i++;
        }
    }

    
    @Override
    public void draw() {
   
        background(205);

        int i = 0;

        while (i < totalRects) {

            drawQuad(cuadradosVal[i]);

            i++;
        }
    }
//Detector para el cambio de color si el cursor esta encima o no :o
    boolean mouseIsOver(float[] parametros) {

        boolean isInRangeX =
                (mouseX > parametros[0] &&
                mouseX <= parametros[0] + parametros[2]);

        boolean isInRangeY =
                (mouseY > parametros[1] &&
                mouseY <= parametros[1] + parametros[3]);

        return isInRangeX && isInRangeY;
    }

    void drawQuad(float[] parametros) {
        //parametros para el borde de los cuadros
        stroke(30);
        strokeWeight(1);

        if (mouseIsOver(parametros)) {
            fill(255, 148, 200);

        } else {
            fill(255, 64, 154);
        }
        rect(
                parametros[0],
                parametros[1],
                parametros[2],
                parametros[3],
                parametros[4]);
        }
    }


