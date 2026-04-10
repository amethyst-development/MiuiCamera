package org.apache.xmlbeans.impl.xsd2inst;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.a;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.apache.xmlbeans.GDate;
import org.apache.xmlbeans.GDateBuilder;
import org.apache.xmlbeans.GDuration;
import org.apache.xmlbeans.GDurationBuilder;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlCalendar;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlDateTime;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlDuration;
import org.apache.xmlbeans.XmlGDay;
import org.apache.xmlbeans.XmlGMonth;
import org.apache.xmlbeans.XmlGMonthDay;
import org.apache.xmlbeans.XmlGYear;
import org.apache.xmlbeans.XmlGYearMonth;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlTime;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;
import org.apache.xmlbeans.impl.util.Base64;
import org.apache.xmlbeans.impl.util.HexBin;
import org.apache.xmlbeans.soap.SOAPArrayType;
import org.apache.xmlbeans.soap.SchemaWSDLArrayType;

/* JADX INFO: loaded from: classes7.dex */
public class SampleXmlUtil {
    private static final QName ENC_ARRAYTYPE;
    private static final QName ENC_OFFSET;
    private static final QName HREF;
    private static final QName ID;
    private static final int MAX_ELEMENTS = 1000;
    private static final Set SKIPPED_SOAP_ATTRS;
    private static final QName XSI_TYPE;
    private int _nElements;
    private boolean _soapEnc;
    public static final String[] WORDS = {"ipsa", "iovis", "rapidum", "iaculata", "e", "nubibus", "ignem", "disiecitque", "rates", "evertitque", "aequora", "ventis", "illum", "exspirantem", "transfixo", "pectore", "flammas", "turbine", "corripuit", "scopuloque", "infixit", "acuto", "ast", "ego", "quae", "divum", "incedo", "regina", "iovisque", "et", "soror", "et", "coniunx", "una", "cum", "gente", "tot", "annos", "bella", "gero", "et", "quisquam", "numen", "iunonis", "adorat", "praeterea", "aut", "supplex", "aris", "imponet", "honorem", "talia", "flammato", "secum", "dea", "corde", "volutans", "nimborum", "in", "patriam", "loca", "feta", "furentibus", "austris", "aeoliam", "venit", "hic", "vasto", "rex", "aeolus", "antro", "luctantis", "ventos", "tempestatesque", "sonoras", "imperio", "premit", "ac", "vinclis", "et", "carcere", "frenat", "illi", "indignantes", "magno", "cum", "murmure", "montis", "circum", "claustra", "fremunt", "celsa", "sedet", "aeolus", "arce", "sceptra", "tenens", "mollitque", "animos", "et", "temperat", "iras", "ni", "faciat", "maria", "ac", "terras", "caelumque", "profundum", "quippe", "ferant", "rapidi", "secum", "verrantque", "per", "auras", "sed", "pater", "omnipotens", "speluncis", "abdidit", "atris", "hoc", "metuens", "molemque", "et", "montis", "insuper", "altos", "imposuit", "regemque", "dedit", "qui", "foedere", "certo", "et", "premere", "et", "laxas", "sciret", "dare", "iussus", "habenas"};
    private static final String[] DNS1 = {"corp", "your", "my", a.e, "company", "test", "any"};
    private static final String[] DNS2 = {"com", "org", "com", "gov", "org", "com", "org", "com", "edu"};
    Random _picker = new Random(1);
    private ArrayList _typeStack = new ArrayList();

    static {
        QName qName = new QName("href");
        HREF = qName;
        QName qName2 = new QName(TtmlNode.ATTR_ID);
        ID = qName2;
        XSI_TYPE = new QName(PackagePropertiesPart.NAMESPACE_XSI_URI, "type");
        ENC_ARRAYTYPE = new QName("http://schemas.xmlsoap.org/soap/encoding/", SoapEncSchemaTypeSystem.ARRAY_TYPE);
        QName qName3 = new QName("http://schemas.xmlsoap.org/soap/encoding/", "offset");
        ENC_OFFSET = qName3;
        SKIPPED_SOAP_ATTRS = new HashSet(Arrays.asList(qName, qName2, qName3));
    }

    private SampleXmlUtil(boolean z4) {
        this._soapEnc = z4;
    }

    private SchemaType closestBuiltin(SchemaType schemaType) {
        while (!schemaType.isBuiltinType()) {
            schemaType = schemaType.getBaseType();
        }
        return schemaType;
    }

