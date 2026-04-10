package Ja;

import A.N2;
import Eg.C0833f;
import F1.r;
import We.s;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.log.Log;
import com.hannto.avocado.lib.SendFileListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.camera.image_printer.hannto.bean.FileSendResultBean;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements SendFileListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4067a;

    public c(d dVar) {
        this.f4067a = dVar;
    }

    @Override // com.hannto.avocado.lib.SendFileListener
    public final void onCreated(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        d dVar = this.f4067a;
        if (!z4) {
            ImagePrinterManger imagePrinterManger = dVar.b;
            if (imagePrinterManger != null) {
                imagePrinterManger.i("createJob onCreated error" + (hanntoError != null ? hanntoError.getMessage() : null));
            }
            Log.e("HanntoPrinterController", N2.g("createJob onCreated error", hanntoError != null ? hanntoError.getMessage() : null), new Object[0]);
            return;
        }
        try {
            FileSendResultBean fileSendResultBeanObjectFromData = FileSendResultBean.objectFromData(String.valueOf(jSONObject));
            if (fileSendResultBeanObjectFromData.getResult() != null) {
                if (dVar.b != null) {
                    Integer jobId = fileSendResultBeanObjectFromData.getResult().getJobId();
                    l.e(jobId, "getJobId(...)");
                    ImagePrinterManger.e().d.f2644h = jobId.intValue();
                    G4.a.c(228, "instant_print", "none");
                    s sVar = s.f9920a;
                }
            } else if (fileSendResultBeanObjectFromData.getError() == null) {
                Log.w("HanntoPrinterController", "createJob onCreated: can't handle, response: " + jSONObject, new Object[0]);
                s sVar2 = s.f9920a;
            } else if (dVar.b != null) {
                Integer code = fileSendResultBeanObjectFromData.getError().getCode();
                l.e(code, "getCode(...)");
                ImagePrinterManger.f("code: " + code.intValue() + ", msg: " + fileSendResultBeanObjectFromData.getError().getMessage());
                s sVar3 = s.f9920a;
            }
        } catch (JSONException e) {
            Log.w("HanntoPrinterController", "createJob JSONException: " + e, new Object[0]);
            s sVar4 = s.f9920a;
        }
    }

    @Override // com.hannto.avocado.lib.SendFileListener
    public final void onFinished(boolean z4, HanntoError hanntoError) {
        d dVar = this.f4067a;
        if (!z4) {
            ImagePrinterManger imagePrinterManger = dVar.b;
            if (imagePrinterManger != null) {
                imagePrinterManger.i("create job finish error" + (hanntoError != null ? hanntoError.getMessage() : null));
            }
            Log.e("HanntoPrinterController", N2.g("create job finish error", hanntoError != null ? hanntoError.getMessage() : null), new Object[0]);
            return;
        }
        if (dVar.b != null && ImagePrinterManger.e().d.f2644h > 0) {
            ImagePrinterManger.f13154a.getClass();
            if (!ImagePrinterManger.b) {
                ImagePrinterManger.b = true;
                C0833f.b(ImagePrinterManger.f13157g, ImagePrinterManger.f13158h, new r(2, null), 2);
            }
        }
        ImagePrinterManger imagePrinterManger2 = dVar.b;
        if (imagePrinterManger2 != null) {
            imagePrinterManger2.i("create job finish");
        }
    }

    @Override // com.hannto.avocado.lib.SendFileListener
    public final void onProgressChange(boolean z4, int i10, HanntoError hanntoError) {
        ImagePrinterManger imagePrinterManger = this.f4067a.b;
        if (imagePrinterManger != null) {
            imagePrinterManger.i("createJob: progress: " + i10 + ", error: " + hanntoError);
        }
    }
}
