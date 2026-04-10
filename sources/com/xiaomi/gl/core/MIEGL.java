package com.xiaomi.gl.core;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.gl.GLPriority;
import com.xiaomi.renderengine.log.LogRE;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a-\u0010\u0017\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f\"\u0014\u0010!\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Landroid/opengl/EGLContext;", "context", "LWe/s;", "checkEglContext", "(Landroid/opengl/EGLContext;)V", "", "configAttrs", "Landroid/opengl/EGLDisplay;", "eglDisplay", "Landroid/opengl/EGLConfig;", "eglChooseConfig", "([ILandroid/opengl/EGLDisplay;)Landroid/opengl/EGLConfig;", "", "displayId", "eglGetDisplay", "(I)Landroid/opengl/EGLDisplay;", "eglInitialize", "(Landroid/opengl/EGLDisplay;)V", "display", "checkEglDisplay", "eglConfig", "sharedContext", "eglContextConfig", "eglCreateContext", "(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLConfig;Landroid/opengl/EGLContext;[I)Landroid/opengl/EGLContext;", "", "TAG", "Ljava/lang/String;", "EGL_RENDERABLE_TYPE", "I", "EGL_CONTEXT_CONFIG", "[I", "EGL_CONFIG_R8G8B8A8S0D0", "EGL_CONFIG_R8G8B8A0S0D0", "EGL_CONFIG_R10G10B10A2S0D0", "mi-gl-util_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MIEGL {
    private static final int EGL_RENDERABLE_TYPE = 68;
    private static final String TAG = "MIEGL";
    public static final int[] EGL_CONTEXT_CONFIG = {12440, 3, GLPriority.EGL_CONTEXT_PRIORITY_LEVEL_IMG, GLPriority.EGL_CONTEXT_PRIORITY_HIGH_IMG, 12344};
    public static final int[] EGL_CONFIG_R8G8B8A8S0D0 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12326, 0, 12325, 0, 12352, 68, 12344};
    public static final int[] EGL_CONFIG_R8G8B8A0S0D0 = {12324, 8, 12323, 8, 12322, 8, 12321, 0, 12325, 0, 12352, 68, 12326, 0, 12344};
    public static final int[] EGL_CONFIG_R10G10B10A2S0D0 = {12324, 10, 12323, 10, 12322, 10, 12321, 2, 12326, 0, 12325, 0, 12352, 68, 12344};

    public static final void checkEglContext(EGLContext context) {
        l.f(context, "context");
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288 || context == EGL14.EGL_NO_CONTEXT) {
            LogRE.e(TAG, "Failed to create EGLContext: " + iEglGetError);
        }
    }

    private static final void checkEglDisplay(EGLDisplay eGLDisplay) {
        int iEglGetError = EGL14.eglGetError();
        if (eGLDisplay == EGL14.EGL_NO_DISPLAY || iEglGetError != 12288) {
            LogRE.e(TAG, "Failed to get EGLDisplay: " + iEglGetError);
        }
    }

    public static final EGLConfig eglChooseConfig(int[] configAttrs, EGLDisplay eglDisplay) {
        l.f(configAttrs, "configAttrs");
        l.f(eglDisplay, "eglDisplay");
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(eglDisplay, configAttrs, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            LogRE.e(TAG, "Failed to choose EGLConfig.");
        }
        MIGLUtil.logConfig(eglDisplay, eGLConfigArr[0]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        l.c(eGLConfig);
        return eGLConfig;
    }

    public static final EGLContext eglCreateContext(EGLDisplay eglDisplay, EGLConfig eglConfig, EGLContext sharedContext, int[] eglContextConfig) {
        l.f(eglDisplay, "eglDisplay");
        l.f(eglConfig, "eglConfig");
        l.f(sharedContext, "sharedContext");
        l.f(eglContextConfig, "eglContextConfig");
        EGLContext context = EGL14.eglCreateContext(eglDisplay, eglConfig, sharedContext, eglContextConfig, 0);
        l.e(context, "context");
        checkEglContext(context);
        return context;
    }

    public static final EGLDisplay eglGetDisplay(int i10) {
        EGLDisplay eglDisplay = EGL14.eglGetDisplay(i10);
        l.e(eglDisplay, "eglDisplay");
        checkEglDisplay(eglDisplay);
        return eglDisplay;
    }

    public static final void eglInitialize(EGLDisplay eglDisplay) {
        l.f(eglDisplay, "eglDisplay");
        if (EGL14.eglInitialize(eglDisplay, null, 0, null, 0)) {
            return;
        }
        LogRE.e(TAG, "Failed to initialize EGL.");
    }
}
