package Ih;

import android.os.Parcel;
import androidx.annotation.Nullable;
import miuix.theme.token.MaterialDayNightToken;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public f f3820a;

    @Nullable
    public f b;

    public g(@Nullable f fVar) {
        this.f3820a = fVar;
    }

    @Nullable
    public static g a(@Nullable MaterialDayNightToken materialDayNightToken) {
        if (materialDayNightToken == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        try {
            materialDayNightToken.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            g gVar = new g();
            int i10 = parcelObtain.readInt();
            if (i10 < 1) {
                gVar.f3820a = null;
                gVar.b = null;
            } else {
                gVar.f3820a = new f(parcelObtain);
                if (i10 > 1) {
                    gVar.b = new f(parcelObtain);
                } else {
                    gVar.b = null;
                }
            }
            parcelObtain.recycle();
            return gVar;
        } catch (Exception unused) {
            parcelObtain.recycle();
            return null;
        }
    }

    @Nullable
    public final f b(boolean z4) {
        f fVar = this.f3820a;
        f fVar2 = this.b;
        return (fVar2 == null || z4) ? fVar : fVar2;
    }
}
