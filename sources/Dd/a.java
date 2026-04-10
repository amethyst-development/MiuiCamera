package Dd;

import android.content.Context;
import ce.l;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1916a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1916a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1916a) {
            case 0:
                FUPhotoRecordHelper fUPhotoRecordHelper = new FUPhotoRecordHelper();
                fUPhotoRecordHelper.bindListener(((d) this.b).f1927k);
                return fUPhotoRecordHelper;
            case 1:
                FUPhotoRecordHelper fUPhotoRecordHelper2 = new FUPhotoRecordHelper();
                fUPhotoRecordHelper2.bindListener(((l) this.b).f11819x);
                return fUPhotoRecordHelper2;
            case 2:
                return FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore$lambda$1((Context) this.b);
            default:
                return "onSubItemSelected   subKey:" + ((String) this.b);
        }
    }
}
