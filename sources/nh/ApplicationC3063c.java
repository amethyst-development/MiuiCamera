package nh;

import Ih.d;
import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: renamed from: nh.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class ApplicationC3063c extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26903a = new Object();
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f26904c;
    public a d;

    /* JADX INFO: renamed from: nh.c$a */
    public static class a implements ComponentCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f26905a;

        public final void a(Consumer<ComponentCallbacks> consumer) {
            synchronized (this) {
                ArrayList arrayList = this.f26905a;
                if (arrayList != null && !arrayList.isEmpty()) {
                    int size = this.f26905a.size();
                    ComponentCallbacks[] componentCallbacksArr = new ComponentCallbacks[size];
                    this.f26905a.toArray(componentCallbacksArr);
                    for (int i10 = 0; i10 < size; i10++) {
                        consumer.accept(componentCallbacksArr[i10]);
                    }
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NonNull final Configuration configuration) {
            a(new Consumer() { // from class: nh.b
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    ((ComponentCallbacks) obj).onConfigurationChanged(configuration);
                }
            });
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            a(new C3061a());
        }
    }

    /* JADX INFO: renamed from: nh.c$b */
    public static class b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<Application.ActivityLifecycleCallbacks> f26906a;

        public final Object[] a() {
            Object[] array;
            synchronized (this.f26906a) {
                try {
                    array = this.f26906a.size() > 0 ? this.f26906a.toArray() : null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return array;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityCreated(activity, bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NonNull Activity activity) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityDestroyed(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NonNull Activity activity) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityPaused(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NonNull Activity activity) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityResumed(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivitySaveInstanceState(activity, bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NonNull Activity activity) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityStarted(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NonNull Activity activity) {
            Object[] objArrA = a();
            if (objArrA != null) {
                for (Object obj : objArrA) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityStopped(activity);
                }
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        Boolean bool = d.f3794a;
        synchronized (d.class) {
            d.b = null;
        }
        Ih.a.h();
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Application
    public void onCreate() {
        Point point = Ih.a.f3786a;
        Ih.a.b = new miuix.view.d(getResources().getConfiguration());
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 31) {
            Resources resources = getApplicationContext().getResources();
            if (resources.getInteger(Hh.b.miuix_theme_use_third_party_theme) == 2) {
                UiModeManager uiModeManager = (UiModeManager) getSystemService("uimode");
                uiModeManager.setApplicationNightMode(0);
                if (uiModeManager.getNightMode() == 1) {
                    if (resources.getBoolean(Hh.a.miuix_theme_use_light_theme_in_light)) {
                        return;
                    }
                    uiModeManager.setApplicationNightMode(2);
                } else if (resources.getBoolean(Hh.a.miuix_theme_use_light_theme_in_dark)) {
                    uiModeManager.setApplicationNightMode(1);
                }
            }
        }
    }
}
