package V0;

import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import com.android.camera.log.Log;
import com.xiaomi.gl.texture.CameraNativeTool;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f8873a;
    public e b;

    public final void a() {
        HardwareBuffer hardwareBuffer = this.b.f8875c;
        if (hardwareBuffer == null) {
            Log.d("JpegProcessorRequest", "hardwareBufferToJpeg: is null", new Object[0]);
            return;
        }
        Rect rect = new Rect(0, 0, this.b.f8875c.getWidth(), this.b.f8875c.getHeight());
        int i10 = this.b.f8882l;
        int i11 = CameraNativeTool.f18696a;
        this.f8873a = CameraNativeTool.compressHardwareBuffer(hardwareBuffer, new int[]{rect.left, rect.top, rect.right, rect.bottom}, false, i10, true);
        Log.d("JpegProcessorRequest", "hardwareBufferToJpeg: success", new Object[0]);
    }

    public final void b(byte[] bArr) {
        if (bArr == null) {
            Log.d("JpegProcessorRequest", "jpeg is null", new Object[0]);
            return;
        }
        this.b.f8875c = CameraNativeTool.jpegToHardwareBuffer(bArr, !C3594c.f29866l);
        if (this.b.f8875c == null) {
            Log.d("JpegProcessorRequest", "jpegToYuvHardwareBuffer: failed", new Object[0]);
        } else {
            Log.d("JpegProcessorRequest", "jpegToYuvHardwareBuffer: success", new Object[0]);
        }
    }
}
