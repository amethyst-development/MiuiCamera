package vi;

import Zh.h;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import miuix.preference.PreferenceFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreferenceFragment f29631a;

    public j(PreferenceFragment preferenceFragment) {
        this.f29631a = preferenceFragment;
    }

    @Override // Zh.h.a
    public final WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat rootWindowInsets;
        Insets insets;
        int i10 = PreferenceFragment.f26294t;
        PreferenceFragment preferenceFragment = this.f29631a;
        preferenceFragment.getClass();
        if ((!Ih.k.o(view.getContext()) && (view.getWindowSystemUiVisibility() & 512) == 0) || (rootWindowInsets = ViewCompat.getRootWindowInsets(view)) == null) {
            return windowInsetsCompat;
        }
        Insets insets2 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars());
        if (insets2 != null && (insets = preferenceFragment.f26308q) != null && insets.equals(insets2)) {
            return windowInsetsCompat;
        }
        preferenceFragment.f26308q = insets2;
        if (preferenceFragment.f26309r) {
            preferenceFragment.Ma(preferenceFragment.d, insets2);
        }
        preferenceFragment.Cb(preferenceFragment.f26308q);
        return windowInsetsCompat;
    }
}
