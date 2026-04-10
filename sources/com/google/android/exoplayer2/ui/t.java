package com.google.android.exoplayer2.ui;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17773a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f17773a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17773a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((StyledPlayerControlViewLayoutManager) obj).hideController();
                break;
            default:
                ((PlayerControlView) obj).hide();
                break;
        }
    }
}
