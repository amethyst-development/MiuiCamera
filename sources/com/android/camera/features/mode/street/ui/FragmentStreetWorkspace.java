package com.android.camera.features.mode.street.ui;

import A.C0534a2;
import A.C0655z;
import A.E;
import A.F;
import A.G;
import A3.C0741x1;
import O1.A;
import O1.B;
import P5.C0998h;
import S0.i;
import T.a;
import V3.InterfaceC1082m;
import V3.InterfaceC1098u0;
import V3.W0;
import V3.e1;
import V3.x1;
import X.h;
import Xb.I;
import a4.d;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import b0.B0;
import b0.C1284B;
import b0.C1289b0;
import b0.C1309l0;
import b0.C1329w;
import b0.Q;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager;
import f0.C2311m;
import g0.C2618a;
import io.reactivex.Completable;
import java.util.List;
import java.util.Objects;
import miuix.appcompat.app.AlertDialog;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentStreetWorkspace extends BaseWorkspaceFragment<B, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13250a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13251c;

    public class a extends BaseWorkspaceFragment<B, A>.WorkspaceItemPadding {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13252a;

        public a(FragmentStreetWorkspace fragmentStreetWorkspace, Context context, boolean z4) {
            super(context, z4);
            this.mIsVertical = z4;
            if (context != null) {
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                this.mIsRTL = I.b(context);
                this.f13252a = context.getResources().getDimensionPixelSize(R.dimen.b_j);
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.WorkspaceItemPadding, androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount();
            int i10 = itemCount == 3 ? this.padding : this.f13252a;
            if (this.mIsVertical) {
                rect.set(0, childAdapterPosition == itemCount + (-1) ? this.padding + i10 : this.padding, 0, childAdapterPosition == 0 ? this.marginStart : 0);
                return;
            }
            if (this.mIsRTL) {
                rect.set(childAdapterPosition == itemCount + (-1) ? this.padding + i10 : this.padding, 0, childAdapterPosition == 0 ? this.marginStart + this.padding : 0, 0);
                return;
            }
            int i11 = childAdapterPosition == 0 ? this.marginStart + this.padding : 0;
            int i12 = itemCount - 1;
            int i13 = this.padding;
            if (childAdapterPosition == i12) {
                i13 += i10;
            }
            rect.set(i11, 0, i13, 0);
        }
    }

    public static void Ki(FragmentStreetWorkspace fragmentStreetWorkspace, W0 w02) {
        fragmentStreetWorkspace.getClass();
        w02.u4(((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(fragmentStreetWorkspace.mCurrentMode));
    }

    public static void Mi(FragmentStreetWorkspace fragmentStreetWorkspace, InterfaceC1098u0 interfaceC1098u0) {
        fragmentStreetWorkspace.getClass();
        interfaceC1098u0.ge(1, ((B0) Z.a.a().v(B0.class)).getComponentValue(fragmentStreetWorkspace.mCurrentMode));
    }

    public static void Ni(FragmentStreetWorkspace fragmentStreetWorkspace, InterfaceC1098u0 interfaceC1098u0) {
        fragmentStreetWorkspace.getClass();
        interfaceC1098u0.I1(Float.parseFloat(((C1309l0) Z.a.a().v(C1309l0.class)).getComponentValue(fragmentStreetWorkspace.mCurrentMode)), 11);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(2, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(4, new int[0]);
        bVar.a(21, new int[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 0;
        return c0102a.a();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final BaseWorkspaceAdapter<B> createAdapter(Activity activity, int i10, List<B> list, View.OnClickListener onClickListener) {
        FragmentActivity activity2 = getActivity();
        int i11 = this.mCurrentMode;
        StreetWorkspaceAdapter streetWorkspaceAdapter = new StreetWorkspaceAdapter(activity2, i11, ((A) this.mStyleWorkspace).getList(), this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.C1();
        ((C1284B) Z.a.a().v(C1284B.class)).mapToCloudItems(i11, i.b());
        return streetWorkspaceAdapter;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final BaseUserWorkspace createWorkspace() {
        return new A();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 3812;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final AlertDialog.a getFirstUseDialog(int i10, View view, int i11) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return -2;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final Class<A> getGenericsClass() {
        return A.class;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        return C3290b.w() + getResources().getDimensionPixelSize(R.dimen.dhr);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    @JacocoForceIgnore
    public final int getImportStringRes() {
        return R.string.gy9;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final BaseWorkspaceFragment<B, A>.WorkspaceItemPadding getItemPadding() {
        return new a(this, getContext(), C3290b.U());
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentStreetWorkspace";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String getOfficialLoadKey() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String getPrefixCreateName() {
        return "U";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    @JacocoForceIgnore
    public final int getShareStringRes() {
        return R.string.gy_;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final int getStartIndex() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String getTargetOfficialIndex() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String[] getTargetOfficialParameters() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final int getWorkSpaceType() {
        return 1;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final Class<A> getWorkspaceClass() {
        return A.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String getWorkspaceTotalCountKey() {
        return "pref_camera_street_workspace_sum_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final String getWorkspaceUsedKey() {
        return "pref_camera_street_workspace_used_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final View initAddOrRenameRecyclerView(BaseWorkspaceItem baseWorkspaceItem) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.eet, (ViewGroup) null);
        miuix.recyclerview.widget.RecyclerView recyclerView = (miuix.recyclerview.widget.RecyclerView) viewInflate.findViewById(R.id.street_dialog_recyclerview);
        WorkSpaceDetailManager.fillDetail(this.mCurrentMode, (B) baseWorkspaceItem, recyclerView, true);
        return viewInflate;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mSpringBackLayout.getLayoutParams();
        layoutParams.gravity = 17;
        layoutParams.width = -2;
        this.mBtActionArrow.setVisibility(8);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        if (this.f13250a) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        if ((i10 == 2 || i10 == 1) && hideDetailDialog()) {
            return true;
        }
        unloadFragment();
        if (i10 == 4) {
            d.impl().ifPresent(new F(29));
        } else {
            d.impl().ifPresent(new G(27));
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final void onDataChanged() {
        W0.impl().ifPresent(new C0655z(this, 11));
        if (!((C1329w) Z.a.a().v(C1329w.class)).getComponentValue(this.mCurrentMode).equals(this.b) || c.VALUE_ON.equals(this.f13251c)) {
            this.f13250a = true;
            ((Camera) getContext()).ac(StartControl.create(this.mCurrentMode).setViewConfigType(2).setResetType(64).setNeedBlurAnimation(true));
            this.f13250a = false;
            return;
        }
        e1.impl().ifPresent(new A.A(29));
        InterfaceC1098u0.impl().ifPresent(new A3.B(this, 6));
        if (C0998h.K2()) {
            x1.impl().ifPresent(new E3.b(this, 5));
        } else {
            InterfaceC1098u0.impl().ifPresent(new C0741x1(this, 6));
        }
        Q.h(Integer.parseInt(((Q) Z.a.a().v(Q.class)).getComponentValue(this.mCurrentMode)));
        InterfaceC1098u0.impl().ifPresent(new C0534a2(24));
        com.android.camera.fragment.beauty.F.c(false);
        ((C2618a) Z.a.j().v(C2618a.class)).a(this.mCurrentMode);
        InterfaceC1082m.impl().ifPresent(new E(23));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final void onPrepareDataChange(BaseWorkspaceItem baseWorkspaceItem) {
        this.b = ((C1329w) Z.a.a().v(C1329w.class)).getComponentValue(this.mCurrentMode);
        C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
        if (c2311m == null || !c2311m.f21899a) {
            return;
        }
        this.f13251c = c2311m.getComponentValue(this.mCurrentMode);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(h hVar) {
        super.onShot(hVar);
        Objects.requireNonNull(hVar);
        if (hVar == h.f9972a) {
            unloadFragment();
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

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final boolean supportItemMenuDetail() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public final void tractStat(String str, String str2) {
        ((A) this.mStyleWorkspace).getClass();
        G4.a.c(225, str, "Street");
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        r5.c.b(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C3290b.i();
        view.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        r5.c.b(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.bch) + C3290b.z();
        layoutParams.gravity = 8388691;
        int iD = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
        layoutParams.height = ((C3290b.k() - C3290b.G()) - getResources().getDimensionPixelSize(R.dimen.bcg)) - iD;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bcg) + iD;
        if (C3290b.e()) {
            if (C3294f.f28108n) {
                layoutParams.height = -1;
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d3z);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d3x) + C3290b.p(1).top;
            } else {
                layoutParams.height = C3290b.p(1).width();
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d40) + C3290b.p(1).left;
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d3y) + C3290b.p(0).top;
            }
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else if (C3294f.f28108n) {
            layoutParams.leftMargin = C3290b.p(4).left;
            layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
        } else {
            layoutParams.leftMargin = C3290b.p(0).left;
            layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
        }
        layoutParams.rightMargin = layoutParams.leftMargin;
        view.setLayoutParams(layoutParams);
    }
}
