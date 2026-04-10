package qe;

import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f27726a;

    public d(e eVar) {
        this.f27726a = eVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, IGET, IGET, INVOKE, GOTO, MOVE_EXCEPTION, INVOKE, INVOKE, MOVE_EXCEPTION, INVOKE, CHECK_CAST, IGET, IGET, IGET, SGET, INVOKE, IF, INVOKE, IGET, INVOKE] complete} */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x000a, B:13:0x0012, B:18:0x0026, B:19:0x002c, B:21:0x0032, B:22:0x0038, B:27:0x0044, B:28:0x004c, B:49:0x00b2, B:50:0x00b8, B:52:0x00be, B:53:0x00c4, B:56:0x00cd, B:57:0x00d5, B:60:0x00e2, B:61:0x00e8, B:63:0x00ee, B:64:0x00f4, B:67:0x00fd, B:68:0x0105, B:69:0x0110, B:15:0x001a, B:31:0x005a, B:33:0x005e, B:35:0x0066, B:37:0x006a, B:39:0x0072, B:40:0x007c, B:43:0x008f, B:47:0x00a2, B:48:0x00b1), top: B:72:0x0003, inners: #2, #3, #4, #5 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Iterator it;
        e eVar = this.f27726a;
        synchronized (eVar) {
            ArrayList arrayList = eVar.f27745u;
            if (arrayList == null) {
                return;
            }
            if (eVar.e) {
                return;
            }
            eVar.e = true;
            eVar.f27744t.addAll(arrayList);
            try {
                if (eVar.f27729c.get() <= 0) {
                    Iterator it2 = eVar.f27745u.iterator();
                    while (it2.hasNext()) {
                        try {
                            eVar.a(((Integer) it2.next()).intValue());
                        } catch (IOException e) {
                            int i10 = eVar.f27734j.b;
                            e.toString();
                        }
                    }
                    eVar.f27735k.c(eVar.f27734j.b, EnumC2904a.f23876c, null);
                    return;
                }
                if (eVar.f27738n == null || eVar.f27738n.isDone()) {
                    it = eVar.f27745u.iterator();
                    while (it.hasNext()) {
                        try {
                            eVar.a(((Integer) it.next()).intValue());
                        } catch (IOException e2) {
                            int i11 = eVar.f27734j.b;
                            e2.toString();
                        }
                    }
                    eVar.f27735k.c(eVar.f27734j.b, EnumC2904a.f23876c, null);
                    return;
                }
                if (eVar.f27742r == null) {
                    C2772a c2772a = eVar.f27734j;
                    if (c2772a.j() != null) {
                        eVar.f27742r = c2772a.j().getAbsolutePath();
                    }
                }
                ((c) C2773b.a().f22770f.b).b(eVar.f27742r);
                try {
                    eVar.c(-1, true);
                    ((c) C2773b.a().f22770f.b).a(eVar.f27742r);
                    it = eVar.f27745u.iterator();
                    while (it.hasNext()) {
                    }
                    eVar.f27735k.c(eVar.f27734j.b, EnumC2904a.f23876c, null);
                    return;
                } catch (Throwable th2) {
                    ((c) C2773b.a().f22770f.b).a(eVar.f27742r);
                    throw th2;
                }
            } finally {
            }
        }
    }
}
