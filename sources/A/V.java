package A;

import android.os.CountDownTimer;
import android.widget.Button;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes.dex */
public final class V extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f176a;
    public final /* synthetic */ ActivityBase b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(ActivityBase activityBase, Button button) {
        super(5000L, 1000L);
        this.b = activityBase;
        this.f176a = button;
    }

    @Override // android.os.CountDownTimer
    @JacocoForceIgnore
    public final void onFinish() {
        if (this.b.f11991m) {
            return;
        }
        this.f176a.setEnabled(true);
        this.f176a.setText(this.b.getResources().getString(R.string.fg5));
    }

    @Override // android.os.CountDownTimer
    @JacocoForceIgnore
    public final void onTick(long j10) {
        if (this.b.f11991m) {
            return;
        }
        this.f176a.setText(this.b.getResources().getString(R.string.fg6, Long.valueOf(j10 / 1000)));
    }
}
