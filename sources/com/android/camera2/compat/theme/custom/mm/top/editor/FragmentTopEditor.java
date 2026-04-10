package com.android.camera2.compat.theme.custom.mm.top.editor;

import A.N2;
import A.RunnableC0616r0;
import A.T0;
import A.W1;
import A3.C0690h1;
import C3.a0;
import Ih.i;
import K2.f;
import K4.s;
import L0.J;
import L9.r;
import O1.C0968b;
import S3.g;
import V3.Y;
import V3.e1;
import V3.g1;
import V3.j1;
import Xe.m;
import Xe.u;
import Xe.w;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import b0.C1327v;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.C1537y;
import com.android.camera.log.Log;
import com.android.camera.ui.BlurBackgroundView;
import com.android.camera.ui.ConfirmBar;
import com.android.camera.ui.ViewOnClickListenerC1580k;
import com.android.camera2.compat.theme.custom.mm.top.F0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0017\u001a\u00020\rH\u0014J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\rH\u0016J(\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/editor/FragmentTopEditor;", "Lcom/android/camera/fragment/BaseFragment;", "Lcom/android/camera/protocol/protocols/HandleBackTrace;", "Lcom/android/camera/protocol/protocols/TopEditorProtocol;", "<init>", "()V", "confirmBar", "Lcom/android/camera/ui/ConfirmBar;", "topEditor", "Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditor;", "topEditorBlurBg", "Lcom/android/camera/ui/BlurBackgroundView;", "fragmentId", "", "getFragmentId", "()I", "getLogTag", "", "register", "", "modeCoordinator", "Lcom/android/camera/protocol/ModeCoordinator;", "unRegister", "getLayoutResourceId", "initView", "v", "Landroid/view/View;", "onBackEvent", "", "callingFrom", "provideAnimateElement", "newMode", "animateInElements", "", "Lio/reactivex/Completable;", "resetType", "initConfirmBar", "initTopEditor", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentTopEditor extends BaseFragment implements Y, g1 {
    private ConfirmBar confirmBar;
    private final int fragmentId = 3814;
    private TopEditor topEditor;
    private BlurBackgroundView topEditorBlurBg;

    private final void initConfirmBar(View v2) {
        ConfirmBar confirmBar = (ConfirmBar) v2.findViewById(R.id.top_editor_confirm_bar);
        this.confirmBar = confirmBar;
        if (confirmBar != null) {
            confirmBar.setTitle(R.string.gss);
            confirmBar.b.setOnClickListener(new ViewOnClickListenerC1580k(new s(this, 3), new a(0), confirmBar));
            confirmBar.setConfirmCallback(new RunnableC0616r0(this, 25));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initConfirmBar$lambda$19$lambda$18(FragmentTopEditor fragmentTopEditor) {
        Z.a.a().t(C1327v.class).ifPresent(new C0690h1(new b(fragmentTopEditor, 0), 26));
        TopEditorHelperKt.unLoadTopEditor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s initConfirmBar$lambda$19$lambda$18$lambda$16(FragmentTopEditor fragmentTopEditor, C1327v component) {
        l.f(component, "component");
        TopEditor topEditor = fragmentTopEditor.topEditor;
        if (topEditor != null) {
            List<com.android.camera.data.data.d> data = topEditor.getData();
            ArrayList arrayList = new ArrayList(m.y(data, 10));
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                String mValue = ((com.android.camera.data.data.d) it.next()).f12804p;
                l.e(mValue, "mValue");
                arrayList.add(Integer.valueOf(Integer.parseInt(mValue)));
            }
            component.E(arrayList, r.c());
            e1.impl().ifPresent(new E3.b(new C0968b(7), 25));
            j1.impl().ifPresent(new T0(new O1.l(6), 24));
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s initConfirmBar$lambda$19$lambda$18$lambda$16$lambda$15$lambda$11(e1 it) {
        l.f(it, "it");
        it.onConfigItemsUpdate();
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s initConfirmBar$lambda$19$lambda$18$lambda$16$lambda$15$lambda$13(j1 it) {
        l.f(it, "it");
        it.onConfigItemsUpdate();
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initConfirmBar$lambda$19$lambda$9(FragmentTopEditor fragmentTopEditor) {
        ArrayList arrayList;
        List<com.android.camera.data.data.d> data;
        List list = (List) Z.a.a().t(C1327v.class).map(new C1537y(new F0(fragmentTopEditor, 2), 1)).orElse(w.f10168a);
        TopEditor topEditor = fragmentTopEditor.topEditor;
        if (topEditor == null || (data = topEditor.getData()) == null) {
            arrayList = null;
        } else {
            List<com.android.camera.data.data.d> list2 = data;
            ArrayList arrayList2 = new ArrayList(m.y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                String mValue = ((com.android.camera.data.data.d) it.next()).f12804p;
                l.e(mValue, "mValue");
                arrayList2.add(Integer.valueOf(Integer.parseInt(mValue)));
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((Number) obj).intValue() != 176) {
                    arrayList.add(obj);
                }
            }
        }
        return !l.a(list, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List initConfirmBar$lambda$19$lambda$9$lambda$5(FragmentTopEditor fragmentTopEditor, C1327v c1327v) {
        return c1327v.C(fragmentTopEditor.mCurrentMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List initConfirmBar$lambda$19$lambda$9$lambda$6(lf.l lVar, Object obj) {
        return (List) lVar.invoke(obj);
    }

    private final void initTopEditor(View v2) {
        this.topEditor = (TopEditor) v2.findViewById(R.id.top_editor);
        this.topEditorBlurBg = (BlurBackgroundView) v2.findViewById(R.id.top_editor_blur_bg);
        View viewFindViewById = v2.findViewById(R.id.top_editor_blank_view_container);
        l.e(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        TopEditor topEditor = this.topEditor;
        if (topEditor != null) {
            topEditor.setBlankViewContainer(viewGroup);
        }
        View viewFindViewById2 = v2.findViewById(R.id.top_editor_container);
        Context context = getContext();
        if (context != null) {
            if (!Ih.d.a(getContext())) {
                BlurBackgroundView blurBackgroundView = this.topEditorBlurBg;
                if (blurBackgroundView != null) {
                    blurBackgroundView.setVisibility(8);
                }
                viewFindViewById2.setBackgroundColor(context.getColor(R.color.black));
                return;
            }
            BlurBackgroundView blurBackgroundView2 = this.topEditorBlurBg;
            if (blurBackgroundView2 != null) {
                blurBackgroundView2.setVisibility(0);
                blurBackgroundView2.setBlurAlpha(0.8f);
                blurBackgroundView2.setBlurRadius(104);
                int[] iArr = Ri.a.f8305a;
                int[] iArr2 = Ri.c.f8307a;
                i.b(blurBackgroundView2);
                for (int i10 = 0; i10 < 2; i10++) {
                    i.a(iArr[i10], blurBackgroundView2, iArr2[i10]);
                }
            }
            viewFindViewById2.setBackgroundColor(context.getColor(R.color.transparent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List provideAnimateElement$lambda$0(FragmentTopEditor fragmentTopEditor, C1327v c1327v) {
        return c1327v.C(fragmentTopEditor.mCurrentMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List provideAnimateElement$lambda$1(lf.l lVar, Object obj) {
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final We.s provideAnimateElement$lambda$2(List list, FragmentTopEditor fragmentTopEditor, C1327v it) {
        l.f(it, "it");
        it.E(list, r.c());
        TopEditor topEditor = fragmentTopEditor.topEditor;
        if (topEditor != null) {
            topEditor.setData(u.t0(it.getItems()));
        }
        Log.d(fragmentTopEditor.TAG, N2.g("data = ", it.getComponentValue(fragmentTopEditor.mCurrentMode)), new Object[0]);
        return We.s.f9920a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId, reason: from getter */
    public int getB() {
        return this.fragmentId;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.eds;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public String getLogTag() {
        return "FragmentTopEditor";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        initConfirmBar(v2);
        initTopEditor(v2);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // V3.Y
    public boolean onBackEvent(int callingFrom) {
        ImageButton btnCancel;
        ConfirmBar confirmBar = this.confirmBar;
        if (confirmBar == null || (btnCancel = confirmBar.getB()) == null) {
            return true;
        }
        btnCancel.callOnClick();
        return true;
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int newMode, List<Completable> animateInElements, int resetType) {
        AlertDialog exitDialog;
        super.provideAnimateElement(newMode, animateInElements, resetType);
        if (resetType == 4) {
            ConfirmBar confirmBar = this.confirmBar;
            if (confirmBar != null && (exitDialog = confirmBar.getD()) != null) {
                exitDialog.dismiss();
            }
            TopEditorHelperKt.unLoadTopEditor();
        }
        List<Integer> listInitConfigItem = (List) Z.a.a().t(C1327v.class).map(new J(new a0(this, 4), 3)).orElse(w.f10168a);
        if (listInitConfigItem.isEmpty()) {
            listInitConfigItem = TopEditorHelperKt.initConfigItem(getCameraMainViewModel().b());
        }
        Log.d(this.TAG, "data = " + listInitConfigItem, new Object[0]);
        Z.a.a().t(C1327v.class).ifPresent(new W1(new f(4, listInitConfigItem, this), 18));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        if (fVar != null) {
            ((g) fVar).a(g1.class, this);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        if (fVar != null) {
            ((g) fVar).b(g1.class, this);
        }
    }
}
