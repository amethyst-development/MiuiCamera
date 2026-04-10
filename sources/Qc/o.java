package Qc;

import android.os.IInterface;
import android.os.ResultReceiver;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.StopAdvertisingOptions;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements ObservableOnSubscribe, ListenerSet.Event, d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8070a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8071c;

    public /* synthetic */ o(Object obj, Object obj2, Object obj3) {
        this.f8070a = obj;
        this.b = obj2;
        this.f8071c = obj3;
    }

    @Override // com.xiaomi.continuity.netbus.d.e
    public void a(IInterface iInterface) {
        NetBusManager netBusManager = (NetBusManager) this.f8070a;
        ((com.xiaomi.continuity.netbus.c) iInterface).H(netBusManager.f18635c, netBusManager.d, (StopAdvertisingOptions) this.b, (ResultReceiver) this.f8071c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onAudioInputFormatChanged$5((AnalyticsListener.EventTime) this.f8070a, (Format) this.b, (DecoderReuseEvaluation) this.f8071c, (AnalyticsListener) obj);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((FragmentMusicRecommend) this.f8070a).f19238n.startAndGetDownloadDisposable((MusicItem) this.b, (FragmentActivity) ((WeakReference) this.f8071c).get(), observableEmitter, true);
    }
}
