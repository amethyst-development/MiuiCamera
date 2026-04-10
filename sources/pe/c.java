package pe;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class c extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27480a = new a("Interrupted");

    public class a extends c {
        @Override // java.lang.Throwable
        public final void printStackTrace() {
            throw new IllegalAccessError("Stack is ignored for signal");
        }
    }
}
