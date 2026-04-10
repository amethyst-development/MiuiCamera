package Dh;

import android.content.Context;
import android.graphics.drawable.Drawable;
import miuix.appcompat.internal.app.widget.SecondaryTabContainerView;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f1992a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1993c;
    public SecondaryTabContainerView.SecondaryTabView d;
    public EnumC0025a e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Dh.a$a, reason: collision with other inner class name */
    public static final class EnumC0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0025a f1994a;
        public static final EnumC0025a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0025a f1995c;
        public static final /* synthetic */ EnumC0025a[] d;

        static {
            EnumC0025a enumC0025a = new EnumC0025a("SIZE_SMALL", 0);
            f1994a = enumC0025a;
            EnumC0025a enumC0025a2 = new EnumC0025a("SIZE_MEDIUM", 1);
            EnumC0025a enumC0025a3 = new EnumC0025a("SIZE_LARGE", 2);
            EnumC0025a enumC0025a4 = new EnumC0025a("EXPAND_INSIDE", 3);
            b = enumC0025a4;
            EnumC0025a enumC0025a5 = new EnumC0025a("EXPAND_OUTSIDE", 4);
            f1995c = enumC0025a5;
            d = new EnumC0025a[]{enumC0025a, enumC0025a2, enumC0025a3, enumC0025a4, enumC0025a5};
        }

        public EnumC0025a() {
            throw null;
        }

        public static EnumC0025a valueOf(String str) {
            return (EnumC0025a) Enum.valueOf(EnumC0025a.class, str);
        }

        public static EnumC0025a[] values() {
            return (EnumC0025a[]) d.clone();
        }
    }
}
