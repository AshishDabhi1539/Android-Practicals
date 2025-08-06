package com.example.practical_13;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private ImageView songImage;
    private SeekBar seekBar;
    private Button btnPlayPause, btnNext, btnPrevious;
    private TextView songTitle;
    private int[] songs = {R.raw.song1, R.raw.song2,R.raw.song3};
    private int[] images = {R.drawable.image1, R.drawable.image2,R.drawable.image3};
    private String[] titles = {"Mena Rani", "Kina Chir","Ae dil hai mushkil"};
    private int currentSongIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        songImage = findViewById(R.id.song_image);
        seekBar = findViewById(R.id.audio_seekbar);
        btnPlayPause = findViewById(R.id.btn_play_pause);
        btnNext = findViewById(R.id.btn_next);
        btnPrevious = findViewById(R.id.btn_previous);
        songTitle = findViewById(R.id.song_title);

        // Set initial song, image, and title
        setSong(currentSongIndex);

        // Play/Pause Toggle Button
        btnPlayPause.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    btnPlayPause.setText("▶");
                } else {
                    mediaPlayer.start();
                    btnPlayPause.setText("⏸");
                    updateSeekBar();
                }
            }
        });

        // Next Button
        btnNext.setOnClickListener(v -> {
            currentSongIndex = (currentSongIndex + 1) % songs.length;
            setSong(currentSongIndex);
        });

        // Previous Button
        btnPrevious.setOnClickListener(v -> {
            currentSongIndex = (currentSongIndex - 1 + songs.length) % songs.length;
            setSong(currentSongIndex);
        });

        // SeekBar Change Listener
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setSong(int index) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, songs[index]);
        songImage.setImageResource(images[index]);
        songTitle.setText(titles[index]);
        seekBar.setMax(mediaPlayer.getDuration());
        btnPlayPause.setText("▶");
        mediaPlayer.setOnCompletionListener(mp -> btnNext.performClick());
    }

    private void updateSeekBar() {
        new Thread(() -> {
            while (mediaPlayer != null && mediaPlayer.isPlaying()) {
                seekBar.setProgress(mediaPlayer.getCurrentPosition());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
