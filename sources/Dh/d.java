package Dh;

import A.b4;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.FragmentFilter;
import com.android.camera.fragment.dialog.CloseFocusNewbieDialogFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.TipsScreen;
import java.util.Arrays;
import miuix.visual.check.VisualCheckBox;
import n9.C3012E;
import xc.C3634a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1998a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f1998a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.top.FragmentTopAlert.ie(com.android.camera.fragment.top.FragmentTopAlert, android.view.View):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.TipsScreen.b(com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.TipsScreen, android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C3634a c3634a;
        switch (this.f1998a) {
            case 0:
                e.B(e.this);
                break;
            case 1:
                LogU.i("WmSignaturePreference", "click add signature");
                WmSignaturePreference wmSignaturePreference = (WmSignaturePreference) this.b;
                VisualCheckBox visualCheckBox = wmSignaturePreference.f15255f;
                if (visualCheckBox != null) {
                    visualCheckBox.setChecked(true);
                }
                int size = wmSignaturePreference.f15257h.size();
                FragmentActivity fragmentActivity = wmSignaturePreference.f15253a;
                if (size < 19) {
                    kotlin.jvm.internal.l.c(view);
                    n nVar = new n(fragmentActivity, view, 0);
                    nVar.a().add(0, 1, 1, wmSignaturePreference.getContext().getString(R.string.gk1));
                    nVar.a().add(0, 2, 2, wmSignaturePreference.getContext().getString(R.string.gk0));
                    nVar.a().add(0, 3, 3, wmSignaturePreference.getContext().getString(R.string.gk2));
                    nVar.e = new L2.k(wmSignaturePreference, 0);
                    nVar.b(0, 100);
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    if (bVarA != null && (c3634a = bVarA.l().f28812c) != null) {
                        G4.a.h("signature_add", c3634a.a().toString());
                        break;
                    }
                } else {
                    String string = wmSignaturePreference.getContext().getString(R.string.gxv);
                    kotlin.jvm.internal.l.e(string, "getString(...)");
                    b4.e(fragmentActivity, String.format(string, Arrays.copyOf(new Object[]{20}, 1)), false);
                    break;
                }
                break;
            case 2:
                ((TextEditDialog) this.b).Ma();
                break;
            case 3:
                ((TipsScreen) this.b).lambda$onResume$1(view);
                break;
            case 4:
                ((CloseFocusNewbieDialogFragment) this.b).onBackEvent(5);
                break;
            case 5:
                FragmentFilter.si((FragmentFilter) this.b);
                break;
            default:
                ((FragmentTopAlert) this.b).lambda$getLiveMasterMusicHintLayout$6(view);
                break;
        }
    }
}
