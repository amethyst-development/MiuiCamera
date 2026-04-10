package miuix.appcompat.internal.app.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25261a;
    public FragmentManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<a> f25262c;
    public FragmentTransaction d;
    public Fragment e;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f25263a;
        public Class<? extends Fragment> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Fragment f25264c = null;
        public Bundle d;
        public final ActionBar.Tab e;

        public a(Bundle bundle, ActionBar.Tab tab, Class cls, String str) {
            this.f25263a = str;
            this.b = cls;
            this.d = bundle;
            this.e = tab;
        }
    }

    public final Fragment a(int i10, boolean z4, boolean z7) {
        Class<? extends Fragment> cls;
        ArrayList<a> arrayList = this.f25262c;
        if (arrayList.isEmpty() || i10 < 0 || i10 > arrayList.size() - 1) {
            return null;
        }
        if (z7) {
            i10 = c(i10);
        }
        a aVar = arrayList.get(i10);
        if (aVar.f25264c == null) {
            Fragment fragmentFindFragmentByTag = this.b.findFragmentByTag(aVar.f25263a);
            aVar.f25264c = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag == null && z4 && (cls = aVar.b) != null) {
                aVar.f25264c = Fragment.instantiate(this.f25261a, cls.getName(), aVar.d);
                aVar.b = null;
                aVar.d = null;
            }
        }
        return aVar.f25264c;
    }

    public final boolean b() {
        return this.f25261a.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public final int c(int i10) {
        if (!b()) {
            return i10;
        }
        int size = this.f25262c.size() - 1;
        if (size > i10) {
            return size - i10;
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(@NonNull ViewGroup viewGroup, int i10, Object obj) {
        if (this.d == null) {
            this.d = this.b.beginTransaction();
        }
        this.d.detach((Fragment) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(@NonNull ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.d;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitAllowingStateLoss();
            this.d = null;
            this.b.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f25262c.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        ArrayList<a> arrayList = this.f25262c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj == arrayList.get(i10).f25264c) {
                return i10;
            }
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i10) {
        if (this.d == null) {
            this.d = this.b.beginTransaction();
        }
        Fragment fragmentA = a(i10, true, false);
        if (fragmentA.getFragmentManager() != null) {
            this.d.attach(fragmentA);
        } else {
            this.d.add(viewGroup.getId(), fragmentA, this.f25262c.get(i10).f25263a);
        }
        if (fragmentA != this.e) {
            fragmentA.setMenuVisibility(false);
            fragmentA.setUserVisibleHint(false);
        }
        return fragmentA;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(@NonNull ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.e;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.e.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.e = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(@NonNull ViewGroup viewGroup) {
    }
}
