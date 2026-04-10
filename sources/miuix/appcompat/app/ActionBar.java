package miuix.appcompat.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import com.android.camera.fragment.settings.SettingsActionBarStrategy;
import miuix.appcompat.internal.app.widget.ActionBarView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActionBar extends androidx.appcompat.app.ActionBar {

    public interface a {
        void j(int i10, float f10, boolean z4, boolean z7);

        void onPageScrollStateChanged(int i10);

        void onPageSelected(int i10);
    }

    public interface b {
    }

    public abstract void a(e eVar);

    public abstract int b(Bundle bundle, ActionBar.Tab tab, Class cls, String str);

    public abstract void c(String str, ActionBar.Tab tab, Bundle bundle);

    public abstract void d(a aVar);

    public abstract ActionBarView e();

    public abstract androidx.fragment.app.Fragment f(int i10);

    public abstract void g(View view);

    public abstract void h(ActionBar.Tab tab);

    public abstract void i(String str, Class cls, Bundle bundle);

    public abstract void j(ActionBar.Tab tab, boolean z4);

    public abstract void k(SettingsActionBarStrategy settingsActionBarStrategy);

    public abstract void l(ImageView imageView);

    public abstract void m();

    public abstract void n(AppCompatActivity appCompatActivity);

    public abstract void o(boolean z4);

    public abstract void p();

    public abstract void q(View view);
}
