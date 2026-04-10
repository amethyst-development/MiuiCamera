package L2;

import A.G3;
import Xe.B;
import Xe.u;
import Xe.z;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.appcompat.app.AlertDialog;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4638a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4639c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f4638a = i10;
        this.b = obj;
        this.f4639c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4638a) {
            case 0:
                final WmSignaturePreference wmSignaturePreference = (WmSignaturePreference) this.b;
                AlertDialog.a aVar = new AlertDialog.a(wmSignaturePreference.f15253a);
                aVar.H(R.string.gsj);
                aVar.d(true);
                final VisualCheckBox visualCheckBox = (VisualCheckBox) this.f4639c;
                aVar.B(R.string.fqs, new DialogInterface.OnClickListener() { // from class: L2.m
                    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: T */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        C3634a c3634a;
                        WmSignaturePreference wmSignaturePreference2 = wmSignaturePreference;
                        VisualCheckGroup visualCheckGroup = wmSignaturePreference2.f15254c;
                        if (visualCheckGroup == null) {
                            kotlin.jvm.internal.l.n("watermarkSignatureContainer");
                            throw null;
                        }
                        View view2 = visualCheckBox;
                        visualCheckGroup.removeView(view2);
                        ArrayList arrayList = wmSignaturePreference2.f15257h;
                        Iterator it = arrayList.iterator();
                        int i11 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i11 = -1;
                                break;
                            } else if (((Number) it.next()).intValue() == view2.getId()) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                        wmSignaturePreference2.f15256g = i11;
                        arrayList.remove(Integer.valueOf(view2.getId()));
                        Object tag = view2.getTag();
                        String str = tag instanceof String ? (String) tag : null;
                        if (str != null) {
                            File file = new File(Cg.m.N(str, "white", "black"));
                            File file2 = new File(Cg.m.N(str, "black", "white"));
                            if (file.exists() && file2.exists() && file.delete() && file2.delete()) {
                                int i12 = wmSignaturePreference2.f15256g;
                                if (i12 == 0) {
                                    VisualCheckGroup visualCheckGroup2 = wmSignaturePreference2.f15254c;
                                    if (visualCheckGroup2 == null) {
                                        kotlin.jvm.internal.l.n("watermarkSignatureContainer");
                                        throw null;
                                    }
                                    ((VisualCheckBox) visualCheckGroup2.findViewById(R.id.wm_signature_default)).setChecked(true);
                                } else {
                                    int iIntValue = ((Number) arrayList.get(i12 - 1)).intValue();
                                    VisualCheckGroup visualCheckGroup3 = wmSignaturePreference2.f15254c;
                                    if (visualCheckGroup3 == null) {
                                        kotlin.jvm.internal.l.n("watermarkSignatureContainer");
                                        throw null;
                                    }
                                    ((VisualCheckBox) visualCheckGroup3.findViewById(iIntValue)).setChecked(true);
                                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                                    if (bVarA != null && (c3634a = bVarA.l().f28812c) != null) {
                                        G4.a.h("signature_delete", c3634a.a());
                                    }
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
                            VisualCheckGroup visualCheckGroup4 = wmSignaturePreference2.f15254c;
                            if (visualCheckGroup4 == null) {
                                kotlin.jvm.internal.l.n("watermarkSignatureContainer");
                                throw null;
                            }
                            VisualCheckBox visualCheckBox2 = (VisualCheckBox) visualCheckGroup4.findViewById(iIntValue2);
                            Context context = wmSignaturePreference2.getContext();
                            int i13 = zVar.f10171a + 1;
                            visualCheckBox2.setContentDescription(context.getString(R.string.gic, Integer.valueOf(i13)));
                            VisualCheckGroup visualCheckGroup5 = wmSignaturePreference2.f15254c;
                            if (visualCheckGroup5 == null) {
                                kotlin.jvm.internal.l.n("watermarkSignatureContainer");
                                throw null;
                            }
                            ((ImageView) ((VisualCheckBox) visualCheckGroup5.findViewById(iIntValue2)).findViewById(R.id.watermark_signature_item_delete_icon)).setContentDescription(wmSignaturePreference2.getContext().getString(R.string.gib, Integer.valueOf(i13)));
                        }
                    }
                });
                aVar.s(R.string.ffo, new G3());
                aVar.L();
                break;
            default:
                FragmentBottomPopupTips.wc((FragmentBottomPopupTips) this.b, (p2.c) this.f4639c, view);
                break;
        }
    }
}
