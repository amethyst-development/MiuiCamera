package A;

import P9.n;
import V3.InterfaceC1069f0;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.ui.CardImageView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.xiaomi.milive.data.MusicItem;
import java.io.File;

/* JADX INFO: renamed from: A.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0645x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f420a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f421c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC0645x(int i10, Object obj, Object obj2, Object obj3) {
        this.f420a = i10;
        this.b = obj;
        this.f421c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [P9.l, T] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f420a) {
            case 0:
                ActivityBase activityBase = (ActivityBase) this.b;
                CardImageView cardImageView = activityBase.f11996o0;
                Rect rect = (Rect) this.f421c;
                cardImageView.setMaxWidth(rect.width());
                activityBase.f11996o0.setMaxHeight(rect.height());
                activityBase.f11996o0.setImageBitmap((Bitmap) this.d);
                activityBase.f11996o0.setVisibility(0);
                activityBase.f11996o0.animate().alpha(1.0f).setDuration(30L).setListener(activityBase.f11969R0);
                break;
            case 1:
                ?? r02 = P9.r.this.b;
                v9.b bVar = (v9.b) this.f421c;
                bVar.f29164r = r02;
                bVar.b = r02 instanceof P9.g ? 2 : 1;
                P9.o oVar = (P9.o) this.d;
                if (!oVar.f7738G) {
                    oVar.f7746P = r02;
                }
                n.e.f7730a.j(bVar);
                break;
            case 2:
                Qc.a aVar = (Qc.a) this.b;
                aVar.getClass();
                String json = C0555e3.f292a.toJson((double[]) this.f421c);
                MusicItem musicItem = (MusicItem) this.d;
                String str = musicItem.baseArchivesFolder;
                if (TextUtils.isEmpty(str)) {
                    String str2 = Oc.a.f6186g;
                    File file = new File(str2);
                    if (!file.exists()) {
                        Log.d("AudioExtractor", O.b("mkdirs: ", file.mkdirs()), new Object[0]);
                    }
                    str = str2;
                }
                StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
                sbG.append(musicItem.f15870id);
                sbG.append(".txt");
                String string = sbG.toString();
                musicItem.setSoundFramePath(string);
                Xb.t.o(new File(string), json);
                aVar.f8044c.remove(musicItem.getName());
                break;
            case 3:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$inputFormatChanged$2((Format) this.f421c, (DecoderReuseEvaluation) this.d);
                break;
            case 4:
                ((CrashlyticsCore) this.b).lambda$setCustomKey$5((String) this.f421c, (String) this.d);
                break;
            default:
                ((CosmeticMirrorModule) this.b).lambda$previewCallback$13((InterfaceC1069f0) this.f421c, (Bitmap) this.d);
                break;
        }
    }
}
