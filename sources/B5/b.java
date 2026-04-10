package B5;

import A.Q;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f1076a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1077c;

    public final void a(int i10, View view) {
        this.f1076a = Integer.valueOf(i10);
        this.b = view;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ListItemData{mIndexInAdapter=");
        sb2.append(this.f1076a);
        sb2.append(", mView=");
        sb2.append(this.b);
        sb2.append(", mIsMostVisibleItemChanged=");
        return Q.g(sb2, this.f1077c, '}');
    }
}
