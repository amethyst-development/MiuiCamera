package I2;

import A.N2;
import H2.g;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.ActivityResultCallback;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.TemplateMakeups2Fragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmBackgroundPreference;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.offline.ProgressiveDownloader;
import com.google.android.exoplayer2.source.ProgressiveMediaExtractor;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicLocal;
import hf.C2712j;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import lc.C2901c;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import n9.I;
import rb.b;
import xc.C3634a;
import yc.C3719a;
import zc.C3778g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements ActivityResultCallback, VisualCheckGroup.b, ObservableOnSubscribe, BaseImageTextAdapter.a, CinePopupConnectView.ClickEventListener, ListenerSet.Event, CacheWriter.ProgressListener, ProgressiveMediaExtractor.Factory, C2901c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3681a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.beauty.TemplateMakeups2Fragment.Bi():com.android.camera.fragment.beauty.BaseImageTextAdapter$a, com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment.<init>():void, com.android.camera.fragment.watermark.wmSettingV2.preference.WmBackgroundPreference.onBindViewHolder(androidx.preference.PreferenceViewHolder):void, com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView.initListener():void, com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector.notifySeekStarted():void, com.google.android.exoplayer2.offline.ProgressiveDownloader.<init>(com.google.android.exoplayer2.MediaItem, com.google.android.exoplayer2.upstream.cache.CacheDataSource$Factory, java.util.concurrent.Executor):void, com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory.<init>(com.google.android.exoplayer2.upstream.DataSource$Factory, com.google.android.exoplayer2.extractor.ExtractorsFactory):void, rb.b.v():void] */
    public /* synthetic */ q(Object obj) {
        this.f3681a = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    @Override // miuix.visual.check.VisualCheckGroup.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        String strSubstring;
        String strN;
        C3634a c3634a;
        String str;
        I i11;
        WmBackgroundPreference wmBackgroundPreference = (WmBackgroundPreference) this.f3681a;
        C3719a.C0452a c0452a = wmBackgroundPreference.d.get(Integer.valueOf(i10));
        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
        if (bVarA != null) {
            kotlin.jvm.internal.l.c(c0452a);
            I i12 = bVarA.f18248f;
            String str2 = c0452a.f30386a;
            i12.t(str2);
            uc.v vVarL = bVarA.l();
            vVarL.getClass();
            for (Ac.a aVar : vVarL.q()) {
                kotlin.jvm.internal.l.d(aVar, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmLayout");
                String strConcat = "@background=".concat(str2);
                kotlin.jvm.internal.l.f(strConcat, "<set-?>");
                ((C3778g) aVar).f30714q = strConcat;
            }
        }
        Log.d("WmBackgroundPreference", N2.g("setOnCheckedChangeListener: ", c0452a != null ? c0452a.f30386a : null), new Object[0]);
        C3012E c3012e = C3012E.f26691a;
        com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
        String strB = (bVarA2 == null || (i11 = bVarA2.f18248f) == null) ? null : i11.b();
        Integer numValueOf = (c0452a == null || (str = c0452a.f30389g.get(0)) == null) ? null : Integer.valueOf(Color.parseColor(str));
        String strN2 = strB != null ? Cg.m.N(strB, "userData/current/signature", "userData/resource/signature") : null;
        if (strN2 != null) {
            strSubstring = strN2.substring(Cg.p.a0(strN2, '/', 0, 6) + 1);
            kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        if (numValueOf != null && -16777216 == numValueOf.intValue()) {
            strN = strSubstring != null ? Cg.m.N(strSubstring, "white", "black") : null;
        } else if (strSubstring != null) {
            strN = Cg.m.N(strSubstring, "black", "white");
        }
        if (strB != null) {
            if (Cg.p.Q(strB, "userData/current/signature", false)) {
                com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
                if (bVarA3 != null) {
                    bVarA3.L("userData/current/signature/" + ((Object) strN), false);
                }
            } else if (numValueOf != null && -16777216 == numValueOf.intValue()) {
                com.xiaomi.cam.watermark.b bVarA4 = c3012e.a();
                if (bVarA4 != null) {
                    com.xiaomi.cam.watermark.b bVarA5 = c3012e.a();
                    bVarA4.L(bVarA5 != null ? bVarA5.s(false) : null, false);
                }
            } else {
                com.xiaomi.cam.watermark.b bVarA6 = c3012e.a();
                if (bVarA6 != null) {
                    com.xiaomi.cam.watermark.b bVarA7 = c3012e.a();
                    bVarA6.L(bVarA7 != null ? bVarA7.s(true) : null, false);
                }
            }
        }
        InterfaceC0884a interfaceC0884a = wmBackgroundPreference.f15221c;
        if (interfaceC0884a != null) {
            interfaceC0884a.T4(true);
        }
        com.xiaomi.cam.watermark.b bVarA8 = c3012e.a();
        if (bVarA8 != null) {
            bVarA8.H();
        }
        com.xiaomi.cam.watermark.b bVarA9 = c3012e.a();
        if (bVarA9 == null || (c3634a = bVarA9.l().f28812c) == null) {
            return;
        }
        G4.a.h(c0452a != null ? c0452a.f30386a : null, c3634a.a());
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory.a(com.google.android.exoplayer2.extractor.ExtractorsFactory, com.google.android.exoplayer2.analytics.PlayerId):com.google.android.exoplayer2.source.ProgressiveMediaExtractor */
    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return ProgressiveMediaSource.Factory.lambda$new$0((ExtractorsFactory) this.f3681a, playerId);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        TemplateMakeups2Fragment.Hi((TemplateMakeups2Fragment) this.f3681a, view);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.os.Parcelable */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((b.c) this.f3681a).onSuccess((Void) parcelable);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onSeekStarted((AnalyticsListener.EventTime) this.f3681a);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        int i10 = WmSettingFragment.f15131B0;
        WmSettingFragment wmSettingFragment = (WmSettingFragment) this.f3681a;
        wmSettingFragment.getClass();
        q3.b bVarJ = q3.b.j();
        bVarJ.b = q3.b.h(wmSettingFragment.getContext());
        bVarJ.i();
        if (q3.b.j().b) {
            com.android.camera.data.data.o.F0(true);
            q3.b.j().f(true);
            Context context = wmSettingFragment.requireContext();
            kotlin.jvm.internal.l.f(context, "context");
            wmSettingFragment.f15146q0 = N3.d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
            wmSettingFragment.zi();
            com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
            if (bVarA != null ? bVarA.l().f28812c.f30045k.contains("preview") : false) {
                g.c.f3288a.d();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
    public void onProgress(long j10, long j11, long j12) {
        ((ProgressiveDownloader) this.f3681a).onProgress(j10, j11, j12);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView.a(com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView, int, boolean, boolean, boolean):void */
    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView.ClickEventListener
    public void onStartBtnClick(int i10, boolean z4, boolean z7, boolean z10) {
        ((CinePopupView) this.f3681a).lambda$initListener$0(i10, z4, z7, z10);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        FragmentActivity activity = ((FragmentMusicLocal) this.f3681a).getActivity();
        if (activity == null || activity.getApplicationContext() == null) {
            return;
        }
        Qc.w.b();
        Context applicationContext = activity.getApplicationContext();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = applicationContext.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "date_added DESC");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                MusicItem musicItem = new MusicItem();
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                musicItem.setName(string == null ? "" : string);
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("artist"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                musicItem.setMusicPath(string3 != null ? string3 : "");
                long j10 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("duration"));
                musicItem.setDuration(j10);
                musicItem.setMusicId(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")));
                musicItem.setAlbumId(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("album_id")));
                String musicPath = musicItem.getMusicPath();
                String string4 = Paths.get(musicPath, new String[0]).normalize().toString();
                Log.v("MusicUtils", "getMusicListFromLocalAudioMedia E， path " + musicPath + ", validPath " + string4);
                String strJ = C2712j.J(new File(string4));
                if (Qc.w.f8084f.contains(strJ) && musicItem.getDuration() >= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS && Xb.t.f(new File(musicItem.getMusicPath())) >= 20480) {
                    musicItem.setFormat(strJ);
                    musicItem.setState(7);
                    musicItem.setThumbnailRes(Qc.w.f8086h[(int) (Math.random() * 3.0d)]);
                    musicItem.setSoundFramePath(Oc.a.f6186g + musicItem.f15870id + ".txt");
                    arrayList.add(musicItem);
                    Log.d("LiveMusicInfo", string + ", " + string2 + ", " + string3 + ", " + j10 + ", uri = " + cursorQuery.getNotificationUri(), new Object[0]);
                }
            }
            cursorQuery.close();
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }
}
