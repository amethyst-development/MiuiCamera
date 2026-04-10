package ue;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import ue.C3422a;
import ue.b.a;

/* JADX INFO: loaded from: classes6.dex */
public final class b<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile C3422a.b f28835a;
    public final SparseArray<T> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3422a f28836c;

    public interface a {
    }

    public b(C3422a c3422a) {
        this.f28836c = c3422a;
    }

    @Nullable
    public final a a(@NonNull C2772a c2772a) {
        C3422a.b bVar;
        int i10 = c2772a.b;
        synchronized (this) {
            try {
                bVar = (this.f28835a == null || this.f28835a.f28833a != i10) ? null : this.f28835a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar == null ? this.b.get(i10) : bVar;
    }
}
