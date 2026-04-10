package com.faceunity.core.media.colorPicker;

import android.opengl.GLES20;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/faceunity/core/media/colorPicker/FUColorPicker;", "", "<init>", "()V", "", "anchorX", "anchorY", "Lcom/faceunity/core/media/colorPicker/FUColorPicker$OnColorReadCallback;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LWe/s;", "readRgba", "(IILcom/faceunity/core/media/colorPicker/FUColorPicker$OnColorReadCallback;)V", "OnColorReadCallback", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUColorPicker {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/faceunity/core/media/colorPicker/FUColorPicker$OnColorReadCallback;", "", "", "r", "g", "b", "a", "LWe/s;", "onReadRgba", "(IIII)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface OnColorReadCallback {
        void onReadRgba(int r10, int g2, int b, int a10);
    }

    public final void readRgba(int anchorX, int anchorY, OnColorReadCallback listener) {
        l.f(listener, "listener");
        byte[] bArr = new byte[4];
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        GLES20.glReadPixels(anchorX, anchorY, 1, 1, 6408, 5121, byteBufferAllocateDirect);
        byteBufferAllocateDirect.rewind();
        byteBufferAllocateDirect.get(bArr);
        listener.onReadRgba(bArr[0] & 255, bArr[1] & 255, bArr[2] & 255, bArr[3] & 255);
    }
}
