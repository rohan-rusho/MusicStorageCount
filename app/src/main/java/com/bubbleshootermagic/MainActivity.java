package com.bubbleshootermagic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextStorageGB, editTextSongMB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textMusicStorageCountResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextStorageGB = findViewById(R.id.editTextStorageGB);
        editTextSongMB = findViewById(R.id.editTextSongMB);
        btnCalculate = findViewById(R.id.btnCalculateMusicStorageCount);
        btnCopy = findViewById(R.id.btnCopyMusicStorageCount);
        btnShare = findViewById(R.id.btnShareMusicStorageCount);
        btnReset = findViewById(R.id.btnResetMusicStorageCount);
        resultCard = findViewById(R.id.resultCardMusicStorageCount);
        textMusicStorageCountResult = findViewById(R.id.textMusicStorageCountResult);

        resultCard.setVisibility(View.VISIBLE);
        textMusicStorageCountResult.setText("Songs storable will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMusicStorageCount();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateMusicStorageCount() {
        String gbStr = editTextStorageGB.getText().toString().trim();
        String mbStr = editTextSongMB.getText().toString().trim();

        if (gbStr.isEmpty() || mbStr.isEmpty()) {
            Toast.makeText(this, "Enter storage and song size.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double storageGB = Double.parseDouble(gbStr);
            double songMB = Double.parseDouble(mbStr);

            if (storageGB <= 0 || songMB <= 0) {
                resultText = "Storage and song size must be > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double totalMB = storageGB * 1024;
                int songCount = (int)(totalMB / songMB);
                resultText = "Songs Storable: " + songCount;
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textMusicStorageCountResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textMusicStorageCountResult.setText("Songs storable will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("MusicStorageCount Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextStorageGB.setText("");
        editTextSongMB.setText("");
        resultText = "";
        textMusicStorageCountResult.setText("Songs storable will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}