    public static QName crackQName(String str) {
        String strSubstring;
        int iLastIndexOf = str.lastIndexOf(58);
        if (iLastIndexOf >= 0) {
            strSubstring = str.substring(0, iLastIndexOf);
            str = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = "";
        }
        return new QName(strSubstring, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String createSampleForType(SchemaType schemaType) {
        XmlObject xmlObjectNewInstance = XmlObject.Factory.newInstance();
        XmlCursor xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
        xmlCursorNewCursor.toNextToken();
        new SampleXmlUtil(false).createSampleForType(schemaType, xmlCursorNewCursor);
        XmlOptions xmlOptions = new XmlOptions();
        xmlOptions.put(XmlOptions.SAVE_PRETTY_PRINT);
        xmlOptions.put(XmlOptions.SAVE_PRETTY_PRINT_INDENT, 2);
        xmlOptions.put(XmlOptions.SAVE_AGGRESSIVE_NAMESPACES);
        return xmlObjectNewInstance.xmlText(xmlOptions);
    }

    private int determineMinMaxForSample(SchemaParticle schemaParticle, XmlCursor xmlCursor) {
        int intMinOccurs = schemaParticle.getIntMinOccurs();
        if (intMinOccurs == schemaParticle.getIntMaxOccurs()) {
            return intMinOccurs;
        }
        int i10 = (intMinOccurs != 0 || this._nElements >= 1000) ? intMinOccurs : 1;
        if (schemaParticle.getParticleType() != 4) {
            return i10;
        }
        if (schemaParticle.getMaxOccurs() == null) {
            if (intMinOccurs == 0) {
                xmlCursor.insertComment("Zero or more repetitions:");
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(intMinOccurs);
                stringBuffer.append(" or more repetitions:");
                xmlCursor.insertComment(stringBuffer.toString());
            }
        } else if (schemaParticle.getIntMaxOccurs() > 1) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(intMinOccurs);
            stringBuffer2.append(" to ");
            stringBuffer2.append(String.valueOf(schemaParticle.getMaxOccurs()));
            stringBuffer2.append(" repetitions:");
            xmlCursor.insertComment(stringBuffer2.toString());
        } else {
            xmlCursor.insertComment("Optional:");
        }
        return i10;
    }

    private String formatDate(SchemaType schemaType) {
        GDate gDateValue;
        GDate gDate;
        GDateBuilder gDateBuilder;
        GDateBuilder gDateBuilder2 = new GDateBuilder(new Date(((((long) pick(20)) + 30) * 31536000000L) + (((long) pick(31536000)) * 1000)));
        switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
            case 14:
                XmlDateTime xmlDateTime = (XmlDateTime) schemaType.getFacet(4);
                gDateValue = xmlDateTime != null ? xmlDateTime.getGDateValue() : null;
                XmlDateTime xmlDateTime2 = (XmlDateTime) schemaType.getFacet(3);
                if (xmlDateTime2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlDateTime2.getGDateValue()) <= 0)) {
                    gDateValue = xmlDateTime2.getGDateValue();
                }
                XmlDateTime xmlDateTime3 = (XmlDateTime) schemaType.getFacet(5);
                gDateValue = xmlDateTime3 != null ? xmlDateTime3.getGDateValue() : null;
                XmlDateTime xmlDateTime4 = (XmlDateTime) schemaType.getFacet(6);
                if (xmlDateTime4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlDateTime4.getGDateValue()) >= 0)) {
                    gDateValue = xmlDateTime4.getGDateValue();
                }
                GDate gDate2 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate2;
                break;
            case 15:
                XmlTime xmlTime = (XmlTime) schemaType.getFacet(4);
                gDateValue = xmlTime != null ? xmlTime.getGDateValue() : null;
                XmlTime xmlTime2 = (XmlTime) schemaType.getFacet(3);
                if (xmlTime2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlTime2.getGDateValue()) <= 0)) {
                    gDateValue = xmlTime2.getGDateValue();
                }
                XmlTime xmlTime3 = (XmlTime) schemaType.getFacet(5);
                gDateValue = xmlTime3 != null ? xmlTime3.getGDateValue() : null;
                XmlTime xmlTime4 = (XmlTime) schemaType.getFacet(6);
                if (xmlTime4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlTime4.getGDateValue()) >= 0)) {
                    gDateValue = xmlTime4.getGDateValue();
                }
                GDate gDate22 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate22;
                break;
            case 16:
                XmlDate xmlDate = (XmlDate) schemaType.getFacet(4);
                gDateValue = xmlDate != null ? xmlDate.getGDateValue() : null;
                XmlDate xmlDate2 = (XmlDate) schemaType.getFacet(3);
                if (xmlDate2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlDate2.getGDateValue()) <= 0)) {
                    gDateValue = xmlDate2.getGDateValue();
                }
                XmlDate xmlDate3 = (XmlDate) schemaType.getFacet(5);
                gDateValue = xmlDate3 != null ? xmlDate3.getGDateValue() : null;
                XmlDate xmlDate4 = (XmlDate) schemaType.getFacet(6);
                if (xmlDate4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlDate4.getGDateValue()) >= 0)) {
                    gDateValue = xmlDate4.getGDateValue();
                }
                GDate gDate222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate222;
                break;
            case 17:
                XmlGYearMonth xmlGYearMonth = (XmlGYearMonth) schemaType.getFacet(4);
                gDateValue = xmlGYearMonth != null ? xmlGYearMonth.getGDateValue() : null;
                XmlGYearMonth xmlGYearMonth2 = (XmlGYearMonth) schemaType.getFacet(3);
                if (xmlGYearMonth2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGYearMonth2.getGDateValue()) <= 0)) {
                    gDateValue = xmlGYearMonth2.getGDateValue();
                }
                XmlGYearMonth xmlGYearMonth3 = (XmlGYearMonth) schemaType.getFacet(5);
                gDateValue = xmlGYearMonth3 != null ? xmlGYearMonth3.getGDateValue() : null;
                XmlGYearMonth xmlGYearMonth4 = (XmlGYearMonth) schemaType.getFacet(6);
                if (xmlGYearMonth4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGYearMonth4.getGDateValue()) >= 0)) {
                    gDateValue = xmlGYearMonth4.getGDateValue();
                }
                GDate gDate2222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate2222;
                break;
            case 18:
                XmlGYear xmlGYear = (XmlGYear) schemaType.getFacet(4);
                gDateValue = xmlGYear != null ? xmlGYear.getGDateValue() : null;
                XmlGYear xmlGYear2 = (XmlGYear) schemaType.getFacet(3);
                if (xmlGYear2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGYear2.getGDateValue()) <= 0)) {
                    gDateValue = xmlGYear2.getGDateValue();
                }
                XmlGYear xmlGYear3 = (XmlGYear) schemaType.getFacet(5);
                gDateValue = xmlGYear3 != null ? xmlGYear3.getGDateValue() : null;
                XmlGYear xmlGYear4 = (XmlGYear) schemaType.getFacet(6);
                if (xmlGYear4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGYear4.getGDateValue()) >= 0)) {
                    gDateValue = xmlGYear4.getGDateValue();
                }
                GDate gDate22222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate22222;
                break;
            case 19:
                XmlGMonthDay xmlGMonthDay = (XmlGMonthDay) schemaType.getFacet(4);
                gDateValue = xmlGMonthDay != null ? xmlGMonthDay.getGDateValue() : null;
                XmlGMonthDay xmlGMonthDay2 = (XmlGMonthDay) schemaType.getFacet(3);
                if (xmlGMonthDay2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGMonthDay2.getGDateValue()) <= 0)) {
                    gDateValue = xmlGMonthDay2.getGDateValue();
                }
                XmlGMonthDay xmlGMonthDay3 = (XmlGMonthDay) schemaType.getFacet(5);
                gDateValue = xmlGMonthDay3 != null ? xmlGMonthDay3.getGDateValue() : null;
                XmlGMonthDay xmlGMonthDay4 = (XmlGMonthDay) schemaType.getFacet(6);
                if (xmlGMonthDay4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGMonthDay4.getGDateValue()) >= 0)) {
                    gDateValue = xmlGMonthDay4.getGDateValue();
                }
                GDate gDate222222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate222222;
                break;
            case 20:
                XmlGDay xmlGDay = (XmlGDay) schemaType.getFacet(4);
                gDateValue = xmlGDay != null ? xmlGDay.getGDateValue() : null;
                XmlGDay xmlGDay2 = (XmlGDay) schemaType.getFacet(3);
                if (xmlGDay2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGDay2.getGDateValue()) <= 0)) {
                    gDateValue = xmlGDay2.getGDateValue();
                }
                XmlGDay xmlGDay3 = (XmlGDay) schemaType.getFacet(5);
                gDateValue = xmlGDay3 != null ? xmlGDay3.getGDateValue() : null;
                XmlGDay xmlGDay4 = (XmlGDay) schemaType.getFacet(6);
                if (xmlGDay4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGDay4.getGDateValue()) >= 0)) {
                    gDateValue = xmlGDay4.getGDateValue();
                }
                GDate gDate2222222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate2222222;
                break;
            case 21:
                XmlGMonth xmlGMonth = (XmlGMonth) schemaType.getFacet(4);
                gDateValue = xmlGMonth != null ? xmlGMonth.getGDateValue() : null;
                XmlGMonth xmlGMonth2 = (XmlGMonth) schemaType.getFacet(3);
                if (xmlGMonth2 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGMonth2.getGDateValue()) <= 0)) {
                    gDateValue = xmlGMonth2.getGDateValue();
                }
                XmlGMonth xmlGMonth3 = (XmlGMonth) schemaType.getFacet(5);
                gDateValue = xmlGMonth3 != null ? xmlGMonth3.getGDateValue() : null;
                XmlGMonth xmlGMonth4 = (XmlGMonth) schemaType.getFacet(6);
                if (xmlGMonth4 != null && (gDateValue == null || gDateValue.compareToGDate(xmlGMonth4.getGDateValue()) >= 0)) {
                    gDateValue = xmlGMonth4.getGDateValue();
                }
                GDate gDate22222222 = gDateValue;
                gDateValue = gDateValue;
                gDate = gDate22222222;
                break;
            default:
                gDate = null;
                break;
        }
        if (gDateValue == null || gDate != null) {
            if (gDateValue != null || gDate == null) {
                if (gDateValue != null && gDate != null && (gDateValue.compareToGDate(gDateBuilder2) >= 0 || gDate.compareToGDate(gDateBuilder2) <= 0)) {
                    XmlCalendar calendar = gDateValue.getCalendar();
                    XmlCalendar calendar2 = gDate.getCalendar();
                    calendar.add(11, 1);
                    if (calendar.after(calendar2)) {
                        calendar.add(11, -1);
                        calendar.add(12, 1);
                        if (calendar.after(calendar2)) {
                            calendar.add(12, -1);
                            calendar.add(13, 1);
                            if (calendar.after(calendar2)) {
                                calendar.add(13, -1);
                                calendar.add(14, 1);
                                if (calendar.after(calendar2)) {
                                    calendar.add(14, -1);
                                }
                            }
                        }
                    }
                    gDateBuilder = new GDateBuilder(calendar);
                    gDateBuilder2 = gDateBuilder;
                }
            } else if (gDate.compareToGDate(gDateBuilder2) <= 0) {
                XmlCalendar calendar3 = gDateBuilder2.getCalendar();
                calendar3.add(11, 0 - pick(8));
                gDateBuilder = new GDateBuilder(calendar3);
                gDateBuilder2 = gDateBuilder;
            }
        } else if (gDateValue.compareToGDate(gDateBuilder2) >= 0) {
            XmlCalendar calendar4 = gDateBuilder2.getCalendar();
            calendar4.add(11, pick(8));
            gDateBuilder = new GDateBuilder(calendar4);
            gDateBuilder2 = gDateBuilder;
        }
        gDateBuilder2.setBuiltinTypeCode(schemaType.getPrimitiveType().getBuiltinTypeCode());
        if (pick(2) == 0) {
            gDateBuilder2.clearTimeZone();
        }
        return gDateBuilder2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String formatDecimal(String str, SchemaType schemaType) {
        boolean z4;
        boolean z7;
        int iIntValue;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2 = new BigDecimal(str);
        XmlDecimal xmlDecimal = (XmlDecimal) schemaType.getFacet(4);
        BigDecimal bigDecimalValue = xmlDecimal != null ? xmlDecimal.getBigDecimalValue() : null;
        XmlDecimal xmlDecimal2 = (XmlDecimal) schemaType.getFacet(5);
        BigDecimal bigDecimalValue2 = xmlDecimal2 != null ? xmlDecimal2.getBigDecimalValue() : null;
        XmlDecimal xmlDecimal3 = (XmlDecimal) schemaType.getFacet(3);
        if (xmlDecimal3 != null) {
            BigDecimal bigDecimalValue3 = xmlDecimal3.getBigDecimalValue();
            if (bigDecimalValue == null || bigDecimalValue.compareTo(bigDecimalValue3) < 0) {
                bigDecimalValue = bigDecimalValue3;
                z4 = false;
            } else {
                z4 = true;
            }
        }
        XmlDecimal xmlDecimal4 = (XmlDecimal) schemaType.getFacet(6);
        if (xmlDecimal4 != null) {
            BigDecimal bigDecimalValue4 = xmlDecimal4.getBigDecimalValue();
            if (bigDecimalValue2 == null || bigDecimalValue2.compareTo(bigDecimalValue4) > 0) {
                bigDecimalValue2 = bigDecimalValue4;
                z7 = false;
            } else {
                z7 = true;
            }
        }
        XmlDecimal xmlDecimal5 = (XmlDecimal) schemaType.getFacet(7);
        int iIntValue2 = -1;
        if (xmlDecimal5 != null) {
            iIntValue = xmlDecimal5.getBigDecimalValue().intValue();
            StringBuffer stringBuffer = new StringBuffer(iIntValue);
            for (int i10 = 0; i10 < iIntValue; i10++) {
                stringBuffer.append('9');
            }
            BigDecimal bigDecimal3 = new BigDecimal(stringBuffer.toString());
            if (bigDecimalValue2 != null && bigDecimalValue2.compareTo(bigDecimal3) > 0) {
                z7 = true;
                bigDecimalValue2 = bigDecimal3;
            }
            BigDecimal bigDecimalNegate = bigDecimal3.negate();
            if (bigDecimalValue != null && bigDecimalValue.compareTo(bigDecimalNegate) < 0) {
                z4 = true;
                bigDecimalValue = bigDecimalNegate;
            }
        } else {
            iIntValue = -1;
        }
        int iCompareTo = bigDecimalValue == null ? 1 : bigDecimal2.compareTo(bigDecimalValue);
        int iCompareTo2 = bigDecimalValue2 == null ? -1 : bigDecimal2.compareTo(bigDecimalValue2);
        boolean z10 = iCompareTo > 0 || (iCompareTo == 0 && z4);
        boolean z11 = iCompareTo2 < 0 || (iCompareTo2 == 0 && z7);
        XmlDecimal xmlDecimal6 = (XmlDecimal) schemaType.getFacet(8);
        if (xmlDecimal6 != null && (iIntValue2 = xmlDecimal6.getBigDecimalValue().intValue()) > 0) {
            StringBuffer stringBuffer2 = new StringBuffer("0.");
            for (int i11 = 1; i11 < iIntValue2; i11++) {
                stringBuffer2.append('0');
            }
            stringBuffer2.append('1');
            bigDecimal = new BigDecimal(stringBuffer2.toString());
        } else {
            bigDecimal = new BigDecimal(1.0d);
        }
        if (!z10 || !z11) {
            if (z10 && !z11) {
                bigDecimal2 = z7 ? bigDecimalValue2 : bigDecimalValue2.subtract(bigDecimal);
            } else if (!z10 && z11) {
                bigDecimal2 = z4 ? bigDecimalValue : bigDecimalValue.add(bigDecimal);
            }
        }
        BigDecimal bigDecimal4 = new BigDecimal(BigInteger.ONE);
        BigDecimal bigDecimalMovePointLeft = bigDecimal2;
        int i12 = 0;
        while (bigDecimalMovePointLeft.abs().compareTo(bigDecimal4) >= 0) {
            bigDecimalMovePointLeft = bigDecimalMovePointLeft.movePointLeft(1);
            i12++;
        }
        if (iIntValue2 > 0) {
            if (iIntValue >= 0) {
                bigDecimal2.setScale(Math.max(iIntValue2, iIntValue - i12));
            } else {
                bigDecimal2.setScale(iIntValue2);
            }
        } else if (iIntValue2 == 0) {
            bigDecimal2.setScale(0);
        }
        return bigDecimal2.toString();
    }

    private String formatDuration(SchemaType schemaType) {
        XmlDuration xmlDuration = (XmlDuration) schemaType.getFacet(4);
        GDuration gDurationValue = xmlDuration != null ? xmlDuration.getGDurationValue() : null;
        XmlDuration xmlDuration2 = (XmlDuration) schemaType.getFacet(5);
        GDuration gDurationValue2 = xmlDuration2 != null ? xmlDuration2.getGDurationValue() : null;
        XmlDuration xmlDuration3 = (XmlDuration) schemaType.getFacet(3);
        GDuration gDurationValue3 = xmlDuration3 != null ? xmlDuration3.getGDurationValue() : null;
        XmlDuration xmlDuration4 = (XmlDuration) schemaType.getFacet(6);
        GDuration gDurationValue4 = xmlDuration4 != null ? xmlDuration4.getGDurationValue() : null;
        GDurationBuilder gDurationBuilder = new GDurationBuilder();
        gDurationBuilder.setSecond(pick(800000));
        gDurationBuilder.setMonth(pick(20));
        if (gDurationValue != null) {
            if (gDurationBuilder.getYear() < gDurationValue.getYear()) {
                gDurationBuilder.setYear(gDurationValue.getYear());
            }
            if (gDurationBuilder.getMonth() < gDurationValue.getMonth()) {
                gDurationBuilder.setMonth(gDurationValue.getMonth());
            }
            if (gDurationBuilder.getDay() < gDurationValue.getDay()) {
                gDurationBuilder.setDay(gDurationValue.getDay());
            }
            if (gDurationBuilder.getHour() < gDurationValue.getHour()) {
                gDurationBuilder.setHour(gDurationValue.getHour());
            }
            if (gDurationBuilder.getMinute() < gDurationValue.getMinute()) {
                gDurationBuilder.setMinute(gDurationValue.getMinute());
            }
            if (gDurationBuilder.getSecond() < gDurationValue.getSecond()) {
                gDurationBuilder.setSecond(gDurationValue.getSecond());
            }
            if (gDurationBuilder.getFraction().compareTo(gDurationValue.getFraction()) < 0) {
                gDurationBuilder.setFraction(gDurationValue.getFraction());
            }
        }
        if (gDurationValue2 != null) {
            if (gDurationBuilder.getYear() > gDurationValue2.getYear()) {
                gDurationBuilder.setYear(gDurationValue2.getYear());
            }
            if (gDurationBuilder.getMonth() > gDurationValue2.getMonth()) {
                gDurationBuilder.setMonth(gDurationValue2.getMonth());
            }
            if (gDurationBuilder.getDay() > gDurationValue2.getDay()) {
                gDurationBuilder.setDay(gDurationValue2.getDay());
            }
            if (gDurationBuilder.getHour() > gDurationValue2.getHour()) {
                gDurationBuilder.setHour(gDurationValue2.getHour());
            }
            if (gDurationBuilder.getMinute() > gDurationValue2.getMinute()) {
                gDurationBuilder.setMinute(gDurationValue2.getMinute());
            }
            if (gDurationBuilder.getSecond() > gDurationValue2.getSecond()) {
                gDurationBuilder.setSecond(gDurationValue2.getSecond());
            }
            if (gDurationBuilder.getFraction().compareTo(gDurationValue2.getFraction()) > 0) {
                gDurationBuilder.setFraction(gDurationValue2.getFraction());
            }
        }
        if (gDurationValue3 != null) {
            if (gDurationBuilder.getYear() <= gDurationValue3.getYear()) {
                gDurationBuilder.setYear(gDurationValue3.getYear() + 1);
            }
            if (gDurationBuilder.getMonth() <= gDurationValue3.getMonth()) {
                gDurationBuilder.setMonth(gDurationValue3.getMonth() + 1);
            }
            if (gDurationBuilder.getDay() <= gDurationValue3.getDay()) {
                gDurationBuilder.setDay(gDurationValue3.getDay() + 1);
            }
            if (gDurationBuilder.getHour() <= gDurationValue3.getHour()) {
                gDurationBuilder.setHour(gDurationValue3.getHour() + 1);
            }
            if (gDurationBuilder.getMinute() <= gDurationValue3.getMinute()) {
                gDurationBuilder.setMinute(gDurationValue3.getMinute() + 1);
            }
            if (gDurationBuilder.getSecond() <= gDurationValue3.getSecond()) {
                gDurationBuilder.setSecond(gDurationValue3.getSecond() + 1);
            }
            if (gDurationBuilder.getFraction().compareTo(gDurationValue3.getFraction()) <= 0) {
                gDurationBuilder.setFraction(gDurationValue3.getFraction().add(new BigDecimal(0.001d)));
            }
        }
        if (gDurationValue4 != null) {
            if (gDurationBuilder.getYear() > gDurationValue4.getYear()) {
                gDurationBuilder.setYear(gDurationValue4.getYear());
            }
            if (gDurationBuilder.getMonth() > gDurationValue4.getMonth()) {
                gDurationBuilder.setMonth(gDurationValue4.getMonth());
            }
            if (gDurationBuilder.getDay() > gDurationValue4.getDay()) {
                gDurationBuilder.setDay(gDurationValue4.getDay());
            }
            if (gDurationBuilder.getHour() > gDurationValue4.getHour()) {
                gDurationBuilder.setHour(gDurationValue4.getHour());
            }
            if (gDurationBuilder.getMinute() > gDurationValue4.getMinute()) {
                gDurationBuilder.setMinute(gDurationValue4.getMinute());
            }
            if (gDurationBuilder.getSecond() > gDurationValue4.getSecond()) {
                gDurationBuilder.setSecond(gDurationValue4.getSecond());
            }
            if (gDurationBuilder.getFraction().compareTo(gDurationValue4.getFraction()) > 0) {
                gDurationBuilder.setFraction(gDurationValue4.getFraction());
            }
        }
        gDurationBuilder.normalize();
        return gDurationBuilder.toString();
    }

    private static final String formatQName(XmlCursor xmlCursor, QName qName) {
        XmlCursor xmlCursorNewCursor = xmlCursor.newCursor();
        xmlCursorNewCursor.toParent();
        String strPrefixForNamespace = xmlCursorNewCursor.prefixForNamespace(qName.getNamespaceURI());
        xmlCursorNewCursor.dispose();
        if (strPrefixForNamespace == null || strPrefixForNamespace.length() == 0) {
            return qName.getLocalPart();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strPrefixForNamespace);
        stringBuffer.append(":");
        stringBuffer.append(qName.getLocalPart());
        return stringBuffer.toString();
    }

    private String formatToLength(String str, SchemaType schemaType) {
        int intValue;
        try {
            SimpleValue simpleValue = (SimpleValue) schemaType.getFacet(0);
            if (simpleValue == null) {
                simpleValue = (SimpleValue) schemaType.getFacet(1);
            }
            if (simpleValue != null) {
                int intValue2 = simpleValue.getIntValue();
                while (str.length() < intValue2) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    stringBuffer.append(str);
                    str = stringBuffer.toString();
                }
            }
            SimpleValue simpleValue2 = (SimpleValue) schemaType.getFacet(0);
            if (simpleValue2 == null) {
                simpleValue2 = (SimpleValue) schemaType.getFacet(2);
            }
            return (simpleValue2 == null || str.length() <= (intValue = simpleValue2.getIntValue())) ? str : str.substring(0, intValue);
        } catch (Exception unused) {
            return str;
        }
    }

    private static QName getClosestName(SchemaType schemaType) {
        while (schemaType.getName() == null) {
            schemaType = schemaType.getBaseType();
        }
        return schemaType.getName();
    }

    private String getItemNameOrType(SchemaParticle schemaParticle, XmlCursor xmlCursor) {
        if (schemaParticle.getParticleType() != 4) {
            return printParticleType(schemaParticle.getParticleType());
        }
        StringBuffer stringBuffer = new StringBuffer("Element (");
        stringBuffer.append(schemaParticle.getName().getLocalPart());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    private void moveToken(int i10, XmlCursor xmlCursor) {
        for (int i11 = 0; i11 < Math.abs(i10); i11++) {
            if (i10 < 0) {
                xmlCursor.toPrevToken();
            } else {
                xmlCursor.toNextToken();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int pick(int i10) {
        return this._picker.nextInt(i10);
    }

    private String pickDigits(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(Integer.toString(pick(10)));
            i10 = i11;
        }
    }

    private int pickLength(SchemaType schemaType) {
        XmlInteger xmlInteger = (XmlInteger) schemaType.getFacet(0);
        if (xmlInteger != null) {
            return xmlInteger.getBigIntegerValue().intValue();
        }
        XmlInteger xmlInteger2 = (XmlInteger) schemaType.getFacet(1);
        XmlInteger xmlInteger3 = (XmlInteger) schemaType.getFacet(2);
        int iIntValue = xmlInteger2 != null ? xmlInteger2.getBigIntegerValue().intValue() : 0;
        int iIntValue2 = xmlInteger3 == null ? Integer.MAX_VALUE : xmlInteger3.getBigIntegerValue().intValue();
        int i10 = (iIntValue != 0 || iIntValue2 < 1) ? iIntValue : 1;
        int i11 = i10 + 2;
        if (iIntValue2 > i11) {
            iIntValue2 = i11;
        }
        if (iIntValue2 < i10) {
            iIntValue2 = i10;
        }
        return i10 + pick(iIntValue2 - i10);
    }

    private String printParticleType(int i10) {
        StringBuffer stringBuffer = new StringBuffer("Schema Particle Type: ");
        if (i10 == 1) {
            stringBuffer.append("ALL\n");
        } else if (i10 == 2) {
            stringBuffer.append("CHOICE\n");
        } else if (i10 == 3) {
            stringBuffer.append("SEQUENCE\n");
        } else if (i10 == 4) {
            stringBuffer.append("ELEMENT\n");
        } else if (i10 != 5) {
            stringBuffer.append("Schema Particle Type Unknown");
        } else {
            stringBuffer.append("WILDCARD\n");
        }
        return stringBuffer.toString();
    }

    private void processAll(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
        for (int i10 = 0; i10 < particleChildren.length; i10++) {
            processParticle(particleChildren[i10], xmlCursor, z4);
            if (z4 && i10 < particleChildren.length - 1) {
                xmlCursor.insertChars(pick(WORDS));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void processAttributes(SchemaType schemaType, XmlCursor xmlCursor) {
        QName name;
        if (this._soapEnc && (name = schemaType.getName()) != null) {
            xmlCursor.insertAttributeWithValue(XSI_TYPE, formatQName(xmlCursor, name));
        }
        for (SchemaProperty schemaProperty : schemaType.getAttributeProperties()) {
            if (!this._soapEnc) {
                String defaultText = schemaProperty.getDefaultText();
                QName name2 = schemaProperty.getName();
                if (defaultText == null) {
                    defaultText = sampleDataForSimpleType(schemaProperty.getType());
                }
                xmlCursor.insertAttributeWithValue(name2, defaultText);
            } else if (!SKIPPED_SOAP_ATTRS.contains(schemaProperty.getName())) {
                if (ENC_ARRAYTYPE.equals(schemaProperty.getName())) {
                    SOAPArrayType wSDLArrayType = ((SchemaWSDLArrayType) schemaType.getAttributeModel().getAttribute(schemaProperty.getName())).getWSDLArrayType();
                    if (wSDLArrayType != null) {
                        QName name3 = schemaProperty.getName();
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append(formatQName(xmlCursor, wSDLArrayType.getQName()));
                        stringBuffer.append(wSDLArrayType.soap11DimensionString());
                        xmlCursor.insertAttributeWithValue(name3, stringBuffer.toString());
                    }
                }
            }
        }
    }

    private void processChoice(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
        StringBuffer stringBuffer = new StringBuffer("You have a CHOICE of the next ");
        stringBuffer.append(String.valueOf(particleChildren.length));
        stringBuffer.append(" items at this level");
        xmlCursor.insertComment(stringBuffer.toString());
        for (SchemaParticle schemaParticle2 : particleChildren) {
            processParticle(schemaParticle2, xmlCursor, z4);
        }
    }

    private void processElement(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        SchemaLocalElement schemaLocalElement = (SchemaLocalElement) schemaParticle;
        if (this._soapEnc) {
            xmlCursor.insertElement(schemaLocalElement.getName().getLocalPart());
        } else {
            xmlCursor.insertElement(schemaLocalElement.getName().getLocalPart(), schemaLocalElement.getName().getNamespaceURI());
        }
        this._nElements++;
        xmlCursor.toPrevToken();
        createSampleForType(schemaLocalElement.getType(), xmlCursor);
        xmlCursor.toNextToken();
    }

    private void processParticle(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        int iDetermineMinMaxForSample = determineMinMaxForSample(schemaParticle, xmlCursor);
        while (true) {
            int i10 = iDetermineMinMaxForSample - 1;
            if (iDetermineMinMaxForSample <= 0) {
                return;
            }
            int particleType = schemaParticle.getParticleType();
            if (particleType == 1) {
                processAll(schemaParticle, xmlCursor, z4);
            } else if (particleType == 2) {
                processChoice(schemaParticle, xmlCursor, z4);
            } else if (particleType == 3) {
                processSequence(schemaParticle, xmlCursor, z4);
            } else if (particleType == 4) {
                processElement(schemaParticle, xmlCursor, z4);
            } else if (particleType == 5) {
                processWildCard(schemaParticle, xmlCursor, z4);
            }
            iDetermineMinMaxForSample = i10;
        }
    }

    private void processSequence(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
        for (int i10 = 0; i10 < particleChildren.length; i10++) {
            processParticle(particleChildren[i10], xmlCursor, z4);
            if (z4 && i10 < particleChildren.length - 1) {
                xmlCursor.insertChars(pick(WORDS));
            }
        }
    }

    private void processSimpleType(SchemaType schemaType, XmlCursor xmlCursor) {
        xmlCursor.insertChars(sampleDataForSimpleType(schemaType));
    }

    private void processWildCard(SchemaParticle schemaParticle, XmlCursor xmlCursor, boolean z4) {
        xmlCursor.insertComment("You may enter ANY elements at this point");
        xmlCursor.insertElement("AnyElement");
    }

    private String sampleDataForSimpleType(SchemaType schemaType) {
        if (XmlObject.type.equals(schemaType)) {
            return "anyType";
        }
        if (XmlAnySimpleType.type.equals(schemaType)) {
            return "anySimpleType";
        }
        if (schemaType.getSimpleVariety() == 3) {
            SchemaType listItemType = schemaType.getListItemType();
            StringBuffer stringBuffer = new StringBuffer();
            int iPickLength = pickLength(schemaType);
            if (iPickLength > 0) {
                stringBuffer.append(sampleDataForSimpleType(listItemType));
            }
            for (int i10 = 1; i10 < iPickLength; i10++) {
                stringBuffer.append(' ');
                stringBuffer.append(sampleDataForSimpleType(listItemType));
            }
            return stringBuffer.toString();
        }
        if (schemaType.getSimpleVariety() == 2) {
            SchemaType[] unionConstituentTypes = schemaType.getUnionConstituentTypes();
            return unionConstituentTypes.length == 0 ? "" : sampleDataForSimpleType(unionConstituentTypes[pick(unionConstituentTypes.length)]);
        }
        XmlAnySimpleType[] enumerationValues = schemaType.getEnumerationValues();
        if (enumerationValues != null && enumerationValues.length > 0) {
            return enumerationValues[pick(enumerationValues.length)].getStringValue();
        }
        switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
            case 1:
            case 2:
                return "anything";
            case 3:
                return pick(2) == 0 ? com.xiaomi.onetrack.util.a.f20365i : "false";
            case 4:
                try {
                    return new String(Base64.encode(formatToLength(pick(WORDS), schemaType).getBytes("utf-8")));
                } catch (UnsupportedEncodingException unused) {
                    return null;
                }
            case 5:
                return HexBin.encode(formatToLength(pick(WORDS), schemaType));
            case 6:
                StringBuffer stringBuffer2 = new StringBuffer("http://www.");
                stringBuffer2.append(pick(DNS1));
                stringBuffer2.append(".");
                stringBuffer2.append(pick(DNS2));
                stringBuffer2.append("/");
                String[] strArr = WORDS;
                stringBuffer2.append(pick(strArr));
                stringBuffer2.append("/");
                stringBuffer2.append(pick(strArr));
                return formatToLength(stringBuffer2.toString(), schemaType);
            case 7:
                return formatToLength("qname", schemaType);
            case 8:
                return formatToLength("notation", schemaType);
            case 9:
                return "1.5E2";
            case 10:
                return "1.051732E7";
            case 11:
                switch (closestBuiltin(schemaType).getBuiltinTypeCode()) {
                    case 22:
                        return formatDecimal("100", schemaType);
                    case 23:
                        return formatDecimal("10", schemaType);
                    case 24:
                        return formatDecimal(ExifInterface.GPS_MEASUREMENT_3D, schemaType);
                    case 25:
                        return formatDecimal(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, schemaType);
                    case 26:
                        return formatDecimal(ExifInterface.GPS_MEASUREMENT_2D, schemaType);
                    case 27:
                        return formatDecimal("-200", schemaType);
                    case 28:
                        return formatDecimal("-201", schemaType);
                    case 29:
                        return formatDecimal("200", schemaType);
                    case 30:
                        return formatDecimal("201", schemaType);
                    case 31:
                        return formatDecimal("11", schemaType);
                    case 32:
                        return formatDecimal("7", schemaType);
                    case 33:
                        return formatDecimal("5", schemaType);
                    case 34:
                        return formatDecimal("6", schemaType);
                    default:
                        return formatDecimal("1000.00", schemaType);
                }
            case 12:
                int builtinTypeCode = closestBuiltin(schemaType).getBuiltinTypeCode();
                String str = TypedValues.Custom.S_STRING;
                if (builtinTypeCode != 12 && builtinTypeCode != 35 && builtinTypeCode == 36) {
                    str = "token";
                }
                return formatToLength(str, schemaType);
            case 13:
                return formatDuration(schemaType);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return formatDate(schemaType);
            default:
                return "";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private String pick(String[] strArr) {
        return strArr[pick(strArr.length)];
    }

    private String pick(String[] strArr, int i10) {
        if (i10 <= 0) {
            return "";
        }
        int iPick = pick(strArr.length);
        StringBuffer stringBuffer = new StringBuffer(strArr[iPick]);
        while (true) {
            int i11 = i10 - 1;
            if (i10 > 0) {
                iPick++;
                if (iPick >= strArr.length) {
                    iPick = 0;
                }
                stringBuffer.append(' ');
                stringBuffer.append(strArr[iPick]);
                i10 = i11;
            } else {
                return stringBuffer.toString();
            }
        }
    }

    private void createSampleForType(SchemaType schemaType, XmlCursor xmlCursor) {
        if (this._typeStack.contains(schemaType)) {
            return;
        }
        this._typeStack.add(schemaType);
        try {
            if (!schemaType.isSimpleType() && !schemaType.isURType()) {
                processAttributes(schemaType, xmlCursor);
                int contentType = schemaType.getContentType();
                if (contentType == 2) {
                    processSimpleType(schemaType, xmlCursor);
                } else if (contentType != 3) {
                    if (contentType == 4) {
                        StringBuffer stringBuffer = new StringBuffer();
                        String[] strArr = WORDS;
                        stringBuffer.append(pick(strArr));
                        stringBuffer.append(" ");
                        xmlCursor.insertChars(stringBuffer.toString());
                        if (schemaType.getContentModel() != null) {
                            processParticle(schemaType.getContentModel(), xmlCursor, true);
                        }
                        xmlCursor.insertChars(pick(strArr));
                    }
                } else if (schemaType.getContentModel() != null) {
                    processParticle(schemaType.getContentModel(), xmlCursor, false);
                }
                return;
            }
            processSimpleType(schemaType, xmlCursor);
            ArrayList arrayList = this._typeStack;
            arrayList.remove(arrayList.size() - 1);
        } finally {
            ArrayList arrayList2 = this._typeStack;
            arrayList2.remove(arrayList2.size() - 1);
        }
    }
}
