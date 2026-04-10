package com.android.camera.fragment.mode.more;

import G4.a;
import M.i;
import O.b;
import S3.f;
import V1.p;
import V3.A0;
import V3.C0;
import V3.InterfaceC1108z0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.fragment.mode.EditCommonModeItemDecoration;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.ConfirmBar;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.microfilm.dualcam.mode.d;
import io.reactivex.Completable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import k2.C2830c;
import k2.C2831d;
import k2.C2833f;
import k3.g;
import k3.o;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentMoreModeTab extends FragmentMoreModeBase implements C0 {
    public FragmentMoreModeTab() {
        this.f14383g = false;
    }

    @Override // k2.InterfaceC2832e
    public final DragMoreModeRecycleView E6(View view) {
        return (DragMoreModeRecycleView) view.findViewById(h.B() == 0 ? R.id.mode_edit_list : R.id.mode_edit_list_new);
    }

    public final void Eg() {
        boolean z4 = getCameraMainViewModel().f18264g != null && getCameraMainViewModel().f18264g.e();
        if ((!C3290b.L() && !z4) || this.f14390n) {
            EditDragLayout editDragLayout = this.f14387k;
            if (editDragLayout != null) {
                i.c(editDragLayout, 1, 300, 0);
            }
            if (this.f14385i.getAlpha() == 0.0f) {
                this.f14385i.setAlpha(1.0f);
                return;
            }
            return;
        }
        EditDragLayout editDragLayout2 = this.f14387k;
        if (editDragLayout2 != null) {
            editDragLayout2.setAlpha(0.0f);
        }
        FrameLayout frameLayout = this.f14385i;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.0f);
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase
    @SuppressLint({"NotifyDataSetChanged"})
    public final void Gd() {
        if (this.f14383g) {
            return;
        }
        this.f14383g = true;
        animateViews(-1, false, (View) null);
        Cf();
        yh(true);
        this.f14389m.setVisibility(0);
        BaseEditCommonModeAdapter baseEditCommonModeAdapter = (BaseEditCommonModeAdapter) this.f14389m.getAdapter();
        if (baseEditCommonModeAdapter != null) {
            if (this.f14390n) {
                Af();
            } else {
                this.f14389m.scrollToPosition(baseEditCommonModeAdapter.getItemCount() - 1);
            }
        }
        if (!this.f14390n) {
            ke().h();
            ke().notifyDataSetChanged();
            A0.impl().ifPresent(new d(9));
            a.b(null, "attr_custom_camera");
        }
        Log.d(this.TAG, "enterEdit: tab", new Object[0]);
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase
    public final void Td() {
        Log.d(this.TAG, "hideMoreEdit", new Object[0]);
        if (this.f14390n && getActivity() != null) {
            getActivity().finish();
        } else if (h.B0()) {
            InterfaceC1108z0.impl().ifPresent(new p(0));
        } else {
            ah();
            Log.d(this.TAG, "exitEdit: tab", new Object[0]);
        }
    }

    @Override // k2.InterfaceC2832e
    public final void V2() {
        FrameLayout frameLayout = this.f14385i;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void ah() {
        C2830c c2830c;
        EditDragLayout editDragLayout;
        int i10 = 0;
        if (this.f14383g) {
            ConfirmBar confirmBar = this.f14386j;
            if (confirmBar != null && confirmBar.getD() != null) {
                this.f14386j.getD().dismiss();
            }
            animateViews(-1, false, (View) this.f14386j);
            if (!C3290b.P()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k();
                animateViews(-1, false, (View) null);
            }
            A0.impl().ifPresent(new C2831d(i10));
            this.f14389m.setVisibility(8);
            this.f14383g = false;
            int iComputeVerticalScrollOffset = this.f14388l.computeVerticalScrollOffset();
            this.f14388l.setAdapter(null);
            this.f14388l.setAdapter(ud());
            this.f14388l.scrollBy(0, iComputeVerticalScrollOffset);
            this.f14389m.setAdapter(null);
            C2833f c2833f = this.f14387k.f14401a;
            if (c2833f == null || (c2830c = c2833f.f23152c) == null) {
                return;
            }
            c2833f.d = false;
            C2830c.a aVar = c2830c.f23127a;
            if (aVar != null && (editDragLayout = c2830c.d) != null) {
                editDragLayout.removeView(aVar);
            }
            c2833f.e = "edit_mode_invalid_tag";
            c2833f.f23153f = null;
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return this.f14390n ? 268435450 : 65525;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ecj;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMoreModeTab";
    }

    @Override // k2.InterfaceC2832e
    public final int getStyle() {
        return h.B();
    }

    @Override // k2.InterfaceC2832e
    public final int getType() {
        return 0;
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        if (this.f14390n) {
            Gd();
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k();
        }
    }

    @Override // k2.InterfaceC2832e
    public final int m9() {
        if (this.f14391o && C3294f.z() && !C3294f.f28108n) {
            return 3;
        }
        return C3290b.n().b.z();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.mCurrentMode != 254) {
            Td();
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.List] */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (ma()) {
            return;
        }
        ?? r52 = ke().d;
        CopyOnWriteArrayList copyOnWriteArrayListN = this.e.n();
        if (r52.size() == copyOnWriteArrayListN.size()) {
            int iMax = Math.max(r52.size(), copyOnWriteArrayListN.size());
            int i12 = 0;
            while (true) {
                if (i12 < iMax) {
                    if (i12 >= r52.size() || i12 >= copyOnWriteArrayListN.size() || !((com.android.camera.data.data.d) r52.get(i12)).f12804p.equals(((com.android.camera.data.data.d) copyOnWriteArrayListN.get(i12)).f12804p)) {
                        break;
                    } else {
                        i12++;
                    }
                } else if (!C3290b.P()) {
                    return;
                }
            }
        }
        ke().setItems(copyOnWriteArrayListN);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3290b.L()) {
            EditDragLayout editDragLayout = this.f14387k;
            if (editDragLayout != null) {
                editDragLayout.setAlpha(0.0f);
            }
            FrameLayout frameLayout = this.f14385i;
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void notifyPreviewRectChange(g gVar, Rect rect, float f10, o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (oVar.equals(o.f23228c) && this.f14387k.getAlpha() == 0.0f) {
            Eg();
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, V3.Y
    public final boolean onBackEvent(int i10) {
        ConfirmBar confirmBar;
        boolean z4 = false;
        if (i10 == 2) {
            return false;
        }
        if (i10 == 1 && !TextUtils.isEmpty(this.f14382f)) {
            Yf(this.f14382f, true);
            return true;
        }
        if (this.f14383g && !ke().f()) {
            Td();
            return true;
        }
        if (!this.f14383g) {
            return false;
        }
        ConfirmBar confirmBar2 = this.f14386j;
        if (confirmBar2 != null) {
            confirmBar2.getB().callOnClick();
        }
        if (this.f14383g && ke().f() && ((confirmBar = this.f14386j) == null || confirmBar.getD() == null)) {
            z4 = true;
        }
        return !z4;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (getView() != null) {
            Completable.create(new b(getView())).subscribe();
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, android.view.View.OnLongClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final boolean onLongClick(View view) {
        if (!this.f14383g) {
            return false;
        }
        int id2 = view.getId();
        if (id2 == R.id.mode_item) {
            RecyclerView.ViewHolder childViewHolder = ((RecyclerView) view.getParent()).getChildViewHolder(view);
            this.f14387k.a(childViewHolder, ke().getItem(childViewHolder.getAdapterPosition()), "edit_more_mode_tag", this.f14388l);
            Log.d(this.TAG, "moreModeItem onLongClick: " + childViewHolder.getAdapterPosition(), new Object[0]);
        } else if (id2 == R.id.mode_select_item_layout) {
            RecyclerView.ViewHolder childViewHolder2 = ((RecyclerView) view.getParent()).getChildViewHolder(view);
            this.f14387k.a(childViewHolder2, ((BaseEditCommonModeAdapter) this.f14389m.getAdapter()).getItem(childViewHolder2.getAdapterPosition()), "edit_common_mode_tag", this.f14389m);
            Log.d(this.TAG, "commonModeItem onLongClick: " + childViewHolder2.getAdapterPosition(), new Object[0]);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        Td();
        super.onStop();
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Eg();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 254) {
            animateViews(-1, false, (View) this.f14388l);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(null);
        list.add(null);
        if (ke() != null) {
            ke().setRotate(i10);
        }
        Log.d(this.TAG, "provideRotateItem type 0", new Object[0]);
        if (this.f14384h == null || this.f14388l == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f14388l.getChildCount(); i11++) {
            list.add(this.f14388l.getChildAt(i11));
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register: ", new Object[0]);
        ((S3.g) fVar).a(C0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        EditDragLayout editDragLayout = this.f14387k;
        if (editDragLayout != null) {
            editDragLayout.setEnabled(z4);
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister: ", new Object[0]);
        ((S3.g) fVar).b(C0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        if (ma()) {
            ah();
        } else if (this.f14388l.getItemDecorationCount() == 1) {
            this.f14388l.removeItemDecorationAt(0);
            this.f14388l.addItemDecoration(MiThemeCompat.getImpl().getOperationTab().getItemDecoration(getContext(), this));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        if (this.mCurrentMode == 254 && !this.e.v(254)) {
            Td();
            return;
        }
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14385i.getLayoutParams();
        layoutParams.height = C3290b.E();
        if (!this.f14391o) {
            layoutParams.width = C3290b.l();
        }
        layoutParams.gravity = 1;
        layoutParams.topMargin = C3290b.H();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            this.f14388l.setLayoutManager(new GridLayoutManager(getContext(), m9(), 1, false));
            ke().onAttachedToRecyclerView(this.f14388l);
        }
        if (this.f14388l.getItemDecorationCount() == 1) {
            this.f14388l.removeItemDecorationAt(0);
            this.f14388l.addItemDecoration(MiThemeCompat.getImpl().getOperationTab().getItemDecoration(getContext(), this));
        }
        DragMoreModeRecycleView dragMoreModeRecycleViewE6 = E6(getView());
        this.f14388l = dragMoreModeRecycleViewE6;
        dragMoreModeRecycleViewE6.setLayoutManager(new GridLayoutManager(getContext(), m9(), 1, false));
        ModeAdapter modeAdapterUd = ud();
        modeAdapterUd.setRotate(getCameraMainViewModel().a().f5062j);
        this.f14388l.setAdapter(modeAdapterUd);
        this.f14388l.setClickable(false);
        int dimensionPixelOffset = this.f14384h.getContext().getResources().getDimensionPixelOffset(R.dimen.cxa);
        this.f14388l.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        ViewGroup viewGroup = (ViewGroup) this.f14384h.findViewById(h.B() == 0 ? R.id.mode_edit_list_container : R.id.mode_edit_list_new_container);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        Rect rectX = C3290b.x();
        ViewGroup.LayoutParams layoutParams3 = this.f14388l.getLayoutParams();
        layoutParams3.height = rectX.height();
        if (this.f14391o) {
            layoutParams2.width = -1;
            layoutParams3.width = -1;
        } else {
            layoutParams2.width = -2;
            layoutParams3.width = rectX.width();
        }
        marginLayoutParams.topMargin = rectX.top - C3290b.g(22).top;
        viewGroup.setLayoutParams(marginLayoutParams);
        this.f14388l.setTag("edit_more_mode_tag");
        if (getView() != null) {
            if (h.B() != 0) {
                ((DragMoreModeRecycleView) this.f14384h.findViewById(R.id.mode_edit_list)).setAdapter(null);
            }
            if (h.B() != 1) {
                ((DragMoreModeRecycleView) this.f14384h.findViewById(R.id.mode_edit_list_new)).setAdapter(null);
            }
            ModeAdapter modeAdapter = (ModeAdapter) this.f14388l.getAdapter();
            if (modeAdapter != null) {
                modeAdapter.notifyDataSetChanged();
            }
            getView().requestLayout();
        }
        if (this.f14383g) {
            yh(false);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void yh(boolean z4) {
        int i10 = (!A0.isVerType() || this.f14391o) ? 0 : 1;
        DragCommonModeRecycleView dragCommonModeRecycleView = this.f14389m;
        Context context = getContext();
        if (dragCommonModeRecycleView.getLayoutManager() == null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(i10);
            dragCommonModeRecycleView.setLayoutManager(linearLayoutManager);
        } else {
            ((LinearLayoutManager) dragCommonModeRecycleView.getLayoutManager()).setOrientation(i10);
        }
        if (this.f14389m.getItemDecorationCount() == 1) {
            this.f14389m.removeItemDecorationAt(0);
        }
        DragCommonModeRecycleView dragCommonModeRecycleView2 = this.f14389m;
        getContext();
        dragCommonModeRecycleView2.addItemDecoration(new EditCommonModeItemDecoration());
        if (z4) {
            this.f14389m.setAdapter(null);
            this.f14389m.setAdapter(this.e != null ? MiThemeCompat.getImpl().getOperationTab().getAdapter(this.e.l(), this, this.f14391o) : null);
        } else if (this.f14389m.getAdapter() != null) {
            this.f14389m.getAdapter().notifyDataSetChanged();
        }
        this.f14389m.b(this.f14391o);
    }
}
