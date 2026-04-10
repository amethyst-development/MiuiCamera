package com.xiaomi.microfilm.vlog.vv;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VVItem f18998a;
    public final /* synthetic */ VVGalleryAdapter b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public o(VVGalleryAdapter vVGalleryAdapter, VVItem vVItem) {
        this.b = vVGalleryAdapter;
        this.f18998a = vVItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VVItem vVItem = this.f18998a;
        vVItem.setState(7);
        this.b.notifyItemChanged(vVItem.b, Boolean.FALSE);
    }
}
