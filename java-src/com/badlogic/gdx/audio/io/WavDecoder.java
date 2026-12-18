package com.badlogic.gdx.audio.io;

import android.support.v4.view.MotionEventCompat;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class WavDecoder extends Decoder {
    byte[] buffer = new byte[1024];
    WavInputStream in;

    public WavDecoder(FileHandle file) {
        this.in = new WavInputStream(file);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int readSamples(short[] samples, int offset, int numSamples) {
        int total = 0;
        if (this.buffer.length < samples.length * 2) {
            this.buffer = new byte[samples.length * 2];
        }
        int numSamples2 = numSamples * 2;
        while (true) {
            try {
                int read = this.in.read(this.buffer, total, numSamples2 - total);
                if (read <= 0) {
                    break;
                }
                total += read;
            } catch (IOException e) {
                return 0;
            }
        }
        total -= total % 2;
        int j = 0;
        int offset2 = offset;
        while (j < total) {
            int offset3 = offset2 + 1;
            samples[offset2] = (short) (((this.buffer[j + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (this.buffer[j] & 255));
            j += 2;
            offset2 = offset3;
        }
        return total / 2;
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int skipSamples(int numSamples) {
        try {
            return ((int) this.in.skip((numSamples * 2) * getChannels())) / (getChannels() * 2);
        } catch (IOException e) {
            Gdx.app.error("WavDecoder", "Couldn't skip");
            return 0;
        }
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int getChannels() {
        return this.in.channels;
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int getRate() {
        return this.in.sampleRate;
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public float getLength() {
        return (this.in.dataRemaining / (getChannels() * 2)) / getRate();
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public void dispose() {
        try {
            if (this.in != null) {
                this.in.close();
            }
        } catch (Exception e) {
        }
    }

    private static class WavInputStream extends FilterInputStream {
        int channels;
        int dataRemaining;
        int sampleRate;

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.badlogic.gdx.utils.GdxRuntimeException */
        WavInputStream(FileHandle file) throws GdxRuntimeException {
            super(file.read());
            try {
                if (read() != 82 || read() != 73 || read() != 70 || read() != 70) {
                    throw new GdxRuntimeException("RIFF header not found: " + file);
                }
                skipFully(4);
                if (read() != 87 || read() != 65 || read() != 86 || read() != 69) {
                    throw new GdxRuntimeException("Invalid wave file header: " + file);
                }
                int fmtChunkLength = seekToChunk('f', 'm', 't', ' ');
                int type = (read() & 255) | ((read() & 255) << 8);
                if (type != 1) {
                    throw new GdxRuntimeException("WAV files must be PCM: " + type);
                }
                this.channels = (read() & 255) | ((read() & 255) << 8);
                if (this.channels != 1 && this.channels != 2) {
                    throw new GdxRuntimeException("WAV files must have 1 or 2 channels: " + this.channels);
                }
                this.sampleRate = (read() & 255) | ((read() & 255) << 8) | ((read() & 255) << 16) | ((read() & 255) << 24);
                skipFully(6);
                int bitsPerSample = (read() & 255) | ((read() & 255) << 8);
                if (bitsPerSample != 16) {
                    throw new GdxRuntimeException("WAV files must have 16 bits per sample: " + bitsPerSample);
                }
                skipFully(fmtChunkLength - 16);
                this.dataRemaining = seekToChunk('d', 'a', 't', 'a');
            } catch (Throwable ex) {
                try {
                    close();
                } catch (IOException e) {
                }
                throw new GdxRuntimeException("Error reading WAV file: " + file, ex);
            }
        }

        private int seekToChunk(char c1, char c2, char c3, char c4) throws IOException {
            while (true) {
                boolean found = read() == c1;
                boolean found2 = found & (read() == c2) & (read() == c3) & (read() == c4);
                int chunkLength = (read() & 255) | ((read() & 255) << 8) | ((read() & 255) << 16) | ((read() & 255) << 24);
                if (chunkLength == -1) {
                    throw new IOException("Chunk not found: " + c1 + c2 + c3 + c4);
                }
                if (found2) {
                    return chunkLength;
                }
                skipFully(chunkLength);
            }
        }

        private void skipFully(int count) throws IOException {
            while (count > 0) {
                long skipped = this.in.skip(count);
                if (skipped <= 0) {
                    throw new EOFException("Unable to skip.");
                }
                count = (int) (((long) count) - skipped);
            }
        }

        public int readData(byte[] buffer) throws IOException {
            int length;
            if (this.dataRemaining != 0 && (length = Math.min(read(buffer), this.dataRemaining)) != -1) {
                this.dataRemaining -= length;
                return length;
            }
            return -1;
        }
    }
}
