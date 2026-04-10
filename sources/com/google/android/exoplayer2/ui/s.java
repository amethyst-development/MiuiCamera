package com.google.android.exoplayer2.ui;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17772a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f17772a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ui.PlayerControlView.a(com.google.android.exoplayer2.ui.PlayerControlView):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17772a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((StyledPlayerControlViewLayoutManager) obj).hideMainBar();
                break;
            default:
                ((PlayerControlView) obj).updateProgress();
                break;
        }
    }
}
