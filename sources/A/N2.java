package A;

import android.net.Uri;
import android.os.Bundle;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.faceunity.core.avatar.model.Avatar;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.gms.internal.mlkit_common.zzay;
import com.google.firebase.encoders.FieldDescriptor;
import com.xiaomi.onetrack.CrashAnalysis;
import ia.C2767a;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Locale;
import miuix.animation.utils.LogUtils;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N2 implements xcrash.e, g.b, Bundleable.Creator, Id3Decoder.FramePredicate, SingleOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f113a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.CameraAppImpl.onCreate():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMasterFilterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSubtitleItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoFpsItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWorkspaceItemBuilder():r2.g$a, com.google.android.exoplayer2.MediaItem.<clinit>():void, com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.<clinit>():void, com.google.android.exoplayer2.source.TrackGroupArray.<clinit>():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onClick(android.view.View):void] */
    public /* synthetic */ N2(int i10) {
        this.f113a = i10;
    }

    public static FieldDescriptor.Builder a(int i10, FieldDescriptor.Builder builder, String str) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i10);
        builder.withProperty(zzayVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static String b(int i10, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String c(int i10, StringBuilder sb2) {
        sb2.append(LogUtils.getStackTrace(i10));
        return sb2.toString();
    }

    public static String d(Uri uri, String str) {
        return str + uri;
    }

    public static String e(Avatar avatar, StringBuilder sb2, String str) {
        sb2.append(avatar.getMAvatarId());
        sb2.append(str);
        return sb2.toString();
    }

    public static String f(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getName());
        sb2.append(str);
        return sb2.toString();
    }

    public static String g(String str, String str2) {
        return str + str2;
    }

    public static String h(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String i(StringBuffer stringBuffer, int i10) {
        stringBuffer.append(Integer.toHexString(i10));
        return stringBuffer.toString();
    }

    public static void j(StringBuilder sb2, int i10, String str, String str2, String str3) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.b(int, int, int, int, int):boolean */
    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return Mp3Extractor.lambda$static$1(i10, i11, i12, i13, i14);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.TrackGroupArray.a(android.os.Bundle):com.google.android.exoplayer2.source.TrackGroupArray */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f113a) {
            case 12:
                return MediaItem.fromBundle(bundle);
            default:
                return TrackGroupArray.lambda$static$0(bundle);
        }
    }

    public void k(String str) {
        String strConcat = "G".concat("6.2.000870.5");
        Locale locale = Locale.ENGLISH;
        Log.e("CameraFCHandler", g("Camera FC, @Version = ", strConcat), new Object[0]);
        if (str == null || !str.contains(CrashAnalysis.ANR_CRASH)) {
            return;
        }
        if (C2767a.e) {
            C2767a.a();
        } else {
            L3.l.g().a(L3.a.f4655L0, 2000L, new String[0]);
        }
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter singleEmitter) {
        singleEmitter.onSuccess("");
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f113a) {
            case 6:
                return TopConfigItemUtil.getWorkspaceItemBuilder$lambda$504(i10);
            case 7:
                return TopConfigItemUtil.getMasterFilterItemBuilder$lambda$225(i10);
            case 8:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$470(i10);
            case 9:
                return TopConfigItemUtil.getBeautyModeItemBuilder$lambda$100(i10);
            default:
                return TopConfigItemUtil.getSubtitleItemBuilder$lambda$370(i10);
        }
    }
}
