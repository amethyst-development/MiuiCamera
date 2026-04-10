package com.android.camera.litegallery;

import Ui.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.litegallery.DefaultItemAnimator;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class GalleryItemAnimator extends DefaultItemAnimator {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f15502m;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f15503a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f15504c;

        public a(RecyclerView.ViewHolder viewHolder, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15503a = viewHolder;
            this.b = view;
            this.f15504c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            View view = this.b;
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f15504c.setListener(null);
            GalleryItemAnimator galleryItemAnimator = GalleryItemAnimator.this;
            RecyclerView.ViewHolder viewHolder = this.f15503a;
            galleryItemAnimator.dispatchAddFinished(viewHolder);
            galleryItemAnimator.f15445h.remove(viewHolder);
            galleryItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            GalleryItemAnimator.this.dispatchAddStarting(this.f15503a);
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f15505a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15506c;
        public final /* synthetic */ int d;
        public final /* synthetic */ ViewPropertyAnimator e;

        public b(RecyclerView.ViewHolder viewHolder, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15505a = viewHolder;
            this.b = i10;
            this.f15506c = view;
            this.d = i11;
            this.e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i10 = this.b;
            View view = this.f15506c;
            if (i10 != 0) {
                view.setTranslationX(0.0f);
            }
            if (this.d != 0) {
                view.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.e.setListener(null);
            GalleryItemAnimator galleryItemAnimator = GalleryItemAnimator.this;
            RecyclerView.ViewHolder viewHolder = this.f15505a;
            galleryItemAnimator.dispatchMoveFinished(viewHolder);
            galleryItemAnimator.f15446i.remove(viewHolder);
            galleryItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            GalleryItemAnimator.this.dispatchMoveStarting(this.f15505a);
        }
    }

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f15502m = "LGal_".concat("MyItemAnimator");
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator
    public final void a(DefaultItemAnimator.i iVar) {
        super.a(iVar);
        Log.d(f15502m, "animateChangeImpl changeInfo: " + iVar, new Object[0]);
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Log.d(f15502m, "animateAdd holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        resetAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.b.add(viewHolder);
        return true;
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator
    public final void animateAddImpl(RecyclerView.ViewHolder viewHolder) {
        Log.d(f15502m, "animateAddImpl holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15445h.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(new g());
        view.setScaleX(1.06f);
        view.setScaleY(1.06f);
        viewPropertyAnimatorAnimate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setListener(new a(viewHolder, view, viewPropertyAnimatorAnimate)).start();
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i10, int i11, int i12, int i13) {
        Log.d(f15502m, "animateChange oldHolder: " + viewHolder + ", newHolder: " + viewHolder2, new Object[0]);
        return super.animateChange(viewHolder, viewHolder2, i10, i11, i12, i13);
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
        Log.d(f15502m, "animateMove holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        return super.animateMove(viewHolder, i10, i11, i12, i13);
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator
    public final void animateMoveImpl(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
        Log.d(f15502m, "animateMoveImpl holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        View view = viewHolder.itemView;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15446i.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(new g());
        viewPropertyAnimatorAnimate.setDuration(300L).setListener(new b(viewHolder, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Log.d(f15502m, "animateRemove holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        super.animateRemove(viewHolder);
        return true;
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator
    public final void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        super.animateRemoveImpl(viewHolder);
        Log.d(f15502m, "animateRemoveImpl holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x002b */
    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Log.d(f15502m, "endAnimation holder: " + viewHolder.getBindingAdapterPosition(), new Object[0]);
        View view = viewHolder.itemView;
        view.animate().cancel();
        ArrayList<DefaultItemAnimator.j> arrayList = this.f15442c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f15466a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                arrayList.remove(size);
            }
        }
        b(this.d, viewHolder);
        if (this.f15441a.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<DefaultItemAnimator.i>> arrayList2 = this.f15444g;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<DefaultItemAnimator.i> arrayList3 = arrayList2.get(size2);
            b(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<DefaultItemAnimator.j>> arrayList4 = this.f15443f;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<DefaultItemAnimator.j> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f15466a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList6 = this.e;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f15447j.remove(viewHolder);
        this.f15445h.remove(viewHolder);
        this.f15448k.remove(viewHolder);
        this.f15446i.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public void onRemoveFinished(RecyclerView.ViewHolder viewHolder) {
        super.onRemoveFinished(viewHolder);
        Log.d(f15502m, "onRemoveFinished", new Object[0]);
    }

    @Override // com.android.camera.litegallery.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        Log.d(f15502m, "runPendingAnimations", new Object[0]);
    }
}
