package gd;

import android.text.InputFilter;
import android.text.Spanned;
import com.android.camera.log.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f22235a = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5_,.?!:;…~\\-\"/@*+'()<>{}[/]\\[\\]=%&$|♀♂#¥£¢€^` ，。？！：；～“”、（）—‘’＠·＆＊＃《》￥〈〉＄［］￡｛｝￠【】％〖〗／〔〕＼『』＾「」｜﹁﹂｀．\n]");

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (!this.f22235a.matcher(charSequence).find()) {
            return null;
        }
        Log.w("MIMOJI_GifEditLayout", "filter: Illegal input", new Object[0]);
        return "";
    }
}
