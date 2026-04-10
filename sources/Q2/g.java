package Q2;

import android.text.Editable;
import android.text.TextWatcher;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextEditDialog f7991a;

    public g(TextEditDialog textEditDialog) {
        this.f7991a = textEditDialog;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (charSequence != null) {
            charSequence.toString();
            this.f7991a.Fb();
        }
    }
}
