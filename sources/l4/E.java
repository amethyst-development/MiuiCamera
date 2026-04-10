package l4;

import A.N;
import android.content.ContentValues;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import j3.C2791b;
import java.util.List;
import l4.AbstractC2875b;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends AbstractC2875b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f23468V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public List<C2791b.a> f23469W;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f23470u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ContentValues f23471w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f23473y;

    @JacocoForceIgnore
    public static class a extends AbstractC2875b.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f23474r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public String f23475s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public ContentValues f23476t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f23477u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f23478v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f23479w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<C2791b.a> f23480x;

        public final E a() {
            E e = new E(this);
            e.f23470u = this.f23474r;
            e.f23471w = this.f23476t;
            e.f23472x = this.f23477u;
            e.f23473y = this.f23478v;
            e.f23468V = this.f23479w;
            e.f23501m = this.f23516k;
            e.f23469W = this.f23480x;
            return e;
        }

        @Override // l4.AbstractC2875b.a
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Builder{mUri=");
            sb2.append(this.f23509a);
            sb2.append(", mVideoPath='");
            sb2.append(this.f23474r);
            sb2.append("', mVideoDepthFilePath='");
            sb2.append(this.f23475s);
            sb2.append("', mContentValues=");
            sb2.append(this.f23476t);
            sb2.append(", mIsFinal=");
            sb2.append(this.f23477u);
            sb2.append(", mIsEnableVideoPreviewThumbnail=");
            sb2.append(this.f23478v);
            sb2.append(", mLocation=");
            sb2.append(this.f23517l);
            sb2.append(", mTags=");
            sb2.append(this.f23480x);
            sb2.append(", mTargetVersion=");
            return N.h(sb2, this.f23479w, '}');
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:221:0x0359
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:132)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @com.android.camera.jacoco.JacocoForceIgnore
    public final void d() {
        /*
            r37 = this;
            r1 = r37
            java.lang.String r2 = "save: "
            java.lang.String r3 = "VideoSaveRequest"
            java.lang.String r0 = "save video: start, path -> "
            L3.l r4 = L3.l.g()
            java.lang.String r5 = "recording_save"
            r4.m(r5)
            P9.c r6 = P9.c.b()
            r7 = 5000(0x1388, float:7.006E-42)
            r8 = 1
            int r6 = r6.f(r7, r8)
            java.lang.String r7 = r1.f23470u
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r9 = ""
            if (r7 == 0) goto L3a
            android.app.Application r7 = r1.f23492a
            android.content.ContentResolver r7 = r7.getContentResolver()
            android.net.Uri r10 = r1.f23493c
            java.lang.String r7 = p4.C3134a.i(r7, r10)
            boolean r10 = r9.equals(r7)
            if (r10 != 0) goto L3a
            r1.f23470u = r7
        L3a:
            java.lang.String r7 = r1.f23470u
            r10 = 0
            java.lang.String r7 = Xb.t.n(r7, r9)     // Catch: java.lang.Exception -> L538
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L538
            r11.<init>(r0)     // Catch: java.lang.Exception -> L538
            r11.append(r7)     // Catch: java.lang.Exception -> L538
            java.lang.String r0 = ", uri -> "
            r11.append(r0)     // Catch: java.lang.Exception -> L538
            android.net.Uri r0 = r1.f23493c     // Catch: java.lang.Exception -> L538
            r11.append(r0)     // Catch: java.lang.Exception -> L538
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> L538
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L538
            com.android.camera.log.Log.d(r3, r0, r11)     // Catch: java.lang.Exception -> L538
            l4.u r0 = r1.b
            l4.j r0 = (l4.j) r0
            boolean r11 = r1.f23472x
            boolean r11 = r0.m(r11)
            android.graphics.Bitmap[] r12 = new android.graphics.Bitmap[r8]
            android.content.ContentValues r13 = r1.f23471w
            java.lang.String r14 = "save_cover"
            java.lang.String r15 = "custom_video_cover"
            r17 = 0
            if (r11 == 0) goto L182
            java.util.List<j3.b$a> r0 = r1.f23469W
            if (r0 != 0) goto L7d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f23469W = r0
        L7d:
            byte[] r8 = r13.getAsByteArray(r15)
            java.lang.Boolean r0 = r13.getAsBoolean(r14)
            if (r0 != 0) goto L89
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L89:
            r20 = r0
            if (r8 == 0) goto L9e
            int r0 = r8.length
            if (r0 != 0) goto L91
            goto L9e
        L91:
            int r0 = r8.length
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r8, r10, r0)
            r12[r10] = r0
            r23 = r6
            r24 = r17
            goto L167
        L9e:
            android.net.Uri r0 = r1.f23493c
            r21 = r8
            android.os.ParcelFileDescriptor r8 = q4.C3178b.b(r0, r7)
            android.graphics.Bitmap r0 = j3.C2791b.d(r7)
            r12[r10] = r0
            if (r0 == 0) goto Lb1
            r22 = 1
            goto Lb3
        Lb1:
            r22 = r10
        Lb3:
            if (r22 != 0) goto L12e
            android.media.MediaMetadataRetriever r10 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> Lee java.lang.Exception -> Lf2
            r10.<init>()     // Catch: java.lang.Throwable -> Lee java.lang.Exception -> Lf2
            android.util.Size r0 = Xb.C1113c.h(r13)     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lea
            j3.C2791b.a(r10, r8, r7, r0, r12)     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lea
            r0 = 9
            java.lang.String r0 = r10.extractMetadata(r0)     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lea
            long r23 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lea
            r10.close()     // Catch: java.lang.Exception -> Lcf
            goto Le0
        Lcf:
            r0 = move-exception
            r10 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r0 = A.S.h(r10, r0)
            r2 = 0
            java.lang.Object[] r10 = new java.lang.Object[r2]
            com.android.camera.log.Log.e(r3, r0, r10)
        Le0:
            r24 = r23
            r2 = 0
            r23 = r6
            goto L133
        Le6:
            r0 = move-exception
            r1 = r0
            r8 = r10
            goto L116
        Lea:
            r0 = move-exception
            r23 = r6
            goto Lf6
        Lee:
            r0 = move-exception
            r1 = r0
            r8 = 0
            goto L116
        Lf2:
            r0 = move-exception
            r23 = r6
            r10 = 0
        Lf6:
            java.lang.String r6 = r0.getMessage()     // Catch: java.lang.Throwable -> Le6
            com.android.camera.log.Log.e(r3, r6, r0)     // Catch: java.lang.Throwable -> Le6
            if (r10 == 0) goto L102
            r10.close()     // Catch: java.lang.Exception -> L104
        L102:
            r2 = 0
            goto L131
        L104:
            r0 = move-exception
            r6 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r0 = A.S.h(r6, r0)
            r2 = 0
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.android.camera.log.Log.e(r3, r0, r6)
            goto L102
        L116:
            if (r8 == 0) goto L12d
            r8.close()     // Catch: java.lang.Exception -> L11c
            goto L12d
        L11c:
            r0 = move-exception
            r4 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r0 = A.S.h(r4, r0)
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.android.camera.log.Log.e(r3, r0, r2)
        L12d:
            throw r1
        L12e:
            r23 = r6
            r2 = r10
        L131:
            r24 = r17
        L133:
            if (r22 != 0) goto L15e
            r0 = r12[r2]
            if (r0 == 0) goto L15e
            boolean r0 = r20.booleanValue()
            if (r0 == 0) goto L15e
            r0 = r12[r2]
            java.lang.String r6 = "green"
            boolean r0 = r9.e.a(r0, r6)
            if (r0 != 0) goto L15e
            java.lang.String r0 = "get video cover form video file."
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r3, r0, r6)
            r0 = r12[r2]
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.f(r0, r2)
            r2 = 100
            byte[] r0 = Xb.C1115e.f(r2, r0)
            goto L160
        L15e:
            r0 = r21
        L160:
            if (r8 != 0) goto L163
            goto L166
        L163:
            r8.close()     // Catch: java.io.IOException -> L166
        L166:
            r8 = r0
        L167:
            boolean r0 = r20.booleanValue()
            if (r0 == 0) goto L186
            if (r8 == 0) goto L186
            int r0 = r8.length
            if (r0 == 0) goto L186
            java.util.List<j3.b$a> r0 = r1.f23469W
            j3.b$a r2 = new j3.b$a
            java.lang.String r6 = com.android.camera.jcodec.MCoverBox.fourcc()
            r10 = 0
            r2.<init>(r10, r6, r8)
            r0.add(r2)
            goto L186
        L182:
            r23 = r6
            r24 = r17
        L186:
            int r0 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r0 != 0) goto L199
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.l.f(r7, r0)
            Bg.n r0 = new Bg.n
            r2 = 2
            r0.<init>(r7, r2)
            long r24 = Xb.C1113c.g(r0)
        L199:
            r2 = r4
            r6 = r5
            r4 = r24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r8 = "save video: mHandler -> "
            r0.<init>(r8)
            android.os.Handler r8 = r1.f23501m
            r0.append(r8)
            java.lang.String r8 = ", duration -> "
            r0.append(r8)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r8 = 0
            java.lang.Object[] r10 = new java.lang.Object[r8]
            com.android.camera.log.Log.d(r3, r0, r10)
            android.os.Handler r0 = r1.f23501m
            if (r0 == 0) goto L1dc
            int r8 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r8 != 0) goto L1dc
            l4.u r1 = r1.b
            l4.j r1 = (l4.j) r1
            java.lang.ref.WeakReference<l4.j$a> r1 = r1.f23566a
            java.lang.Object r1 = r1.get()
            l4.j$a r1 = (l4.j.a) r1
            if (r1 == 0) goto L1d4
            r1 = 77
            goto L1d5
        L1d4:
            r1 = 0
        L1d5:
            r0.sendEmptyMessage(r1)
            r1 = r2
            r2 = r6
            goto L50d
        L1dc:
            java.util.List<j3.b$a> r0 = r1.f23469W
            java.lang.String r8 = j3.C2791b.f22936a
            r8 = 0
            java.lang.Object[] r10 = new java.lang.Object[r8]
            java.lang.String r8 = "MP4UtilEx"
            r20 = r2
            java.lang.String r2 = "writeTags E"
            com.android.camera.log.Log.d(r8, r2, r10)
            r2 = r11
            long r10 = java.lang.System.currentTimeMillis()
            if (r0 == 0) goto L203
            boolean r21 = r0.isEmpty()
            if (r21 != 0) goto L203
            boolean r21 = android.text.TextUtils.isEmpty(r7)
            if (r21 != 0) goto L203
            int r21 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r21 != 0) goto L20d
        L203:
            r24 = r2
            r21 = r6
            r25 = r9
            r22 = r12
            r2 = 0
            goto L253
        L20d:
            r21 = r6
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            r22 = r12
            java.lang.String r12 = "mCurrentVideoFilename: "
            java.lang.String r12 = A.N2.g(r12, r7)
            r24 = r2
            r25 = r9
            r2 = 0
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r8, r12, r9)
            boolean r9 = r6.exists()
            if (r9 != 0) goto L234
            java.lang.String r0 = "file is not exists"
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.android.camera.log.Log.e(r8, r0, r6)
            goto L25a
        L234:
            j3.a r2 = new j3.a     // Catch: java.io.IOException -> L23d
            r2.<init>(r0)     // Catch: java.io.IOException -> L23d
            rj.d.a(r6, r2)     // Catch: java.io.IOException -> L23d
            goto L241
        L23d:
            r0 = move-exception
            com.android.camera.log.Log.w(r8, r0)
        L241:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "writeTags X , duration = "
            r0.<init>(r2)
            java.lang.String r0 = A.C0594m2.d(r10, r0)
            r2 = 0
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r8, r0, r6)
            goto L25a
        L253:
            java.lang.String r0 = " video file is illegal"
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.android.camera.log.Log.e(r8, r0, r6)
        L25a:
            r13.remove(r15)
            r13.remove(r14)
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.String r2 = "duration"
            r13.put(r2, r0)
            java.lang.String r0 = "is_pending"
            java.lang.String r2 = "addVideoToMediaStore: insert video cost: "
            java.lang.String r4 = "save path != record path, insert it, result uri = "
            java.lang.String r5 = "insert before, save path == record path, result uri = "
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            r8 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.String r10 = "_size"
            java.lang.String r11 = "datetaken"
            java.lang.String r12 = "failed to add video to media store"
            java.lang.String r14 = "ms"
            java.lang.String r15 = "Current video URI: "
            if (r6 == 0) goto L291
            java.lang.String r0 = "empty videoPath"
            java.lang.Object[] r2 = new java.lang.Object[r8]
            com.android.camera.log.Log.e(r3, r0, r2)
            android.net.Uri r0 = r1.f23493c
            goto L367
        L291:
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            long r26 = r6.length()
            java.lang.Long r6 = java.lang.Long.valueOf(r26)
            r13.put(r10, r6)
            long r26 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = java.lang.Long.valueOf(r26)
            r13.put(r11, r6)
            long r26 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            java.lang.String r6 = "relative_path"
            java.lang.String r8 = "DCIM/Camera/"
            r13.put(r6, r8)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r6.<init>()     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r6.putAll(r13)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            java.lang.String r8 = "_data"
            r6.remove(r8)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r13.put(r0, r9)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.net.Uri r8 = r1.f23493c     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            if (r8 == 0) goto L2fe
            r6.put(r0, r9)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.app.Application r0 = r1.f23492a     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.net.Uri r4 = r1.f23493c     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r8 = 0
            r0.update(r4, r6, r8, r8)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.net.Uri r4 = r1.f23493c     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r0.append(r4)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            com.android.camera.log.Log.d(r3, r0, r6)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            goto L324
        L2ef:
            r0 = move-exception
            r8 = r4
        L2f1:
            r1 = 0
            goto L52e
        L2f4:
            r0 = move-exception
            goto L359
        L2f6:
            r0 = move-exception
            r1 = 0
            r8 = 0
            goto L52e
        L2fb:
            r0 = move-exception
            r4 = 0
            goto L359
        L2fe:
            android.app.Application r0 = r1.f23492a     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.app.Application r5 = r1.f23492a     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r6 = 1
            android.net.Uri r5 = l4.C.i(r5, r7, r6)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            android.net.Uri r5 = r0.insert(r5, r13)     // Catch: java.lang.Throwable -> L2f6 java.lang.Exception -> L2fb
            r1.f23493c = r5     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            r0.append(r5)     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            r4 = 0
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            com.android.camera.log.Log.d(r3, r0, r6)     // Catch: java.lang.Throwable -> L354 java.lang.Exception -> L357
            r4 = r5
        L324:
            android.app.Application r0 = r1.f23492a     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r5 = 0
            r0.notifyChange(r4, r5)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            long r5 = r5 - r26
            r0.append(r5)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r0.append(r14)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            r2 = 0
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            com.android.camera.log.Log.d(r3, r0, r5)     // Catch: java.lang.Throwable -> L2ef java.lang.Exception -> L2f4
            java.lang.String r0 = A.N2.d(r4, r15)
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r3, r0, r5)
        L352:
            r0 = r4
            goto L367
        L354:
            r0 = move-exception
            r8 = r5
            goto L2f1
        L357:
            r0 = move-exception
            r4 = r5
        L359:
            com.android.camera.log.Log.e(r3, r12, r0)     // Catch: java.lang.Throwable -> L52b
            java.lang.String r0 = A.N2.d(r4, r15)
            r2 = 0
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r3, r0, r5)
            goto L352
        L367:
            r1.f23493c = r0
            android.app.Application r0 = r1.f23492a
            android.content.ContentResolver r0 = r0.getContentResolver()
            android.net.Uri r2 = r1.f23493c
            java.lang.String r0 = p4.C3134a.i(r0, r2)
            r2 = r25
            boolean r4 = r2.equals(r0)
            if (r4 != 0) goto L394
            boolean r4 = r0.equals(r7)
            if (r4 != 0) goto L394
            java.lang.String r7 = Xb.t.n(r0, r2)
            java.lang.String r0 = "save video: query update, path -> "
            java.lang.String r0 = A.N2.g(r0, r7)
            r2 = 0
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r3, r0, r4)
            goto L395
        L394:
            r2 = 0
        L395:
            android.net.Uri r0 = r1.f23493c
            if (r0 != 0) goto L42c
            java.lang.String r0 = "insert MediaProvider failed, attempt to find uri by path, "
            java.lang.String r0 = A.N2.g(r0, r7)
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.android.camera.log.Log.w(r3, r0, r4)
            android.app.Application r0 = r1.f23492a
            android.net.Uri r0 = l4.k.a(r0, r7)
            r1.f23493c = r0
            if (r0 == 0) goto L42c
            java.lang.String r0 = "insert MediaProvider failed, need update mContentValues by Uri"
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.android.camera.log.Log.d(r3, r0, r4)
            android.net.Uri r2 = r1.f23493c
            java.lang.String r0 = "updateVideoToMediaStore: insert video cost: "
            java.io.File r4 = new java.io.File
            r4.<init>(r7)
            long r4 = r4.length()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r13.put(r10, r4)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r13.put(r11, r4)
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            android.app.Application r6 = r1.f23492a     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            r8 = 0
            r6.update(r2, r13, r8, r8)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            android.app.Application r6 = r1.f23492a     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            r6.notifyChange(r2, r8)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            long r8 = r8 - r4
            r6.append(r8)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            r6.append(r14)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            com.android.camera.log.Log.d(r3, r0, r5)     // Catch: java.lang.Throwable -> L410 java.lang.Exception -> L413
            java.lang.String r0 = A.N2.d(r2, r15)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.android.camera.log.Log.d(r3, r0, r2)
            r4 = 0
            goto L42c
        L410:
            r0 = move-exception
            r4 = 0
            goto L422
        L413:
            r0 = move-exception
            com.android.camera.log.Log.e(r3, r12, r0)     // Catch: java.lang.Throwable -> L410
            java.lang.String r0 = A.N2.d(r2, r15)
            r4 = 0
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.android.camera.log.Log.d(r3, r0, r2)
            goto L42c
        L422:
            java.lang.String r1 = A.N2.d(r2, r15)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.android.camera.log.Log.d(r3, r1, r2)
            throw r0
        L42c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "save video: media has been stored, Uri: "
            r0.<init>(r2)
            android.net.Uri r2 = r1.f23493c
            r0.append(r2)
            java.lang.String r2 = ", has thumbnail: "
            r0.append(r2)
            r2 = r24
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.android.camera.log.LogK.i(r3, r0)
            android.net.Uri r0 = r1.f23493c
            if (r0 == 0) goto L503
            boolean r0 = l4.C.u(r7)
            java.lang.String r4 = l4.C.f23450a
            java.lang.String r5 = l4.C.e
            boolean r4 = r4.equals(r5)
            if (r0 == 0) goto L467
            if (r4 == 0) goto L467
            java.lang.String r0 = "save video: sd card was ejected"
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.android.camera.log.Log.w(r3, r0, r5)
            goto L503
        L467:
            r4 = 0
            boolean r0 = r1.f23473y
            if (r0 != 0) goto L4b1
            r2 = r22[r4]
            if (r2 == 0) goto L4b1
            android.net.Uri r5 = r1.f23493c
            A.W3 r2 = A.W3.c(r5, r2, r4, r4)
            java.lang.Long r4 = r13.getAsLong(r11)
            if (r4 != 0) goto L47f
        L47c:
            r4 = r17
            goto L484
        L47f:
            long r17 = r4.longValue()
            goto L47c
        L484:
            r2.p(r4)
            r4 = 1
            r2.f191h = r4
            l4.u r5 = r1.b
            l4.j r5 = (l4.j) r5
            r5.u(r2, r4)
            java.util.List<j3.b$a> r2 = r1.f23469W
            java.lang.Object[] r2 = r2.toArray()
            java.util.stream.Stream r2 = java.util.Arrays.stream(r2)
            M0.c r4 = new M0.c
            r5 = 4
            r4.<init>(r5)
            r2.anyMatch(r4)
            n4.f r2 = new n4.f
            r2.<init>()
            l4.u r4 = r1.b
            l4.j r4 = (l4.j) r4
            r4.n(r2)
            goto L4b8
        L4b1:
            l4.u r2 = r1.b
            l4.j r2 = (l4.j) r2
            r2.t()
        L4b8:
            if (r0 == 0) goto L4cc
            l4.u r0 = r1.b
            l4.j r0 = (l4.j) r0
            java.lang.ref.WeakReference<l4.j$a> r0 = r0.f23566a
            java.lang.Object r0 = r0.get()
            l4.j$a r0 = (l4.j.a) r0
            if (r0 == 0) goto L4cc
            r2 = 1
            r0.b(r2)
        L4cc:
            java.lang.String r0 = "title"
            java.lang.String r17 = r13.getAsString(r0)
            l4.u r0 = r1.b
            android.net.Uri r2 = r1.f23493c
            r14 = r0
            l4.j r14 = (l4.j) r14
            r18 = 0
            r15 = 1
            r19 = 0
            r16 = r2
            r14.o(r15, r16, r17, r18, r19)
            android.app.Application r0 = r1.f23492a
            android.location.Location r2 = r1.f23502n
            int r1 = r1.f23468V
            r28 = -1
            r36 = 0
            r26 = -1
            r35 = 0
            r30 = 0
            r25 = r1
            r32 = r0
            r33 = r2
            r34 = r7
            l4.C.y(r25, r26, r28, r30, r32, r33, r34, r35, r36)
        L4fe:
            r1 = r20
            r2 = r21
            goto L50d
        L503:
            if (r2 == 0) goto L4fe
            l4.u r0 = r1.b
            l4.j r0 = (l4.j) r0
            r0.t()
            goto L4fe
        L50d:
            r1.c(r2)
            L3.a r0 = L3.a.f4644A0
            L3.a[] r0 = new L3.a[]{r0}
            r1.p(r0)
            P9.c r0 = P9.c.b()
            r1 = r23
            r0.i(r1)
            java.lang.String r0 = "save video: end"
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.android.camera.log.Log.d(r3, r0, r1)
            return
        L52b:
            r0 = move-exception
            r1 = 0
            r8 = r4
        L52e:
            java.lang.String r2 = A.N2.d(r8, r15)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.android.camera.log.Log.d(r3, r2, r1)
            throw r0
        L538:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()
            java.lang.String r4 = "Path is empty"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L55c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "mVideoPath is null -> mUri = "
            r0.<init>(r2)
            android.net.Uri r1 = r1.f23493c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.android.camera.log.Log.e(r3, r0, r1)
            return
        L55c:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.E.d():void");
    }

    @Override // l4.t
    public final int getSize() {
        return 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d();
        Log.d("VideoSaveRequest", "onFinish: runnable process finished", new Object[0]);
        ((j) this.b).q(0);
    }
}
