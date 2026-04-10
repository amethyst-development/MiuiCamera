package com.android.camera2.compat.theme.custom.mm.manually;

import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17307a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.showDetailLayout():void, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.OnItemTouchListener.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean] */
    public /* synthetic */ m(int i10) {
        this.f17307a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17307a) {
            case 0:
                ((InterfaceC1094s0) obj).requestDisallowInterceptTouchEvent(true);
                break;
            default:
                BaseWorkspaceFragment.lambda$showDetailLayout$14((InterfaceC1086o) obj);
                break;
        }
    }
}
