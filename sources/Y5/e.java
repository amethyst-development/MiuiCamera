package Y5;

import android.media.ImageReader;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.protocol.IImageReaderParameterSets;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10252a = -1;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10253c = true;
    public boolean d;
    public ImageReader e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IImageReaderParameterSets f10254f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f10252a == eVar.f10252a && this.b == eVar.b && this.f10254f.equals(eVar.f10254f);
    }

    @JacocoForceIgnore
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f10252a), Integer.valueOf(this.b), this.f10254f);
    }
}
