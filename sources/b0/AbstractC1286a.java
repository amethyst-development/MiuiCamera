package b0;

import A.C0644w3;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1286a extends com.android.camera.data.data.c implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11252a;

    public AbstractC1286a() {
        throw null;
    }

    public final void g(int i10, List<com.android.camera.data.data.d> list) {
        Log.d(this.TAG, C0644w3.i("restoreItems FilterCateGory: ", i10), new Object[0]);
        this.f11252a = i10;
        this.mItems = list;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return new ArrayList(this.mItems);
    }
}
