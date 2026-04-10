package A;

import Xb.C1113c;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.db.greendao.SaveTaskDao;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f8.C2346a;
import f8.C2347b;
import fj.AbstractC2614a;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import l0.C2862b;
import m0.C2940b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class W3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ReentrantLock f183q = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f184r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f185s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f186t = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f187a;
    public Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f188c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Boolean f198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f199p;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f200a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f201c;
        public final Uri d;
        public final String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f202f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f203g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f204h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f205i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f206j;

        public a(long j10, int i10, long j11, String str, int i11, int i12, boolean z4, boolean z7, long j12) {
            this.f200a = j10;
            this.b = i10;
            this.f201c = j11;
            if (z7) {
                this.d = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j10);
            } else {
                this.d = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j10);
            }
            this.e = str;
            this.f202f = i11;
            this.f203g = i12;
            this.f204h = z4;
            this.f205i = z7;
            this.f206j = j12;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Media{id: ");
            sb2.append(this.f200a);
            sb2.append(", ori: ");
            sb2.append(this.b);
            sb2.append(", date: ");
            sb2.append(this.f201c);
            sb2.append(", uri: ");
            sb2.append(this.d);
            sb2.append(", path: ");
            sb2.append(this.e);
            sb2.append(", w: ");
            sb2.append(this.f202f);
            sb2.append(", h: ");
            sb2.append(this.f203g);
            sb2.append(", gif: ");
            sb2.append(this.f204h);
            sb2.append(", video: ");
            sb2.append(this.f205i);
            sb2.append(", size: ");
            return M.e(this.f206j, "}", sb2);
        }
    }

    public static Bitmap a(int i10, int i11, byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i11;
        options.inPurgeable = true;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i12 = i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (bitmapDecodeByteArray != null && i12 != 0) {
            Matrix matrix = new Matrix();
            new Matrix();
            if (i12 != 0) {
                matrix.setRotate(i12, bitmapDecodeByteArray.getWidth() * 0.5f, bitmapDecodeByteArray.getHeight() * 0.5f);
            }
            try {
                Log.d("Thumbnail", "createBitmap:createBitmap start ", new Object[0]);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                Log.d("Thumbnail", "createBitmap: createBitmap end", new Object[0]);
                if (bitmapCreateBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateBitmap;
            } catch (Exception e) {
                Log.w("Thumbnail", "Failed to rotate thumbnail", e);
            }
        }
        return bitmapDecodeByteArray;
    }

    @Nullable
    public static a b(Cursor cursor) {
        String str;
        String str2;
        int i10;
        String strN = Xb.t.n(cursor.getString(3), "");
        Log.d("Thumbnail", N2.g("createMediaFromCursor data: ", strN), new Object[0]);
        try {
        } catch (IOException e) {
            e = e;
            str = strN;
            str2 = "Thumbnail";
            i10 = 0;
        }
        if (TextUtils.isEmpty(strN) || !new File(strN).getCanonicalFile().exists()) {
            str = strN;
            str2 = "Thumbnail";
            i10 = 0;
            Log.w(str2, N2.g("createMediaFromCursor file maybe deleted, data ", str), new Object[i10]);
            return null;
        }
        long j10 = cursor.getLong(0);
        boolean zEqualsIgnoreCase = strN.substring(strN.lastIndexOf(46)).equalsIgnoreCase(".gif");
        str = strN;
        str2 = "Thumbnail";
        i10 = 0;
        try {
            return new a(j10, cursor.getInt(1), cursor.getLong(2), strN, cursor.getInt(4), cursor.getInt(5), zEqualsIgnoreCase, cursor.getInt(6) == 3, cursor.getLong(7));
        } catch (IOException e2) {
            e = e2;
        }
        Log.w(str2, "createMediaFromCursor, e " + e, new Object[i10]);
        Log.w(str2, N2.g("createMediaFromCursor file maybe deleted, data ", str), new Object[i10]);
        return null;
    }

    public static W3 c(Uri uri, Bitmap bitmap, int i10, boolean z4) {
        int i11;
        int i12;
        if (bitmap == null) {
            Log.e("Thumbnail", "Failed to create thumbnail from null bitmap", new Object[0]);
            return null;
        }
        W3 w32 = new W3();
        w32.f188c = false;
        w32.d = false;
        w32.e = false;
        w32.f191h = false;
        w32.f192i = -1;
        w32.f193j = -1;
        w32.f194k = -1L;
        w32.f195l = false;
        w32.f198o = null;
        w32.f199p = true;
        w32.f187a = uri;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(width, height) / 1080.0f;
        if (i10 != 0 || z4 || fMax != 1.0f) {
            if (fMax < 1.0f) {
                fMax = 1.0f;
            }
            int i13 = (int) (width / fMax);
            int i14 = (int) (height / fMax);
            if (i10 % 180 != 0) {
                i12 = i13;
                i11 = i14;
            } else {
                i11 = i13;
                i12 = i14;
            }
            Matrix matrix = new Matrix();
            matrix.reset();
            float f10 = 1.0f / fMax;
            matrix.postScale(f10, f10);
            matrix.postTranslate((-i13) / 2.0f, (-i14) / 2.0f);
            matrix.postRotate(i10);
            float f11 = i11 / 2.0f;
            float f12 = i12 / 2.0f;
            matrix.postTranslate(f11, f12);
            matrix.postScale(z4 ? -1.0f : 1.0f, 1.0f, f11, f12);
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(bitmap, matrix, paint);
                bitmap.recycle();
                bitmap = bitmapCreateBitmap;
            } catch (Exception | OutOfMemoryError e) {
                Log.w("Thumbnail", "Failed to rotate thumbnail", e);
                bitmap = null;
            }
        }
        w32.b = bitmap;
        return w32;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W3 d(byte[] bArr, int i10, int i11, Uri uri) throws Throwable {
        Bitmap bitmapU;
        if (11 > i11) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        } else {
            C2347b c2347bC = C2346a.c(bArr);
            if (c2347bC != null) {
                bitmapU = c2347bC.u();
                if (bitmapU == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = i11;
                    options.inPurgeable = true;
                    bitmapU = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                }
                return c(uri, bitmapU, i10, false);
            }
            Log.e("Thumbnail", "failed to extract thumbnail from exif", new Object[0]);
        }
        bitmapU = null;
        if (bitmapU == null) {
        }
        return c(uri, bitmapU, i10, false);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0140  */
    @SuppressLint({"InlinedApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W3 e(Context context, Uri uri) {
        int i10;
        String str;
        int i11;
        int i12;
        String[] strArr;
        int i13;
        int i14;
        int i15;
        String str2;
        long j10;
        String string;
        String str3;
        long j11;
        boolean z4;
        Bitmap bitmapF;
        Log.d("Thumbnail", N2.d(uri, "createThumbnailFromUri() , uri = "), new Object[0]);
        if (uri == null || uri.getPath() == null) {
            i10 = 0;
            str = "Thumbnail";
        } else {
            boolean zContains = uri.getPath().contains("/images/media");
            ContentResolver contentResolver = context.getContentResolver();
            if (zContains) {
                i12 = 3;
                i11 = 5;
                strArr = new String[]{"_id", "_data", "orientation", "width", "height", "_size", "is_trashed", "is_favorite"};
            } else {
                i11 = 5;
                i12 = 3;
                strArr = new String[]{"_id", "_data", "width", "height", "_size", "resolution", "is_trashed", "is_favorite"};
            }
            String[] strArr2 = strArr;
            int i16 = i11;
            int i17 = i12;
            Cursor cursorQuery = contentResolver.query(uri, strArr2, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j12 = cursorQuery.getLong(0);
                        if (cursorQuery.getInt(6) == 1) {
                            Log.w("Thumbnail", "media item " + j12 + " has already been trashed", new Object[0]);
                            cursorQuery.close();
                            return null;
                        }
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("is_favorite")) == -1) {
                            Log.w("Thumbnail", "media item " + j12 + " is_favorite = -1", new Object[0]);
                            cursorQuery.close();
                            return null;
                        }
                        String string2 = cursorQuery.getString(1);
                        i13 = zContains ? cursorQuery.getInt(2) : 0;
                        i14 = zContains ? cursorQuery.getInt(i17) : cursorQuery.getInt(2);
                        i15 = zContains ? cursorQuery.getInt(4) : cursorQuery.getInt(i17);
                        if (zContains) {
                            str2 = "Thumbnail";
                            j10 = cursorQuery.getInt(i16);
                        } else {
                            str2 = "Thumbnail";
                            j10 = cursorQuery.getInt(4);
                        }
                        if ((i14 == 0 || i15 == 0) && !zContains && (string = cursorQuery.getString(i16)) != null) {
                            String[] strArrSplit = string.split("x");
                            if (strArrSplit.length == 2) {
                                i14 = Integer.parseInt(strArrSplit[0]);
                                i15 = Integer.parseInt(strArrSplit[1]);
                            }
                        }
                        str3 = string2;
                        j11 = j12;
                        z4 = true;
                    } else {
                        str2 = "Thumbnail";
                        j10 = -1;
                        i13 = 0;
                        i14 = 0;
                        str3 = null;
                        i15 = 0;
                        j11 = -1;
                        z4 = false;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (z4) {
                        if (zContains) {
                            String strG = Xb.t.g(new File(str3));
                            if (TextUtils.isEmpty(strG) || !strG.startsWith("PANO_")) {
                                Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(context.getContentResolver(), j11, 1, null);
                                bitmapF = (thumbnail == null && C3594c.f29865k) ? k(context, j11, i13, str3) : thumbnail;
                            } else {
                                bitmapF = k(context, j11, i13, str3);
                            }
                            if (bitmapF == null) {
                                bitmapF = ThumbnailUtils.createImageThumbnail(str3, 1);
                            }
                            if (bitmapF == null && str3 != null && str3.endsWith(".HEIC")) {
                                bitmapF = m(i14, i15, i13, str3);
                            }
                        } else {
                            bitmapF = f(null, str3, null, null, null, i14, i15);
                            if (bitmapF == null) {
                                bitmapF = ThumbnailUtils.createVideoThumbnail(str3, 1);
                            }
                        }
                        W3 w3C = c(uri, bitmapF, 0, false);
                        if (w3C != null) {
                            w3C.o(j10);
                            if (zContains && str3 != null && !TextUtils.isEmpty(str3)) {
                                w3C.e = str3.substring(str3.lastIndexOf(46)).equalsIgnoreCase(".gif");
                            }
                        }
                        Log.d(str2, "createThumbnailFromUri() returned: " + w3C, new Object[0]);
                        return w3C;
                    }
                    str = str2;
                    i10 = 0;
                } finally {
                }
            }
        }
        Log.d(str, "createThumbnailFromUri() returned: null", new Object[i10]);
        return null;
    }

    public static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, String str, FileDescriptor fileDescriptor, Application application, Uri uri, int i10, int i11) {
        int i12;
        int i13;
        MediaMetadataRetriever mediaMetadataRetriever2 = mediaMetadataRetriever != null ? mediaMetadataRetriever : new MediaMetadataRetriever();
        try {
            try {
                if (str != null) {
                    mediaMetadataRetriever2.setDataSource(str);
                } else if (fileDescriptor != null) {
                    mediaMetadataRetriever2.setDataSource(fileDescriptor);
                } else {
                    if (application == null || uri == null) {
                        throw new IllegalArgumentException("both fp, fd, and uri are null");
                    }
                    mediaMetadataRetriever2.setDataSource(application, uri);
                }
                int i14 = Integer.parseInt(mediaMetadataRetriever2.extractMetadata(24));
                if (i14 == 90 || i14 == 270) {
                    i12 = i10;
                    i13 = i11;
                } else {
                    i13 = i10;
                    i12 = i11;
                }
                int i15 = Integer.parseInt(mediaMetadataRetriever2.extractMetadata(18));
                int i16 = Integer.parseInt(mediaMetadataRetriever2.extractMetadata(19));
                MediaMetadataRetriever.BitmapParams bitmapParams = new MediaMetadataRetriever.BitmapParams();
                bitmapParams.setPreferredConfig(Bitmap.Config.ARGB_8888);
                Bitmap bitmapG = g(mediaMetadataRetriever2, i13, i12, i15, i16, bitmapParams);
                if (mediaMetadataRetriever == null) {
                    try {
                        mediaMetadataRetriever2.close();
                    } catch (Exception e) {
                        Log.e("Thumbnail", S.h(e, new StringBuilder("createVideoThumbnailBitmap: ")), new Object[0]);
                    }
                }
                return bitmapG;
            } catch (Throwable th2) {
                if (mediaMetadataRetriever == null) {
                    try {
                        mediaMetadataRetriever2.close();
                    } catch (Exception e2) {
                        Log.e("Thumbnail", S.h(e2, new StringBuilder("createVideoThumbnailBitmap: ")), new Object[0]);
                    }
                }
                throw th2;
            }
        } catch (Exception e4) {
            Log.e("Thumbnail", e4.getMessage(), e4);
            if (mediaMetadataRetriever != null) {
                return null;
            }
            try {
                mediaMetadataRetriever2.close();
                return null;
            } catch (Exception e7) {
                Log.e("Thumbnail", S.h(e7, new StringBuilder("createVideoThumbnailBitmap: ")), new Object[0]);
                return null;
            }
        }
    }

    public static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, int i10, int i11, int i12, int i13, MediaMetadataRetriever.BitmapParams bitmapParams) {
        Log.d("Thumbnail", "getFrameAtTime", new Object[0]);
        if (i10 <= i12 || i11 <= i13) {
            Bitmap scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(1L, 2, i10, i11, bitmapParams);
            Objects.requireNonNull(scaledFrameAtTime);
            return scaledFrameAtTime;
        }
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1L, 2, bitmapParams);
        Objects.requireNonNull(frameAtTime);
        return frameAtTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a h(ContentResolver contentResolver) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr = {"_id", "orientation", "datetaken", "_data", "width", "height", "media_type", "_size"};
        String strG = androidx.concurrent.futures.a.g(W.h(A3.H2.i(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g((Build.VERSION.SDK_INT >= 30 ? "is_favorite != -1 AND " : "").concat("((("), "mime_type='image/jpeg'"), " OR "), "mime_type='image/heic'"), " OR "), "mime_type='image/gif'"), " OR "), "mime_type='image/heif'"), ") AND media_type = 1)"), " OR media_type = 3)"), " AND relative_path COLLATE NOCASE ='"), l4.C.f23451c, "'"), " AND _size > 0");
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-sort-order", "datetaken DESC,_id DESC");
        bundle.putString("android:query-arg-sql-selection", strG);
        Log.v("Thumbnail", "getLastMedia baseUri: " + contentUri + ", selection: " + strG + ", order: datetaken DESC,_id DESC");
        Cursor cursor2 = null;
        try {
            bundle.putInt("android:query-arg-limit", 1);
            cursorQuery = contentResolver.query(contentUri, strArr, bundle, null);
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    a aVarB = b(cursorQuery);
                    if (aVarB != null) {
                        Log.d("Thumbnail", "getLastMedia, media: " + aVarB, new Object[0]);
                        cursorQuery.close();
                        return aVarB;
                    }
                } catch (Exception e) {
                    e = e;
                    cursor = null;
                    try {
                        Log.w("Thumbnail", "getLastMedia error", e);
                        if (cursorQuery != null) {
                        }
                        if (cursor != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursorQuery;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                    cursor2 = cursorQuery;
                    if (cursor2 != null) {
                    }
                    if (cursor != null) {
                    }
                    throw th;
                }
            }
            bundle.putInt("android:query-arg-limit", 5);
            cursorQuery2 = contentResolver.query(contentUri, strArr, bundle, null);
        } catch (Exception e2) {
            e = e2;
            cursor = null;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
        while (cursorQuery2 != null) {
            try {
                if (!cursorQuery2.moveToNext()) {
                    break;
                }
                a aVarB2 = b(cursorQuery2);
                if (aVarB2 != null) {
                    Log.d("Thumbnail", "getLastMedia, further query 5 rows, media: " + aVarB2, new Object[0]);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    cursorQuery2.close();
                    return aVarB2;
                }
            } catch (Exception e4) {
                cursor = cursorQuery2;
                e = e4;
                Log.w("Thumbnail", "getLastMedia error", e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th5) {
                cursor2 = cursorQuery;
                cursor = cursorQuery2;
                th = th5;
                if (cursor2 != null) {
                }
                if (cursor != null) {
                }
                throw th;
            }
            return null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (cursorQuery2 != null) {
            cursorQuery2.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W3 i(Context context, ContentResolver contentResolver) throws Throwable {
        ReentrantLock reentrantLock;
        FileInputStream fileInputStream;
        ReentrantLock reentrantLock2;
        String str;
        File file;
        DataInputStream dataInputStream;
        FileInputStream fileInputStream2;
        String str2;
        DataInputStream dataInputStream2;
        FileInputStream fileInputStream3;
        ?? r14;
        BufferedInputStream bufferedInputStream;
        ?? r12;
        Object obj;
        Object obj2;
        FileInputStream fileInputStream4;
        int i10;
        int i11;
        int i12;
        boolean z4;
        long j10;
        boolean z7;
        ReentrantLock reentrantLock3 = f183q;
        BufferedInputStream bufferedInputStream2 = null;
        if (context == null) {
            return null;
        }
        File filesDir = context.getFilesDir();
        String str3 = "last_thumb";
        File file2 = new File(filesDir, "last_thumb");
        try {
            try {
                reentrantLock3.lockInterruptibly();
                fileInputStream4 = new FileInputStream(file2);
            } catch (Throwable th2) {
                th = th2;
                obj2 = filesDir;
                obj = str3;
            }
            try {
                bufferedInputStream2 = new BufferedInputStream(fileInputStream4, 4096);
            } catch (SQLiteException | IOException e) {
                e = e;
                reentrantLock2 = reentrantLock3;
                str2 = "Fail to load bitmap. ";
                bufferedInputStream2 = null;
            } catch (InterruptedException e2) {
                e = e2;
                reentrantLock2 = reentrantLock3;
                str = "Stop try to get bitmap, Thread is interrupted. path=";
                file = file2;
                bufferedInputStream2 = null;
            } catch (Throwable th3) {
                th = th3;
                reentrantLock = reentrantLock3;
                fileInputStream = fileInputStream4;
                r14 = 0;
                bufferedInputStream = null;
                r12 = fileInputStream;
                C1113c.b(r12);
                C1113c.b(bufferedInputStream);
                C1113c.b(r14);
                if (reentrantLock.isHeldByCurrentThread()) {
                }
                throw th;
            }
            try {
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream2);
                try {
                    try {
                        try {
                            str2 = "Fail to load bitmap. ";
                            try {
                                Uri uri = Uri.parse(dataInputStream3.readUTF());
                                if (uri == null) {
                                    Log.d("Thumbnail", "getLastThumbnailFromFile() returned null ", new Object[0]);
                                    C1113c.b(fileInputStream4);
                                    C1113c.b(bufferedInputStream2);
                                    C1113c.b(dataInputStream3);
                                    if (!reentrantLock3.isHeldByCurrentThread()) {
                                        return null;
                                    }
                                    reentrantLock3.unlock();
                                    return null;
                                }
                                file = file2;
                                try {
                                    String queryParameter = uri.getQueryParameter("version");
                                    if (queryParameter == null) {
                                        queryParameter = SessionDescription.SUPPORTED_SDP_VERSION;
                                    }
                                    i10 = Integer.parseInt(queryParameter);
                                    str = "Stop try to get bitmap, Thread is interrupted. path=";
                                } catch (Exception unused) {
                                    str = "Stop try to get bitmap, Thread is interrupted. path=";
                                    i10 = 0;
                                }
                                try {
                                    reentrantLock2 = reentrantLock3;
                                    try {
                                        try {
                                            Log.d("Thumbnail", "getLastThumbnailFromFile: version: " + i10, new Object[0]);
                                            if (i10 >= 1) {
                                                z4 = dataInputStream3.readBoolean();
                                                Log.d("Thumbnail", "getLastThumbnailFromFile: isGif:" + z4, new Object[0]);
                                                i11 = dataInputStream3.readInt();
                                                Log.d("Thumbnail", "getLastThumbnailFromFile: gifWidth:" + i11, new Object[0]);
                                                i12 = dataInputStream3.readInt();
                                                Log.d("Thumbnail", "getLastThumbnailFromFile: gifHeight:" + i12, new Object[0]);
                                            } else {
                                                i11 = -1;
                                                i12 = -1;
                                                z4 = false;
                                            }
                                            if (i10 >= 2) {
                                                long j11 = dataInputStream3.readLong();
                                                Log.d("Thumbnail", "getLastThumbnailFromFile: fileSize:" + j11, new Object[0]);
                                                j10 = j11;
                                            } else {
                                                j10 = -1;
                                            }
                                            if (i10 >= 3) {
                                                z7 = dataInputStream3.readBoolean();
                                                Log.d("Thumbnail", "getLastThumbnailFromFile: isVideo:" + z7, new Object[0]);
                                            } else {
                                                z7 = false;
                                            }
                                            Uri uriBuild = uri.buildUpon().clearQuery().build();
                                            if (contentResolver != null && (!C1113c.i(contentResolver, uriBuild) || l4.k.c(context, uriBuild))) {
                                                dataInputStream3.close();
                                                Log.w("Thumbnail", "getLastThumbnailFromFile: invalid uri or trashed file", new Object[0]);
                                                C1113c.b(fileInputStream4);
                                                C1113c.b(bufferedInputStream2);
                                                C1113c.b(dataInputStream3);
                                                if (!reentrantLock2.isHeldByCurrentThread()) {
                                                    return null;
                                                }
                                                reentrantLock2.unlock();
                                                return null;
                                            }
                                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(dataInputStream3);
                                            dataInputStream3.close();
                                            C1113c.b(fileInputStream4);
                                            C1113c.b(bufferedInputStream2);
                                            C1113c.b(dataInputStream3);
                                            if (reentrantLock2.isHeldByCurrentThread()) {
                                                reentrantLock2.unlock();
                                            }
                                            W3 w3C = c(uriBuild, bitmapDecodeStream, 0, false);
                                            if (w3C != null) {
                                                w3C.e = z4;
                                                w3C.f192i = i11;
                                                w3C.f193j = i12;
                                                w3C.f188c = true;
                                                w3C.f191h = z7;
                                                w3C.o(j10);
                                                w3C.f196m = f185s;
                                            }
                                            Log.d("Thumbnail", "getLastThumbnailFromFile() returned: " + w3C, new Object[0]);
                                            return w3C;
                                        } catch (SQLiteException | IOException e4) {
                                            e = e4;
                                            dataInputStream2 = dataInputStream3;
                                            fileInputStream3 = fileInputStream4;
                                            Log.i("Thumbnail", str2 + e, new Object[0]);
                                            C1113c.b(fileInputStream3);
                                            C1113c.b(bufferedInputStream2);
                                            C1113c.b(dataInputStream2);
                                            if (reentrantLock2.isHeldByCurrentThread()) {
                                                return null;
                                            }
                                            reentrantLock2.unlock();
                                            return null;
                                        }
                                    } catch (InterruptedException e7) {
                                        e = e7;
                                        dataInputStream = dataInputStream3;
                                        fileInputStream2 = fileInputStream4;
                                    }
                                } catch (InterruptedException e10) {
                                    e = e10;
                                    reentrantLock2 = reentrantLock3;
                                    dataInputStream = dataInputStream3;
                                    fileInputStream2 = fileInputStream4;
                                }
                            } catch (SQLiteException | IOException e11) {
                                e = e11;
                                reentrantLock2 = reentrantLock3;
                                dataInputStream2 = dataInputStream3;
                                fileInputStream3 = fileInputStream4;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            reentrantLock = reentrantLock3;
                            obj2 = dataInputStream3;
                            obj = fileInputStream4;
                            bufferedInputStream = bufferedInputStream2;
                            r12 = obj;
                            r14 = obj2;
                            C1113c.b(r12);
                            C1113c.b(bufferedInputStream);
                            C1113c.b(r14);
                            if (reentrantLock.isHeldByCurrentThread()) {
                                reentrantLock.unlock();
                            }
                            throw th;
                        }
                    } catch (SQLiteException | IOException e12) {
                        e = e12;
                        reentrantLock2 = reentrantLock3;
                        str2 = "Fail to load bitmap. ";
                        dataInputStream2 = dataInputStream3;
                        fileInputStream3 = fileInputStream4;
                    }
                } catch (InterruptedException e13) {
                    e = e13;
                    reentrantLock2 = reentrantLock3;
                    str = "Stop try to get bitmap, Thread is interrupted. path=";
                    file = file2;
                    dataInputStream = dataInputStream3;
                    fileInputStream2 = fileInputStream4;
                }
            } catch (SQLiteException | IOException e14) {
                e = e14;
                reentrantLock2 = reentrantLock3;
                str2 = "Fail to load bitmap. ";
                dataInputStream2 = null;
                fileInputStream3 = fileInputStream4;
                Log.i("Thumbnail", str2 + e, new Object[0]);
                C1113c.b(fileInputStream3);
                C1113c.b(bufferedInputStream2);
                C1113c.b(dataInputStream2);
                if (reentrantLock2.isHeldByCurrentThread()) {
                }
            } catch (InterruptedException e15) {
                e = e15;
                reentrantLock2 = reentrantLock3;
                str = "Stop try to get bitmap, Thread is interrupted. path=";
                file = file2;
                dataInputStream = null;
                fileInputStream2 = fileInputStream4;
            } catch (Throwable th5) {
                th = th5;
                reentrantLock = reentrantLock3;
                bufferedInputStream = bufferedInputStream2;
                r12 = fileInputStream4;
                r14 = 0;
                C1113c.b(r12);
                C1113c.b(bufferedInputStream);
                C1113c.b(r14);
                if (reentrantLock.isHeldByCurrentThread()) {
                }
                throw th;
            }
        } catch (SQLiteException | IOException e16) {
            e = e16;
            reentrantLock2 = reentrantLock3;
            str2 = "Fail to load bitmap. ";
            bufferedInputStream2 = null;
            dataInputStream2 = null;
            fileInputStream3 = null;
        } catch (InterruptedException e17) {
            e = e17;
            reentrantLock2 = reentrantLock3;
            str = "Stop try to get bitmap, Thread is interrupted. path=";
            file = file2;
            bufferedInputStream2 = null;
            dataInputStream = null;
            fileInputStream2 = null;
        } catch (Throwable th6) {
            th = th6;
            reentrantLock = reentrantLock3;
            fileInputStream = null;
        }
        Log.e("Thumbnail", str + file.getPath(), e);
        C1113c.b(fileInputStream2);
        C1113c.b(bufferedInputStream2);
        C1113c.b(dataInputStream);
        if (!reentrantLock2.isHeldByCurrentThread()) {
            return null;
        }
        reentrantLock2.unlock();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012d A[Catch: Exception -> 0x0115, TryCatch #2 {Exception -> 0x0115, blocks: (B:27:0x00b7, B:29:0x00fa, B:31:0x010d, B:35:0x0117, B:37:0x012d, B:39:0x0135, B:41:0x0143), top: B:48:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135 A[Catch: Exception -> 0x0115, TryCatch #2 {Exception -> 0x0115, blocks: (B:27:0x00b7, B:29:0x00fa, B:31:0x010d, B:35:0x0117, B:37:0x012d, B:39:0x0135, B:41:0x0143), top: B:48:0x00b7 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static W3 j(long j10) {
        Object obj;
        C2940b c2940b;
        Uri uriWithAppendedId;
        jj.c cVarA;
        Log.d("Thumbnail", V1.A.c(j10, "getLatestThumbnailFromPPP: dateTaken = "), new Object[0]);
        C2862b.b().getClass();
        try {
            SaveTaskDao saveTaskDao = (SaveTaskDao) Wg.b.t().f10413c;
            saveTaskDao.getClass();
            jj.d dVar = new jj.d(saveTaskDao);
            dVar.f23117f = 1;
            dVar.b(SaveTaskDao.Properties.f12846Id);
            cVarA = dVar.a();
        } catch (SQLiteCantOpenDatabaseException e) {
            Log.d("DbItemBase", "getLastItem fail, e = " + e.getMessage(), new Object[0]);
        }
        if (Thread.currentThread() != cVarA.e) {
            throw new fj.c("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
        Cursor cursorRawQuery = ((SQLiteDatabase) cVarA.f23113a.b.f4066a).rawQuery(cVarA.f23114c, cVarA.d);
        AbstractC2614a abstractC2614a = (AbstractC2614a) cVarA.b.b;
        abstractC2614a.getClass();
        try {
            ArrayList arrayListH = abstractC2614a.h(cursorRawQuery);
            cursorRawQuery.close();
            if (!arrayListH.isEmpty()) {
                obj = arrayListH.get(0);
            }
            c2940b = (C2940b) obj;
            if (c2940b != null && c2940b.b() && c2940b.f24008m > j10 && !TextUtils.isEmpty(c2940b.f24005j)) {
                try {
                    Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.dataTaken = " + c2940b.f24008m, new Object[0]);
                    Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.mediaId = " + c2940b.f24000c, new Object[0]);
                    Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.path = " + c2940b.d, new Object[0]);
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.u1() && c2940b.a(Global.getApplicationId(), 0, false, false, true, System.currentTimeMillis())) {
                        Log.d("Thumbnail", "getLatestThumbnailFromPPP: ignore stale record", new Object[0]);
                        return null;
                    }
                    uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c2940b.f24000c.longValue());
                    if (l4.C.w(Global.getApplication(), uriWithAppendedId)) {
                        Log.d("Thumbnail", "getLatestThumbnailFromPPP: record not found", new Object[0]);
                        return null;
                    }
                    W3 w3C = c(uriWithAppendedId, ThumbnailUtils.createImageThumbnail(c2940b.f24005j, 1), c2940b.f24002g, false);
                    if (w3C != null) {
                        w3C.o(-1L);
                        w3C.f196m = f186t;
                    }
                    return w3C;
                } catch (Exception e2) {
                    Log.e("Thumbnail", "getLatestThumbnailFromPPP failed", e2);
                }
            }
            return null;
        } catch (Throwable th2) {
            cursorRawQuery.close();
            throw th2;
        }
        obj = null;
        c2940b = (C2940b) obj;
        if (c2940b != null) {
            Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.dataTaken = " + c2940b.f24008m, new Object[0]);
            Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.mediaId = " + c2940b.f24000c, new Object[0]);
            Log.d("Thumbnail", "getLatestThumbnailFromPPP: saveTask.path = " + c2940b.d, new Object[0]);
            boolean z42 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.u1()) {
            }
            uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c2940b.f24000c.longValue());
            if (l4.C.w(Global.getApplication(), uriWithAppendedId)) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap k(Context context, long j10, int i10, String str) throws Throwable {
        Throwable th2;
        long j11;
        ErrnoException errnoException;
        StringBuilder sb2;
        if (Build.VERSION.SDK_INT >= 34) {
            return l(context, j10, i10, str);
        }
        FileDescriptor fileDescriptor = new FileDescriptor();
        Bitmap bitmapL = null;
        long jMmap = -1;
        try {
            fileDescriptor = Os.open(str, OsConstants.O_RDONLY, 0);
            j11 = Os.fstat(fileDescriptor).st_size;
            try {
                try {
                } catch (ErrnoException e) {
                    e = e;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (ErrnoException e2) {
            e = e2;
            j11 = 0;
        } catch (Throwable th4) {
            th2 = th4;
            j11 = 0;
            if (fileDescriptor != null && fileDescriptor.valid()) {
                try {
                    Os.close(fileDescriptor);
                } catch (ErrnoException e4) {
                    Log.e("Thumbnail", "close file error " + str, e4);
                }
            }
            if (jMmap >= 0) {
                throw th2;
            }
            try {
                Os.munmap(jMmap, j11);
                throw th2;
            } catch (ErrnoException e7) {
                Log.e("Thumbnail", "munmap file error " + str, e7);
                throw th2;
            }
        }
        try {
            jMmap = Os.mmap(0L, j11, OsConstants.PROT_READ, OsConstants.MAP_SHARED, fileDescriptor, 0L);
            j11 = j11;
            Os.mlock(jMmap, j11);
            bitmapL = l(context, j10, i10, str);
            Os.munlock(jMmap, j11);
            if (fileDescriptor != null && fileDescriptor.valid()) {
                try {
                    Os.close(fileDescriptor);
                } catch (ErrnoException e10) {
                    Log.e("Thumbnail", "close file error " + str, e10);
                }
            }
            if (jMmap >= 0) {
                try {
                    Os.munmap(jMmap, j11);
                } catch (ErrnoException e11) {
                    errnoException = e11;
                    sb2 = new StringBuilder("munmap file error ");
                    sb2.append(str);
                    Log.e("Thumbnail", sb2.toString(), errnoException);
                }
            }
        } catch (ErrnoException e12) {
            e = e12;
            j11 = j11;
            Log.e("Thumbnail", "getMiniKindThumbnail error " + str, e);
            if (fileDescriptor != null && fileDescriptor.valid()) {
                try {
                    Os.close(fileDescriptor);
                } catch (ErrnoException e13) {
                    Log.e("Thumbnail", "close file error " + str, e13);
                }
            }
            if (jMmap >= 0) {
                try {
                    Os.munmap(jMmap, j11);
                } catch (ErrnoException e14) {
                    errnoException = e14;
                    sb2 = new StringBuilder("munmap file error ");
                    sb2.append(str);
                    Log.e("Thumbnail", sb2.toString(), errnoException);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            j11 = j11;
            th2 = th;
            if (fileDescriptor != null) {
                Os.close(fileDescriptor);
            }
            if (jMmap >= 0) {
            }
        }
        return bitmapL;
    }

    public static Bitmap l(Context context, long j10, int i10, String str) throws Throwable {
        Bitmap bitmap;
        Bitmap bitmap2;
        Cursor cursorQuery;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriI = l4.C.i(context, str, false);
        Cursor cursor = null;
        bitmapDecodeFileDescriptor = null;
        Bitmap bitmapDecodeFileDescriptor = null;
        cursor = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriI.buildUpon().appendQueryParameter("blocking", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).appendQueryParameter("orig_id", String.valueOf(j10)).appendQueryParameter("group_id", String.valueOf(0L)).build(), null, null, null, null);
            } catch (Exception | OutOfMemoryError e) {
                e = e;
                bitmap = null;
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(ContentUris.withAppendedId(uriI, j10), "r");
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, null);
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                cursorQuery.close();
                bitmap2 = bitmapDecodeFileDescriptor;
            } catch (Exception | OutOfMemoryError e2) {
                e = e2;
                bitmap = bitmapDecodeFileDescriptor;
                cursor = cursorQuery;
                Log.e("Thumbnail", "failed to getMiniKindThumbnailByP: " + e, new Object[0]);
                if (cursor != null) {
                    cursor.close();
                }
                bitmap2 = bitmap;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (i10 == 0 || bitmap2 == null) {
                return bitmap2;
            }
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            Matrix matrix = new Matrix();
            matrix.setRotate(i10, width / 2, height / 2);
            return Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, false);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @JacocoForceIgnore
    public static Bitmap m(int i10, int i11, int i12, String str) {
        try {
            int iCeil = (int) Math.ceil(((double) Math.max(i10, i11)) / 512.0d);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = Integer.highestOneBit(iCeil);
            options.inPurgeable = true;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
            if (bitmapDecodeFile == null || i12 == 0) {
                return bitmapDecodeFile;
            }
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            Matrix matrix = new Matrix();
            matrix.setRotate(i12, width / 2, height / 2);
            return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, width, height, matrix, false);
        } catch (Exception e) {
            Log.e("Thumbnail", "decode fail from " + str, e);
            return null;
        }
    }

    public final void n() {
        this.f195l = true;
        Log.d("Thumbnail", "setBitmapApplied(" + this.f187a + "): true", new Object[0]);
    }

    public final void o(long j10) {
        this.f194k = j10;
        StringBuilder sbC = C0589l2.c(j10, "setFileSize: ", ", mUri: ");
        sbC.append(this.f187a);
        sbC.append("@");
        sbC.append(hashCode());
        Log.d("Thumbnail", sbC.toString(), new Object[0]);
    }

    public final void p(long j10) {
        Locale locale = Locale.ENGLISH;
        this.f189f = new SimpleDateFormat("yyyy/MM/dd", locale).format(new Date(j10));
        this.f190g = new SimpleDateFormat("HH:mm", locale).format(new Date(j10));
    }

    public final void q(Uri uri) {
        if (this.f187a == null) {
            Log.d("Thumbnail", N2.d(uri, "setUri: "), new Object[0]);
            this.f187a = uri;
            this.d = false;
        } else {
            Log.d("Thumbnail", "setUri: ignore. oldUri = " + this.f187a + ", newUri = " + uri, new Object[0]);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Thumbnail{mUri=");
        sb2.append(this.f187a);
        sb2.append(", mBitmap=");
        sb2.append(this.b);
        sb2.append(", mFromFile=");
        sb2.append(this.f188c);
        sb2.append(", mWaitingForUri=");
        sb2.append(this.d);
        sb2.append(", mIsGif=");
        sb2.append(this.e);
        sb2.append(", gifWidth=");
        sb2.append(this.f192i);
        sb2.append(", gifHeight=");
        sb2.append(this.f193j);
        sb2.append(", applied=");
        return Q.g(sb2, this.f195l, '}');
    }
}
