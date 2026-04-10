package x8;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.miui.camerainfra.rl.xx.ResourceLoader;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 26)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<CharsetDecoder> f30008a;
    public static final ThreadLocal<CharsetDecoder> b;

    static {
        final Charset charset = StandardCharsets.UTF_8;
        Objects.requireNonNull(charset);
        f30008a = ThreadLocal.withInitial(new Supplier() { // from class: x8.c
            @Override // java.util.function.Supplier
            public final Object get() {
                return charset.newDecoder();
            }
        });
        final Charset charsetForName = Charset.forName("CESU8");
        Objects.requireNonNull(charsetForName);
        b = ThreadLocal.withInitial(new Supplier() { // from class: x8.c
            @Override // java.util.function.Supplier
            public final Object get() {
                return charsetForName.newDecoder();
            }
        });
    }

    public static String a(String str) {
        String string = H8.b.f3324a.get(str);
        if (TextUtils.isEmpty(string)) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            if (bytes.length < 2) {
                string = str;
                H8.b.f3324a.put(str, string);
            } else {
                ResourceLoader.b(bytes);
                CharsetDecoder charsetDecoder = f30008a.get();
                try {
                    string = charsetDecoder.decode(ByteBuffer.wrap(bytes, 1, bytes.length - 1)).toString();
                } catch (CharacterCodingException e) {
                    Log.e("Utf8DeobfuscatorHelper", "utf8 decode text: " + str + " failed\n", e);
                    charsetDecoder.reset();
                    try {
                        string = b.get().decode(ByteBuffer.wrap(bytes, 1, bytes.length - 1)).toString();
                    } catch (CharacterCodingException e2) {
                        Log.e("Utf8DeobfuscatorHelper", "cesu8 decode text: " + str + " failed\n", e2);
                        string = str;
                        H8.b.f3324a.put(str, string);
                        return string;
                    } finally {
                    }
                } finally {
                }
                H8.b.f3324a.put(str, string);
            }
        }
        return string;
    }
}
