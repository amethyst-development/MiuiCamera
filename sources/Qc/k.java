package Qc;

import android.view.View;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.milive.music.FragmentMusicPopup;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8066a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8067c;

    public /* synthetic */ k(Object obj, boolean z4, int i10) {
        this.f8066a = i10;
        this.f8067c = obj;
        this.b = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EffectMediaPlayer effectMediaPlayer;
        boolean z4;
        float f10;
        switch (this.f8066a) {
            case 0:
                ((FragmentMusicPopup) this.f8067c).f19228i.setChecked(this.b && w.d);
                break;
            case 1:
                gd.g gVar = (gd.g) this.f8067c;
                if (Tc.t.a(gVar.f22262w) && (effectMediaPlayer = gVar.f22251k) != null) {
                    effectMediaPlayer.ResumePreView();
                    if (!this.b) {
                        gVar.k(false);
                    }
                } else {
                    gVar.h();
                }
                break;
            default:
                rh.h hVar = (rh.h) this.f8067c;
                if (hVar.f28056t) {
                    qh.e eVar = hVar.f28046j;
                    if (eVar == null ? true : eVar.i()) {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
                boolean z7 = this.b;
                if (z4) {
                    qh.e eVar2 = hVar.f28046j;
                    if (eVar2 != null) {
                        eVar2.e(hVar.f28040a);
                    }
                    View view = hVar.e;
                    if (view == null) {
                        view = hVar.d;
                    }
                    int height = ((hVar.f28042f.getHeight() - view.getHeight()) / 2) + view.getHeight();
                    IStateStyle iStateStyleState = Folme.useAt(view).state();
                    ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
                    iStateStyleState.setTo(viewProperty, Integer.valueOf(height)).to(viewProperty, 0, qh.c.c(1));
                    Eh.a.i(hVar.f28041c);
                    hVar.f28047k = z7 ? 0.3f : 0.6f;
                    f10 = 0.0f;
                } else {
                    float f11 = z7 ? 0.3f : 0.6f;
                    hVar.f28047k = f11;
                    f10 = f11;
                }
                hVar.f28041c.setAlpha(f10);
                break;
        }
    }
}
