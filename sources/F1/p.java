package F1;

import A.W;
import Eg.J;
import af.InterfaceC1188e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.log.Log;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1448e(c = "com.android.camera.features.mode.polaroid.ImagePrinterManger$onUriChange$1$1$1", f = "ImagePrinterManger.kt", l = {}, m = "invokeSuspend")
public final class p extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f2610a;
    public final /* synthetic */ Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f2611c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, Uri uri, A a10, InterfaceC1188e<? super p> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f2610a = context;
        this.b = uri;
        this.f2611c = a10;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new p(this.f2610a, this.b, this.f2611c, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((p) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap bitmapDecodeFileDescriptor;
        FragmentPolaroidReview fragmentPolaroidReview;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        We.l.b(obj);
        String str = s.f2630a;
        Uri uri = this.b;
        kotlin.jvm.internal.l.f(uri, "uri");
        Context context = this.f2610a;
        Bitmap bitmap = null;
        if (context != null) {
            try {
                parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = Integer.highestOneBit((int) Math.ceil(((double) Math.min(options.outWidth, options.outHeight)) / ((double) s.b.getWidth())));
                        bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    bitmapDecodeFileDescriptor = null;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                We.s sVar = We.s.f9920a;
                try {
                    J.b(parcelFileDescriptorOpenFileDescriptor, null);
                    bitmap = bitmapDecodeFileDescriptor;
                } catch (Exception e2) {
                    e = e2;
                    bitmap = bitmapDecodeFileDescriptor;
                    Log.e("InstantPhotoUtil", W.d(e, "getBitmapFromUri e: "), new Object[0]);
                }
            } catch (Throwable th3) {
                bitmap = bitmapDecodeFileDescriptor;
                th = th3;
                throw th;
            }
        }
        if (bitmap != null) {
            Log.d("ImagePrinterManger", "onUriChange: cacheTargetBitmap", new Object[0]);
            if (this.f2611c.f2540h.f2641c == null && (fragmentPolaroidReview = ImagePrinterManger.f13161k) != null) {
                fragmentPolaroidReview.ud();
            }
        }
        return We.s.f9920a;
    }
}
