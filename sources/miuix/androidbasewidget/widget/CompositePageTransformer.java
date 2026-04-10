package miuix.androidbasewidget.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.OriginalViewPager2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class CompositePageTransformer implements OriginalViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f24301a = new ArrayList();

    @Override // androidx.viewpager2.widget.OriginalViewPager2.PageTransformer
    public final void transformPage(@NonNull View view, float f10) {
        Iterator it = this.f24301a.iterator();
        while (it.hasNext()) {
            ((OriginalViewPager2.PageTransformer) it.next()).transformPage(view, f10);
        }
    }
}
