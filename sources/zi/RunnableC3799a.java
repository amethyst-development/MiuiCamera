package zi;

import android.view.View;

/* JADX INFO: renamed from: zi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RunnableC3799a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f30805a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f30806c;

    public /* synthetic */ RunnableC3799a(int i10, float f10, View view) {
        this.f30805a = view;
        this.b = i10;
        this.f30806c = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3800b.a(this.b, this.f30806c, this.f30805a);
    }
}
