package com.android.camera.litegallery;

import A.C0628t2;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.litegallery.a;
import com.android.camera.log.Log;
import m3.v;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerBaseItemHolder extends RecyclerView.ViewHolder implements View.OnTouchListener, a.InterfaceC0215a {
    public static final String d;
    public static final a e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.litegallery.a f15513a;
    public FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15514c;

    public class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NonNull View view, int i10, @Nullable Bundle bundle) {
            if (i10 == 16 && C0628t2.f402f.d) {
                return false;
            }
            return super.performAccessibilityAction(view, i10, bundle);
        }
    }

    static {
        String str = b.f15543a;
        d = "LGal_".concat("RecyclerBaseItemHolder");
        e = new a();
    }

    public RecyclerBaseItemHolder(View view) {
        super(view);
        if (this instanceof RecyclerFakeItemHolder) {
            return;
        }
        View viewFindViewById = view.findViewById(v.share);
        View viewFindViewById2 = view.findViewById(v.delete);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            Log.d(d, "share == null || delete == null", new Object[0]);
            return;
        }
        view.setOnTouchListener(this);
        viewFindViewById.setOnTouchListener(this);
        a aVar = e;
        viewFindViewById.setAccessibilityDelegate(aVar);
        viewFindViewById2.setOnTouchListener(this);
        viewFindViewById2.setAccessibilityDelegate(aVar);
    }

    @Override // com.android.camera.litegallery.a.InterfaceC0215a
    public void a() {
    }

    @Override // com.android.camera.litegallery.a.InterfaceC0215a
    @MainThread
    public void b() {
        Log.d(d, "onDataReleased", new Object[0]);
    }

    public void c(com.android.camera.litegallery.a aVar) {
        this.f15513a = aVar;
        Log.d(d, "onBind holder: " + this + ", positionInList: " + GalleryContainerManager.d().c(this.f15513a), new Object[0]);
        aVar.f15542i = this;
    }

    public boolean d(MotionEvent motionEvent, View view) {
        return false;
    }

    public void e() {
        Log.d(d, "onViewRecycled holder: " + this + ", positionInList: " + GalleryContainerManager.d().c(this.f15513a), new Object[0]);
        this.f15513a.f15542i = null;
    }

    @Override // com.android.camera.litegallery.a.InterfaceC0215a
    public boolean isPlaying() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r7v12, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (b.d()) {
            return false;
        }
        int id2 = view.getId();
        if (id2 != v.container) {
            if (id2 == v.share) {
                if (motionEvent.getActionMasked() == 1) {
                    GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
                    Uri uri = this.f15513a.f15538c;
                    galleryContainerManagerD.getClass();
                }
                return true;
            }
            if (id2 != v.delete) {
                return d(motionEvent, view);
            }
            if (motionEvent.getActionMasked() == 1) {
                GalleryContainerManager galleryContainerManagerD2 = GalleryContainerManager.d();
                com.android.camera.litegallery.a aVar = this.f15513a;
                galleryContainerManagerD2.getClass();
                galleryContainerManagerD2.n(aVar, null);
            }
            return true;
        }
        if (view.isSelected()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f15514c = motionEvent.getEventTime();
            return true;
        }
        if (motionEvent.getActionMasked() == 1) {
            long eventTime = motionEvent.getEventTime();
            long j10 = this.f15514c;
            int longPressTimeout = ViewConfiguration.getLongPressTimeout();
            long j11 = eventTime - j10;
            Log.d(d, "isSingleTapUp costTime: " + j11 + ", longPressTimeout: " + longPressTimeout, new Object[0]);
            if (j11 < longPressTimeout) {
                GalleryContainerManager.d().f15492i.E9(this.f15513a.f15538c);
                return true;
            }
        }
        return false;
    }
}
