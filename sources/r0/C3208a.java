package r0;

import Mf.f;
import ca.e;
import com.android.camera.description.DescriptionActivity;
import com.android.camera.log.Log;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.app.widget.ActionBarView;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3208a implements ActionBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionBarView f27796a;
    public final /* synthetic */ ActionBar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DescriptionActivity f27797c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C3208a(DescriptionActivity descriptionActivity, ActionBarView actionBarView, ActionBar actionBar) {
        this.f27797c = descriptionActivity;
        this.f27796a = actionBarView;
        this.b = actionBar;
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        StringBuilder sbG = f.g(i10, "tab ", " is scrolled, mode is ");
        sbG.append(this.f27797c.e.get(i10));
        Log.i("DescriptionActivity", sbG.toString(), new Object[0]);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        this.f27796a.post(new e(this, i10, 1, this.b));
    }
}
