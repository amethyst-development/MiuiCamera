package miuix.autodensity;

import A.M2;
import Ih.n;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    protected HashMap<Integer, a> mModifier;
    protected DisplayManager mDisplayManager = null;
    private final Handler mUiHandler = new Handler(Looper.getMainLooper());

    public class a implements DisplayManager.DisplayListener, ComponentCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Activity> f25597a;
        public WeakReference<View.OnAttachStateChangeListener> b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f25598c;

        public a(Activity activity, f fVar) {
            this.f25597a = null;
            this.f25597a = new WeakReference<>(activity);
            this.f25598c = fVar;
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            WeakReference<Activity> weakReference = this.f25597a;
            Activity activity = weakReference != null ? weakReference.get() : null;
            if (activity != null) {
                this.f25598c.processBeforeActivityConfigChanged(activity, configuration);
            } else {
                f.this.unregisterDisplayListener(this);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            WeakReference<Activity> weakReference = this.f25597a;
            Activity activity = weakReference == null ? null : weakReference.get();
            if (activity != null) {
                this.f25598c.processOnActivityDisplayChanged(i10, activity);
            } else {
                f.this.unregisterDisplayListener(this);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    public static class b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AutoDensityConfig f25599a;

        public b(AutoDensityConfig autoDensityConfig) {
            this.f25599a = autoDensityConfig;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            this.f25599a.processOnActivityCreated(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            this.f25599a.processOnActivityDestroyed(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    public abstract boolean isEnableProcessInActivity(Activity activity);

    public void onDensityChangedBeforeActivityConfigChanged(Activity activity, Configuration configuration, n nVar) {
        Ih.a.n(configuration, nVar);
        Ih.a.l(activity, nVar);
        Ih.a.h();
        nVar.b = true;
        nVar.f3834a = true;
    }

    public void onDensityChangedOnActivityCreated(Activity activity) {
        registerCallback(activity);
    }

    public void onDensityChangedOnActivityDisplayChanged(int i10, Activity activity) {
    }

    public void onDensityChangedOnAppConfigChanged(Application application) {
    }

    public void onRegisterDensityCallback(Object obj) {
    }

    public abstract void prepareInApplication(Application application);

    public abstract void processBeforeActivityConfigChanged(Activity activity, Configuration configuration);

    public abstract void processOnActivityCreated(Activity activity);

    public abstract void processOnActivityDestroyed(Activity activity);

    public abstract void processOnActivityDisplayChanged(int i10, Activity activity);

    public abstract void processOnAppConfigChanged(Application application, Configuration configuration);

    public void registerCallback(Activity activity) {
        if (this.mDisplayManager == null) {
            this.mDisplayManager = (DisplayManager) activity.getApplication().getSystemService("display");
        }
        if (this.mModifier == null) {
            this.mModifier = new HashMap<>();
        }
        int iHashCode = activity.hashCode();
        if (this.mModifier.get(Integer.valueOf(iHashCode)) == null) {
            a aVar = new a(activity, this);
            this.mModifier.put(Integer.valueOf(iHashCode), aVar);
            this.mDisplayManager.registerDisplayListener(aVar, this.mUiHandler);
            activity.getApplication().registerComponentCallbacks(aVar);
            activity.registerComponentCallbacks(aVar);
        }
    }

    public void unregisterCallback(Activity activity) {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        if (this.mModifier != null) {
            int iHashCode = activity.hashCode();
            a aVar = this.mModifier.get(Integer.valueOf(iHashCode));
            if (M2.h()) {
                M2.j("unregisterCallback obj: " + aVar);
            }
            if (aVar != null) {
                unregisterDisplayListener(aVar);
                activity.getApplication().unregisterComponentCallbacks(aVar);
                activity.unregisterComponentCallbacks(aVar);
                WeakReference<View.OnAttachStateChangeListener> weakReference = aVar.b;
                if (weakReference != null && (onAttachStateChangeListener = weakReference.get()) != null) {
                    activity.getWindow().getDecorView().removeOnAttachStateChangeListener(onAttachStateChangeListener);
                }
                WeakReference<Activity> weakReference2 = aVar.f25597a;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                WeakReference<View.OnAttachStateChangeListener> weakReference3 = aVar.b;
                if (weakReference3 != null) {
                    weakReference3.clear();
                }
            }
            this.mModifier.remove(Integer.valueOf(iHashCode));
        }
    }

    public void unregisterDisplayListener(a aVar) {
        DisplayManager displayManager = this.mDisplayManager;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(aVar);
        }
    }
}
