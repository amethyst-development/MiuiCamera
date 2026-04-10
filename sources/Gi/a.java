package Gi;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Hi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3207a;

    public a(b bVar) {
        this.f3207a = bVar;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        int childCount = ((ViewGroup) view).getChildCount();
        b bVar = this.f3207a;
        if (childCount == 1) {
            bVar.f3209f.get(Integer.valueOf(view.getId())).f2969c = view;
        }
        List<Fi.c> list = bVar.e.get(view);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Fi.c cVar : list) {
            if (cVar.f2968a == view2.getId()) {
                cVar.f2969c = view2;
            }
        }
    }
}
