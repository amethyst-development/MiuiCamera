package ke;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final HashMap<String, Integer> f23337a;

    @NonNull
    public final SparseArray<String> b;

    public h() {
        HashMap<String, Integer> map = new HashMap<>();
        SparseArray<String> sparseArray = new SparseArray<>();
        this.f23337a = map;
        this.b = sparseArray;
    }
}
