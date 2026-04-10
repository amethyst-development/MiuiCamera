package com.android.camera2.compat.theme.custom.mm.cinemaster;

import V3.B;
import V3.InterfaceC1065d0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17282a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.lambda$removeExtra$2(V3.d0):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra.2.onApertureDataChanged(java.lang.String, int, boolean, boolean):void] */
    public /* synthetic */ g(int i10) {
        this.f17282a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17282a) {
            case 0:
                FragmentCineManuallyExtra.AnonymousClass2.lambda$onApertureDataChanged$1((B) obj);
                break;
            default:
                ((InterfaceC1065d0) obj).U3(7, -7, 3);
                break;
        }
    }
}
