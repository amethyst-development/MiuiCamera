package com.xiaomi.camera.mode.doc.ui.fragments;

import A.C0655z;
import Sa.d;
import Sa.f;
import Xb.C1113c;
import Xe.m;
import Za.c;
import android.animation.Animator;
import android.os.Bundle;
import android.view.View;
import bb.InterfaceC1367a;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView;
import io.reactivex.Completable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0014J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u001c\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014J(\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00072\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\""}, d2 = {"Lcom/xiaomi/camera/mode/doc/ui/fragments/FragmentDocShot;", "Lcom/xiaomi/camera/base/ui/fragments/BaseFragmentV2;", "<init>", "()V", "docTransitionView", "Lcom/xiaomi/camera/mode/doc/ui/widgets/DocTransitionView;", "fragmentId", "", "getFragmentId", "()I", "getLogTag", "", "getLayoutResourceId", "unRegister", "", "modeCoordinator", "Lcom/android/camera/protocol/ModeCoordinator;", "initView", "v", "Landroid/view/View;", "updateView", "savedInstanceState", "Landroid/os/Bundle;", "notifyLayoutResetType", "", "provideAnimateElement", "newMode", "animateInElements", "", "Lio/reactivex/Completable;", "resetType", "isTransitioning", "TransitionProxy", "Companion", "mode-doc_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentDocShot extends BaseFragmentV2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18492c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DocTransitionView f18493a;
    public final int b = 4090;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        f18492c = (C3594c.d() || C3594c.c()) ? 8 : 22;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return f.fragment_doc_shot;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentDocShot";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        this.f18493a = (DocTransitionView) v2.findViewById(d.doc_transition_view);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int newMode, List<Completable> animateInElements, int resetType) {
        super.provideAnimateElement(newMode, animateInElements, resetType);
        List listA = m.A(256, 512);
        if ((listA instanceof Collection) && listA.isEmpty()) {
            return;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if ((((Number) it.next()).intValue() & resetType) != 0) {
                Log.d(this.TAG, "provideAnimateElement: cancel transition", new Object[0]);
                DocTransitionView docTransitionView = this.f18493a;
                if (docTransitionView != null) {
                    docTransitionView.clearAnimation();
                    C1113c.a(new Animator[]{docTransitionView.f18526f}, Yb.d.f10301a);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        DocTransitionView docTransitionView = this.f18493a;
        if (docTransitionView != null) {
            docTransitionView.clearAnimation();
            C1113c.a(new Animator[]{docTransitionView.f18526f}, Yb.d.f10301a);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View v2, Bundle savedInstanceState) {
        super.updateView(v2, savedInstanceState);
        DocTransitionView docTransitionView = this.f18493a;
        if (docTransitionView == null || docTransitionView.getVisibility() != 0) {
            InterfaceC1367a.impl().ifPresent(new C0655z(new c(this, 0), 15));
        }
    }
}
