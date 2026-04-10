package R;

import Hg.InterfaceC0883f;
import We.s;
import af.InterfaceC1188e;
import com.android.camera.base.activity.BaseActivity;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes.dex */
public final class e<T> implements InterfaceC0883f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f8110a;

    public e(BaseActivity baseActivity) {
        this.f8110a = baseActivity;
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(Object obj, InterfaceC1188e interfaceC1188e) {
        String str = (String) obj;
        int length = str.length();
        BaseActivity baseActivity = this.f8110a;
        if (length > 0) {
            int i10 = BaseActivity.f12764j;
            ((AlertDialog) baseActivity.f12766g.getValue()).setMessage(str);
            ((AlertDialog) baseActivity.f12766g.getValue()).show();
        } else {
            int i11 = BaseActivity.f12764j;
            ((AlertDialog) baseActivity.f12766g.getValue()).hide();
        }
        return s.f9920a;
    }
}
