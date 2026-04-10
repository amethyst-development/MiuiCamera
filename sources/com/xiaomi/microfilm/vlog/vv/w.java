package com.xiaomi.microfilm.vlog.vv;

import android.content.Context;
import android.graphics.Rect;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import com.google.android.play.core.splitinstall.SplitInstallHelper;
import com.xiaomi.mediaprocess.EffectMediaPlayer;
import com.xiaomi.mediaprocess.EffectNotifier;
import com.xiaomi.mediaprocess.MediaEffectGraph;
import com.xiaomi.vlog.SystemUtil;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements B5.a, TextureVideoView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextureVideoView f19031a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f19032c;
    public final v d;
    public final VVItem e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f19033f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaEffectGraph f19034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EffectMediaPlayer f19035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19036i;

    public class a implements EffectNotifier {
    }

    public w(VVItem vVItem, v vVar) {
        this.d = vVar;
        this.e = vVItem;
        if (vVItem == null) {
            Log.d("VVWPI", "createFromRawInfo", new Object[0]);
            VVItem vVItemE = VVItem.e(vVar.f19025f + File.separator + "raw_info");
            this.e = vVItemE;
            if (vVItemE == null) {
                Log.d("VVWPI", "create failed", new Object[0]);
            }
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void a(int i10, int i11) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void b() {
        k();
    }

    @Override // B5.a
    public final void c(int i10, View view) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void d(Surface surface) {
        if (this.f19036i) {
            this.f19036i = false;
            this.f19031a.h(1920, 1080);
            j(surface);
        }
    }

    @Override // B5.a
    @JacocoForceIgnore
    public final int e(View view) {
        Rect rect = this.f19033f;
        view.getLocalVisibleRect(rect);
        int height = view.getHeight();
        int i10 = rect.top;
        if (i10 > 0) {
            return ((height - i10) * 100) / height;
        }
        int i11 = rect.bottom;
        if (i11 <= 0 || i11 >= height) {
            return 100;
        }
        return (i11 * 100) / height;
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void f(int i10) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void g() {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void h() {
    }

    public final boolean i() {
        v vVar;
        return (this.f19031a == null || (vVar = this.d) == null || vVar.d.size() <= 0) ? false : true;
    }

    public final void j(Surface surface) {
        VVItem vVItem = this.e;
        if (vVItem == null) {
            return;
        }
        SplitInstallHelper.loadLibrary(this.f19031a.getContext().getApplicationContext(), "c++_shared");
        SplitInstallHelper.loadLibrary(this.f19031a.getContext().getApplicationContext(), "ffmpeg");
        SplitInstallHelper.loadLibrary(this.f19031a.getContext().getApplicationContext(), "vvmediaeditor");
        Context context = this.f19031a.getContext();
        SystemUtil.Init(context, 123, context.getPackageName());
        String str = vVItem.f18955h;
        String[] strArr = (String[]) new ArrayList(this.d.d).toArray(new String[0]);
        MediaEffectGraph mediaEffectGraph = new MediaEffectGraph();
        this.f19034g = mediaEffectGraph;
        mediaEffectGraph.c();
        this.f19034g.getClass();
        MediaEffectGraph.e();
        MediaEffectGraph mediaEffectGraph2 = this.f19034g;
        String str2 = vVItem.baseArchivesFolder;
        mediaEffectGraph2.getClass();
        MediaEffectGraph.b(strArr, str2);
        this.f19034g.a(str);
        EffectMediaPlayer effectMediaPlayer = new EffectMediaPlayer(this.f19034g);
        this.f19035h = effectMediaPlayer;
        effectMediaPlayer.a();
        EffectMediaPlayer effectMediaPlayer2 = this.f19035h;
        a aVar = new a();
        effectMediaPlayer2.getClass();
        EffectMediaPlayer.g(aVar);
        this.f19035h.getClass();
        EffectMediaPlayer.h(surface);
        this.f19035h.getClass();
        EffectMediaPlayer.k();
        this.f19035h.getClass();
        EffectMediaPlayer.f();
        this.f19035h.getClass();
        EffectMediaPlayer.e();
        this.f19035h.getClass();
        EffectMediaPlayer.i();
    }

    public final void k() {
        if (i()) {
            this.f19031a.setContentDescription(null);
            this.f19031a.setImportantForAccessibility(2);
            if (this.f19032c.getVisibility() != 0) {
                this.f19032c.setVisibility(0);
            }
            if (this.b.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
            if (this.f19035h != null) {
                EffectMediaPlayer.j();
                this.f19035h.getClass();
                EffectMediaPlayer.b();
                this.f19035h = null;
            }
            MediaEffectGraph mediaEffectGraph = this.f19034g;
            if (mediaEffectGraph != null) {
                mediaEffectGraph.d();
                this.f19034g = null;
            }
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    @JacocoForceIgnore
    public final void onError(int i10, int i11) {
    }

    @Override // com.android.camera.ui.TextureVideoView.d
    public final void onPrepared() {
    }
}
