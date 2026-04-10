package com.android.camera.fragment.zoomring;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentStreetZoomRing extends BaseFragmentStreetZoomRing {
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4087;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edf;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentStreetZoomRing";
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View view) {
        super.initView(view);
        Log.d(this.TAG, "initView ", new Object[0]);
        RecyclerView recyclerView = this.f13227c;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), getResources().getDimensionPixelSize(R.dimen.dje), this.f13227c.getPaddingRight(), getResources().getDimensionPixelSize(R.dimen.dje));
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomRingAdapter zoomRingAdapter = this.d;
        if (zoomRingAdapter == null || this.mCurrentMode != 225) {
            return;
        }
        zoomRingAdapter.e = i10;
        zoomRingAdapter.notifyDataSetChanged();
    }
}
