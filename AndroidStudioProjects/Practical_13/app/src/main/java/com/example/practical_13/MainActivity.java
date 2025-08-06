package com.example.practical_13;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.VideoView;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button playAudioBtn, playVideoBtn;
    private VideoView videoView;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playAudioBtn = findViewById(R.id.play_audio_btn);
        playVideoBtn = findViewById(R.id.play_video_btn);
        videoView = findViewById(R.id.video_view);

        // Set up audio button to start audio directly
        playAudioBtn.setOnClickListener(v -> {
            String audioFilePath = "android.resource://" + getPackageName() + "/" + R.raw.audio_sample; // Replace with actual audio file path
            mediaPlayer = MediaPlayer.create(MainActivity.this, Uri.parse(audioFilePath));
            mediaPlayer.start(); // Start playing audio directly
        });

        // Set up video button to start video directly
        playVideoBtn.setOnClickListener(v -> {
            String videoFilePath = "android.resource://" + getPackageName() + "/" + R.raw.sample_video; // Replace with actual video file path
            videoView.setVisibility(View.VISIBLE);
            videoView.setVideoURI(Uri.parse(videoFilePath));
            videoView.start(); // Start playing video directly
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Release media player if it's active
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
