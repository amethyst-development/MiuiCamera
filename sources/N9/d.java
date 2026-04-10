package N9;

import com.android.camera.features.mode.idcard.IdCardModule;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5704a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5705c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(int i10, Object[] objArr) {
        this.b = i10;
        this.f5705c = objArr;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.idcard.IdCardModule.Ji(com.android.camera.features.mode.idcard.IdCardModule, int):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5704a) {
            case 0:
                f.j(this.b, (Object[]) this.f5705c);
                break;
            default:
                ((IdCardModule) this.f5705c).lambda$callGalleryIDCardPage$8(this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ d(IdCardModule idCardModule, int i10) {
        this.f5705c = idCardModule;
        this.b = i10;
    }
}
