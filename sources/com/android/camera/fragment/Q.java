package com.android.camera.fragment;

import android.view.View;
import android.view.ViewGroup;
import com.android.camera.log.Log;
import java.util.HashSet;
import q8.C3187a;

/* JADX INFO: loaded from: classes2.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3187a f13493a;
    public HashSet b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EnumC0209a f13494a;
        public E9.a b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.android.camera.fragment.Q$a$a, reason: collision with other inner class name */
        public static final class EnumC0209a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final EnumC0209a f13495a;
            public static final EnumC0209a b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final EnumC0209a f13496c;
            public static final /* synthetic */ EnumC0209a[] d;

            static {
                EnumC0209a enumC0209a = new EnumC0209a("IDLE", 0);
                f13495a = enumC0209a;
                EnumC0209a enumC0209a2 = new EnumC0209a("START", 1);
                b = enumC0209a2;
                EnumC0209a enumC0209a3 = new EnumC0209a("CANCEL", 2);
                f13496c = enumC0209a3;
                d = new EnumC0209a[]{enumC0209a, enumC0209a2, enumC0209a3};
            }

            public EnumC0209a() {
                throw null;
            }

            public static EnumC0209a valueOf(String str) {
                return (EnumC0209a) Enum.valueOf(EnumC0209a.class, str);
            }

            public static EnumC0209a[] values() {
                return (EnumC0209a[]) d.clone();
            }
        }

        public final void a(EnumC0209a enumC0209a) {
            if (this.f13494a != enumC0209a) {
                Log.d("LayoutParamsSwitcher", "setState: " + this.f13494a + "->" + enumC0209a, new Object[0]);
                this.f13494a = enumC0209a;
            }
        }
    }

    public static boolean a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        boolean z4;
        if (viewGroup.getChildCount() != viewGroup2.getChildCount()) {
            return false;
        }
        boolean z7 = true;
        for (int i10 = 0; i10 < viewGroup2.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            View childAt2 = viewGroup2.getChildAt(i10);
            if (childAt.getClass() == childAt2.getClass() && childAt.getId() == childAt2.getId()) {
                childAt.setLayoutParams(childAt2.getLayoutParams());
                z4 = true;
            } else {
                z4 = false;
            }
            z7 &= z4;
            if (z7 && (childAt2 instanceof ViewGroup) && (childAt instanceof ViewGroup)) {
                a((ViewGroup) childAt, (ViewGroup) childAt2);
            }
        }
        return z7;
    }
}
