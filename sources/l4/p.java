package l4;

import A.N2;
import C3.C0774b;
import Eg.J;
import L0.C0922n;
import L0.C0926s;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import com.android.camera.log.Log;
import com.android.camera.storage.MigrateWorker;
import com.android.camera2.compat.theme.custom.mm.top.M0;
import com.xiaomi.camera.basic.Global;
import f0.C2322y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f23581a = new File(Global.getContext().getFilesDir(), "deferImages");

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final boolean a(MigrateWorker migrateWorker) throws Exception {
        int i10 = 3;
        Log.d("PhotoDeferredWriter", "migrateToCameraDirectory", new Object[0]);
        File file = f23581a;
        if (!file.exists()) {
            return true;
        }
        kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
        zVar.f23421a = true;
        Stream<Path> list = Files.list(file.toPath());
        try {
            list.filter(new C0922n(new C0774b(7), 3)).takeWhile(new C0926s(new Za.c(migrateWorker, 2), 3)).forEach(new C2322y(new M0(i10, zVar, migrateWorker), i10));
            We.s sVar = We.s.f9920a;
            Eh.a.b(list, null);
            return zVar.f23421a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Eh.a.b(list, th2);
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final boolean b(File file, MigrateWorker migrateWorker) {
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "getName(...)");
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr = {"_id", "_data"};
        String[] strArr2 = {name};
        Bundle bundle = new Bundle();
        boolean z4 = true;
        if (Build.VERSION.SDK_INT >= 30) {
            bundle.putInt("android:query-arg-match-trashed", 1);
        }
        bundle.putString("android:query-arg-sql-selection", "_display_name = ?");
        bundle.putStringArray("android:query-arg-sql-selection-args", strArr2);
        l lVar = null;
        Cursor cursorQuery = Global.getContext().getContentResolver().query(contentUri, strArr, bundle, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    Uri uriWithAppendedPath = Uri.withAppendedPath(contentUri, String.valueOf(cursor2.getLong(cursor2.getColumnIndexOrThrow("_id"))));
                    kotlin.jvm.internal.l.e(uriWithAppendedPath, "withAppendedPath(...)");
                    String string = cursor2.getString(cursor2.getColumnIndexOrThrow("_data"));
                    kotlin.jvm.internal.l.e(string, "getString(...)");
                    l lVar2 = new l(uriWithAppendedPath, string);
                    J.b(cursor, null);
                    lVar = lVar2;
                } else {
                    We.s sVar = We.s.f9920a;
                    J.b(cursor, null);
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    J.b(cursor, th2);
                    throw th3;
                }
            }
        }
        if (lVar == null) {
            file.delete();
            Log.w("PhotoDeferredWriter", N2.g("No matching URI found for ", file.getName()), new Object[0]);
            return false;
        }
        Uri uri = lVar.f23578a;
        String str = lVar.b;
        try {
            if (!N9.f.m(str)) {
                Log.w("PhotoDeferredWriter", "migrateFileToCameraDirectory can't lock file ".concat(str), new Object[0]);
                return false;
            }
            try {
                if (migrateWorker.isStopped()) {
                    Log.w("PhotoDeferredWriter", "migrateFileToCameraDirectory stoped", new Object[0]);
                    z4 = false;
                } else {
                    c(file, uri);
                    Log.d("PhotoDeferredWriter", "Success migrate " + file.getName() + " to " + uri, new Object[0]);
                }
                N9.f.n(str);
                return z4;
            } catch (IOException e) {
                Log.e("PhotoDeferredWriter", "Write failed: " + lVar + ".first", e);
                N9.f.n(str);
                return false;
            }
        } catch (Throwable th4) {
            N9.f.n(str);
            throw th4;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void c(File file, Uri uri) throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = Global.getContext().getContentResolver().openOutputStream(uri, "rw");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                kotlin.jvm.internal.l.c(outputStreamOpenOutputStream);
                Ae.b.g(fileInputStream, outputStreamOpenOutputStream, 8192);
                J.b(fileInputStream, null);
                file.delete();
                J.b(outputStreamOpenOutputStream, null);
            } finally {
            }
        } finally {
        }
    }
}
