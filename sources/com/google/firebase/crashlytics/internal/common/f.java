package com.google.firebase.crashlytics.internal.common;

import android.os.IInterface;
import com.xiaomi.continuity.netbus.d;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18009a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18010c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(int i10, Object obj, Object obj2, Object obj3) {
        this.f18009a = i10;
        this.b = obj;
        this.f18010c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.i(com.google.firebase.crashlytics.internal.common.CrashlyticsCore, java.lang.Throwable, java.util.Map):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18009a) {
            case 0:
                ((CrashlyticsCore) this.b).lambda$logException$1((Throwable) this.f18010c, (Map) this.d);
                break;
            default:
                d.e eVar = (d.e) this.d;
                com.xiaomi.continuity.netbus.d dVar = (com.xiaomi.continuity.netbus.d) this.b;
                IInterface iInterfaceD = dVar.d();
                d.InterfaceC0269d interfaceC0269d = (d.InterfaceC0269d) this.f18010c;
                if (iInterfaceD == null) {
                    try {
                        dVar.b();
                        iInterfaceD = dVar.d();
                    } catch (Exception e) {
                        interfaceC0269d.b(e);
                    }
                }
                if (iInterfaceD != null) {
                    eVar.a(iInterfaceD);
                } else {
                    interfaceC0269d.b(new RuntimeException("service is null,bind failed"));
                }
                break;
        }
    }
}
