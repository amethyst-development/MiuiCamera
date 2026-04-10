package org.openxmlformats.schemas.drawingml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STSystemColorVal;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTSystemColor extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSystemColor.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsystemcolor4525type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSystemColor newInstance() {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().newInstance(CTSystemColor.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSystemColor.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSystemColor parse(File file) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(file, CTSystemColor.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSystemColor newInstance(XmlOptions xmlOptions) {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().newInstance(CTSystemColor.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSystemColor.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSystemColor parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(file, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(inputStream, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(inputStream, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(Reader reader) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(reader, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(reader, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(String str) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(str, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(str, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(URL url) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(url, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(url, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSystemColor.type, xmlOptions);
        }

        public static CTSystemColor parse(Node node) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(node, CTSystemColor.type, (XmlOptions) null);
        }

        public static CTSystemColor parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSystemColor) XmlBeans.getContextTypeLoader().parse(node, CTSystemColor.type, xmlOptions);
        }
    }

    CTPositiveFixedPercentage addNewAlpha();

    CTPositivePercentage addNewAlphaMod();

    CTFixedPercentage addNewAlphaOff();

    CTPercentage addNewBlue();

    CTPercentage addNewBlueMod();

    CTPercentage addNewBlueOff();

    CTComplementTransform addNewComp();

    CTGammaTransform addNewGamma();

    CTGrayscaleTransform addNewGray();

    CTPercentage addNewGreen();

    CTPercentage addNewGreenMod();

    CTPercentage addNewGreenOff();

    CTPositiveFixedAngle addNewHue();

    CTPositivePercentage addNewHueMod();

    CTAngle addNewHueOff();

    CTInverseTransform addNewInv();

    CTInverseGammaTransform addNewInvGamma();

    CTPercentage addNewLum();

    CTPercentage addNewLumMod();

    CTPercentage addNewLumOff();

    CTPercentage addNewRed();

    CTPercentage addNewRedMod();

    CTPercentage addNewRedOff();

    CTPercentage addNewSat();

    CTPercentage addNewSatMod();

    CTPercentage addNewSatOff();

    CTPositiveFixedPercentage addNewShade();

    CTPositiveFixedPercentage addNewTint();

    CTPositiveFixedPercentage getAlphaArray(int i10);

    CTPositiveFixedPercentage[] getAlphaArray();

    List<CTPositiveFixedPercentage> getAlphaList();

    CTPositivePercentage getAlphaModArray(int i10);

    CTPositivePercentage[] getAlphaModArray();

    List<CTPositivePercentage> getAlphaModList();

    CTFixedPercentage getAlphaOffArray(int i10);

    CTFixedPercentage[] getAlphaOffArray();

    List<CTFixedPercentage> getAlphaOffList();

    CTPercentage getBlueArray(int i10);

    CTPercentage[] getBlueArray();

    List<CTPercentage> getBlueList();

    CTPercentage getBlueModArray(int i10);

    CTPercentage[] getBlueModArray();

    List<CTPercentage> getBlueModList();

    CTPercentage getBlueOffArray(int i10);

    CTPercentage[] getBlueOffArray();

    List<CTPercentage> getBlueOffList();

    CTComplementTransform getCompArray(int i10);

    CTComplementTransform[] getCompArray();

    List<CTComplementTransform> getCompList();

    CTGammaTransform getGammaArray(int i10);

    CTGammaTransform[] getGammaArray();

    List<CTGammaTransform> getGammaList();

    CTGrayscaleTransform getGrayArray(int i10);

    CTGrayscaleTransform[] getGrayArray();

    List<CTGrayscaleTransform> getGrayList();

    CTPercentage getGreenArray(int i10);

    CTPercentage[] getGreenArray();

    List<CTPercentage> getGreenList();

    CTPercentage getGreenModArray(int i10);

    CTPercentage[] getGreenModArray();

    List<CTPercentage> getGreenModList();

    CTPercentage getGreenOffArray(int i10);

    CTPercentage[] getGreenOffArray();

    List<CTPercentage> getGreenOffList();

    CTPositiveFixedAngle getHueArray(int i10);

    CTPositiveFixedAngle[] getHueArray();

    List<CTPositiveFixedAngle> getHueList();

    CTPositivePercentage getHueModArray(int i10);

    CTPositivePercentage[] getHueModArray();

    List<CTPositivePercentage> getHueModList();

    CTAngle getHueOffArray(int i10);

    CTAngle[] getHueOffArray();

    List<CTAngle> getHueOffList();

    CTInverseTransform getInvArray(int i10);

    CTInverseTransform[] getInvArray();

    CTInverseGammaTransform getInvGammaArray(int i10);

    CTInverseGammaTransform[] getInvGammaArray();

    List<CTInverseGammaTransform> getInvGammaList();

    List<CTInverseTransform> getInvList();

    byte[] getLastClr();

    CTPercentage getLumArray(int i10);

    CTPercentage[] getLumArray();

    List<CTPercentage> getLumList();

    CTPercentage getLumModArray(int i10);

    CTPercentage[] getLumModArray();

    List<CTPercentage> getLumModList();

    CTPercentage getLumOffArray(int i10);

    CTPercentage[] getLumOffArray();

    List<CTPercentage> getLumOffList();

    CTPercentage getRedArray(int i10);

    CTPercentage[] getRedArray();

    List<CTPercentage> getRedList();

    CTPercentage getRedModArray(int i10);

    CTPercentage[] getRedModArray();

    List<CTPercentage> getRedModList();

    CTPercentage getRedOffArray(int i10);

    CTPercentage[] getRedOffArray();

    List<CTPercentage> getRedOffList();

    CTPercentage getSatArray(int i10);

    CTPercentage[] getSatArray();

    List<CTPercentage> getSatList();

    CTPercentage getSatModArray(int i10);

    CTPercentage[] getSatModArray();

    List<CTPercentage> getSatModList();

    CTPercentage getSatOffArray(int i10);

    CTPercentage[] getSatOffArray();

    List<CTPercentage> getSatOffList();

    CTPositiveFixedPercentage getShadeArray(int i10);

    CTPositiveFixedPercentage[] getShadeArray();

    List<CTPositiveFixedPercentage> getShadeList();

    CTPositiveFixedPercentage getTintArray(int i10);

    CTPositiveFixedPercentage[] getTintArray();

    List<CTPositiveFixedPercentage> getTintList();

    STSystemColorVal.Enum getVal();

    CTPositiveFixedPercentage insertNewAlpha(int i10);

    CTPositivePercentage insertNewAlphaMod(int i10);

    CTFixedPercentage insertNewAlphaOff(int i10);

    CTPercentage insertNewBlue(int i10);

    CTPercentage insertNewBlueMod(int i10);

    CTPercentage insertNewBlueOff(int i10);

    CTComplementTransform insertNewComp(int i10);

    CTGammaTransform insertNewGamma(int i10);

    CTGrayscaleTransform insertNewGray(int i10);

    CTPercentage insertNewGreen(int i10);

    CTPercentage insertNewGreenMod(int i10);

    CTPercentage insertNewGreenOff(int i10);

    CTPositiveFixedAngle insertNewHue(int i10);

    CTPositivePercentage insertNewHueMod(int i10);

    CTAngle insertNewHueOff(int i10);

    CTInverseTransform insertNewInv(int i10);

    CTInverseGammaTransform insertNewInvGamma(int i10);

    CTPercentage insertNewLum(int i10);

    CTPercentage insertNewLumMod(int i10);

    CTPercentage insertNewLumOff(int i10);

    CTPercentage insertNewRed(int i10);

    CTPercentage insertNewRedMod(int i10);

    CTPercentage insertNewRedOff(int i10);

    CTPercentage insertNewSat(int i10);

    CTPercentage insertNewSatMod(int i10);

    CTPercentage insertNewSatOff(int i10);

    CTPositiveFixedPercentage insertNewShade(int i10);

    CTPositiveFixedPercentage insertNewTint(int i10);

    boolean isSetLastClr();

    void removeAlpha(int i10);

    void removeAlphaMod(int i10);

    void removeAlphaOff(int i10);

    void removeBlue(int i10);

    void removeBlueMod(int i10);

    void removeBlueOff(int i10);

    void removeComp(int i10);

    void removeGamma(int i10);

    void removeGray(int i10);

    void removeGreen(int i10);

    void removeGreenMod(int i10);

    void removeGreenOff(int i10);

    void removeHue(int i10);

    void removeHueMod(int i10);

    void removeHueOff(int i10);

    void removeInv(int i10);

    void removeInvGamma(int i10);

    void removeLum(int i10);

    void removeLumMod(int i10);

    void removeLumOff(int i10);

    void removeRed(int i10);

    void removeRedMod(int i10);

    void removeRedOff(int i10);

    void removeSat(int i10);

    void removeSatMod(int i10);

    void removeSatOff(int i10);

    void removeShade(int i10);

    void removeTint(int i10);

    void setAlphaArray(int i10, CTPositiveFixedPercentage cTPositiveFixedPercentage);

    void setAlphaArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArr);

    void setAlphaModArray(int i10, CTPositivePercentage cTPositivePercentage);

    void setAlphaModArray(CTPositivePercentage[] cTPositivePercentageArr);

    void setAlphaOffArray(int i10, CTFixedPercentage cTFixedPercentage);

    void setAlphaOffArray(CTFixedPercentage[] cTFixedPercentageArr);

    void setBlueArray(int i10, CTPercentage cTPercentage);

    void setBlueArray(CTPercentage[] cTPercentageArr);

    void setBlueModArray(int i10, CTPercentage cTPercentage);

    void setBlueModArray(CTPercentage[] cTPercentageArr);

    void setBlueOffArray(int i10, CTPercentage cTPercentage);

    void setBlueOffArray(CTPercentage[] cTPercentageArr);

    void setCompArray(int i10, CTComplementTransform cTComplementTransform);

    void setCompArray(CTComplementTransform[] cTComplementTransformArr);

    void setGammaArray(int i10, CTGammaTransform cTGammaTransform);

    void setGammaArray(CTGammaTransform[] cTGammaTransformArr);

    void setGrayArray(int i10, CTGrayscaleTransform cTGrayscaleTransform);

    void setGrayArray(CTGrayscaleTransform[] cTGrayscaleTransformArr);

    void setGreenArray(int i10, CTPercentage cTPercentage);

    void setGreenArray(CTPercentage[] cTPercentageArr);

    void setGreenModArray(int i10, CTPercentage cTPercentage);

    void setGreenModArray(CTPercentage[] cTPercentageArr);

    void setGreenOffArray(int i10, CTPercentage cTPercentage);

    void setGreenOffArray(CTPercentage[] cTPercentageArr);

    void setHueArray(int i10, CTPositiveFixedAngle cTPositiveFixedAngle);

    void setHueArray(CTPositiveFixedAngle[] cTPositiveFixedAngleArr);

    void setHueModArray(int i10, CTPositivePercentage cTPositivePercentage);

    void setHueModArray(CTPositivePercentage[] cTPositivePercentageArr);

    void setHueOffArray(int i10, CTAngle cTAngle);

    void setHueOffArray(CTAngle[] cTAngleArr);

    void setInvArray(int i10, CTInverseTransform cTInverseTransform);

    void setInvArray(CTInverseTransform[] cTInverseTransformArr);

    void setInvGammaArray(int i10, CTInverseGammaTransform cTInverseGammaTransform);

    void setInvGammaArray(CTInverseGammaTransform[] cTInverseGammaTransformArr);

    void setLastClr(byte[] bArr);

    void setLumArray(int i10, CTPercentage cTPercentage);

    void setLumArray(CTPercentage[] cTPercentageArr);

    void setLumModArray(int i10, CTPercentage cTPercentage);

    void setLumModArray(CTPercentage[] cTPercentageArr);

    void setLumOffArray(int i10, CTPercentage cTPercentage);

    void setLumOffArray(CTPercentage[] cTPercentageArr);

    void setRedArray(int i10, CTPercentage cTPercentage);

    void setRedArray(CTPercentage[] cTPercentageArr);

    void setRedModArray(int i10, CTPercentage cTPercentage);

    void setRedModArray(CTPercentage[] cTPercentageArr);

    void setRedOffArray(int i10, CTPercentage cTPercentage);

    void setRedOffArray(CTPercentage[] cTPercentageArr);

    void setSatArray(int i10, CTPercentage cTPercentage);

    void setSatArray(CTPercentage[] cTPercentageArr);

    void setSatModArray(int i10, CTPercentage cTPercentage);

    void setSatModArray(CTPercentage[] cTPercentageArr);

    void setSatOffArray(int i10, CTPercentage cTPercentage);

    void setSatOffArray(CTPercentage[] cTPercentageArr);

    void setShadeArray(int i10, CTPositiveFixedPercentage cTPositiveFixedPercentage);

    void setShadeArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArr);

    void setTintArray(int i10, CTPositiveFixedPercentage cTPositiveFixedPercentage);

    void setTintArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArr);

    void setVal(STSystemColorVal.Enum r12);

    int sizeOfAlphaArray();

    int sizeOfAlphaModArray();

    int sizeOfAlphaOffArray();

    int sizeOfBlueArray();

    int sizeOfBlueModArray();

    int sizeOfBlueOffArray();

    int sizeOfCompArray();

    int sizeOfGammaArray();

    int sizeOfGrayArray();

    int sizeOfGreenArray();

    int sizeOfGreenModArray();

    int sizeOfGreenOffArray();

    int sizeOfHueArray();

    int sizeOfHueModArray();

    int sizeOfHueOffArray();

    int sizeOfInvArray();

    int sizeOfInvGammaArray();

    int sizeOfLumArray();

    int sizeOfLumModArray();

    int sizeOfLumOffArray();

    int sizeOfRedArray();

    int sizeOfRedModArray();

    int sizeOfRedOffArray();

    int sizeOfSatArray();

    int sizeOfSatModArray();

    int sizeOfSatOffArray();

    int sizeOfShadeArray();

    int sizeOfTintArray();

    void unsetLastClr();

    STHexBinary3 xgetLastClr();

    STSystemColorVal xgetVal();

    void xsetLastClr(STHexBinary3 sTHexBinary3);

    void xsetVal(STSystemColorVal sTSystemColorVal);
}
