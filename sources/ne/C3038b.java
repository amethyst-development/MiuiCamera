package ne;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import le.EnumC2904a;
import le.EnumC2905b;

/* JADX INFO: renamed from: ne.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3038b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26779a;
    public final Handler b;

    /* JADX INFO: renamed from: ne.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Handler f26780a;

        /* JADX INFO: renamed from: ne.b$a$a, reason: collision with other inner class name */
        public final class RunnableC0365a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26781a;

            public RunnableC0365a(C2772a c2772a, int i10, long j10) {
                this.f26781a = c2772a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26781a.f22749m.getClass();
            }
        }

        /* JADX INFO: renamed from: ne.b$a$b, reason: collision with other inner class name */
        public class RunnableC0366b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26782a;
            public final /* synthetic */ Map b;

            public RunnableC0366b(C2772a c2772a, Map map) {
                this.f26782a = c2772a;
                this.b = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26782a.f22749m.getClass();
            }
        }

        /* JADX INFO: renamed from: ne.b$a$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26783a;
            public final /* synthetic */ Map b;

            public c(C2772a c2772a, int i10, Map map) {
                this.f26783a = c2772a;
                this.b = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26783a.f22749m.getClass();
            }
        }

        /* JADX INFO: renamed from: ne.b$a$d */
        public class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26784a;
            public final /* synthetic */ ke.c b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EnumC2905b f26785c;

            public d(C2772a c2772a, ke.c cVar, EnumC2905b enumC2905b) {
                this.f26784a = c2772a;
                this.b = cVar;
                this.f26785c = enumC2905b;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26784a.f22749m.g(this.f26784a, this.b, this.f26785c);
            }
        }

        /* JADX INFO: renamed from: ne.b$a$e */
        public final class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26786a;
            public final /* synthetic */ ke.c b;

            public e(C2772a c2772a, ke.c cVar) {
                this.f26786a = c2772a;
                this.b = cVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26786a.f22749m.h(this.f26786a, this.b);
            }
        }

        /* JADX INFO: renamed from: ne.b$a$f */
        public final class f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26787a;
            public final /* synthetic */ Map b;

            public f(C2772a c2772a, int i10, Map map) {
                this.f26787a = c2772a;
                this.b = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26787a.f22749m.getClass();
            }
        }

        /* JADX INFO: renamed from: ne.b$a$g */
        public final class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26788a;
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f26789c;
            public final /* synthetic */ Map d;

            public g(C2772a c2772a, int i10, int i11, Map map) {
                this.f26788a = c2772a;
                this.b = i10;
                this.f26789c = i11;
                this.d = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26788a.f22749m.f(this.f26788a, this.b, this.f26789c, this.d);
            }
        }

        /* JADX INFO: renamed from: ne.b$a$h */
        public final class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26790a;

            public h(C2772a c2772a, int i10, long j10) {
                this.f26790a = c2772a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26790a.f22749m.getClass();
            }
        }

        /* JADX INFO: renamed from: ne.b$a$i */
        public final class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2772a f26791a;
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f26792c;

            public i(C2772a c2772a, int i10, long j10) {
                this.f26791a = c2772a;
                this.b = i10;
                this.f26792c = j10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f26791a.f22749m.i(this.f26791a, this.b, this.f26792c);
            }
        }

        public a(@NonNull Handler handler) {
            this.f26780a = handler;
        }

        public final void a(@NonNull C2772a c2772a, int i10, @NonNull Map<String, List<String>> map) {
            int i11 = c2772a.b;
            Objects.toString(map);
            if (c2772a.f22747k) {
                this.f26780a.post(new c(c2772a, i10, map));
            } else {
                c2772a.f22749m.getClass();
            }
        }

        public final void b(@NonNull C2772a c2772a, @NonNull Map<String, List<String>> map) {
            int i10 = c2772a.b;
            Objects.toString(map);
            if (c2772a.f22747k) {
                this.f26780a.post(new RunnableC0366b(c2772a, map));
            } else {
                c2772a.f22749m.getClass();
            }
        }

        public final void c(@NonNull C2772a c2772a, @NonNull ke.c cVar, @NonNull EnumC2905b enumC2905b) {
            int i10 = c2772a.b;
            C2773b.a().getClass();
            if (c2772a.f22747k) {
                this.f26780a.post(new d(c2772a, cVar, enumC2905b));
            } else {
                c2772a.f22749m.g(c2772a, cVar, enumC2905b);
            }
        }

        public final void d(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
            if (enumC2904a == EnumC2904a.b) {
                int i10 = c2772a.b;
                Objects.toString(enumC2904a);
                Objects.toString(iOException);
            }
            C2773b.a().getClass();
            if (c2772a.f22747k) {
                this.f26780a.post(new RunnableC3039c(c2772a, enumC2904a, iOException));
            } else {
                c2772a.f22749m.j(c2772a, enumC2904a, iOException);
            }
        }
    }

    public C3038b() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = handler;
        this.f26779a = new a(handler);
    }

    public final void a(@NonNull ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2772a c2772a = (C2772a) it.next();
            if (!c2772a.f22747k) {
                c2772a.f22749m.j(c2772a, EnumC2904a.f23876c, null);
                it.remove();
            }
        }
        this.b.post(new RunnableC3037a(arrayList, 0));
    }
}
