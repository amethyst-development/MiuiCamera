package r5;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends ViewPropertyAnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27866a;

    public b(boolean z4) {
        this.f27866a = z4;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationEnd(@NonNull View view) {
        super.onAnimationEnd(view);
        if (this.f27866a) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationStart(@NonNull View view) {
        if (this.f27866a) {
            view.setVisibility(0);
        }
    }
}
