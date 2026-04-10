package miuix.view;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import ih.C2779a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes7.dex */
public class HapticCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26590a = SystemProperties.get("sys.haptic.version", "1.0");
    public static final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ExecutorService f26591c = Executors.newSingleThreadExecutor();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<View> f26592a;
        public final int b;

        public a(View view, int i10) {
            this.f26592a = new WeakReference<>(view);
            this.b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f26592a.get();
            if (view == null || !view.isAttachedToWindow()) {
                return;
            }
            try {
                HapticCompat.performHapticFeedback(view, this.b);
            } catch (Exception unused) {
            }
        }
    }

    static {
        String[] strArr = {"miuix.view.LinearVibrator", "miuix.view.ExtendedVibrator"};
        for (int i10 = 0; i10 < 2; i10++) {
            String str = strArr[i10];
            Log.i("HapticCompat", "loading provider: " + str);
            try {
                Class.forName(str, true, HapticCompat.class.getClassLoader());
            } catch (ClassNotFoundException e) {
                Log.w("HapticCompat", "load provider " + str + " failed.", e);
            }
        }
    }

    public static boolean a(int i10) {
        int i11 = g.f26604c;
        if (i10 >= i11 && i10 <= g.d) {
            return true;
        }
        Log.e("HapticCompat", String.format("Illegal haptic version 1 feedback constant, should be in range [0x%08x..0x%08x]", Integer.valueOf(i11), Integer.valueOf(g.d)));
        return false;
    }

    public static boolean b(int i10) {
        int i11 = g.f26620u;
        if (i10 >= i11 && i10 <= g.f26621v) {
            return true;
        }
        Log.e("HapticCompat", String.format("Illegal haptic version 2 feedback constant, should be in range [0x%08x..0x%08x]", Integer.valueOf(i11), Integer.valueOf(g.f26621v)));
        return false;
    }

    public static int c(int i10) {
        for (h hVar : b) {
            if (hVar instanceof LinearVibrator) {
                return ((LinearVibrator) hVar).obtainFeedBack(i10);
            }
        }
        return -1;
    }

    public static void d(int i10, @NonNull View view, int i11) {
        String str = f26590a;
        if (str.equals("2.0")) {
            if (b(i10)) {
                performHapticFeedback(view, i10);
            }
        } else if (!str.equals("1.0")) {
            Log.e("HapticCompat", "Unexpected haptic version: ".concat(str));
        } else if (a(i11)) {
            performHapticFeedback(view, i11);
        }
    }

    @Keep
    public static boolean performHapticFeedback(@NonNull View view, int i10) {
        if (view == null) {
            Log.e("HapticCompat", "performHapticFeedback: view is null!");
            return false;
        }
        if (i10 < 268435456) {
            Log.i("HapticCompat", String.format("perform haptic: 0x%08x", Integer.valueOf(i10)));
            C2779a.a("performHapticFeedback view: " + view + ", feedbackConstant: " + i10);
            return view.performHapticFeedback(i10);
        }
        int i11 = g.b;
        if (i10 > i11) {
            Log.w("HapticCompat", String.format("illegal feedback constant, should be in range [0x%08x..0x%08x]", 268435456, Integer.valueOf(i11)));
            return false;
        }
        Iterator it = b.iterator();
        while (it.hasNext()) {
            if (((h) it.next()).performHapticFeedback(view, i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Keep
    public static void performHapticFeedbackAsync(@NonNull View view, int i10) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            performHapticFeedback(view, i10);
        } else {
            f26591c.execute(new a(view, i10));
        }
    }

    @Keep
    public static void registerProvider(h hVar) {
        b.add(hVar);
    }

    @Keep
    public static void performHapticFeedbackAsync(@NonNull View view, int i10, int i11) {
        String str = f26590a;
        if (str.equals("2.0")) {
            if (b(i10)) {
                performHapticFeedbackAsync(view, i10);
            }
        } else if (str.equals("1.0")) {
            if (a(i11)) {
                performHapticFeedbackAsync(view, i11);
            }
        } else {
            Log.e("HapticCompat", "Unexpected haptic version: " + str);
        }
    }
}
