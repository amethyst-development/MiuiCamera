package org.apache.poi;

import A.C0644w3;
import java.math.BigDecimal;
import java.util.Date;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.openxmlformats.schemas.officeDocument.x2006.customProperties.CTProperty;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTProperties;

/* JADX INFO: loaded from: classes7.dex */
public class POIXMLPropertiesTextExtractor extends POIXMLTextExtractor {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public POIXMLPropertiesTextExtractor(POIXMLDocument pOIXMLDocument) {
        super(pOIXMLDocument);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendIfPresent(StringBuffer stringBuffer, String str, boolean z4) {
        appendIfPresent(stringBuffer, str, Boolean.toString(z4));
    }

    public String getCorePropertiesText() {
        StringBuffer stringBuffer = new StringBuffer();
        PackagePropertiesPart underlyingProperties = getDocument().getProperties().getCoreProperties().getUnderlyingProperties();
        appendIfPresent(stringBuffer, "Category", underlyingProperties.getCategoryProperty().getValue());
        appendIfPresent(stringBuffer, "Category", underlyingProperties.getCategoryProperty().getValue());
        appendIfPresent(stringBuffer, "ContentStatus", underlyingProperties.getContentStatusProperty().getValue());
        appendIfPresent(stringBuffer, "ContentType", underlyingProperties.getContentTypeProperty().getValue());
        appendIfPresent(stringBuffer, "Created", underlyingProperties.getCreatedProperty().getValue());
        appendIfPresent(stringBuffer, "CreatedString", underlyingProperties.getCreatedPropertyString());
        appendIfPresent(stringBuffer, "Creator", underlyingProperties.getCreatorProperty().getValue());
        appendIfPresent(stringBuffer, "Description", underlyingProperties.getDescriptionProperty().getValue());
        appendIfPresent(stringBuffer, "Identifier", underlyingProperties.getIdentifierProperty().getValue());
        appendIfPresent(stringBuffer, "Keywords", underlyingProperties.getKeywordsProperty().getValue());
        appendIfPresent(stringBuffer, "Language", underlyingProperties.getLanguageProperty().getValue());
        appendIfPresent(stringBuffer, "LastModifiedBy", underlyingProperties.getLastModifiedByProperty().getValue());
        appendIfPresent(stringBuffer, "LastPrinted", underlyingProperties.getLastPrintedProperty().getValue());
        appendIfPresent(stringBuffer, "LastPrintedString", underlyingProperties.getLastPrintedPropertyString());
        appendIfPresent(stringBuffer, "Modified", underlyingProperties.getModifiedProperty().getValue());
        appendIfPresent(stringBuffer, "ModifiedString", underlyingProperties.getModifiedPropertyString());
        appendIfPresent(stringBuffer, "Revision", underlyingProperties.getRevisionProperty().getValue());
        appendIfPresent(stringBuffer, "Subject", underlyingProperties.getSubjectProperty().getValue());
        appendIfPresent(stringBuffer, "Title", underlyingProperties.getTitleProperty().getValue());
        appendIfPresent(stringBuffer, "Version", underlyingProperties.getVersionProperty().getValue());
        return stringBuffer.toString();
    }

