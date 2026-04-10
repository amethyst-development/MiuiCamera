package miuix.appcompat.internal.app.widget;

import android.view.ViewGroup;
import androidx.viewpager.widget.OriginalViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.app.widget.i;
import miuix.appcompat.internal.app.widget.m;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements OriginalViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.b f25260a;
    public final /* synthetic */ i b;

    public j(i iVar) {
        this.b = iVar;
        i.b bVar = new i.b();
        bVar.f25257a = -1;
        this.f25260a = bVar;
    }

    @Override // androidx.viewpager.widget.OriginalViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
        ArrayList<ActionBar.a> arrayList = this.b.e;
        if (arrayList != null) {
            Iterator<ActionBar.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollStateChanged(i10);
            }
        }
    }

    @Override // androidx.viewpager.widget.OriginalViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
        i.b bVar = this.f25260a;
        if (f10 < 1.0E-4f) {
            bVar.e = bVar.f25259f;
            bVar.f25257a = -1;
            bVar.b = 0.0f;
            bVar.d = true;
        } else if (bVar.f25257a != i10) {
            bVar.f25257a = i10;
            bVar.b = f10;
            bVar.f25258c = true;
            bVar.d = false;
        } else if (bVar.f25258c) {
            bVar.f25258c = false;
            boolean z4 = f10 > bVar.b;
            bVar.e = z4 ? i10 : i10 + 1;
            bVar.f25259f = z4 ? i10 + 1 : i10;
        }
        if (bVar.f25258c) {
            return;
        }
        i iVar = this.b;
        if (iVar.e != null) {
            m mVar = iVar.d;
            int i12 = bVar.e;
            if (i12 >= 0) {
                ArrayList<m.a> arrayList = mVar.f25262c;
                if (i12 < arrayList.size()) {
                    arrayList.get(i12).getClass();
                }
            } else {
                mVar.getClass();
            }
            m mVar2 = iVar.d;
            int i13 = bVar.f25259f;
            if (i13 >= 0) {
                ArrayList<m.a> arrayList2 = mVar2.f25262c;
                if (i13 < arrayList2.size()) {
                    arrayList2.get(i13).getClass();
                }
            } else {
                mVar2.getClass();
            }
            if (iVar.d.b()) {
                i10 = iVar.d.c(i10);
                if (!bVar.d) {
                    i10--;
                    f10 = 1.0f - f10;
                }
            }
            Iterator<ActionBar.a> it = iVar.e.iterator();
            while (it.hasNext()) {
                it.next().j(i10, f10, false, false);
            }
        }
    }

    @Override // androidx.viewpager.widget.OriginalViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        i iVar = this.b;
        int iC = iVar.d.c(i10);
        iVar.f25253a.setSelectedNavigationItem(iC);
        m mVar = iVar.d;
        mVar.setPrimaryItem((ViewGroup) iVar.b, i10, (Object) mVar.a(i10, false, false));
        ArrayList<ActionBar.a> arrayList = iVar.e;
        if (arrayList != null) {
            Iterator<ActionBar.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onPageSelected(iC);
            }
        }
    }
}
