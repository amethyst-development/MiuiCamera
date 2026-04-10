package S0;

import A.C0644w3;
import Eg.C0833f;
import Eg.G;
import Eg.X;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.view.MutableLiveData;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import ie.C2772a;
import java.io.File;
import java.io.IOException;
import le.EnumC2904a;
import te.AbstractC3383a;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8352a;

    public class a extends AbstractC3383a {
        public final /* synthetic */ com.android.camera.data.data.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData f8353c;
        public final /* synthetic */ com.android.camera.data.data.d d;

        public a(com.android.camera.data.data.b bVar, MutableLiveData mutableLiveData, com.android.camera.data.data.d dVar) {
            this.b = bVar;
            this.f8353c = mutableLiveData;
            this.d = dVar;
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void a(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload retry: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void b(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload connected: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void c(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload taskStart: " + c2772a.f22752p.f27257a, new Object[0]);
            this.b.f12782a = 19;
            this.f8353c.setValue(this.d);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void d(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
            Log.d("CloudResDownload", "okDownload taskEnd: " + c2772a.f22752p.f27257a + ", endCause=" + enumC2904a, new Object[0]);
            int iOrdinal = enumC2904a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                    this.b.f12782a = 21;
                    this.f8353c.setValue(this.d);
                    StringBuilder sb2 = new StringBuilder("okDownload error:");
                    sb2.append(iOException == null ? enumC2904a.toString() : iOException.getMessage());
                    Log.e("CloudResDownload", sb2.toString(), new Object[0]);
                    return;
                }
                return;
            }
            int i10 = Integer.parseInt(this.d.f12804p);
            We.n nVar = r.f8364a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Global.getApplication().getFilesDir().getAbsolutePath() + j.f8352a);
            sb3.append(i10 & 4095);
            String fullFilePath = sb3.toString();
            kotlin.jvm.internal.l.f(fullFilePath, "fullFilePath");
            C0833f.b(G.a(X.f2441a), Lg.b.f5006a, new k(i10, fullFilePath, null), 2);
            this.b.f12782a = 17;
            this.f8353c.setValue(this.d);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void e(@NonNull C2772a c2772a, long j10) {
            Log.d("CloudResDownload", "okDownload progress: " + c2772a.f22752p.f27257a, new Object[0]);
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = File.separator;
        f8352a = C0644w3.l(sb2, str, "filter_resource", str, "filter_table/");
    }

    public static void a(com.android.camera.data.data.d dVar, MutableLiveData<com.android.camera.data.data.d> mutableLiveData) {
        com.android.camera.data.data.b bVar = dVar.f12792a;
        C2772a.C0313a c0313a = new C2772a.C0313a(bVar.f12784f, Global.getApplication().getFilesDir().getAbsolutePath() + f8352a, String.valueOf(Integer.parseInt(dVar.f12804p) & 4095));
        c0313a.f22761h = 150;
        c0313a.f22763j = false;
        c0313a.a().i(new a(bVar, mutableLiveData, dVar));
    }
}
