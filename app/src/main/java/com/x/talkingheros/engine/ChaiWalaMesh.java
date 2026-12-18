package com.x.talkingheros.engine;

import android.content.Context;
import android.opengl.GLES30;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Loads the pre-oriented binary THM1 3D mesh (positions, normals, triangle indices)
 * into OpenGL ES 3.0 VAO/VBO/EBO buffers.
 */
public final class ChaiWalaMesh {

    private int vaoId;
    private int vboId;
    private int eboId;
    private int indexCount;

    public static ChaiWalaMesh loadFromAsset(Context context, String assetPath) throws IOException {
        byte[] raw;
        try (InputStream is = context.getAssets().open(assetPath)) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream(1200 * 1024);
            byte[] buf = new byte[16384];
            int r;
            while ((r = is.read(buf)) != -1) {
                baos.write(buf, 0, r);
            }
            raw = baos.toByteArray();
        }

        if (raw.length < 12) {
            throw new IOException("Invalid THM1 mesh header");
        }
        ByteBuffer hdr = ByteBuffer.wrap(raw, 0, 12).order(ByteOrder.LITTLE_ENDIAN);
        byte[] magic = new byte[4];
        hdr.get(magic);
        if (!"THM1".equals(new String(magic))) {
            throw new IOException("Unexpected mesh magic");
        }
        int numVerts = hdr.getInt();
        int numTris = hdr.getInt();
        int vBytes = numVerts * 6 * 4;
        int iBytes = numTris * 3 * 4;
        if (raw.length < 12 + vBytes + iBytes) {
            throw new IOException("Truncated THM1 mesh data");
        }

        ByteBuffer vBuf = ByteBuffer.allocateDirect(vBytes).order(ByteOrder.LITTLE_ENDIAN);
        vBuf.put(raw, 12, vBytes);
        vBuf.position(0);

        ByteBuffer iBuf = ByteBuffer.allocateDirect(iBytes).order(ByteOrder.LITTLE_ENDIAN);
        iBuf.put(raw, 12 + vBytes, iBytes);
        iBuf.position(0);

        ChaiWalaMesh mesh = new ChaiWalaMesh();
        mesh.indexCount = numTris * 3;
        mesh.uploadToGpu(vBuf, vBytes, iBuf, iBytes);
        return mesh;
    }

    private void uploadToGpu(ByteBuffer vBuf, int vBytes, ByteBuffer iBuf, int iBytes) {
        int[] vaos = new int[1];
        int[] bufs = new int[2];
        GLES30.glGenVertexArrays(1, vaos, 0);
        GLES30.glGenBuffers(2, bufs, 0);
        vaoId = vaos[0];
        vboId = bufs[0];
        eboId = bufs[1];

        GLES30.glBindVertexArray(vaoId);

        GLES30.glBindBuffer(GLES30.GL_ARRAY_BUFFER, vboId);
        GLES30.glBufferData(GLES30.GL_ARRAY_BUFFER, vBytes, vBuf, GLES30.GL_STATIC_DRAW);

        GLES30.glBindBuffer(GLES30.GL_ELEMENT_ARRAY_BUFFER, eboId);
        GLES30.glBufferData(GLES30.GL_ELEMENT_ARRAY_BUFFER, iBytes, iBuf, GLES30.GL_STATIC_DRAW);

        final int stride = 6 * 4;
        // location 0: position (vec3)
        GLES30.glEnableVertexAttribArray(0);
        GLES30.glVertexAttribPointer(0, 3, GLES30.GL_FLOAT, false, stride, 0);
        // location 1: normal (vec3)
        GLES30.glEnableVertexAttribArray(1);
        GLES30.glVertexAttribPointer(1, 3, GLES30.GL_FLOAT, false, stride, 3 * 4);

        GLES30.glBindVertexArray(0);
    }

    public void draw() {
        if (vaoId == 0 || indexCount <= 0) return;
        GLES30.glBindVertexArray(vaoId);
        GLES30.glDrawElements(GLES30.GL_TRIANGLES, indexCount, GLES30.GL_UNSIGNED_INT, 0);
        GLES30.glBindVertexArray(0);
    }

    public void release() {
        if (vaoId != 0) {
            GLES30.glDeleteVertexArrays(1, new int[]{vaoId}, 0);
            GLES30.glDeleteBuffers(2, new int[]{vboId, eboId}, 0);
            vaoId = 0;
            vboId = 0;
            eboId = 0;
        }
    }
}
