package com.android.camera.fragment;

import S3.g;
import V3.InterfaceC1061b0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.Q;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.HashSet;
import q8.C3187a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public abstract class AbstractFragment extends Fragment implements S3.a, InterfaceC1480a, k3.j, InterfaceC1061b0 {
    private static final String TAG = "AbstractFragment";
    private Configuration mConfiguration;
    private int mLastDisplayOri;
    private Q mLayoutParamsSwitcher;
    private boolean mRegisterAuto;
    private boolean mRegistered;
    private boolean mSupportAsyncInflater;
    protected boolean mEnableClick = true;
    private int mContainerType = -1;
    private o3.p mUIType = o3.p.d;
    protected View mAsyncView = null;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$asyncInflater$0(Runnable runnable, View view, int i10, ViewGroup viewGroup) {
        this.mAsyncView = view;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onLayoutChange$1(k3.g gVar, k3.g gVar2) {
        if (isAdded()) {
            baseUpdateView(getView(), getArguments());
            if ((gVar instanceof k3.n) && (gVar2 instanceof k3.n)) {
                e0.q qVarF = Z.a.f();
                provideAnimateElement(qVarF.B(qVarF.f21573r), null, 256);
            }
            if (notifyLayoutResetType()) {
                e0.q qVarF2 = Z.a.f();
                provideAnimateElement(qVarF2.B(qVarF2.f21573r), null, 512);
            }
        }
    }

    private boolean liteCameraOri() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.o0()) {
            c3593b.getClass();
            if (C3594c.f29859c) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.InterfaceC1061b0
    @JacocoIgnore(ignore = false, key = "isSupportAsyncInflate", type = 0)
    @SuppressLint({"ClassSimpleName"})
    @CallSuper
    public void asyncInflater(Context context, ViewGroup viewGroup, @NonNull Runnable runnable) {
        if (!this.mSupportAsyncInflater) {
            runnable.run();
            Log.d(TAG, A.Q.e("load ", getClass().getSimpleName(), " by sync inflater."), new Object[0]);
        } else {
            new C3187a(context).a(getLayoutIdByLayoutMode(), viewGroup, new X0.d(1, this, runnable));
            Log.d(TAG, A.Q.e("load ", getClass().getSimpleName(), " by async inflater."), new Object[0]);
        }
    }

    public boolean autoSwitchLayoutParams() {
        return false;
    }

    public final void baseUpdateView(View view, @Nullable Bundle bundle) {
        Q q10 = this.mLayoutParamsSwitcher;
        if (q10 != null) {
            synchronized (q10) {
                HashSet hashSet = q10.b;
                if (hashSet != null) {
                    hashSet.forEach(new com.android.camera.features.mode.capture.j(2));
                }
            }
        }
        updateView(view, bundle);
        if (C3290b.S()) {
            updateView4Normal(view, bundle);
            return;
        }
        if (C3290b.Y()) {
            updateView4SecondScreen(view, bundle);
            return;
        }
        if (C3290b.T()) {
            updateView4Simple(view, bundle, false);
            return;
        }
        if (C3290b.X()) {
            updateView4Simple(view, bundle, true);
            return;
        }
        if (C3290b.L()) {
            updateView4Flip(view, bundle, Z.a.g().f20613p);
            return;
        }
        if (C3290b.U()) {
            updateView4Pad(view, bundle);
        } else if (C3290b.N() || C3290b.P()) {
            updateView4SplitInner(view, bundle);
        }
    }

    public boolean canSnap() {
        return isEnableClick();
    }

    public int getContainerType() {
        return this.mContainerType;
    }

    @LayoutRes
    public final int getLayoutIdByLayoutMode() {
        if (!C3290b.S() && !C3290b.L() && !C3290b.Z()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.O0() || !autoSwitchLayoutParams()) {
                return getPADLayoutResourceId();
            }
        }
        return getLayoutResourceId();
    }

    @LayoutRes
    public abstract int getLayoutResourceId();

    @LayoutRes
    public int getPADLayoutResourceId() {
        return getLayoutResourceId();
    }

    public final o3.p getUIType() {
        return this.mUIType;
    }

    @JacocoIgnore(ignore = false, key = "isSupportDelayInflate", type = 0)
    public void initView(View view) {
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public boolean isEnableClick() {
        return this.mEnableClick;
    }

    public void notifyLayoutChange() {
    }

    public boolean notifyLayoutResetType() {
        return false;
    }

    @Override // k3.j
    public void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
    }

    public void notifyThemeChanged(int i10, int i11) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull @io.reactivex.annotations.NonNull Context context) {
        super.onAttach(context);
        if (liteCameraOri()) {
            this.mConfiguration = new Configuration(context.getResources().getConfiguration());
            this.mLastDisplayOri = C3294f.f(getActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        Configuration configuration2;
        super.onConfigurationChanged(configuration);
        if (!liteCameraOri() || (configuration2 = this.mConfiguration) == null) {
            return;
        }
        int iDiff = configuration.diff(configuration2);
        this.mConfiguration.setTo(configuration);
        int i10 = this.mLastDisplayOri;
        int iF = C3294f.f(getActivity());
        this.mLastDisplayOri = iF;
        if ((iDiff & 128) == 128 || i10 != iF) {
            baseUpdateView(getView(), getArguments());
            e0.q qVarF = Z.a.f();
            provideAnimateElement(qVarF.B(qVarF.f21573r), null, 256);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClassSimpleName"})
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.mRegisterAuto) {
            registerProtocol();
        }
        View viewInflate = this.mAsyncView;
        if (viewInflate == null) {
            viewInflate = layoutInflater.inflate(getLayoutIdByLayoutMode(), viewGroup, false);
        }
        initView(viewInflate);
        Log.d(TAG, "onCreateView ".concat(getClass().getSimpleName()), new Object[0]);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.mRegistered) {
            this.mRegistered = false;
            unRegisterProtocol();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.mConfiguration = null;
        super.onDetach();
    }

    @Override // k3.j
    @CallSuper
    public void onLayoutChange(k3.g gVar, k3.g gVar2) {
        if (isAdded()) {
            E9.a aVar = new E9.a(1, this, gVar, gVar2);
            if (autoSwitchLayoutParams()) {
                if (this.mLayoutParamsSwitcher == null) {
                    Context context = getContext();
                    Q q10 = new Q();
                    q10.f13493a = new C3187a(context);
                    this.mLayoutParamsSwitcher = q10;
                }
                Q q11 = this.mLayoutParamsSwitcher;
                ViewGroup viewGroup = (ViewGroup) getView();
                int layoutIdByLayoutMode = getLayoutIdByLayoutMode();
                synchronized (q11) {
                    try {
                        Log.d("LayoutParamsSwitcher", "switch start.", new Object[0]);
                        if (q11.b == null) {
                            q11.b = new HashSet();
                        }
                        Q.a aVar2 = new Q.a();
                        Q.a.EnumC0209a enumC0209a = Q.a.EnumC0209a.f13495a;
                        aVar2.f13494a = enumC0209a;
                        aVar2.b = aVar;
                        q11.b.add(aVar2);
                        if (aVar2.f13494a == enumC0209a) {
                            Log.d("LayoutParamsSwitcher", "switcherDoneListener start.", new Object[0]);
                            aVar2.a(Q.a.EnumC0209a.b);
                        }
                        q11.f13493a.a(layoutIdByLayoutMode, viewGroup, new P(q11, aVar2));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                aVar.run();
            }
            notifyLayoutChange();
        }
    }

    public void onShot(X.h hVar) {
        Log.d(TAG, "onShot " + hVar, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        baseUpdateView(view, bundle);
    }

    @CallSuper
    public void register(S3.f fVar) {
    }

    @Override // S3.a
    public final void registerProtocol() {
        this.mRegistered = true;
        register(g.a.f8386a);
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    @CallSuper
    public void setClickEnable(boolean z4) {
        Log.d(TAG, A.O.b("setClickEnable: ", z4), new Object[0]);
        this.mEnableClick = z4;
    }

    public void setContainerType(int i10) {
        this.mContainerType = i10;
    }

    public final void setRegisterAuto(boolean z4) {
        this.mRegisterAuto = z4;
    }

    public void setSupportAsyncInflater(boolean z4) {
        this.mSupportAsyncInflater = z4;
    }

    public void setUIType(o3.p pVar) {
        this.mUIType = pVar;
        this.mEnableClick = pVar != o3.p.f27104a;
    }

    @CallSuper
    public void unRegister(S3.f fVar) {
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        unRegister(g.a.f8386a);
    }

    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
    }

    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
    }

    public void updateView(View view, @Nullable Bundle bundle) {
    }

    public void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        updateView4Normal(view, bundle);
    }

    public void updateView4Normal(View view, @Nullable Bundle bundle) {
    }

    public void updateView4Pad(View view, @Nullable Bundle bundle) {
    }

    public void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
    }

    public void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        updateView4Normal(view, bundle);
    }

    public void updateView4SplitInner(View view, @Nullable Bundle bundle) {
        if (C3290b.N()) {
            updateLayout4GalleryMode(view, bundle);
        } else if (C3290b.P()) {
            updateLayout4LaptopMode(view, bundle);
        }
    }
}
