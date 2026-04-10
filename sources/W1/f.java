package W1;

import A.P;
import A.S;
import Xb.C1116f;
import Xb.t;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.log.Log;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.C;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.onetrack.util.ab;
import f0.C2308j;
import hf.C2712j;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import lc.C2901c;
import r2.C3211a;
import r2.g;
import rb.b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements BaseDialogFragment.a, SynchronizationGuard.CriticalSection, Continuation, OnExecuteListener, C2901c.a, g.b, ObservableOnSubscribe, FlowableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f9765a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.E2.run():void, com.android.camera.fragment.clone.FragmentCloneProcess.vc(boolean):void, com.android.camera.fragment.music.FragmentLiveMusicPager.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View, com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader.createMetricsEvent(com.google.android.datatransport.runtime.backends.TransportBackend):com.google.android.datatransport.runtime.EventInternal, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.submitTaskOnSuccess(java.util.concurrent.Callable<com.google.android.gms.tasks.Task<T>>, com.google.android.gms.tasks.SuccessContinuation<T, R>):com.google.android.gms.tasks.Task<R>, r2.e.a():r2.g$a, rb.b.x():void, ya.f.k():void] */
    public /* synthetic */ f(Object obj) {
        this.f9765a = obj;
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((b.e) this.f9765a).b(i10, str);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((ClientHealthMetricsStore) this.f9765a).loadClientMetrics();
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        hd.f fVar = (hd.f) this.f9765a;
        fVar.getClass();
        ArrayList<AvatarItem> arrayListG = Gd.d.f3091h.g();
        ArrayList arrayListB = od.a.b.b();
        AvatarItem avatarItem = (AvatarItem) fVar.f22474s.a(1);
        int iIndexOf = arrayListG.indexOf(avatarItem);
        if (iIndexOf != -1) {
            nd.e eVar = fVar.f22447e0;
            eVar.f26768o = iIndexOf;
            eVar.e = eVar.f26758c.b(iIndexOf);
        } else if (!arrayListB.contains(avatarItem)) {
            return;
        } else {
            fVar.f22447e0.b(avatarItem);
        }
        fVar.G();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        ((FragmentCloneProcess) this.f9765a).f13891m0 = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter it) {
        ya.f fVar = (ya.f) this.f9765a;
        kotlin.jvm.internal.l.f(it, "it");
        fVar.f30346n = it.serialize();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submitTaskOnSuccess$4((Callable) this.f9765a, task);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        C2308j c2308j = (C2308j) this.f9765a;
        int valueSelectedDrawable = c2308j.getValueSelectedDrawable(i10);
        boolean z4 = !c2308j.D();
        String valueDisplayStringNotFromResource = c2308j.getValueDisplayStringNotFromResource(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = valueSelectedDrawable;
        c3211a.b = 0;
        c3211a.f27803c = R.string.f17;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = valueDisplayStringNotFromResource;
        c3211a.f27808j = z4;
        c3211a.f27809k = true;
        return c3211a;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        String[] strArr;
        String str;
        int i10;
        String str2;
        String str3;
        int i11;
        FragmentActivity activity = ((FragmentLiveMusicPager) this.f9765a).getActivity();
        if (activity == null || activity.getApplicationContext() == null) {
            return;
        }
        boolean zN = C1116f.n(activity.getIntent());
        String str4 = Oc.a.f6186g;
        Context applicationContext = activity.getApplicationContext();
        String[] strArr2 = s2.j.f28144a;
        ArrayList arrayList = new ArrayList();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        File file = new File(str4);
        String string = applicationContext.getResources().getString(R.string.fpq);
        boolean z4 = C3594c.f29867m;
        if (z4) {
            strArr = s2.j.b;
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            strArr = s2.j.f28144a;
        }
        if (z4) {
            str = ".aac";
        } else {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            str = ".mp3";
        }
        if (file.listFiles() != null) {
            int i12 = 0;
            for (int length = strArr.length; i12 < length; length = i11) {
                String strG = androidx.concurrent.futures.a.g(strArr[i12], str);
                File file2 = new File(androidx.concurrent.futures.a.g(str4, strG));
                if (file2.exists()) {
                    s2.f fVar = new s2.f();
                    str2 = str4;
                    mediaMetadataRetriever.setDataSource(file2.getAbsolutePath());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(7);
                    if (strExtractMetadata == null) {
                        str3 = string;
                        strExtractMetadata = S.i(strG, 4, 0);
                    } else {
                        str3 = string;
                    }
                    fVar.b = strExtractMetadata;
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(1);
                    if (strExtractMetadata2 == null) {
                        i11 = length;
                        strExtractMetadata2 = P.f(new StringBuilder(), Oc.a.f6186g, strExtractMetadata, FUMediaConstants.IMAGE_FORMAT_JPG);
                    } else {
                        i11 = length;
                    }
                    fVar.f28134h = strExtractMetadata2;
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(2);
                    if (strExtractMetadata3 == null) {
                        strExtractMetadata3 = str3;
                    }
                    fVar.f28130a = strExtractMetadata3;
                    long j10 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                    fVar.e = j10;
                    fVar.f28132f = s2.j.a(j10);
                    fVar.f28133g = file2.getAbsolutePath();
                    arrayList.add(fVar);
                    Log.d("LiveMusicInfo", fVar.f28130a + ", " + fVar.b + ", " + fVar.f28133g + ab.b + fVar.f28134h + ab.b + fVar.e, new Object[0]);
                } else {
                    str2 = str4;
                    str3 = string;
                    i11 = length;
                }
                i12++;
                str4 = str2;
                string = str3;
            }
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Exception e) {
            Log.e("MusicUtils", S.h(e, new StringBuilder("getMusicListFromLocalFolder: ")), new Object[0]);
        }
        if (!zN) {
            Context applicationContext2 = activity.getApplicationContext();
            ArrayList arrayList2 = new ArrayList();
            Cursor cursorQuery = applicationContext2.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "date_added DESC");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    s2.f fVar2 = new s2.f();
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                    fVar2.b = string2 == null ? "" : string2;
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("artist"));
                    fVar2.f28130a = string3 == null ? "" : string3;
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    fVar2.f28133g = string4 != null ? string4 : "";
                    long j11 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("duration"));
                    fVar2.e = j11;
                    fVar2.f28132f = s2.j.a(j11);
                    fVar2.d = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("album_id"));
                    fVar2.f28131c = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                    String str5 = fVar2.f28133g;
                    String string5 = Paths.get(str5, new String[0]).normalize().toString();
                    Log.v("MusicUtils", "getMusicListFromLocalAudioMedia E， path " + str5 + ", validPath " + string5);
                    String strJ = C2712j.J(new File(string5));
                    if (s2.j.d.contains(strJ) && fVar2.e >= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS && t.f(new File(fVar2.f28133g)) >= 20480) {
                        fVar2.f28135i = strJ;
                        arrayList2.add(fVar2);
                        Log.d("LiveMusicInfo", string2 + ", " + string3 + ", " + string4 + ", " + j11 + ", uri = " + cursorQuery.getNotificationUri(), new Object[0]);
                    }
                }
                i10 = 0;
                cursorQuery.close();
            } else {
                i10 = 0;
            }
            arrayList.addAll(i10, arrayList2);
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }
}
