package A;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.PercentageRating;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.MediaParserExtractorAdapter;
import com.google.android.exoplayer2.source.ProgressiveMediaExtractor;
import com.google.android.gms.internal.mlkit_vision_common.zzae;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import d0.C2189b;
import io.reactivex.functions.BiFunction;
import java.util.Optional;
import r2.C3211a;
import r2.g;
import s5.C3316a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements OnApplyWindowInsetsListener, C3316a.b, g.b, Bundleable.Creator, ProgressiveMediaExtractor.Factory, LibraryVersionComponent.VersionExtractor, BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f123a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.doc.DocModule.showDocumentPreview():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFlashItemBuilder():r2.g$a, com.google.android.exoplayer2.PercentageRating.<clinit>():void, com.google.firebase.FirebaseCommonRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>] */
    public /* synthetic */ Q(int i10) {
        this.f123a = i10;
    }

    public static FieldDescriptor b(int i10, FieldDescriptor.Builder builder) {
        zzae zzaeVar = new zzae();
        zzaeVar.zza(i10);
        return builder.withProperty(zzaeVar.zzb()).build();
    }

    public static String d(long j10, long j11, StringBuilder sb2) {
        sb2.append(j10 - j11);
        return sb2.toString();
    }

    public static String e(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String f(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    public static String g(StringBuilder sb2, boolean z4, char c6) {
        sb2.append(z4);
        sb2.append(c6);
        return sb2.toString();
    }

    public static void h(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.toString());
        com.xiaomi.onetrack.util.r.b(str, sb2.toString());
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        M.i.f(view, null);
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Pair.create((Optional) obj, (float[]) obj2);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return new MediaParserExtractorAdapter(playerId);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$1((Context) obj);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.PercentageRating.b(android.os.Bundle):com.google.android.exoplayer2.PercentageRating */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return PercentageRating.fromBundle(bundle);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View v2, WindowInsetsCompat insets) {
        kotlin.jvm.internal.l.f(v2, "v");
        kotlin.jvm.internal.l.f(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        kotlin.jvm.internal.l.e(insets2, "getInsets(...)");
        v2.setPadding(0, 0, 0, insets2.bottom);
        return insets;
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f123a) {
            case 5:
                return TopConfigItemUtil.getEisItemBuilder$lambda$163(i10);
            case 6:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$173(i10);
            default:
                com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.g().v(C2189b.class);
                C3211a c3211a = new C3211a();
                c3211a.f27802a = 0;
                c3211a.b = 0;
                c3211a.f27803c = -1;
                c3211a.f27804f = null;
                c3211a.f27805g = false;
                c3211a.f27806h = true;
                c3211a.f27807i = cVar;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
