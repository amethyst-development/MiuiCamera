package Zh;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    public interface a {
        WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat);
    }

    public static void a(@NonNull ViewGroup viewGroup, @NonNull a aVar) {
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new f(aVar, new b(ViewCompat.getPaddingStart(viewGroup), viewGroup.getPaddingTop(), ViewCompat.getPaddingEnd(viewGroup), viewGroup.getPaddingBottom())));
        if (ViewCompat.isAttachedToWindow(viewGroup)) {
            ViewCompat.requestApplyInsets(viewGroup);
        } else {
            viewGroup.addOnAttachStateChangeListener(new g());
        }
    }

    public static void b(@NonNull View view, @NonNull Rect rect) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        rect.set(i10, iArr[1], view.getWidth() + i10, view.getHeight() + iArr[1]);
    }

    public static boolean c(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static boolean d(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        return Build.VERSION.SDK_INT >= 30 ? configuration.isNightModeActive() : (configuration.uiMode & 48) == 32;
    }

    public static void e(ViewGroup viewGroup, View view, int i10, int i11, int i12, int i13) {
        boolean zC = c(viewGroup);
        int width = viewGroup.getWidth();
        int i14 = zC ? width - i12 : i10;
        if (zC) {
            i12 = width - i10;
        }
        view.layout(i14, i11, i12, i13);
    }

    public static void f(int i10, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10638a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10639c;
        public int d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(View view) {
            this.f10638a = ViewCompat.getPaddingStart(view);
            this.b = view.getPaddingTop();
            this.f10639c = ViewCompat.getPaddingEnd(view);
            this.d = view.getPaddingBottom();
        }

        public b(int i10, int i11, int i12, int i13) {
            this.f10638a = i10;
            this.b = i11;
            this.f10639c = i12;
            this.d = i13;
        }
    }
}
