package pi;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import miuix.pickerwidget.widget.NumberPicker;

/* JADX INFO: renamed from: pi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnFocusChangeListenerC3167a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NumberPicker f27586a;

    public ViewOnFocusChangeListenerC3167a(NumberPicker numberPicker) {
        this.f27586a = numberPicker;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        NumberPicker numberPicker = this.f27586a;
        if (z4) {
            numberPicker.e.selectAll();
            return;
        }
        numberPicker.e.setSelection(0, 0);
        String strValueOf = String.valueOf(((TextView) view).getText());
        if (TextUtils.isEmpty(strValueOf)) {
            numberPicker.s();
        } else {
            numberPicker.q(numberPicker.f(strValueOf.toString()), true);
        }
    }
}
