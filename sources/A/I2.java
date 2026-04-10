package A;

import com.android.camera.log.Log;
import miuix.appcompat.app.ActionBar;

/* JADX INFO: loaded from: classes.dex */
public final class I2 implements ActionBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionBar f51a;

    public I2(ActionBar actionBar) {
        this.f51a = actionBar;
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        Log.d("CameraPreferenceActivity", "onPageScrolled: " + this.f51a.f(i10), new Object[0]);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        Log.d("CameraPreferenceActivity", "onPageSelected: " + this.f51a.f(i10), new Object[0]);
    }
}
