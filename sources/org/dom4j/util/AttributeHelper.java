package org.dom4j.util;

import com.xiaomi.onetrack.util.a;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.QName;

/* JADX INFO: loaded from: classes7.dex */
public class AttributeHelper {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean booleanValue(Element element, String str) {
        return booleanValue(element.attribute(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean booleanValue(Element element, QName qName) {
        return booleanValue(element.attribute(qName));
    }

    public static boolean booleanValue(Attribute attribute) {
        Object data;
        if (attribute == null || (data = attribute.getData()) == null) {
            return false;
        }
        if (data instanceof Boolean) {
            return ((Boolean) data).booleanValue();
        }
        return a.f20365i.equalsIgnoreCase(data.toString());
    }
}
