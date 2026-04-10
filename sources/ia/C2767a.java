package ia;

import A3.F0;
import Bg.l;
import L3.h;
import Y9.d;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Process;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import j6.C2797b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: ia.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2767a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f22737a;
    public static volatile Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Object f22738c;
    public static volatile Boolean d;
    public static final boolean e;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC0312a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C2767a.b = Boolean.FALSE;
            if (!C2767a.d.booleanValue()) {
                C2767a.a();
            }
            l.v(CameraSchedulers.sCameraWorkScheduler, new F0(3), 120000L);
        }
    }

    /* JADX INFO: renamed from: ia.a$b */
    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C2767a.b = Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: ia.a$c */
    public class c implements DialogInterface.OnDismissListener {
        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            C2767a.b = Boolean.FALSE;
            Locale locale = Locale.ENGLISH;
            Log.d("BugReportUtil", "onDismiss sIsDumping will change false 120000 ms later", new Object[0]);
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        b = bool;
        f22738c = new Object();
        d = bool;
        e = SystemProperties.getBoolean("persist.camera.anr.dump.enable", false);
    }

    public static void a() {
        if (e || L3.b.c()) {
            f22737a = ((Long) d.b().a(0L, "pref_dump_log_key")).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - f22737a) < 120000) {
                Log.w("BugReportUtil", "dump284 duration is smaller than 120000", new Object[0]);
                return;
            }
            f22737a = jCurrentTimeMillis;
            d.b().b("pref_dump_log_key", Long.valueOf(jCurrentTimeMillis));
            Log.d("BugReportUtil", "dump284: start", new Object[0]);
            Intent intent = new Intent();
            intent.setPackage("com.miui.bugreport");
            intent.setAction("com.miui.bugreport.service.action.DUMPLOG");
            Global.getApplication().sendBroadcastAsUser(intent, Process.myUserHandle());
            d = Boolean.TRUE;
            Log.d("BugReportUtil", "dump284: end", new Object[0]);
        }
    }

    @JacocoForceIgnore
    public static void b() {
        if (C2797b.f22986c) {
            f22737a = ((Long) d.b().a(0L, "pref_dump_log_key")).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - f22737a) < C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                Log.w("BugReportUtil", "dumpBugReportLog duration is smaller than 15000", new Object[0]);
                return;
            }
            f22737a = jCurrentTimeMillis;
            d.b().b("pref_dump_log_key", Long.valueOf(jCurrentTimeMillis));
            Log.d("BugReportUtil", "dumpBugReportLog: start", new Object[0]);
            Intent intent = new Intent();
            intent.setPackage("com.miui.bugreport");
            intent.setAction("com.miui.bugreport.service.action.DUMPLOG");
            Global.getApplication().sendBroadcastAsUser(intent, Process.myUserHandle());
        }
    }

    public static void c(Context context, int i10, L3.a aVar, String str) {
        int i11;
        String strName;
        L3.a aVarB;
        int i12;
        if (context == null || ((context instanceof Activity) && ((Activity) context).isFinishing())) {
            Log.d("BugReportUtil", "Activity is not running showBugHunterDialog abort", new Object[0]);
            return;
        }
        if (i10 != 0) {
            aVar = L3.b.b(i10);
        }
        if (aVar == null) {
            LogK.i("BugReportUtil", "Invalid event, skip dialog");
            return;
        }
        String str2 = L3.b.f4716c;
        if (TextUtils.isEmpty(str2)) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 41) {
                i12 = 1;
            } else if (iOrdinal == 42) {
                i12 = 8;
            } else if (iOrdinal != 44 && iOrdinal != 45 && iOrdinal != 49 && iOrdinal != 67) {
                switch (iOrdinal) {
                    case 56:
                    case 57:
                        i12 = 16;
                        break;
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                        i12 = 1;
                        break;
                    default:
                        switch (iOrdinal) {
                            case 69:
                            case 71:
                            case 72:
                                i12 = 1;
                                break;
                            case 70:
                                i12 = 4;
                                break;
                            default:
                                i12 = 2;
                                break;
                        }
                        break;
                }
            } else {
                i12 = 1;
            }
            if ((L3.b.d & i12) == 0) {
                LogK.i("BugReportUtil", "this type such as type:" + i12 + " should be ignore");
                return;
            }
        } else {
            boolean z4 = h.f4724a;
            if (!str2.contains(String.valueOf(aVar.ordinal() + 110014000))) {
                LogK.i("BugReportUtil", "this issue such as " + (aVar.ordinal() + 110014000) + " should be ignore");
                return;
            }
        }
        if (i10 != 0 && (aVarB = L3.b.b(i10)) != L3.a.f4668a) {
            L3.l.g().a(aVarB, 2000L, new String[0]);
        }
        Log.d("BugReportUtil", "showBugHunterDialog is showing = " + b, new Object[0]);
        synchronized (f22738c) {
            try {
                if (b.booleanValue()) {
                    Log.d("BugReportUtil", "showBugHunterDialog is showing or bugreport is Catching", new Object[0]);
                    return;
                }
                b = Boolean.TRUE;
                String string = context.getString(u9.d.algo_error_dialog_title);
                if (i10 == 0) {
                    boolean z7 = h.f4724a;
                    i10 = aVar.ordinal() + 110014000;
                }
                Application application = Global.getApplication();
                StringBuilder sb2 = new StringBuilder();
                L3.b.a(sb2, 1, application.getString(u9.d.algo_error_screenshot), "");
                if (TextUtils.isEmpty(str)) {
                    i11 = 1;
                } else {
                    L3.b.a(sb2, 2, application.getString(u9.d.algo_error_file_name), str);
                    i11 = 2;
                }
                L3.b.a(sb2, 1 + i11, application.getString(u9.d.algo_error_time), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).format(new Date()));
                int i13 = 2 + i11;
                String string2 = application.getString(u9.d.algo_error_type);
                if ((i10 / 1000) * 1000 == 110014000) {
                    int i14 = i10 % 1000;
                    L3.a[] aVarArrValues = L3.a.values();
                    strName = i14 < aVarArrValues.length ? aVarArrValues[i14].name() : "";
                } else {
                    strName = L3.b.b(i10).name();
                }
                L3.b.a(sb2, i13, string2, strName);
                L3.b.a(sb2, i11 + 3, application.getString(u9.d.algo_error_code), String.valueOf(i10));
                L3.b.a(sb2, i11 + 4, application.getString(u9.d.algo_error_catch_284log), "");
                String string3 = sb2.toString();
                DialogInterfaceOnClickListenerC0312a dialogInterfaceOnClickListenerC0312a = new DialogInterfaceOnClickListenerC0312a();
                b bVar = new b();
                c cVar = new c();
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(string).setMessage(string3).setPositiveButton(u9.d.dialog_button_ok, dialogInterfaceOnClickListenerC0312a).setNegativeButton(u9.d.dialog_button_cancel, bVar).setOnDismissListener(cVar);
                builder.create().show();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
