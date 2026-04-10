package g5;

import A.N2;
import A.RunnableC0532a0;
import A.Z;
import A3.C0697j0;
import A3.J1;
import A3.W;
import S3.g;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.DragLayout;
import f0.C2322y;
import g1.C2621b;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InterfaceC2632a, DragLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, DragLayout.c> f22217a = new ConcurrentHashMap<>();
    public final HashMap<String, Boolean> b = new HashMap<>();

    @Override // g5.InterfaceC2632a
    public final void E2(String str, DragLayout.c cVar) {
        ConcurrentHashMap<String, DragLayout.c> concurrentHashMap = this.f22217a;
        if (concurrentHashMap.get(str) == cVar) {
            Log.d("DragEventBusImpl", N2.g("removeOnDragListener ", str), new Object[0]);
            concurrentHashMap.remove(str);
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
        this.f22217a.values().forEach(new C2322y(z4, 1));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        this.f22217a.values().forEach(new C0697j0(z4, 5));
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
        this.f22217a.values().forEach(new E3.b(runnableC0532a0, 28));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        this.f22217a.values().forEach(new J1(i10, z4));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z5() {
        this.f22217a.values().forEach(new C2621b(1));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h0() {
        this.f22217a.values().forEach(new c(0));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        this.f22217a.values().forEach(new W(z4, 5));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(final int i10, final int i11) {
        HashMap<String, Boolean> map = this.b;
        map.clear();
        this.f22217a.forEach(new BiConsumer() { // from class: g5.b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                String str = (String) obj;
                DragLayout.c cVar = (DragLayout.c) obj2;
                d dVar = this.f22214a;
                if (cVar != null) {
                    dVar.b.put(str, Boolean.valueOf(cVar.i8(i10, i11)));
                } else {
                    dVar.getClass();
                }
            }
        });
        return map.containsValue(Boolean.TRUE);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean na() {
        DragLayout.c cVar;
        HashMap<String, Boolean> map = this.b;
        for (String str : map.keySet()) {
            Boolean bool = map.get(str);
            if (bool != null && bool.booleanValue() && (cVar = this.f22217a.get(str)) != null && cVar.na()) {
                return true;
            }
        }
        return false;
    }

    @Override // g5.InterfaceC2632a
    public final void p5(String str, DragLayout.c cVar) {
        Log.d("DragEventBusImpl", N2.g("addOnDragListener: ", str), new Object[0]);
        this.f22217a.put(str, cVar);
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC2632a.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC2632a.class, this);
        this.f22217a.clear();
        this.b.clear();
    }
}
