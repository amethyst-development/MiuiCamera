package A;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdn;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.ArrayList;
import okhttp3.logging.HttpLoggingInterceptor;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements HttpLoggingInterceptor.Logger, z.e, g.b, TrackSelector.InvalidationListener, LibraryVersionComponent.VersionExtractor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f119a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMeterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisProItemBuilder():r2.g$a, com.google.android.exoplayer2.offline.DownloadHelper.<init>(com.google.android.exoplayer2.MediaItem, com.google.android.exoplayer2.source.MediaSource, com.google.android.exoplayer2.trackselection.TrackSelectionParameters, com.google.android.exoplayer2.RendererCapabilities[]):void, com.google.firebase.FirebaseCommonRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>] */
    public /* synthetic */ P(int i10) {
        this.f119a = i10;
    }

    public static int a(int i10, int i11, int i12) {
        return zzdn.zzA(i10) + i11 + i12;
    }

    public static com.android.camera.data.data.d b(ArrayList arrayList, com.android.camera.data.data.d dVar) {
        arrayList.add(dVar);
        return new com.android.camera.data.data.d();
    }

    public static String c(int i10, String str, String str2) {
        return str + str2 + i10;
    }

    public static String e(int i10, String str, String str2, String str3) {
        return str + i10 + str2 + str3;
    }

    public static String f(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static StringBuilder g(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static StringBuilder h(String str, String str2, boolean z4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(z4);
        sb2.append(str2);
        return sb2;
    }

    public static void i(String str, boolean z4) {
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.m(str, z4);
        qVarF.b();
    }

    @Override // z.e
    public Object d(z.b bVar) {
        return new PorterDuffColorFilter(com.android.camera.data.data.o.x(), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$0((Context) obj);
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void log(String str) {
        kotlin.jvm.internal.l.f(str, P9.B.g(-1898253120, "\uf4ad\uf4a5\uf4b3\uf4b3\uf4a1\uf4a7\uf4a5"));
        Log.i(P9.B.g(-1898253120, "\uf482\uf4a1\uf4a9\uf4a4\uf4b5\uf481\uf4b0\uf4a9\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), str, new Object[0]);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$2();
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f119a) {
            case 9:
                return TopConfigItemUtil.getSuperEisItemBuilder$lambda$376(i10);
            case 10:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$235(i10);
            case 11:
                return TopConfigItemUtil.getSuperEisProItemBuilder$lambda$386(i10);
            default:
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_config_extra_setting_top;
                c3211a.b = 0;
                c3211a.f27803c = R.string.fde;
                c3211a.f27804f = null;
                c3211a.f27805g = false;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
