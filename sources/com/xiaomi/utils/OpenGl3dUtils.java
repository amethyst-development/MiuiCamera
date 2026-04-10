package com.xiaomi.utils;

import A.C0644w3;
import Ge.g;
import Ge.i;
import L0.C0921m;
import P0.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Environment;
import androidx.work.Data;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class OpenGl3dUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f20598a = {String.valueOf(d.f6479w), SessionDescription.SUPPORTED_SDP_VERSION};
    public static final String b;

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = File.separator;
        b = C0644w3.l(sb2, str, "filter_resource", str, "filter_table/");
        System.loadLibrary("render_engine");
    }

    public static Bitmap a(Context context, String str, boolean z4, boolean z7) {
        Bitmap bitmapB;
        LogRE.v("OpenGl3dUtils", "LUT currentLutName: " + str + " supportCloud:" + z4);
        if (Arrays.stream(f20598a).allMatch(new C0921m(str, 3))) {
            return g.b(context, "lut_debug_blank_lut");
        }
        if (z4 && str.matches("\\d+")) {
            bitmapB = g.a(b(context, String.valueOf(Integer.parseInt(str) & 4095)));
            if (bitmapB == null && (bitmapB = g.a(b(context, String.valueOf(Integer.parseInt(str))))) == null) {
                bitmapB = g.b(context, "lut_debug_blank_lut");
            }
        } else {
            int i10 = i.f3142a;
            if (i10 == 1) {
                bitmapB = g.a(Environment.getExternalStorageDirectory().toString() + File.separator + "res/raw/" + str + FUMediaConstants.IMAGE_FORMAT_PNG);
                StringBuilder sb2 = new StringBuilder("LUT debug mode, find in sdcard/");
                sb2.append(str);
                sb2.append(", bitmap=");
                sb2.append(bitmapB);
                LogRE.d("OpenGl3dUtils", sb2.toString());
            } else if (i10 == 2) {
                bitmapB = g.b(context, "lut_debug_blank_lut");
                LogRE.d("OpenGl3dUtils", "LUT debug mode,blank lut.");
            } else {
                bitmapB = null;
            }
        }
        if (bitmapB == null) {
            bitmapB = z7 ? g.a(str) : g.b(context, str);
        }
        return bitmapB == null ? g.b(context, "lut_debug_blank_lut") : bitmapB;
    }

    public static String b(Context context, Object obj) {
        return context.getFilesDir().getAbsolutePath() + b + obj;
    }

    public static int c(Context context, boolean z4, boolean z7, String str, int i10) {
        int iGlGenTextures = MIGL.glGenTextures("OpenGl3dUtils");
        Bitmap bitmapA = a(context, str, z4, z7);
        GLES20.glBindTexture(32879, iGlGenTextures);
        GLES20.glTexParameteri(32879, 10241, 9729);
        GLES20.glTexParameteri(32879, Data.MAX_DATA_BYTES, 9729);
        GLES20.glTexParameteri(32879, 10242, 33071);
        GLES20.glTexParameteri(32879, 10243, 33071);
        GLES20.glTexParameteri(32879, 32882, 33071);
        int i11 = i10 == 512 ? 64 : 16;
        GLES30.glTexStorage3D(32879, 1, 32856, i11, i11, i11);
        if (bitmapA != null) {
            putPngToTexture3D(bitmapA, i11, bitmapA.getWidth());
            bitmapA.recycle();
        }
        LogRE.d("OpenGl3dUtils", "uploadLutTexture name:" + str + " texId:" + iGlGenTextures);
        if (iGlGenTextures != 0) {
            return iGlGenTextures;
        }
        throw new RuntimeException("Error loading texture.");
    }

    public static native void putPngToTexture3D(Bitmap bitmap, int i10, int i11);
}
