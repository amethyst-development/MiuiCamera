package com.android.camera.fragment.beauty;

import A.C0624s3;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.ui.CombineSlideView;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSlideFragment extends BasePanelFragment implements s, InterfaceC2753i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CombineSlideView f13570a;
    public final a b = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 1) {
                BaseSlideFragment baseSlideFragment = BaseSlideFragment.this;
                baseSlideFragment.getClass();
                baseSlideFragment.b.removeMessages(1);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9y;
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.f13570a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13570a = (CombineSlideView) view.findViewById(R.id.beauty_slide_combineslideview);
        this.b.removeMessages(1);
        this.f13570a.setContentDescription(getCurrentType());
        r5.c.c(C3290b.z() - (C3290b.V() ? 0 : C3290b.w()), view);
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean isOnlySlideBar() {
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.b.removeMessages(1);
        showSlideMaskView(false);
        S3.j.impl().ifPresent(new com.android.camera.features.mode.capture.j(3));
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        this.b.removeCallbacksAndMessages(null);
        super.onPause();
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            if (i11 == 0 || 2 == i11) {
                C1439d.f().b();
            }
            if ((i11 == 0 || 1 == i11) && C0624s3.c()) {
                C0624s3.a().i(0.5f, 8);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CombineSlideView combineSlideView = this.f13570a;
        if (combineSlideView == null || combineSlideView.a(i10).isEmpty()) {
            return;
        }
        list.addAll(this.f13570a.a(i10));
    }
}
