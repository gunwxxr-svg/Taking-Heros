package com.avocarrot.sdk.nativead.vast;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.vast.domain.VastModel;
import com.avocarrot.sdk.vast.player.VastPlayer;

/* JADX INFO: loaded from: classes4.dex */
final class FullscreenState {

    @Nullable
    private static FullscreenState instance;

    @Nullable
    private In in;

    @Nullable
    private Out out;

    private FullscreenState() {
    }

    @UiThread
    @NonNull
    static FullscreenState getInstance() {
        if (instance == null) {
            instance = new FullscreenState();
        }
        return instance;
    }

    @Nullable
    In getIn() {
        return this.in;
    }

    void setIn(@Nullable In in) {
        this.in = in;
    }

    @Nullable
    Out getOut() {
        return this.out;
    }

    void setOut(@Nullable Out out) {
        this.out = out;
    }

    /* JADX INFO: loaded from: classes.dex */
    static class In {

        @NonNull
        final VastModel vastModel;

        private In(@NonNull VastModel vastModel) {
            this.vastModel = vastModel;
        }

        /* JADX INFO: loaded from: classes3.dex */
        static class Builder {
            Builder() {
            }

            @NonNull
            In build(@NonNull VastModel vastModel) {
                return new In(vastModel);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Out {
        final long position;
        final float volume;

        private Out(long position, float volume) {
            this.position = position;
            this.volume = volume;
        }

        /* JADX INFO: loaded from: classes4.dex */
        static class Builder {
            Builder() {
            }

            Out build(@Nullable VastPlayer vastPlayer) {
                if (vastPlayer == null) {
                    return null;
                }
                return new Out(vastPlayer.getCurrentPosition(), vastPlayer.getVolume());
            }
        }
    }
}
