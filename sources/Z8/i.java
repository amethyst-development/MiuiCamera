package Z8;

import A.M2;
import J6.l;
import W6.s;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import c9.C1431a;
import c9.C1433c;
import com.xiaomi.onetrack.api.al;
import i9.AbstractC2763a;
import java.util.Iterator;
import java.util.Map;
import k9.C2841a;
import l9.C2895a;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f10535a;

    public i(j jVar) {
        this.f10535a = jVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C2895a c2895aE;
        C1431a c1431a;
        AbstractC2763a abstractC2763a;
        int i10 = message.what;
        if (i10 == 0) {
            this.f10535a.e.a(((Boolean) message.obj).booleanValue());
        } else if (i10 == 1) {
            C1433c c1433c = this.f10535a.e;
            c1433c.getClass();
            C2841a.b("BaseTrackStrategy", "postFailedData");
            try {
                Y8.h hVar = (Y8.h) c1433c.f11740j.a(Y8.h.class);
                if (hVar == null) {
                    throw new IllegalArgumentException("readLocalTrackData error:TrackCapability null");
                }
                W6.a aVarA = hVar.a("track_failed_info");
                hVar.d = false;
                if (aVarA == null || aVarA.b.size() <= 0) {
                    C2841a.b("BaseTrackStrategy", "postFailedData: no data");
                } else {
                    c1433c.f11739i.b.addAll(aVarA.b);
                    c1433c.a(false);
                }
            } catch (Exception e) {
                C2841a.d("BaseTrackStrategy", "postFailedData error :" + Log.getStackTraceString(e));
            }
        } else if (i10 == 2) {
            j jVar = this.f10535a;
            s sVar = (s) message.obj;
            String strL = sVar.A("eventId").l();
            if (M2.b(strL)) {
                C2841a.b("TrackManager", "mergeAppData: eventId is not set, create new trackData");
                c2895aE = jVar.d.e();
            } else {
                C2895a c2895aE2 = (C2895a) jVar.f10538f.get(strL);
                if (c2895aE2 == null) {
                    C2841a.c("TrackManager", "mergeAppData: eventId:" + strL + " is not existed");
                    c2895aE2 = jVar.d.e();
                    c2895aE2.d("request.id", strL);
                }
                c2895aE = c2895aE2;
                c2895aE.a();
            }
            synchronized (c2895aE) {
                try {
                    l lVarA = sVar.A("timestamps");
                    lVarA.getClass();
                    if (lVarA instanceof s) {
                        Iterator<Map.Entry<String, l>> itS = sVar.A("timestamps").s();
                        while (itS.hasNext()) {
                            Map.Entry<String, l> next = itS.next();
                            c2895aE.e(next.getValue().i(), next.getKey());
                        }
                    }
                    l lVarA2 = sVar.A(al.f19774N);
                    lVarA2.getClass();
                    if (lVarA2 instanceof s) {
                        c2895aE.f23836a.I(al.f19774N, sVar.A(al.f19774N));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            sVar.toString();
            jVar.e.a(true);
        } else if (i10 == 3) {
            j jVar2 = this.f10535a;
            String str = (String) message.obj;
            if (!M2.b(str)) {
                C2895a c2895a = (C2895a) jVar2.f10538f.get(str);
                if (c2895a == null) {
                    C2841a.b("TrackManager", "checkAppData: " + str + " has been tracked");
                } else {
                    c2895a.a();
                    jVar2.f10539g.add(str);
                    C2841a.b("TrackManager", "checkAppData: force post track, " + str);
                    jVar2.b(true);
                }
            }
        } else if (i10 == 4) {
            j jVar3 = this.f10535a;
            jVar3.e.a(false);
            jVar3.e = null;
            jVar3.b.removeCallbacksAndMessages(null);
            jVar3.f10536a.quit();
        } else if (i10 == 5 && (c1431a = this.f10535a.d) != null && (abstractC2763a = c1431a.f11731c.f10509f) != null) {
            c1431a.a("channel.type", abstractC2763a.c());
        }
        return true;
    }
}
