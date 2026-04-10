package n9;

import A.W;
import A3.H2;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import hf.C2712j;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.json.JSONObject;

/* JADX INFO: renamed from: n9.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3009B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f26684a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f26685c;
    public final a d;
    public final ArrayList b = new ArrayList();
    public final We.n e = Ag.a.w(new b());

    /* JADX INFO: renamed from: n9.B$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26686a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double f26687c;
        public final String d;

        public a(String str, String str2, String str3, double d) {
            this.f26686a = str;
            this.b = str2;
            this.f26687c = d;
            this.d = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.a(this.f26686a, aVar.f26686a) && kotlin.jvm.internal.l.a(this.b, aVar.b) && Double.compare(this.f26687c, aVar.f26687c) == 0 && kotlin.jvm.internal.l.a(this.d, aVar.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + ((Double.hashCode(this.f26687c) + H2.b(this.f26686a.hashCode() * 31, 31, this.b)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Meta(name=");
            sb2.append(this.f26686a);
            sb2.append(", preview=");
            sb2.append(this.b);
            sb2.append(", priority=");
            sb2.append(this.f26687c);
            sb2.append(", groupType=");
            return W.h(sb2, this.d, ")");
        }
    }

    /* JADX INFO: renamed from: n9.B$b */
    public static final class b extends Lambda implements InterfaceC2906a<C3015H> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C3015H invoke() {
            return new C3015H(C3009B.this.f26684a.resolve("i18n.json").toString());
        }
    }

    public C3009B(Path path) throws Exception {
        this.f26684a = path;
        String filePath = path.resolve("config.json").toString();
        Ag.a.l("WatermarkGroup", "init config: " + filePath);
        kotlin.jvm.internal.l.f(filePath, "filePath");
        try {
            JSONObject jSONObject = new JSONObject(C2712j.M(new File(filePath), Cg.a.b)).getJSONObject("meta");
            String name = jSONObject.optString("name");
            String preview = jSONObject.optString("preview");
            double dOptDouble = jSONObject.optDouble("priority", 100.0d);
            String groupType = jSONObject.optString("group_type");
            kotlin.jvm.internal.l.e(name, "name");
            if (name.length() > 0) {
                kotlin.jvm.internal.l.e(preview, "preview");
                if (preview.length() > 0) {
                    kotlin.jvm.internal.l.e(groupType, "groupType");
                    this.d = new a(name, preview, groupType, dOptDouble);
                }
            }
        } catch (FileNotFoundException e) {
            Ag.a.A("file not exist: ".concat(filePath), e);
            throw e;
        } catch (Exception e2) {
            Ag.a.n("JsonLoader", "load fail", e2);
            throw e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap a() {
        String str;
        Bitmap bitmap = this.f26685c;
        if (bitmap != null) {
            kotlin.jvm.internal.l.c(bitmap);
            if (bitmap.isRecycled()) {
                a aVar = this.d;
                this.f26685c = (aVar == null || (str = aVar.b) == null) ? null : BitmapFactory.decodeFile(this.f26684a.resolve(str).toString());
            }
        }
        return this.f26685c;
    }

    public final String b() {
        a aVar = this.d;
        String str = aVar != null ? aVar.f26686a : null;
        Ag.a.l("WatermarkGroup", "localName : " + str);
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("watermark group name is empty");
        }
        return ((C3015H) this.e.getValue()).a(str);
    }
}
