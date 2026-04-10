package Sc;

import A.C0597n0;
import P5.C0998h;
import P5.J;
import V3.InterfaceC1087o0;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import h2.C2680g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import o3.C3084g;
import o3.n;
import o3.o;
import x3.C3619e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8404a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8405c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(SpannableStringBuilder spannableStringBuilder, AtomicInteger atomicInteger, Spanned spanned, AtomicInteger atomicInteger2) {
        this.f8404a = 0;
        this.b = spannableStringBuilder;
        this.f8405c = atomicInteger;
        this.e = spanned;
        this.d = atomicInteger2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r3 != 4) goto L38;
     */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        switch (this.f8404a) {
            case 0:
                URLSpan uRLSpan = (URLSpan) obj;
                ((SpannableStringBuilder) this.b).removeSpan(uRLSpan);
                Spanned spanned = (Spanned) this.e;
                ((AtomicInteger) this.f8405c).set(spanned.getSpanStart(uRLSpan));
                ((AtomicInteger) this.d).set(spanned.getSpanEnd(uRLSpan));
                break;
            case 1:
                ((InterfaceC1087o0) obj).Hb((J[]) this.b, (C3619e) this.f8405c, C0998h.d(((CosmeticMirrorModule) this.d).getCameraManager().getCapabilities()), (Rect) this.e);
                break;
            default:
                n nVar = (n) obj;
                h2.h hVar = (h2.h) this.b;
                hVar.getClass();
                if (!nVar.f27101g.test(nVar)) {
                    C3084g c3084gB = hVar.b(nVar);
                    ((ArrayList) this.f8405c).add(c3084gB);
                    C2680g c2680gB = C2680g.b();
                    String str = hVar.b.TAG;
                    c2680gB.getClass();
                    int iA = X.f.a(c3084gB.f27063a);
                    HashMap map = c2680gB.f22311a;
                    if (iA == 1) {
                        C3084g c3084gClone = c3084gB.clone();
                        c3084gClone.f27063a = 1;
                        List list = (List) map.computeIfAbsent(str, new C0597n0(25));
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                C2680g.a aVar = (C2680g.a) it.next();
                                if (c3084gClone.equals(aVar.b)) {
                                    aVar.f22312a++;
                                }
                            } else {
                                C2680g.a aVar2 = new C2680g.a();
                                aVar2.b = c3084gClone;
                                aVar2.f22312a = 1;
                                list.add(aVar2);
                            }
                        }
                        ((f) this.d).a(c2680gB);
                        Log.v("DataRequestCache", "add opts : " + c3084gB + ", DynamicOpts : " + map);
                    } else if (iA == 2) {
                        List<C2680g.a> list2 = (List) map.get(str);
                        if (list2 != null) {
                            ArrayList arrayList = new ArrayList(list2.size());
                            for (C2680g.a aVar3 : list2) {
                                if (aVar3 != null && aVar3.b.f27071i.j(c3084gB.f27071i)) {
                                    int i10 = aVar3.f22312a - 1;
                                    aVar3.f22312a = i10;
                                    if (i10 <= 0) {
                                        arrayList.add(aVar3);
                                    }
                                }
                            }
                            list2.removeAll(arrayList);
                            if (list2.isEmpty()) {
                                map.remove(str, list2);
                            }
                        }
                        ((f) this.d).a(c2680gB);
                        Log.v("DataRequestCache", "add opts : " + c3084gB + ", DynamicOpts : " + map);
                    }
                    ((o) this.e).f(nVar);
                    break;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(Cloneable cloneable, Object obj, Object obj2, Object obj3, int i10) {
        this.f8404a = i10;
        this.b = cloneable;
        this.f8405c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
