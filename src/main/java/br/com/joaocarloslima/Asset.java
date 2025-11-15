package br.com.joaocarloslima;

import javafx.scene.image.ImageView;

public abstract class Asset {

    protected int x;
    protected int y;
    protected ImageView imagem;
    protected int velocidade;
    protected Direcao direcao;

    public Asset(int x, int y, int velocidade, Direcao direcao) {
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;
        this.direcao = direcao;
    }

    // mover só quando direcao estiver definida
    public void mover() {
        if (direcao == null) return;

        switch (direcao) {
            case CIMA:
                y -= velocidade;
                break;
            case BAIXO:
                y += velocidade;
                break;
            case ESQUERDA:
                x -= velocidade;
                break;
            case DIREITA:
                x += velocidade;
                break;
        }
    }

    public boolean colidiuCom(Asset asset) {
        return x < asset.x + 50 &&
                x + 50 > asset.x &&
                y < asset.y + 50 &&
                y + 50 > asset.y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public ImageView getImagem() { return imagem; }

    public void setDirecao(Direcao direcao) { this.direcao = direcao; }
    public void setImagem(ImageView imagem) { this.imagem = imagem; }
}
