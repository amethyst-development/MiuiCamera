package D5;

import Ch.j;
import android.text.InputFilter;
import android.text.Spanned;
import com.android.camera.watermark.CustomWatermarkActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        int i14 = CustomWatermarkActivity.f17238o;
        int length = 14 - (j.j(spanned.toString()).length() - (i13 - i12));
        if (length <= 0) {
            return "";
        }
        if (length >= charSequence.toString().length()) {
            return null;
        }
        int length2 = 0;
        int i15 = i10;
        int i16 = i15;
        while (i15 < length) {
            char cCharAt = charSequence.charAt(i15);
            if (Character.isHighSurrogate(cCharAt) || (length2 = length2 + String.valueOf(cCharAt).length()) > length) {
                break;
            }
            i16 = i15 + 1;
            i15 = i16;
        }
        return i16 == i10 ? "" : charSequence.subSequence(i10, i16);
    }
}
