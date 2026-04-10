package e8;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: e8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C2263b implements InterfaceC2262a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<TextView> f21654a;

    public C2263b(WeakReference<TextView> weakReference) {
        this.f21654a = weakReference;
    }

    @Override // e8.InterfaceC2262a
    public final void f(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.f21654a.get()) == null) {
            return;
        }
        textView.setText(str);
    }
}
