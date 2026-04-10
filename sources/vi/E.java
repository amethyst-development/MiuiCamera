package vi;

import android.widget.CompoundButton;
import miuix.pickerwidget.widget.DateTimePicker;
import miuix.preference.StretchablePickerPreference;

/* JADX INFO: loaded from: classes6.dex */
public final class E implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DateTimePicker f29625a;
    public final /* synthetic */ StretchablePickerPreference b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public E(StretchablePickerPreference stretchablePickerPreference, DateTimePicker dateTimePicker) {
        this.b = stretchablePickerPreference;
        this.f29625a = dateTimePicker;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        DateTimePicker dateTimePicker = this.f29625a;
        StretchablePickerPreference stretchablePickerPreference = this.b;
        stretchablePickerPreference.getClass();
        dateTimePicker.setLunarMode(z4);
        stretchablePickerPreference.i(dateTimePicker.getTimeInMillis(), z4);
        stretchablePickerPreference.f26366s = z4;
    }
}
