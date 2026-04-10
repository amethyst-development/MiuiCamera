package miuix.appcompat.internal.app.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import miuix.springback.view.SpringBackLayout;

/* JADX INFO: loaded from: classes6.dex */
public class SecondaryExpandTabContainer extends SpringBackLayout implements q {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @NonNull
    public final r f25199l0;

    public SecondaryExpandTabContainer(Context context) {
        super(context, null);
        setScrollOrientation(1);
        r rVar = new r(context);
        this.f25199l0 = rVar;
        addView(rVar);
        rVar.setContentHeight(rVar.getTabContainerHeight());
        setTarget(rVar);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void a(int i10) {
        this.f25199l0.a(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void c(@NonNull ActionBar.Tab tab, boolean z4) {
        this.f25199l0.c(tab, z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void d(int i10) {
        this.f25199l0.d(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void e(@NonNull ActionBar.Tab tab, int i10, boolean z4) {
        this.f25199l0.e(tab, i10, z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    @NonNull
    public final ViewGroup f() {
        return this;
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void g(int i10) {
        this.f25199l0.setFilteredTab(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void h() {
        this.f25199l0.h();
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        this.f25199l0.getClass();
    }

    @Override // miuix.springback.view.SpringBackLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        r rVar = this.f25199l0;
        boolean z7 = false;
        View childAt = rVar.getChildAt(0);
        if (childAt != null && childAt.getWidth() > rVar.getWidth()) {
            z7 = true;
        }
        setSpringBackEnable(z7);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
        this.f25199l0.getClass();
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        this.f25199l0.onPageSelected(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setParentBlurEnabled(boolean z4) {
        this.f25199l0.setParentBlurEnabled(z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setTabSelected(int i10) {
        this.f25199l0.setTabSelected(i10);
    }
}
