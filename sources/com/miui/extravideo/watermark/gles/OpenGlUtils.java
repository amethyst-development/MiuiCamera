package com.miui.extravideo.watermark.gles;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.core.view.ViewCompat;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class OpenGlUtils {
    public static final int NOT_INIT = -1;
    public static final int NO_TEXTURE = -1;
    public static final int ON_DRAWN = 1;
    private static final String TAG = "OpenGlUtils";

    public static void dumpSubJpeg(byte[] bArr, String str) {
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
            try {
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            Log.e(TAG, "Failed to dump sub jpeg data into a file", e);
        }
    }

    public static ByteBuffer dumpToJpgFile(int i10, int i11, int i12, int i13, String str) throws Throwable {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i12 * i13 * 4);
        GLES20.glReadPixels(i10, i11, i12, i13, 6408, 5121, byteBufferAllocate);
        if (byteBufferAllocate != null) {
            saveBitmap(byteBufferAllocate, i12, i13, Bitmap.Config.ARGB_8888, str);
        }
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    public static int genTexture() {
        int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils genTexture");
        GLES20.glBindTexture(3553, iGlGenTextures);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        return iGlGenTextures;
    }

    public static int getExternalOESTextureID() {
        int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils getExternalOESTextureID");
        GLES20.glBindTexture(36197, iGlGenTextures);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iGlGenTextures;
    }

    public static Bitmap getGPUYYY(int i10, int i11, int i12, int i13) {
        int i14 = i12 >> 1;
        byte[] bArr = new byte[i14 * i14 * 4];
        int i15 = i12 * i13;
        int[] iArr = new int[i15];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.position(0);
        GLES20.glReadPixels(i10, i11, i14, i13 >> 1, 6408, 5121, byteBufferWrap);
        int i16 = 0;
        for (int i17 = 0; i17 < i15; i17++) {
            byte b = bArr[i17];
            iArr[i16] = (b & 255) | ((b << 8) & 65280) | ViewCompat.MEASURED_STATE_MASK | ((b << 16) & 16711680);
            i16++;
        }
        return Bitmap.createBitmap(iArr, i12, i13, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap getImageFromAssetsFile(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (IOException e) {
            e.printStackTrace();
            return bitmapDecodeStream;
        }
    }

    public static int loadProgram(String str, String str2) {
        int[] iArr = new int[1];
        int iLoadShader = loadShader(str, 35633);
        if (iLoadShader == 0) {
            Log.d(TAG, "loadProgram: Vertex Shader Failed", new Object[0]);
            return 0;
        }
        int iLoadShader2 = loadShader(str2, 35632);
        if (iLoadShader2 == 0) {
            Log.d(TAG, "loadProgram: Fragment Shader Failed", new Object[0]);
            return 0;
        }
        int iGlCreateProgram = MIGL.glCreateProgram(TAG);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            Log.d(TAG, "loadProgram: Linking Failed", new Object[0]);
            return 0;
        }
        MIGL.glDeleteShader(iLoadShader, TAG);
        MIGL.glDeleteShader(iLoadShader2, TAG);
        return iGlCreateProgram;
    }

    public static byte[] loadRawFile(String str) {
        File file = new File(str);
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            bufferedInputStream.read(bArr, 0, length);
            bufferedInputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return bArr;
    }

    private static int loadShader(String str, int i10) {
        int[] iArr = new int[1];
        int iGlCreateShader = MIGL.glCreateShader(i10, TAG);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e(TAG, "loadShader: Compilation\n" + GLES20.glGetShaderInfoLog(iGlCreateShader), new Object[0]);
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int loadTexture(Bitmap bitmap, int i10) {
        return loadTexture(bitmap, i10, false);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, INVOKE] complete} */
    public static String readShaderFromRawResource(Context context, int i10) {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append('\n');
            } catch (IOException unused) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                        return null;
                    }
                }
                inputStreamReader.close();
                bufferedReader.close();
                return null;
            } catch (Throwable th2) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused3) {
                        throw th2;
                    }
                }
                inputStreamReader.close();
                bufferedReader.close();
                throw th2;
            }
        }
        if (inputStreamOpenRawResource != null) {
            try {
                inputStreamOpenRawResource.close();
            } catch (IOException unused4) {
            }
        }
        inputStreamReader.close();
        bufferedReader.close();
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0027 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0001 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.Bitmap] */
    public static boolean saveBitmap(Bitmap bitmap, String str) throws Throwable {
        boolean z4;
        FileOutputStream fileOutputStream;
        ?? r02 = 0;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e) {
            e = e;
        }
        try {
            r02 = 100;
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            z4 = true;
        } catch (FileNotFoundException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
            z4 = false;
            r02 = fileOutputStream2;
        } catch (Throwable th3) {
            th = th3;
            r02 = fileOutputStream;
            if (r02 != 0) {
                try {
                    r02.flush();
                    r02.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
        return z4;
    }

    public static void savePixelsToJpg(int i10, int i11, int i12, ByteBuffer byteBuffer, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str));
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, bufferedOutputStream2);
                bitmapCreateBitmap.recycle();
                bufferedOutputStream2.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void updateTextureWidthStride(int i10, ByteBuffer byteBuffer, int i11, int i12, int i13) {
        GLES20.glPixelStorei(3314, i13);
        GLES20.glBindTexture(3553, i10);
        GLES20.glTexImage2D(3553, 0, 6408, i11, i12, 0, 6408, 5121, byteBuffer);
        GLES20.glPixelStorei(3314, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int loadTexture(Bitmap bitmap, int i10, boolean z4) {
        if (bitmap == null) {
            return -1;
        }
        if (i10 == -1) {
            i10 = MIGL.glGenTextures("OpenGlUtils loadTexture@1");
            GLES20.glBindTexture(3553, i10);
            GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            GLES20.glBindTexture(3553, i10);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
        }
        if (z4) {
            bitmap.recycle();
        }
        return i10;
    }

    public static int loadTexture(Buffer buffer, int i10, int i11, int i12) {
        if (buffer == null) {
            return -1;
        }
        if (i12 == -1) {
            int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils loadTexture@2");
            GLES20.glBindTexture(3553, iGlGenTextures);
            GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, buffer);
            return iGlGenTextures;
        }
        GLES20.glBindTexture(3553, i12);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i10, i11, 6408, 5121, buffer);
        return i12;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x002b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean saveBitmap(Buffer buffer, int i10, int i11, Bitmap.Config config, String str) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        FileNotFoundException e;
        if (buffer != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, config);
            bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(str));
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        bitmapCreateBitmap.recycle();
                        return true;
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                        }
                        bitmapCreateBitmap.recycle();
                        return false;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (i11 != 0) {
                        try {
                            i11.flush();
                            i11.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    bitmapCreateBitmap.recycle();
                    throw th2;
                }
            } catch (FileNotFoundException e11) {
                fileOutputStream = null;
                e = e11;
            } catch (Throwable th4) {
                i11 = 0;
                th2 = th4;
                if (i11 != 0) {
                }
                bitmapCreateBitmap.recycle();
                throw th2;
            }
        }
        return false;
    }

    public static int loadTexture(Buffer buffer, int i10, int i11, int i12, int i13) {
        if (buffer == null) {
            return -1;
        }
        if (i12 == -1) {
            int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils loadTexture@3");
            GLES20.glBindTexture(3553, iGlGenTextures);
            GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, i13, buffer);
            return iGlGenTextures;
        }
        GLES20.glBindTexture(3553, i12);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i10, i11, 6408, i13, buffer);
        return i12;
    }

    public static int loadTexture(Context context, String str) {
        int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils loadTexture@4");
        if (iGlGenTextures != 0) {
            Bitmap imageFromAssetsFile = getImageFromAssetsFile(context, str);
            GLES20.glBindTexture(3553, iGlGenTextures);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLUtils.texImage2D(3553, 0, imageFromAssetsFile, 0);
            imageFromAssetsFile.recycle();
        }
        if (iGlGenTextures != 0) {
            return iGlGenTextures;
        }
        throw new RuntimeException("Error loading texture.");
    }
}
