package com.xiaomi.mediacodec;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class TexTransformUtil {
    public static final float[] TEX_COORDS = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] VERTEX_COORDS = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float[] getHFlipTexCoords() {
        return getHFlipTexCoords(TEX_COORDS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float[] getRotateTexCoords(int i10) {
        return getRotateTexCoords(TEX_COORDS, i10);
    }

    public static float[] getTexCoords() {
        return TEX_COORDS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float[] getVFlipTexCoords() {
        return getVFlipTexCoords(TEX_COORDS);
    }

    public static float[] getVertexCoords() {
        return VERTEX_COORDS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static float[] getHFlipTexCoords(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        System.arraycopy(fArr, 2, fArr2, 0, 2);
        System.arraycopy(fArr, 0, fArr2, 2, 2);
        System.arraycopy(fArr, 6, fArr2, 4, 2);
        System.arraycopy(fArr, 4, fArr2, 6, 2);
        return fArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static float[] getRotateTexCoords(float[] fArr, int i10) {
        float[] fArr2 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        if (i10 == 90) {
            System.arraycopy(fArr, 2, fArr2, 0, 2);
            System.arraycopy(fArr, 6, fArr2, 2, 2);
            System.arraycopy(fArr, 0, fArr2, 4, 2);
            System.arraycopy(fArr, 4, fArr2, 6, 2);
        } else if (i10 == 180) {
            System.arraycopy(fArr, 6, fArr2, 0, 2);
            System.arraycopy(fArr, 4, fArr2, 2, 2);
            System.arraycopy(fArr, 2, fArr2, 4, 2);
            System.arraycopy(fArr, 0, fArr2, 6, 2);
        } else if (i10 == 270) {
            System.arraycopy(fArr, 4, fArr2, 0, 2);
            System.arraycopy(fArr, 0, fArr2, 2, 2);
            System.arraycopy(fArr, 6, fArr2, 4, 2);
            System.arraycopy(fArr, 2, fArr2, 6, 2);
        }
        return fArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static float[] getVFlipTexCoords(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        System.arraycopy(fArr, 4, fArr2, 0, 2);
        System.arraycopy(fArr, 6, fArr2, 2, 2);
        System.arraycopy(fArr, 0, fArr2, 4, 2);
        System.arraycopy(fArr, 2, fArr2, 6, 2);
        return fArr2;
    }
}
