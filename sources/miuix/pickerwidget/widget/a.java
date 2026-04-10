package miuix.pickerwidget.widget;

import miuix.pickerwidget.widget.NumberPicker;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements NumberPicker.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DatePicker f26084a;

    public a(DatePicker datePicker) {
        this.f26084a = datePicker;
    }

    @Override // miuix.pickerwidget.widget.NumberPicker.g
    public final void a(NumberPicker numberPicker, int i10, int i11) {
        DatePicker datePicker = this.f26084a;
        datePicker.f25966j.J(datePicker.f25969m.f24178a, datePicker.f25971o);
        NumberPicker numberPicker2 = datePicker.d;
        if (numberPicker == datePicker.b) {
            datePicker.f25966j.a(datePicker.f25971o ? 10 : 9, i11 - i10);
        } else if (numberPicker == datePicker.f25961c) {
            datePicker.f25966j.a(datePicker.f25971o ? 6 : 5, i11 - i10);
        } else {
            if (numberPicker != numberPicker2) {
                throw new IllegalArgumentException();
            }
            datePicker.f25966j.G(datePicker.f25971o ? 2 : 1, i11);
        }
        datePicker.e(datePicker.f25966j.w(1), datePicker.f25966j.w(5), datePicker.f25966j.w(9));
        if (numberPicker == numberPicker2) {
            datePicker.d();
        }
        datePicker.g();
        datePicker.sendAccessibilityEvent(4);
    }
}
