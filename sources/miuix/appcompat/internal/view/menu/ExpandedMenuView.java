package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import miuix.appcompat.internal.view.menu.d;

/* JADX INFO: loaded from: classes6.dex */
public final class ExpandedMenuView extends ListView implements d.c, i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f25280a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
    }

    @Override // miuix.appcompat.internal.view.menu.d.c
    public final boolean a(f fVar, int i10) {
        return this.f25280a.q(fVar, i10);
    }

    @Override // miuix.appcompat.internal.view.menu.i
    public final boolean b(int i10) {
        return false;
    }

    @Override // miuix.appcompat.internal.view.menu.i
    public final void c(d dVar) {
        this.f25280a = dVar;
    }

    @Override // miuix.appcompat.internal.view.menu.i
    public final boolean d() {
        return false;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        a((f) getAdapter().getItem(i10), 0);
    }
}
