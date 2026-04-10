package miuix.appcompat.app;

import oh.C3113a;
import rh.AbstractC3279a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24693a;
    public final /* synthetic */ AppCompatActivity b;

    public /* synthetic */ j(AppCompatActivity appCompatActivity, int i10) {
        this.f24693a = i10;
        this.b = appCompatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity appCompatActivity = this.b;
        switch (this.f24693a) {
            case 0:
                int i10 = AppCompatActivity.d;
                xh.c.a(appCompatActivity.getResources(), appCompatActivity.findViewById(C3113a.h.search_mode_stub), appCompatActivity.f24584c);
                break;
            default:
                AbstractC3279a abstractC3279a = appCompatActivity.b.f24702e0;
                if (abstractC3279a != null) {
                    abstractC3279a.o();
                }
                break;
        }
    }
}
