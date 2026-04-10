package q7;

import A.C0535a3;
import E2.x;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.market.sdk.LazyFileProvider;
import com.market.sdk.Patcher;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q7.C3186b;
import q7.k;
import v7.C3495a;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27633a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3186b.HandlerC0386b f27634c;

    public c(C3186b.HandlerC0386b handlerC0386b, String str, boolean z4) {
        this.f27634c = handlerC0386b;
        this.f27633a = str;
        this.b = z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri uriForFile;
        List<ResolveInfo> arrayList;
        if (TextUtils.isEmpty(this.f27633a)) {
            return;
        }
        C3186b.HandlerC0386b handlerC0386b = this.f27634c;
        C3186b c3186b = C3186b.this;
        Cursor cursor = null;
        String str = null;
        if (c3186b.b == null || c3186b.f27629a == null) {
            Context context = c3186b.e;
            c3186b.b = k.c(context, context.getPackageName());
            C3186b c3186b2 = C3186b.this;
            if (c3186b2.b != null) {
                synchronized (c3186b2) {
                    if (c3186b2.f27629a == null) {
                        if (c3186b2.b == null) {
                            Context context2 = c3186b2.e;
                            d dVarC = k.c(context2, context2.getPackageName());
                            c3186b2.b = dVarC;
                            if (dVarC != null) {
                                try {
                                    Context context3 = c3186b2.e;
                                    if (g.f27638a == null) {
                                        g.f27638a = new g(context3, "xiaomi_market_sdk_update.db", null, 1);
                                    }
                                    Cursor cursorQuery = g.f27638a.getReadableDatabase().query("update_download", v7.d.f29134a, "package_name=?", new String[]{c3186b2.b.f27635a}, null, null, null);
                                    if (cursorQuery != null) {
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                c3186b2.f27630c = cursorQuery.getLong(cursorQuery.getColumnIndex("download_id"));
                                                k.d dVar = new k.d();
                                                dVar.d = cursorQuery.getInt(cursorQuery.getColumnIndex("version_code"));
                                                dVar.f27657f = cursorQuery.getString(cursorQuery.getColumnIndex("apk_url"));
                                                dVar.f27658g = cursorQuery.getString(cursorQuery.getColumnIndex("apk_hash"));
                                                dVar.f27660i = cursorQuery.getString(cursorQuery.getColumnIndex("diff_url"));
                                                dVar.f27661j = cursorQuery.getString(cursorQuery.getColumnIndex("diff_hash"));
                                                c3186b2.f27629a = dVar;
                                                cursorQuery.close();
                                            } else if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }
                    }
                }
            }
        }
        String str2 = this.f27633a;
        if (this.b) {
            C3186b.HandlerC0386b handlerC0386b2 = this.f27634c;
            String str3 = C3186b.this.f27629a.f27661j;
            if (TextUtils.isEmpty(str3) || TextUtils.equals(v7.b.b(new File(str2)), str3)) {
                String strG = androidx.concurrent.futures.a.g(str2, SplitConstants.DOT_APK);
                C3186b c3186b3 = C3186b.this;
                d dVar2 = c3186b3.b;
                if (dVar2 == null || TextUtils.isEmpty(dVar2.d)) {
                    str2 = null;
                } else {
                    new Patcher().applyPatch(c3186b3.b.d, strG, str2);
                    try {
                        new File(str2).delete();
                    } catch (Exception unused) {
                    }
                    str2 = strG;
                }
            }
        }
        C3186b.HandlerC0386b handlerC0386b3 = this.f27634c;
        handlerC0386b3.getClass();
        if (!(TextUtils.isEmpty(str2) ? false : TextUtils.equals(v7.b.b(new File(str2)), C3186b.this.f27629a.f27658g))) {
            x.f("MarketUpdateDownload", "verify downloaded apk failed");
            return;
        }
        C3186b c3186b4 = C3186b.this;
        c3186b4.getClass();
        Object[] objArr = C3495a.f29122p >= 24;
        Context context4 = c3186b4.e;
        if (objArr == true) {
            uriForFile = LazyFileProvider.a(context4, context4.getPackageName() + ".selfupdate.fileprovider").getUriForFile(new File(str2));
        } else {
            uriForFile = Uri.parse("file://" + str2);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        try {
            arrayList = C0535a3.f245a.getPackageManager().queryIntentActivities(intent, 0);
        } catch (Exception e) {
            x.g("PkgUtils", e.getMessage(), e);
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<ResolveInfo> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo.enabled && activityInfo.exported) {
                str = activityInfo.packageName;
                break;
            }
        }
        if (TextUtils.isEmpty(str)) {
            x.f("MarketUpdateDownload", "no activity found to install apk");
            return;
        }
        if (TextUtils.equals(uriForFile.getScheme(), "content")) {
            context4.grantUriPermission(str, uriForFile, 1);
        }
        intent.setPackage(str);
        intent.setFlags(268435456);
        context4.startActivity(intent);
    }
}
