package gh;

import android.os.SystemClock;
import android.view.View;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;

/* JADX INFO: renamed from: gh.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC2655b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22292a;
    public final CamXAdapter.BaseViewHolder.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22293c;

    public ViewOnClickListenerC2655b(long j10, CamXAdapter.BaseViewHolder.a aVar) {
        this.f22292a = j10;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v2) {
        l.f(v2, "v");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f22293c > this.f22292a) {
            this.f22293c = jElapsedRealtime;
            this.b.invoke(v2);
        }
    }
}
