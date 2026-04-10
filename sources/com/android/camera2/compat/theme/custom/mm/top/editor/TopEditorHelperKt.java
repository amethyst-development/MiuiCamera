package com.android.camera2.compat.theme.custom.mm.top.editor;

import A.C0592m0;
import A.T0;
import A3.C0736w;
import D7.f;
import I2.C0886c;
import L0.C0919k;
import V3.InterfaceC1065d0;
import We.s;
import Xe.m;
import Xe.u;
import Xe.w;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import b0.C1327v;
import c1.l;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.j1;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.z;
import org.apache.xmlbeans.XmlErrorCodes;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0003\u001a\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0003\u001a\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0003\u001a\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u001a\u0016\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003\u001a\u0016\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003\u001a\u0016\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003\u001a\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010\u001a\u0006\u0010%\u001a\u00020!\u001a\u0006\u0010&\u001a\u00020!\u001a\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003\u001a\u000e\u0010(\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003\u001a\"\u0010)\u001a\u00020!2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"TAG", "", "EDITOR_BAR_COLUMN_COUNT", "", "EDITOR_MENU_COLUMN_COUNT", "SIZE_SMALL", "", "SIZE_MEDIUM", "SIZE_LARGE", "SCALE_RATIO_BAR_ENLARGE", "SCALE_RATIO_MENU_ENLARGE", "TYPE_ITEM", "TYPE_PLACEHOLDER", "BG_BLUR_ALPHA", "BG_BLUR_RADIUS", "isBlank", "", "configItem", "", "isPosInBar", "pos", "isPosInMenu", "isPlaceHolder", "initConfigItem", "", "moduleUIOpt", "Ljava/util/Optional;", "Lcom/android/camera/features/mode/IModeUI;", "supportedConfigItem", "mode", "isBarItem", "isMenuItem", "updateItemBackground", "", al.f19795ah, "Landroid/view/View;", "isShow", "loadTopEditor", "unLoadTopEditor", "supportedEdit", "supportedMove", "swapSrcBetweenDst", XmlErrorCodes.LIST, "srcPos", "dstPos", "app_globalRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TopEditorHelperKt {
    public static final float BG_BLUR_ALPHA = 0.8f;
    public static final int BG_BLUR_RADIUS = 104;
    public static final int EDITOR_BAR_COLUMN_COUNT = 6;
    public static final int EDITOR_MENU_COLUMN_COUNT = 5;
    public static final float SCALE_RATIO_BAR_ENLARGE = 1.1666666f;
    public static final float SCALE_RATIO_MENU_ENLARGE = 1.1428572f;
    public static final float SIZE_LARGE = 64.0f;
    public static final float SIZE_MEDIUM = 56.0f;
    public static final float SIZE_SMALL = 48.0f;
    public static final String TAG = "TopEditorHelper";
    public static final int TYPE_ITEM = 0;
    public static final int TYPE_PLACEHOLDER = 1;

    public static final List<Integer> initConfigItem(Optional<l> moduleUIOpt) {
        kotlin.jvm.internal.l.f(moduleUIOpt, "moduleUIOpt");
        Object objOrElse = moduleUIOpt.map(new f(new C0886c(5), 5)).orElse(new ArrayList());
        kotlin.jvm.internal.l.e(objOrElse, "orElse(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objOrElse) {
            if (supportedEdit(((g) obj).f27820c)) {
                arrayList.add(obj);
            }
        }
        Log.d(TAG, "initConfigItem: topBarItems = " + arrayList, new Object[0]);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            int i11 = ((g) arrayList.get(i10)).f27820c;
            if (i11 == 197) {
                int i12 = 3 - i10;
                ArrayList arrayList3 = new ArrayList(i12);
                for (int i13 = 0; i13 < i12; i13++) {
                    arrayList3.add(216);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(Integer.valueOf(i11));
                i10++;
            }
        }
        int i14 = size - 1;
        int i15 = 0;
        while (true) {
            if (-1 >= i14) {
                break;
            }
            int i16 = ((g) arrayList.get(i14)).f27820c;
            if (i16 == 197) {
                int i17 = 3 - i15;
                ArrayList arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 < i17; i18++) {
                    arrayList4.add(216);
                }
                arrayList2.addAll(3, arrayList4);
            } else {
                arrayList2.add(Integer.valueOf(i16));
                i15++;
                i14--;
            }
        }
        Object objOrElse2 = moduleUIOpt.map(new C0919k(new j1(1), 3)).orElse(new ArrayList());
        kotlin.jvm.internal.l.e(objOrElse2, "orElse(...)");
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : (Iterable) objOrElse2) {
            if (supportedEdit(((Number) obj2).intValue())) {
                arrayList5.add(obj2);
            }
        }
        Log.d(TAG, "initConfigItem: topMenuData = " + arrayList5, new Object[0]);
        return u.h0(arrayList2, arrayList5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List initConfigItem$lambda$1(lf.l lVar, Object obj) {
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List initConfigItem$lambda$6(l lVar) {
        ArrayList arrayListE = lVar.e();
        ArrayList arrayList = new ArrayList(m.y(arrayListE, 10));
        Iterator it = arrayListE.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((g) it.next()).f27820c));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List initConfigItem$lambda$7(lf.l lVar, Object obj) {
        return (List) lVar.invoke(obj);
    }

    public static final boolean isBarItem(final int i10, final int i11) {
        final z zVar = new z();
        if (!supportedConfigItem(i10, i11)) {
            return false;
        }
        Z.a.a().t(C1327v.class).ifPresent(new C0592m0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.e
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopEditorHelperKt.isBarItem$lambda$11(i10, i11, zVar, (C1327v) obj);
            }
        }, 23));
        return zVar.f23421a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s isBarItem$lambda$11(int i10, int i11, z zVar, C1327v it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.D(i10).contains(Integer.valueOf(i11))) {
            zVar.f23421a = true;
        }
        return s.f9920a;
    }

    public static final boolean isBlank(Object configItem) {
        kotlin.jvm.internal.l.f(configItem, "configItem");
        return configItem.equals("216");
    }

    public static final boolean isMenuItem(final int i10, final int i11) {
        final z zVar = new z();
        if (!supportedConfigItem(i10, i11)) {
            return false;
        }
        Z.a.a().t(C1327v.class).ifPresent(new T0(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.c
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopEditorHelperKt.isMenuItem$lambda$13(i10, i11, zVar, (C1327v) obj);
            }
        }, 25));
        return zVar.f23421a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s isMenuItem$lambda$13(int i10, int i11, z zVar, C1327v it) {
        List<Integer> listSubList;
        kotlin.jvm.internal.l.f(it, "it");
        List<Integer> listC = it.C(i10);
        if (listC.isEmpty()) {
            listSubList = w.f10168a;
        } else {
            listSubList = listC.subList(6, listC.size());
            Log.d(it.TAG, "getTopMenuData: " + listSubList, new Object[0]);
        }
        if (listSubList.contains(Integer.valueOf(i11))) {
            zVar.f23421a = true;
        }
        return s.f9920a;
    }

    public static final boolean isPlaceHolder(int i10) {
        return i10 == 6;
    }

    public static final boolean isPosInBar(int i10) {
        return i10 >= 0 && i10 < 6;
    }

    public static final boolean isPosInMenu(int i10) {
        return i10 > 6;
    }

    public static final void loadTopEditor() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
    }

    private static final s loadTopEditor$lambda$15(InterfaceC1065d0 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        if (!p10.Wb(8, 3814)) {
            p10.U3(8, 3814, 1);
            C1439d.f().e();
        }
        return s.f9920a;
    }

    public static final boolean supportedConfigItem(final int i10, final int i11) {
        final z zVar = new z();
        Z.a.a().t(C1327v.class).ifPresent(new C0736w(new lf.l() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.d
            @Override // lf.l
            public final Object invoke(Object obj) {
                return TopEditorHelperKt.supportedConfigItem$lambda$9(i10, i11, zVar, (C1327v) obj);
            }
        }, 29));
        return zVar.f23421a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s supportedConfigItem$lambda$9(int i10, int i11, z zVar, C1327v it) {
        kotlin.jvm.internal.l.f(it, "it");
        if (it.C(i10).contains(Integer.valueOf(i11))) {
            zVar.f23421a = true;
        }
        return s.f9920a;
    }

    public static final boolean supportedEdit(int i10) {
        return i10 != 224;
    }

    public static final boolean supportedMove(int i10) {
        return i10 != 242;
    }

    public static final void swapSrcBetweenDst(List<?> list, int i10, int i11) {
        kotlin.jvm.internal.l.f(list, "list");
        if (i10 == i11) {
            return;
        }
        if (i10 <= i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                Collections.swap(list, i10, i12);
                i10 = i12;
            }
            return;
        }
        int i13 = i11 + 1;
        if (i13 > i10) {
            return;
        }
        while (true) {
            Collections.swap(list, i10, i10 - 1);
            if (i10 == i13) {
                return;
            } else {
                i10--;
            }
        }
    }

    public static final void unLoadTopEditor() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
    }

    private static final s unLoadTopEditor$lambda$17(InterfaceC1065d0 p10) {
        kotlin.jvm.internal.l.f(p10, "p");
        if (p10.Wb(8, 3814)) {
            p10.U3(8, 3814, 3);
        }
        return s.f9920a;
    }

    public static final void updateItemBackground(View view, boolean z4) {
        kotlin.jvm.internal.l.f(view, "view");
        if (z4) {
            view.getBackground().clearColorFilter();
        } else {
            view.getBackground().setColorFilter(new PorterDuffColorFilter(view.getResources().getColor(R.color.transparent, null), PorterDuff.Mode.DST_ATOP));
        }
    }
}
