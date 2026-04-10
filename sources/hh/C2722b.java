package hh;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: hh.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2722b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f22511a;

    public C2722b(float f10) {
        this.f22511a = f10;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        l.f(view, "view");
        l.f(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f22511a);
    }
}
