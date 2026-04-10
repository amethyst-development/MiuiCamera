package com.android.camera.fragment.dual;

import A.C0611q;
import A.M2;
import M.i;
import S3.f;
import T.b;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.InterfaceC1100v0;
import Wb.g;
import Xb.x;
import a2.c;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.android.camera.ui.zoom.ZoomIndexButtonsLayout;
import com.android.camera.ui.zoom.ZoomTextImageView;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentDualMenu extends BaseFragment implements InterfaceC1100v0, ZoomIndexButtonsLayout.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZoomIndexButtonsLayout f14090a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14091c;
    public final ArrayList d = new ArrayList();
    public ValueAnimator e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14092a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(int i10) {
            this.f14092a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentDualMenu.this.f14090a.a(this.f14092a, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: S */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ac(View view) {
        final float fFloatValue = ((Float) ((Pair) view.getTag()).second).floatValue();
        if (this.f14091c != fFloatValue) {
            this.f14091c = fFloatValue;
            a aVar = this.b;
            if (aVar != null) {
                this.f14090a.removeCallbacks(aVar);
            }
        }
        if (!Z3.a.h()) {
            C1439d.f().k();
        }
        Log.d(this.TAG, "stopZoomRatioAnimator()", new Object[0]);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e.cancel();
        }
        final float fZ = Ag.a.z(h.J(this.mCurrentMode));
        ValueAnimator valueAnimatorI = g.i(fZ, fFloatValue);
        this.e = valueAnimatorI;
        valueAnimatorI.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a2.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                InterfaceC1098u0 interfaceC1098u0A;
                float fFloatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                x.a aVar2 = Wb.g.f9891f;
                if (aVar2 != null) {
                    float fB = aVar2.b(fFloatValue2);
                    float f10 = fZ;
                    float f11 = fFloatValue;
                    if (fB < Math.min(f10, f11) || fB > Math.max(f10, f11) || (interfaceC1098u0A = InterfaceC1098u0.a()) == null) {
                        return;
                    }
                    interfaceC1098u0A.I1(fB, 4);
                }
            }
        });
        this.e.addListener(new c(this, fFloatValue));
        M2.i(this.e);
        this.e.start();
    }

    @Override // V3.InterfaceC1100v0
    public final void Re() {
        a aVar;
        float fZ = Ag.a.z(h.J(this.mCurrentMode));
        int iIndexOf = this.f14090a.f17106c.indexOf(Float.valueOf(fZ));
        if ((fZ != this.f14091c || iIndexOf != -1) && (aVar = this.b) != null) {
            this.f14090a.removeCallbacks(aVar);
        }
        this.f14091c = fZ;
        if (iIndexOf == -1) {
            this.f14090a.a(iIndexOf, true);
            return;
        }
        a aVar2 = new a(iIndexOf);
        this.b = aVar2;
        this.f14090a.postDelayed(aVar2, 1000L);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(2, new int[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 177;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ec4;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentDualMenu";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14090a = (ZoomIndexButtonsLayout) view.findViewById(R.id.zoom_index_buttons_layout);
        ArrayList arrayList = this.d;
        arrayList.clear();
        for (float f10 : h.N(this.mCurrentMode, false)) {
            arrayList.add(Float.valueOf(f10));
        }
        ZoomIndexButtonsLayout zoomIndexButtonsLayout = this.f14090a;
        zoomIndexButtonsLayout.b = this;
        ArrayList arrayList2 = zoomIndexButtonsLayout.f17106c;
        if (arrayList2 == null || arrayList2.size() <= 0 || !zoomIndexButtonsLayout.f17106c.containsAll(arrayList) || !arrayList.containsAll(zoomIndexButtonsLayout.f17106c)) {
            zoomIndexButtonsLayout.removeAllViews();
            zoomIndexButtonsLayout.f17106c = arrayList;
            zoomIndexButtonsLayout.f17105a = -1;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ZoomTextImageView zoomTextImageView = new ZoomTextImageView(zoomIndexButtonsLayout.getContext(), false, false);
                zoomTextImageView.c(4, 160);
                zoomTextImageView.setVisibility(0);
                Float f11 = (Float) arrayList.get(i10);
                float fFloatValue = f11.floatValue();
                zoomTextImageView.setTag(new Pair(Integer.valueOf(i10), f11));
                zoomTextImageView.d(fFloatValue, false);
                int i11 = zoomIndexButtonsLayout.e;
                zoomIndexButtonsLayout.addView(zoomTextImageView, new ViewGroup.LayoutParams(i11, i11));
                zoomTextImageView.setRotation(zoomIndexButtonsLayout.f17107f);
                zoomTextImageView.setOnClickListener(zoomIndexButtonsLayout);
                i.i(zoomTextImageView);
            }
        }
        this.f14090a.setDegree(getDegree());
        this.f14090a.setSelect(Ag.a.z(h.J(this.mCurrentMode)));
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        a aVar;
        ZoomIndexButtonsLayout zoomIndexButtonsLayout = this.f14090a;
        if (zoomIndexButtonsLayout != null && (aVar = this.b) != null) {
            zoomIndexButtonsLayout.removeCallbacks(aVar);
        }
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new Qc.c(8));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomIndexButtonsLayout zoomIndexButtonsLayout = this.f14090a;
        for (int i11 = 0; i11 < zoomIndexButtonsLayout.getChildCount(); i11++) {
            list.add(zoomIndexButtonsLayout.getChildAt(i11));
        }
        zoomIndexButtonsLayout.f17107f = i10;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1100v0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1100v0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14090a.getLayoutParams();
        layoutParams.topMargin = C3290b.n().b.f();
        layoutParams.height = C3290b.w();
        this.f14090a.setLayoutParams(layoutParams);
    }
}
