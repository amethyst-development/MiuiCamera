package Oc;

import A.X3;
import Te.a;
import com.xiaomi.Video2GifEditer.EffectType;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoClip;
import com.xiaomi.milive.data.LiveWorkspaceItem;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6197a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6198c;

    public /* synthetic */ b(Object obj, boolean z4, int i10) {
        this.f6197a = i10;
        this.f6198c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6197a) {
            case 0:
                c cVar = (c) this.f6198c;
                if (cVar.f6216u != null) {
                    XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                    xmsTimeline.stop();
                    for (int i10 = 0; i10 < cVar.f6216u.size(); i10++) {
                        XmsVideoClip videoClip = cVar.f6213r.getVideoClip(i10);
                        if (videoClip != null) {
                            if (this.b) {
                                videoClip.removeAllEffect();
                            } else {
                                videoClip.appendAudioEffect("audio.mute", "");
                            }
                        }
                    }
                    xmsTimeline.reconnect();
                    break;
                }
                break;
            case 1:
                ((LiveWorkspaceItem) this.f6198c).lambda$removeSelf$1(this.b);
                break;
            default:
                gd.g gVar = (gd.g) this.f6198c;
                if (this.b) {
                    gVar.f22256p |= 8;
                    long jB = gd.g.b(EffectType.SetptsExtFilter);
                    gVar.f22255o = jB;
                    if (jB != 0) {
                        gVar.a(jB, gVar.f22252l);
                    }
                } else {
                    gVar.f22256p &= -9;
                    long j10 = gVar.f22255o;
                    if (j10 != 0) {
                        gVar.j(j10, gVar.f22252l);
                        gVar.f22255o = 0L;
                    }
                }
                gVar.f22264y.post(new X3(gVar, 23));
                break;
        }
    }
}
