package com.android.camera.litegallery;

import A.N;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static TimeInterpolator f15440l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f15441a = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<j> f15442c = new ArrayList<>();
    public final ArrayList<i> d = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<ArrayList<j>> f15443f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<ArrayList<i>> f15444g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f15445h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f15446i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f15447j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f15448k = new ArrayList<>();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15449a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(ArrayList arrayList) {
            this.f15449a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<j> arrayList = this.f15449a;
            for (j jVar : arrayList) {
                RecyclerView.ViewHolder viewHolder = jVar.f15466a;
                int i10 = jVar.d;
                int i11 = jVar.e;
                DefaultItemAnimator.this.animateMoveImpl(viewHolder, jVar.b, jVar.f15467c, i10, i11);
            }
            arrayList.clear();
            DefaultItemAnimator.this.f15443f.remove(arrayList);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15450a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(ArrayList arrayList) {
            this.f15450a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f15450a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                if (!zHasNext) {
                    arrayList.clear();
                    defaultItemAnimator.f15444g.remove(arrayList);
                    return;
                }
                defaultItemAnimator.a((i) it.next());
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15451a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(ArrayList arrayList) {
            this.f15451a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f15451a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                if (!zHasNext) {
                    arrayList.clear();
                    defaultItemAnimator.e.remove(arrayList);
                    return;
                }
                defaultItemAnimator.animateAddImpl((RecyclerView.ViewHolder) it.next());
            }
        }
    }

    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f15452a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15453c;
        public final /* synthetic */ DefaultItemAnimator d;

        public d(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, DefaultItemAnimator defaultItemAnimator) {
            this.d = defaultItemAnimator;
            this.f15452a = viewHolder;
            this.b = viewPropertyAnimator;
            this.f15453c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            this.f15453c.setAlpha(1.0f);
            DefaultItemAnimator defaultItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f15452a;
            defaultItemAnimator.dispatchRemoveFinished(viewHolder);
            defaultItemAnimator.f15447j.remove(viewHolder);
            defaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchRemoveStarting(this.f15452a);
        }
    }

    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f15454a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f15455c;
        public final /* synthetic */ DefaultItemAnimator d;

        public e(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, DefaultItemAnimator defaultItemAnimator) {
            this.d = defaultItemAnimator;
            this.f15454a = viewHolder;
            this.b = view;
            this.f15455c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f15455c.setListener(null);
            DefaultItemAnimator defaultItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f15454a;
            defaultItemAnimator.dispatchAddFinished(viewHolder);
            defaultItemAnimator.f15445h.remove(viewHolder);
            defaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchAddStarting(this.f15454a);
        }
    }

    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f15456a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15457c;
        public final /* synthetic */ int d;
        public final /* synthetic */ ViewPropertyAnimator e;

        public f(RecyclerView.ViewHolder viewHolder, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15456a = viewHolder;
            this.b = i10;
            this.f15457c = view;
            this.d = i11;
            this.e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i10 = this.b;
            View view = this.f15457c;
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
            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
            RecyclerView.ViewHolder viewHolder = this.f15456a;
            defaultItemAnimator.dispatchMoveFinished(viewHolder);
            defaultItemAnimator.f15446i.remove(viewHolder);
            defaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchMoveStarting(this.f15456a);
        }
    }

    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f15459a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15460c;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15459a = iVar;
            this.b = viewPropertyAnimator;
            this.f15460c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            View view = this.f15460c;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            i iVar = this.f15459a;
            RecyclerView.ViewHolder viewHolder = iVar.f15463a;
            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
            defaultItemAnimator.dispatchChangeFinished(viewHolder, true);
            defaultItemAnimator.f15448k.remove(iVar.f15463a);
            defaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchChangeStarting(this.f15459a.f15463a, true);
        }
    }

    public class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f15461a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f15462c;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15461a = iVar;
            this.b = viewPropertyAnimator;
            this.f15462c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            View view = this.f15462c;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            i iVar = this.f15461a;
            RecyclerView.ViewHolder viewHolder = iVar.b;
            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
            defaultItemAnimator.dispatchChangeFinished(viewHolder, false);
            defaultItemAnimator.f15448k.remove(iVar.b);
            defaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchChangeStarting(this.f15461a.b, false);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f15463a;
        public RecyclerView.ViewHolder b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15464c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15465f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f15463a);
            sb2.append(", newHolder=");
            sb2.append(this.b);
            sb2.append(", fromX=");
            sb2.append(this.f15464c);
            sb2.append(", fromY=");
            sb2.append(this.d);
            sb2.append(", toX=");
            sb2.append(this.e);
            sb2.append(", toY=");
            return N.h(sb2, this.f15465f, '}');
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f15466a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15467c;
        public int d;
        public int e;
    }

    public void a(i iVar) {
        RecyclerView.ViewHolder viewHolder = iVar.f15463a;
        View view = viewHolder == null ? null : viewHolder.itemView;
        RecyclerView.ViewHolder viewHolder2 = iVar.b;
        View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f15448k;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(getChangeDuration());
            arrayList.add(iVar.f15463a);
            duration.translationX(iVar.e - iVar.f15464c);
            duration.translationY(iVar.f15465f - iVar.d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            arrayList.add(iVar.b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.b.add(viewHolder);
        return true;
    }

    public void animateAddImpl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15445h.add(viewHolder);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(getAddDuration()).setListener(new e(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i10, int i11, int i12, int i13) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i10, i11, i12, i13);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        resetAnimation(viewHolder);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            resetAnimation(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i14);
            viewHolder2.itemView.setTranslationY(-i15);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        ArrayList<i> arrayList = this.d;
        i iVar = new i();
        iVar.f15463a = viewHolder;
        iVar.b = viewHolder2;
        iVar.f15464c = i10;
        iVar.d = i11;
        iVar.e = i12;
        iVar.f15465f = i13;
        arrayList.add(iVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
        View view = viewHolder.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) viewHolder.itemView.getTranslationY());
        resetAnimation(viewHolder);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList<j> arrayList = this.f15442c;
        j jVar = new j();
        jVar.f15466a = viewHolder;
        jVar.b = translationX;
        jVar.f15467c = translationY;
        jVar.d = i12;
        jVar.e = i13;
        arrayList.add(jVar);
        return true;
    }

    public void animateMoveImpl(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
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
        viewPropertyAnimatorAnimate.setDuration(getMoveDuration()).setListener(new f(viewHolder, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        this.f15441a.add(viewHolder);
        return true;
    }

    public void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15447j.add(viewHolder);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new d(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    public final void b(ArrayList arrayList, RecyclerView.ViewHolder viewHolder) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i iVar = (i) arrayList.get(size);
            if (c(iVar, viewHolder) && iVar.f15463a == null && iVar.b == null) {
                arrayList.remove(iVar);
            }
        }
    }

    public final boolean c(i iVar, RecyclerView.ViewHolder viewHolder) {
        boolean z4 = false;
        if (iVar.b == viewHolder) {
            iVar.b = null;
        } else {
            if (iVar.f15463a != viewHolder) {
                return false;
            }
            iVar.f15463a = null;
            z4 = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z4);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull List<Object> list) {
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(viewHolder, list);
    }

    public final void cancelAll(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0011 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        ArrayList<j> arrayList = this.f15442c;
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
        ArrayList<ArrayList<i>> arrayList2 = this.f15444g;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList3 = arrayList2.get(size2);
            b(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<j>> arrayList4 = this.f15443f;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList5 = arrayList4.get(size3);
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

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:10:0x0047 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0008 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList<j> arrayList = this.f15442c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = arrayList.get(size);
            View view = jVar.f15466a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(jVar.f15466a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f15441a;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.b;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = arrayList3.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            arrayList3.remove(size3);
        }
        ArrayList<i> arrayList4 = this.d;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            i iVar = arrayList4.get(size4);
            RecyclerView.ViewHolder viewHolder2 = iVar.f15463a;
            if (viewHolder2 != null) {
                c(iVar, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = iVar.b;
            if (viewHolder3 != null) {
                c(iVar, viewHolder3);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<j>> arrayList5 = this.f15443f;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList6.get(size6);
                    View view2 = jVar2.f15466a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(jVar2.f15466a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList7 = this.e;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList8 = arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder4 = arrayList8.get(size8);
                    viewHolder4.itemView.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<i>> arrayList9 = this.f15444g;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    i iVar2 = arrayList10.get(size10);
                    RecyclerView.ViewHolder viewHolder5 = iVar2.f15463a;
                    if (viewHolder5 != null) {
                        c(iVar2, viewHolder5);
                    }
                    RecyclerView.ViewHolder viewHolder6 = iVar2.b;
                    if (viewHolder6 != null) {
                        c(iVar2, viewHolder6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            cancelAll(this.f15447j);
            cancelAll(this.f15446i);
            cancelAll(this.f15445h);
            cancelAll(this.f15448k);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.b.isEmpty() && this.d.isEmpty() && this.f15442c.isEmpty() && this.f15441a.isEmpty() && this.f15446i.isEmpty() && this.f15447j.isEmpty() && this.f15445h.isEmpty() && this.f15448k.isEmpty() && this.f15443f.isEmpty() && this.e.isEmpty() && this.f15444g.isEmpty()) ? false : true;
    }

    public final void resetAnimation(RecyclerView.ViewHolder viewHolder) {
        if (f15440l == null) {
            f15440l = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(f15440l);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f15441a;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<j> arrayList2 = this.f15442c;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<i> arrayList3 = this.d;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.ViewHolder> arrayList4 = this.b;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.ViewHolder> it = arrayList.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList5 = new ArrayList<>();
            arrayList5.addAll(arrayList2);
            this.f15443f.add(arrayList5);
            arrayList2.clear();
            a aVar = new a(arrayList5);
            if (zIsEmpty) {
                aVar.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList5.get(0).f15466a.itemView, aVar, getRemoveDuration());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList3);
            this.f15444g.add(arrayList6);
            arrayList3.clear();
            b bVar = new b(arrayList6);
            if (zIsEmpty) {
                bVar.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList6.get(0).f15463a.itemView, bVar, getRemoveDuration());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList7 = new ArrayList<>();
        arrayList7.addAll(arrayList4);
        this.e.add(arrayList7);
        arrayList4.clear();
        c cVar = new c(arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            ViewCompat.postOnAnimationDelayed(arrayList7.get(0).itemView, cVar, Math.max(!zIsEmpty2 ? getMoveDuration() : 0L, zIsEmpty3 ? 0L : getChangeDuration()) + (!zIsEmpty ? getRemoveDuration() : 0L));
        }
    }
}
