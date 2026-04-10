package miuix.pickerwidget.widget;

import miuix.pickerwidget.widget.NumberPicker;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements NumberPicker.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePicker f26085a;

    public b(TimePicker timePicker) {
        this.f26085a = timePicker;
    }

    @Override // miuix.pickerwidget.widget.NumberPicker.g
    public final void a(NumberPicker numberPicker, int i10, int i11) {
        TimePicker timePicker = this.f26085a;
        if (!timePicker.f26076a && ((i10 == 11 && i11 == 12) || (i10 == 12 && i11 == 11))) {
            timePicker.b = !timePicker.b;
            timePicker.b();
        }
        timePicker.a();
    }
}
