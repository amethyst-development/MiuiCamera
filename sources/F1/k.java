package F1;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import b0.L;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.ui.DollyProcessView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2609a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f2609a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.f2609a) {
            case 0:
                ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                AppCompatButton appCompatButton = (AppCompatButton) obj;
                if (!"add".equals(appCompatButton.getText())) {
                    appCompatButton.setText("add");
                    if (ImagePrinterManger.f13162l != null) {
                        Ag.c.z();
                    }
                } else {
                    appCompatButton.setText("remove");
                    if (ImagePrinterManger.f13162l != null) {
                        Ag.c.j(true);
                    }
                }
                break;
            case 1:
                TextEditDialog textEditDialog = (TextEditDialog) obj;
                textEditDialog.vb();
                if (textEditDialog.f15288a) {
                    textEditDialog.f15288a = false;
                    textEditDialog.dismissAllowingStateLoss();
                }
                break;
            case 2:
                ((DollyProcessView) obj).onClick(view);
                break;
            case 3:
                ((CinePopupConnectView) obj).lambda$initListener$1(view);
                break;
            case 4:
                TopBarUtils.lambda$getMotionCaptureBuilder$40((L) obj, view);
                break;
            case 5:
                ((com.xiaomi.mimoji.common.module.e) obj).getClass();
                V3.B bA = V3.B.a();
                if (bA != null) {
                    bA.x5(2);
                }
                break;
            default:
                FragmentBottomReviewDone.wc((FragmentBottomReviewDone) obj, view);
                break;
        }
    }
}
