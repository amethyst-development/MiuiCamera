package A;

import android.util.SparseIntArray;
import com.android.camera.jacoco.JacocoIgnore;

/* JADX INFO: renamed from: A.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0570h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f314a = new SparseIntArray(4);
    public static int b;

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public static synchronized void a(int i10, int i11) {
        SparseIntArray sparseIntArray = f314a;
        sparseIntArray.put(i10, sparseIntArray.get(i10) + i11);
    }
}
