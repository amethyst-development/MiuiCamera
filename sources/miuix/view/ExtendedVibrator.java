package miuix.view;

import android.util.Log;
import android.view.View;
import androidx.annotation.Keep;
import ih.C2779a;

/* JADX INFO: loaded from: classes7.dex */
@Keep
class ExtendedVibrator implements h {
    private static final String TAG = "ExtendedVibrator";

    static {
        initialize();
    }

    private ExtendedVibrator() {
    }

    private static void initialize() {
        if (PlatformConstants.VERSION < 0) {
            Log.w(TAG, "MiuiHapticFeedbackConstants not found.");
        } else {
            HapticCompat.registerProvider(new ExtendedVibrator());
            Log.i(TAG, "setup ExtendedVibrator success.");
        }
    }

    @Override // miuix.view.h
    public boolean performHapticFeedback(View view, int i10) {
        if (i10 != g.e) {
            return false;
        }
        C2779a.a("performHapticFeedback: " + i10);
        return view.performHapticFeedback(2);
    }
}
