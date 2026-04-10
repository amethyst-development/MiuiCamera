package K2;

import A.C0574i2;
import A.C0644w3;
import E2.q;
import V3.InterfaceC1065d0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.work.WorkRequest;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentIconCrop;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmIconCropView;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.StartExtraTopBarSecondPartLayout;
import com.miui.support.cardview.CardView;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import miuix.appcompat.app.AlertController;
import tc.C3381d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4211a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4211a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = 1;
        int i11 = 0;
        int i12 = 2;
        Object obj = this.b;
        switch (this.f4211a) {
            case 0:
                WmFragmentIconCrop wmFragmentIconCrop = (WmFragmentIconCrop) obj;
                Log.d("WmFragmentIconCrop", C0644w3.i("onClick ", wmFragmentIconCrop.f15179h), new Object[0]);
                int i13 = wmFragmentIconCrop.f15179h;
                if (i13 == 0) {
                    wmFragmentIconCrop.f15179h = 1;
                    CardView cardView = wmFragmentIconCrop.f15181j;
                    if (cardView != null) {
                        cardView.setVisibility(0);
                    }
                    View view2 = wmFragmentIconCrop.f15182k;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    WmIconCropView wmIconCropView = wmFragmentIconCrop.f15177f;
                    final Bitmap bitmap = wmIconCropView != null ? wmIconCropView.getCropRectImage() : null;
                    if (bitmap == null) {
                        Log.d("WmFragmentIconCrop", "cropBitmap is null", new Object[0]);
                        wmFragmentIconCrop.f15179h = 0;
                        CardView cardView2 = wmFragmentIconCrop.f15181j;
                        if (cardView2 != null) {
                            cardView2.setVisibility(8);
                        }
                        View view3 = wmFragmentIconCrop.f15182k;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                    } else {
                        kotlin.jvm.internal.l.c(wmFragmentIconCrop.f15177f);
                        try {
                            int width = bitmap.getWidth();
                            Paint paint = new Paint();
                            paint.setAntiAlias(true);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas.drawCircle(width / 2, width / 2, width / 2, paint);
                            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            bitmap = bitmapCreateBitmap;
                        } catch (Exception unused) {
                        }
                        kotlin.jvm.internal.l.f(bitmap, "bitmap");
                        Handler handler = new Handler(Looper.getMainLooper());
                        wmFragmentIconCrop.f15183l = handler;
                        Be.d dVar = new Be.d(i12, wmFragmentIconCrop, bitmap);
                        wmFragmentIconCrop.f15184m = dVar;
                        handler.postDelayed(dVar, WorkRequest.MIN_BACKOFF_MILLIS);
                        wmFragmentIconCrop.f15180i = Observable.fromCallable(new Callable() { // from class: K2.b
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return C3381d.a(Global.getContext(), bitmap);
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C0574i2(new c(i11, wmFragmentIconCrop, bitmap), i12), new q(new d(i11, wmFragmentIconCrop, bitmap), i10));
                    }
                } else {
                    Log.d("WmFragmentIconCrop", C0644w3.i("Image handler processing ", i13), new Object[0]);
                }
                break;
            case 1:
                int i14 = SignatureByHandActivity.f15266p;
                SignatureByHandActivity signatureByHandActivity = (SignatureByHandActivity) obj;
                signatureByHandActivity.Ki();
                signatureByHandActivity.finish();
                break;
            case 2:
                int i15 = WatermarkEditActivity.f18505n;
                ((WatermarkEditActivity) obj).ri();
                break;
            case 3:
                StartExtraTopBarSecondPartLayout.lambda$updateData$1((r2.g) obj, view);
                break;
            case 4:
                ((com.xiaomi.microfilm.milive.mode.a) obj).getClass();
                T4.a.b("mi_live_click_speed");
                InterfaceC1065d0.impl().ifPresent(new C1527n(15));
                break;
            case 5:
                ((com.xiaomi.mimoji.common.module.a) obj).getClass();
                Yc.b bVarA = Yc.b.a();
                if (bVarA != null) {
                    bVarA.Ic();
                }
                break;
            default:
                AlertController alertController = (AlertController) obj;
                if (alertController.f24527m0 && alertController.f24529n0) {
                    alertController.d.cancel();
                    break;
                }
                break;
        }
    }
}
