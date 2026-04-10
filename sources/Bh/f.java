package Bh;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.annotation.NonNull;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1285a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f1286c;
    public final Dh.e d;

    public f(@NonNull Context context, @NonNull View view) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.miuiPopupMenu, C3113a.c.miuiPopupMenuStyle, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.miuiPopupMenu_miuiPopupTheme, 0);
            if (resourceId != 0) {
                this.f1285a = new ContextThemeWrapper(context, resourceId);
            } else {
                this.f1285a = context;
            }
            this.b = view;
            new miuix.appcompat.internal.view.menu.d(this.f1285a);
            Dh.e eVar = new Dh.e(context, null);
            this.d = eVar;
            eVar.f28891d0 = false;
            eVar.setClippingEnabled(true);
            eVar.f28887a0 = false;
            eVar.f28891d0 = true;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
