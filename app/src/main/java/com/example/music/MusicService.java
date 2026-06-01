package com.example.music;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MusicService extends Service {
    private MediaPlayer mediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();
        // Load your song from res/raw folder
        mediaPlayer = MediaPlayer.create(this, R.raw.song);
        mediaPlayer.setLooping(true); // repeat continuously
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent.getAction();
        if ("PLAY".equals(action)) {
            if (!mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        } else if ("PAUSE".equals(action)) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        } else if ("STOP".equals(action)) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            stopSelf(); // stop the service itself
        }
        return START_STICKY; // keeps service alive until explicitly stopped
    }

    @Override
    public void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null; // not binding to any activity
    }
}