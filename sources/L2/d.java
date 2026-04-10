package L2;

import Xe.B;
import Xe.u;
import Xe.z;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4631a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4632c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f4631a = i10;
        this.b = obj;
        this.f4632c = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        C3634a c3634a;
        switch (this.f4631a) {
            case 0:
                WmIconPreference wmIconPreference = (WmIconPreference) this.b;
                VisualCheckGroup visualCheckGroup = wmIconPreference.f15229c;
                if (visualCheckGroup == null) {
                    kotlin.jvm.internal.l.n("watermarkIconContainer");
                    throw null;
                }
                View view = (View) this.f4632c;
                visualCheckGroup.removeView(view);
                ArrayList arrayList = wmIconPreference.f15232h;
                Iterator it = arrayList.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                    } else if (((Number) it.next()).intValue() != view.getId()) {
                        i11++;
                    }
                }
                wmIconPreference.f15231g = i11;
                arrayList.remove(Integer.valueOf(view.getId()));
                Object tag = view.getTag();
                String str = tag instanceof String ? (String) tag : null;
                if (str != null) {
                    File file = new File(str);
                    if (file.exists() && file.delete()) {
                        int i12 = wmIconPreference.f15231g;
                        if (i12 == 0) {
                            VisualCheckGroup visualCheckGroup2 = wmIconPreference.f15229c;
                            if (visualCheckGroup2 == null) {
                                kotlin.jvm.internal.l.n("watermarkIconContainer");
                                throw null;
                            }
                            ((VisualCheckBox) visualCheckGroup2.findViewById(R.id.wm_icon_default)).setChecked(true);
                        } else {
                            int iIntValue = ((Number) arrayList.get(i12 - 1)).intValue();
                            VisualCheckGroup visualCheckGroup3 = wmIconPreference.f15229c;
                            if (visualCheckGroup3 == null) {
                                kotlin.jvm.internal.l.n("watermarkIconContainer");
                                throw null;
                            }
                            ((VisualCheckBox) visualCheckGroup3.findViewById(iIntValue)).setChecked(true);
                        }
                        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                        if (bVarA != null && (c3634a = bVarA.l().f28812c) != null) {
                            G4.a.h("image_delete", c3634a.a());
                        }
                    }
                }
                Iterator it2 = u.x0(arrayList).iterator();
                while (true) {
                    B b = (B) it2;
                    if (!b.f10149a.hasNext()) {
                        return;
                    }
                    z zVar = (z) b.next();
                    int iIntValue2 = ((Number) zVar.b).intValue();
                    VisualCheckGroup visualCheckGroup4 = wmIconPreference.f15229c;
                    if (visualCheckGroup4 == null) {
                        kotlin.jvm.internal.l.n("watermarkIconContainer");
                        throw null;
                    }
                    VisualCheckBox visualCheckBox = (VisualCheckBox) visualCheckGroup4.findViewById(iIntValue2);
                    Context context = wmIconPreference.getContext();
                    int i13 = zVar.f10171a + 1;
                    visualCheckBox.setContentDescription(context.getString(R.string.gi_, Integer.valueOf(i13)));
                    VisualCheckGroup visualCheckGroup5 = wmIconPreference.f15229c;
                    if (visualCheckGroup5 == null) {
                        kotlin.jvm.internal.l.n("watermarkIconContainer");
                        throw null;
                    }
                    ((ImageView) ((VisualCheckBox) visualCheckGroup5.findViewById(iIntValue2)).findViewById(R.id.watermark_icon_item_delete_icon)).setContentDescription(wmIconPreference.getContext().getString(R.string.gi9, Integer.valueOf(i13)));
                }
                break;
            default:
                ((ListScreen) this.b).lambda$showConfirmDialog$2((I0.c) this.f4632c, dialogInterface, i10);
                return;
        }
    }
}
