package org.apache.poi.hsmf.datatypes;

import A.N2;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class StringChunk extends Chunk {
    private static final String DEFAULT_ENCODING = "CP1252";
    private String encoding7Bit;
    private byte[] rawValue;
    private String value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StringChunk(String str, int i10, Types.MAPIType mAPIType) {
        super(str, i10, mAPIType);
        this.encoding7Bit = DEFAULT_ENCODING;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String parseAs7BitData(byte[] bArr) {
        return parseAs7BitData(bArr, DEFAULT_ENCODING);
    }

    private void parseString() {
        String fromUnicodeLE;
        Types.MAPIType mAPIType = this.type;
        if (mAPIType == Types.ASCII_STRING) {
            fromUnicodeLE = parseAs7BitData(this.rawValue, this.encoding7Bit);
        } else {
            if (mAPIType != Types.UNICODE_STRING) {
                throw new IllegalArgumentException("Invalid type " + this.type + " for String Chunk");
            }
            fromUnicodeLE = StringUtil.getFromUnicodeLE(this.rawValue);
        }
        this.value = fromUnicodeLE.replace("\u0000", "");
    }

    private void storeString() {
        Types.MAPIType mAPIType = this.type;
        if (mAPIType == Types.ASCII_STRING) {
            try {
                this.rawValue = this.value.getBytes(this.encoding7Bit);
                return;
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("Encoding not found - " + this.encoding7Bit, e);
            }
        }
        if (mAPIType == Types.UNICODE_STRING) {
            byte[] bArr = new byte[this.value.length() * 2];
            this.rawValue = bArr;
            StringUtil.putUnicodeLE(this.value, bArr, 0);
        } else {
            throw new IllegalArgumentException("Invalid type " + this.type + " for String Chunk");
        }
    }

    public String get7BitEncoding() {
        return this.encoding7Bit;
    }

    public byte[] getRawValue() {
        return this.rawValue;
    }

    public String getValue() {
        return this.value;
    }

    @Override // org.apache.poi.hsmf.datatypes.Chunk
    public void readValue(InputStream inputStream) throws IOException {
        this.rawValue = IOUtils.toByteArray(inputStream);
        parseString();
    }

    public void set7BitEncoding(String str) {
        this.encoding7Bit = str;
        if (this.type == Types.ASCII_STRING) {
            parseString();
        }
    }

    public void setValue(String str) {
        this.value = str;
        storeString();
    }

    public String toString() {
        return this.value;
    }

    @Override // org.apache.poi.hsmf.datatypes.Chunk
    public void writeValue(OutputStream outputStream) throws IOException {
        outputStream.write(this.rawValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String parseAs7BitData(byte[] bArr, String str) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(N2.g("Encoding not found - ", str), e);
        }
    }

    public StringChunk(int i10, Types.MAPIType mAPIType) {
        super(i10, mAPIType);
        this.encoding7Bit = DEFAULT_ENCODING;
    }
}
