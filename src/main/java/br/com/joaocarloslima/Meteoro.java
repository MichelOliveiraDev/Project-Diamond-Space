package br.com.joaocarloslima;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;
import java.util.Random;

public class Meteoro extends Asset {

    private int tamanho;
    private int poder;

    public Meteoro(int x, int y, Direcao direcao, int velocidade) {
        super(x, y, velocidade, direcao);

        Random r = new Random();
        this.tamanho = r.nextInt(8) + 1;
        this.poder = this.tamanho;

        String path = "/br/com/joaocarloslima/images/meteoro/meteoro" + tamanho + ".png";
        this.imagem = new ImageView(new Image(Objects.requireNonNull(
                Meteoro.class.getResourceAsStream(path),
                "Imagem meteoro não encontrada: " + path
        )));

        // ajustar tamanho do sprite se necessário
        this.imagem.setFitWidth(40);
        this.imagem.setFitHeight(40);

        // posição inicial do visual
        this.imagem.setLayoutX(this.x);
        this.imagem.setLayoutY(this.y);
    }

    public int getPoder() {
        return poder;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void tomarTiro(Tiro tiro) {
        this.poder -= tiro.getPoder();
    }
}
