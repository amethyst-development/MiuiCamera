package com.android.camera.fragment.top;

import V3.c1;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1533u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14943a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1533u(String str, int i10) {
        this.f14943a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14943a) {
            case 0:
                ((V3.B) obj).vf(this.b);
                break;
            case 1:
                ((V3.B) obj).B1(204, this.b);
                break;
            default:
                ((c1) obj).updateRecordingTime(this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1533u(String str, String str2) {
        this.f14943a = 0;
        this.b = str2;
    }
}
