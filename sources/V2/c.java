package V2;

import A.b4;
import Eg.V;
import V3.InterfaceC1097u;
import W2.c;
import We.s;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TypeFaceAdapter;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.a.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lf.l;
import micamx.compat.ui.widget.bar.MixBar;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8951a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f8951a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int iIndexOf;
        switch (this.f8951a) {
            case 0:
                List list = (List) obj;
                kotlin.jvm.internal.l.c(list);
                c.a aVar = (c.a) this.b;
                boolean zIsEmpty = list.isEmpty();
                W2.c cVar = W2.c.this;
                if (zIsEmpty) {
                    b4.e(cVar.f9781f.getApplicationContext(), cVar.f9781f.getResources().getString(R.string.gp7), false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    cVar.f9787l.addAll(arrayList);
                    cVar.e();
                    if (cVar.f9781f.getResources().getInteger(R.integer.e5b) <= cVar.f9787l.size()) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 1;
                        cVar.f9783h.setLayoutParams(layoutParams);
                    }
                    if (cVar.f9788m != null && (iIndexOf = cVar.f9787l.indexOf(null)) != -1) {
                        TypeFaceAdapter typeFaceAdapter = cVar.f9784i;
                        typeFaceAdapter.f15337a = iIndexOf;
                        typeFaceAdapter.notifyItemChanged(iIndexOf, 1);
                    }
                    cVar.f9784i.notifyDataSetChanged();
                    Log.d("DialogFontMenu", "onRequestSuccess: fonts > " + list.size(), new Object[0]);
                }
                Log.e("MarketFontRequestManager", "request success", new Object[0]);
                break;
            case 1:
                InterfaceC1097u cinemasterProcess = (InterfaceC1097u) obj;
                kotlin.jvm.internal.l.f(cinemasterProcess, "cinemasterProcess");
                Integer numValueOf = Integer.valueOf(cinemasterProcess.getMonitorCount());
                Ib.g gVar = (Ib.g) this.b;
                gVar.a(numValueOf, "attr_device_mon_num");
                int checkType = cinemasterProcess.getCheckType();
                gVar.a(checkType == 1 ? "camera" : a.C0282a.b, "attr_device_role");
                gVar.a(checkType == 1 ? "null" : V.c(cinemasterProcess.isRemoteControl()), "attr_remote");
                break;
            default:
                String str = (String) obj;
                kotlin.jvm.internal.l.f(str, "str");
                micamx.compat.ui.widget.bar.c cVar2 = (micamx.compat.ui.widget.bar.c) this.b;
                Object obj2 = null;
                if (cVar2 != null) {
                    Iterator it = cVar2.f24209c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (kotlin.jvm.internal.l.a(((Zg.d) next).f10629m, "17-0")) {
                                obj2 = next;
                            }
                        }
                    }
                    Zg.d dVar = (Zg.d) obj2;
                    if (dVar != null) {
                        dVar.b = str;
                        dVar.f10622f = str;
                    }
                    MixBar mixBar = cVar2.f24205a;
                    if (mixBar != null) {
                        mixBar.i();
                    }
                }
                break;
        }
        return s.f9920a;
    }
}
