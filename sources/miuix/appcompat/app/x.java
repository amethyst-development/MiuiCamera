package miuix.appcompat.app;

import android.app.Activity;
import android.view.Window;

/* JADX INFO: loaded from: classes6.dex */
public final class x {
    public static void a(Activity activity) {
        Window window;
        if (activity instanceof AppCompatActivity) {
            m mVar = ((AppCompatActivity) activity).b;
            if (mVar.f24699b0 && mVar.q()) {
                Window window2 = activity.getWindow();
                if (window2 != null) {
                    window2.addFlags(134217728);
                    return;
                }
                return;
            }
        }
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        String string = activity.getResources().getConfiguration().toString();
        boolean zContains = string.contains("mWindowingMode=freeform");
        boolean zContains2 = string.contains("miui-magic-windows");
        if (Ih.a.g(activity) || (!zContains2 && zContains)) {
            window.addFlags(134217728);
        } else {
            window.clearFlags(134217728);
        }
        window.addFlags(67108864);
    }
}
