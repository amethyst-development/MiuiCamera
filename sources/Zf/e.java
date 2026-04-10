package Zf;

import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Xf.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f10611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f10612h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10613f;

    static {
        e eVar = new e(false, new int[]{1, 8, 0});
        f10611g = eVar;
        int i10 = eVar.f10173c;
        int i11 = eVar.b;
        f10612h = (i11 == 1 && i10 == 9) ? new e(false, new int[]{2, 0, 0}) : new e(false, new int[]{i11, i10 + 1, 0});
        new e(false, new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z4, int[] versionArray) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        l.f(versionArray, "versionArray");
        this.f10613f = z4;
    }

    public final boolean b(e metadataVersionFromLanguageVersion) {
        l.f(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        e eVar = f10611g;
        int i10 = this.b;
        int i11 = this.f10173c;
        if (i10 == 2 && i11 == 0 && eVar.b == 1 && eVar.f10173c == 8) {
            return true;
        }
        if (!this.f10613f) {
            eVar = f10612h;
        }
        eVar.getClass();
        int i12 = metadataVersionFromLanguageVersion.b;
        int i13 = eVar.b;
        if (i13 > i12 || (i13 >= i12 && eVar.f10173c > metadataVersionFromLanguageVersion.f10173c)) {
            metadataVersionFromLanguageVersion = eVar;
        }
        boolean z4 = false;
        if ((i10 == 1 && i11 == 0) || i10 == 0) {
            return false;
        }
        int i14 = metadataVersionFromLanguageVersion.b;
        if (i10 > i14 || (i10 >= i14 && i11 > metadataVersionFromLanguageVersion.f10173c)) {
            z4 = true;
        }
        return !z4;
    }
}
