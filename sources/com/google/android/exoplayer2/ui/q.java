package com.google.android.exoplayer2.ui;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17770a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f17770a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ui.DefaultTimeBar.b(com.google.android.exoplayer2.ui.DefaultTimeBar):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager.c(com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17770a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((StyledPlayerControlViewLayoutManager) obj).hideAllBars();
                break;
            default:
                ((DefaultTimeBar) obj).lambda$new$0();
                break;
        }
    }
}
