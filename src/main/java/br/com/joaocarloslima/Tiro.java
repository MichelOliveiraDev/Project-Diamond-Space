package br.com.joaocarloslima;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class Tiro extends Asset {

    private int poder;

    public Tiro(int x, int y, int velocidade, Direcao direcao, int poder) {
        super(x, y, velocidade, direcao);
        this.poder = poder;

        // limita poder para 1..5 (evita index out)
        int p = Math.max(1, Math.min(poder, 4));

        String path = "/br/com/joaocarloslima/images/laser/laser" + p + ".png";

        this.imagem = new ImageView(
                new Image(Objects.requireNonNull(
                        Tiro.class.getResourceAsStream(path),
                        "Imagem do tiro não encontrada: " + path
                ))
        );

        // opcional: ajustar tamanho do tiro se quiser
        this.imagem.setFitWidth(8);
        this.imagem.setFitHeight(18);

        // posiciona visual inicialmente
        this.imagem.setLayoutX(this.x);
        this.imagem.setLayoutY(this.y);
    }

    public int getPoder() {
        return poder;
    }
}
