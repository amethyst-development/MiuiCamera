package miuix.appcompat.internal.app.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import miuix.appcompat.app.ActionBar;

/* JADX INFO: loaded from: classes6.dex */
public interface q extends ActionBar.a {
    void a(int i10);

    void c(@NonNull ActionBar.Tab tab, boolean z4);

    void d(int i10);

    void e(@NonNull ActionBar.Tab tab, int i10, boolean z4);

    @NonNull
    ViewGroup f();

    void g(int i10);

    void h();

    void setParentBlurEnabled(boolean z4);

    void setTabSelected(int i10);
}
