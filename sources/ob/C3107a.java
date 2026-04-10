package ob;

import com.android.camera.log.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ob.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3107a {
    public r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f27161c;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27162f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f27160a = Executors.newSingleThreadExecutor();
    public EnumC0371a d = EnumC0371a.f27163a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ob.a$a, reason: collision with other inner class name */
    public static final class EnumC0371a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0371a f27163a;
        public static final EnumC0371a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0371a f27164c;
        public static final EnumC0371a d;
        public static final /* synthetic */ EnumC0371a[] e;

        static {
            EnumC0371a enumC0371a = new EnumC0371a("NEW", 0);
            f27163a = enumC0371a;
            EnumC0371a enumC0371a2 = new EnumC0371a("CONNECTED", 1);
            b = enumC0371a2;
            EnumC0371a enumC0371a3 = new EnumC0371a("CLOSED", 2);
            f27164c = enumC0371a3;
            EnumC0371a enumC0371a4 = new EnumC0371a("ERROR", 3);
            d = enumC0371a4;
            e = new EnumC0371a[]{enumC0371a, enumC0371a2, enumC0371a3, enumC0371a4};
        }

        public EnumC0371a() {
            throw null;
        }

        public static EnumC0371a valueOf(String str) {
            return (EnumC0371a) Enum.valueOf(EnumC0371a.class, str);
        }

        public static EnumC0371a[] values() {
            return (EnumC0371a[]) e.clone();
        }
    }

    public C3107a(k kVar) {
        this.f27161c = kVar;
    }

    public static void b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            throw new s(e.toString());
        }
    }

    public final boolean a() {
        return this.d == EnumC0371a.b;
    }

    public final void c(String str, String str2) {
        JSONObject jSONObject;
        JSONException e;
        int iOptInt;
        try {
            jSONObject = new JSONObject(str2);
            try {
                iOptInt = jSONObject.optInt("type");
            } catch (JSONException e2) {
                e = e2;
                d("TCP message JSON parsing error: " + e);
                iOptInt = -1;
            }
        } catch (JSONException e4) {
            jSONObject = null;
            e = e4;
        }
        if (iOptInt != -1) {
            k kVar = this.f27161c;
            if (iOptInt == 1) {
                kVar.onClientConnected(str);
            }
            if (iOptInt == 2) {
                kVar.onServerAcceptInvite(str);
                return;
            }
            if (iOptInt == 3) {
                kVar.onServerRejectInvite(str);
                return;
            }
            if (iOptInt == 4) {
                kVar.onFriendReady(str);
                return;
            }
            if (iOptInt == 5) {
                kVar.onServerHeartBeatAck();
                return;
            }
            switch (iOptInt) {
                case 17:
                    kVar.onClientInvite(str);
                    break;
                case 18:
                    kVar.onStreamStart(str, jSONObject.optString("content"));
                    break;
                case 19:
                    kVar.onClientCancel(str);
                    break;
                case 20:
                    kVar.onClientLeave(str);
                    break;
                case 21:
                    kVar.onClientRejectAck(str);
                    break;
                case 22:
                    kVar.onClientStreamState(jSONObject.optBoolean("content"));
                    break;
                case 23:
                    kVar.onClientHeartbeat();
                    break;
                default:
                    Log.d("DirectTCPClient", "onTCPMessage: TCP content ".concat(str2), new Object[0]);
                    kVar.onExtendMsg(str, str2);
                    break;
            }
        }
    }

    public final void d(String str) {
        EnumC0371a enumC0371a = this.d;
        EnumC0371a enumC0371a2 = EnumC0371a.d;
        if (enumC0371a != enumC0371a2) {
            this.d = enumC0371a2;
            this.f27161c.onChannelError(new n(str), this.e, str);
        }
    }

    public final void e(String str) {
        this.f27160a.execute(new Dd.c(11, this, str));
    }
}
