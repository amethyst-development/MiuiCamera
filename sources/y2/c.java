package y2;

import A.B2;
import A.C0555e3;
import A.C0644w3;
import A.P;
import A.Q;
import A.W;
import A3.H2;
import Xb.C1113c;
import android.content.res.Resources;
import android.util.SparseArray;
import com.android.camera.R;
import com.android.camera.fragment.smartComposition.SmartCompositionJsonBean;
import com.android.camera.fragment.smartComposition.SmartCompositionJsonItem;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.common.reflect.TypeToken;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final String d;
    public static final String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SmartCompositionJsonBean f30224a;
    private Type mType = new a().getType();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f30225c = new ArrayList();

    public class a extends TypeToken<SmartCompositionJsonBean> {
    }

    static {
        StringBuilder sb2 = new StringBuilder("smart_composition");
        String str = File.separator;
        d = C0644w3.l(sb2, str, "v1.0.0", str, "smart_composition_config.json");
        e = Q.e("smart_composition", str, "v1.0.0");
    }

    public final void a() {
        List<SmartCompositionJsonItem> list;
        SmartCompositionJsonBean smartCompositionJsonBean = (SmartCompositionJsonBean) C0555e3.c(C1113c.k(Global.getContext(), d), this.mType);
        this.f30224a = smartCompositionJsonBean;
        if (smartCompositionJsonBean != null) {
            LogC.v("SmartCompositionData", smartCompositionJsonBean.toString(), new Object[0]);
        } else {
            Log.d("SmartCompositionData", "mSmartCompositionItems is NULL", new Object[0]);
        }
        Resources resources = Global.getContext().getResources();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, resources.getString(R.string.eue));
        sparseArray.put(2, resources.getString(R.string.eup));
        sparseArray.put(3, resources.getString(R.string.ev0));
        sparseArray.put(4, resources.getString(R.string.eva));
        sparseArray.put(5, resources.getString(R.string.evl));
        sparseArray.put(6, resources.getString(R.string.evw));
        sparseArray.put(7, resources.getString(R.string.ew1));
        sparseArray.put(8, resources.getString(R.string.ew2));
        sparseArray.put(9, resources.getString(R.string.ew3));
        sparseArray.put(10, resources.getString(R.string.euf));
        sparseArray.put(11, resources.getString(R.string.eug));
        sparseArray.put(12, resources.getString(R.string.euh));
        sparseArray.put(13, resources.getString(R.string.eui));
        sparseArray.put(14, resources.getString(R.string.euj));
        sparseArray.put(15, resources.getString(R.string.euk));
        sparseArray.put(16, resources.getString(R.string.eul));
        sparseArray.put(17, resources.getString(R.string.eum));
        sparseArray.put(18, resources.getString(R.string.eun));
        sparseArray.put(19, resources.getString(R.string.euo));
        sparseArray.put(20, resources.getString(R.string.euq));
        sparseArray.put(21, resources.getString(R.string.eur, 60));
        sparseArray.put(22, resources.getString(R.string.eus, 60));
        sparseArray.put(23, resources.getString(R.string.eut, 60));
        sparseArray.put(24, resources.getString(R.string.euu, 60));
        sparseArray.put(25, resources.getString(R.string.euv, 60));
        sparseArray.put(26, resources.getString(R.string.euw, 60));
        sparseArray.put(27, resources.getString(R.string.eux, 60));
        sparseArray.put(28, resources.getString(R.string.euy, 60));
        sparseArray.put(29, resources.getString(R.string.euz, 1));
        sparseArray.put(30, resources.getString(R.string.ev1, 2));
        sparseArray.put(31, resources.getString(R.string.ev2, 1));
        sparseArray.put(32, resources.getString(R.string.ev3, 2));
        sparseArray.put(33, resources.getString(R.string.ev4, 1));
        sparseArray.put(34, resources.getString(R.string.ev5, 2));
        sparseArray.put(35, resources.getString(R.string.ev6, 1));
        sparseArray.put(36, resources.getString(R.string.ev7, 2));
        sparseArray.put(37, resources.getString(R.string.ev8, 1));
        sparseArray.put(38, resources.getString(R.string.ev9, 2));
        sparseArray.put(39, resources.getString(R.string.ev_, 1));
        sparseArray.put(40, resources.getString(R.string.evb, 2));
        sparseArray.put(41, resources.getString(R.string.evc, 1));
        sparseArray.put(42, resources.getString(R.string.evd, 2));
        sparseArray.put(43, resources.getString(R.string.eve, 1));
        sparseArray.put(44, resources.getString(R.string.evf, 2));
        sparseArray.put(45, resources.getString(R.string.evg, 1));
        sparseArray.put(46, resources.getString(R.string.evh, 2));
        sparseArray.put(47, resources.getString(R.string.evi, 1));
        sparseArray.put(48, resources.getString(R.string.evj, 2));
        sparseArray.put(49, resources.getString(R.string.evk));
        sparseArray.put(50, resources.getString(R.string.evm));
        sparseArray.put(51, resources.getString(R.string.evn));
        sparseArray.put(52, resources.getString(R.string.evo));
        sparseArray.put(53, resources.getString(R.string.evp));
        sparseArray.put(54, resources.getString(R.string.evq));
        sparseArray.put(55, resources.getString(R.string.evr));
        sparseArray.put(56, resources.getString(R.string.evs));
        sparseArray.put(57, resources.getString(R.string.evt));
        sparseArray.put(58, resources.getString(R.string.evu));
        sparseArray.put(59, resources.getString(R.string.evv));
        sparseArray.put(60, resources.getString(R.string.evx));
        sparseArray.put(61, resources.getString(R.string.evy));
        sparseArray.put(62, resources.getString(R.string.evz));
        sparseArray.put(63, resources.getString(R.string.ew0));
        ArrayList arrayList = this.f30225c;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "off";
        dVar.f12810v = Global.getContext().getResources().getString(R.string.ew6);
        com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "ai";
        StringBuilder sb2 = new StringBuilder();
        String str = e;
        sb2.append(str);
        String str2 = File.separator;
        dVarB.f12811w = W.h(sb2, str2, "cover_ai.webp");
        dVarB.f12812x = B2.g(str, str2, "cover_ai.webp");
        dVarB.f12793c = R.drawable.ic_composition_cover_center_ai;
        dVarB.f12810v = Global.getContext().getResources().getString(R.string.ew4);
        arrayList.add(dVarB);
        Iterator<SmartCompositionJsonItem> it = this.f30224a.creativeCompositionList.iterator();
        while (true) {
            String str3 = "";
            if (!it.hasNext()) {
                break;
            }
            SmartCompositionJsonItem next = it.next();
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            String str4 = File.separator;
            sbG.append(str4);
            sbG.append(next.fileName);
            String string = sbG.toString();
            StringBuilder sbI = H2.i(str, str4);
            sbI.append(next.coverFileName);
            String string2 = sbI.toString();
            int i10 = Integer.parseInt(next.f14616id);
            if (sparseArray.size() > 0 && i10 <= sparseArray.size()) {
                str3 = (String) sparseArray.get(i10);
            }
            String str5 = next.f14616id;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = str5;
            dVar2.f12811w = string;
            dVar2.f12812x = string2;
            dVar2.b = next.aspectRatio;
            dVar2.f12810v = str3;
            dVar2.f12814z = Integer.valueOf(next.orientation).intValue();
            arrayList.add(dVar2);
        }
        ArrayList arrayList2 = this.b;
        SmartCompositionJsonBean smartCompositionJsonBean2 = this.f30224a;
        if (smartCompositionJsonBean2 == null || (list = smartCompositionJsonBean2.smartCompositionList) == null) {
            return;
        }
        for (SmartCompositionJsonItem smartCompositionJsonItem : list) {
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str);
            String str6 = File.separator;
            sbG2.append(str6);
            sbG2.append(smartCompositionJsonItem.fileName);
            String string3 = sbG2.toString();
            StringBuilder sbI2 = H2.i(str, str6);
            sbI2.append(smartCompositionJsonItem.coverFileName);
            String string4 = sbI2.toString();
            int i11 = Integer.parseInt(smartCompositionJsonItem.f14616id);
            String str7 = (sparseArray.size() <= 0 || i11 > sparseArray.size()) ? "" : (String) sparseArray.get(i11);
            String str8 = smartCompositionJsonItem.f14616id;
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12799k = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = str8;
            dVar3.f12811w = string3;
            dVar3.f12812x = string4;
            dVar3.b = smartCompositionJsonItem.aspectRatio;
            dVar3.f12814z = Integer.valueOf(smartCompositionJsonItem.orientation).intValue();
            dVar3.f12810v = str7;
            arrayList2.add(dVar3);
        }
    }
}
