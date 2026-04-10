package A;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import j6.C2797b;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class K2 implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f91a;
    public final Charset b = Charset.forName(a());

    public K2(int i10) {
        this.f91a = i10;
    }

    public static String a() {
        return C2797b.b() ? "GB18030" : "UTF-8";
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        String string = spanned.toString();
        boolean zIsEmpty = TextUtils.isEmpty(string);
        Charset charset = this.b;
        int length = 0;
        int length2 = this.f91a - ((zIsEmpty ? 0 : Ch.j.j(string).getBytes(charset).length) - (i13 - i12));
        if (length2 <= 0) {
            return "";
        }
        if (length2 >= charSequence.toString().getBytes(charset).length) {
            return null;
        }
        int i14 = i10;
        int i15 = i14;
        while (i14 < length2) {
            char cCharAt = charSequence.charAt(i14);
            if (Character.isHighSurrogate(cCharAt) || (length = length + String.valueOf(cCharAt).getBytes(charset).length) > length2) {
                break;
            }
            i15 = i14 + 1;
            i14 = i15;
        }
        return i15 == i10 ? "" : charSequence.subSequence(i10, i15);
    }
}
