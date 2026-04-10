package org.apache.xmlbeans.impl.jam.annotation;

import A.C0594m2;
import com.sun.javadoc.Tag;
import java.util.Enumeration;
import java.util.Properties;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotatedElement;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotation;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

/* JADX INFO: loaded from: classes7.dex */
public class WhitespaceDelimitedTagParser extends JavadocTagParser {
    private boolean isBlank(char c6) {
        return c6 == ' ' || c6 == '\t' || c6 == '\n';
    }

    private boolean isLegal(char c6) {
        return (isBlank(c6) || c6 == '=') ? false : true;
    }

    private void parseAssignments(Properties properties, String str) {
        int i10;
        JamLogger logger = getLogger();
        StringBuffer stringBuffer = new StringBuffer("PARSING LINE ");
        stringBuffer.append(str);
        logger.verbose(stringBuffer.toString(), this);
        String strRemoveComments = removeComments(str);
        while (strRemoveComments != null && -1 != strRemoveComments.indexOf("=")) {
            int i11 = 0;
            char cCharAt = strRemoveComments.charAt(0);
            while (isBlank(cCharAt)) {
                i11++;
                cCharAt = strRemoveComments.charAt(i11);
            }
            int i12 = i11;
            while (isLegal(strRemoveComments.charAt(i12))) {
                i12++;
            }
            String strSubstring = strRemoveComments.substring(i11, i12);
            int iIndexOf = strRemoveComments.indexOf("=");
            if (iIndexOf == -1) {
                return;
            }
            int i13 = iIndexOf + 1;
            try {
                cCharAt = strRemoveComments.charAt(i13);
            } catch (StringIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
            while (isBlank(cCharAt)) {
                i13++;
                cCharAt = strRemoveComments.charAt(i13);
            }
            if (cCharAt == '\"') {
                i13++;
                i10 = i13;
                while ('\"' != strRemoveComments.charAt(i10)) {
                    i10++;
                    if (i10 >= strRemoveComments.length()) {
                        getLogger().verbose("missing double quotes on line ".concat(strRemoveComments), this);
                    }
                }
            } else {
                i10 = i13 + 1;
                while (i10 < strRemoveComments.length() && isLegal(strRemoveComments.charAt(i10))) {
                    i10++;
                }
            }
            String strSubstring2 = strRemoveComments.substring(i13, i10);
            strRemoveComments = i10 < strRemoveComments.length() ? strRemoveComments.substring(i10 + 1) : null;
            JamLogger logger2 = getLogger();
            StringBuffer stringBuffer2 = new StringBuffer("SETTING KEY:");
            stringBuffer2.append(strSubstring);
            stringBuffer2.append(" VALUE:");
            stringBuffer2.append(strSubstring2);
            logger2.verbose(stringBuffer2.toString(), this);
            properties.setProperty(strSubstring, strSubstring2);
        }
    }

    private String removeComments(String str) {
        int length = str.length();
        int iIndexOf = str.indexOf("//");
        int iIndexOf2 = str.indexOf("\"");
        if (-1 == iIndexOf2 || iIndexOf2 >= iIndexOf) {
            String string = "";
            int i10 = 0;
            String strSubstring = str;
            while (i10 < length && iIndexOf != -1) {
                iIndexOf = str.indexOf("//", i10);
                if (-1 != iIndexOf) {
                    if (iIndexOf <= 0 || str.charAt(iIndexOf - 1) != ':') {
                        int iIndexOf3 = str.indexOf(10, iIndexOf);
                        if (-1 == iIndexOf3) {
                            iIndexOf3 = length;
                        }
                        StringBuffer stringBufferJ = C0594m2.j(string);
                        stringBufferJ.append(str.substring(i10, iIndexOf).trim());
                        stringBufferJ.append("\n");
                        string = stringBufferJ.toString();
                        int i11 = iIndexOf3;
                        strSubstring = str.substring(iIndexOf3);
                        i10 = i11;
                    } else {
                        i10 = iIndexOf + 2;
                    }
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string);
            stringBuffer.append(strSubstring);
            str = stringBuffer.toString();
        }
        return str.trim();
    }

    @Override // org.apache.xmlbeans.impl.jam.annotation.JavadocTagParser
    public void parse(MAnnotatedElement mAnnotatedElement, Tag tag) {
        MAnnotation[] mAnnotationArrCreateAnnotations = createAnnotations(mAnnotatedElement, tag);
        String strText = tag.text();
        if (strText == null) {
            return;
        }
        String strTrim = strText.trim();
        if (strTrim.length() == 0) {
            return;
        }
        Properties properties = new Properties();
        parseAssignments(properties, strTrim);
        if (properties.size() <= 0) {
            setSingleValueText(mAnnotationArrCreateAnnotations, tag);
            return;
        }
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            setValue(mAnnotationArrCreateAnnotations, str, properties.getProperty(str));
        }
    }
}
