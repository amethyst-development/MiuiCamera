package com.android.camera.litegallery;

import A.C0593m1;
import A.O;
import A3.C0;
import O5.e;
import V3.R0;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Size;
import android.widget.ImageView;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.FutureTarget;
import com.faceunity.toolbox.media.FUMediaConstants;
import io.reactivex.FlowableEmitter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import m3.r;
import n3.C2996a;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15543a = "LGal_".concat("GalleryUtils");

    static {
        Uri.parse("content://media/external_primary/images/media/camera_fake_item");
        new Size(540, 720);
        new Size(720, 540);
    }

    public static CompletableFuture a(a aVar) {
        try {
            return b(aVar);
        } catch (RejectedExecutionException e) {
            Log.w(f15543a, "getLoadCompletableFuture e: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static CompletableFuture b(final a aVar) {
        ExecutorService executorService = GalleryContainerManager.d().f15494k;
        String str = f15543a;
        if (executorService == null || executorService.isShutdown()) {
            Log.w(str, "getLoadCompletableFuture executor == null || executor.isShutdown()", new Object[0]);
            return null;
        }
        if (aVar.f15541h != null) {
            Log.d(str, "getLoadCompletableFuture already have future", new Object[0]);
            return aVar.f15541h;
        }
        Log.d(str, "getLoadCompletableFuture: " + aVar.f15538c, new Object[0]);
        CompletableFuture completableFutureExceptionally = CompletableFuture.supplyAsync(new Supplier() { // from class: m3.q
            @Override // java.util.function.Supplier
            public final Object get() {
                com.android.camera.litegallery.a aVar2 = aVar;
                boolean zB = aVar2.b();
                String str2 = com.android.camera.litegallery.b.f15543a;
                Bitmap bitmap = null;
                if (!zB) {
                    System.currentTimeMillis();
                    try {
                        throw null;
                    } catch (Exception e) {
                        Log.w(str2, "getFileFromContentUri error: ", e);
                        Xb.t.n(null, FUMediaConstants.VIDEO_FORMAT_MP4);
                        throw null;
                    }
                }
                if (aVar2.e) {
                    C2996a.b(aVar2.f15538c);
                    n nVar = GalleryContainerManager.d().f15498o;
                    if (nVar.f24041f.contains(aVar2)) {
                        Log.d(n.f24038g, "emitValue innerItemPara: " + GalleryContainerManager.d().c(aVar2) + " already in mPendingItems", new Object[0]);
                    } else {
                        FlowableEmitter<com.android.camera.litegallery.a> flowableEmitter = nVar.f24039a;
                        if (flowableEmitter != null) {
                            flowableEmitter.onNext(aVar2);
                        }
                    }
                } else {
                    Bitmap bitmapF = com.android.camera.litegallery.b.f(aVar2.f15538c, aVar2.f15539f);
                    if (aVar2.b == 2) {
                        Uri uri = aVar2.f15538c;
                        String str3 = g.f24032a;
                        kotlin.jvm.internal.l.f(null, "context");
                        kotlin.jvm.internal.l.f(uri, "uri");
                        try {
                            throw null;
                        } catch (Throwable th2) {
                            Throwable thA = We.k.a(We.l.a(th2));
                            if (thA == null) {
                                throw new We.c();
                            }
                            Log.w(str3, "exception: " + thA, new Object[0]);
                        }
                    }
                    bitmap = bitmapF;
                }
                if (bitmap != null) {
                    aVar2.h(bitmap);
                }
                StringBuilder sb2 = new StringBuilder("getLoadCompletableFuture result: ");
                sb2.append(bitmap == null ? bitmap : Integer.valueOf(bitmap.getByteCount()));
                sb2.append(", positionInList: ");
                sb2.append(GalleryContainerManager.d().c(aVar2));
                Log.d(str2, sb2.toString(), new Object[0]);
                return bitmap;
            }
        }, executorService).exceptionally((Function) new C0593m1(22));
        aVar.e(completableFutureExceptionally);
        return completableFutureExceptionally;
    }

    public static String c(String str) {
        return "LGal_".concat(str);
    }

    public static boolean d() {
        boolean zBooleanValue = ((Boolean) R0.impl().map(new C0(25)).orElse(Boolean.FALSE)).booleanValue();
        Log.d(f15543a, O.b("ingoreTumbClick isDoingAction : ", zBooleanValue), new Object[0]);
        return zBooleanValue;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static boolean e(Context context, Uri uri) {
        if (context != null && uri != null) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"is_pending"}, null, null, null);
                while (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        if (cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("is_pending")) == 1) {
                            cursorQuery.close();
                            return true;
                        }
                    } finally {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                Log.w(f15543a, "isPending error: ", e);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0087 A[PHI: r6 r9
      0x0087: PHI (r6v2 com.bumptech.glide.request.FutureTarget<android.graphics.Bitmap>) = 
      (r6v1 com.bumptech.glide.request.FutureTarget<android.graphics.Bitmap>)
      (r6v3 com.bumptech.glide.request.FutureTarget<android.graphics.Bitmap>)
     binds: [B:19:0x008b, B:17:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r9v3 android.graphics.Bitmap) = (r9v2 android.graphics.Bitmap), (r9v4 android.graphics.Bitmap) binds: [B:19:0x008b, B:17:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap f(Uri uri, Size size) {
        Bitmap bitmap;
        String str = r.f24046a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FutureTarget<Bitmap> futureTarget = null;
        try {
            FutureTarget<Bitmap> futureTargetSubmit = Glide.with((Context) null).asBitmap().load(uri).apply((BaseRequestOptions<?>) r.b.override(size.getWidth(), size.getHeight())).thumbnail(0.75f).submit();
            try {
                bitmap = futureTargetSubmit.get();
                try {
                    Log.d(str, "readBitmapFormUri cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", size: " + size + ", sizeMultiplier: 0.75", new Object[0]);
                    futureTargetSubmit.cancel(true);
                } catch (InterruptedException | ExecutionException e) {
                    e = e;
                    futureTarget = futureTargetSubmit;
                    try {
                        Log.d(str, "readBitmapFormUri e: " + e.getMessage(), new Object[0]);
                        if (futureTarget != null) {
                        }
                    } catch (Throwable unused) {
                        if (futureTarget != null) {
                            futureTarget.cancel(true);
                        }
                    }
                } catch (Throwable unused2) {
                    futureTarget = futureTargetSubmit;
                    if (futureTarget != null) {
                    }
                }
            } catch (InterruptedException | ExecutionException e2) {
                e = e2;
                bitmap = null;
            } catch (Throwable unused3) {
                bitmap = null;
            }
        } catch (InterruptedException | ExecutionException e4) {
            e = e4;
            bitmap = null;
        } catch (Throwable unused4) {
            bitmap = null;
        }
        return bitmap;
    }

    public static void g(a aVar, ImageView imageView) {
        String str = f15543a;
        Log.d(str, "showBitmap positionInList: " + GalleryContainerManager.d().c(aVar), new Object[0]);
        Bitmap bitmapA = aVar.a();
        if (aVar.c() && bitmapA == null) {
            aVar.g(true);
        } else if (aVar.f15542i != null) {
            imageView.setImageBitmap(bitmapA);
        }
        CompletableFuture completableFuture = aVar.f15541h;
        if (completableFuture != null) {
            completableFuture.thenAccept((Consumer) new e(3, aVar, imageView));
        } else {
            Log.d(str, "showBitmap future == null", new Object[0]);
        }
    }
}
