package A;

import A.W3;
import F1.C0868g;
import V3.InterfaceC1064d;
import Xb.C1111a;
import Xb.C1113c;
import Xb.C1116f;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.view.LifecycleOwner;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.ActivityInstantPhoto;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.camera.rx.CameraSchedulers;
import j3.C2791b;
import j6.C2802g;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import l0.C2862b;
import o0.C3074b;
import q4.C3178b;
import s0.C3294f;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W3 f224a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f225c;
    public ContentResolver d;
    public Rect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HandlerThread f229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Handler f230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f231k;

    public static class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Z3 f232a;

        @Override // android.database.ContentObserver
        public final void onChange(boolean z4, Uri uri) {
            Uri uriA = Z3.a(false);
            this.f232a.e(uriA, Z3.b(uriA));
        }
    }

    public static class b extends LifecycleAsyncTask<Void, Void, W3> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f233h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f234i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f235j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final WeakReference f236k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final WeakReference f237l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final WeakReference f238m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f239n = 0;

        public b(boolean z4, boolean z7, WeakReference weakReference, Z3 z32, W3 w32) {
            this.f233h = z4;
            this.f234i = z7;
            this.f236k = weakReference;
            this.f237l = new WeakReference(z32);
            this.f238m = new WeakReference(w32);
            Log.d("ThumbnailUpdater", "LoadThumbnailTask: thumbnail on task create: " + w32, new Object[0]);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:160:0x0318  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x031c  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x037c  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0380  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0395  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x03ca  */
        /* JADX WARN: Removed duplicated region for block: B:212:0x03cd  */
        /* JADX WARN: Removed duplicated region for block: B:215:0x03d6  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x03d8  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
        /* JADX WARN: Type inference failed for: r3v35, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v43 */
        @Override // com.xiaomi.camera.common.LifecycleAsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final W3 e(Void[] voidArr) throws Throwable {
            ArrayList<Uri> arrayList;
            Uri uri;
            W3 w32;
            W3 w33;
            W3.a aVar;
            W3 w34;
            ?? r32;
            Bitmap bitmapD;
            Bitmap bitmapCreateImageThumbnail;
            W3 w3E;
            int i10;
            W3 w3J;
            int i11;
            W3 w35;
            W3 w3J2;
            W3.a aVar2;
            long j10;
            int i12;
            W3 w36;
            int i13 = 0;
            Log.d("ThumbnailUpdater", "LoadThumbnailTask: execute task: " + this + ". lookAtCache = " + this.f233h, new Object[0]);
            ActivityBase activityBase = (ActivityBase) this.f236k.get();
            if (activityBase == null) {
                Log.d("ThumbnailUpdater", "LoadThumbnailTask#doInBackground -> mActivityBaseRef 已被释放", new Object[0]);
            } else if (!g()) {
                ContentResolver contentResolver = activityBase.getContentResolver();
                W3.a aVarH = W3.h(contentResolver);
                Uri uri2 = aVarH == null ? null : aVarH.d;
                Log.d("ThumbnailUpdater", N2.d(uri2, "LoadThumbnailTask: lastUri = "), new Object[0]);
                W3 w37 = (W3) this.f238m.get();
                Log.d("ThumbnailUpdater", "LoadThumbnailTask: currentThumbnail = " + w37, new Object[0]);
                if (uri2 != null && w37 != null) {
                    Uri uri3 = w37.f187a;
                    Log.d("ThumbnailUpdater", N2.d(uri3, "LoadThumbnailTask: thumbnailUri = "), new Object[0]);
                    if (C1113c.i(contentResolver, uri3)) {
                        if (uri3.equals(uri2)) {
                            w37.o(aVarH != null ? aVarH.f206j : -1L);
                        } else {
                            try {
                                if (ContentUris.parseId(uri3) > ContentUris.parseId(uri2)) {
                                    if (l4.k.c(activityBase, uri3)) {
                                        Log.w("ThumbnailUpdater", "Media item has already been trashed: " + uri3, new Object[0]);
                                    }
                                }
                            } catch (Exception e) {
                                Log.w("ThumbnailUpdater", "LoadThumbnailTask: check lastId out date fail.", e);
                            }
                            this.f233h = true;
                        }
                        return w37;
                    }
                    if (r9.d.b() >= 3 && uri3 != null && !uri3.equals(uri2)) {
                        C3074b c3074bB = C2862b.b();
                        Long lValueOf = Long.valueOf(ContentUris.parseId(uri3));
                        c3074bB.getClass();
                        if (C3074b.F(lValueOf) != null) {
                            w37.o(-1L);
                            return w37;
                        }
                    }
                }
                if (!g()) {
                    this.f239n = 1;
                    if ((!C2802g.e() || activityBase.f12012x) && ((arrayList = activityBase.f12014y) == null || arrayList.isEmpty())) {
                        uri = null;
                        w32 = null;
                        if (!g()) {
                            W3[] w3Arr = new W3[1];
                            this.f239n = 2;
                            if (C1116f.n(activityBase.Zb().f10117a) && C2802g.d()) {
                                w33 = w32;
                                aVar = aVarH;
                                r32 = 1;
                                w34 = null;
                            } else {
                                if (!activityBase.f12012x && !activityBase.Yi() && !C3294f.w()) {
                                    ContentResolver contentResolver2 = activityBase.getContentResolver();
                                    W3.a aVarH2 = aVarH == null ? W3.h(contentResolver2) : aVarH;
                                    if (aVarH2 != null) {
                                        boolean z4 = aVarH2.f205i;
                                        W3.a aVar3 = z4 ? null : aVarH2;
                                        if (!z4) {
                                            aVarH2 = null;
                                        }
                                        if (aVar3 == null) {
                                            w33 = w32;
                                            aVar = aVarH;
                                            w34 = null;
                                            if (uri == null || !uri.equals(aVarH2.d)) {
                                                String str = aVarH2.e;
                                                if (str != null) {
                                                    bitmapD = C2791b.d(str);
                                                    Log.d("Thumbnail", "readCover: " + bitmapD, new Object[0]);
                                                } else {
                                                    bitmapD = null;
                                                }
                                                if (bitmapD == null && (w3E = W3.e(activityBase, aVarH2.d)) != null) {
                                                    bitmapD = w3E.b;
                                                }
                                                bitmapCreateImageThumbnail = bitmapD;
                                                aVar3 = aVarH2;
                                            } else {
                                                Log.d("Thumbnail", "getLastThumbnailFromContentResolver: videoUri = " + aVarH2.d, new Object[0]);
                                                i13 = -1;
                                                StringBuilder sbG = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                                if (-1 != i13) {
                                                }
                                                sbG.append(w35);
                                                Log.d("ThumbnailUpdater", sbG.toString(), new Object[i11]);
                                                this.f239n = 3;
                                            }
                                        } else if (r9.d.b() < 3 || (w3J = W3.j(aVar3.f201c)) == null) {
                                            if (uri != null) {
                                                Uri uri4 = aVar3.d;
                                                if (uri.equals(uri4)) {
                                                    Log.d("Thumbnail", N2.d(uri4, "getLastThumbnailFromContentResolver: imageUri = "), new Object[0]);
                                                    w33 = w32;
                                                    aVar = aVarH;
                                                    i13 = -1;
                                                    w34 = null;
                                                    StringBuilder sbG2 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                                    if (-1 != i13) {
                                                    }
                                                    sbG2.append(w35);
                                                    Log.d("ThumbnailUpdater", sbG2.toString(), new Object[i11]);
                                                    this.f239n = 3;
                                                }
                                            }
                                            String str2 = aVar3.e;
                                            String strG = Xb.t.g(new File(str2));
                                            boolean zIsEmpty = TextUtils.isEmpty(strG);
                                            int i14 = aVar3.b;
                                            w33 = w32;
                                            aVar = aVarH;
                                            long j11 = aVar3.f200a;
                                            if (zIsEmpty || !strG.startsWith("PANO_")) {
                                                i10 = 1;
                                                w34 = null;
                                                Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver2, j11, 1, null);
                                                if (thumbnail == null && C3594c.f29865k) {
                                                    thumbnail = W3.k(activityBase, j11, i14, str2);
                                                }
                                                bitmapCreateImageThumbnail = thumbnail;
                                            } else {
                                                bitmapCreateImageThumbnail = W3.l(activityBase, j11, i14, str2);
                                                i10 = 1;
                                                w34 = null;
                                            }
                                            if (bitmapCreateImageThumbnail == null) {
                                                try {
                                                    bitmapCreateImageThumbnail = ThumbnailUtils.createImageThumbnail(str2, i10);
                                                } catch (Exception e2) {
                                                    Log.e("Thumbnail", "exception in createImageThumbnail", e2);
                                                }
                                            }
                                            if (bitmapCreateImageThumbnail == null && str2 != null && str2.endsWith(".HEIC")) {
                                                bitmapCreateImageThumbnail = W3.m(aVar3.f202f, aVar3.f203g, i14, str2);
                                            }
                                        } else {
                                            w3Arr[0] = w3J;
                                            Log.d("Thumbnail", "getLastThumbnailFromContentResolver(1): imageUri = " + w3J.f187a, new Object[0]);
                                            w33 = w32;
                                            aVar = aVarH;
                                            i13 = -2;
                                            w34 = null;
                                            StringBuilder sbG22 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                            if (-1 != i13) {
                                            }
                                            sbG22.append(w35);
                                            Log.d("ThumbnailUpdater", sbG22.toString(), new Object[i11]);
                                            this.f239n = 3;
                                        }
                                        Uri uri5 = aVar3.d;
                                        if (C1113c.i(contentResolver2, uri5)) {
                                            Log.d("Thumbnail", N2.d(uri5, "getLastThumbnailFromContentResolver: lastMedia = "), new Object[0]);
                                            if (bitmapCreateImageThumbnail != null) {
                                                W3 w3C = W3.c(uri5, bitmapCreateImageThumbnail, 0, false);
                                                w3Arr[0] = w3C;
                                                if (w3C != null) {
                                                    if (aVar3 != aVarH2 && aVar3.f204h) {
                                                        w3C.e = true;
                                                        w3C.f192i = aVar3.f202f;
                                                        w3C.f193j = aVar3.f203g;
                                                    }
                                                    w3C.o(aVar3.f206j);
                                                    w3Arr[0].f196m = W3.f184r;
                                                }
                                                i13 = 1;
                                            } else {
                                                i13 = 3;
                                            }
                                        } else {
                                            i13 = 2;
                                        }
                                        StringBuilder sbG222 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                        if (-1 != i13) {
                                        }
                                        sbG222.append(w35);
                                        Log.d("ThumbnailUpdater", sbG222.toString(), new Object[i11]);
                                        this.f239n = 3;
                                    } else if (r9.d.b() < 3 || (w3J2 = W3.j(0L)) == null) {
                                        Log.d("Thumbnail", "getLastThumbnailFromContentResolver: lastUri = null", new Object[0]);
                                        w33 = w32;
                                        aVar = aVarH;
                                        w34 = null;
                                        StringBuilder sbG2222 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                        if (-1 != i13) {
                                            w35 = w33;
                                            i11 = 0;
                                        } else {
                                            i11 = 0;
                                            w35 = w3Arr[0];
                                        }
                                        sbG2222.append(w35);
                                        Log.d("ThumbnailUpdater", sbG2222.toString(), new Object[i11]);
                                        this.f239n = 3;
                                    } else {
                                        w3Arr[0] = w3J2;
                                        Log.d("Thumbnail", "getLastThumbnailFromContentResolver(0): imageUri = " + w3J2.f187a, new Object[0]);
                                        w33 = w32;
                                        aVar = aVarH;
                                        i13 = -2;
                                        w34 = null;
                                        StringBuilder sbG22222 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from provider. code = ", ", thumbnail = ");
                                        if (-1 != i13) {
                                        }
                                        sbG22222.append(w35);
                                        Log.d("ThumbnailUpdater", sbG22222.toString(), new Object[i11]);
                                        this.f239n = 3;
                                    }
                                    if (i13 != -2) {
                                        if (i13 == -1) {
                                            if (w33 == null) {
                                                return w33;
                                            }
                                            if (aVar == null) {
                                                j10 = 0;
                                                aVar2 = aVar;
                                            } else {
                                                aVar2 = aVar;
                                                j10 = aVar2.f201c;
                                            }
                                            W3 w38 = w33;
                                            w38.p(j10);
                                            w38.f191h = aVar2 == null ? false : aVar2.f205i;
                                            return w38;
                                        }
                                        if (i13 != 1) {
                                            if (i13 == 2) {
                                                this.f235j = true;
                                            }
                                            return w34;
                                        }
                                    }
                                    W3.a aVar4 = aVar;
                                    w3Arr[0].p(aVar4 != null ? 0L : aVar4.f201c);
                                    W3 w39 = w3Arr[0];
                                    w39.f191h = aVar4 != null ? false : aVar4.f205i;
                                    return w39;
                                }
                                w33 = w32;
                                aVar = aVarH;
                                w34 = null;
                                r32 = 1;
                            }
                            this.f234i = r32;
                            ArrayList<Uri> arrayList2 = activityBase.f12014y;
                            if (arrayList2 == null || arrayList2.size() == 0) {
                                i13 = 0;
                                StringBuilder sbG3 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from uri list. code = ", ", thumbnail = ");
                                if (-1 != i13) {
                                    w36 = w33;
                                    i12 = 0;
                                } else {
                                    i12 = 0;
                                    w36 = w3Arr[0];
                                }
                                sbG3.append(w36);
                                Log.d("ThumbnailUpdater", sbG3.toString(), new Object[i12]);
                                this.f239n = 4;
                            } else {
                                for (int size = arrayList2.size() - r32; size >= 0; size--) {
                                    Uri uri6 = arrayList2.get(size);
                                    if (C1113c.i(activityBase.getContentResolver(), uri6)) {
                                        if (uri != null && uri.equals(uri6)) {
                                            i13 = -1;
                                            break;
                                        }
                                        W3 w3E2 = W3.e(activityBase, uri6);
                                        w3Arr[0] = w3E2;
                                        if (w3E2 != null) {
                                            i13 = 1;
                                            break;
                                        }
                                    }
                                }
                                i13 = 0;
                                StringBuilder sbG32 = Mf.f.g(i13, "LoadThumbnailTask: get last thumbnail from uri list. code = ", ", thumbnail = ");
                                if (-1 != i13) {
                                }
                                sbG32.append(w36);
                                Log.d("ThumbnailUpdater", sbG32.toString(), new Object[i12]);
                                this.f239n = 4;
                            }
                            if (i13 != -2) {
                            }
                            W3.a aVar42 = aVar;
                            w3Arr[0].p(aVar42 != null ? 0L : aVar42.f201c);
                            W3 w392 = w3Arr[0];
                            w392.f191h = aVar42 != null ? false : aVar42.f205i;
                            return w392;
                        }
                    } else {
                        if (uri2 != null) {
                            if (this.f233h) {
                                W3 w3I = W3.i(activityBase, contentResolver);
                                Log.d("ThumbnailUpdater", "LoadThumbnailTask: cached thumbnail = " + w3I, new Object[0]);
                                if (w3I != null) {
                                    w32 = w3I;
                                    uri = w3I.f187a;
                                } else {
                                    w32 = w3I;
                                    uri = null;
                                }
                            }
                            if (!g()) {
                            }
                        } else {
                            this.f234i = true;
                            Log.d("ThumbnailUpdater", "LoadThumbnailTask: no image/video was found", new Object[0]);
                        }
                        uri = null;
                        w32 = null;
                        if (!g()) {
                        }
                    }
                }
            }
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.xiaomi.camera.common.LifecycleAsyncTask
        public final void h(W3 w32) {
            W3 w33 = w32;
            StringBuilder sb2 = new StringBuilder("LoadThumbnailTask onPostExecute, thumbnail is ");
            sb2.append(w33);
            AtomicBoolean atomicBoolean = this.e;
            sb2.append(atomicBoolean.get() ? ", canceled" : ", not canceled");
            sb2.append(", noNeedUpdateThumbnail is ");
            sb2.append(this.f235j);
            Log.d("ThumbnailUpdater", sb2.toString(), new Object[0]);
            Z3 z32 = (Z3) this.f237l.get();
            if (atomicBoolean.get() || this.f235j || z32 == null) {
                return;
            }
            Log.d("ThumbnailUpdater", "LoadThumbnailTask: thumbnail on task complete: " + z32.f224a, new Object[0]);
            z32.g(w33, true, false, this.f234i);
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public final void onStop(LifecycleOwner lifecycleOwner) {
            Log.i("ThumbnailUpdater", "LoadThumbnailTask#onStop -> activityBase invoked onStop(), now cancel task.", new Object[0]);
            Log.i("ThumbnailUpdater", "LoadThumbnailTask#onStop -> taskStatus %d" + this.f239n, new Object[0]);
            d();
        }
    }

    public static class c extends LifecycleAsyncTask<W3, Void, Void> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final WeakReference f240h;

        public c(WeakReference weakReference) {
            this.f240h = weakReference;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.xiaomi.camera.common.LifecycleAsyncTask
        public final Void e(W3[] w3Arr) throws Throwable {
            W3[] w3Arr2;
            int i10;
            String str;
            File file;
            int i11;
            int i12;
            BufferedOutputStream bufferedOutputStream;
            DataOutputStream dataOutputStream;
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2;
            W3[] w3Arr3 = w3Arr;
            int length = w3Arr3.length;
            if (g()) {
                return null;
            }
            ActivityBase activityBase = (ActivityBase) this.f240h.get();
            String str2 = "ThumbnailUpdater";
            int i13 = 0;
            if (activityBase == null) {
                Log.d("ThumbnailUpdater", "SaveThumbnailTask#doInBackground -> activityBase已被释放", new Object[0]);
                return null;
            }
            File filesDir = activityBase.getFilesDir();
            int i14 = 0;
            while (i14 < length) {
                W3 w32 = w3Arr3[i14];
                if (w32 != null) {
                    Log.d(str2, N2.d(w32.f187a, "saveThumbnail: uri="), new Object[i13]);
                    W3 w33 = w3Arr3[i14];
                    ReentrantLock reentrantLock = W3.f183q;
                    if (w33.f187a == null) {
                        Log.w("Thumbnail", "Fail to store bitmap. uri is null", new Object[i13]);
                        w3Arr2 = w3Arr3;
                        i10 = length;
                        str = str2;
                        file = filesDir;
                        i11 = i14;
                        i12 = i13;
                    } else {
                        File file2 = new File(filesDir, "last_thumb");
                        try {
                            reentrantLock.lock();
                            fileOutputStream2 = new FileOutputStream(file2);
                            w3Arr2 = w3Arr3;
                            try {
                                try {
                                    i10 = length;
                                    try {
                                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream2, 4096);
                                    } catch (IOException e) {
                                        e = e;
                                        str = str2;
                                        file = filesDir;
                                        i11 = i14;
                                        i12 = 0;
                                        bufferedOutputStream = null;
                                        dataOutputStream = null;
                                        Log.e("Thumbnail", "Fail to store bitmap. path=" + file2.getPath(), e);
                                        C1113c.b(fileOutputStream2);
                                        C1113c.b(bufferedOutputStream);
                                        C1113c.b(dataOutputStream);
                                        reentrantLock.unlock();
                                        i14 = i11 + 1;
                                        i13 = i12;
                                        w3Arr3 = w3Arr2;
                                        length = i10;
                                        str2 = str;
                                        filesDir = file;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    bufferedOutputStream = null;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                i10 = length;
                            }
                            try {
                                dataOutputStream = new DataOutputStream(bufferedOutputStream);
                                str = str2;
                                try {
                                    try {
                                        file = filesDir;
                                        i11 = i14;
                                        try {
                                            dataOutputStream.writeUTF(w33.f187a.buildUpon().appendQueryParameter("version", String.valueOf(3)).build().toString());
                                            i12 = 0;
                                        } catch (IOException e4) {
                                            e = e4;
                                            i12 = 0;
                                            Log.e("Thumbnail", "Fail to store bitmap. path=" + file2.getPath(), e);
                                            C1113c.b(fileOutputStream2);
                                            C1113c.b(bufferedOutputStream);
                                            C1113c.b(dataOutputStream);
                                            reentrantLock.unlock();
                                            i14 = i11 + 1;
                                            i13 = i12;
                                            w3Arr3 = w3Arr2;
                                            length = i10;
                                            str2 = str;
                                            filesDir = file;
                                        }
                                        try {
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: version: 3", new Object[0]);
                                            dataOutputStream.writeBoolean(w33.e);
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: isGif:" + w33.e, new Object[0]);
                                            dataOutputStream.writeInt(w33.f192i);
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: gifWidth:" + w33.f192i, new Object[0]);
                                            dataOutputStream.writeInt(w33.f193j);
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: gifHeight:" + w33.f193j, new Object[0]);
                                            dataOutputStream.writeLong(w33.f194k);
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: fileSize:" + w33.f194k, new Object[0]);
                                            dataOutputStream.writeBoolean(w33.f191h);
                                            i12 = 0;
                                            Log.d("Thumbnail", "saveLastThumbnailToFile: isVideo:" + w33.f191h, new Object[0]);
                                            w33.b.compress(Bitmap.CompressFormat.JPEG, 90, dataOutputStream);
                                            dataOutputStream.close();
                                        } catch (IOException e7) {
                                            e = e7;
                                            Log.e("Thumbnail", "Fail to store bitmap. path=" + file2.getPath(), e);
                                        }
                                    } catch (IOException e10) {
                                        e = e10;
                                        file = filesDir;
                                        i11 = i14;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = fileOutputStream2;
                                    C1113c.b(fileOutputStream);
                                    C1113c.b(bufferedOutputStream);
                                    C1113c.b(dataOutputStream);
                                    reentrantLock.unlock();
                                    throw th;
                                }
                            } catch (IOException e11) {
                                e = e11;
                                str = str2;
                                file = filesDir;
                                i11 = i14;
                                i12 = 0;
                                dataOutputStream = null;
                                Log.e("Thumbnail", "Fail to store bitmap. path=" + file2.getPath(), e);
                                C1113c.b(fileOutputStream2);
                                C1113c.b(bufferedOutputStream);
                                C1113c.b(dataOutputStream);
                                reentrantLock.unlock();
                                i14 = i11 + 1;
                                i13 = i12;
                                w3Arr3 = w3Arr2;
                                length = i10;
                                str2 = str;
                                filesDir = file;
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = fileOutputStream2;
                                dataOutputStream = null;
                                C1113c.b(fileOutputStream);
                                C1113c.b(bufferedOutputStream);
                                C1113c.b(dataOutputStream);
                                reentrantLock.unlock();
                                throw th;
                            }
                        } catch (IOException e12) {
                            e = e12;
                            w3Arr2 = w3Arr3;
                            i10 = length;
                            str = str2;
                            file = filesDir;
                            i11 = i14;
                            i12 = 0;
                            bufferedOutputStream = null;
                            dataOutputStream = null;
                            fileOutputStream2 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedOutputStream = null;
                            dataOutputStream = null;
                            fileOutputStream = null;
                        }
                        C1113c.b(fileOutputStream2);
                        C1113c.b(bufferedOutputStream);
                        C1113c.b(dataOutputStream);
                        reentrantLock.unlock();
                    }
                } else {
                    w3Arr2 = w3Arr3;
                    i10 = length;
                    str = str2;
                    file = filesDir;
                    i11 = i14;
                    i12 = i13;
                }
                i14 = i11 + 1;
                i13 = i12;
                w3Arr3 = w3Arr2;
                length = i10;
                str2 = str;
                filesDir = file;
            }
            return null;
        }
    }

    public static class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Z3 f241a;

        @Override // android.database.ContentObserver
        public final void onChange(boolean z4, Uri uri) {
            Uri uriA = Z3.a(true);
            this.f241a.e(uriA, Z3.b(uriA));
        }
    }

    public static Uri a(boolean z4) {
        Uri contentUri = z4 ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Images.Media.getContentUri("external_primary");
        if (!Z.a.f().g("pref_priority_storage", false)) {
            return contentUri;
        }
        ArrayList<String> arrayList = new ArrayList(MediaStore.getExternalVolumeNames(Global.getApplication()));
        String strC = C3178b.c(Global.getApplication());
        if (arrayList.isEmpty() || arrayList.size() <= 1) {
            return contentUri;
        }
        for (String str : arrayList) {
            if (!"external_primary".equals(str) && strC != null && strC.toLowerCase(Locale.ENGLISH).contains(str)) {
                return z4 ? MediaStore.Video.Media.getContentUri(str) : MediaStore.Images.Media.getContentUri(str);
            }
        }
        return contentUri;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
    public static long b(Uri uri) {
        int columnIndex;
        ContentResolver contentResolver = Global.getApplication().getContentResolver();
        String[] strArr = {"_id"};
        Cursor cursorQuery = null;
        long j10 = -1;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
                bundle.putInt("android:query-arg-limit", 1);
                cursorQuery = contentResolver.query(uri, strArr, bundle, null);
                if (cursorQuery != null && cursorQuery.moveToNext() && (columnIndex = cursorQuery.getColumnIndex("_id")) >= 0) {
                    j10 = cursorQuery.getLong(columnIndex);
                }
            } catch (Exception e) {
                Log.w("ThumbnailUpdater", "queryLastId error", e);
                if (cursorQuery != null) {
                }
            }
            return j10;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public final void c() {
        WeakReference weakReference = this.f225c;
        ActivityBase activityBase = (ActivityBase) weakReference.get();
        if (activityBase == null) {
            Log.i("ThumbnailUpdater", "getLastThumbnail -> activityBase is null.", new Object[0]);
            return;
        }
        if (this.b != null) {
            Log.d("ThumbnailUpdater", "getLastThumbnail: cancel task " + this.b, new Object[0]);
            this.b.d();
        }
        b bVar = new b(true, true, weakReference, this, this.f224a);
        bVar.b(activityBase.getLifecycle());
        bVar.f("LoadThumbnailTask", new Void[0]);
        this.b = bVar;
    }

    @JacocoForceIgnore
    public final void d(boolean z4) {
        WeakReference weakReference = this.f225c;
        ActivityBase activityBase = (ActivityBase) weakReference.get();
        if (activityBase == null) {
            Log.i("ThumbnailUpdater", "getLastThumbnailUncached -> activityBase is null.", new Object[0]);
            return;
        }
        if (this.b != null) {
            Log.d("ThumbnailUpdater", "getLastThumbnailUncached: cancel task " + this.b, new Object[0]);
            this.b.d();
        }
        b bVar = new b(false, z4, weakReference, this, this.f224a);
        bVar.b(activityBase.getLifecycle());
        bVar.f("LoadThumbnailTask", new Void[0]);
        this.b = bVar;
    }

    public final void e(Uri uri, long j10) {
        Uri uriWithAppendedId = this.f231k;
        if (uriWithAppendedId == null || ContentUris.parseId(uriWithAppendedId) != j10) {
            uriWithAppendedId = ContentUris.withAppendedId(uri, j10);
        }
        this.f231k = uriWithAppendedId;
        Log.d("ThumbnailUpdater", "onUriChanged : mLastUri = " + this.f231k, new Object[0]);
    }

    public final void f() {
        WeakReference weakReference = this.f225c;
        ActivityBase activityBase = (ActivityBase) weakReference.get();
        if (activityBase == null) {
            Log.i("ThumbnailUpdater", "saveThumbnailToFile -> activityBase is null.", new Object[0]);
            return;
        }
        W3 w32 = this.f224a;
        if (w32 == null || w32.f188c) {
            return;
        }
        c cVar = new c(weakReference);
        cVar.b(activityBase.getLifecycle());
        cVar.f("SaveThumbnailTask", this.f224a);
    }

    public final void g(W3 w32, boolean z4, boolean z7, boolean z10) {
        this.f224a = w32;
        if (z4) {
            h(z7, z10);
        }
        if (w32 != null) {
            this.f231k = w32.f187a;
            Log.d("ThumbnailUpdater", "setThumbnail mLastUri=" + this.f231k, new Object[0]);
        }
    }

    public final void h(final boolean z4, final boolean z7) {
        final ActivityBase activityBase = (ActivityBase) this.f225c.get();
        if (activityBase == null) {
            Log.i("ThumbnailUpdater", "updateThumbnailView -> activityBase is null.", new Object[0]);
        } else {
            final int iHashCode = activityBase.hashCode();
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: A.Y3
                @Override // java.lang.Runnable
                public final void run() {
                    Z3 z32 = this.f219a;
                    ActivityBase activityBase2 = activityBase;
                    boolean z10 = z4;
                    int i10 = iHashCode;
                    boolean z11 = z7;
                    W3 w32 = z32.f224a;
                    Bitmap bitmap = null;
                    if (w32 != null) {
                        Bitmap bitmap2 = w32.b;
                        if (activityBase2.Si().f18266i != null && activityBase2.Zh() == 228) {
                            boolean z12 = ((F1.A) Z.a.d().a(F1.A.class)).f2539g.d;
                            StringBuilder sbH = P.h("onCoverPageBitmapArrived: ", "、", z12);
                            sbH.append(Z.a.d().a(F1.A.class));
                            Log.d("ActivityBase", sbH.toString(), new Object[0]);
                            if (z12) {
                                ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                                if (bitmap2 != null && !bitmap2.isRecycled()) {
                                    Bitmap.Config config = bitmap2.getConfig();
                                    if (config == null) {
                                        config = Bitmap.Config.ARGB_8888;
                                    }
                                    bitmap = bitmap2.copy(config, true);
                                }
                                imagePrinterManger.getClass();
                                kotlin.jvm.internal.l.f(bitmap, "bitmap");
                                F1.A aE = ImagePrinterManger.e();
                                if (aE.f2539g.d) {
                                    Log.d("ImagePrinterManger", "onPreviewBitmapArrived: ", new Object[0]);
                                    aE.g(bitmap);
                                    FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
                                    if (fragmentPolaroidReview != null) {
                                        C0868g c0868g = fragmentPolaroidReview.f13198p;
                                        F1.A a10 = fragmentPolaroidReview.f13190h;
                                        F1.u uVar = fragmentPolaroidReview.f13195m;
                                        c0868g.getClass();
                                        fragmentPolaroidReview.ke(C0868g.b(a10, uVar, false));
                                    }
                                }
                                C1111a.b(activityBase2, ActivityInstantPhoto.class);
                                activityBase2.yh(M9.c.f5199j);
                                Log.d("ThumbnailUpdater", "won't update thumbnail, consumed", new Object[0]);
                                return;
                            }
                        }
                    }
                    V3.H hOrElse = V3.H.impl().orElse(null);
                    if (hOrElse != null) {
                        hOrElse.q0(z32.f224a, z10, i10, z11);
                    }
                    InterfaceC1064d interfaceC1064dOrElse = InterfaceC1064d.impl().orElse(null);
                    if (interfaceC1064dOrElse == null) {
                        Log.e("ThumbnailUpdater", "won't update thumbnail, protocol not registered", new Throwable());
                    } else if (interfaceC1064dOrElse.canProvide()) {
                        interfaceC1064dOrElse.q0(z32.f224a, z10, i10, z11);
                    } else {
                        Log.e("ThumbnailUpdater", "won't update thumbnail host departed", new Throwable());
                    }
                }
            });
        }
    }
}