    public String getCustomPropertiesText() {
        String plainString;
        StringBuffer stringBuffer = new StringBuffer();
        for (CTProperty cTProperty : getDocument().getProperties().getCustomProperties().getUnderlyingProperties().getPropertyList()) {
            if (cTProperty.isSetLpwstr()) {
                plainString = cTProperty.getLpwstr();
            } else if (cTProperty.isSetLpstr()) {
                plainString = cTProperty.getLpstr();
            } else if (cTProperty.isSetDate()) {
                plainString = cTProperty.getDate().toString();
            } else if (cTProperty.isSetFiletime()) {
                plainString = cTProperty.getFiletime().toString();
            } else if (cTProperty.isSetBool()) {
                plainString = Boolean.toString(cTProperty.getBool());
            } else if (cTProperty.isSetI1()) {
                plainString = Integer.toString(cTProperty.getI1());
            } else if (cTProperty.isSetI2()) {
                plainString = Integer.toString(cTProperty.getI2());
            } else if (cTProperty.isSetI4()) {
                plainString = Integer.toString(cTProperty.getI4());
            } else if (cTProperty.isSetI8()) {
                plainString = Long.toString(cTProperty.getI8());
            } else if (cTProperty.isSetInt()) {
                plainString = Integer.toString(cTProperty.getInt());
            } else if (cTProperty.isSetUi1()) {
                plainString = Integer.toString(cTProperty.getUi1());
            } else if (cTProperty.isSetUi2()) {
                plainString = Integer.toString(cTProperty.getUi2());
            } else if (cTProperty.isSetUi4()) {
                plainString = Long.toString(cTProperty.getUi4());
            } else if (cTProperty.isSetUi8()) {
                plainString = cTProperty.getUi8().toString();
            } else if (cTProperty.isSetUint()) {
                plainString = Long.toString(cTProperty.getUint());
            } else if (cTProperty.isSetR4()) {
                plainString = Float.toString(cTProperty.getR4());
            } else if (cTProperty.isSetR8()) {
                plainString = Double.toString(cTProperty.getR8());
            } else if (cTProperty.isSetDecimal()) {
                BigDecimal decimal = cTProperty.getDecimal();
                plainString = decimal == null ? null : decimal.toPlainString();
            } else {
                if (!cTProperty.isSetArray() && !cTProperty.isSetVector() && !cTProperty.isSetBlob() && !cTProperty.isSetOblob() && !cTProperty.isSetStream() && !cTProperty.isSetOstream() && !cTProperty.isSetVstream() && !cTProperty.isSetStorage()) {
                    cTProperty.isSetOstorage();
                }
                plainString = "(not implemented!)";
            }
            stringBuffer.append(cTProperty.getName() + " = " + plainString + "\n");
        }
        return stringBuffer.toString();
    }

    public String getExtendedPropertiesText() {
        StringBuffer stringBuffer = new StringBuffer();
        CTProperties underlyingProperties = getDocument().getProperties().getExtendedProperties().getUnderlyingProperties();
        appendIfPresent(stringBuffer, "Application", underlyingProperties.getApplication());
        appendIfPresent(stringBuffer, "AppVersion", underlyingProperties.getAppVersion());
        appendIfPresent(stringBuffer, "Characters", underlyingProperties.getCharacters());
        appendIfPresent(stringBuffer, "CharactersWithSpaces", underlyingProperties.getCharactersWithSpaces());
        appendIfPresent(stringBuffer, "Company", underlyingProperties.getCompany());
        appendIfPresent(stringBuffer, "HyperlinkBase", underlyingProperties.getHyperlinkBase());
        appendIfPresent(stringBuffer, "HyperlinksChanged", underlyingProperties.getHyperlinksChanged());
        appendIfPresent(stringBuffer, "Lines", underlyingProperties.getLines());
        appendIfPresent(stringBuffer, "LinksUpToDate", underlyingProperties.getLinksUpToDate());
        appendIfPresent(stringBuffer, "Manager", underlyingProperties.getManager());
        appendIfPresent(stringBuffer, "Pages", underlyingProperties.getPages());
        appendIfPresent(stringBuffer, "Paragraphs", underlyingProperties.getParagraphs());
        appendIfPresent(stringBuffer, "PresentationFormat", underlyingProperties.getPresentationFormat());
        appendIfPresent(stringBuffer, "Template", underlyingProperties.getTemplate());
        appendIfPresent(stringBuffer, "TotalTime", underlyingProperties.getTotalTime());
        return stringBuffer.toString();
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        try {
            return getCorePropertiesText() + getExtendedPropertiesText() + getCustomPropertiesText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public POIXMLPropertiesTextExtractor(POIXMLTextExtractor pOIXMLTextExtractor) {
        super(pOIXMLTextExtractor.getDocument());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void appendIfPresent(StringBuffer stringBuffer, String str, int i10) {
        appendIfPresent(stringBuffer, str, Integer.toString(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getMetadataTextExtractor()Lorg/apache/poi/POITextExtractor; */
    @Override // org.apache.poi.POIXMLTextExtractor, org.apache.poi.POITextExtractor
    public POIXMLPropertiesTextExtractor getMetadataTextExtractor() {
        throw new IllegalStateException("You already have the Metadata Text Extractor, not recursing!");
    }

    private void appendIfPresent(StringBuffer stringBuffer, String str, Date date) {
        if (date == null) {
            return;
        }
        appendIfPresent(stringBuffer, str, date.toString());
    }

    private void appendIfPresent(StringBuffer stringBuffer, String str, String str2) {
        if (str2 == null) {
            return;
        }
        C0644w3.m(stringBuffer, str, " = ", str2, "\n");
    }
}
