package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogo {

    private Nave nave;
    private List<Asset> assets;
    private int pontos = 0;
    private int nivel = 0;

    public Jogo() {
        assets = new ArrayList<>();
        nave = new Nave(300, 500, 5, Direcao.ESQUERDA);
        assets.add(nave);
    }

    public Nave getNave() {
        return nave;
    }

    public List<Asset> getAssets() {
        return assets;
    }

    public int getPontos() {
        return pontos;
    }

    public int getNivel() {
        return nivel;
    }

    public Tiro atirar(int poder) {
        Tiro t = nave.atirar(poder);
        assets.add(t);
        return t;
    }

    public Tiro atirar() {
        return atirar(1);
    }

    public Meteoro criarMeteoro() {
        Random r = new Random();
        int x = r.nextInt(640);
        int y = 0;
        int velocidade = 2 + nivel;
        Meteoro m = new Meteoro(x, y, Direcao.BAIXO, velocidade);
        assets.add(m);
        return m;
    }

    public void pontuar() {
        pontos++;

        int novoNivel = pontos / 10;
        if (novoNivel >= 4) {
            nivel = 4; // trava o nível no máximo
        } else {
            nivel = novoNivel;
        }
    }

}
