package Zh;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import java.util.Arrays;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f10632a = -1;
    public static int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f10633c = -1;
    public static final int[] d = {R.attr.state_single, R.attr.state_first, R.attr.state_middle, R.attr.state_last};
    public static final int[] e = {R.attr.state_single};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f10634f = {R.attr.state_first};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f10635g = {R.attr.state_middle};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f10636h = {R.attr.state_last};

    public static void a(int i10, View view, int i11) {
        if (view != null && i11 != 0) {
            Drawable background = view.getBackground();
            if (background instanceof StateListDrawable) {
                StateListDrawable stateListDrawable = (StateListDrawable) background;
                int[] iArr = d;
                int i12 = Sh.b.d;
                int stateCount = stateListDrawable.getStateCount();
                int i13 = 0;
                loop0: while (true) {
                    if (i13 >= stateCount) {
                        break;
                    }
                    for (int i14 : stateListDrawable.getStateSet(i13)) {
                        if (Arrays.binarySearch(iArr, i14) >= 0) {
                            Sh.b bVar = new Sh.b(background);
                            view.setBackground(bVar);
                            background = bVar;
                            break loop0;
                        }
                    }
                    i13++;
                }
            }
            if (background instanceof Sh.b) {
                ((Sh.b) background).a(i11 == 1 ? e : i10 == 0 ? f10634f : i10 == i11 + (-1) ? f10636h : f10635g);
            }
        }
        b(i10, view, i11);
    }

    public static void b(int i10, View view, int i11) {
        int i12;
        int i13;
        if (view == null || i11 == 0) {
            return;
        }
        Context context = view.getContext();
        int paddingStart = view.getPaddingStart();
        view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        view.getPaddingBottom();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_item_min_height);
        if (i11 != 1) {
            if (f10632a == -1) {
                f10632a = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_menu_padding_small);
            }
            if (b == -1) {
                b = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_menu_padding_large);
            }
            if (i10 == 0) {
                i12 = b;
                i13 = f10632a;
                dimensionPixelSize = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_first_item_min_height);
            } else if (i10 == i11 - 1) {
                i12 = f10632a;
                i13 = b;
                dimensionPixelSize = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_last_item_min_height);
            } else {
                i12 = f10632a;
            }
            view.setMinimumHeight(dimensionPixelSize);
            view.setPaddingRelative(paddingStart, i12, paddingEnd, i13);
        }
        if (f10633c == -1) {
            f10633c = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_menu_padding_single_item);
        }
        i12 = f10633c;
        i13 = i12;
        view.setMinimumHeight(dimensionPixelSize);
        view.setPaddingRelative(paddingStart, i12, paddingEnd, i13);
    }
}
