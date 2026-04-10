package miuix.recyclerview.widget;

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
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
public class MiuiDefaultItemAnimator extends SimpleItemAnimator {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static TimeInterpolator f26426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EaseManager.SpringInterpolator f26427m = new EaseManager.SpringInterpolator().setDamping(0.9f).setResponse(0.3f).setDuration(300);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26428a = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f26429c = new ArrayList<>();
    public final ArrayList<f> d = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<ArrayList<g>> f26430f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<ArrayList<f>> f26431g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26432h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26433i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26434j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26435k = new ArrayList<>();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f26436a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(ArrayList arrayList) {
            this.f26436a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f26436a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                MiuiDefaultItemAnimator miuiDefaultItemAnimator = MiuiDefaultItemAnimator.this;
                if (!zHasNext) {
                    arrayList.clear();
                    miuiDefaultItemAnimator.f26430f.remove(arrayList);
                    return;
                }
                g gVar = (g) it.next();
                RecyclerView.ViewHolder viewHolder = gVar.f26446a;
                miuiDefaultItemAnimator.getClass();
                View view = viewHolder.itemView;
                int i10 = gVar.d - gVar.b;
                int i11 = gVar.e - gVar.f26447c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                miuiDefaultItemAnimator.f26433i.add(viewHolder);
                viewPropertyAnimatorAnimate.setInterpolator(MiuiDefaultItemAnimator.f26427m);
                viewPropertyAnimatorAnimate.setDuration(miuiDefaultItemAnimator.getMoveDuration()).setListener(new Bi.a(miuiDefaultItemAnimator, viewHolder, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f26437a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(ArrayList arrayList) {
            this.f26437a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f26437a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                MiuiDefaultItemAnimator miuiDefaultItemAnimator = MiuiDefaultItemAnimator.this;
                if (!zHasNext) {
                    arrayList.clear();
                    miuiDefaultItemAnimator.f26431g.remove(arrayList);
                    return;
                }
                f fVar = (f) it.next();
                miuiDefaultItemAnimator.getClass();
                RecyclerView.ViewHolder viewHolder = fVar.f26443a;
                View view = viewHolder == null ? null : viewHolder.itemView;
                RecyclerView.ViewHolder viewHolder2 = fVar.b;
                View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
                EaseManager.SpringInterpolator springInterpolator = MiuiDefaultItemAnimator.f26427m;
                ArrayList<RecyclerView.ViewHolder> arrayList2 = miuiDefaultItemAnimator.f26435k;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(miuiDefaultItemAnimator.getChangeDuration());
                    arrayList2.add(fVar.f26443a);
                    duration.setInterpolator(springInterpolator);
                    duration.translationX(fVar.e - fVar.f26444c);
                    duration.translationY(fVar.f26445f - fVar.d);
                    duration.alpha(0.0f).setListener(new miuix.recyclerview.widget.a(miuiDefaultItemAnimator, fVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(fVar.b);
                    viewPropertyAnimatorAnimate.setInterpolator(springInterpolator);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(miuiDefaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new miuix.recyclerview.widget.b(miuiDefaultItemAnimator, fVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f26438a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(ArrayList arrayList) {
            this.f26438a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f26438a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                MiuiDefaultItemAnimator miuiDefaultItemAnimator = MiuiDefaultItemAnimator.this;
                if (!zHasNext) {
                    arrayList.clear();
                    miuiDefaultItemAnimator.e.remove(arrayList);
                    return;
                }
                miuiDefaultItemAnimator.animateAddImpl((RecyclerView.ViewHolder) it.next());
            }
        }
    }

    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f26439a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f26440c;
        public final /* synthetic */ MiuiDefaultItemAnimator d;

        public d(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, MiuiDefaultItemAnimator miuiDefaultItemAnimator) {
            this.d = miuiDefaultItemAnimator;
            this.f26439a = viewHolder;
            this.b = viewPropertyAnimator;
            this.f26440c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            this.f26440c.setAlpha(1.0f);
            MiuiDefaultItemAnimator miuiDefaultItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f26439a;
            miuiDefaultItemAnimator.dispatchRemoveFinished(viewHolder);
            miuiDefaultItemAnimator.f26434j.remove(viewHolder);
            miuiDefaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchRemoveStarting(this.f26439a);
        }
    }

    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.ViewHolder f26441a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f26442c;
        public final /* synthetic */ MiuiDefaultItemAnimator d;

        public e(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, MiuiDefaultItemAnimator miuiDefaultItemAnimator) {
            this.d = miuiDefaultItemAnimator;
            this.f26441a = viewHolder;
            this.b = view;
            this.f26442c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f26442c.setListener(null);
            MiuiDefaultItemAnimator miuiDefaultItemAnimator = this.d;
            RecyclerView.ViewHolder viewHolder = this.f26441a;
            miuiDefaultItemAnimator.dispatchAddFinished(viewHolder);
            miuiDefaultItemAnimator.f26432h.remove(viewHolder);
            miuiDefaultItemAnimator.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.d.dispatchAddStarting(this.f26441a);
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f26443a;
        public RecyclerView.ViewHolder b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26444c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26445f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f26443a);
            sb2.append(", newHolder=");
            sb2.append(this.b);
            sb2.append(", fromX=");
            sb2.append(this.f26444c);
            sb2.append(", fromY=");
            sb2.append(this.d);
            sb2.append(", toX=");
            sb2.append(this.e);
            sb2.append(", toY=");
            return N.h(sb2, this.f26445f, '}');
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f26446a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26447c;
        public int d;
        public int e;
    }

    public MiuiDefaultItemAnimator() {
        setAddDuration(300L);
        setRemoveDuration(300L);
        setMoveDuration(300L);
        setChangeDuration(300L);
    }

    public final void a(ArrayList arrayList, RecyclerView.ViewHolder viewHolder) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f fVar = (f) arrayList.get(size);
            if (b(fVar, viewHolder) && fVar.f26443a == null && fVar.b == null) {
                arrayList.remove(fVar);
            }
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
        this.f26432h.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(f26427m);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(getAddDuration()).setListener(new e(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i10, int i11, int i12, int i13) {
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
        ArrayList<f> arrayList = this.d;
        f fVar = new f();
        fVar.f26443a = viewHolder;
        fVar.b = viewHolder2;
        fVar.f26444c = i10;
        fVar.d = i11;
        fVar.e = i12;
        fVar.f26445f = i13;
        arrayList.add(fVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13) {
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
        ArrayList<g> arrayList = this.f26429c;
        g gVar = new g();
        gVar.f26446a = viewHolder;
        gVar.b = translationX;
        gVar.f26447c = translationY;
        gVar.d = i12;
        gVar.e = i13;
        arrayList.add(gVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        this.f26428a.add(viewHolder);
        return true;
    }

    public void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f26434j.add(viewHolder);
        viewPropertyAnimatorAnimate.setInterpolator(f26427m);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new d(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
    }

    public final boolean b(f fVar, RecyclerView.ViewHolder viewHolder) {
        boolean z4 = false;
        if (fVar.b == viewHolder) {
            fVar.b = null;
        } else {
            if (fVar.f26443a != viewHolder) {
                return false;
            }
            fVar.f26443a = null;
            z4 = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z4);
        return true;
    }

    public void c(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setAlpha(1.0f);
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

    public void d(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setAlpha(1.0f);
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0011 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        ArrayList<g> arrayList = this.f26429c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f26446a == viewHolder) {
                View view2 = viewHolder.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                arrayList.remove(size);
            }
        }
        a(this.d, viewHolder);
        if (this.f26428a.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            d(viewHolder);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<f>> arrayList2 = this.f26431g;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<f> arrayList3 = arrayList2.get(size2);
            a(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<g>> arrayList4 = this.f26430f;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<g> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f26446a == viewHolder) {
                    View view3 = viewHolder.itemView;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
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
                c(viewHolder);
                dispatchAddFinished(viewHolder);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f26434j.remove(viewHolder);
        this.f26432h.remove(viewHolder);
        this.f26435k.remove(viewHolder);
        this.f26433i.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0008 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList<g> arrayList = this.f26429c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            g gVar = arrayList.get(size);
            View view = gVar.f26446a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(gVar.f26446a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f26428a;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.b;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            RecyclerView.ViewHolder viewHolder = arrayList3.get(size3);
            d(viewHolder);
            dispatchAddFinished(viewHolder);
            arrayList3.remove(size3);
        }
        ArrayList<f> arrayList4 = this.d;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            f fVar = arrayList4.get(size4);
            RecyclerView.ViewHolder viewHolder2 = fVar.f26443a;
            if (viewHolder2 != null) {
                b(fVar, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = fVar.b;
            if (viewHolder3 != null) {
                b(fVar, viewHolder3);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<g>> arrayList5 = this.f26430f;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<g> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    g gVar2 = arrayList6.get(size6);
                    View view2 = gVar2.f26446a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(gVar2.f26446a);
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
                    c(viewHolder4);
                    dispatchAddFinished(viewHolder4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<f>> arrayList9 = this.f26431g;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<f> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    f fVar2 = arrayList10.get(size10);
                    RecyclerView.ViewHolder viewHolder5 = fVar2.f26443a;
                    if (viewHolder5 != null) {
                        b(fVar2, viewHolder5);
                    }
                    RecyclerView.ViewHolder viewHolder6 = fVar2.b;
                    if (viewHolder6 != null) {
                        b(fVar2, viewHolder6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            cancelAll(this.f26434j);
            cancelAll(this.f26433i);
            cancelAll(this.f26432h);
            cancelAll(this.f26435k);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.b.isEmpty() && this.d.isEmpty() && this.f26429c.isEmpty() && this.f26428a.isEmpty() && this.f26433i.isEmpty() && this.f26434j.isEmpty() && this.f26432h.isEmpty() && this.f26435k.isEmpty() && this.f26430f.isEmpty() && this.e.isEmpty() && this.f26431g.isEmpty()) ? false : true;
    }

    public final void resetAnimation(RecyclerView.ViewHolder viewHolder) {
        if (f26426l == null) {
            f26426l = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(f26426l);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f26428a;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<g> arrayList2 = this.f26429c;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<f> arrayList3 = this.d;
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
            ArrayList<g> arrayList5 = new ArrayList<>();
            arrayList5.addAll(arrayList2);
            this.f26430f.add(arrayList5);
            arrayList2.clear();
            a aVar = new a(arrayList5);
            if (zIsEmpty) {
                aVar.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList5.get(0).f26446a.itemView, aVar, 100L);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<f> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList3);
            this.f26431g.add(arrayList6);
            arrayList3.clear();
            b bVar = new b(arrayList6);
            if (zIsEmpty) {
                bVar.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList6.get(0).f26443a.itemView, bVar, 100L);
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
            ViewCompat.postOnAnimationDelayed(arrayList7.get(0).itemView, cVar, (zIsEmpty ? 0L : 100L) + ((zIsEmpty2 && zIsEmpty3) ? 0L : 50L));
        }
    }
}
