package v3;

import V3.c1;
import com.android.camera2.compat.theme.custom.mm.top.M;
import y9.C3706c;

/* JADX INFO: renamed from: v3.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3478v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29071a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC3478v(Object obj, int i10) {
        this.f29071a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [android.widget.RelativeLayout, y9.h$b] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29071a) {
            case 0:
                C3479w c3479w = (C3479w) this.b;
                c3479w.getClass();
                c1.impl().ifPresent(new M(14));
                c3479w.e = false;
                break;
            default:
                ?? r32 = ((C3706c) this.b).f30333k;
                if (r32 != 0) {
                    r32.onPrepared();
                }
                break;
        }
    }
}
