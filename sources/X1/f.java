package X1;

import A3.C0727t;
import A3.P0;
import V3.B;
import V3.c1;
import V3.e1;
import V3.j1;
import android.text.TextUtils;
import android.view.View;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.fragment.dialog.IDCardModeNewbieDialogFragment;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient;
import com.google.android.exoplayer2.C;
import f0.C2288A;
import f0.C2308j;
import ui.C3440h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10021a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f10021a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10021a) {
            case 0:
                ((IDCardModeNewbieDialogFragment) this.b).onBackEvent(5);
                break;
            case 1:
                ((FragmentCinemasterClient) this.b).lambda$initListener$4(view);
                break;
            case 2:
                ((com.xiaomi.mimoji.common.module.e) this.b).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.x5(4);
                }
                break;
            case 3:
                ((FragmentBottomReviewDone) this.b).Gd(view);
                break;
            case 4:
                C2308j c2308j = (C2308j) this.b;
                if (c2308j.D()) {
                    j1.impl().ifPresent(new P0(4, c2308j, view));
                    break;
                } else {
                    j1.impl().ifPresent(new C2288A(5));
                    String strW = c2308j.w();
                    c1 c1VarA = c1.a();
                    if (!TextUtils.isEmpty(strW) && c1VarA != null) {
                        e1.impl().ifPresent(new C0727t(17));
                        c1VarA.alertRecommendTipHint(0, strW, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                        break;
                    }
                }
                break;
            default:
                ((C3440h) this.b).dismiss();
                break;
        }
    }
}
