package K2;

import Eg.C0833f;
import Eg.F;
import Eg.X;
import V1.A;
import We.s;
import af.InterfaceC1188e;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import b3.C1349i;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignaturePreview;
import com.android.camera.log.Log;
import lf.p;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignaturePreview$doPhotoExtraction$1$1", f = "WmFragmentSignaturePreview.kt", l = {95}, m = "invokeSuspend")
public final class k extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4225a;
    public final /* synthetic */ WmFragmentSignaturePreview b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f4226c;

    @InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignaturePreview$doPhotoExtraction$1$1$1", f = "WmFragmentSignaturePreview.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WmFragmentSignaturePreview f4227a;
        public final /* synthetic */ Bitmap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WmFragmentSignaturePreview wmFragmentSignaturePreview, Bitmap bitmap, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f4227a = wmFragmentSignaturePreview;
            this.b = bitmap;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.f4227a, this.b, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            We.l.b(obj);
            WmFragmentSignaturePreview wmFragmentSignaturePreview = this.f4227a;
            boolean z4 = wmFragmentSignaturePreview.f15200j;
            Bitmap bitmap = this.b;
            if (z4) {
                ImageView imageView = wmFragmentSignaturePreview.f15198h;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
            } else {
                ImageView imageView2 = wmFragmentSignaturePreview.f15198h;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(C1349i.a(bitmap, ViewCompat.MEASURED_STATE_MASK, false));
                }
            }
            wmFragmentSignaturePreview.f15199i = bitmap;
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WmFragmentSignaturePreview wmFragmentSignaturePreview, Uri uri, InterfaceC1188e<? super k> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = wmFragmentSignaturePreview;
        this.f4226c = uri;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new k(this.b, this.f4226c, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((k) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01a2  */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i15 = this.f4225a;
        if (i15 == 0) {
            We.l.b(obj);
            WmFragmentSignaturePreview wmFragmentSignaturePreview = this.b;
            ContentResolver contentResolver = wmFragmentSignaturePreview.requireContext().getContentResolver();
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(contentResolver != null ? contentResolver.openInputStream(this.f4226c) : null);
            String str = "WmFragmentSignaturePreview";
            Log.i("WmFragmentSignaturePreview", "bitmap size：" + (bitmapDecodeStream != null ? new Integer(bitmapDecodeStream.getWidth()) : null) + "×" + (bitmapDecodeStream != null ? new Integer(bitmapDecodeStream.getHeight()) : null), new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            kotlin.jvm.internal.l.c(bitmapDecodeStream);
            int width = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            int i16 = width * height;
            int[] iArr = new int[i16];
            bitmapDecodeStream.getPixels(iArr, 0, width, 0, 0, width, height);
            int[] iArr2 = new int[i16];
            int i17 = 0;
            while (i17 < i16) {
                int i18 = iArr[i17];
                int i19 = (i18 >> 24) & 255;
                int i20 = (i18 >> 16) & 255;
                int i21 = (i18 >> 8) & 255;
                int i22 = i18 & 255;
                if (i19 != 255) {
                    float f10 = i19 / 255.0f;
                    float f11 = (1 - f10) * 255;
                    i20 = (int) ((i20 * f10) + f11);
                    i21 = (int) ((i21 * f10) + f11);
                    i22 = (int) ((i22 * f10) + f11);
                }
                iArr2[i17] = (int) ((((double) i22) * 0.114d) + (((double) i21) * 0.587d) + (((double) i20) * 0.299d));
                i17++;
                str = str;
            }
            String str2 = str;
            int[] iArr3 = new int[256];
            for (int i23 = 0; i23 < i16; i23++) {
                int i24 = iArr2[i23];
                iArr3[i24] = iArr3[i24] + 1;
            }
            float f12 = 0.0f;
            for (int i25 = 0; i25 < 256; i25++) {
                f12 += iArr3[i25] * i25;
            }
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            float f13 = 0.0f;
            float f14 = 0.0f;
            for (int i29 = 256; i26 < i29; i29 = 256) {
                i27 += iArr3[i26];
                int i30 = i16 - i27;
                if (i27 != 0 && i30 != 0) {
                    f13 += i26 * r21;
                    float f15 = i27;
                    float f16 = i30;
                    float f17 = (f13 / f15) - ((f12 - f13) / f16);
                    float f18 = f15 * f16 * f17 * f17;
                    if (f18 > f14) {
                        f14 = f18;
                        i28 = i26;
                    }
                }
                i26++;
            }
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            for (int i35 = 0; i35 < i16; i35++) {
                int i36 = iArr2[i35];
                if (i36 <= i28) {
                    i32 += i36;
                    i31++;
                } else {
                    i33 += i36;
                    i34++;
                }
            }
            boolean z4 = (i31 > 0 ? ((float) i32) / ((float) i31) : 0.0f) > (i34 > 0 ? ((float) i33) / ((float) i34) : 0.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.l.e(bitmapCreateBitmap, "createBitmap(...)");
            int height2 = bitmapDecodeStream.getHeight() * bitmapDecodeStream.getWidth();
            int[] iArr4 = new int[height2];
            bitmapDecodeStream.getPixels(iArr4, 0, bitmapDecodeStream.getWidth(), 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
            int[] iArr5 = new int[height2];
            int i37 = 0;
            while (true) {
                i10 = -1;
                if (i37 >= height2) {
                    break;
                }
                if (((iArr4[i37] >> 24) & 255) == 0) {
                    i10 = 0;
                } else {
                    int i38 = iArr2[i37];
                    if (z4) {
                        if (i38 <= i28) {
                        }
                    } else if (i38 > i28) {
                    }
                }
                iArr5[i37] = i10;
                i37++;
            }
            int width2 = bitmapDecodeStream.getWidth();
            int height3 = bitmapDecodeStream.getHeight() - 1;
            int i39 = 1;
            while (i39 < height3) {
                int i40 = width2 - 1;
                int i41 = 1;
                while (i41 < i40) {
                    int i42 = (i39 * width2) + i41;
                    if (iArr5[i42] == i10) {
                        int i43 = i10;
                        int i44 = 0;
                        while (true) {
                            if (i43 >= 2) {
                                break;
                            }
                            for (int i45 = 2; i10 < i45; i45 = 2) {
                                int i46 = width2;
                                if (iArr5[j.c(i43, width2, i42, i10)] == -1) {
                                    i14 = 1;
                                    i44++;
                                } else {
                                    i14 = 1;
                                }
                                i10 += i14;
                                width2 = i46;
                            }
                            i43++;
                            i10 = -1;
                            width2 = width2;
                        }
                        i11 = width2;
                        i12 = i10;
                        i13 = 1;
                        if (i44 < 3) {
                            iArr5[i42] = 0;
                        }
                    } else {
                        i11 = width2;
                        i12 = i10;
                        i13 = 1;
                    }
                    i41 += i13;
                    i10 = i12;
                    width2 = i11;
                }
                i39++;
                width2 = width2;
            }
            bitmapCreateBitmap.setPixels(iArr5, 0, bitmapDecodeStream.getWidth(), 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
            Log.i(str2, A.d(System.currentTimeMillis() - jCurrentTimeMillis, "signature extraction algorithm cost：", " ms"), new Object[0]);
            Lg.c cVar = X.f2441a;
            Fg.g gVar = Jg.p.f4119a;
            a aVar = new a(wmFragmentSignaturePreview, bitmapCreateBitmap, null);
            this.f4225a = 1;
            if (C0833f.e(aVar, gVar, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return s.f9920a;
    }
}
