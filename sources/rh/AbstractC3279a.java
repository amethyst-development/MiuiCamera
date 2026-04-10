package rh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: renamed from: rh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3279a implements qh.d {
    public static boolean h(Context context) {
        return (context instanceof AppCompatActivity) && ((AppCompatActivity) context).b.q();
    }

    public abstract boolean a();

    public abstract View b();

    public abstract ViewGroup.LayoutParams c();

    public abstract void d();

    public abstract void e();

    @SuppressLint({"ClickableViewAccessibility"})
    public abstract void f(View view, boolean z4);

    public abstract boolean g();

    public abstract void i();

    public abstract ViewGroup j(View view, boolean z4);

    public abstract void k(boolean z4);

    public abstract void l(boolean z4);

    public abstract void m(qh.e eVar);

    public abstract boolean n();

    public abstract void o();
}
