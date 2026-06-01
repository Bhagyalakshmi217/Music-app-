package com.example.music;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnPlay).setOnClickListener(v -> {
            Intent intent = new Intent(this, MusicService.class);
            intent.setAction("PLAY");
            startService(intent);
        });

        findViewById(R.id.btnPause).setOnClickListener(v -> {
            Intent intent = new Intent(this, MusicService.class);
            intent.setAction("PAUSE");
            startService(intent);
        });

        findViewById(R.id.btnStop).setOnClickListener(v -> {
            Intent intent = new Intent(this, MusicService.class);
            intent.setAction("STOP");
            startService(intent);
        });
    }
}
