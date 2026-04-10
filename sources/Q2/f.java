package Q2;

import A.B2;
import K2.j;
import android.view.ViewGroup;
import com.android.camera.databinding.MarkTextEditDialogBinding;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.log.Log;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7990a;
    public final /* synthetic */ TextEditDialog b;

    public f(TextEditDialog textEditDialog) {
        this.b = textEditDialog;
    }

    public final void a(int i10) {
        TextEditDialog textEditDialog = this.b;
        Log.d("TextEditDialog", B2.e(i10, textEditDialog.f15297g, "onKeyboardHeightChanged, height:", ", tab:"), new Object[0]);
        int i11 = textEditDialog.f15297g;
        a[] aVarArr = a.f7985a;
        if (i11 != 0) {
            textEditDialog.f15298h = true;
            return;
        }
        textEditDialog.f15299i = i10;
        boolean z4 = textEditDialog.f15298h;
        if (z4) {
            if (this.f7990a == i10) {
                textEditDialog.f15298h = false;
                Log.d("TextEditDialog", j.g(i10, "height = maxImeHeight = ", " ,hasSelectStyleOrFontTab = false"), new Object[0]);
            }
            int i12 = this.f7990a;
            if (i10 >= i12) {
                i12 = i10;
            }
            this.f7990a = i12;
            Log.d("TextEditDialog", "hasSelectStyleOrFontTab = " + textEditDialog.f15298h + " ,maxImeHeight = " + i12, new Object[0]);
            MarkTextEditDialogBinding markTextEditDialogBinding = textEditDialog.e;
            l.c(markTextEditDialogBinding);
            markTextEditDialogBinding.f12843f.postDelayed(new Be.f(6, textEditDialog, this), 500L);
        } else {
            this.f7990a = i10;
            Log.d("TextEditDialog", "hasSelectStyleOrFontTab " + z4 + " ,maxImeHeight = " + i10, new Object[0]);
        }
        int i13 = textEditDialog.f15302l;
        if (i10 < i13) {
            i10 = i13;
        }
        textEditDialog.f15302l = i10;
        int i14 = this.f7990a;
        MarkTextEditDialogBinding markTextEditDialogBinding2 = textEditDialog.e;
        l.c(markTextEditDialogBinding2);
        ViewGroup.LayoutParams layoutParams = markTextEditDialogBinding2.f12843f.getLayoutParams();
        layoutParams.height = i14;
        MarkTextEditDialogBinding markTextEditDialogBinding3 = textEditDialog.e;
        l.c(markTextEditDialogBinding3);
        markTextEditDialogBinding3.f12843f.setLayoutParams(layoutParams);
    }
}
