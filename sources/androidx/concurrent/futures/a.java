package androidx.concurrent.futures;

import M.i;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import e0.q;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import lc.C2901c;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import r2.C3211a;
import r2.g;
import rb.e;
import s5.C3316a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements g.b, Bundleable.Creator, ChunkExtractor.Factory, TextInputLayout.LengthCounter, LibraryVersionComponent.VersionExtractor, C3316a.b, C2901c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11003a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder():r2.g$a, com.google.android.exoplayer2.PlaybackParameters.<clinit>():void, com.google.android.exoplayer2.source.chunk.BundledChunkExtractor.<clinit>():void, com.google.android.exoplayer2.text.CueGroup.<clinit>():void, com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void, com.google.firebase.FirebaseCommonRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>] */
    public /* synthetic */ a(int i10) {
        this.f11003a = i10;
    }

    public static int d(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static String e(int i10, String str) {
        return i10 + str;
    }

    public static String f(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    public static String g(String str, String str2) {
        return str + str2;
    }

    public static void h(StringBuilder sb2, int i10, String str, int i11, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
    }

    public static void i(ExtendedFormatRecord extendedFormatRecord, short s9, short s10, short s11, short s12) {
        extendedFormatRecord.setFontIndex(s9);
        extendedFormatRecord.setFormatIndex(s10);
        extendedFormatRecord.setCellOptions(s11);
        extendedFormatRecord.setAlignmentOptions(s12);
    }

    public static boolean j(String str, Locale locale, String str2, String str3) {
        return Arrays.asList(str.toUpperCase(locale).split(str2)).contains(str3);
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        i.f(view, null);
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        Log.println(3, e.f27921t, "onDeviceFound: onError " + str);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.textfield.TextInputLayout.b(android.text.Editable):int */
    @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
    public int countLength(Editable editable) {
        return TextInputLayout.lambda$new$0(editable);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.chunk.BundledChunkExtractor.a(int, com.google.android.exoplayer2.Format, boolean, java.util.List, com.google.android.exoplayer2.extractor.TrackOutput, com.google.android.exoplayer2.analytics.PlayerId):com.google.android.exoplayer2.source.chunk.ChunkExtractor */
    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    public ChunkExtractor createProgressiveMediaExtractor(int i10, Format format, boolean z4, List list, TrackOutput trackOutput, PlayerId playerId) {
        return BundledChunkExtractor.lambda$static$0(i10, format, z4, list, trackOutput, playerId);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$3((Context) obj);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.PlaybackParameters.a(android.os.Bundle):com.google.android.exoplayer2.PlaybackParameters */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.text.CueGroup.a(android.os.Bundle):com.google.android.exoplayer2.text.CueGroup */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f11003a) {
            case 7:
                return PlaybackParameters.lambda$static$0(bundle);
            default:
                return CueGroup.fromBundle(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // r2.g.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3211a updateResource(int i10) {
        boolean z4;
        switch (this.f11003a) {
            case 6:
                return TopConfigItemUtil.getMimojiGifItemBuilder$lambda$249(i10);
            default:
                if (!o.j0()) {
                    q qVarF = Z.a.f();
                    z4 = o.d0(qVarF.B(qVarF.f21573r)) || o.L();
                }
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_shoot_style_top;
                c3211a.b = 0;
                c3211a.f27803c = R.string.gb_;
                c3211a.f27804f = null;
                c3211a.f27805g = z4;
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
