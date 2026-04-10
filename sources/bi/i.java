package bi;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import ii.C2780a;
import ii.C2781b;
import miuix.internal.widget.ActionSheetRootView;
import miuix.internal.widget.AlertActionSheet;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements InterfaceC1405c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertActionSheet f11589a;

    public i(AlertActionSheet alertActionSheet) {
        this.f11589a = alertActionSheet;
    }

    @Override // bi.InterfaceC1405c
    @Nullable
    public final View a() {
        return null;
    }

    @Override // bi.InterfaceC1405c
    public final int[] b(Context context, WindowInsets windowInsets) {
        int iMax;
        boolean z4 = C2780a.f22801g;
        AlertActionSheet alertActionSheet = this.f11589a;
        int i10 = (z4 && C2781b.c(context)) ? alertActionSheet.f25689f : alertActionSheet.f25690g;
        if (windowInsets == null || Build.VERSION.SDK_INT < 30) {
            iMax = i10;
        } else {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            int iMax2 = Math.max(i10, insets.left);
            int iMax3 = Math.max(i10, insets.right);
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
            int iMax4 = Math.max(iMax2, insets2.left);
            iMax = Math.max(iMax3, insets2.right);
            boolean z7 = iMax4 == insets2.left;
            boolean z10 = iMax == insets2.right;
            if (z7 && alertActionSheet.f25696m) {
                iMax4 += i10;
            }
            if (z10 && alertActionSheet.f25696m) {
                iMax += i10;
            }
            if (!z7) {
                int i11 = insets.left;
                iMax4 = iMax4 == i11 ? i11 + i10 : i10;
            }
            if (!z10) {
                int i12 = insets.right;
                if (iMax == i12) {
                    i10 += i12;
                }
                iMax = i10;
            }
            i10 = iMax4;
        }
        return new int[]{i10, iMax};
    }

    @Override // bi.InterfaceC1405c
    @RequiresApi(api = 30)
    public final int[] c(Context context, WindowInsets windowInsets) {
        boolean z4 = C2780a.f22801g;
        AlertActionSheet alertActionSheet = this.f11589a;
        int i10 = (z4 && C2781b.c(context)) ? alertActionSheet.f25689f : alertActionSheet.f25690g;
        if (windowInsets == null) {
            return new int[]{i10, i10};
        }
        miuix.internal.widget.a aVar = alertActionSheet.e;
        Insets insetsIgnoringVisibility = (aVar == null || !aVar.f25732P) ? windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()) : windowInsets.getInsets(WindowInsets.Type.systemBars());
        Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        boolean zF = Ih.a.f(context);
        int iMax = Math.max(Math.max(insetsIgnoringVisibility.top, insets.top), i10);
        int i11 = C2780a.b ? alertActionSheet.f25693j : alertActionSheet.f25692i;
        int i12 = insetsIgnoringVisibility.bottom;
        if (i12 != 0 || !zF) {
            i11 = i12;
        }
        return new int[]{iMax, Math.max(i11, insets.bottom) + i10};
    }

    @Override // bi.InterfaceC1405c
    public final EnumC1404b d() {
        return EnumC1404b.f11582m;
    }

    @Override // bi.InterfaceC1405c
    public final int e(Context context, int i10, WindowInsets windowInsets) {
        int i11;
        int iMax;
        int iMax2;
        boolean z4;
        int iMax3;
        int i12;
        int iMax4;
        if (windowInsets == null || Build.VERSION.SDK_INT < 30) {
            i11 = 0;
            iMax = 0;
            iMax2 = 0;
            z4 = false;
        } else {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
            int i13 = insets.left;
            int i14 = insets.right + i13;
            int i15 = insets2.left;
            int i16 = insets2.right + i15 + i14;
            iMax2 = Math.max(i13, i15);
            z4 = iMax2 == insets2.left;
            iMax = Math.max(insets.right, insets2.right);
            i11 = iMax == insets2.right ? 1 : 0;
            i = i16;
        }
        int iQ = Ih.k.q(context, i10 - i);
        AlertActionSheet alertActionSheet = this.f11589a;
        if (iQ > 0 && iQ <= 360) {
            iMax3 = (!z4 || alertActionSheet.f25696m) ? alertActionSheet.f25689f + iMax2 : Math.max(iMax2, alertActionSheet.f25689f);
            if (i11 == 0 || alertActionSheet.f25696m) {
                i12 = alertActionSheet.f25689f;
                iMax4 = i12 + iMax;
            } else {
                iMax4 = Math.max(iMax, alertActionSheet.f25689f);
            }
        } else {
            if (360 >= iQ || iQ > 394) {
                return alertActionSheet.f25691h;
            }
            iMax3 = (!z4 || alertActionSheet.f25696m) ? alertActionSheet.f25690g + iMax2 : Math.max(iMax2, alertActionSheet.f25690g);
            if (i11 == 0 || alertActionSheet.f25696m) {
                i12 = alertActionSheet.f25690g;
                iMax4 = i12 + iMax;
            } else {
                iMax4 = Math.max(iMax, alertActionSheet.f25690g);
            }
        }
        return (i10 - iMax3) - iMax4;
    }

    @Override // bi.InterfaceC1405c
    public final Point f(Rect rect, Point point, Point point2, ActionSheetRootView actionSheetRootView) {
        int i10 = (point.x - point2.x) / 2;
        Point point3 = new Point();
        int iMax = Math.max(rect.left, i10);
        int i11 = point.x;
        int i12 = point2.x;
        int i13 = (i11 - iMax) - i12;
        int i14 = rect.right;
        if (i13 < i14) {
            iMax = (i11 - i14) - i12;
        }
        point3.x = iMax;
        point3.y = point.y - (point2.y + rect.bottom);
        return point3;
    }
}
