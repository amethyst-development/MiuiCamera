package A3;

import A.C0594m2;
import c2.C1416a;
import com.android.camera.fragment.film.FragmentFilmGallery;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import io.reactivex.CompletableEmitter;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f564a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f564a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.milive.music.FragmentMusicRecommend.Yf(com.xiaomi.milive.music.FragmentMusicRecommend, java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f564a) {
            case 0:
                Q0 q02 = (Q0) obj2;
                q02.getClass();
                if (((Boolean) obj).booleanValue()) {
                    q02.vb();
                }
                break;
            case 1:
                List list = (List) obj;
                B3.b bVar = (B3.b) obj2;
                AtomicBoolean atomicBoolean = bVar.f1064f;
                if (atomicBoolean.compareAndSet(false, true)) {
                    boolean z4 = B3.b.f1061g;
                    long jCurrentTimeMillis = z4 ? System.currentTimeMillis() : 0L;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((B3.d) bVar.b.get(((Integer) it.next()).intValue())).b();
                    }
                    if (z4) {
                        Log.d("ASDInterceptorChain", C0594m2.d(jCurrentTimeMillis, new StringBuilder("consumeResultOnMainThread : ")), new Object[0]);
                    }
                    atomicBoolean.compareAndSet(true, false);
                    break;
                }
                break;
            case 2:
                int i10 = SignatureByHandActivity.f15266p;
                ((N2.d) obj2).invoke(obj);
                break;
            case 3:
                Log.e("MiCamera2", A.X.j((Throwable) obj, new StringBuilder("switchToOffline: ")), new Object[0]);
                OfflineSessionManager.getInstance().setSwitchToOffline(!OfflineSessionManager.getInstance().isSessionOffline());
                ((CompletableEmitter) obj2).onComplete();
                break;
            case 4:
                FragmentMusicRecommend.Yf((FragmentMusicRecommend) obj2, (Throwable) obj);
                break;
            case 5:
                FragmentLiveTemplate.Yf((FragmentLiveTemplate) obj2, (Throwable) obj);
                break;
            case 6:
                FragmentFilmGallery fragmentFilmGallery = (FragmentFilmGallery) obj2;
                fragmentFilmGallery.e = (C1416a) obj;
                fragmentFilmGallery.Yf();
                break;
            case 7:
                ((O1.h) obj2).invoke(obj);
                break;
            default:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                m3.n nVar = (m3.n) obj2;
                nVar.getClass();
                String str = m3.n.f24038g;
                Log.d(str, "initSecondLoader load start", new Object[0]);
                aVar.h(nVar.a(aVar));
                aVar.d(false);
                Log.d(str, "initSecondLoader load end", new Object[0]);
                break;
        }
    }
}
