package br.com.joaocarloslima;

public class Nave extends Asset {

    public Nave(int x, int y, int velocidade, Direcao direcao) {
        super(x, y, velocidade, direcao);
        // Não carregamos imagem aqui. imagem virá do FXML via setImagem()
    }

    public Tiro atirar(int poder) {
        // cria o tiro saindo ligeiramente acima do centro da nave
        int tiroX = this.x + 16;   // ajuste fino visual
        int tiroY = this.y - 10;
        return new Tiro(tiroX, tiroY, 10, Direcao.CIMA, poder);
    }

    @Override
    public void mover() {
        super.mover();

        if (x < 0) x = 0;
        if (x > 640 - 50) x = 640 - 50;
    }
}
