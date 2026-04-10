package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f20049a;
    final /* synthetic */ ae b;

    public af(ae aeVar, boolean z4) {
        this.b = aeVar;
        this.f20049a = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a();
        try {
            if (this.f20049a) {
                int[] iArr = {0, 1, 2};
                for (int i10 = 0; i10 < 3; i10++) {
                    int i11 = iArr[i10];
                    int iA = com.xiaomi.onetrack.b.m.a(i11);
                    if (!this.b.hasMessages(i11)) {
                        this.b.sendEmptyMessageDelayed(i11, iA);
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.r.a("UploadTimer", "netReceiver error: " + e);
        }
    }
}
