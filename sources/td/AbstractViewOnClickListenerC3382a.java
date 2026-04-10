package td;

import android.view.View;

/* JADX INFO: renamed from: td.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractViewOnClickListenerC3382a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28538a = 0;
    public int b = -1;

    public abstract void a();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int id2 = view.getId();
        if (this.b != id2) {
            this.b = id2;
            this.f28538a = jCurrentTimeMillis;
            a();
        } else if (jCurrentTimeMillis - this.f28538a >= 1000) {
            this.f28538a = jCurrentTimeMillis;
            a();
        }
    }
}
