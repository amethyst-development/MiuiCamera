package com.xiaomi.continuity.netbus;

import A.C0564g2;
import A.N;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.ResultReceiver;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.onetrack.api.al;
import java.util.Objects;
import lc.C2901c;
import lc.g;
import lc.x;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f18659c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<b> f18660a;
    public final String b;

    public a(Context context) {
        context.getApplicationContext();
        Intent intent = new Intent();
        boolean z4 = x.f23872a;
        intent.setClassName("com.xiaomi.mi_connect_service", "com.xiaomi.continuity.netbus.service.DeviceService");
        this.f18660a = new d<>(context, intent, "NetBusDeviceManager", new androidx.appcompat.widget.a(9), new g());
        this.b = context.getPackageName();
    }

    public static synchronized a b(Context context) {
        try {
            Objects.requireNonNull(context);
            if (f18659c == null) {
                f18659c = new a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f18659c;
    }

    public final C2901c a(final int i10, final String str) {
        Objects.requireNonNull(str);
        final C2901c c2901c = new C2901c();
        final N n5 = new N(1);
        final String methodName = new Throwable().getStackTrace()[1].getMethodName();
        final ResultReceiver resultReceiver = new ResultReceiver(methodName, c2901c, n5) { // from class: com.xiaomi.continuity.netbus.DeviceManager$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f18629a;
            public final /* synthetic */ C2901c b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i11, Bundle bundle) {
                bundle.setClassLoader(getClass().getClassLoader());
                String string = i11 == 0 ? "" : bundle.getString(al.f19808o);
                C2974a.a("NetBusDeviceManager", "%s result code:%s,message:%s", this.f18629a, Integer.valueOf(i11), string);
                C2901c c2901c2 = this.b;
                if (i11 == 0) {
                    c2901c2.e((LinkAddress) bundle.getParcelable(al.f19774N));
                } else {
                    c2901c2.b(i11, string);
                }
            }
        };
        this.f18660a.c(new d.e() { // from class: lc.h
            @Override // com.xiaomi.continuity.netbus.d.e
            public final void a(IInterface iInterface) {
                ((com.xiaomi.continuity.netbus.b) iInterface).p0(str, i10, this.f23848a.b, resultReceiver);
            }
        }, new C0564g2(c2901c, 8));
        return c2901c;
    }
}
