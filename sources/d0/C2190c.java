package d0;

import com.android.camera.data.data.l;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: d0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2190c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, List<k>> f20601a = new ConcurrentHashMap<>();
    public boolean b = false;

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public final List<k> a(int i10) {
        return this.f20601a.get(Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public final void b(Stack stack, int i10) {
        ConcurrentHashMap<Integer, List<k>> concurrentHashMap = this.f20601a;
        if (stack != null) {
            concurrentHashMap.put(Integer.valueOf(i10), stack);
        } else {
            concurrentHashMap.remove(Integer.valueOf(i10));
        }
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        ConcurrentHashMap<Integer, List<k>> concurrentHashMap = this.f20601a;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        concurrentHashMap.clear();
    }
}
