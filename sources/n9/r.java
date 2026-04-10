package n9;

import A.C0644w3;
import A.P;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final We.n f26727a = Ag.a.w(b.f26730a);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f26728a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f26729c;
        public String d;

        public final String toString() {
            String str = this.f26728a;
            String str2 = this.b;
            return C0644w3.l(P.g("DeviceInfo(deviceName=", str, ", leicaDevice=", str2, ", buildRegion="), this.f26729c, ", deviceTheme=", this.d, ", logo=null, brand=null)");
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f26730a = new b(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Boolean invoke() {
            return Boolean.valueOf(Wb.f.c("camera.cloud.watermark.debug", false));
        }
    }
}
