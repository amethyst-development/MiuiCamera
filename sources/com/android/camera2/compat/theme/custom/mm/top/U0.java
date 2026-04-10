package com.android.camera2.compat.theme.custom.mm.top;

import A.N2;
import android.view.View;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17363a;
    public final /* synthetic */ Object b;

    public /* synthetic */ U0(Object obj, int i10) {
        this.f17363a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17363a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$232$lambda$230((View) obj2, (V3.e1) obj);
            case 1:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$313$lambda$311((View) obj2, (V3.e1) obj);
            default:
                ya.f fVar = (ya.f) obj2;
                Log.e(fVar.e(), N2.g("onPreviewImageReceived: ", ((Throwable) obj).getMessage()), new Object[0]);
                fVar.f30349q = false;
                return We.s.f9920a;
        }
    }
}
