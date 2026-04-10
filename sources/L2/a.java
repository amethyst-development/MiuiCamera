package L2;

import A.b4;
import V3.B;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.provider.MediaStore;
import android.view.View;
import com.android.camera.R;
import com.android.camera.fragment.dialog.TrackFocusGuideNewbieDialogFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule;
import java.util.Arrays;
import miuix.visual.check.VisualCheckBox;
import n9.C3012E;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4629a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4629a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C3634a c3634a;
        switch (this.f4629a) {
            case 0:
                LogU.i("WmIconPreference", "click add icon");
                WmIconPreference wmIconPreference = (WmIconPreference) this.b;
                VisualCheckBox visualCheckBox = wmIconPreference.f15230f;
                if (visualCheckBox != null) {
                    visualCheckBox.setChecked(true);
                }
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                if (bVarA != null && (c3634a = bVarA.l().f28812c) != null) {
                    G4.a.h("image_add", c3634a.a());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - wmIconPreference.f15236l >= 500) {
                    wmIconPreference.f15236l = jCurrentTimeMillis;
                    if (wmIconPreference.f15232h.size() >= 19) {
                        String string = wmIconPreference.getContext().getString(R.string.gxu);
                        kotlin.jvm.internal.l.e(string, "getString(...)");
                        b4.e(wmIconPreference.f15228a, String.format(string, Arrays.copyOf(new Object[]{20}, 1)), false);
                    } else {
                        WmSettingFragment wmSettingFragment = wmIconPreference.f15233i;
                        if (wmSettingFragment != null) {
                            try {
                                wmSettingFragment.f15153x0.launch(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
                            } catch (ActivityNotFoundException e) {
                                Log.e("WmSettingFragment", "miui gallery was not found: " + e, new Object[0]);
                                b4.c(Global.getContext(), R.string.gsp, false);
                                return;
                            }
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((TrackFocusGuideNewbieDialogFragment) this.b).dismiss();
                break;
            case 2:
                FragmentIDCard fragmentIDCard = (FragmentIDCard) this.b;
                View view2 = fragmentIDCard.d;
                if (view2 != null && view2.getVisibility() == 0) {
                    fragmentIDCard.ia();
                    break;
                }
                break;
            case 3:
                ((DualVideoGridModule) this.b).lambda$addBottomControl$0(view);
                break;
            case 4:
                ((com.xiaomi.mimoji.common.module.a) this.b).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.x5(4);
                }
                break;
            default:
                p2.j jVar = (p2.j) this.b;
                p2.c cVar = (p2.c) view.getTag();
                boolean z4 = jVar.f27421x == 2;
                B bA2 = B.a();
                if (bA2 != null) {
                    bA2.i7(186);
                }
                if (z4) {
                    jVar.c(view, false, true);
                    jVar.f27421x = 3;
                } else {
                    jVar.c(view, true, true);
                    jVar.f27421x = 2;
                }
                cVar.f27385m = !z4;
                jVar.f27419V = true;
                Object obj = jVar.f27384l;
                if (obj instanceof fb.d) {
                    ((fb.d) obj).f22145a = jVar.f27421x;
                    break;
                }
                break;
        }
    }
}
