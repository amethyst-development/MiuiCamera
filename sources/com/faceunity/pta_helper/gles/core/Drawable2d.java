package com.faceunity.pta_helper.gles.core;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class Drawable2d {
    public static final int COORDS_PER_VERTEX = 2;
    public static final int SIZEOF_FLOAT = 4;
    public static final int TEXTURE_COORD_STRIDE = 8;
    public static final int VERTEXTURE_STRIDE = 8;
    private FloatBuffer mTexCoordArray;
    private FloatBuffer mVertexArray;
    private int mVertexCount;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable2d() {
    }

    public FloatBuffer texCoordArray() {
        return this.mTexCoordArray;
    }

    public void updateTexCoordArray(float[] fArr) {
        this.mTexCoordArray = GlUtil.createFloatBuffer(fArr);
    }

    public void updateVertexArray(float[] fArr) {
        this.mVertexArray = GlUtil.createFloatBuffer(fArr);
        this.mVertexCount = fArr.length / 2;
    }

    public FloatBuffer vertexArray() {
        return this.mVertexArray;
    }

    public int vertexCount() {
        return this.mVertexCount;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Drawable2d(float[] fArr, float[] fArr2) {
        updateVertexArray(fArr);
        updateTexCoordArray(fArr2);
    }
}
