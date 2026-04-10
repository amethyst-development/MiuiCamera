package o3;

import V3.InterfaceC1059a0;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.Camera;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: o3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3083f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1059a0 f27069a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<List<T.c>> f27070c;
    public final WeakReference<FragmentActivity> d;

    public C3083f(Camera camera, InterfaceC1059a0 mFeatureContainer, HashMap map) {
        kotlin.jvm.internal.l.f(mFeatureContainer, "mFeatureContainer");
        this.f27069a = mFeatureContainer;
        this.b = map;
        this.d = new WeakReference<>(camera);
        this.f27070c = new SparseArray<>();
    }
}
