package Qc;

import A.H;
import A.P1;
import A3.C0665b0;
import A3.C0737w0;
import S3.g;
import android.view.View;
import c4.AbstractC1425b;
import com.android.camera.R;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import lc.C2901c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements ObservableOnSubscribe, ListenerSet.Event, DefaultTrackSelector.TrackInfo.Factory, d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8059a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f8059a = obj;
        this.b = obj2;
    }

    public void a(int i10, View view) {
        FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) this.f8059a;
        boolean z4 = fragmentLiveBaseMusic.f19197k.f8094j == 11;
        Optional<U> map = Rc.h.impl().map(new C0737w0(11));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            return;
        }
        MusicItem musicItem = w.f8083c;
        int id2 = view.getId();
        List list = (List) this.b;
        switch (id2) {
            case R.id.music_cover_layout /* 2131428828 */:
                LogU.i(fragmentLiveBaseMusic.Zc(), "onClick: cover_layout");
                MusicItem musicItem2 = (MusicItem) list.get(i10);
                if (!fragmentLiveBaseMusic.wc(musicItem2)) {
                    MusicItem musicItem3 = fragmentLiveBaseMusic.f19194h;
                    if (musicItem3 == null || !musicItem3.equals(musicItem2)) {
                        fragmentLiveBaseMusic.We(musicItem2);
                    } else if (!z4) {
                        fragmentLiveBaseMusic.We(musicItem2);
                    } else {
                        fragmentLiveBaseMusic.rf();
                    }
                    break;
                }
                break;
            case R.id.music_cut /* 2131428829 */:
                LogU.i(fragmentLiveBaseMusic.Zc(), "onClick: music_cut");
                MusicItem musicItem4 = (MusicItem) list.get(i10);
                g.a.f8386a.d(Rc.i.class).ifPresent(new H(24));
                if (!((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(bool)).booleanValue() || !musicItem4.equals(musicItem)) {
                    musicItem = musicItem4;
                }
                fragmentLiveBaseMusic.e.removeCallbacksAndMessages(null);
                Rc.h.impl().ifPresent(new P1(musicItem, 8));
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_milive_music";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("edit_music", "attr_feature_name");
                iVar.d();
                break;
            case R.id.music_favorite /* 2131428836 */:
                LogU.i(fragmentLiveBaseMusic.Zc(), "onClick: music_favorite");
                Bg.l.u(Schedulers.io(), new F1.j(1));
                Ib.i iVar2 = new Ib.i();
                iVar2.f3746a = "key_milive_music";
                Ib.g gVar2 = new Ib.g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("like_music", "attr_feature_name");
                iVar2.d();
                break;
            default:
                LogU.i(fragmentLiveBaseMusic.Zc(), "onClick: music_layout");
                fragmentLiveBaseMusic.f19198l = 0L;
                MusicItem musicItem5 = (MusicItem) list.get(i10);
                if (!fragmentLiveBaseMusic.wc(musicItem5)) {
                    if (!musicItem5.equals(musicItem)) {
                        w.f8083c = null;
                    }
                    MusicItem musicItem6 = fragmentLiveBaseMusic.f19194h;
                    if (musicItem6 != null && musicItem6.equals(musicItem5) && z4) {
                        fragmentLiveBaseMusic.rf();
                        Rc.a.impl().ifPresent(new c(0));
                        w.f8082a = null;
                        w.b = 0;
                        com.android.camera.data.data.s.e(0L, null, null);
                    } else {
                        fragmentLiveBaseMusic.We(musicItem5);
                        Ib.i iVar3 = new Ib.i();
                        iVar3.f3746a = "key_milive_music";
                        Ib.g gVar3 = new Ib.g();
                        gVar3.f3742a = new LinkedHashMap();
                        gVar3.b = new LinkedHashMap();
                        gVar3.e = new LinkedHashMap();
                        iVar3.b = gVar3;
                        String name = musicItem5.getName();
                        long duration = musicItem5.getDuration();
                        String str = Oc.a.f6196q.get(Integer.valueOf(fragmentLiveBaseMusic.getType()));
                        if (str == null) {
                            str = "";
                        }
                        iVar3.a(new U4.a(name, duration, str));
                        iVar3.d();
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.b;
        ((NetBusManager) this.f8059a).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectVideoTrack$2((DefaultTrackSelector.Parameters) this.f8059a, (int[]) this.b, i10, trackGroup, iArr);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.f8059a, (TrackSelectionParameters) this.b);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        AbstractC1425b abstractC1425b = (AbstractC1425b) this.f8059a;
        abstractC1425b.f11659a = observableEmitter;
        abstractC1425b.f(abstractC1425b, AbstractC1425b.b((Class) this.b));
    }
}
