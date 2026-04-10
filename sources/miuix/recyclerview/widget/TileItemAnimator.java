package miuix.recyclerview.widget;

import A.A1;
import A.N;
import A.RunnableC0549d2;
import A3.R0;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleScaleItemAnimator;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
public class TileItemAnimator extends SimpleScaleItemAnimator {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TimeInterpolator f26455l = new ValueAnimator().getInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EaseManager.SpringInterpolator f26456m = new EaseManager.SpringInterpolator().setDamping(0.9f).setResponse(0.3f).setDuration(300);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26457a = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f26458c = new ArrayList<>();
    public final ArrayList<a> d = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<ArrayList<b>> f26459f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<ArrayList<a>> f26460g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26461h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26462i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26463j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<RecyclerView.ViewHolder> f26464k = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f26465a;
        public RecyclerView.ViewHolder b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26466c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26467f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f26465a);
            sb2.append(", newHolder=");
            sb2.append(this.b);
            sb2.append(", fromX=");
            sb2.append(this.f26466c);
            sb2.append(", fromY=");
            sb2.append(this.d);
            sb2.append(", toX=");
            sb2.append(this.e);
            sb2.append(", toY=");
            return N.h(sb2, this.f26467f, '}');
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.ViewHolder f26468a;
    }

    public TileItemAnimator() {
        setAddDuration(300L);
        setRemoveDuration(300L);
        setMoveDuration(300L);
        setChangeDuration(300L);
    }

    public final void a(ArrayList arrayList, RecyclerView.ViewHolder viewHolder) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (b(aVar, viewHolder) && aVar.f26465a == null && aVar.b == null) {
                arrayList.remove(aVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.b.add(viewHolder);
        return true;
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
        ArrayList<a> arrayList = this.d;
        a aVar = new a();
        aVar.f26465a = viewHolder;
        aVar.b = viewHolder2;
        aVar.f26466c = i10;
        aVar.d = i11;
        aVar.e = i12;
        aVar.f26467f = i13;
        arrayList.add(aVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleScaleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view = viewHolder.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) viewHolder.itemView.getTranslationY());
        resetAnimation(viewHolder);
        int i18 = i12 - translationX;
        int i19 = i13 - translationY;
        int i20 = i15 - i14;
        int i21 = i17 - i16;
        if (i18 == 0 && i19 == 0 && i20 == 0 && i21 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i14 != i15) {
            view.setScaleX(i14 / i15);
        }
        if (i16 != i17) {
            view.setScaleY(i16 / i17);
        }
        view.setTranslationX((-i18) - (i20 / 2.0f));
        view.setTranslationY((-i19) - (i21 / 2.0f));
        ArrayList<b> arrayList = this.f26458c;
        b bVar = new b();
        bVar.f26468a = viewHolder;
        arrayList.add(bVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        this.f26457a.add(viewHolder);
        return true;
    }

    public final boolean b(a aVar, RecyclerView.ViewHolder viewHolder) {
        boolean z4 = false;
        if (aVar.b == viewHolder) {
            aVar.b = null;
        } else {
            if (aVar.f26465a != viewHolder) {
                return false;
            }
            aVar.f26465a = null;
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
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        ArrayList<b> arrayList = this.f26458c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f26468a == viewHolder) {
                View view2 = viewHolder.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                dispatchMoveFinished(viewHolder);
                arrayList.remove(size);
            }
        }
        a(this.d, viewHolder);
        if (this.f26457a.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.b.remove(viewHolder)) {
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.f26460g;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<a> arrayList3 = arrayList2.get(size2);
            a(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<b>> arrayList4 = this.f26459f;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<b> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f26468a == viewHolder) {
                    View view3 = viewHolder.itemView;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    view3.setScaleX(1.0f);
                    view3.setScaleY(1.0f);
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
                viewHolder.itemView.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f26463j.remove(viewHolder);
        this.f26461h.remove(viewHolder);
        this.f26464k.remove(viewHolder);
        this.f26462i.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0008 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList<b> arrayList = this.f26458c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            View view = bVar.f26468a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            dispatchMoveFinished(bVar.f26468a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.f26457a;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList3 = this.b;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            RecyclerView.ViewHolder viewHolder = arrayList3.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.d;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            a aVar = arrayList4.get(size4);
            RecyclerView.ViewHolder viewHolder2 = aVar.f26465a;
            if (viewHolder2 != null) {
                b(aVar, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = aVar.b;
            if (viewHolder3 != null) {
                b(aVar, viewHolder3);
            }
        }
        arrayList4.clear();
        if (isRunning()) {
            ArrayList<ArrayList<b>> arrayList5 = this.f26459f;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<b> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    b bVar2 = arrayList6.get(size6);
                    View view2 = bVar2.f26468a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    view2.setScaleX(1.0f);
                    view2.setScaleY(1.0f);
                    dispatchMoveFinished(bVar2.f26468a);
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
            ArrayList<ArrayList<a>> arrayList9 = this.f26460g;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<a> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    a aVar2 = arrayList10.get(size10);
                    RecyclerView.ViewHolder viewHolder5 = aVar2.f26465a;
                    if (viewHolder5 != null) {
                        b(aVar2, viewHolder5);
                    }
                    RecyclerView.ViewHolder viewHolder6 = aVar2.b;
                    if (viewHolder6 != null) {
                        b(aVar2, viewHolder6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            cancelAll(this.f26463j);
            cancelAll(this.f26462i);
            cancelAll(this.f26461h);
            cancelAll(this.f26464k);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.b.isEmpty() && this.d.isEmpty() && this.f26458c.isEmpty() && this.f26457a.isEmpty() && this.f26462i.isEmpty() && this.f26463j.isEmpty() && this.f26461h.isEmpty() && this.f26464k.isEmpty() && this.f26459f.isEmpty() && this.e.isEmpty() && this.f26460g.isEmpty()) ? false : true;
    }

    public final void resetAnimation(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.animate().setInterpolator(f26455l);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f26457a;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<b> arrayList2 = this.f26458c;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<a> arrayList3 = this.d;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.ViewHolder> arrayList4 = this.b;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        for (RecyclerView.ViewHolder viewHolder : arrayList) {
            View view = viewHolder.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.f26463j.add(viewHolder);
            viewPropertyAnimatorAnimate.setInterpolator(f26456m);
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new Bi.b(view, viewPropertyAnimatorAnimate, viewHolder, this)).start();
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList<b> arrayList5 = new ArrayList<>(arrayList2);
            this.f26459f.add(arrayList5);
            arrayList2.clear();
            R0 r02 = new R0(2, this, arrayList5);
            if (zIsEmpty) {
                r02.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList5.get(0).f26468a.itemView, r02, 100L);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<a> arrayList6 = new ArrayList<>(arrayList3);
            this.f26460g.add(arrayList6);
            arrayList3.clear();
            RunnableC0549d2 runnableC0549d2 = new RunnableC0549d2(2, this, arrayList6);
            if (zIsEmpty) {
                runnableC0549d2.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList6.get(0).f26465a.itemView, runnableC0549d2, 100L);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList7 = new ArrayList<>(arrayList4);
        this.e.add(arrayList7);
        arrayList4.clear();
        A1 a12 = new A1(1, this, arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            a12.run();
        } else {
            ViewCompat.postOnAnimationDelayed(arrayList7.get(0).itemView, a12, (zIsEmpty ? 0L : 100L) + ((zIsEmpty2 && zIsEmpty3) ? 0L : 50L));
        }
    }
}
