package com.xiaomi.texture;

import A.C0644w3;
import android.hardware.HardwareBuffer;
import android.util.Size;
import androidx.annotation.Keep;
import com.android.camera.log.Log;
import com.xiaomi.texture.jni.JniGraphicBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xiaomi/texture/MiGraphicBufferRgba;", "", "mSize", "Landroid/util/Size;", "<init>", "(Landroid/util/Size;)V", "TAG", "", "mHardwareBuffer", "Landroid/hardware/HardwareBuffer;", "bindTex", "", "tex", "", "release", "", "getHardwareBuffer", "render-engine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiGraphicBufferRgba {
    private final String TAG;
    private HardwareBuffer mHardwareBuffer;

    public MiGraphicBufferRgba(Size mSize) {
        l.f(mSize, "mSize");
        this.TAG = "MiGraphicBufferRgba";
        this.mHardwareBuffer = JniGraphicBuffer.createBuffer(1, mSize.getWidth(), mSize.getHeight(), 819L);
        Log.d("MiGraphicBufferRgba", C0644w3.j(" create : mHardwareBuffer with Size： ", mSize), new Object[0]);
    }

    public final long bindTex(int tex) {
        HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
        if (hardwareBuffer != null) {
            return JniGraphicBuffer.bindTexId(hardwareBuffer, tex, 3553);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: getHardwareBuffer, reason: from getter */
    public final HardwareBuffer getMHardwareBuffer() {
        return this.mHardwareBuffer;
    }

    public final void release() {
        Log.d(this.TAG, "release:", new Object[0]);
        JniGraphicBuffer.release(this.mHardwareBuffer);
        this.mHardwareBuffer = null;
    }
}
