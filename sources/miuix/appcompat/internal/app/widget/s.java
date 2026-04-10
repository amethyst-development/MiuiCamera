package miuix.appcompat.internal.app.widget;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.appcompat.app.ActionBar;
import miuix.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements ActionBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f25272a;
    public ArrayList<View> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25273c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f25275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPager f25276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f25277i;

    public final void b(ViewGroup viewGroup) {
        ArrayList<View> arrayList = this.b;
        i(viewGroup, arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator<View> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().setTranslationX(0.0f);
        }
    }

    public final void i(ViewGroup viewGroup, ArrayList<View> arrayList) {
        for (View view : arrayList) {
            if (viewGroup.indexOfChild(view) == -1 && view.getTranslationX() != 0.0f) {
                view.setTranslationX(0.0f);
            }
        }
        arrayList.clear();
        int paddingLeft = viewGroup.getPaddingLeft() + viewGroup.getScrollX();
        Rect rect = this.f25272a;
        rect.left = paddingLeft;
        rect.top = viewGroup.getPaddingTop() + viewGroup.getScrollY();
        rect.right = (viewGroup.getWidth() - viewGroup.getPaddingRight()) - rect.left;
        rect.bottom = (viewGroup.getHeight() - viewGroup.getPaddingBottom()) - rect.top;
        if (rect.isEmpty()) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() != 8 || childAt.getHeight() > 0) {
                arrayList.add(childAt);
            }
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        if (f10 == 0.0f) {
            this.f25273c = i10;
            this.d = true;
            ViewGroup viewGroup = this.f25275g;
            if (viewGroup != null) {
                b(viewGroup);
            }
        }
        if (this.e != i10) {
            int i11 = this.f25273c;
            if (i11 < i10) {
                this.f25273c = i10;
            } else {
                int i12 = i10 + 1;
                if (i11 > i12) {
                    this.f25273c = i12;
                }
            }
            this.e = i10;
            this.d = true;
            ViewGroup viewGroup2 = this.f25275g;
            if (viewGroup2 != null) {
                b(viewGroup2);
            }
        }
        if (f10 > 0.0f) {
            if (this.d) {
                this.d = false;
                int i13 = this.f25273c;
                m mVar = this.f25277i;
                if (i13 != i10 || i10 >= mVar.f25262c.size() - 1) {
                    this.f25274f = i10;
                } else {
                    this.f25274f = i10 + 1;
                }
                Fragment fragmentA = mVar.a(this.f25274f, false, true);
                this.f25275g = null;
                if (fragmentA != null && fragmentA.getView() != null) {
                    View viewFindViewById = fragmentA.getView().findViewById(R.id.list);
                    if (viewFindViewById instanceof ViewGroup) {
                        this.f25275g = (ViewGroup) viewFindViewById;
                    }
                }
            }
            if (this.f25274f == i10) {
                f10 = 1.0f - f10;
            }
            ViewGroup viewGroup3 = this.f25275g;
            if (viewGroup3 != null) {
                int width = viewGroup3.getWidth();
                int height = this.f25275g.getHeight();
                boolean z10 = this.f25274f != i10;
                ArrayList<View> arrayList = this.b;
                i(viewGroup3, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                int top = arrayList.get(0).getTop();
                int top2 = Integer.MAX_VALUE;
                int i14 = 0;
                for (View view : arrayList) {
                    if (top2 != view.getTop()) {
                        top2 = view.getTop();
                        float f11 = ((0.1f - ((f10 * f10) / 0.9f)) * width) + (top2 - top < height ? (r4 * width) / height : width);
                        i14 = f11 > 0.0f ? (int) f11 : 0;
                        if (!z10) {
                            i14 = -i14;
                        }
                    }
                    view.setTranslationX(i14);
                }
            }
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
        if (i10 == 0) {
            this.f25273c = this.f25276h.getCurrentItem();
            this.d = true;
            ViewGroup viewGroup = this.f25275g;
            if (viewGroup != null) {
                b(viewGroup);
            }
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
    }
}
