package miuix.view;

import android.util.Log;
import android.view.View;
import androidx.annotation.Keep;
import androidx.collection.SparseArrayCompat;
import ih.C2779a;
import miui.util.HapticFeedbackUtil;

/* JADX INFO: loaded from: classes7.dex */
@Keep
class LinearVibrator implements h {
    private static final String TAG = "LinearVibrator";
    private final SparseArrayCompat<Integer> mIds = new SparseArrayCompat<>();

    static {
        initialize();
    }

    private LinearVibrator() {
        buildIds();
    }

    private void buildIds() {
        this.mIds.append(g.f26605f, 268435456);
        this.mIds.append(g.f26606g, 268435457);
        this.mIds.append(g.f26607h, 268435458);
        this.mIds.append(g.f26608i, 268435459);
        this.mIds.append(g.f26609j, 268435460);
        this.mIds.append(g.f26610k, 268435461);
        this.mIds.append(g.f26611l, 268435462);
        this.mIds.append(g.f26612m, 268435463);
        this.mIds.append(g.f26613n, 268435464);
        this.mIds.append(g.f26614o, 268435465);
        int i10 = PlatformConstants.VERSION;
        if (i10 < 2) {
            return;
        }
        this.mIds.append(g.f26615p, 268435466);
        this.mIds.append(g.f26616q, 268435467);
        this.mIds.append(g.f26617r, 268435468);
        if (i10 < 3) {
            return;
        }
        this.mIds.append(g.f26618s, 268435469);
        if (i10 < 4) {
            return;
        }
        this.mIds.append(g.f26619t, 268435470);
        if (i10 < 5) {
            return;
        }
        this.mIds.append(g.f26622w, 268435471);
        this.mIds.append(g.f26623x, 268435472);
        this.mIds.append(g.f26624y, 268435473);
        this.mIds.append(g.f26625z, 268435474);
        this.mIds.append(g.f26597A, 268435475);
        this.mIds.append(g.f26598B, 268435476);
        this.mIds.append(g.f26599C, 268435477);
        this.mIds.append(g.f26600D, 268435478);
        this.mIds.append(g.f26601E, 268435479);
        this.mIds.append(g.f26602F, 268435480);
    }

    private static void initialize() {
        boolean zIsSupportLinearMotorVibrate;
        if (PlatformConstants.VERSION < 1) {
            Log.w(TAG, "MiuiHapticFeedbackConstants not found or not compatible for LinearVibrator.");
            return;
        }
        try {
            zIsSupportLinearMotorVibrate = HapticFeedbackUtil.isSupportLinearMotorVibrate();
        } catch (Throwable th2) {
            Log.w(TAG, "MIUI Haptic Implementation is not available", th2);
            zIsSupportLinearMotorVibrate = false;
        }
        if (!zIsSupportLinearMotorVibrate) {
            Log.w(TAG, "linear motor is not supported in this platform.");
        } else {
            HapticCompat.registerProvider(new LinearVibrator());
            Log.i(TAG, "setup LinearVibrator success.");
        }
    }

    public int obtainFeedBack(int i10) {
        int iIndexOfKey = this.mIds.indexOfKey(i10);
        if (iIndexOfKey >= 0) {
            return this.mIds.valueAt(iIndexOfKey).intValue();
        }
        return -1;
    }

    @Override // miuix.view.h
    public boolean performHapticFeedback(View view, int i10) {
        int iIndexOfKey = this.mIds.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            Log.w(TAG, String.format("feedback(0x%08x-%s) is not found in current platform(v%d)", Integer.valueOf(i10), g.a(i10), Integer.valueOf(PlatformConstants.VERSION)));
            return false;
        }
        Integer numValueAt = this.mIds.valueAt(iIndexOfKey);
        int iIntValue = numValueAt.intValue();
        if (!HapticFeedbackUtil.isSupportLinearMotorVibrate(iIntValue)) {
            Log.w(TAG, String.format("unsupported feedback: 0x%08x. platform version: %d", numValueAt, Integer.valueOf(PlatformConstants.VERSION)));
            return false;
        }
        C2779a.a("performHapticFeedback view: " + view + ", feedbackConstant: " + i10);
        return view.performHapticFeedback(iIntValue);
    }

    public boolean supportLinearMotor(int i10) {
        int iIndexOfKey = this.mIds.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            Log.w(TAG, String.format("feedback(0x%08x-%s) is not found in current platform(v%d)", Integer.valueOf(i10), g.a(i10), Integer.valueOf(PlatformConstants.VERSION)));
            return false;
        }
        Integer numValueAt = this.mIds.valueAt(iIndexOfKey);
        int iIntValue = numValueAt.intValue();
        if (HapticFeedbackUtil.isSupportLinearMotorVibrate(iIntValue)) {
            return HapticFeedbackUtil.isSupportLinearMotorVibrate(iIntValue);
        }
        Log.w(TAG, String.format("unsupported feedback: 0x%08x. platform version: %d", numValueAt, Integer.valueOf(PlatformConstants.VERSION)));
        return false;
    }
}
