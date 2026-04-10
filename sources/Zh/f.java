package Zh;

import Zh.h;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f10637a;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public f(h.a aVar, h.b bVar) {
        this.f10637a = aVar;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    @NonNull
    public final WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        return this.f10637a.onApplyWindowInsets(view, windowInsetsCompat);
    }
}
