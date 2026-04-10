package U7;

import G7.k;
import P8.n;
import P8.y;
import Q8.c;
import android.util.Base64;
import android.util.Log;
import com.miui.camerainfra.cloudconfig.data.http.bean.BizCloudConfigBean;
import com.miui.camerainfra.cloudconfig.util.TextLoader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static BizCloudConfigBean a(String content) throws IOException, n {
        l.f(content, "content");
        String parsedContent = new JSONObject(content).optString("content");
        l.e(parsedContent, "parsedContent");
        if (parsedContent.length() <= 0) {
            throw new n("no content");
        }
        k kVarD = k.d(Base64.decode(parsedContent, 0));
        String encryptedContent = kVarD.b().toStringUtf8();
        byte[] byteArray = kVarD.c().toByteArray();
        l.e(byteArray, "seed.toByteArray()");
        int length = byteArray.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 |= (byteArray[i11] & 255) << (i11 * 8);
        }
        l.e(encryptedContent, "encryptedContent");
        CharsetDecoder charsetDecoder = b.f8778a;
        byte[] bytes = encryptedContent.getBytes(StandardCharsets.UTF_8);
        TextLoader.a((byte) i10, bytes);
        CharsetDecoder charsetDecoder2 = b.f8778a;
        synchronized (charsetDecoder2) {
            try {
                encryptedContent = charsetDecoder2.decode(ByteBuffer.wrap(bytes, 0, bytes.length)).toString();
                charsetDecoder2.reset();
            } catch (CharacterCodingException e) {
                Log.e("Utf8StringObfuscateHelper", "UTF8_DECODER error\n", e);
                CharsetDecoder charsetDecoder3 = b.b;
                synchronized (charsetDecoder3) {
                    try {
                        try {
                            encryptedContent = charsetDecoder3.decode(ByteBuffer.wrap(bytes, 0, bytes.length)).toString();
                            charsetDecoder3.reset();
                        } catch (CharacterCodingException e2) {
                            Log.e("Utf8StringObfuscateHelper", "CESU8_DECODER error\n", e2);
                        }
                    } finally {
                        b.b.reset();
                    }
                }
            } finally {
            }
        }
        l.e(encryptedContent, "decrypt(cipherText, randomKey.toByte())");
        BizCloudConfigBean bizCloudConfigBean = (BizCloudConfigBean) new y(new y.a()).b(BizCloudConfigBean.class, c.f8026a, null).fromJson(encryptedContent);
        if (bizCloudConfigBean != null && (bizCloudConfigBean.f18064f.length() == 0 || bizCloudConfigBean.d.length() == 0)) {
            throw new n("json string is illegal");
        }
        if (bizCloudConfigBean != null) {
            return bizCloudConfigBean;
        }
        throw new n("no content");
    }
}
