package H1;

import A.C0644w3;
import A.P0;
import Eg.J;
import V3.B;
import V3.InterfaceC1065d0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.work.WorkRequest;
import b0.C1302i;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignatureCrop;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmSignatureCropView;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.TipsScreen;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.miui.support.cardview.CardView;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import e0.q;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.FileNotFoundException;
import java.io.InputStream;
import k1.C2826a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3263a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f3263a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws FileNotFoundException {
        switch (this.f3263a) {
            case 0:
                ((h) this.b).getClass();
                if (com.android.camera.data.data.m.f()) {
                    G4.a.f("beauty_lens_entry", 1, "click", "none");
                }
                InterfaceC1065d0.impl().ifPresent(new P0(21));
                return;
            case 1:
                WmFragmentSignatureCrop wmFragmentSignatureCrop = (WmFragmentSignatureCrop) this.b;
                Log.d("WmFragmentSignatureCrop", C0644w3.i("onClick ", wmFragmentSignatureCrop.f15189i), new Object[0]);
                int i10 = wmFragmentSignatureCrop.f15189i;
                if (i10 != 0) {
                    Log.d("WmFragmentSignatureCrop", C0644w3.i("Image handler processing ", i10), new Object[0]);
                    return;
                }
                wmFragmentSignatureCrop.f15189i = 1;
                CardView cardView = wmFragmentSignatureCrop.f15191k;
                if (cardView != null) {
                    cardView.setVisibility(0);
                }
                View view2 = wmFragmentSignatureCrop.f15192l;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                WmSignatureCropView wmSignatureCropView = wmFragmentSignatureCrop.f15187g;
                Uri cropSignatureUri = wmSignatureCropView != null ? wmSignatureCropView.getCropSignatureUri() : null;
                if (cropSignatureUri == null) {
                    Log.d("WmFragmentSignatureCrop", "uri is null", new Object[0]);
                    wmFragmentSignatureCrop.f15189i = 0;
                    CardView cardView2 = wmFragmentSignatureCrop.f15191k;
                    if (cardView2 != null) {
                        cardView2.setVisibility(8);
                    }
                    View view3 = wmFragmentSignatureCrop.f15192l;
                    if (view3 != null) {
                        view3.setVisibility(8);
                        return;
                    }
                    return;
                }
                Context contextRequireContext = wmFragmentSignatureCrop.requireContext();
                kotlin.jvm.internal.l.e(contextRequireContext, "requireContext(...)");
                InputStream inputStreamOpenInputStream = contextRequireContext.getContentResolver().openInputStream(cropSignatureUri);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    J.b(inputStreamOpenInputStream, null);
                    kotlin.jvm.internal.l.c(bitmapDecodeStream);
                    Handler handler = new Handler(Looper.getMainLooper());
                    wmFragmentSignatureCrop.f15193m = handler;
                    Be.f fVar = new Be.f(3, wmFragmentSignatureCrop, cropSignatureUri);
                    wmFragmentSignatureCrop.f15194n = fVar;
                    handler.postDelayed(fVar, WorkRequest.MIN_BACKOFF_MILLIS);
                    wmFragmentSignatureCrop.f15190j = Observable.fromCallable(new K2.e(bitmapDecodeStream, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Fc.g(new K2.f(0, wmFragmentSignatureCrop, cropSignatureUri), 1), new K2.h(new K2.g(0, wmFragmentSignatureCrop, cropSignatureUri), 0));
                    return;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        J.b(inputStreamOpenInputStream, th2);
                        throw th3;
                    }
                }
            case 2:
                ((TipsScreen) this.b).lambda$onResume$0(view);
                return;
            case 3:
                ((FragmentTopAlert) this.b).lambda$getLiveMasterMusicHintLayout$5(view);
                return;
            case 4:
                ((FragmentVVProcess) this.b).f18930o0.setChecked(!r5.isChecked());
                return;
            case 5:
                ((com.xiaomi.mimoji.common.module.e) this.b).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.x5(1);
                    return;
                }
                return;
            case 6:
                ((C2826a) this.b).getClass();
                InterfaceC1065d0.impl().ifPresent(new C1615j(12));
                G4.a.d("M_fastMotion_", "VALUE_FN_speed_duration", Boolean.TRUE);
                return;
            default:
                if (((C1302i) this.b).h() != 0) {
                    return;
                }
                q qVarF = Z.a.f();
                G4.a.f("attr_cinelook", Boolean.valueOf(!com.android.camera.data.data.j.G(qVarF.B(qVarF.f21573r))), null, "panel_menu");
                return;
        }
    }
}
