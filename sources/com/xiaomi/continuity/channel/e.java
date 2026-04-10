package com.xiaomi.continuity.channel;

import com.android.camera.log.FileLogger;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18625a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18626c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(f fVar, int i10, String str) {
        this.d = fVar;
        this.f18626c = i10;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18625a) {
            case 0:
                ((f) this.d).f18627a.onResult(this.f18626c, this.b);
                break;
            default:
                FileLogger.lambda$c$2(this.b, this.f18626c, (String) this.d);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ e(String str, int i10, String str2) {
        this.b = str;
        this.f18626c = i10;
        this.d = str2;
    }
}
