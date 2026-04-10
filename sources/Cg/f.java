package Cg;

import A.C0642w1;
import A.C0644w3;
import A.N2;
import We.s;
import com.android.camera.log.Log;
import com.xiaomi.camera.cta.requester.c;
import java.util.regex.Matcher;
import rf.C3246d;
import rf.C3247e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1796a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f1796a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1796a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                e eVar = e.this;
                Matcher matcher = eVar.f1793a;
                C3246d c3246dV = C3247e.v(matcher.start(iIntValue), matcher.end(iIntValue));
                if (c3246dV.f27963a >= 0) {
                    String strGroup = eVar.f1793a.group(iIntValue);
                    kotlin.jvm.internal.l.e(strGroup, "group(...)");
                }
                break;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                c.a aVar = iIntValue2 == 0 ? c.a.f18357a : iIntValue2 == 666 ? c.a.b : (iIntValue2 == 2308 || iIntValue2 == 1) ? c.a.f18358c : iIntValue2 == -789 ? c.a.d : c.a.e;
                Log.i("CTARequester", C0644w3.i("cta result is ", iIntValue2), new Object[0]);
                com.xiaomi.camera.cta.requester.c.b().b(iIntValue2);
                com.xiaomi.camera.cta.requester.a aVar2 = (com.xiaomi.camera.cta.requester.a) this.b;
                if (aVar2 != null) {
                    ((C0642w1) aVar2).a(aVar);
                }
                break;
            default:
                Log.e("MediaEditorHelper", N2.g("installEditor: error - ", ((Throwable) obj).getMessage()), new Object[0]);
                ((X0.e) this.b).a(false);
                break;
        }
        return s.f9920a;
    }
}
