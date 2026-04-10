package V3;

import S3.g;

/* JADX INFO: loaded from: classes2.dex */
public interface I extends S3.a {
    @Deprecated
    static I a() {
        return (I) g.a.f8386a.c(I.class);
    }

    void onEvChanged(int i10, int i11);

    void onFocusAreaChanged(int i10, int i11);

    void onMeteringAreaChanged(int i10, int i11);

    void resetEvValue(boolean z4);
}
