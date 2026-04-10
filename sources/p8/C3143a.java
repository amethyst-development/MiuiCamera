package p8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3143a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f27467a;

    public C3143a(Context context) {
        this.f27467a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (l.a(intent != null ? intent.getAction() : null, "android.intent.action.USER_UNLOCKED")) {
            AbstractC3146d abstractC3146d = C3144b.f27469c.b;
            if (abstractC3146d != null) {
                Context applicationContext = this.f27467a;
                l.e(applicationContext, "applicationContext");
                abstractC3146d.b();
            }
            if (context != null) {
                context.unregisterReceiver(this);
            }
        }
    }
}
