package C3;

import A.C0655z;
import A.N0;
import P5.C0998h;
import V3.InterfaceC1086o;
import android.hardware.camera2.CaptureResult;
import com.android.camera.features.mode.portrait.PortraitModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.C2292E;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: C3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0775c extends B3.l<byte[], PortraitModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1431h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f1433j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1432i = -1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f1434k = new float[0];

    @Override // B3.d
    public final void a() {
        byte[] bArrU = u(null);
        if (Arrays.equals(bArrU, this.f1433j)) {
            return;
        }
        this.f1433j = bArrU;
        boolean z4 = P5.L.f6802a;
        float[] fArr = {0.0f, 0.0f};
        if (bArrU != null && bArrU.length != 0) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrU).order(ByteOrder.nativeOrder());
            if (byteBufferOrder.remaining() >= 28) {
                byteBufferOrder.position(20);
                fArr[1] = byteBufferOrder.getFloat();
                fArr[0] = byteBufferOrder.getInt();
            }
        }
        this.f1434k = fArr;
    }

    @Override // B3.d
    public final void b() {
        String strValueOf;
        float[] fArr = this.f1434k;
        if (fArr.length < 2) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        Boolean[] boolArr = {bool, bool};
        float f10 = this.f1432i;
        float f11 = fArr[0];
        if (f10 != f11) {
            this.f1432i = f11;
            Log.v("AiApertureASD", "mAutoAiApertureOn is " + f11);
            boolArr[0] = Boolean.TRUE;
        }
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        float f12 = this.f1431h;
        float f13 = this.f1434k[1];
        if (f12 != f13) {
            this.f1431h = f13;
            Log.v("AiApertureASD", "mAiAperture is " + f13);
            boolArr[1] = Boolean.TRUE;
        }
        if ((!boolArr[0].booleanValue() && !boolArr[1].booleanValue()) || c2292e == null || this.f1067a == null) {
            return;
        }
        if (this.f1432i == 1.0f) {
            strValueOf = String.valueOf(this.f1431h);
        } else {
            strValueOf = c2292e.f21756c;
            kotlin.jvm.internal.l.c(strValueOf);
        }
        c2292e.f21759h = strValueOf;
        ((C2292E) Z.a.i().v(C2292E.class)).m(171, (this.f1432i > 1.0f ? 1 : (this.f1432i == 1.0f ? 0 : -1)) == 0 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
        if (boolArr[0].booleanValue() || (this.f1432i == 1.0f && boolArr[1].booleanValue())) {
            BaseModule baseModule = this.f1067a;
            kotlin.jvm.internal.l.d(baseModule, "null cannot be cast to non-null type com.android.camera.module.BaseModule");
            baseModule.updatePreferenceInWorkThread(48, 149);
            V3.L.impl().ifPresent(new N0(new C0774b(0), 4));
            InterfaceC1086o.impl().ifPresent(new C0655z(new Bg.o(1), 6));
        }
    }

    @Override // B3.d
    public final boolean c() {
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        if (c2292e != null) {
            return c2292e.j();
        }
        return false;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    public final String f() {
        return "AiApertureASD";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.o1(this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.l
    public final CaptureResult.Key<byte[]> t() {
        CaptureResult.Key<byte[]> keyA = d6.I.f20717G0.a();
        kotlin.jvm.internal.l.e(keyA, "getKey(...)");
        return keyA;
    }
}
