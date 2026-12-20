package com.x.talkingheros.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.R;
import com.x.talkingheros.recorder.VideoShareHelper;

import java.io.File;
import java.util.Locale;

/**
 * Post-recording preview, save-to-gallery, and share popup modeled after original RecorderMenuView.
 */
public final class RecorderShareDialogFragment extends DialogFragment {

    private static final String ARG_VIDEO_PATH = "video_path";

    public static RecorderShareDialogFragment newInstance(@NonNull File videoFile) {
        RecorderShareDialogFragment f = new RecorderShareDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_VIDEO_PATH, videoFile.getAbsolutePath());
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_recorder_share, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int maxW = (int) (400f * getResources().getDisplayMetrics().density);
            int width = Math.min(getResources().getDisplayMetrics().widthPixels, maxW);
            d.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        String path = getArguments() != null ? getArguments().getString(ARG_VIDEO_PATH) : null;
        if (path == null) {
            dismissAllowingStateLoss();
            return;
        }
        File videoFile = new File(path);
        if (!videoFile.exists()) {
            dismissAllowingStateLoss();
            return;
        }

        ImageView ivThumb = v.findViewById(R.id.ivRecPreviewThumb);
        TextView tvDur = v.findViewById(R.id.tvRecDurationBadge);

        long durMs = VideoShareHelper.readDurationMs(videoFile);
        long sec = Math.max(1L, durMs / 1000L);
        tvDur.setText((sec > 3600L) ? "0:05" : String.format(Locale.US, "%d:%02d", sec / 60, sec % 60));

        loadPreviewThumbnail(videoFile, ivThumb);

        v.findViewById(R.id.btnCloseRecShare).setOnClickListener(view -> dismissAllowingStateLoss());
        v.findViewById(R.id.previewPlayCard).setOnClickListener(view -> openPlayer(videoFile));
        v.findViewById(R.id.btnRecPreviewPlay).setOnClickListener(view -> openPlayer(videoFile));
        v.findViewById(R.id.btnRecShareNow).setOnClickListener(view -> VideoShareHelper.shareVideo(requireContext(), videoFile));
        v.findViewById(R.id.btnRecSaveDevice).setOnClickListener(view -> VideoShareHelper.saveToDeviceGallery(requireContext(), videoFile));
        v.findViewById(R.id.btnRecOpenGallery).setOnClickListener(view -> {
            dismissAllowingStateLoss();
            startActivity(new Intent(requireContext(), VideoGalleryActivity.class));
        });
        v.findViewById(R.id.btnRecDelete).setOnClickListener(view -> {
            //noinspection ResultOfMethodCallIgnored
            videoFile.delete();
            dismissAllowingStateLoss();
        });
    }

    private void openPlayer(@NonNull File videoFile) {
        Intent i = new Intent(requireContext(), VideoPlayerActivity.class);
        i.putExtra(VideoPlayerActivity.EXTRA_VIDEO_PATH, videoFile.getAbsolutePath());
        startActivity(i);
    }

    private static void loadPreviewThumbnail(@NonNull File file, @NonNull ImageView target) {
        new Thread(() -> {
            MediaMetadataRetriever mmr = new MediaMetadataRetriever();
            Bitmap thumb = null;
            try {
                mmr.setDataSource(file.getAbsolutePath());
                thumb = mmr.getFrameAtTime(200_000L, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
            } catch (Throwable ignored) {
            } finally {
                try {
                    mmr.release();
                } catch (Throwable ignored) {
                }
            }
            if (thumb != null) {
                Bitmap finalThumb = thumb;
                target.post(() -> target.setImageBitmap(finalThumb));
            }
        }, "RecPreviewThumb").start();
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }
}
