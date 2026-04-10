package Hd;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a[] f3498a = {new a(TtmlNode.TAG_HEAD, 0), new a("hair", 1), new a(OptionalModuleUtils.FACE, 2), new a("eye", 3), new a("mouth", 4), new a("nose", 5), new a("freckle", 6), new a("age", 7), new a("eyelash", 8), new a("nevus", 9), new a("eyelid", 10), new a("earring", 11), new a("brow", 12), new a("makeup_lip", 13), new a("makeup", 14), new a("ear", 15), new a("glasses", 16), new a("beard", 17), new a("headwear", 18)};

    /* JADX INFO: Fake field, exist only in values array */
    a EF5;

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f3498a.clone();
    }
}
