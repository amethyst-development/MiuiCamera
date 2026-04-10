package s2;

import A3.C2;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveMusicPager f28128a;

    public d(FragmentLiveMusicPager fragmentLiveMusicPager) {
        this.f28128a = fragmentLiveMusicPager;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    @JacocoForceIgnore
    public final void run() {
        this.f28128a.f14484i.post(new C2(this, 18));
    }
}
