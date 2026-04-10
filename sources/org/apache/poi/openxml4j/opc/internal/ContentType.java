package org.apache.poi.openxml4j.opc.internal;

import A.Q;
import java.util.Hashtable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentType {
    private static final Pattern patternMediaType = Pattern.compile("^([\\x21-\\x7E&&[^\\(\\)<>@,;:\\\\/\"\\[\\]\\?={}\\x20\\x09]]+)/([\\x21-\\x7E&&[^\\(\\)<>@,;:\\\\/\"\\[\\]\\?={}\\x20\\x09]]+)$");
    private Hashtable<String, String> parameters;
    private String subType;
    private String type;

    public ContentType(String str) throws InvalidFormatException {
        Matcher matcher = patternMediaType.matcher(str);
        if (!matcher.matches()) {
            throw new InvalidFormatException(Q.e("The specified content type '", str, "' is not compliant with RFC 2616: malformed content type."));
        }
        if (matcher.groupCount() >= 2) {
            this.type = matcher.group(1);
            this.subType = matcher.group(2);
            this.parameters = new Hashtable<>(1);
            for (int i10 = 4; i10 <= matcher.groupCount() && matcher.group(i10) != null; i10 += 2) {
                this.parameters.put(matcher.group(i10), matcher.group(i10 + 1));
            }
        }
    }

    public boolean equals(Object obj) {
        return !(obj instanceof ContentType) || toString().equalsIgnoreCase(obj.toString());
    }

    public String getParameters(String str) {
        return this.parameters.get(str);
    }

    public String getSubType() {
        return this.subType;
    }

    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getType());
        stringBuffer.append("/");
        stringBuffer.append(getSubType());
        return stringBuffer.toString();
    }
}
