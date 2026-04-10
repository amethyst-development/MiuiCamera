package J0;

import A.C0644w3;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.android.camera.ActivityBase;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import t.i;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Handler.Callback, I0.a, I0.b {
    public static final String e = C3377a.a("SetupWizard");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f3854a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f3855c = new Handler(Looper.getMainLooper(), this);
    public int d = -1;
    public final ArrayList b = new ArrayList();

    public a(ActivityBase activityBase) {
        this.f3854a = activityBase;
    }

    public final void a() {
        Fragment fragmentFindFragmentByTag = this.f3854a.getSupportFragmentManager().findFragmentByTag(e);
        if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((SetupWizardFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
    }

    @Nullable
    public final I0.c b(int i10) {
        if (i10 != -1) {
            ArrayList<I0.c> arrayList = this.b;
            if (!arrayList.isEmpty()) {
                for (I0.c cVar : arrayList) {
                    if (cVar != null && cVar.f3633a == i10) {
                        return cVar;
                    }
                }
            }
        }
        return null;
    }

    public final void c(@StringRes int i10) {
        ActivityBase activityBase = this.f3854a;
        FragmentManager supportFragmentManager = activityBase.getSupportFragmentManager();
        String str = e;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null && SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            ((SetupWizardFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
        if (activityBase.isFinishing()) {
            return;
        }
        SetupWizardFragment setupWizardFragment = new SetupWizardFragment();
        setupWizardFragment.b = i10;
        setupWizardFragment.f12914a = this;
        setupWizardFragment.show(activityBase.getSupportFragmentManager(), str);
    }

    public final void d(@NonNull int i10) {
        long j10;
        Log.println(3, e, "startTimer: ".concat(C0644w3.n(i10)));
        Handler handler = this.f3855c;
        handler.removeMessages(C0644w3.d(i10));
        int iD = C0644w3.d(i10);
        if (i10 == 1) {
            j10 = 60000;
        } else if (i10 == 2) {
            j10 = 30000;
        } else {
            if (i10 != 3) {
                throw null;
            }
            j10 = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        }
        handler.sendEmptyMessageDelayed(iD, j10);
    }

    public final void e(@NonNull int i10) {
        Log.println(3, e, "stopTimer: ".concat(C0644w3.n(i10)));
        this.f3855c.removeMessages(C0644w3.d(i10));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        for (int i10 : i.b(3)) {
            if (C0644w3.d(i10) == message.what) {
                Fragment fragmentFindFragmentByTag = this.f3854a.getSupportFragmentManager().findFragmentByTag(e);
                if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                    return true;
                }
                Log.println(3, SetupWizardFragment.f12913g, "onTimeReached");
                c cVar = ((SetupWizardFragment) fragmentFindFragmentByTag).f12915c;
                if (cVar == null) {
                    return true;
                }
                cVar.d(i10);
                return true;
            }
        }
        return true;
    }

    @Override // I0.a
    public final void onAvailabilityStateChanged(@NonNull I0.c cVar) {
        Fragment fragmentFindFragmentByTag = this.f3854a.getSupportFragmentManager().findFragmentByTag(e);
        if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((SetupWizardFragment) fragmentFindFragmentByTag).onAvailabilityStateChanged(cVar);
    }

    @Override // I0.b
    public final void onConnectivityStateChanged(@NonNull I0.c cVar) {
        Fragment fragmentFindFragmentByTag = this.f3854a.getSupportFragmentManager().findFragmentByTag(e);
        if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((SetupWizardFragment) fragmentFindFragmentByTag).onConnectivityStateChanged(cVar);
    }
}
