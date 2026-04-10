package com.android.camera.description;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DescriptionStateAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12859a;

    public DescriptionStateAdapter(@NonNull DescriptionDialogFragment descriptionDialogFragment, ArrayList arrayList) {
        super(descriptionDialogFragment);
        this.f12859a = arrayList;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public final Fragment createFragment(int i10) {
        return (Fragment) this.f12859a.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f12859a.size();
    }
}
