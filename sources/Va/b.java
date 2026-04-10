package Va;

import A.A2;
import O1.v;
import Qc.q;
import V2.e;
import Va.b;
import Wb.f;
import Xb.C;
import android.util.Pair;
import android.util.Size;
import ba.AbstractC1364a;
import ba.h;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;
import ha.C2696a;
import he.C2702a;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1364a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f9027m = f.f("camera.doc.sample_time", 400);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ta.d f9028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile FlowableEmitter<h> f9029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f9031l;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f9032a;
        public final C2702a.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Size f9033c;

        public a(float[] fArr, C2702a.b quadStatus, Size size) {
            l.f(quadStatus, "quadStatus");
            this.f9032a = fArr;
            this.b = quadStatus;
            this.f9033c = size;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f9032a, aVar.f9032a) && this.b == aVar.b && l.a(this.f9033c, aVar.f9033c);
        }

        public final int hashCode() {
            return this.f9033c.hashCode() + ((this.b.hashCode() + (Arrays.hashCode(this.f9032a) * 31)) * 31);
        }

        public final String toString() {
            return "DocumentInfo(regionPoints=" + Arrays.toString(this.f9032a) + ", quadStatus=" + this.b + ", frameSize=" + this.f9033c + ")";
        }
    }

    /* JADX INFO: renamed from: Va.b$b, reason: collision with other inner class name */
    public static final /* synthetic */ class C0116b extends k implements lf.l<h, a> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final a invoke(h hVar) {
            int i10;
            int i11;
            int iNativeScanDocumentYUV;
            h p02 = hVar;
            l.f(p02, "p0");
            b bVar = (b) this.receiver;
            Log.v(bVar.f9030k, "decode: previewImage width=" + p02.b + ", height=" + p02.f11476c);
            Size size = new Size(p02.b, p02.f11476c);
            float[] fArr = new float[8];
            byte[] bArr = p02.f11475a;
            if (bArr.length == 0 || (i10 = p02.b) == 0 || (i11 = p02.f11476c) == 0) {
                Log.w(bVar.f9030k, "decode: previewImage data empty", new Object[0]);
                return new a(fArr, C2702a.b.f22485a, size);
            }
            int i12 = bVar.f11463a.b;
            C2702a c2702a = bVar.f9028i.f8522a.f22393a.get();
            if (c2702a == null) {
                iNativeScanDocumentYUV = 0;
            } else {
                C2702a.c cVarB = C2696a.b(i12);
                synchronized (c2702a.b) {
                    iNativeScanDocumentYUV = DocumentProcessJNI.nativeScanDocumentYUV(c2702a.f22483a, bArr, i10, i11, 2, fArr, cVarB.ordinal());
                }
            }
            C2702a.b bVar2 = C2702a.b.values()[iNativeScanDocumentYUV];
            bVar.f9028i.e = Pair.create(new h(p02), fArr);
            float[] fArrB = bVar.f9028i.b(p02.b, p02.f11476c, i12, fArr);
            String str = bVar.f9030k;
            String string = Arrays.toString(fArr);
            l.e(string, "toString(...)");
            String string2 = Arrays.toString(fArrB);
            l.e(string2, "toString(...)");
            String str2 = "decode: status=" + bVar2 + ", points=" + string + "\n            , rotatePoints=" + string2;
            l.f(str2, "<this>");
            Pattern patternCompile = Pattern.compile("\\s+");
            l.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(str2).replaceAll(" ");
            l.e(strReplaceAll, "replaceAll(...)");
            Log.d(str, strReplaceAll, new Object[0]);
            return new a(fArrB, bVar2, size);
        }
    }

    public b(d dVar) {
        super(dVar);
        this.f9028i = dVar.e;
        this.f9030k = "DocDecoder";
        this.f9031l = f9027m;
    }

    @Override // ba.AbstractC1364a
    public final long a() {
        return this.f9031l;
    }

    @Override // ba.AbstractC1364a
    public final String e() {
        return this.f9030k;
    }

    @Override // ba.AbstractC1364a
    public final boolean h() {
        return super.h() && this.f9028i.f8522a.c();
    }

    @Override // ba.AbstractC1364a
    public final void j(h hVar) {
        n();
        FlowableEmitter<h> flowableEmitter = this.f9029j;
        if (flowableEmitter != null) {
            flowableEmitter.onNext(hVar);
        }
    }

    @Override // ba.AbstractC1364a
    public final void k() {
        this.f9028i.e = null;
        Ta.d dVar = this.f9028i;
        dVar.f8524f = false;
        dVar.d.a(C.b.f10107a);
        Flowable flowableDoAfterNext = Flowable.create(new H1.d(this, 6), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraWorkScheduler, false, 1).onBackpressureDrop(new F3.h(new J2.c(1), 4)).doAfterNext(new A2(new e(1), 3));
        final C0116b c0116b = new C0116b(1, this, b.class, "decode", "decode(Lcom/xiaomi/camera/decoder/preview/PreviewImage;)Lcom/xiaomi/camera/mode/doc/model/decoder/DocDecoder$DocumentInfo;", 0);
        flowableDoAfterNext.map(new Function() { // from class: Va.a
            @Override // io.reactivex.functions.Function
            public final Object apply(Object p02) {
                l.f(p02, "p0");
                return (b.a) c0116b.invoke(p02);
            }
        }).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new q(new v(1), 3));
    }

    @Override // ba.AbstractC1364a
    public final void l() {
        super.l();
        FlowableEmitter<h> flowableEmitter = this.f9029j;
        if (flowableEmitter != null) {
            flowableEmitter.onComplete();
        }
        this.f9029j = null;
        this.f9028i.a();
        Log.d(this.f9030k, "quit: done", new Object[0]);
    }
}
