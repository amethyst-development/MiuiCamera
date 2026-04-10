package miuix.autodensity;

import A.M2;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class c extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25593a = false;
    public AutoDensityConfig b;

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (M2.h()) {
            M2.j("->ConfigurationChangeFragment onAttach newConfig " + context.getResources().getConfiguration() + " context: " + context);
        }
        AutoDensityConfig.updateDensity(context);
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Activity activity = getActivity();
        if (M2.h()) {
            M2.j("->ConfigurationChangeFragment onConfigurationChanged newConfig " + configuration + " activity: " + activity);
        }
        AutoDensityConfig autoDensityConfig = this.b;
        if (autoDensityConfig != null) {
            autoDensityConfig.updateDensityOnConfigChanged(activity, configuration);
        } else {
            Log.w("AutoDensity", "Warning! ConfigurationChangeFragment density processor is null, " + Log.getStackTraceString(new Throwable()));
        }
        super.onConfigurationChanged(configuration);
        try {
            if (this.f25593a) {
                ((ActivityInfo) Ci.a.c(activity, Activity.class, "mActivityInfo")).configChanges &= -4097;
                this.f25593a = false;
            }
        } catch (Exception unused) {
        }
    }
}
