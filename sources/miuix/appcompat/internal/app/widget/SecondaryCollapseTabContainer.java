package miuix.appcompat.internal.app.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import miuix.springback.view.SpringBackLayout;

/* JADX INFO: loaded from: classes6.dex */
public class SecondaryCollapseTabContainer extends SpringBackLayout implements q {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @NonNull
    public final SecondaryTabContainerView f25198l0;

    public SecondaryCollapseTabContainer(Context context) {
        super(context, null);
        setScrollOrientation(1);
        SecondaryTabContainerView secondaryTabContainerView = new SecondaryTabContainerView(context);
        this.f25198l0 = secondaryTabContainerView;
        addView(secondaryTabContainerView);
        secondaryTabContainerView.setContentHeight(secondaryTabContainerView.getTabContainerHeight());
        setTarget(secondaryTabContainerView);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void a(int i10) {
        this.f25198l0.a(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void c(@NonNull ActionBar.Tab tab, boolean z4) {
        this.f25198l0.c(tab, z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void d(int i10) {
        this.f25198l0.d(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void e(@NonNull ActionBar.Tab tab, int i10, boolean z4) {
        this.f25198l0.e(tab, i10, z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    @NonNull
    public final ViewGroup f() {
        return this;
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void g(int i10) {
        this.f25198l0.setFilteredTab(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void h() {
        this.f25198l0.h();
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        this.f25198l0.getClass();
    }

    @Override // miuix.springback.view.SpringBackLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        SecondaryTabContainerView secondaryTabContainerView = this.f25198l0;
        boolean z7 = false;
        View childAt = secondaryTabContainerView.getChildAt(0);
        if (childAt != null && childAt.getWidth() > secondaryTabContainerView.getWidth()) {
            z7 = true;
        }
        setSpringBackEnable(z7);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
        this.f25198l0.getClass();
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        this.f25198l0.onPageSelected(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setParentBlurEnabled(boolean z4) {
        this.f25198l0.setParentBlurEnabled(z4);
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setTabSelected(int i10) {
        this.f25198l0.setTabSelected(i10);
    }
}
