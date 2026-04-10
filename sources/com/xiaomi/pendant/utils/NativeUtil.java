package com.xiaomi.pendant.utils;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/xiaomi/pendant/utils/NativeUtil;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "src", "dst", "", "x", "y", "LWe/s;", "copyBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)V", "pendant_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NativeUtil {
    static {
        new NativeUtil();
        System.loadLibrary("pendant");
    }

    public final native void copyBitmap(Bitmap src, Bitmap dst, int x2, int y10);
}
