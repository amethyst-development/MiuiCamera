package nc;

import A.S;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.xiaomi.onetrack.util.ab;
import java.lang.reflect.Method;
import mc.C2974a;

/* JADX INFO: renamed from: nc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3034a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f26752a;

    public static Context a() {
        Application application;
        Application application2 = f26752a;
        if (application2 != null) {
            return application2;
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null);
            declaredMethod.setAccessible(true);
            application = (Application) declaredMethod.invoke(null, null);
        } catch (Exception e) {
            C2974a.b("UriUtils", null, S.h(e, new StringBuilder("getCurApplication reflect ActivityThread exception : ")), new Object[0]);
            application = null;
        }
        if (application != null) {
            f26752a = application;
            C2974a.c("UriUtils", "application from ActivityThread", new Object[0]);
            return application;
        }
        try {
            Method declaredMethod2 = Class.forName("android.app.AppGlobals").getDeclaredMethod("getInitialApplication", null);
            declaredMethod2.setAccessible(true);
            application = (Application) declaredMethod2.invoke(null, null);
        } catch (Exception e2) {
            C2974a.b("UriUtils", null, S.h(e2, new StringBuilder("getCurApplication reflect AppGlobals exception : ")), new Object[0]);
        }
        f26752a = application;
        C2974a.c("UriUtils", "application from AppGlobals", new Object[0]);
        return application;
    }

    public static String b(Uri uri) {
        String lastPathSegment = "";
        if ("content".equals(uri.getScheme())) {
            Cursor cursorQuery = null;
            try {
                cursorQuery = a().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    lastPathSegment = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        if (TextUtils.isEmpty(lastPathSegment)) {
            lastPathSegment = uri.getLastPathSegment();
        }
        C2974a.c("UriUtils", "parseFileNameByUri:scheme = " + uri.getScheme() + " ,result = " + lastPathSegment, new Object[0]);
        return lastPathSegment;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(Uri uri) {
        String mimeTypeFromExtension;
        if ("content".equals(uri.getScheme())) {
            mimeTypeFromExtension = a().getContentResolver().getType(uri);
        } else {
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment)) {
                String[] strArrSplit = lastPathSegment.split(ab.f20373a);
                mimeTypeFromExtension = (strArrSplit.length < 2 || TextUtils.isEmpty(strArrSplit[strArrSplit.length + (-1)])) ? "" : MimeTypeMap.getSingleton().getMimeTypeFromExtension(strArrSplit[strArrSplit.length - 1]);
            }
        }
        C2974a.c("UriUtils", "parseMimeTypeByUri:scheme = " + uri.getScheme() + " ,mimeType = " + mimeTypeFromExtension, new Object[0]);
        return !TextUtils.isEmpty(mimeTypeFromExtension) ? mimeTypeFromExtension : "";
    }
}
