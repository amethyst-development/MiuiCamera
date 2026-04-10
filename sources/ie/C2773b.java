package ie;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.xiaomi.okdownload.OkDownloadInitializer;
import com.xiaomi.okdownload.core.breakpoint.BreakpointStoreOnSQLite;
import com.xiaomi.okdownload.core.connection.DownloadOkHttp3Connection;
import com.xiaomi.okdownload.core.connection.a;
import com.xiaomi.okdownload.core.connection.b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import ke.f;
import ke.g;
import ne.C3038b;
import ne.e;
import qe.b;

/* JADX INFO: renamed from: ie.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2773b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C2773b f22767i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f22768a;
    public final C3038b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f22769c;
    public final a.b d;
    public final b.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ja.a f22770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final oe.g f22771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f22772h;

    /* JADX INFO: renamed from: ie.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f22773a;
        public C3038b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g f22774c;
        public a.b d;
        public Ja.a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public oe.g f22775f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b.a f22776g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Context f22777h;

        public a(@NonNull Context context) {
            this.f22777h = context.getApplicationContext();
        }

        public final C2773b a() {
            a.b aVar;
            g fVar;
            if (this.f22773a == null) {
                this.f22773a = new e();
            }
            if (this.b == null) {
                this.b = new C3038b();
            }
            if (this.f22774c == null) {
                try {
                    fVar = (g) BreakpointStoreOnSQLite.class.getDeclaredConstructor(Context.class).newInstance(this.f22777h);
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                    fVar = new f(new SparseArray(), new ArrayList(), new HashMap());
                }
                this.f22774c = fVar;
            }
            if (this.d == null) {
                try {
                    aVar = (a.b) DownloadOkHttp3Connection.a.class.getDeclaredConstructor(null).newInstance(null);
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                    aVar = new b.a();
                }
                this.d = aVar;
            }
            if (this.f22776g == null) {
                this.f22776g = new b.a();
            }
            if (this.e == null) {
                this.e = new Ja.a();
            }
            if (this.f22775f == null) {
                oe.g gVar = new oe.g();
                gVar.f27256a = null;
                gVar.b = null;
                this.f22775f = gVar;
            }
            C2773b c2773b = new C2773b(this.f22777h, this.f22773a, this.b, this.f22774c, this.d, this.f22776g, this.e, this.f22775f);
            Objects.toString(this.f22774c);
            Objects.toString(this.d);
            return c2773b;
        }
    }

    public C2773b(Context context, e eVar, C3038b c3038b, g gVar, a.b bVar, b.a aVar, Ja.a aVar2, oe.g gVar2) {
        this.f22772h = context;
        this.f22768a = eVar;
        this.b = c3038b;
        this.f22769c = gVar;
        this.d = bVar;
        this.e = aVar;
        this.f22770f = aVar2;
        this.f22771g = gVar2;
        try {
            gVar = (g) gVar.getClass().getMethod("createRemitSelf", null).invoke(gVar, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        Objects.toString(gVar);
        eVar.f26801i = gVar;
    }

    public static C2773b a() {
        if (f22767i == null) {
            synchronized (C2773b.class) {
                try {
                    if (f22767i == null) {
                        Context context = OkDownloadInitializer.f19580a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f22767i = new a(context).a();
                    }
                } finally {
                }
            }
        }
        return f22767i;
    }
}
