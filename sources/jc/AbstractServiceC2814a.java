package jc;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.util.Objects;
import mc.C2974a;

/* JADX INFO: renamed from: jc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractServiceC2814a extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BinderC0316a f23058a = new BinderC0316a();

    /* JADX INFO: renamed from: jc.a$a, reason: collision with other inner class name */
    public class BinderC0316a extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f23059a;
        public final AbstractServiceC2814a b;

        public BinderC0316a() {
            attachInterface(this, "com.xiaomi.continuity.IStaticConfigService");
            this.f23059a = new Handler(Looper.getMainLooper());
            this.b = AbstractServiceC2814a.this;
        }
    }

    public void a() {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (Objects.equals(intent.getAction(), "com.xiaomi.continuity.action.STATIC_CONFIG_ACTION")) {
            return this.f23058a;
        }
        C2974a.d(5, "ContinuityListenerService", null, "Tried to bind to wrong intent (should be com.xiaomi.continuity.action.STATIC_CONFIG_ACTION): " + intent, new Object[0]);
        return null;
    }
}
