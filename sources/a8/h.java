package a8;

import We.n;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import d8.InterfaceC2228a;
import e8.InterfaceC2262a;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class h implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2228a f10785a;
    public final c8.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f10786c;
    public final String d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Locale f10787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f10788g;

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<c8.d> f10789a;

        public a(WeakReference<c8.d> weakReference) {
            super(Looper.getMainLooper());
            this.f10789a = weakReference;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            c8.e eVar;
            l.f(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 1) {
                Object obj = msg.obj;
                l.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                WeakReference<c8.d> weakReference = this.f10789a;
                c8.d dVar = weakReference.get();
                if (dVar != null && (eVar = dVar.f11730f) != null) {
                    eVar.b(str);
                }
                c8.d dVar2 = weakReference.get();
                if (dVar2 != null) {
                    InterfaceC2262a interfaceC2262a = dVar2.f11728a;
                    Object obj2 = msg.obj;
                    l.d(obj2, "null cannot be cast to non-null type kotlin.String");
                    interfaceC2262a.f((String) obj2);
                }
            }
        }
    }

    public h(InterfaceC2228a api, c8.d dVar, c8.c cacheManager) {
        l.f(api, "api");
        l.f(cacheManager, "cacheManager");
        this.f10785a = api;
        this.b = cacheManager;
        this.f10786c = new a(new WeakReference(dVar));
        this.d = dVar.f11729c;
        this.e = dVar.b;
        this.f10787f = dVar.e;
        this.f10788g = dVar.d;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final String call() {
        String string;
        try {
            Map<String, String> mapA = this.b.a(this.d);
            if (mapA == null) {
                Map<String, Map<String, String>> map = this.f10785a.a(this.e).execute().b;
                if (map != null) {
                    for (Map.Entry<String, Map<String, String>> entry : map.entrySet()) {
                        c8.c cVar = this.b;
                        String key = entry.getKey();
                        Map<String, String> cache = entry.getValue();
                        synchronized (cVar) {
                            l.f(key, "key");
                            l.f(cache, "cache");
                            cVar.b.put(key, cache);
                        }
                    }
                }
                mapA = this.b.a(this.d);
            }
            String country = this.f10787f.getCountry();
            l.e(country, "locale.country");
            String language = this.f10787f.getLanguage();
            l.e(language, "locale.language");
            string = C1168c.a(country, language, mapA);
        } catch (Exception e) {
            Log.e("DynamicString-Task", "execute task failed\n", e);
            string = null;
        }
        if (string == null) {
            n nVar = Z7.a.f10491a;
            Context context = Z7.a.b;
            if (context == null) {
                l.n("applicationContext");
                throw null;
            }
            String packageName = context.getPackageName();
            try {
                Locale desiredLocale = this.f10787f;
                l.f(desiredLocale, "desiredLocale");
                Configuration configuration = context.getResources().getConfiguration();
                l.e(configuration, "context.resources.configuration");
                Configuration configuration2 = new Configuration(configuration);
                configuration2.setLocale(desiredLocale);
                Resources resources = context.createConfigurationContext(configuration2).getResources();
                l.e(resources, "localizedContext.resources");
                string = resources.getString(resources.getIdentifier(this.d, TypedValues.Custom.S_STRING, packageName));
            } catch (Resources.NotFoundException unused) {
                Log.e("DynamicString-Task", "not found string:" + this.d + " in apk");
            }
        }
        if (string == null) {
            string = this.f10788g;
        }
        Message.obtain(this.f10786c, 1, string).sendToTarget();
        return string;
    }
}
