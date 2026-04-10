package com.android.camera.fragment.beauty;

import V3.c1;
import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.ui.SeekBarCompat;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BokehSmoothLevelFragment extends BaseViewPagerFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SeekBarCompat f13630a;
    public int b = 100;

    public class a implements SeekBarCompat.d {
        public a() {
        }

        @Override // com.android.camera.ui.SeekBarCompat.d
        public final void a() {
        }

        @Override // com.android.camera.ui.SeekBarCompat.d
        public final void i() {
        }

        @Override // com.android.camera.ui.SeekBarCompat.d
        public final String o(int i10) {
            return String.valueOf(i10);
        }

        @Override // com.android.camera.ui.SeekBarCompat.d
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
            c1 c1VarA = c1.a();
            if (c1VarA != null && z4) {
                BokehSmoothLevelFragment bokehSmoothLevelFragment = BokehSmoothLevelFragment.this;
                if (bokehSmoothLevelFragment.f13630a.isAccessibilityFocused()) {
                    bokehSmoothLevelFragment.f13630a.setProgress(i10);
                } else {
                    c1VarA.alertUpdateValue(3, 0, String.valueOf(i10));
                }
            }
            V3.B.impl().ifPresent(new M5.c(i10, 1));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9z;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "BokehSmoothLevelFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13630a = (SeekBarCompat) view.findViewById(R.id.beauty_level_adjust_seekbar);
        this.b = 100;
        int iP = (int) com.android.camera.data.data.v.p();
        this.f13630a.setDegree(getDegree());
        this.f13630a.setSupportShowValue(true);
        this.f13630a.setProgressDrawable(getResources().getDrawable(R.drawable.seekbar_style));
        this.f13630a.setMax(this.b);
        this.f13630a.setSeekBarPinProgress(0);
        this.f13630a.setProgress(iP, false);
        this.f13630a.setContentDescription(getString(R.string.fmr));
        this.f13630a.setOnSeekBarChangeListener(new a());
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        this.f13630a.setEnabled(false);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        this.f13630a.setEnabled(true);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        SeekBarCompat seekBarCompat = this.f13630a;
        if (seekBarCompat != null) {
            seekBarCompat.setDegree(getDegree());
        }
    }
}
