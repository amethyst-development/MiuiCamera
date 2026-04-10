package com.xiaomi.gl;

import A.P;
import A.W;
import A3.C0732u1;
import A3.H2;
import Wb.f;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.DumpTrace;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntConsumer;
import m3.j;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public class MIGL {
    public static final int GL_VERSION = 3;
    private static final String TAG = "MIGL";
    private static final boolean DEBUG = f.c("camera.debug.dump.GL", false);
    private static final List<b> mDataList = new a();

    public static class a extends ArrayList<b> {
        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            b bVar = (b) obj;
            LogRE.d(MIGL.TAG, " currentList : \n" + MIGL.getCurrentList() + " add " + bVar.toString() + DumpTrace.getCallers(10));
            return super.add(bVar);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(@Nullable Object obj) {
            LogRE.d(MIGL.TAG, " currentList : \n" + MIGL.getCurrentList() + " remove " + obj.toString() + DumpTrace.getCallers(10));
            return super.remove(obj);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f18688a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18689c;
        public final String d;

        public b(c cVar, int i10, long j10, String str) {
            this.f18688a = cVar;
            this.b = i10;
            this.f18689c = j10;
            this.d = str;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(" [type : ");
            sb2.append(this.f18688a);
            sb2.append(" id : ");
            sb2.append(this.b);
            sb2.append(" thread : ");
            sb2.append(this.f18689c);
            sb2.append(" threadName : ");
            return W.h(sb2, this.d, "] \n");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f18690a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f18691c;
        public static final c d;
        public static final c e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f18692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ c[] f18693g;

        static {
            c cVar = new c("FRAMEBUFFER", 0);
            f18690a = cVar;
            c cVar2 = new c("TEXTURE", 1);
            b = cVar2;
            c cVar3 = new c("PROGRAM", 2);
            f18691c = cVar3;
            c cVar4 = new c("RENDER_BUFFER", 3);
            d = cVar4;
            c cVar5 = new c("SHADER", 4);
            e = cVar5;
            c cVar6 = new c("BUFFER", 5);
            f18692f = cVar6;
            f18693g = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f18693g.clone();
        }
    }

    public static void addProgram(int i10) {
        LogRE.d(TAG, "create Program id : " + i10);
        if (DEBUG) {
            mDataList.add(new b(c.f18691c, i10, Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
    }

    public static int checkGlError(String str) {
        int i10 = 0;
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            StringBuilder sbI = H2.i(str, " glError 0x");
            sbI.append(Integer.toHexString(iGlGetError));
            LogRE.w(TAG, sbI.toString());
            i10 = iGlGetError;
        }
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void checkGlErrorAndExit() {
        checkGlErrorAndExit(null);
    }

    public static void checkTextureValid(int i10) {
        if (GLES20.glIsTexture(i10)) {
            return;
        }
        LogRE.d(TAG, "checkTextureValid: false ");
    }

    public static boolean eglMakeCurrent(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) {
        if (MIGLUtil.checkEglDisplayFail(eGLDisplay)) {
            return false;
        }
        if (eGLContext == EGL14.EGL_NO_CONTEXT) {
            if (MIGLUtil.checkNoContext()) {
                return true;
            }
            MIGLUtil.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            return true;
        }
        if (MIGLUtil.checkGLEnvironment(eGLDisplay, eGLSurface, eGLSurface2, eGLContext)) {
            return true;
        }
        MIGLUtil.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface2, eGLContext);
        return true;
    }

    public static boolean eglMakeNoCurrent(EGLDisplay eGLDisplay) {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        return eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getCurrentList() {
        StringBuilder sb2 = new StringBuilder();
        mDataList.forEach(new j(sb2, 1));
        return String.valueOf(sb2);
    }

    public static void glBindFramebuffer(int i10) {
        checkGlErrorAndExit("glBindFramebufferA: " + i10);
        GLES20.glBindFramebuffer(36160, i10);
        checkGlErrorAndExit("glBindFramebufferB: " + i10);
    }

    public static int glCreateProgram(String str) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        LogRE.d(TAG, str + " glCreateProgram: " + iGlCreateProgram);
        if (DEBUG) {
            mDataList.add(new b(c.f18691c, iGlCreateProgram, Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
        return iGlCreateProgram;
    }

    public static int glCreateShader(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        if (DEBUG) {
            mDataList.add(new b(c.e, iGlCreateShader, Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
        return iGlCreateShader;
    }

    public static void glDeleteBuffer(int i10, String str) {
        if (!GLES20.glIsBuffer(i10)) {
            LogRE.d(TAG, str + " glDeleteBuffer: invalid buffer: " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteBuffer: " + i10);
        GLES20.glDeleteBuffers(1, new int[]{i10}, 0);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.f18692f) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
                return;
            }
            LogRE.e(TAG, "no data in List when glDeleteBuffer: " + i10);
        }
    }

    public static void glDeleteBuffers(int[] iArr, final String str) {
        if (iArr == null) {
            return;
        }
        Arrays.stream(iArr).forEach(new IntConsumer() { // from class: rc.d
            @Override // java.util.function.IntConsumer
            public final void accept(int i10) {
                MIGL.glDeleteBuffer(i10, str);
            }
        });
    }

    public static void glDeleteFramebuffer(int i10, String str) {
        if (i10 == 0) {
            return;
        }
        if (!GLES20.glIsFramebuffer(i10)) {
            LogRE.d(TAG, str + " glDeleteFramebuffers: invalid fb: " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteFramebuffers: " + i10);
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.f18690a) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
                return;
            }
            LogRE.e(TAG, "no data in List when glDeleteFramebuffer: " + i10);
        }
    }

    public static void glDeleteFramebuffers(int[] iArr, final String str) {
        if (iArr == null) {
            return;
        }
        Arrays.stream(iArr).forEach(new IntConsumer() { // from class: rc.e
            @Override // java.util.function.IntConsumer
            public final void accept(int i10) {
                MIGL.glDeleteFramebuffer(i10, str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void glDeleteProgram(int i10, String str) {
        if (!GLES20.glIsProgram(i10)) {
            LogRE.w(TAG, str + " glDeleteProgram: invalid program: " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteProgram: " + i10);
        GLES20.glDeleteProgram(i10);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.f18691c) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
                return;
            }
            LogRE.e(TAG, "no data in List when glDeleteProgram: " + i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void glDeleteRenderbuffers(int[] iArr, final String str) {
        if (iArr == null) {
            return;
        }
        Arrays.stream(iArr).forEach(new IntConsumer() { // from class: rc.b
            @Override // java.util.function.IntConsumer
            public final void accept(int i10) {
                MIGL.glDeleteRenderbuffers(i10, str);
            }
        });
    }

    public static void glDeleteShader(int i10, String str) {
        if (!GLES20.glIsShader(i10)) {
            LogRE.w(TAG, str + " glDeleteShader: invalid shader: " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteShader: " + i10);
        GLES20.glDeleteShader(i10);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.e) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
                return;
            }
            LogRE.e(TAG, "no data in List when glDeleteShader: " + i10);
        }
    }

    public static void glDeleteTexture(int i10, String str) {
        if (i10 == 0) {
            return;
        }
        if (!GLES20.glIsTexture(i10)) {
            LogRE.d(TAG, str + " glDeleteTexture: invalid tex: " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteTexture: " + i10);
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.b) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
                return;
            }
            LogRE.e(TAG, "no data in List when glDeleteTexture: " + i10);
        }
    }

    public static void glDeleteTextures(int[] iArr, final String str) {
        Arrays.stream(iArr).forEach(new IntConsumer() { // from class: rc.c
            @Override // java.util.function.IntConsumer
            public final void accept(int i10) {
                MIGL.glDeleteTexture(i10, str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int glGenFramebuffers(String str) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        LogRE.d(TAG, str + " glGenFramebuffers: " + iArr[0]);
        if (DEBUG) {
            mDataList.add(new b(c.f18690a, iArr[0], Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
        return iArr[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int glGenRenderbuffers(String str) {
        int[] iArr = new int[1];
        GLES20.glGenRenderbuffers(1, iArr, 0);
        LogRE.d(TAG, str + " glGenRenderbuffers: " + iArr[0]);
        if (DEBUG) {
            mDataList.add(new b(c.d, iArr[0], Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
        return iArr[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int glGenTextures(String str) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        LogRE.d(TAG, str + " glGenTextures: " + iArr[0]);
        if (DEBUG) {
            mDataList.add(new b(c.b, iArr[0], Thread.currentThread().getId(), Thread.currentThread().getName()));
        }
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCurrentList$5(StringBuilder sb2, b bVar) {
        sb2.append(bVar.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$glDeleteProgram$4(String str, Integer num) {
        glDeleteProgram(num.intValue(), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void checkGlErrorAndExit(String str) {
        int iCheckGlError = checkGlError(str);
        if (!C3594c.d && !Build.VERSION.INCREMENTAL.contains("verify") && iCheckGlError != 0) {
            throw new IllegalStateException(P.c(iCheckGlError, str, ": "));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void glDeleteRenderbuffers(int i10, String str) {
        if (!GLES20.glIsRenderbuffer(i10)) {
            LogRE.d(TAG, str + " glDeleteRenderbuffers: invalid : " + i10);
            return;
        }
        LogRE.d(TAG, str + " glDeleteRenderbuffers: " + i10);
        if (DEBUG) {
            b bVar = null;
            for (b bVar2 : mDataList) {
                if (bVar2.f18688a == c.d) {
                    if (bVar2.f18689c == Thread.currentThread().getId() && bVar2.b == i10) {
                        bVar = bVar2;
                    }
                }
            }
            if (bVar != null) {
                mDataList.remove(bVar);
            } else {
                LogRE.e(TAG, "no data in List when glDeleteRenderbuffers: " + i10);
            }
        }
        GLES20.glDeleteRenderbuffers(1, new int[]{i10}, 0);
    }

    public static int[] glGenFramebuffers(int i10, String str) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = glGenFramebuffers(str);
        }
        return iArr;
    }

    public static int[] glGenRenderbuffers(int i10, String str) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iGlGenRenderbuffers = glGenRenderbuffers(str);
            iArr[i11] = iGlGenRenderbuffers;
            if (DEBUG) {
                mDataList.add(new b(c.d, iGlGenRenderbuffers, Thread.currentThread().getId(), Thread.currentThread().getName()));
            }
        }
        return iArr;
    }

    public static int[] glGenTextures(int i10, String str) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = glGenTextures(str);
        }
        return iArr;
    }

    public static void glDeleteProgram(List<Integer> list, String str) {
        list.forEach(new C0732u1(str, 5));
    }
}
