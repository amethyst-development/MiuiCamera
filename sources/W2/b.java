package W2;

import com.android.camera.log.Log;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9780a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.b = obj;
        this.f9780a = i10;
    }

    public void a(boolean z4) {
        c cVar = (c) this.b;
        if (z4) {
            Log.d("DialogFontMenu", "download resource allowed", new Object[0]);
            cVar.f9782g.b(cVar.f9787l.get(this.f9780a));
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$62((AnalyticsListener.EventTime) this.b, this.f9780a, (AnalyticsListener) obj);
    }
}
