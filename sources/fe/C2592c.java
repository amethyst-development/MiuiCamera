package fe;

import A.C0577j0;
import A.C0582k0;
import A.C0605o3;
import A.P;
import A3.H2;
import Xb.F;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import c4.t;
import ce.C1440a;
import ce.l;
import com.android.camera.R;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.CustomRadiusGroup;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.A;
import lf.InterfaceC2906a;
import org.json.JSONException;
import xd.C3635a;

/* JADX INFO: renamed from: fe.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2592c extends CommonDelegate<zd.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zd.g f22151a;
    public final /* synthetic */ zd.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f22152c;
    public final /* synthetic */ FragmentFu2Edit d;

    public C2592c(FragmentFu2Edit fragmentFu2Edit, zd.g gVar, zd.f fVar, A a10) {
        this.d = fragmentFu2Edit;
        this.f22151a = gVar;
        this.b = fVar;
        this.f22152c = a10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder, java.lang.Object, int] */
    @Override // com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate
    public final void convert(int i10, BaseViewHolder baseViewHolder, zd.e eVar, int i11) {
        String strValueOf;
        zd.b bVar;
        zd.e eVar2 = eVar;
        FragmentFu2Edit fragmentFu2Edit = this.d;
        fragmentFu2Edit.f19537i.put(eVar2.f30770g, Integer.valueOf(i11));
        View view = baseViewHolder.itemView;
        int i12 = view.getLayoutParams().width;
        zd.g gVar = this.f22151a;
        view.setLayoutParams(new ViewGroup.LayoutParams(i12, (int) (((double) i12) / gVar.b)));
        CustomRadiusGroup customRadiusGroup = (CustomRadiusGroup) baseViewHolder.getView(R.id.preview_view);
        String str = eVar2.b;
        if (new File(str).exists()) {
            customRadiusGroup.a(fragmentFu2Edit.f19528b0, str);
        } else if (TextUtils.isEmpty(eVar2.f30768c)) {
            customRadiusGroup.setPlaceholderBitmap(fragmentFu2Edit.f19528b0);
        } else {
            customRadiusGroup.a(fragmentFu2Edit.f19528b0, eVar2.f30768c);
        }
        if (str.contains("placeholder")) {
            strValueOf = Global.getApplication().getResources().getString(R.string.fow);
            gVar.d = true;
        } else {
            strValueOf = String.valueOf(gVar.d ? i11 : i11 + 1);
        }
        HashMap<String, Integer> map = Ed.c.f2228n;
        zd.f fVar = this.b;
        Integer num = map.get(fVar.f30771a);
        if (num != null) {
            view.setContentDescription(Global.getApplication().getResources().getString(num.intValue(), strValueOf));
        }
        l lVar = fragmentFu2Edit.f19526a;
        lVar.getClass();
        Bd.c cVar = lVar.f11804i;
        if (cVar != null) {
            bVar = cVar.b.get(eVar2);
            if (bVar == null) {
                bVar = zd.b.f30761a;
            }
        } else {
            bVar = null;
        }
        fragmentFu2Edit.Gd(baseViewHolder, bVar);
        View view2 = baseViewHolder.getView(R.id.iv_item_selected);
        if (!eVar2.equals(fVar.d.b)) {
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
            this.f22152c.f23408a = i11;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, java.lang.Object, int] */
    @Override // com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate
    public final void onItemClickListener(View view, zd.e eVar, int i10) throws JSONException {
        A a10;
        int i11;
        final ArrayList arrayList;
        View view2;
        View view3;
        BaseViewHolder orDefault;
        BaseViewHolder orDefault2;
        final zd.e eVar2 = eVar;
        FragmentFu2Edit fragmentFu2Edit = this.d;
        FragmentFu2Edit.wc(fragmentFu2Edit);
        if (!eVar2.f30769f || (i11 = (a10 = this.f22152c).f23408a) == i10) {
            return;
        }
        BaseListAdapter<T> baseListAdapter = this.mAdapter;
        if (i11 >= 0 && (orDefault2 = baseListAdapter.d.getOrDefault(Integer.valueOf(i11), null)) != null) {
            orDefault2.getView(R.id.iv_item_selected).setVisibility(4);
        }
        if (i10 >= 0 && (orDefault = baseListAdapter.d.getOrDefault(Integer.valueOf(i10), null)) != null) {
            orDefault.getView(R.id.iv_item_selected).setVisibility(0);
        }
        BaseListAdapter<T> baseListAdapter2 = this.mAdapter;
        int i12 = a10.f23408a;
        if (i12 >= 0) {
            HashMap<Integer, BaseViewHolder> map = baseListAdapter2.d;
            if (map.get(Integer.valueOf(i12)) == null) {
                view3 = null;
            } else {
                BaseViewHolder baseViewHolder = map.get(Integer.valueOf(i12));
                Objects.requireNonNull(baseViewHolder);
                view3 = baseViewHolder.itemView;
            }
            if (view3 != null) {
                view3.setSelected(false);
            }
        }
        if (i10 >= 0) {
            HashMap<Integer, BaseViewHolder> map2 = baseListAdapter2.d;
            if (map2.get(Integer.valueOf(i10)) == null) {
                view2 = null;
            } else {
                BaseViewHolder baseViewHolder2 = map2.get(Integer.valueOf(i10));
                Objects.requireNonNull(baseViewHolder2);
                view2 = baseViewHolder2.itemView;
            }
            if (view2 != null) {
                view2.setSelected(true);
            }
        }
        a10.f23408a = i10;
        final l lVar = fragmentFu2Edit.f19526a;
        final String str = this.b.f30771a;
        lVar.getClass();
        FULogger.i("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.d
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                return P.f(new StringBuilder("onSubItemSelected  subKey:"), str, "   itemBean:", eVar2.f30770g);
            }
        });
        lVar.f11817v.put(str, eVar2.f30770g);
        if (!C3635a.f30149g.contains(str)) {
            Ed.b bVar = lVar.f11800c;
            if (bVar == null) {
                kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
                throw null;
            }
            Scene scene = lVar.f11809n;
            if (scene == null) {
                kotlin.jvm.internal.l.n("mPreviewScene");
                throw null;
            }
            bVar.c(scene, str, eVar2);
            yd.c cVar = lVar.f11815t;
            if (cVar != null) {
                cVar.b(str);
            }
            zd.d dVar = lVar.f11816u;
            if (dVar != null) {
                String str2 = dVar.f30765a;
                FULogger.i("KIT_EditorViewModel", new C1440a(str2, str));
                C3635a.f30150h.contains(str2);
                return;
            }
            return;
        }
        Bd.c cVar2 = lVar.f11804i;
        kotlin.jvm.internal.l.c(cVar2);
        zd.b bVar2 = cVar2.b.get(eVar2);
        if (bVar2 == null) {
            bVar2 = zd.b.f30761a;
        }
        if (bVar2 == zd.b.b) {
            return;
        }
        Ed.b bVar3 = lVar.f11800c;
        if (bVar3 == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        Ed.c cVar3 = bVar3.f2224a;
        zd.f fVarI = cVar3.i(str);
        if (fVarI == null) {
            arrayList = new ArrayList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(eVar2);
            for (String str3 : fVarI.f30772c.f30775f) {
                zd.f fVarI2 = cVar3.i(str3);
                if (fVarI2 != null) {
                    zd.e eVar3 = fVarI2.d.b;
                    if (eVar3 == null) {
                        ArrayList<zd.e> arrayListH = cVar3.h(str3, bVar3.f2225c);
                        int i13 = 0;
                        while (true) {
                            if (i13 >= 2) {
                                break;
                            }
                            if (arrayListH.size() > i13 && arrayListH.get(i13).f30767a.size() != 0) {
                                arrayList2.add(arrayListH.get(i13));
                                break;
                            }
                            i13++;
                        }
                    } else {
                        arrayList2.add(eVar3);
                    }
                }
            }
            arrayList = arrayList2;
        }
        final Tb.h hVar = new Tb.h(2, lVar, str, eVar2);
        FULogger.i("KIT_EditorViewModel", new ce.e(str, 0));
        ((FUSerialScheduler) lVar.f11806k.getValue()).execute(new Runnable() { // from class: ce.f
            @Override // java.lang.Runnable
            public final void run() {
                l lVar2 = lVar;
                Bd.c cVar4 = lVar2.f11804i;
                if (cVar4 != null) {
                    T0.b bVar4 = new T0.b(lVar2, str, hVar);
                    for (zd.e eVar4 : arrayList) {
                        int size = eVar4.f30767a.size();
                        zd.b bVar5 = zd.b.f30762c;
                        HashMap<zd.e, zd.b> map3 = cVar4.b;
                        if (size == 0) {
                            map3.put(eVar4, bVar5);
                            bVar4.c(eVar4);
                        } else {
                            Iterator<T> it = eVar4.f30767a.iterator();
                            while (it.hasNext()) {
                                String path = ((FUBundleData) it.next()).getPath();
                                String strW = Jg.i.w(path);
                                Gd.d dVar2 = cVar4.f1102c;
                                Hd.b bVar6 = dVar2.b.f5807l.size() == 0 ? null : dVar2.b.f5807l.get(strW);
                                if (H2.l(path)) {
                                    map3.put(eVar4, bVar5);
                                    bVar4.c(eVar4);
                                } else if (bVar6 != null) {
                                    String str4 = bVar6.f3499a;
                                    kotlin.jvm.internal.l.e(str4, "getUrl(...)");
                                    if (!TextUtils.isEmpty(str4)) {
                                        zd.b bVar7 = zd.b.b;
                                        map3.put(eVar4, bVar7);
                                        C0577j0 c0577j0 = ((l) bVar4.b).f11805j;
                                        if (c0577j0 != null) {
                                            String str5 = (String) bVar4.f8499c;
                                            FragmentFu2Edit fragmentFu2Edit2 = (FragmentFu2Edit) c0577j0.b;
                                            fragmentFu2Edit2.requireActivity().runOnUiThread(new F(fragmentFu2Edit2, str5, eVar4, bVar7));
                                        }
                                        cVar4.d.add(new t(str4, path).h(path).observeOn(Schedulers.io()).subscribe(new C0605o3(new Bd.a(0, cVar4, eVar4, bVar4), 1), new C0582k0(new Bd.b(cVar4, eVar4, bVar4, path), 1)));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
    }
}
