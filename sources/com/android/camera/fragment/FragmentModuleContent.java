package com.android.camera.fragment;

import S3.g;
import V3.B0;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentModuleContent extends BaseFragment implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f13403a;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048562;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ech;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentModuleContent";
    }

    @Override // V3.B0
    public final ViewGroup getParent() {
        return this.f13403a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13403a = (ViewGroup) view;
        g.a.f8386a.a(B0.class, this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Log.d(this.TAG, "onDestroy: ", new Object[0]);
        this.f13403a.removeAllViews();
        super.onDestroy();
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        g.a.f8386a.b(B0.class, this);
        super.onDestroyView();
    }
}
