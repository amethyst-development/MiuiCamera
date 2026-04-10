package Be;

import Me.t;
import android.util.Pair;
import com.android.camera.log.Log;
import com.xiaomi.renderengine.log.LogRE;
import e5.d;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1118a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1119c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j(int i10, Object obj, Object obj2, Object obj3) {
        this.f1118a = i10;
        this.b = obj;
        this.f1119c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1118a) {
            case 0:
                k kVar = (k) this.b;
                kVar.getClass();
                t tVar = (t) this.f1119c;
                if (tVar.a() == ((De.d) this.d)) {
                    LogRE.d("PreviewRenderEngine", "Remove local renderer " + tVar);
                    tVar.d();
                    kVar.f1124B.remove(tVar);
                    tVar.f5555a = false;
                }
                break;
            default:
                d.b bVar = (d.b) this.b;
                bVar.getClass();
                String str = (String) this.f1119c;
                int iIndexOf = str.indexOf(59);
                Pair pairCreate = Pair.create(str.substring(0, iIndexOf), Integer.valueOf(Integer.parseInt(str.substring(iIndexOf + 1))));
                d.c cVar = (d.c) e5.d.this.f21590i.get(pairCreate.first);
                if (cVar == null) {
                    Log.d("TTSHelper", "Missing batch listener: ".concat(str), new Object[0]);
                } else {
                    ((BiConsumer) this.d).accept(cVar, pairCreate);
                }
                break;
        }
    }
}
