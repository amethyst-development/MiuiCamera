package fe;

import Cg.p;
import android.graphics.Color;
import android.view.View;
import ce.C1440a;
import com.android.camera.R;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.CustomCircleIcon;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import xd.C3635a;

/* JADX INFO: renamed from: fe.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2594e extends CommonDelegate<zd.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zd.f f22154a;
    public final /* synthetic */ A b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentFu2Edit f22155c;

    public C2594e(FragmentFu2Edit fragmentFu2Edit, zd.f fVar, A a10) {
        this.f22155c = fragmentFu2Edit;
        this.f22154a = fVar;
        this.b = a10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder, java.lang.Object, int] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    @Override // com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void convert(int i10, BaseViewHolder baseViewHolder, zd.a aVar, int i11) {
        boolean z4;
        zd.a aVar2 = aVar;
        CustomCircleIcon customCircleIcon = (CustomCircleIcon) baseViewHolder.getView(R.id.circle_view);
        int i12 = aVar2.d;
        int i13 = aVar2.f30759c;
        int i14 = aVar2.e;
        customCircleIcon.setColor(Color.rgb(i13, i12, i14));
        zd.a aVar3 = this.f22154a.d.f30778a;
        if (aVar3 != null) {
            z4 = Color.rgb(i13, aVar2.d, i14) == Color.rgb(aVar3.f30759c, aVar3.d, aVar3.e);
        }
        baseViewHolder.itemView.setSelected(z4);
        if (z4) {
            this.b.f23408a = i11;
        }
        baseViewHolder.itemView.setContentDescription(aVar2.b);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, java.lang.Object, int] */
    @Override // com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate
    public final void onItemClickListener(View view, zd.a aVar, int i10) {
        Ed.c cVar;
        zd.f fVarI;
        String str;
        Iterator it;
        String str2;
        View view2;
        View view3;
        final zd.a data = aVar;
        l.f(data, "data");
        FragmentFu2Edit fragmentFu2Edit = this.f22155c;
        FragmentFu2Edit.wc(fragmentFu2Edit);
        A a10 = this.b;
        int i11 = a10.f23408a;
        if (i11 != i10) {
            BaseListAdapter<T> baseListAdapter = this.mAdapter;
            boolean z4 = false;
            if (i11 >= 0) {
                HashMap<Integer, BaseViewHolder> map = baseListAdapter.d;
                if (map.get(Integer.valueOf(i11)) == null) {
                    view3 = null;
                } else {
                    BaseViewHolder baseViewHolder = map.get(Integer.valueOf(i11));
                    Objects.requireNonNull(baseViewHolder);
                    view3 = baseViewHolder.itemView;
                }
                if (view3 != null) {
                    view3.setSelected(false);
                }
            }
            if (i10 >= 0) {
                HashMap<Integer, BaseViewHolder> map2 = baseListAdapter.d;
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
            ce.l lVar = fragmentFu2Edit.f19526a;
            final String str3 = this.f22154a.f30771a;
            lVar.getClass();
            String str4 = "KIT_EditorViewModel";
            FULogger.i("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.c
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    zd.a aVar2 = data;
                    return "onSubColorSelected  subKey:" + str3 + "   colorBean:" + aVar2.f30759c + " " + aVar2.d + " " + aVar2.e;
                }
            });
            Ed.b bVar = lVar.f11800c;
            if (bVar == null) {
                l.n("mDataAnalyzeHelper");
                throw null;
            }
            Scene scene = lVar.f11809n;
            if (scene == null) {
                l.n("mPreviewScene");
                throw null;
            }
            FULogger.i("KIT_EditorViewModel", "DataAnalyzeHelper  updateSubColorCategory  subKey:".concat(str3));
            Avatar avatarB = Ed.b.b(scene);
            if (avatarB == null || (fVarI = (cVar = bVar.f2224a).i(str3)) == null) {
                str = "KIT_EditorViewModel";
            } else {
                HashSet hashSet = new HashSet();
                hashSet.add(data);
                for (String str5 : fVarI.f30772c.f30777h) {
                    Iterator<zd.a> it2 = cVar.c(str5).iterator();
                    l.e(it2, "iterator(...)");
                    while (true) {
                        if (it2.hasNext()) {
                            zd.a next = it2.next();
                            l.e(next, "next(...)");
                            zd.a aVar2 = next;
                            if (data.f30759c == aVar2.f30759c && data.d == aVar2.d && data.e == aVar2.e) {
                                zd.f fVarI2 = cVar.i(str5);
                                if (fVarI2 != null) {
                                    fVarI2.d.f30778a = aVar2;
                                }
                                hashSet.add(aVar2);
                            }
                        }
                    }
                }
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    zd.a aVar3 = (zd.a) it3.next();
                    String str6 = aVar3.f30758a;
                    String str7 = C3635a.f30146a;
                    boolean zQ = p.Q(str6, "makeup_", z4);
                    String str8 = aVar3.f30758a;
                    int i12 = aVar3.e;
                    int i13 = aVar3.d;
                    int i14 = aVar3.f30759c;
                    if (zQ) {
                        com.faceunity.core.avatar.avatar.Color.setComponentColorByName$default(avatarB.color, str8, new FUColorRGBData(i14, i13, i12, 0.0d, 8, null), false, 4, null);
                        it = it3;
                        str2 = str4;
                    } else {
                        it = it3;
                        str2 = str4;
                        com.faceunity.core.avatar.avatar.Color.setColor$default(avatarB.color, str8, new FUColorRGBData(i14, i13, i12, 0.0d, 8, null), false, 4, null);
                        com.faceunity.core.avatar.avatar.Color.setColorIntensity$default(avatarB.color, str8.concat("_intensity"), aVar3.f30760f, false, 4, null);
                    }
                    z4 = false;
                    str4 = str2;
                    it3 = it;
                }
                str = str4;
                fVarI.d.f30778a = data;
            }
            zd.d dVar = lVar.f11816u;
            if (dVar != null) {
                String str9 = dVar.f30765a;
                FULogger.i(str, new C1440a(str9, null));
                C3635a.f30150h.contains(str9);
            }
        }
    }
}
