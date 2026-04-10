package Ad;

import A3.C0671c2;
import Bf.E;
import Bf.H;
import Eg.C0843k;
import ag.C1195b;
import ag.C1196c;
import ce.p;
import com.faceunity.pta_helper.encode.RecordListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.l;
import ng.C3057h;
import ng.InterfaceC3058i;
import ng.o;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements RecordListener, OnCompleteListener, InterfaceC3058i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f903a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Ad.d.onCompleted():void, Eg.E0.c(com.google.android.gms.tasks.Task, af.e):java.lang.Object, vf.P.a(java.lang.Class<?>):Gf.h] */
    public /* synthetic */ b(Object obj) {
        this.f903a = obj;
    }

    @Override // ng.InterfaceC3058i
    public C3057h a(C1195b classId) {
        C3057h c3057hA;
        l.f(classId, "classId");
        C1196c c1196cG = classId.g();
        l.e(c1196cG, "classId.packageFqName");
        for (E e : C0671c2.t((H) this.f903a, c1196cG)) {
            if ((e instanceof o) && (c3057hA = ((o) e).B0().a(classId)) != null) {
                return c3057hA;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Exception exception = task.getException();
        C0843k c0843k = (C0843k) this.f903a;
        if (exception != null) {
            c0843k.resumeWith(We.l.a(exception));
        } else if (task.isCanceled()) {
            c0843k.d(null);
        } else {
            c0843k.resumeWith(task.getResult());
        }
    }

    @Override // com.faceunity.pta_helper.encode.RecordListener
    public void onRecoreCancel() {
        ((p) this.f903a).onError("record gif Cancel");
    }

    @Override // com.faceunity.pta_helper.encode.RecordListener
    public void onRecoreEnd(String p02) {
        l.f(p02, "p0");
        ((p) this.f903a).b(p02, true);
    }
}
