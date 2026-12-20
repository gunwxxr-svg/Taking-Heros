package com.x.talkingheros.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Environment;
import android.text.format.DateFormat;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.x.talkingheros.R;
import com.x.talkingheros.recorder.VideoShareHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Talking Heros My Videos gallery modeled on original VideoSharingGalleryView + VideoPlayerActivity flow.
 */
public final class VideoGalleryActivity extends AppCompatActivity {

    private final List<File> videoFiles = new ArrayList<>();
    private VideoAdapter adapter;
    private TextView tvEmpty;
    private TextView tvGalleryCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_gallery);

        View header = findViewById(R.id.galleryHeader);
        RecyclerView rv = findViewById(R.id.rvVideos);
        int baseHeaderTop = header.getPaddingTop();
        int baseRvBottom = rv.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(header, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(v.getPaddingLeft(), baseHeaderTop + bars.top, v.getPaddingRight(), v.getPaddingBottom());
            rv.setPadding(rv.getPaddingLeft(), rv.getPaddingTop(), rv.getPaddingRight(), baseRvBottom + bars.bottom);
            return insets;
        });

        findViewById(R.id.btnCloseGallery).setOnClickListener(v -> finish());
        tvEmpty = findViewById(R.id.tvEmptyGallery);
        tvGalleryCount = findViewById(R.id.tvGalleryCount);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VideoAdapter();
        rv.setAdapter(adapter);

        reloadVideos();
    }

    private void reloadVideos() {
        videoFiles.clear();
        File dir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (dir != null && dir.exists()) {
            File[] files = dir.listFiles((d, name) -> name.endsWith(".mp4"));
            if (files != null) {
                Arrays.sort(files, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
                videoFiles.addAll(Arrays.asList(files));
            }
        }
        int n = videoFiles.size();
        tvGalleryCount.setText(String.format(Locale.US, n == 1 ? "%d clip" : "%d clips", n));
        tvEmpty.setVisibility(videoFiles.isEmpty() ? View.VISIBLE : View.GONE);
        adapter.notifyDataSetChanged();
    }

    private void playInFullscreen(File f) {
        Intent i = new Intent(this, VideoPlayerActivity.class);
        i.putExtra(VideoPlayerActivity.EXTRA_VIDEO_PATH, f.getAbsolutePath());
        startActivity(i);
    }

    private void confirmDelete(File f) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete)
                .setMessage(f.getName())
                .setPositiveButton(R.string.delete, (d, w) -> {
                    //noinspection ResultOfMethodCallIgnored
                    f.delete();
                    reloadVideos();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private final class VideoAdapter extends RecyclerView.Adapter<VideoHolder> {
        @NonNull
        @Override
        public VideoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video, parent, false);
            return new VideoHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VideoHolder h, int pos) {
            File f = videoFiles.get(pos);
            h.tvTitle.setText(f.getName().replace(".mp4", ""));
            CharSequence date = DateFormat.format("MMM dd, HH:mm", f.lastModified());
            String size = Formatter.formatShortFileSize(VideoGalleryActivity.this, f.length());
            h.tvMeta.setText(date + "  •  " + size);
            h.ivThumb.setImageBitmap(null);
            h.tvDuration.setText("--:--");

            new Thread(() -> {
                MediaMetadataRetriever mmr = new MediaMetadataRetriever();
                Bitmap thumb = null;
                long durMs = 0L;
                try {
                    mmr.setDataSource(f.getAbsolutePath());
                    thumb = mmr.getFrameAtTime(200_000L, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
                    String dStr = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
                    if (dStr != null) durMs = Long.parseLong(dStr);
                } catch (Throwable ignored) {
                } finally {
                    try {
                        mmr.release();
                    } catch (Throwable ignored) {
                    }
                }
                Bitmap finalThumb = thumb;
                long sec = Math.max(0L, durMs / 1000L);
                String durLabel = (sec > 3600L) ? "0:05" : String.format(Locale.US, "%d:%02d", sec / 60, sec % 60);
                h.ivThumb.post(() -> {
                    int boundPos = h.getBindingAdapterPosition();
                    if (boundPos == pos) {
                        if (finalThumb != null) h.ivThumb.setImageBitmap(finalThumb);
                        h.tvDuration.setText(durLabel);
                    }
                });
            }, "ThumbLoader").start();

            h.thumbContainer.setOnClickListener(v -> playInFullscreen(f));
            h.btnPlay.setOnClickListener(v -> playInFullscreen(f));
            h.btnShare.setOnClickListener(v -> VideoShareHelper.shareVideo(VideoGalleryActivity.this, f));
            h.btnSave.setOnClickListener(v -> VideoShareHelper.saveToDeviceGallery(VideoGalleryActivity.this, f));
            h.btnDelete.setOnClickListener(v -> confirmDelete(f));
        }

        @Override
        public int getItemCount() {
            return videoFiles.size();
        }
    }

    private static final class VideoHolder extends RecyclerView.ViewHolder {
        final View thumbContainer;
        final ImageView ivThumb;
        final TextView tvDuration;
        final TextView tvTitle;
        final TextView tvMeta;
        final Button btnPlay;
        final Button btnShare;
        final Button btnSave;
        final ImageButton btnDelete;

        VideoHolder(@NonNull View itemView) {
            super(itemView);
            thumbContainer = itemView.findViewById(R.id.thumbContainer);
            ivThumb = itemView.findViewById(R.id.ivThumb);
            tvDuration = itemView.findViewById(R.id.tvItemDuration);
            tvTitle = itemView.findViewById(R.id.tvVideoTitle);
            tvMeta = itemView.findViewById(R.id.tvVideoMeta);
            btnPlay = itemView.findViewById(R.id.btnPlay);
            btnShare = itemView.findViewById(R.id.btnShare);
            btnSave = itemView.findViewById(R.id.btnSave);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
