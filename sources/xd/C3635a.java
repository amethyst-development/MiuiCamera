package xd;

import Jg.i;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: xd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3635a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f30146a = "";
    public static String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f30147c = "";
    public static String d = "";
    public static String e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f30148f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0448a f30149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f30150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f30151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f30152j;

    /* JADX INFO: renamed from: xd.a$a, reason: collision with other inner class name */
    public static final class C0448a extends ArrayList<String> {
        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof String) {
                return super.remove((String) obj);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: xd.a$b */
    public static final class b extends ArrayList<String> {
        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof String) {
                return super.remove((String) obj);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: xd.a$c */
    public static final class c extends ArrayList<String> {
        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof String) {
                return super.remove((String) obj);
            }
            return false;
        }
    }

    static {
        C0448a c0448a = new C0448a();
        c0448a.add("cloth_recommend");
        c0448a.add("cloth_suit");
        c0448a.add("cloth_upper");
        c0448a.add("cloth_trousers");
        c0448a.add("cloth_shoes");
        c0448a.add("hair");
        c0448a.add(OptionalModuleUtils.FACE);
        c0448a.add("eye");
        c0448a.add("mouth");
        c0448a.add("nose");
        c0448a.add("freckle");
        c0448a.add("age");
        c0448a.add("eyelash");
        c0448a.add("nevus");
        c0448a.add("eyelid");
        c0448a.add("earring");
        c0448a.add("brow");
        c0448a.add("makeup_lip");
        c0448a.add("makeup");
        c0448a.add("ear");
        c0448a.add("glasses");
        c0448a.add("beard");
        c0448a.add("headwear");
        f30149g = c0448a;
        b bVar = new b();
        bVar.add("cloth_recommend");
        bVar.add("cloth_suit");
        bVar.add("cloth_upper");
        bVar.add("cloth_trousers");
        bVar.add("cloth_shoes");
        f30150h = bVar;
        f30151i = "cloth_recommend";
        c cVar = new c();
        cVar.add("cloth_suit");
        cVar.add("cloth_upper");
        cVar.add("cloth_trousers");
        cVar.add("cloth_shoes");
        f30152j = cVar;
    }

    public static void a(String editorConfigJson, String colorJson, String itemJson) {
        l.f(editorConfigJson, "editorConfigJson");
        l.f(colorJson, "colorJson");
        l.f(itemJson, "itemJson");
        String strV = i.v(editorConfigJson);
        l.e(strV, "mappingToAbsolutePaths(...)");
        f30146a = strV;
        b = colorJson;
        String strV2 = i.v(itemJson);
        l.e(strV2, "mappingToAbsolutePaths(...)");
        f30147c = strV2;
    }
}
