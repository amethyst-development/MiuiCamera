package P9;

import f8.C2346a;
import f8.C2347b;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7705a;
    public C2347b b;

    public final C2347b a(byte[] jpegData) {
        kotlin.jvm.internal.l.f(jpegData, "jpegData");
        if (this.b == null) {
            this.b = C2346a.c(jpegData);
        }
        C2347b c2347b = this.b;
        kotlin.jvm.internal.l.c(c2347b);
        return c2347b;
    }
}
