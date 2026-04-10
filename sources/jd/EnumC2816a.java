package jd;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2816a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC2816a[] f23070a = {new EnumC2816a(TtmlNode.TAG_HEAD, 0), new EnumC2816a("hair", 1), new EnumC2816a(OptionalModuleUtils.FACE, 2), new EnumC2816a("eye", 3), new EnumC2816a("mouth", 4), new EnumC2816a("nose", 5), new EnumC2816a("freckle", 6), new EnumC2816a("age", 7), new EnumC2816a("eyelash", 8), new EnumC2816a("nevus", 9), new EnumC2816a("eyelid", 10), new EnumC2816a("earring", 11), new EnumC2816a("brow", 12), new EnumC2816a("makeup_lip", 13), new EnumC2816a("makeup", 14), new EnumC2816a("ear", 15), new EnumC2816a("glasses", 16), new EnumC2816a("beard", 17), new EnumC2816a("headwear", 18)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2816a EF5;

    public EnumC2816a() {
        throw null;
    }

    public static EnumC2816a valueOf(String str) {
        return (EnumC2816a) Enum.valueOf(EnumC2816a.class, str);
    }

    public static EnumC2816a[] values() {
        return (EnumC2816a[]) f23070a.clone();
    }
}
