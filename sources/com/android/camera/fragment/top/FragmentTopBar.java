package com.android.camera.fragment.top;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera2.compat.theme.custom.mm.top.BaseFragmentTopBar;
import com.android.camera2.compat.theme.custom.mm.top.ITopBar;
import io.reactivex.Completable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTopBar extends BaseFragmentTopBar {
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return getTopBar().getFragmentInto();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return getTopBar().getLayoutResourceId();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentTopConfig";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        getTopBar().initView(view);
        getTopBarLayoutCompat().initView(getActivity(), view);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final boolean needViewClear() {
        return getTopBar().needViewClear();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        getTopBar().notifyAfterFrameAvailable(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        getTopBar().notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        getTopBar().notifyPreviewRectChange(gVar, rect, f10, oVar);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        getTopBar().notifyThemeChanged(i10, i11);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        getTopBar().onAttach();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        getTopBar().onDetach();
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void onLayoutChange(k3.g gVar, k3.g gVar2) {
        super.onLayoutChange(gVar, gVar2);
        getTopBar().onLayoutChange(gVar, gVar2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        getTopBar().onStop();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Trace.beginSection(this.TAG + "::provideAnimateElement");
        ActivityBase activityBase = (ActivityBase) getContext();
        if (ignoreAnimateElement(this.mCurrentMode, i10, i11, activityBase != null ? activityBase.f11995o : 0)) {
            Trace.endSection();
            return;
        }
        super.provideAnimateElement(i10, list, i11);
        ITopBar topBar = getTopBar();
        if (topBar.canProvide()) {
            topBar.provideAnimateElement(i10, list, i11);
        }
        getTopBarLayoutCompat().updateLayout(this.mCurrentMode);
        Trace.endSection();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        getTopBar().provideRotateItem(list, i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        getTopBar().registerProtocol();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        getTopBar().setClickEnable(z4);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        getTopBar().unRegisterProtocol();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        getTopBar().updateView(view, bundle);
        getTopBarLayoutCompat().updateLayout(this.mCurrentMode);
    }
}
