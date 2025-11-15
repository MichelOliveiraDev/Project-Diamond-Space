package br.com.joaocarloslima;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

public class Controller implements Initializable {

    @FXML
    ImageView imgNave;   // imagem do FXML
    @FXML
    AnchorPane pane;
    @FXML
    Label level;
    @FXML
    Label pontos;

    private int frame = 0;
    private Jogo jogo;
    private int lastNivel = -1;

    private final String[] SKINS = {
            "/br/com/joaocarloslima/images/ships/playerShip1_blue.png",
            "/br/com/joaocarloslima/images/ships/playerShip1_green.png",
            "/br/com/joaocarloslima/images/ships/playerShip1_orange.png",
            "/br/com/joaocarloslima/images/ships/playerShip1_red.png"
    };

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        jogo = new Jogo();

        // Liga a nave lógica à imagem do FXML
        jogo.getNave().setImagem(imgNave);

        // Sincroniza posição inicial (usa posição do FXML)
        jogo.getNave().x = (int) imgNave.getLayoutX();
        jogo.getNave().y = (int) imgNave.getLayoutY();

        // garante foco (precisa para receber teclas)
        Platform.runLater(() -> pane.requestFocus());

        clockThread();
    }

    // Key handlers são referenciados no FXML: onKeyPressed / onKeyReleased
    public void keyPressed(KeyEvent event) {
        KeyCode code = event.getCode();
        if (code == KeyCode.LEFT) {
            jogo.getNave().setDirecao(Direcao.ESQUERDA);
        } else if (code == KeyCode.RIGHT) {
            jogo.getNave().setDirecao(Direcao.DIREITA);
        } else if (code == KeyCode.SPACE) {
            atirar();
        }
    }

    public void keyReleased(KeyEvent event) {
        KeyCode code = event.getCode();
        if (code == KeyCode.LEFT || code == KeyCode.RIGHT) {
            // para o movimento horizontal ao soltar a tecla
            jogo.getNave().setDirecao(null);
        }
    }

    private void atualizar() {
        try {
            frame++;

            if (frame % 100 == 0) {
                Meteoro meteoro = jogo.criarMeteoro();
                pane.getChildren().add(meteoro.getImagem());
            }

            // snapshot da lista para evitar problemas com remoção durante iteração internamente
            List<Asset> snapshot = new ArrayList<>(jogo.getAssets());
            Iterator<Asset> it = snapshot.iterator();

            while (it.hasNext()) {
                Asset asset = it.next();

                // mover cada asset (mover só faz algo quando direcao != null)
                asset.mover();

                // sincroniza a imagem se existir (pode ser a imgNave do FXML)
                if (asset.getImagem() != null) {
                    asset.getImagem().setLayoutX(asset.getX());
                    asset.getImagem().setLayoutY(asset.getY());
                }

                // remover se saiu da tela
                if (asset.getY() > 480 || asset.getY() < 0 || asset.getX() > 640 || asset.getX() < 0) {
                    // remover da cena e do jogo (checa existência)
                    if (asset.getImagem() != null) pane.getChildren().remove(asset.getImagem());
                    jogo.getAssets().remove(asset);
                    continue;
                }

                // colisões Tiro x Meteoro
                if (asset instanceof Tiro) {
                    Tiro tiro = (Tiro) asset;

                    // procura meteoros (usando snapshot para evitar CME)
                    for (Asset a2 : new ArrayList<>(jogo.getAssets())) {
                        if (a2 instanceof Meteoro) {
                            Meteoro meteoro = (Meteoro) a2;

                            if (tiro.colidiuCom(meteoro)) {
                                meteoro.tomarTiro(tiro);

                                // remove o tiro
                                if (tiro.getImagem() != null) pane.getChildren().remove(tiro.getImagem());
                                jogo.getAssets().remove(tiro);

                                // meteoro destruído?
                                if (meteoro.getPoder() <= 0) {
                                    if (meteoro.getImagem() != null) pane.getChildren().remove(meteoro.getImagem());
                                    jogo.getAssets().remove(meteoro);
                                    jogo.pontuar();
                                }

                                break; // tiro só atinge um meteoro
                            }
                        }
                    }
                }
            } // fim iteração

            // atualizar HUD
            pontos.setText(String.valueOf(jogo.getPontos()));
            level.setText(String.valueOf(jogo.getNivel()));

            // atualiza skin se necessário
            if (jogo.getNivel() != lastNivel) {
                lastNivel = jogo.getNivel();
                atualizarSkinNave(lastNivel);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void atualizarSkinNave(int nivel) {
        int idx = Math.max(0, Math.min(nivel, SKINS.length - 1));
        String path = SKINS[idx];
        try {
            Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream(path),
                    "Skin da nave não encontrada: " + path));
            imgNave.setImage(img);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void clockThread() {
        Thread thread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(20);
                    Platform.runLater(this::atualizar);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    private void atirar() {
        // poder baseado no nível atual (1..5)
        int poder = Math.max(1, Math.min(jogo.getNivel() + 1, 4));
        Tiro tiro = jogo.atirar(poder);

        // posiciona visual do tiro usando a posição lógica da nave (centro aproximado)
        if (tiro.getImagem() != null) {
            tiro.getImagem().setLayoutX(tiro.getX());
            tiro.getImagem().setLayoutY(tiro.getY());
            pane.getChildren().add(tiro.getImagem());
        }
    }
}
