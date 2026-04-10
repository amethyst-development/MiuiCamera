package L6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4777a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f4778a;

        static {
            for (l lVar : l.values()) {
                lVar.getClass();
            }
            int iA = 0;
            for (m mVar : m.values()) {
                mVar.getClass();
                iA |= mVar.a();
            }
            f4778a = new j(0, iA);
        }
    }

    public j(int i10, int i11) {
        this.f4777a = i11;
    }
}
