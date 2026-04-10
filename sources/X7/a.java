package X7;

import Cg.p;
import We.n;
import android.os.Build;
import com.market.sdk.utils.Constants$Properties;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f10075a;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f10076c;
    public static final n d;
    public static final n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f10077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f10078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f10079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f10080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Cg.g f10081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Cg.g f10082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f10083l;

    /* JADX INFO: renamed from: X7.a$a, reason: collision with other inner class name */
    public static final class C0136a extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0136a f10084a = new C0136a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            return Build.VERSION.RELEASE;
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10085a = new b(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            return Build.DEVICE;
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10086a = new c(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Boolean invoke() {
            String str;
            try {
                Object objInvoke = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, Constants$Properties.RO_PRODUCT_MOD_DEVICE);
                l.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                str = (String) objInvoke;
            } catch (Throwable th2) {
                th2.printStackTrace();
                str = "";
            }
            return Boolean.valueOf(p.Q(str, "_global", false));
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10087a = new d(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Boolean invoke() {
            String str;
            try {
                Object objInvoke = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, Constants$Properties.RO_MIUI_UI_VERSION_CODE);
                l.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                str = (String) objInvoke;
            } catch (Throwable th2) {
                th2.printStackTrace();
                str = "";
            }
            return Boolean.valueOf(!(str.length() == 0));
        }
    }

    public static final class e extends Lambda implements InterfaceC2906a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10088a = new e(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        @Override // lf.InterfaceC2906a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke() {
            boolean z4;
            if ("user".equals(Build.TYPE)) {
                String INCREMENTAL = Build.VERSION.INCREMENTAL;
                l.e(INCREMENTAL, "INCREMENTAL");
                z4 = INCREMENTAL.length() > 0 && (a.f10081j.a(INCREMENTAL) || a.f10082k.a(INCREMENTAL));
            }
            return Boolean.valueOf(z4);
        }
    }

    public static final class f extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10089a = new f(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            Locale locale = Locale.getDefault();
            return locale.getLanguage() + NameUtil.USCORE + locale.getCountry();
        }
    }

    public static final class g extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10090a = new g(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            return Build.VERSION.INCREMENTAL;
        }
    }

    public static final class h extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f10091a = new h(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            try {
                Object objInvoke = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, Constants$Properties.RO_MIUI_UI_VERSION_NAME);
                l.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                return (String) objInvoke;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return "";
            }
        }
    }

    public static final class i extends Lambda implements InterfaceC2906a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f10092a = new i(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            String str;
            try {
                Object objInvoke = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, "ro.miui.region");
                l.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                str = (String) objInvoke;
            } catch (Throwable th2) {
                th2.printStackTrace();
                str = "";
            }
            if (str.length() != 0) {
                return str;
            }
            String country = Locale.getDefault().getCountry();
            l.e(country, "getDefault().country");
            return country;
        }
    }

    static {
        Ag.a.w(d.f10087a);
        f10076c = Ag.a.w(h.f10091a);
        d = Ag.a.w(g.f10090a);
        e = Ag.a.w(b.f10085a);
        f10077f = Ag.a.w(C0136a.f10084a);
        f10078g = Ag.a.w(i.f10092a);
        f10079h = Ag.a.w(f.f10089a);
        f10080i = Ag.a.w(c.f10086a);
        f10081j = new Cg.g("^(V\\d{1,})(\\.\\d{1,})*(\\.([A-Z]{4,}))$");
        f10082k = new Cg.g("^((OS|V)\\d{1,})(\\.\\d{1,})*(\\.[A-Z]{4,})$");
        f10083l = Ag.a.w(e.f10088a);
    }

    public static final String a() {
        Object value = f10077f.getValue();
        l.e(value, "<get-androidVersionCode>(...)");
        return (String) value;
    }

    public static final String b() {
        Object value = e.getValue();
        l.e(value, "<get-deviceName>(...)");
        return (String) value;
    }

    public static final String c() {
        Object value = d.getValue();
        l.e(value, "<get-miuiIncremental>(...)");
        return (String) value;
    }
}
