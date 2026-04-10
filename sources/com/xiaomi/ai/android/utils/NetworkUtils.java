package com.xiaomi.ai.android.utils;

import Z8.b;
import Z8.e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.xiaomi.onetrack.api.be;
import f9.E3;
import h9.C2693b;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkUtils {

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f18194a;
        public volatile boolean b = true;

        /* JADX INFO: renamed from: com.xiaomi.ai.android.utils.NetworkUtils$a$a, reason: collision with other inner class name */
        public class RunnableC0261a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Context f18195a;

            public RunnableC0261a(Context context) {
                this.f18195a = context;
            }

            @Override // java.lang.Runnable
            public final void run() {
                NetworkInfo activeNetworkInfo;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f18195a.getSystemService("connectivity");
                if (connectivityManager == null) {
                    C2841a.d("NetworkUtils", "onReceive: ConnectivityManager is null");
                    return;
                }
                try {
                    activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                } catch (Exception e) {
                    C2841a.d("NetworkUtils", C2841a.e(e));
                    activeNetworkInfo = null;
                }
                if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                    C2841a.d("NetworkUtils", "onReceive: activeInfo=" + activeNetworkInfo);
                    a.this.b = false;
                    return;
                }
                if (!a.this.b) {
                    boolean zHasMessages = a.this.f18194a.f10512i.hasMessages(3);
                    boolean z4 = !zHasMessages;
                    b bVar = a.this.f18194a.e;
                    if (bVar.f10496a.b.b("connection.keep_alive_type", 0) == 0 || zHasMessages) {
                        bVar.B(z4);
                    }
                }
                a.this.b = true;
            }
        }

        public a(e eVar) {
            this.f18194a = eVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                C2841a.b("NetworkUtils", "onReceive: CONNECTIVITY_ACTION, type=" + intent.getIntExtra("networkType", -1));
                C2693b.f22387a.submit(new RunnableC0261a(context));
            }
        }
    }

    public static boolean a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            C2841a.d("NetworkUtils", C2841a.e(e));
            activeNetworkInfo = null;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
    }

    public static E3 b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        E3 e32 = E3.f22127a;
        if (connectivityManager == null) {
            return e32;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            C2841a.d("NetworkUtils", C2841a.e(e));
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return E3.b;
            }
            if (activeNetworkInfo.getType() == 0) {
                return E3.f22128c;
            }
        }
        return e32;
    }

    public static String c(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager == null) {
            return null;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            C2841a.d("NetworkUtils", C2841a.e(e));
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? "none-airplane" : "none";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WIFI";
        }
        if (activeNetworkInfo.getType() != 0) {
            return activeNetworkInfo.getTypeName();
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 20) {
            return "5G";
        }
        switch (subtype) {
            case 1:
                return "GPRS";
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                String subtypeName = activeNetworkInfo.getSubtypeName();
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? "3G" : subtypeName;
        }
    }

    public static int d(Context context) {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
            try {
                return WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 5);
            } catch (Exception e) {
                C2841a.d("NetworkUtils", C2841a.e(e));
            }
        }
        return 0;
    }

    public static String e(Context context) {
        TelephonyManager telephonyManager;
        String simOperator;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService(be.d)) == null || (simOperator = telephonyManager.getSimOperator()) == null || "".equals(simOperator)) ? "unknown" : simOperator;
    }

    public static native synchronized boolean ipv6Available();
}
