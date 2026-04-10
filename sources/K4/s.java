package K4;

import A.N2;
import P9.B;
import Qa.a;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.google.gson.Gson;
import java.util.Objects;
import lf.InterfaceC2906a;
import okhttp3.OkHttpClient;
import vj.v;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4245a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f4245a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4245a) {
            case 0:
                return ((q) this.b).invoke("pref_camera_handle_zoom");
            case 1:
                v.b bVar = new v.b();
                Qa.a aVar = (Qa.a) this.b;
                OkHttpClient okHttpClient = (OkHttpClient) aVar.f8035a.getValue();
                Objects.requireNonNull(okHttpClient, "client == null");
                bVar.b = okHttpClient;
                bVar.a(B.g(-1898253120, "\uf4a8\uf4b4\uf4b4\uf4b0\uf4b3\uf4fa\uf4ef\uf4ef\uf4a1\uf4b0\uf4a9\uf4ee\uf4ad\uf4a1\uf4b0\uf4ee\uf4a2\uf4a1\uf4a9\uf4a4\uf4b5\uf4ee\uf4a3\uf4af\uf4ad"));
                bVar.b = new a.C0092a(aVar);
                bVar.d.add(new xj.a(new Gson()));
                return bVar.b();
            case 2:
                return N2.g("updatePreviewSceneCamera  minor:", ((zd.d) this.b).f30765a);
            default:
                return Boolean.valueOf(FragmentTopEditor.initConfirmBar$lambda$19$lambda$9((FragmentTopEditor) this.b));
        }
    }
}
