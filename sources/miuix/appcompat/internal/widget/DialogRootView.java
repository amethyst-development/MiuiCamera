package miuix.appcompat.internal.widget;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import miuix.autodensity.AutoDensityConfig;
import miuix.autodensity.g;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRootView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25506a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f25507c;
    public final a d;

    public class a implements ComponentCallbacks {

        /* JADX INFO: renamed from: miuix.appcompat.internal.widget.DialogRootView$a$a, reason: collision with other inner class name */
        public class RunnableC0348a implements Runnable {
            public RunnableC0348a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                DialogRootView dialogRootView = DialogRootView.this;
                if (dialogRootView.f25506a && dialogRootView.isAttachedToWindow()) {
                    DialogRootView.this.requestLayout();
                }
            }
        }

        public a() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NonNull Configuration configuration) {
            DialogRootView dialogRootView = DialogRootView.this;
            dialogRootView.f25506a = true;
            dialogRootView.onConfigurationChanged(configuration);
            Handler handler = dialogRootView.getHandler();
            if (handler == null) {
                return;
            }
            if (dialogRootView.b && Looper.myLooper() == handler.getLooper()) {
                dialogRootView.requestLayout();
            } else {
                dialogRootView.post(new RunnableC0348a());
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ miuix.autodensity.a f25510a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f25511c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f25512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f25513g;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(miuix.autodensity.a aVar, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f25510a = aVar;
            this.b = i10;
            this.f25511c = i11;
            this.d = i12;
            this.e = i13;
            this.f25512f = i14;
            this.f25513g = i15;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DialogRootView dialogRootView = DialogRootView.this;
            Configuration configuration = dialogRootView.getResources().getConfiguration();
            miuix.autodensity.a aVar = this.f25510a;
            if (aVar != null) {
                configuration = AutoDensityConfig.updateDensityOverrideConfiguration(dialogRootView.getContext(), configuration);
            }
            Configuration configuration2 = configuration;
            if (configuration2.screenWidthDp == this.b && configuration2.screenHeightDp == this.f25511c) {
                return;
            }
            if (aVar != null) {
                Ih.a.i(dialogRootView.getContext());
            }
            c cVar = dialogRootView.f25507c;
            if (cVar != null) {
                cVar.onConfigurationChanged(configuration2, this.d, this.e, this.f25512f, this.f25513g);
            }
        }
    }

    public interface c {
        void onConfigurationChanged(Configuration configuration, int i10, int i11, int i12, int i13);
    }

    public DialogRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25506a = false;
        this.b = false;
        this.d = new a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        this.b = true;
        super.dispatchConfigurationChanged(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getContext().registerComponentCallbacks(this.d);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        miuix.autodensity.a aVarC = g.c(getContext());
        if (aVarC != null) {
            aVarC.f25591a.setTo(configuration);
            if (this.f25506a) {
                return;
            }
            AutoDensityConfig.updateDensityOverrideConfiguration(getContext(), configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getContext().unregisterComponentCallbacks(this.d);
        miuix.autodensity.a aVarC = g.c(getContext());
        if (aVarC != null) {
            aVarC.getResources().getConfiguration().setTo(aVarC.f25591a);
            aVarC.getResources().getDisplayMetrics().density = aVarC.f25591a.densityDpi / 160.0f;
            DisplayMetrics displayMetrics = aVarC.getResources().getDisplayMetrics();
            Configuration configuration = aVarC.f25591a;
            displayMetrics.densityDpi = configuration.densityDpi;
            float f10 = configuration.fontScale;
            DisplayMetrics displayMetrics2 = aVarC.getResources().getDisplayMetrics();
            float f11 = aVarC.getResources().getDisplayMetrics().density;
            if (f10 == 0.0f) {
                f10 = 1.0f;
            }
            displayMetrics2.scaledDensity = f11 * f10;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f25506a) {
            this.b = false;
            this.f25506a = false;
            Configuration configuration = getResources().getConfiguration();
            miuix.autodensity.a aVarC = g.c(getContext());
            if (aVarC != null) {
                aVarC.f25591a.setTo(configuration);
                AutoDensityConfig.updateDensityOverrideConfiguration(getContext(), configuration);
            }
            int i14 = configuration.screenWidthDp;
            int i15 = configuration.screenHeightDp;
            c cVar = this.f25507c;
            if (cVar != null) {
                cVar.onConfigurationChanged(getResources().getConfiguration(), i10, i11, i12, i13);
            }
            post(new b(aVarC, i14, i15, i10, i11, i12, i13));
        }
    }

    public void setConfigurationChangedCallback(c cVar) {
        this.f25507c = cVar;
    }
}
