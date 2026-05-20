package br.ulbra.jokenpo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    int pontuacaoJogador = 0;
    int pontuacaoApp = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void selecionadoPedra(View view) {
        opcaoSelecionado("pedra");
    }

    public void selecionadoPapel(View view) {
        opcaoSelecionado("papel");
    }

    public void selecionadoTesoura(View view) {
        opcaoSelecionado("tesoura");
    }

    public void opcaoSelecionado(String opcaoSelecionada) {

        ImageView imageResultado = findViewById(R.id.imgApp);
        TextView txtResultado = findViewById(R.id.txtResultado);

        String opcoes[] = {"pedra", "papel", "tesoura"};
        String opcaoApp = opcoes[new Random().nextInt(3)];

        if (opcaoApp.equals("pedra")) {
            imageResultado.setImageResource(R.drawable.pedra);
        } else if (opcaoApp.equals("papel")) {
            imageResultado.setImageResource(R.drawable.papel);
        } else {
            imageResultado.setImageResource(R.drawable.tesoura);
        }

        if ((opcaoApp.equals("tesoura") && opcaoSelecionada.equals("papel")) ||
                (opcaoApp.equals("papel") && opcaoSelecionada.equals("pedra")) ||
                (opcaoApp.equals("pedra") && opcaoSelecionada.equals("tesoura"))) {

            txtResultado.setText("Resultado: Você PERDEU... :(");
            pontuacaoApp++;

        } else if ((opcaoSelecionada.equals("tesoura") && opcaoApp.equals("papel")) ||
                (opcaoSelecionada.equals("papel") && opcaoApp.equals("pedra")) ||
                (opcaoSelecionada.equals("pedra") && opcaoApp.equals("tesoura"))) {

            txtResultado.setText("Resultado: Você GANHOU... ;D");
            pontuacaoJogador++;

        } else {
            txtResultado.setText("Resultado: Vocês EMPATARAM... :|");
        }

        atualizarPlacar();
    }

    public void atualizarPlacar() {
        TextView txtPlacar = findViewById(R.id.txtPlacar);
        txtPlacar.setText("Jogador: " + pontuacaoJogador + " - App: " + pontuacaoApp);
    }

    public void reiniciarJogo(View view) {

        pontuacaoJogador = 0;
        pontuacaoApp = 0;

        atualizarPlacar();

        ImageView imageResultado = findViewById(R.id.imgApp);
        imageResultado.setImageResource(R.drawable.padrao);

        TextView txtResultado = findViewById(R.id.txtResultado);
        txtResultado.setText("Resultado: ???");
    }
}