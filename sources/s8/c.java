package s8;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.l;
import y8.LayoutInflaterFactory2C3699a;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class c extends Instrumentation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Instrumentation f28295a;

    public c(Instrumentation instrumentation) {
        this.f28295a = instrumentation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Instrumentation
    public final void callActivityOnCreate(Activity activity, Bundle bundle) throws IllegalAccessException {
        l.f(activity, "activity");
        x8.b.a(activity);
        activity.getLayoutInflater().setFactory2(new LayoutInflaterFactory2C3699a(activity));
        this.f28295a.callActivityOnCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public final void callApplicationOnCreate(Application app) {
        l.f(app, "app");
        x8.b.b(app);
        this.f28295a.callApplicationOnCreate(app);
    }

    @Override // android.app.Instrumentation
    public final ComponentName getComponentName() {
        return this.f28295a.getComponentName();
    }

    @Override // android.app.Instrumentation
    public final Context getContext() {
        return this.f28295a.getContext();
    }

    @Override // android.app.Instrumentation
    public final Context getTargetContext() {
        return this.f28295a.getTargetContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Instrumentation
    public final Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity activityNewActivity = this.f28295a.newActivity(classLoader, str, intent);
        l.e(activityNewActivity, "newActivity(...)");
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public final Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Application applicationNewApplication = this.f28295a.newApplication(classLoader, str, context);
        l.e(applicationNewApplication, "newApplication(...)");
        return applicationNewApplication;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.app.Instrumentation
    public final Activity newActivity(Class<?> cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) throws IllegalAccessException, InstantiationException {
        Activity activityNewActivity = this.f28295a.newActivity(cls, context, iBinder, application, intent, activityInfo, charSequence, activity, str, obj);
        l.e(activityNewActivity, "newActivity(...)");
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public final void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) throws IllegalAccessException {
        l.f(activity, "activity");
        x8.b.a(activity);
        activity.getLayoutInflater().setFactory2(new LayoutInflaterFactory2C3699a(activity));
        this.f28295a.callActivityOnCreate(activity, bundle, persistableBundle);
    }
}
