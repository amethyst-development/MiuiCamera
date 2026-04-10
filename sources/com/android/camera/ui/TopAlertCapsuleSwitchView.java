package com.android.camera.ui;

import A.C0628t2;
import A.N2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.IVisibleStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes2.dex */
public class TopAlertCapsuleSwitchView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16682a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<Integer> f16683c;
    public int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Integer> f16684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.android.camera.data.data.c f16685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<com.android.camera.data.data.d> f16686h;

    public TopAlertCapsuleSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16682a = -1;
        this.f16683c = new ArrayList();
        this.f16684f = new ArrayList();
        this.f16686h = new ArrayList();
        this.b = Xb.I.b(getContext());
        this.d = (int) context.getResources().getDimension(R.dimen.diw);
        this.e = (int) context.getResources().getDimension(R.dimen.div);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: com.android.camera.ui.AdaptiveTextView */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: com.android.camera.ui.m0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v16 */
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
    public final void a(boolean z4) {
        AnimConfig animConfig;
        float f10;
        int i10;
        int i11;
        int i12;
        TopAlertCapsuleSwitchView topAlertCapsuleSwitchView = this;
        ?? r12 = 0;
        int i13 = 1;
        if (topAlertCapsuleSwitchView.f16686h.isEmpty()) {
            return;
        }
        int iIntValue = ((topAlertCapsuleSwitchView.e - topAlertCapsuleSwitchView.f16683c.get(topAlertCapsuleSwitchView.f16682a).intValue()) - ((getChildCount() - 1) * topAlertCapsuleSwitchView.d)) / 2;
        topAlertCapsuleSwitchView.f16684f.clear();
        int i14 = 0;
        int iIntValue2 = 0;
        int i15 = 0;
        while (i14 < getChildCount()) {
            if (i14 > 0) {
                i15 = (iIntValue * i14) + iIntValue2;
            }
            topAlertCapsuleSwitchView.f16684f.add(i14, Integer.valueOf(i15));
            iIntValue2 += i14 == topAlertCapsuleSwitchView.f16682a ? topAlertCapsuleSwitchView.f16683c.get(i14).intValue() : topAlertCapsuleSwitchView.d;
            i14++;
        }
        if (z4) {
            int i16 = 0;
            while (i16 < getChildCount()) {
                m0 m0Var = (m0) topAlertCapsuleSwitchView.getChildAt(i16);
                m0Var.setEnabled(r12);
                int i17 = topAlertCapsuleSwitchView.f16682a;
                String str = m0Var.f16954a;
                String str2 = m0Var.b;
                String str3 = m0Var.f16955c;
                if (i17 == i16) {
                    float fIntValue = topAlertCapsuleSwitchView.f16684f.get(i16).intValue();
                    if (m0Var.getTag().equals(Integer.valueOf(i16))) {
                        float right = m0Var.f16961k ? m0Var.f16971u - m0Var.getRight() : m0Var.getLeft();
                        float f11 = m0Var.e;
                        float maxLength = m0Var.getMaxLength();
                        AnimConfig animConfig2 = new AnimConfig();
                        float[] fArr = new float[i13];
                        fArr[r12] = 300.0f;
                        AnimConfig ease = animConfig2.setEase(6, fArr);
                        TransitionListener[] transitionListenerArr = new TransitionListener[i13];
                        transitionListenerArr[r12] = new l0(m0Var);
                        AnimConfig animConfigAddListeners = ease.addListeners(transitionListenerArr);
                        AnimConfig animConfig3 = new AnimConfig();
                        float[] fArr2 = new float[i13];
                        fArr2[r12] = 300.0f;
                        AnimConfig ease2 = animConfig3.setEase(6, fArr2);
                        TransitionListener[] transitionListenerArr2 = new TransitionListener[i13];
                        transitionListenerArr2[r12] = new k0(m0Var, r12);
                        AnimConfig animConfigAddListeners2 = ease2.addListeners(transitionListenerArr2);
                        m0Var.f16969s.setAlpha(0.0f);
                        m0Var.f16969s.setVisibility(r12);
                        AnimState animState = new AnimState(IVisibleStyle.VisibleType.HIDE);
                        ViewProperty viewProperty = ViewProperty.AUTO_ALPHA;
                        i11 = i16;
                        Folme.useAt(m0Var.f16969s).state().fromTo(animState.add(viewProperty, 0.0d), new AnimState(IVisibleStyle.VisibleType.SHOW).add(viewProperty, 1.0d), new AnimConfig().setEase(6, 300.0f).setDelay(100L));
                        Folme.useValue(new Object[0]).setFlags(1L).setTo(str3, Float.valueOf(f11), str2, Float.valueOf(right)).to(str3, Float.valueOf(maxLength), str2, Float.valueOf(fIntValue), animConfigAddListeners);
                        Folme.useValue(new Object[0]).setFlags(1L).setTo(str, Float.valueOf(0.0f)).to(str, Float.valueOf(m0Var.d), animConfigAddListeners2);
                    } else {
                        i11 = i16;
                    }
                    i12 = 1;
                } else {
                    int i18 = i16;
                    float fIntValue2 = topAlertCapsuleSwitchView.f16684f.get(i18).intValue();
                    if (m0Var.getTag().equals(Integer.valueOf(i18))) {
                        float right2 = m0Var.f16961k ? m0Var.f16971u - m0Var.getRight() : m0Var.getLeft();
                        float width = m0Var.getWidth();
                        float f12 = m0Var.e;
                        AnimConfig animConfigAddListeners3 = new AnimConfig().setEase(6, 300.0f).addListeners(new l0(m0Var));
                        AnimConfig animConfigAddListeners4 = new AnimConfig().setEase(6, 300.0f).addListeners(new k0(m0Var, 0));
                        if (m0Var.f16969s == null) {
                            f10 = fIntValue2;
                            i11 = i18;
                            animConfig = animConfigAddListeners4;
                            i10 = 0;
                        } else {
                            AnimState animState2 = new AnimState(IVisibleStyle.VisibleType.SHOW);
                            ViewProperty viewProperty2 = ViewProperty.AUTO_ALPHA;
                            animConfig = animConfigAddListeners4;
                            AnimState animStateAdd = animState2.add(viewProperty2, 1.0d);
                            f10 = fIntValue2;
                            i10 = 0;
                            i11 = i18;
                            Folme.useAt(m0Var.f16969s).state().fromTo(animStateAdd, new AnimState(IVisibleStyle.VisibleType.HIDE).add(viewProperty2, 0.0d), new AnimConfig().setEase(6, 100.0f));
                        }
                        Folme.useValue(new Object[i10]).setFlags(1L).setTo(str3, Float.valueOf(width), str2, Float.valueOf(right2)).to(str3, Float.valueOf(f12), str2, Float.valueOf(f10), animConfigAddListeners3);
                        Folme.useValue(new Object[i10]).setFlags(1L).setTo(str, Float.valueOf(m0Var.f16967q)).to(str, Float.valueOf(0.0f), animConfig);
                    } else {
                        i11 = i18;
                    }
                    i12 = 1;
                }
                i16 = i11 + 1;
                r12 = 0;
                i13 = i12;
                topAlertCapsuleSwitchView = this;
            }
            topAlertCapsuleSwitchView = this;
        } else {
            int i19 = 0;
            while (i19 < getChildCount()) {
                m0 m0Var2 = (m0) topAlertCapsuleSwitchView.getChildAt(i19);
                int i20 = m0.f16953w;
                float f13 = ((f0.u0) Z.a.i().v(f0.u0.class)).b.g() ? 51.0f : 38.0f;
                if (i19 != topAlertCapsuleSwitchView.f16682a) {
                    f13 = 0.0f;
                }
                m0Var2.setCurrentBgAlphaValue(f13);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) m0Var2.getLayoutParams();
                marginLayoutParams.setMarginStart(topAlertCapsuleSwitchView.f16684f.get(i19).intValue());
                marginLayoutParams.topMargin = (int) getContext().getResources().getDimension(R.dimen.diu);
                marginLayoutParams.bottomMargin = (int) getContext().getResources().getDimension(R.dimen.diu);
                marginLayoutParams.width = i19 == topAlertCapsuleSwitchView.f16682a ? topAlertCapsuleSwitchView.f16683c.get(i19).intValue() : topAlertCapsuleSwitchView.d;
                marginLayoutParams.height = topAlertCapsuleSwitchView.d;
                topAlertCapsuleSwitchView.getChildAt(i19).setLayoutParams(marginLayoutParams);
                i19++;
            }
        }
        String str4 = topAlertCapsuleSwitchView.f16686h.get(topAlertCapsuleSwitchView.f16682a).f12804p;
        Log.d("TopAlertCapsuleSwitchView", N2.g("setComponent softlight value : ", str4), new Object[0]);
        com.android.camera.data.data.c cVar = topAlertCapsuleSwitchView.f16685g;
        e0.q qVarF = Z.a.f();
        cVar.setComponentValue(qVarF.B(qVarF.f21573r), str4);
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.i7(515);
        }
        int i21 = topAlertCapsuleSwitchView.f16682a;
        List<com.android.camera.data.data.d> list = topAlertCapsuleSwitchView.f16686h;
        if (list == null || list.size() <= i21 || i21 < 0) {
            return;
        }
        topAlertCapsuleSwitchView.b(topAlertCapsuleSwitchView.getChildAt(i21), topAlertCapsuleSwitchView.f16686h.get(i21), true);
    }

    public final void b(View view, com.android.camera.data.data.d dVar, boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        String string = TextUtils.isEmpty(dVar.f12802n) ? getResources().getString(dVar.f12799k) : dVar.f12802n;
        if (dVar.f12801m > 0) {
            string = getResources().getString(dVar.f12801m);
        }
        sb2.append(string);
        if (z4) {
            sb2.append(", ");
            sb2.append(getResources().getString(R.string.eu1));
        }
        view.setContentDescription(sb2.toString());
    }

    public List<Integer> getmChildMaxLength() {
        return this.f16683c;
    }

    public int getmChildMinLength() {
        return this.d;
    }

    public List<Integer> getmChildTargetMarginStart() {
        return this.f16684f;
    }

    public com.android.camera.data.data.c getmComponentData() {
        return this.f16685g;
    }

    public List<com.android.camera.data.data.d> getmComponentDataItems() {
        return this.f16686h;
    }

    public int getmCurrentIndex() {
        return this.f16682a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
    
        a(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b1, code lost:
    
        return;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        int i10 = 0;
        Log.d("TopAlertCapsuleSwitchView", "CapsuleSwitch onClick: " + view.getTag(), new Object[0]);
        if (Z3.a.b() || !isEnabled() || view.getTag() == null || !(view.getTag() instanceof Integer)) {
            return;
        }
        String strValueOf = String.valueOf(view.getTag());
        String str2 = C1426a.f11683a;
        switch (strValueOf.hashCode()) {
            case 48:
                str = !strValueOf.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? null : "torch_warm";
                break;
            case 49:
                str = !strValueOf.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? null : "torch_natural";
                break;
            case 50:
                str = !strValueOf.equals(ExifInterface.GPS_MEASUREMENT_2D) ? null : "torch_cold";
                break;
            default:
                str = null;
                break;
        }
        G4.a.f("attr_flash_mode", str, null, "none");
        while (true) {
            if (i10 < getChildCount()) {
                if (!getChildAt(i10).isEnabled()) {
                    return;
                }
                if (!view.getTag().equals(getChildAt(i10).getTag())) {
                    i10++;
                } else {
                    if (i10 == this.f16682a) {
                        if (C0628t2.f402f.d) {
                            view.sendAccessibilityEvent(32768);
                            return;
                        }
                        return;
                    }
                    this.f16682a = i10;
                }
            }
        }
    }

    public void setmChildMaxLength(List<Integer> list) {
        this.f16683c = list;
    }

    public void setmChildMinLength(int i10) {
        this.d = i10;
    }

    public void setmChildTargetMarginStart(List<Integer> list) {
        this.f16684f = list;
    }

    public void setmComponentData(com.android.camera.data.data.c cVar) {
        this.f16685g = cVar;
    }

    public void setmComponentDataItems(List<com.android.camera.data.data.d> list) {
        this.f16686h = list;
    }

    public void setmCurrentIndex(int i10) {
        this.f16682a = i10;
    }

    public void setmIsRTL(boolean z4) {
        this.b = z4;
    }
}
