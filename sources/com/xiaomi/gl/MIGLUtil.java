package com.xiaomi.gl;

import A.C0644w3;
import A.Q;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.onetrack.api.am;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public class MIGLUtil {
    private static final Set<String> EGL_EXTENSIONS = new HashSet(32);
    private static final String TAG = "MIGLUtil";

    public static boolean checkEglDisplayFail(EGLDisplay eGLDisplay) {
        if (eGLDisplay != null && eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            return false;
        }
        LogRE.d(TAG, "eglMakeCurrent: invalid display! : " + DumpTrace.getCallers(3));
        return true;
    }

    public static void checkEglSurface(@NonNull EGLSurface eGLSurface) {
        int iEglGetError = EGL14.eglGetError();
        if (eGLSurface == EGL14.EGL_NO_SURFACE || iEglGetError != 12288) {
            throw new RuntimeException(C0644w3.i("Failed to create window surface. error:", iEglGetError));
        }
    }

    public static boolean checkExtensions(String... strArr) {
        Set<String> set = EGL_EXTENSIONS;
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    Log.d(TAG, "supports: extensions not inited", new Object[0]);
                    return false;
                }
                return set.containsAll(Arrays.asList(strArr));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean checkGLEnvironment(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) {
        return EGL14.eglGetCurrentDisplay().equals(eGLDisplay) && EGL14.eglGetCurrentSurface(12377).equals(eGLSurface) && EGL14.eglGetCurrentSurface(12378).equals(eGLSurface2) && EGL14.eglGetCurrentContext().equals(eGLContext);
    }

    public static void checkMaxTexSize(int... iArr) {
        IntBuffer intBufferAllocate = IntBuffer.allocate(1);
        GLES20.glGetIntegerv(3379, intBufferAllocate);
        for (int i10 : iArr) {
            if (i10 > intBufferAllocate.get(0)) {
                LogRE.e(TAG, "checkMaxTexSize:  max size: " + intBufferAllocate.get(0) + " current size: " + i10);
            }
        }
    }

    public static boolean checkNoContext() {
        if (!EGL14.eglGetCurrentContext().equals(EGL14.EGL_NO_CONTEXT)) {
            return false;
        }
        LogRE.d(TAG, "current no context!");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean checkPixelsBlack() {
        return checkPixelsBlack(LongExposureModule.NEXT_UPDATE_DELAY, LongExposureModule.NEXT_UPDATE_DELAY, 3, 3, 10);
    }

    public static void dumpGLExtensions(EGLDisplay eGLDisplay) {
        Set<String> set = EGL_EXTENSIONS;
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    StringTokenizer stringTokenizer = new StringTokenizer("" + EGL14.eglQueryString(eGLDisplay, 12373));
                    while (stringTokenizer.hasMoreTokens()) {
                        EGL_EXTENSIONS.add(stringTokenizer.nextToken());
                    }
                    LogRE.d(TAG, "EGL extensions: " + EGL_EXTENSIONS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void eglMakeCurrent(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            LogRE.w(TAG, "before makeCurrent warning. gl error:" + iEglGetError);
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface2, eGLContext)) {
            return;
        }
        throw new RuntimeException("eglMakeCurrent failed： err: " + EGL14.eglGetError());
    }

    public static int getCurrentFboId() {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        return iArr[0];
    }

    public static boolean isCurrent(@NonNull EGLContext eGLContext, @NonNull EGLSurface eGLSurface, @NonNull EGLSurface eGLSurface2) {
        return eGLContext.equals(EGL14.eglGetCurrentContext()) && eGLSurface.equals(EGL14.eglGetCurrentSurface(12377)) && eGLSurface2.equals(EGL14.eglGetCurrentSurface(12378));
    }

    public static void logConfig(EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        int[] iArr = {12324, 12323, 12322, 12321, 12325, 12326, 12352};
        String[] strArr = {"R", "G", am.f19820a, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "D", ExifInterface.LATITUDE_SOUTH, "RT"};
        int[] iArr2 = new int[1];
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 7; i10++) {
            EGL14.eglGetConfigAttrib(eGLDisplay, eGLConfig, iArr[i10], iArr2, 0);
            sb2.append(strArr[i10]);
            sb2.append(iArr2[0]);
            sb2.append(" ");
        }
        Log.i(TAG, Q.f("Config chosen: ", sb2), new Object[0]);
    }

    public static void resetArray(int[]... iArr) {
        for (int[] iArr2 : iArr) {
            if (iArr2 != null) {
                Arrays.fill(iArr2, 0);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean checkPixelsBlack(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i12 * i13 * 4;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i15).order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(i10, i11, i12, i13, 6408, 5121, byteBufferOrder);
        int unsignedInt = 0;
        for (int i16 = 0; i16 < i15; i16 += 4) {
            unsignedInt = Byte.toUnsignedInt(byteBufferOrder.get(i16 + 1)) + Byte.toUnsignedInt(byteBufferOrder.get(i16)) + unsignedInt + Byte.toUnsignedInt(byteBufferOrder.get(i16 + 2));
        }
        float f10 = unsignedInt / (r0 * 3);
        if (f10 >= i14) {
            return true;
        }
        LogRE.e(TAG, "checkPixelsBlack: mean: " + f10);
        return false;
    }
}
