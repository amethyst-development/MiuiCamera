package org.apache.poi.xslf.usermodel;

import A.N2;
import androidx.core.text.util.LocalePreferences;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.w3c.dom.Node;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class XSLFColor {
    static final Map<String, Color> presetColors;
    private Color _color;
    private CTSchemeColor _phClr;
    private XmlObject _xmlObject;

    static {
        HashMap map = new HashMap();
        presetColors = map;
        map.put("aliceBlue", new Color(PsExtractor.VIDEO_STREAM_MASK, 248, 255));
        map.put("antiqueWhite", new Color(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 235, 215));
        map.put("aqua", new Color(0, 255, 255));
        map.put("aquamarine", new Color(127, 255, 212));
        map.put("azure", new Color(PsExtractor.VIDEO_STREAM_MASK, 255, 255));
        map.put("beige", new Color(245, 245, 220));
        map.put("bisque", new Color(255, 228, 196));
        map.put("black", new Color(0, 0, 0));
        map.put("blanchedAlmond", new Color(255, 235, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
        map.put("blue", new Color(0, 0, 255));
        map.put("blueViolet", new Color(138, 43, 226));
        map.put("brown", new Color(165, 42, 42));
        map.put("burlyWood", new Color(222, 184, 135));
        map.put("cadetBlue", new Color(95, 158, 160));
        map.put("chartreuse", new Color(127, 255, 0));
        map.put("chocolate", new Color(210, 105, 30));
        map.put("coral", new Color(255, 127, 80));
        map.put("cornflowerBlue", new Color(100, 149, 237));
        map.put("crimson", new Color(220, 20, 60));
        map.put("cyan", new Color(0, 255, 255));
        map.put("deepPink", new Color(255, 20, 147));
        map.put("deepSkyBlue", new Color(0, 191, 255));
        map.put("dimGray", new Color(105, 105, 105));
        map.put("dkBlue", new Color(0, 0, 139));
        map.put("dkCyan", new Color(0, 139, 139));
        map.put("dkGoldenrod", new Color(184, 134, 11));
        map.put("dkGray", new Color(169, 169, 169));
        map.put("dkGreen", new Color(0, 100, 0));
        map.put("dkKhaki", new Color(189, 183, 107));
        map.put("dkMagenta", new Color(139, 0, 139));
        map.put("dkOliveGreen", new Color(85, 107, 47));
        map.put("dkOrange", new Color(255, 140, 0));
        map.put("dkOrchid", new Color(153, 50, 204));
        map.put("dkRed", new Color(139, 0, 0));
        map.put("dkSalmon", new Color(UnknownRecord.BITMAP_00E9, 150, 122));
        map.put("dkSeaGreen", new Color(143, 188, 139));
        map.put("dkSlateBlue", new Color(72, 61, 139));
        map.put("dkSlateGray", new Color(47, 79, 79));
        map.put("dkTurquoise", new Color(0, 206, 209));
        map.put("dkViolet", new Color(148, 0, 211));
        map.put("dodgerBlue", new Color(30, 144, 255));
        map.put("firebrick", new Color(178, 34, 34));
        map.put("floralWhite", new Color(255, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, PsExtractor.VIDEO_STREAM_MASK));
        map.put("forestGreen", new Color(34, 139, 34));
        map.put("fuchsia", new Color(255, 0, 255));
        map.put("gainsboro", new Color(220, 220, 220));
        map.put("ghostWhite", new Color(248, 248, 255));
        map.put("gold", new Color(255, 215, 0));
        map.put("goldenrod", new Color(218, 165, 32));
        map.put("gray", new Color(128, 128, 128));
        map.put("green", new Color(0, 128, 0));
        map.put("greenYellow", new Color(173, 255, 47));
        map.put("honeydew", new Color(PsExtractor.VIDEO_STREAM_MASK, 255, PsExtractor.VIDEO_STREAM_MASK));
        map.put("hotPink", new Color(255, 105, 180));
        map.put("indianRed", new Color(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 92, 92));
        map.put("indigo", new Color(75, 0, 130));
        map.put("ivory", new Color(255, 255, PsExtractor.VIDEO_STREAM_MASK));
        map.put("khaki", new Color(PsExtractor.VIDEO_STREAM_MASK, 230, 140));
        map.put("lavender", new Color(230, 230, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        map.put("lavenderBlush", new Color(255, PsExtractor.VIDEO_STREAM_MASK, 245));
        map.put("lawnGreen", new Color(124, 252, 0));
        map.put("lemonChiffon", new Color(255, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
        map.put("lime", new Color(0, 255, 0));
        map.put("limeGreen", new Color(50, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 50));
        map.put("linen", new Color(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, PsExtractor.VIDEO_STREAM_MASK, 230));
        map.put("ltBlue", new Color(173, 216, 230));
        map.put("ltCoral", new Color(PsExtractor.VIDEO_STREAM_MASK, 128, 128));
        map.put("ltCyan", new Color(224, 255, 255));
        map.put("ltGoldenrodYellow", new Color(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 120));
        map.put("ltGray", new Color(211, 211, 211));
        map.put("ltGreen", new Color(144, 238, 144));
        map.put("ltPink", new Color(255, 182, 193));
        map.put("ltSalmon", new Color(255, 160, 122));
        map.put("ltSeaGreen", new Color(32, 178, 170));
        map.put("ltSkyBlue", new Color(135, 206, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        map.put("ltSlateGray", new Color(119, 136, 153));
        map.put("ltSteelBlue", new Color(176, 196, 222));
        map.put("ltYellow", new Color(255, 255, 224));
        map.put("magenta", new Color(255, 0, 255));
        map.put("maroon", new Color(128, 0, 0));
        map.put("medAquamarine", new Color(102, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 170));
        map.put("medBlue", new Color(0, 0, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
        map.put("medOrchid", new Color(186, 85, 211));
        map.put("medPurple", new Color(147, 112, 219));
        map.put("medSeaGreen", new Color(60, 179, 113));
        map.put("medSlateBlue", new Color(123, 104, 238));
        map.put("medSpringGreen", new Color(0, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 154));
        map.put("medTurquoise", new Color(72, 209, 204));
        map.put("medVioletRed", new Color(199, 21, 133));
        map.put("midnightBlue", new Color(25, 25, 112));
        map.put("mintCream", new Color(245, 255, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        map.put("mistyRose", new Color(255, 228, 225));
        map.put("moccasin", new Color(255, 228, 181));
        map.put("navajoWhite", new Color(255, 222, 173));
        map.put("navy", new Color(0, 0, 128));
        map.put("oldLace", new Color(FragmentTopAlert.FRAGMENT_INFO, 245, 230));
        map.put("olive", new Color(128, 128, 0));
        map.put("oliveDrab", new Color(107, 142, 35));
        map.put("orange", new Color(255, 165, 0));
        map.put("orangeRed", new Color(255, 69, 0));
        map.put("orchid", new Color(218, 112, 214));
        map.put("paleGoldenrod", new Color(238, 232, 170));
        map.put("paleGreen", new Color(152, 251, 152));
        map.put("paleTurquoise", new Color(175, 238, 238));
        map.put("paleVioletRed", new Color(219, 112, 147));
        map.put("papayaWhip", new Color(255, UnknownRecord.PHONETICPR_00EF, 213));
        map.put("peachPuff", new Color(255, 218, 185));
        map.put("peru", new Color(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 133, 63));
        map.put("pink", new Color(255, 192, 203));
        map.put("plum", new Color(221, 160, 221));
        map.put("powderBlue", new Color(176, 224, 230));
        map.put("purple", new Color(128, 0, 128));
        map.put("red", new Color(255, 0, 0));
        map.put("rosyBrown", new Color(188, 143, 143));
        map.put("royalBlue", new Color(65, 105, 225));
        map.put("saddleBrown", new Color(139, 69, 19));
        map.put("salmon", new Color(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 128, 114));
        map.put("sandyBrown", new Color(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 164, 96));
        map.put("seaGreen", new Color(46, 139, 87));
        map.put("seaShell", new Color(255, 245, 238));
        map.put("sienna", new Color(160, 82, 45));
        map.put("silver", new Color(192, 192, 192));
        map.put("skyBlue", new Color(135, 206, 235));
        map.put("slateBlue", new Color(106, 90, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR));
        map.put("slateGray", new Color(112, 128, 144));
        map.put("snow", new Color(255, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        map.put("springGreen", new Color(0, 255, 127));
        map.put("steelBlue", new Color(70, 130, 180));
        map.put("tan", new Color(210, 180, 140));
        map.put("teal", new Color(0, 128, 128));
        map.put("thistle", new Color(216, 191, 216));
        map.put("tomato", new Color(255, 99, 71));
        map.put("turquoise", new Color(64, 224, 208));
        map.put("violet", new Color(238, 130, 238));
        map.put("wheat", new Color(245, 222, 179));
        map.put("white", new Color(255, 255, 255));
        map.put("whiteSmoke", new Color(245, 245, 245));
        map.put("yellow", new Color(255, 255, 0));
        map.put("yellowGreen", new Color(154, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 50));
    }

    public XSLFColor(XmlObject xmlObject, XSLFTheme xSLFTheme, CTSchemeColor cTSchemeColor) {
        this._xmlObject = xmlObject;
        this._phClr = cTSchemeColor;
        this._color = toColor(xmlObject, xSLFTheme);
    }

    private Color applyColorTransform(Color color) {
        if (getAlpha() != -1) {
            color = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.round(r0 * 255 * 0.01f));
        }
        int lumOff = getLumOff();
        int lumMod = getLumMod();
        if (lumMod != -1 || lumOff != -1) {
            if (lumMod == -1) {
                lumMod = 100;
            }
            if (lumOff == -1) {
                lumOff = 0;
            }
            color = modulateLuminanace(color, lumMod, lumOff);
        }
        int shade = getShade();
        if (shade != -1) {
            color = shade(color, shade);
        }
        int tint = getTint();
        return tint != -1 ? tint(color, tint) : color;
    }

    private int getAngleValue(String str) {
        Node namedItem;
        Node namedItem2;
        String strG = N2.g("declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' $this//a:", str);
        if (this._phClr != null) {
            XmlObject[] xmlObjectArrSelectPath = this._xmlObject.selectPath(strG);
            if (xmlObjectArrSelectPath.length == 1 && (namedItem2 = xmlObjectArrSelectPath[0].getDomNode().getAttributes().getNamedItem("val")) != null) {
                return Integer.parseInt(namedItem2.getNodeValue()) / 60000;
            }
        }
        XmlObject[] xmlObjectArrSelectPath2 = this._xmlObject.selectPath(strG);
        if (xmlObjectArrSelectPath2.length != 1 || (namedItem = xmlObjectArrSelectPath2[0].getDomNode().getAttributes().getNamedItem("val")) == null) {
            return -1;
        }
        return Integer.parseInt(namedItem.getNodeValue()) / 60000;
    }

    private int getPercentageValue(String str) {
        Node namedItem;
        Node namedItem2;
        String strG = N2.g("declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' $this//a:", str);
        CTSchemeColor cTSchemeColor = this._phClr;
        if (cTSchemeColor != null) {
            XmlObject[] xmlObjectArrSelectPath = cTSchemeColor.selectPath(strG);
            if (xmlObjectArrSelectPath.length == 1 && (namedItem2 = xmlObjectArrSelectPath[0].getDomNode().getAttributes().getNamedItem("val")) != null) {
                return Integer.parseInt(namedItem2.getNodeValue()) / 1000;
            }
        }
        XmlObject[] xmlObjectArrSelectPath2 = this._xmlObject.selectPath(strG);
        if (xmlObjectArrSelectPath2.length != 1 || (namedItem = xmlObjectArrSelectPath2[0].getDomNode().getAttributes().getNamedItem("val")) == null) {
            return -1;
        }
        return Integer.parseInt(namedItem.getNodeValue()) / 1000;
    }

    private static Color modulateLuminanace(Color color, int i10, int i11) {
        if (i11 <= 0) {
            return new Color((int) Math.round(((double) (color.getRed() * i10)) / 100.0d), (int) Math.round(((double) (color.getGreen() * i10)) / 100.0d), (int) Math.round(((double) (color.getBlue() * i10)) / 100.0d), color.getAlpha());
        }
        return new Color((int) Math.round((((100.0d - ((double) i10)) * ((double) (255 - color.getRed()))) / 100.0d) + ((double) color.getRed())), (int) Math.round((((double) ((255 - color.getGreen()) * i11)) / 100.0d) + ((double) color.getGreen())), (int) Math.round((((double) ((255 - color.getBlue()) * i11)) / 100.0d) + ((double) color.getBlue())), color.getAlpha());
    }

    private static Color shade(Color color, int i10) {
        return new Color((int) (((double) (color.getRed() * i10)) * 0.01d), (int) (((double) (color.getGreen() * i10)) * 0.01d), (int) (((double) (color.getBlue() * i10)) * 0.01d), color.getAlpha());
    }

    private static Color tint(Color color, int i10) {
        float f10 = i10 / 100.0f;
        float f11 = (1.0f - f10) * 255.0f;
        return new Color(Math.round((color.getRed() * f10) + f11), Math.round((color.getGreen() * f10) + f11), Math.round((f10 * color.getBlue()) + f11));
    }

    public int getAlpha() {
        return getPercentageValue("alpha");
    }

    public int getAlphaMod() {
        return getPercentageValue("alphaMod");
    }

    public int getAlphaOff() {
        return getPercentageValue("alphaOff");
    }

    public int getBlue() {
        return getPercentageValue("blue");
    }

    public int getBlueMod() {
        return getPercentageValue("blueMod");
    }

    public int getBlueOff() {
        return getPercentageValue("blueOff");
    }

    public Color getColor() {
        Color color = this._color;
        if (color == null) {
            return null;
        }
        return applyColorTransform(color);
    }

    public int getGreen() {
        return getPercentageValue("green");
    }

    public int getGreenMod() {
        return getPercentageValue("greenMod");
    }

    public int getGreenOff() {
        return getPercentageValue("greenOff");
    }

    public int getHue() {
        return getAngleValue("hue");
    }

    public int getHueMod() {
        return getPercentageValue("hueMod");
    }

    public int getHueOff() {
        return getPercentageValue("hueOff");
    }

    public int getLum() {
        return getPercentageValue("lum");
    }

    public int getLumMod() {
        return getPercentageValue("lumMod");
    }

    public int getLumOff() {
        return getPercentageValue("lumOff");
    }

    public int getRed() {
        return getPercentageValue("red");
    }

    public int getRedMod() {
        return getPercentageValue("redMod");
    }

    public int getRedOff() {
        return getPercentageValue("redOff");
    }

    public int getSat() {
        return getPercentageValue(LocalePreferences.FirstDayOfWeek.SATURDAY);
    }

    public int getSatMod() {
        return getPercentageValue("satMod");
    }

    public int getSatOff() {
        return getPercentageValue("satOff");
    }

    public int getShade() {
        return getPercentageValue("shade");
    }

    public int getTint() {
        return getPercentageValue("tint");
    }

    @Internal
    public XmlObject getXmlObject() {
        return this._xmlObject;
    }

    public Color toColor(XmlObject xmlObject, XSLFTheme xSLFTheme) {
        Color color;
        Color color2 = null;
        for (XmlObject xmlObject2 : xmlObject.selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            if (xmlObject2 instanceof CTHslColor) {
                CTHslColor cTHslColor = (CTHslColor) xmlObject2;
                color2 = Color.getHSBColor(cTHslColor.getHue2() / 60000.0f, cTHslColor.getSat2() / 100000.0f, cTHslColor.getLum2() / 100000.0f);
            } else if (xmlObject2 instanceof CTPresetColor) {
                color2 = presetColors.get(((CTPresetColor) xmlObject2).getVal().toString());
            } else if (xmlObject2 instanceof CTSchemeColor) {
                String string = ((CTSchemeColor) xmlObject2).getVal().toString();
                CTSchemeColor cTSchemeColor = this._phClr;
                if (cTSchemeColor != null) {
                    string = cTSchemeColor.getVal().toString();
                }
                CTColor cTColor = xSLFTheme.getCTColor(string);
                if (cTColor != null) {
                    color2 = toColor(cTColor, null);
                }
            } else if (xmlObject2 instanceof CTScRgbColor) {
                CTScRgbColor cTScRgbColor = (CTScRgbColor) xmlObject2;
                color2 = new Color((cTScRgbColor.getR() * 255) / AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, (cTScRgbColor.getG() * 255) / AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, (cTScRgbColor.getB() * 255) / AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND);
            } else {
                if (xmlObject2 instanceof CTSRgbColor) {
                    byte[] val = ((CTSRgbColor) xmlObject2).getVal();
                    color = new Color(val[0] & 255, val[1] & 255, val[2] & 255);
                } else {
                    if (!(xmlObject2 instanceof CTSystemColor)) {
                        throw new IllegalArgumentException("Unexpected color choice: " + xmlObject2.getClass());
                    }
                    CTSystemColor cTSystemColor = (CTSystemColor) xmlObject2;
                    if (cTSystemColor.isSetLastClr()) {
                        byte[] lastClr = cTSystemColor.getLastClr();
                        color = new Color(lastClr[0] & 255, lastClr[1] & 255, lastClr[2] & 255);
                    } else {
                        cTSystemColor.getVal().toString();
                        color = Color.black;
                    }
                }
                color2 = color;
            }
        }
        return color2;
    }
}
