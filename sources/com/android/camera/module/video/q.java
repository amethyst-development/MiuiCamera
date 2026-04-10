package com.android.camera.module.video;

import A.C0550d3;
import P5.AbstractC0984a;
import P5.G;
import android.hardware.camera2.CaptureResult;
import android.location.Location;
import android.util.Size;
import com.android.camera.log.Log;
import f8.C2346a;
import f8.C2347b;
import java.io.File;
import l4.C2877d;
import l4.h;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements AbstractC0984a.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Location f15786a;
    public Size b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f15787c;
    public l4.j d;
    public G e;

    @Override // P5.AbstractC0984a.i
    public final void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
        Log.v("JpegPictureCallback", "onPictureTaken");
        this.f15787c.f15800g = false;
        if (bArr != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2347b c2347bC = C2346a.c(bArr);
            Long l8 = C2877d.b;
            int iR = c2347bC.r();
            h.a aVar = new h.a();
            aVar.f23510c = bArr;
            aVar.d = false;
            String strA = this.e.f6521a.a();
            aVar.f23488r = strA != null ? Xb.t.g(new File(strA)) : C0550d3.a(jCurrentTimeMillis);
            aVar.f23519n = System.currentTimeMillis();
            aVar.f23517l = this.f15786a;
            Size size = this.b;
            aVar.f23512g = size.getWidth();
            aVar.f23513h = size.getHeight();
            aVar.f23514i = iR;
            aVar.f23489s = true;
            aVar.f23490t = -1;
            this.d.c(new l4.h(aVar));
        }
    }
}
