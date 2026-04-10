package com.android.camera.fragment;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BaseFragmentPagerAdapter2 extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13273a;

    public BaseFragmentPagerAdapter2(FragmentManager fragmentManager, ArrayList arrayList, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        this.f13273a = arrayList;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public final Fragment createFragment(int i10) {
        return (Fragment) this.f13273a.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f13273a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i10) {
        return createFragment(i10).hashCode() | i10;
    }
}
