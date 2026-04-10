package Vi;

import Ih.m;
import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final C0126a b = new C0126a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputMethodManager f9466a;

    /* JADX INFO: renamed from: Vi.a$a, reason: collision with other inner class name */
    public class C0126a extends m<a> {
        @Override // Ih.m
        public final Object a(Context context) {
            a aVar = new a();
            aVar.f9466a = (InputMethodManager) context.getApplicationContext().getSystemService("input_method");
            return aVar;
        }
    }
}
