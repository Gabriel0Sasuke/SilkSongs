package com.etec.gabriel_portes_silksongs;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Importações
import android.view.View;
import android.media.MediaPlayer;
import java.util.Random;

public class silkSong extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_silk_song);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    // Codigo
    MediaPlayer mediaPlayer;

    public void tocarSom(View view) {
        String id = "";
        int idRes = view.getId();

        if (idRes == R.id.Guarana) id = "guarana";
        else if (idRes == R.id.Skill) id = "skill";
        else if (idRes == R.id.Besta) id = "besta";
        else if (idRes == R.id.Die) id = "die";
        else if (idRes == R.id.Lace) id = "lace";
        else if (idRes == R.id.LaceSombria) id = "lacesombria";
        else if (idRes == R.id.MaeSeda) id = "maeseda";
        else if (idRes == R.id.Shakra) id = "shakra";
        else if (idRes == R.id.Garmond) id = "garmond";
        else if (idRes == R.id.Sherma) id = "sherma";

        if (id.equals("lace") || id.equals("lacesombria")) {
            int aleatorio = new Random().nextInt(2) + 1; // Gera 1 ou 2
            id = id + aleatorio; // Vira "lace1", "lace2", etc.
        }

        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        int idRaw = getResources().getIdentifier(id, "raw", getPackageName());

        if (idRaw != 0) {
            mediaPlayer = MediaPlayer.create(this, idRaw);
            mediaPlayer.start();
        }
    }

}