package l4;

import A.R2;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import l4.C2877d;
import l4.h;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends h {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CaptureResult f23614Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Bitmap f23615a0;

    public static class a extends h.a {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CaptureResult f23616v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Bitmap f23617w;
    }

    @Override // l4.h
    public final void i() {
        byte[] bArrF;
        Bitmap bitmap = this.f23615a0;
        if (bitmap != null) {
            R2 r22 = R2.NORMAL;
            bArrF = C1115e.f(87, bitmap);
            this.f23615a0.recycle();
            this.f23615a0 = null;
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f23497i, this.f23498j, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(this.e));
            R2 r23 = R2.NORMAL;
            byte[] bArrF2 = C1115e.f(87, bitmapCreateBitmap);
            bitmapCreateBitmap.recycle();
            bArrF = bArrF2;
        }
        C2877d.a aVarI = C2877d.i(bArrF);
        aVarI.b(this.f23499k, this.f23497i, this.f23498j);
        aVarI.a(this.f23614Z);
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        aVarI.f23540o = bool;
        aVarI.f23541p = bool2;
        aVarI.f23530c = System.currentTimeMillis();
        aVarI.f23535j = q3.b.j().f27599a.c();
        aVarI.d = -1L;
        byte[] bArrE = aVarI.e();
        if (bArrE != null) {
            this.e = bArrE;
        } else {
            Log.e("SimpleImageSaveRequest", "updateExif error", new Object[0]);
            this.e = bArrF;
        }
    }
}
