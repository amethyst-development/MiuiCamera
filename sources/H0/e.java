package H0;

import L3.l;
import android.os.SystemClock;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import j3.C2791b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import l4.E;
import l4.j;
import p4.C3134a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ObservableOnSubscribe, VideoBase.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3252a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f3252a = obj;
        this.b = obj2;
    }

    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        ((ProRecModule) this.f3252a).lambda$getTagsListener$9((VideoBase.e) this.b, list);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        f fVar = (f) this.f3252a;
        fVar.getClass();
        StringBuilder sb2 = new StringBuilder("stopRecorder: ");
        a aVar = (a) this.b;
        sb2.append(aVar.toString());
        Log.d("MultiRecorderManager", sb2.toString(), new Object[0]);
        Log.d("MiRecorder", "stop: ", new Object[0]);
        if (aVar.f3243i) {
            aVar.f3243i = false;
            aVar.f3244j = false;
            try {
                aVar.b.m(null);
                aVar.b.b(null);
                aVar.b.stop();
            } catch (RuntimeException unused) {
                Log.e("MiRecorder", "failed to stop media recorder", new Object[0]);
                Optional.ofNullable(((BaseModule) DualVideoRecordModule.this).mCallback).ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(1));
                if (aVar.e != null) {
                    new File(aVar.e).delete();
                    aVar.e = null;
                    l.g().a(L3.a.f4661R0, 2000L, new String[0]);
                }
            }
        }
        aVar.f3245k = (SystemClock.uptimeMillis() - aVar.f3246l) + aVar.f3245k;
        Log.d("MiRecorder", "save: " + aVar.e, new Object[0]);
        if (aVar.e != null) {
            aVar.f3247m.j(System.currentTimeMillis());
            int iB = r9.d.b();
            C3134a c3134a = aVar.f3247m;
            j jVar = fVar.b;
            if (jVar != null) {
                ArrayList arrayList = new ArrayList();
                if (M0.f.f().f5072a.stream().anyMatch(new M0.c(0))) {
                    arrayList.add(new C2791b.a("com.xiaomi.duo_video_remote", null, C2791b.b(30)));
                } else {
                    arrayList.add(new C2791b.a("com.xiaomi.duo_video", null, C2791b.b(30)));
                }
                Log.w("RecorderUtil", "saveVideo: videoUri=" + c3134a.f27439a + " isFinal=true", new Object[0]);
                E.a aVar2 = new E.a();
                aVar2.f23475s = null;
                aVar2.f23480x = arrayList;
                aVar2.f23509a = c3134a.f27439a;
                aVar2.f23476t = c3134a.d;
                aVar2.f23477u = true;
                aVar2.f23478v = false;
                aVar2.f23517l = aVar.f3241g;
                aVar2.f23479w = iB;
                jVar.e(aVar2.a(), false);
            } else {
                Log.w("RecorderUtil", "saveVideo: failed to save " + c3134a.f27439a, new Object[0]);
            }
        }
        aVar.b();
        observableEmitter.onNext(1);
    }
}
