package com.android.camera.fragment.beauty;

import android.text.TextUtils;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements InterfaceC1498q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f13654a;
    public int b;

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String G3() {
        return "19";
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final void H4(int i10) {
        if (TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.b))) {
            return;
        }
        B b = this.f13654a;
        if (b.f13534h == null) {
            b.q();
        }
        b.r(b.f13534h);
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final boolean L2() {
        return false;
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final void v4(int i10, boolean z4) {
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String[] x2() {
        return new String[0];
    }
}
