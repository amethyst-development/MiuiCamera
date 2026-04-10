package com.android.camera.litegallery;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import com.android.camera.log.Log;
import m3.C2949a;
import m3.k;
import m3.v;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerVideoItemHolder extends RecyclerBaseItemHolder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SurfaceView f15532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f15533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f15534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2949a f15535i;

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void a() {
        Log.d(RecyclerBaseItemHolder.d, "pauseVideoPlay", new Object[0]);
        C2949a c2949a = this.f15535i;
        if (c2949a != null) {
            c2949a.release();
            c2949a.c();
        }
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void b() {
        super.b();
        this.f15532f.setVisibility(0);
        ImageView imageView = this.f15533g;
        imageView.setVisibility(4);
        imageView.setImageBitmap(null);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void c(a aVar) {
        super.c(aVar);
        C2949a c2949a = this.f15535i;
        c2949a.getClass();
        String str = C2949a.f24022k;
        Log.d(str, "processVideo", new Object[0]);
        c2949a.b = aVar;
        GalleryContainerManager.d().i(c2949a.b);
        Log.d(str, "processVideo duration: 0", new Object[0]);
        c2949a.a(aVar, aVar.f15540g);
        c2949a.d(0L);
        ImageView imageView = this.f15534h;
        int i10 = aVar.b;
        Drawable drawable = null;
        if (i10 == 0) {
            String str2 = k.f24036a;
        } else {
            drawable = k.b.get(i10, null);
        }
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(drawable == null ? 4 : 0);
    }

    /* JADX WARN: Type inference failed for: r4v15, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final boolean d(MotionEvent motionEvent, View view) {
        if (view.getId() != v.playerButton) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1) {
            a aVar = this.f15513a;
            C2949a c2949a = this.f15535i;
            c2949a.getClass();
            if (C2949a.b(aVar)) {
                GalleryContainerManager.d().f15492i.E9(this.f15513a.f15538c);
            } else {
                GalleryContainerManager.d().i(c2949a.b);
                if (c2949a.f24023a == null) {
                    c2949a.a(c2949a.b, true);
                } else {
                    Log.d(C2949a.f24022k, "controlVideo: " + c2949a.f24023a.getPlaybackState() + ", " + c2949a.f24023a.getPlayWhenReady(), new Object[0]);
                    if (c2949a.f24023a.getPlaybackState() == 1) {
                        c2949a.a(c2949a.b, true);
                        c2949a.e(true);
                    } else if (c2949a.f24023a.getPlayWhenReady()) {
                        c2949a.f24023a.pause();
                        c2949a.e(false);
                    } else {
                        c2949a.f24023a.play();
                        c2949a.e(true);
                    }
                }
            }
        }
        return true;
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void e() {
        C2949a c2949a = this.f15535i;
        if (c2949a != null) {
            c2949a.release();
        }
        this.f15532f.setVisibility(0);
        ImageView imageView = this.f15533g;
        imageView.setVisibility(4);
        imageView.setImageBitmap(null);
        super.e();
    }
}
