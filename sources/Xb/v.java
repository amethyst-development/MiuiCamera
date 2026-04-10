package Xb;

import A.C0589l2;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f10135a = new ArrayList();
    public static int b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10136a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f10137c;
    }

    /* JADX DEBUG: Duplicate block (B:8:0x002f) to fix multi-entry loop: BACK_EDGE: B:8:0x002f -> B:9:0x0030 */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0030, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(int i10, View view) {
        View view2;
        a aVar;
        ArrayList arrayList = f10135a;
        int i11 = 0;
        if (i10 == 0) {
            b = 0;
            arrayList.clear();
        }
        Log.i("LayoutUtils", b(i10, view, b).toString(), new Object[0]);
        if (view.getParent() instanceof View) {
            view2 = (View) view.getParent();
            while (true) {
                if (view2 != null) {
                    if (view2.getVisibility() != 0 || view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                        break;
                    } else if (view2.getParent() instanceof View) {
                        view2 = (View) view2.getParent();
                    }
                } else if (view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0) {
                    int i12 = b;
                    a aVar2 = new a();
                    aVar2.f10136a = i10;
                    aVar2.b = i12;
                    aVar2.f10137c = view;
                    arrayList.add(aVar2);
                }
            }
            int i13 = 1;
            b++;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    a(i10 + 1, viewGroup.getChildAt(i14));
                }
            }
            if (i10 == 0) {
                Log.i("LayoutUtils", "********************detectOverlappingViews********************", new Object[0]);
                int i15 = 0;
                while (i15 < arrayList.size()) {
                    a aVar3 = (a) arrayList.get(i15);
                    if (!(aVar3.f10137c instanceof ViewGroup)) {
                        Rect rect = new Rect();
                        aVar3.f10137c.getGlobalVisibleRect(rect);
                        int i16 = i15 + 1;
                        int i17 = i11;
                        while (i16 < arrayList.size()) {
                            a aVar4 = (a) arrayList.get(i16);
                            View view3 = aVar4.f10137c;
                            if (view3 instanceof ViewGroup) {
                                aVar = aVar3;
                            } else {
                                View view4 = aVar3.f10137c;
                                if (!c(view4, view3) && !c(view3, view4)) {
                                    Rect rect2 = new Rect();
                                    aVar4.f10137c.getGlobalVisibleRect(rect2);
                                    if (Rect.intersects(rect, rect2)) {
                                        if (i17 == 0) {
                                            Log.i("LayoutUtils", ">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>", new Object[i11]);
                                            Log.i("LayoutUtils", b(aVar3.f10136a, aVar3.f10137c, aVar3.b).toString(), new Object[i11]);
                                            Log.i("LayoutUtils", "-----------------------------------------------------------------------", new Object[i11]);
                                            Log.i("LayoutUtils", "Overlap views: ", new Object[i11]);
                                            Log.i("LayoutUtils", "-----------------------------------------------------------------------", new Object[i11]);
                                            i17 = i13;
                                        }
                                        Rect rect3 = new Rect(rect);
                                        rect3.intersect(rect2);
                                        StringBuilder sbB = b(aVar4.f10136a, aVar4.f10137c, aVar4.b);
                                        Locale locale = Locale.ENGLISH;
                                        int i18 = rect3.left;
                                        int i19 = rect3.top;
                                        int i20 = rect3.right;
                                        int i21 = rect3.bottom;
                                        int iWidth = rect3.width();
                                        int iHeight = rect3.height();
                                        aVar = aVar3;
                                        StringBuilder sbB2 = C0589l2.b(i18, i19, ", intersectRect:[", ab.b, "-");
                                        androidx.concurrent.futures.a.h(sbB2, i20, ab.b, i21, "], intersectSize:");
                                        sbB2.append(iWidth);
                                        sbB2.append("x");
                                        sbB2.append(iHeight);
                                        sbB.append(sbB2.toString());
                                        Log.i("LayoutUtils", sbB.toString(), new Object[0]);
                                    }
                                }
                            }
                            i16++;
                            aVar3 = aVar;
                            i11 = 0;
                            i13 = 1;
                        }
                        if (i17 != 0) {
                            i11 = 0;
                            Log.i("LayoutUtils", "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<", new Object[0]);
                        } else {
                            i11 = 0;
                        }
                    }
                    i15++;
                    i13 = 1;
                }
                return;
            }
            return;
        }
        view2 = null;
    }

    public static StringBuilder b(int i10, View view, int i11) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i12 = 0; i12 < i10; i12++) {
            sb3.append("  ");
        }
        sb3.append("[L");
        sb3.append(i10);
        sb3.append("][");
        sb3.append(i11);
        sb3.append("]");
        sb2.append(sb3.toString());
        sb2.append(view);
        sb2.append(": ");
        Locale locale = Locale.ENGLISH;
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[0] + width;
        int i16 = iArr[1] + height;
        StringBuilder sbB = C0589l2.b(i13, i14, "screenRect:[", ab.b, "-");
        androidx.concurrent.futures.a.h(sbB, i15, ab.b, i16, "], Size:");
        sbB.append(width);
        sbB.append("x");
        sbB.append(height);
        sb2.append(sbB.toString());
        return sb2;
    }

    /* JADX DEBUG: Duplicate block (B:9:0x0016) to fix multi-entry loop: BACK_EDGE: B:9:0x0016 -> B:10:0x0017 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0017, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(View view, View view2) {
        View view3;
        if (view2 != null && view != null) {
            if (view2.getParent() instanceof View) {
                view3 = (View) view2.getParent();
                while (view3 != null) {
                    if (view3 == view) {
                        return true;
                    }
                    if (view3.getParent() instanceof View) {
                        view3 = (View) view3.getParent();
                    }
                }
            }
            view3 = null;
        }
        return false;
    }
}
