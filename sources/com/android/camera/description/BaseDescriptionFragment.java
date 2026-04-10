package com.android.camera.description;

import A.W;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class BaseDescriptionFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12847a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12848c;
    public boolean d = false;
    public boolean e = false;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            BaseDescriptionFragment baseDescriptionFragment = BaseDescriptionFragment.this;
            if (baseDescriptionFragment.f12847a != null && i10 == 0) {
                try {
                    if (!recyclerView.canScrollVertically(1) && baseDescriptionFragment.d && !baseDescriptionFragment.e) {
                        G4.a.f("attr_description_browse", baseDescriptionFragment.f12847a, "slide", "none");
                        baseDescriptionFragment.e = true;
                    }
                    baseDescriptionFragment.d = recyclerView.canScrollVertically(1);
                } catch (Exception e) {
                    Log.e("BaseDescriptionFragment", W.d(e, "onScrollStateChanged occur error,"), new Object[0]);
                }
            }
        }
    }

    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.description_list);
        this.b = recyclerView;
        recyclerView.setFocusable(false);
        this.b.setLayoutManager(new LinearLayoutManagerWrapper(getContext(), "parameter_recyclerview"));
        this.b.setItemAnimator(new DefaultItemAnimator());
        this.b.addOnScrollListener(new a());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onConfigurationChanged(@NonNull @io.reactivex.annotations.NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.b.getAdapter().notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e9q, viewGroup, false);
        this.f12848c = 160;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f12848c = arguments.getInt("current_mode");
        }
        initView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.b.removeAllViews();
    }
}
