package Id;

import A.B2;
import A.N2;
import Tc.t;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f3747a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3748c;
    public static final String d;
    public static final String[] e;

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = t.f8590f;
        sb2.append(str);
        sb2.append("avatar");
        String str2 = File.separator;
        sb2.append(str2);
        f3747a = sb2.toString();
        b = N2.g("pta", str2);
        f3748c = B2.g(str, "cache", str2);
        d = B2.g(str, "image", str2);
        e = new String[]{"hair", OptionalModuleUtils.FACE, "eye", "earring", "ear", "eyelid", "eyelash", "brow", "nose", "mouth", "beard", "nevus", "freckle", "glasses", "headwear"};
    }
}
