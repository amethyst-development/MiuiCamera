package nb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* JADX INFO: renamed from: nb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3029a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26739a;
    public final b.C0361a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0360a f26740c;

    /* JADX INFO: renamed from: nb.a$a, reason: collision with other inner class name */
    public class C0360a extends BroadcastReceiver {
        public C0360a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
            C3029a c3029a = C3029a.this;
            switch (intExtra) {
                case 10:
                    c3029a.b.a();
                    break;
                case 11:
                    c3029a.b.getClass();
                    break;
                case 12:
                    c3029a.b.getClass();
                    break;
                case 13:
                    c3029a.b.getClass();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: nb.a$b */
    public interface b {

        /* JADX INFO: renamed from: nb.a$b$a, reason: collision with other inner class name */
        public static class C0361a implements b {
        }

        void a();
    }

    public C3029a(ContextWrapper contextWrapper, b.C0361a c0361a) {
        this.f26739a = contextWrapper.getApplicationContext();
        this.b = c0361a;
    }

    public final void a() {
        if (this.f26740c == null) {
            this.f26740c = new C0360a();
            IntentFilter intentFilter = new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.f26739a;
            if (i10 >= 33) {
                context.registerReceiver(this.f26740c, intentFilter, 2);
            } else {
                context.registerReceiver(this.f26740c, intentFilter);
            }
        }
    }
}
