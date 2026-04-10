package P9;

import A.C0542c0;
import A.C0594m2;
import A.N;
import A.P;
import V0.b;
import android.media.Image;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import j6.C2797b;
import java.io.File;
import java.util.Locale;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f7706a = new Size(0, 0);

    public final void a(@NonNull o oVar, @NonNull Image image, int i10, boolean z4, k kVar) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        p pVar = oVar.f7788r;
        if (pVar.f7822T == null && pVar.f7823U == null && P0.d.f6479w == pVar.f7848l && P0.d.f6481y == pVar.f7852n && P0.d.f6464V == pVar.f7854o && P0.d.f6465W == pVar.f7855p && P0.d.f6466Y == pVar.f7856q && pVar.f7817O == null && !pVar.a()) {
            return;
        }
        p pVar2 = oVar.f7788r;
        int i11 = pVar2.f7848l;
        int i12 = pVar2.f7850m;
        Size size = pVar2.f7844j;
        if (!this.f7706a.equals(size)) {
            this.f7706a = size;
        }
        Log.d("FilterProcessor", String.format(Locale.ENGLISH, "prepareEffectProcessor: %x %d", Integer.valueOf(i11), Integer.valueOf(i12)), new Object[0]);
        boolean z10 = i10 == 0;
        if (z10) {
            c3593b.getClass();
        }
        boolean z11 = z10 && oVar.f7788r.a();
        p pVar3 = oVar.f7788r;
        b.a aVar = new b.a();
        aVar.f8863a = pVar3.f7817O;
        aVar.b = pVar3.f7852n;
        aVar.f8864c = pVar3.f7848l;
        aVar.d = pVar3.f7850m;
        aVar.e = pVar3.f7854o;
        aVar.f8865f = pVar3.f7857r;
        aVar.f8866g = pVar3.f7855p;
        aVar.f8867h = pVar3.f7858s;
        aVar.f8868i = pVar3.f7856q;
        aVar.f8869j = pVar3.f7859t;
        aVar.f8870k = pVar3.f7827Y;
        V0.b bVar = new V0.b(aVar);
        V0.f fVar = new V0.f();
        fVar.f8886a = pVar3.f7843i0;
        fVar.b = false;
        fVar.f8887c = pVar3.f7809F;
        fVar.d = pVar3.f7832c;
        fVar.e = pVar3.d;
        fVar.f8888f = pVar3.b();
        fVar.f8889g = pVar3.e;
        fVar.f8890h = pVar3.f7836f;
        fVar.f8891i = pVar3.f7818P;
        fVar.f8892j = new E5.c(c3593b.p(), c3593b.q(), C3593b.i1(), C2797b.f23002r.equals("WestCoast-II"));
        fVar.f8893k = null;
        fVar.f8894l = null;
        fVar.f8895m = false;
        fVar.f8896n = pVar3.f7822T;
        fVar.f8897o = pVar3.f7823U;
        fVar.f8898p = pVar3.f7824V;
        fVar.f8899q = pVar3.f7838g;
        fVar.f8900r = pVar3.f7840h;
        fVar.f8901s = oVar.f7798w != null;
        fVar.f8902t = false;
        fVar.f8903u = z11;
        V0.e eVar = new V0.e(fVar, bVar, image.getHardwareBuffer(), z4, pVar3.f7842i, pVar3.f7844j, pVar3.f7861v, pVar3.f7862w, pVar3.f7864y, pVar3.f7819Q, pVar3.f7845j0, pVar3.f7847k0, pVar3.f7849l0);
        eVar.f8882l = pVar2.f7819Q;
        eVar.f8878h = pVar2.f7812I;
        Log.d("FilterProcessor", C0542c0.k(N.j("FilterProcessor", "doFilterSync: outputSize > " + eVar.f8878h, new Object[0], "apply filter (id: "), ") to the captured photo", eVar.f8874a.f8856c), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((V0.h) kVar).b(eVar);
        if (!C3594c.d) {
            Log.d("FilterProcessor", C0594m2.d(jCurrentTimeMillis, new StringBuilder("doFilterSync: process time: ")), new Object[0]);
        }
        V0.f fVar2 = eVar.b;
        if (fVar2.f8893k != null && C2797b.f22991g) {
            String str = oVar.f7786q;
            String strSubstring = str.substring(str.lastIndexOf(File.separator));
            StringBuilder sbG = P.g("dump_water_mark doFilterSync: path = ", str, ", name = ", strSubstring, ", rect = ");
            sbG.append(fVar2.f8894l);
            StringBuilder sbJ = N.j("FilterProcessor", sbG.toString(), new Object[0], "_");
            sbJ.append(fVar2.f8894l);
            sbJ.append(FUMediaConstants.IMAGE_FORMAT_JPG);
            r9.e.m(strSubstring.replace(FUMediaConstants.IMAGE_FORMAT_JPG, sbJ.toString()), fVar2.f8893k);
        }
        if (r9.e.f27881f && r9.e.i()) {
            r9.e.c(image, "filter_processor_done");
        }
    }
}
