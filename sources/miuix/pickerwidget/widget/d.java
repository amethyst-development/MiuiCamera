package miuix.pickerwidget.widget;

import miuix.pickerwidget.widget.NumberPicker;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements NumberPicker.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePicker f26087a;

    public d(TimePicker timePicker) {
        this.f26087a = timePicker;
    }

    @Override // miuix.pickerwidget.widget.NumberPicker.g
    public final void a(NumberPicker numberPicker, int i10, int i11) {
        numberPicker.requestFocus();
        TimePicker timePicker = this.f26087a;
        timePicker.b = !timePicker.b;
        timePicker.b();
        timePicker.a();
    }
}
