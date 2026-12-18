package com.x.talkingheros.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.x.talkingheros.R;

import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public final class VideoGalleryActivity extends AppCompatActivity {

    private RecyclerView rvVideos;
    private TextView tvEmpty;
    private View playerContainer;
    private VideoView videoPlayer;
    private final List<File> videoFiles = new ArrayList<>();
    private VideoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_gallery);

        rvVideos = findViewById(R.id.rvVideos);
        tvEmpty = findViewById(R.id.tvEmptyGallery);
        playerContainer = findViewById(R.id.playerContainer);
        videoPlayer = findViewById(R.id.videoPlayer);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnClosePlayer).setOnClickListener(v -> {
            videoPlayer.stopPlayback();
            playerContainer.setVisibility(View.GONE);
        });

        rvVideos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VideoAdapter();
        rvVideos.setAdapter(adapter);
        loadVideos();
    }

    private void loadVideos() {
        videoFiles.clear();
        File dir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (dir != null && dir.exists()) {
            File[] files = dir.listFiles((d, name) -> name.endsWith(".mp4"));
            if (files != null) {
                Arrays.sort(files, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
                Collections.addAll(videoFiles, files);
            }
        }
        tvEmpty.setVisibility(videoFiles.isEmpty() ? View.VISIBLE : View.GONE);
        rvVideos.setVisibility(videoFiles.isEmpty() ? View.GONE : View.VISIBLE);
        adapter.notifyDataSetChanged();
    }

    private void playVideo(File file) {
        playerContainer.setVisibility(View.VISIBLE);
        videoPlayer.setVideoURI(Uri.fromFile(file));
        videoPlayer.setOnCompletionListener(mp -> playerContainer.setVisibility(View.GONE));
        videoPlayer.start();
    }

    private void shareVideo(File file) {
        Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("video/mp4");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_video_text));
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(intent, getString(R.string.share_video_title)));
    }

    private final class VideoAdapter extends RecyclerView.Adapter<VideoHolder> {
        @NonNull
        @Override
        public VideoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video, parent, false);
            return new VideoHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VideoHolder h, int position) {
            File f = videoFiles.get(position);
            h.tvTitle.setText(f.getName());
            long kb = Math.max(1L, f.length() / 1024L);
            String date = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(new Date(f.lastModified()));
            h.tvMeta.setText(date + " • " + kb + " KB");

            h.ivThumb.setImageBitmap(null);
            new Thread(() -> {
                Bitmap thumb = extractThumb(f);
                if (thumb != null) {
                    h.ivThumb.post(() -> h.ivThumb.setImageBitmap(thumb));
                }
            }).start();

            h.btnPlay.setOnClickListener(v -> playVideo(f));
            h.btnShare.setOnClickListener(v -> shareVideo(f));
            h.btnDelete.setOnClickListener(v -> {
                if (f.delete()) {
                    loadVideos();
                }
            });
        }

        @Override
        public int getItemCount() {
            return videoFiles.size();
        }
    }

    private static Bitmap extractThumb(File f) {
        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
        try {
            mmr.setDataSource(f.getAbsolutePath());
            return mmr.getFrameAtTime(200_000L);
        } catch (Throwable ignored) {
            return null;
        } finally {
            try {
                mmr.release();
            } catch (Exception ignored) {
            }
        }
    }

    private static final class VideoHolder extends RecyclerView.ViewHolder {
        final ImageView ivThumb;
        final TextView tvTitle;
        final TextView tvMeta;
        final Button btnPlay;
        final Button btnShare;
        final ImageButton btnDelete;

        VideoHolder(@NonNull View itemView) {
            super(itemView);
            ivThumb = itemView.findViewById(R.id.ivThumb);
            tvTitle = itemView.findViewById(R.id.tvVideoTitle);
            tvMeta = itemView.findViewById(R.id.tvVideoMeta);
            btnPlay = itemView.findViewById(R.id.btnPlay);
            btnShare = itemView.findViewById(R.id.btnShare);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
