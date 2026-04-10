package V2;

import We.s;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8954a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.doc.DocModule.showDocumentPreview():void] */
    public /* synthetic */ f(int i10) {
        this.f8954a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f8954a) {
            case 0:
                s sVar = s.f9920a;
                break;
            case 1:
                Log.w("MiviHelperForMiui", "requestCloudData: occurs " + ((Throwable) obj).getLocalizedMessage(), new Object[0]);
                Z0.d.e("{}");
                break;
            default:
                Log.e(DocModule.TAG, "showDocumentPreview: error", (Throwable) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel.a(com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel, com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.MarketTextStyle, java.lang.String, java.lang.String, com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel$a$a):java.lang.Object] */
    public /* synthetic */ f(e eVar) {
        this.f8954a = 0;
    }
}
