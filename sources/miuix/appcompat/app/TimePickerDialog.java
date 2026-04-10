package miuix.appcompat.app;

import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
public class TimePickerDialog extends AlertDialog {
    @Override // android.app.Dialog
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        bundle.getInt("miuix:hour");
        bundle.getInt("miuix:minute");
        bundle.getBoolean("miuix:is24hour");
        throw null;
    }

    @Override // androidx.view.ComponentDialog, android.app.Dialog
    public final Bundle onSaveInstanceState() {
        super.onSaveInstanceState();
        throw null;
    }
}
