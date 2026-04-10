package H9;

import A.C0594m2;
import I9.f;
import P8.y;
import We.s;
import Xe.m;
import Xe.u;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4EntityJsonAdapter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3325a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [H9.b.<clinit>():void, K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeInserted(int, int):void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers.Companion.checkBackgroundThread():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.initView(android.view.View):void] */
    public /* synthetic */ a(int i10) {
        this.f3325a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f3325a) {
            case 0:
                y yVar = F9.b.f2832a;
                l.e(yVar, "<get-moshi>(...)");
                return new f(new MiviInfo4EntityJsonAdapter(yVar), F9.b.a());
            case 1:
                return Boolean.valueOf(h.b0());
            case 2:
                int iX = o.x();
                LinkedHashMap<String, int[]> linkedHashMap = P3.a.f6499a;
                Collection<int[]> collectionValues = linkedHashMap.values();
                l.e(collectionValues, "<get-values>(...)");
                int i10 = 0;
                for (Object obj : collectionValues) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        m.E();
                        throw null;
                    }
                    int[] iArr = (int[]) obj;
                    for (int i12 = 0; i12 < 4; i12++) {
                        if (Global.getApplication().getColor(iArr[i12]) == iX) {
                            Set<String> setKeySet = linkedHashMap.keySet();
                            l.e(setKeySet, "<get-keys>(...)");
                            return u.R(setKeySet, i10) + "-" + (4 - i12);
                        }
                    }
                    i10 = i11;
                }
                return "";
            case 3:
                return C0594m2.b("pref_retain_street_params_key", true);
            case 4:
                return o.k();
            case 5:
                return "initViewModel";
            case 6:
                return s.f9920a;
            default:
                return CrashlyticsWorkers.Companion.checkBackgroundThread$lambda$2();
        }
    }
}
