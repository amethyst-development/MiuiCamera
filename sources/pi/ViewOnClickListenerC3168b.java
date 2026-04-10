package pi;

import android.view.View;
import miuix.pickerwidget.widget.TimePicker;

/* JADX INFO: renamed from: pi.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC3168b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePicker f27587a;

    public ViewOnClickListenerC3168b(TimePicker timePicker) {
        this.f27587a = timePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.requestFocus();
        TimePicker timePicker = this.f27587a;
        timePicker.b = !timePicker.b;
        timePicker.b();
        timePicker.a();
    }
}
