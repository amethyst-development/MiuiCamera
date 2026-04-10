package si;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.SparseArray;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import ui.C3440h;

/* JADX INFO: renamed from: si.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3357a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<WeakReference<Object>> f28377a = new SparseArray<>();

    public static int a(Context context) {
        Context baseContext = context;
        Activity activity = null;
        while (activity == null && baseContext != null) {
            if (baseContext instanceof Activity) {
                activity = (Activity) baseContext;
            } else {
                baseContext = baseContext instanceof ContextWrapper ? ((ContextWrapper) baseContext).getBaseContext() : null;
            }
        }
        return activity != null ? activity.hashCode() : context.hashCode();
    }

    public static void b(Context context, C3440h c3440h) {
        Object obj;
        int iA = a(context);
        SparseArray<WeakReference<Object>> sparseArray = f28377a;
        if (sparseArray.get(iA) != null && (obj = sparseArray.get(iA).get()) != null && obj != c3440h && (obj instanceof PopupWindow)) {
            PopupWindow popupWindow = (PopupWindow) obj;
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
        sparseArray.put(iA, new WeakReference<>(c3440h));
    }
}
