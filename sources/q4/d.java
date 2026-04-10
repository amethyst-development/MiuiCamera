package q4;

import A.C0542c0;
import A.N;
import A.P;
import A.S;
import A.W;
import A.X;
import Xb.G;
import Xb.t;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.arcsoft.camera.wideselfie.WideSelfieEngine;
import com.xiaomi.camera.basic.Global;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.Objects;
import l4.C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri a(String str, String str2, String str3, Context context, int i10) {
        Uri uriInsert;
        StringBuilder sbG = P.g("copy2ShareFile() called with: srcPath = [", str, "], desPath = [", str2, "], title = [");
        sbG.append(str3);
        sbG.append("], context = [");
        sbG.append(context);
        sbG.append("], isPending = [");
        Log.d("ScopedStorageUtil", C0542c0.k(sbG, "]", i10), new Object[0]);
        Uri uri = null;
        if (!C.B(str2)) {
            try {
                t.a(new File(str), new File(str2), false);
            } catch (IOException e) {
                Log.e("ScopedStorageUtil", "copyFile fail  " + str2, e);
            }
            return null;
        }
        String strB = C3177a.b(str2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str3);
        contentValues.put("_display_name", str3);
        contentValues.put("is_pending", Integer.valueOf(i10));
        contentValues.put("relative_path", "DCIM/Camera/");
        contentValues.put("mime_type", strB);
        try {
            if (!TextUtils.isEmpty(strB)) {
                Objects.requireNonNull(strB);
                boolean z4 = strB.startsWith("video");
                uriInsert = context.getContentResolver().insert(C.i(context, str2, z4), contentValues);
                try {
                    context.getContentResolver().notifyChange(uriInsert, null);
                } catch (Exception e2) {
                    uri = uriInsert;
                    e = e2;
                    Log.e("ScopedStorageUtil", "copy to media dir, first insert fail  ".concat(str2), e);
                    uriInsert = uri;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        if (uriInsert != null) {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(context.getContentResolver().openOutputStream(uriInsert));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i11 = bufferedInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i11);
                        }
                        bufferedInputStream.close();
                        bufferedOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e7) {
                Log.w("ScopedStorageUtil", e7);
            }
        }
        return uriInsert;
    }

    @WorkerThread
    public static void b(Uri... uriArr) {
        G.b();
        ContentResolver contentResolver = Global.getApplication().getContentResolver();
        for (Uri uri : uriArr) {
            if (uri != null) {
                try {
                    contentResolver.delete(uri, null, null);
                } catch (Exception e) {
                    Log.w("ScopedStorageUtil", S.h(e, new StringBuilder("delete: ")), new Object[0]);
                }
            }
        }
    }

    public static String c(Context context, String str) {
        String name = new File(str).getName();
        Log.d("ScopedStorageUtil", N.g("getThumbnailFilePathFor(", str, "): ", name), new Object[0]);
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d(context));
        return W.h(sb2, File.separator, name);
    }

    public static String d(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        return W.h(sb2, File.separator, "thumbnails");
    }

    public static Uri e(Context context, String str, long j10) {
        Uri uriInsert;
        ContentValues contentValues = new ContentValues();
        contentValues.put(IjkMediaMeta.IJKM_KEY_FORMAT, Integer.valueOf(WideSelfieEngine.HORIZ_FLIP));
        contentValues.put("media_type", (Integer) 0);
        contentValues.put("_data", str);
        contentValues.put("parent", Long.valueOf(j10));
        File file = new File(str);
        if (file.exists()) {
            contentValues.put("date_modified", Long.valueOf(file.lastModified() / 1000));
        }
        Uri uri = null;
        try {
            uriInsert = context.getContentResolver().insert(MediaStore.Files.getContentUri("external"), contentValues);
        } catch (Exception e) {
            e = e;
        }
        try {
            context.getContentResolver().notifyChange(uriInsert, null);
            return uriInsert;
        } catch (Exception e2) {
            e = e2;
            uri = uriInsert;
            Log.w("ScopedStorageUtil", "insertDirectory fail, path = " + str, e);
            return uri;
        }
    }

    public static void f(Application application, long j10, String str, String str2, long j11, String str3, long j12, int i10, int i11, int i12, String str4, long j13) {
        StringBuilder sb2 = new StringBuilder("PPP: insert record: ");
        sb2.append(j10);
        sb2.append(" | ");
        sb2.append(str);
        X.n(sb2, " | ", str2, " | ");
        sb2.append(j13);
        Log.i("ScopedStorageUtil", sb2.toString(), new Object[0]);
        ContentValues contentValues = new ContentValues();
        contentValues.put("media_store_id", Long.valueOf(j10));
        contentValues.put("media_path", str);
        contentValues.put("thumbnail_path", str2);
        contentValues.put("size", Long.valueOf(j11));
        contentValues.put("mime_type", str3);
        contentValues.put("date_taken", Long.valueOf(j12));
        contentValues.put("width", Integer.valueOf(i10));
        contentValues.put("height", Integer.valueOf(i11));
        contentValues.put("jpeg_rotation", Integer.valueOf(i12));
        contentValues.put("bucket_id", str4);
        contentValues.put("capture_timestamp", Long.valueOf(j13));
        try {
            Log.i("ScopedStorageUtil", "PPP: record uri: " + application.getContentResolver().insert(Uri.parse("content://com.xiaomi.camera.parallelservice.provider.SpecialTypesProvider/processing"), contentValues).toString(), new Object[0]);
        } catch (Exception unused) {
            Log.e("ScopedStorageUtil", "PPP: insert into parallel provider failed!!!", new Object[0]);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static boolean g(Context context, Uri uri, String str) {
        BufferedInputStream bufferedInputStream;
        byte[] bArr;
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStreamOpenOutputStream);
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                    try {
                        bArr = new byte[4096];
                    } finally {
                    }
                } finally {
                }
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i10);
                }
                bufferedOutputStream.flush();
                bufferedInputStream.close();
                bufferedOutputStream.close();
                if (outputStreamOpenOutputStream == null) {
                    return true;
                }
                outputStreamOpenOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e) {
            Log.e("ScopedStorageUtil", "copy to share fd failed, src = " + str, e);
            return false;
        }
    }

    public static boolean h(FileDescriptor fileDescriptor, String str) {
        try {
            FileChannel channel = new FileOutputStream(fileDescriptor).getChannel();
            try {
                FileChannel channel2 = new FileInputStream(str).getChannel();
                try {
                    long size = channel2.size();
                    long jTransferTo = channel2.transferTo(0L, size, channel);
                    channel.truncate(jTransferTo);
                    Log.d("ScopedStorageUtil", "bytes transferred: actually = " + jTransferTo + ", expected = " + size, new Object[0]);
                    channel2.close();
                    channel.close();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.e("ScopedStorageUtil", "copy to share fd failed, src = " + str, e);
            return false;
        }
    }
}
