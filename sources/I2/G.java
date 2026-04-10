package I2;

import android.animation.ValueAnimator;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.ui.MotionDetectionView;
import com.android.camera.ui.V;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3657a;
    public final /* synthetic */ Object b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f3657a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj = this.b;
        switch (this.f3657a) {
            case 0:
                final int i10 = Calendar.getInstance().get(13);
                final int i11 = Calendar.getInstance().get(12);
                final WmSettingFragment wmSettingFragment = (WmSettingFragment) obj;
                TimeUnit timeUnitV = wmSettingFragment.f15145p0.v();
                com.xiaomi.cam.watermark.b bVar = wmSettingFragment.f15145p0;
                if (timeUnitV != null) {
                    TimeUnit timeUnitV2 = bVar.v();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    if (timeUnitV2.equals(timeUnit)) {
                        WmSettingFragment.vi(wmSettingFragment, i10, timeUnit);
                    } else if (bVar.v() != null) {
                        TimeUnit timeUnitV3 = bVar.v();
                        TimeUnit timeUnit2 = TimeUnit.MINUTES;
                        if (timeUnitV3.equals(timeUnit2)) {
                            WmSettingFragment.vi(wmSettingFragment, i11, timeUnit2);
                        }
                    }
                }
                bVar.f18248f.o().forEach(new BiConsumer() { // from class: I2.y
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj2, Object obj3) {
                        String str = (String) obj2;
                        String str2 = (String) obj3;
                        int i12 = WmSettingFragment.f15131B0;
                        WmSettingFragment wmSettingFragment2 = wmSettingFragment;
                        wmSettingFragment2.getClass();
                        String strSubstring = str.substring(str.lastIndexOf(95) + 1);
                        if (str2 == null || !str2.equals("time")) {
                            return;
                        }
                        com.xiaomi.cam.watermark.b bVar2 = wmSettingFragment2.f15145p0;
                        if (bVar2.u(strSubstring) != null && bVar2.u(strSubstring).equals(TimeUnit.SECONDS)) {
                            if (wmSettingFragment2.f15151v0 != i10) {
                                bVar2.X(System.currentTimeMillis(), strSubstring);
                                wmSettingFragment2.f15142m0.T4(false);
                                return;
                            }
                            return;
                        }
                        if (bVar2.u(strSubstring) == null || !bVar2.u(strSubstring).equals(TimeUnit.MINUTES) || wmSettingFragment2.f15152w0 == i11) {
                            return;
                        }
                        bVar2.X(System.currentTimeMillis(), strSubstring);
                        wmSettingFragment2.f15142m0.T4(false);
                    }
                });
                wmSettingFragment.f15151v0 = i10;
                wmSettingFragment.f15152w0 = i11;
                wmSettingFragment.f15149t0.postDelayed(this, 1000L);
                break;
            default:
                MotionDetectionView motionDetectionView = (MotionDetectionView) obj;
                MotionDetectionView.a(motionDetectionView.f16446f0);
                if (motionDetectionView.f16446f0 == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    motionDetectionView.f16446f0 = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(200L);
                    motionDetectionView.f16446f0.setInterpolator(new Ui.j());
                    motionDetectionView.f16446f0.addUpdateListener(new V(motionDetectionView));
                }
                motionDetectionView.f16446f0.start();
                break;
        }
    }
}
