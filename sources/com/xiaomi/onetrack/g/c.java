package com.xiaomi.onetrack.g;

import A.S;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.b.m;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20254a = "NetworkUtil";
    private static final int b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20255c = 17;
    private static final int d = 18;
    private static final int e = 19;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f20256f = 20;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SuppressLint({"MissingPermission"})
    public static boolean a() {
        return OneTrack.isRestrictGetNetworkInfo() ? m.c() : b();
    }

    public static boolean b() {
        Context contextB = com.xiaomi.onetrack.f.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) contextB.getSystemService("connectivity")).getActiveNetworkInfo();
            r.a(f20254a, "execute getActiveNetworkInfo()");
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnectedOrConnecting();
            }
            return false;
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("isNetworkConnected exception : "), f20254a);
            return false;
        }
    }

    public static OneTrack.NetType a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (OneTrack.isRestrictGetNetworkInfo()) {
            if (m.c()) {
                return OneTrack.NetType.CONNECTED;
            }
            return OneTrack.NetType.NOT_CONNECTED;
        }
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            r.a(f20254a, "execute getActiveNetworkInfo()");
        } catch (Exception e2) {
            r.b(f20254a, "getNetworkState error", e2);
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return OneTrack.NetType.WIFI;
            }
            if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return OneTrack.NetType.MOBILE_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return OneTrack.NetType.MOBILE_3G;
                    case 13:
                    case 18:
                    case 19:
                        return OneTrack.NetType.MOBILE_4G;
                    case 20:
                        return OneTrack.NetType.MOBILE_5G;
                    default:
                        return OneTrack.NetType.UNKNOWN;
                }
            }
            if (activeNetworkInfo.getType() == 9) {
                return OneTrack.NetType.ETHERNET;
            }
            return OneTrack.NetType.UNKNOWN;
        }
        return OneTrack.NetType.NOT_CONNECTED;
    }
}
