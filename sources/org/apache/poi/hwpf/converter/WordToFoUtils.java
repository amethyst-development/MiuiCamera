package org.apache.poi.hwpf.converter;

import A.C0589l2;
import A.C0644w3;
import A.Q;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.CharacterRun;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.Picture;
import org.apache.poi.hwpf.usermodel.TableCell;
import org.apache.poi.hwpf.usermodel.TableRow;
import org.apache.poi.ss.util.CellUtil;
import org.w3c.dom.Element;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class WordToFoUtils extends AbstractWordUtils {
    public static void compactInlines(Element element) {
        AbstractWordUtils.compactChildNodesR(element, "fo:inline");
    }

    public static void setBold(Element element, boolean z4) {
        element.setAttribute("font-weight", z4 ? TtmlNode.BOLD : "normal");
    }

    public static void setBorder(Element element, BorderCode borderCode, String str) {
        if (element == null) {
            throw new IllegalArgumentException("element is null");
        }
        if (borderCode == null || borderCode.isEmpty()) {
            return;
        }
        if (AbstractWordUtils.isEmpty(str)) {
            element.setAttribute("border-style", AbstractWordUtils.getBorderType(borderCode));
            element.setAttribute("border-color", AbstractWordUtils.getColor(borderCode.getColor()));
            element.setAttribute("border-width", AbstractWordUtils.getBorderWidth(borderCode));
            return;
        }
        element.setAttribute(Q.e("border-", str, "-style"), AbstractWordUtils.getBorderType(borderCode));
        element.setAttribute("border-" + str + "-color", AbstractWordUtils.getColor(borderCode.getColor()));
        element.setAttribute("border-" + str + "-width", AbstractWordUtils.getBorderWidth(borderCode));
    }

    public static void setCharactersProperties(CharacterRun characterRun, Element element) {
        StringBuilder sb2 = new StringBuilder();
        setBorder(element, characterRun.getBorder(), "");
        if (characterRun.getIco24() != -1) {
            element.setAttribute("color", AbstractWordUtils.getColor24(characterRun.getIco24()));
        }
        if (characterRun.isCapitalized()) {
            element.setAttribute("text-transform", "uppercase");
        }
        if (characterRun.isHighlighted()) {
            element.setAttribute("background-color", AbstractWordUtils.getColor(characterRun.getHighlightedColor()));
        }
        if (characterRun.isStrikeThrough()) {
            if (sb2.length() > 0) {
                sb2.append(" ");
            }
            sb2.append("line-through");
        }
        if (characterRun.isShadowed()) {
            element.setAttribute("text-shadow", (characterRun.getFontSize() / 24) + "pt");
        }
        if (characterRun.isSmallCaps()) {
            element.setAttribute("font-variant", "small-caps");
        }
        if (characterRun.getSubSuperScriptIndex() == 1) {
            element.setAttribute("baseline-shift", "super");
            element.setAttribute("font-size", "smaller");
        }
        if (characterRun.getSubSuperScriptIndex() == 2) {
            element.setAttribute("baseline-shift", "sub");
            element.setAttribute("font-size", "smaller");
        }
        if (characterRun.getUnderlineCode() > 0) {
            if (sb2.length() > 0) {
                sb2.append(" ");
            }
            sb2.append(TtmlNode.UNDERLINE);
        }
        if (characterRun.isVanished()) {
            element.setAttribute("visibility", CellUtil.HIDDEN);
        }
        if (sb2.length() > 0) {
            element.setAttribute("text-decoration", sb2.toString());
        }
    }

    public static void setFontFamily(Element element, String str) {
        if (AbstractWordUtils.isEmpty(str)) {
            return;
        }
        element.setAttribute("font-family", str);
    }

    public static void setFontSize(Element element, int i10) {
        element.setAttribute("font-size", String.valueOf(i10));
    }

    public static void setIndent(Paragraph paragraph, Element element) {
        if (paragraph.getFirstLineIndent() != 0) {
            element.setAttribute("text-indent", String.valueOf(paragraph.getFirstLineIndent() / 20) + "pt");
        }
        if (paragraph.getIndentFromLeft() != 0) {
            element.setAttribute("start-indent", String.valueOf(paragraph.getIndentFromLeft() / 20) + "pt");
        }
        if (paragraph.getIndentFromRight() != 0) {
            element.setAttribute("end-indent", String.valueOf(paragraph.getIndentFromRight() / 20) + "pt");
        }
        if (paragraph.getSpacingBefore() != 0) {
            element.setAttribute("space-before", String.valueOf(paragraph.getSpacingBefore() / 20) + "pt");
        }
        if (paragraph.getSpacingAfter() != 0) {
            element.setAttribute("space-after", String.valueOf(paragraph.getSpacingAfter() / 20) + "pt");
        }
    }

    public static void setItalic(Element element, boolean z4) {
        element.setAttribute("font-style", z4 ? TtmlNode.ITALIC : "normal");
    }

    public static void setJustification(Paragraph paragraph, Element element) {
        String justification = AbstractWordUtils.getJustification(paragraph.getJustification());
        if (AbstractWordUtils.isNotEmpty(justification)) {
            element.setAttribute("text-align", justification);
        }
    }

    public static void setLanguage(CharacterRun characterRun, Element element) {
        if (characterRun.getLanguageCode() != 0) {
            String language = AbstractWordUtils.getLanguage(characterRun.getLanguageCode());
            if (AbstractWordUtils.isNotEmpty(language)) {
                element.setAttribute(IjkMediaMeta.IJKM_KEY_LANGUAGE, language);
            }
        }
    }

    public static void setParagraphProperties(Paragraph paragraph, Element element) {
        setIndent(paragraph, element);
        setJustification(paragraph, element);
        setBorder(element, paragraph.getBottomBorder(), "bottom");
        setBorder(element, paragraph.getLeftBorder(), TtmlNode.LEFT);
        setBorder(element, paragraph.getRightBorder(), TtmlNode.RIGHT);
        setBorder(element, paragraph.getTopBorder(), "top");
        if (paragraph.pageBreakBefore()) {
            element.setAttribute("break-before", "page");
        }
        element.setAttribute("hyphenate", String.valueOf(paragraph.isAutoHyphenated()));
        if (paragraph.keepOnPage()) {
            element.setAttribute("keep-together.within-page", "always");
        }
        if (paragraph.keepWithNext()) {
            element.setAttribute("keep-with-next.within-page", "always");
        }
        element.setAttribute("linefeed-treatment", "preserve");
        element.setAttribute("white-space-collapse", "false");
    }

    public static void setPictureProperties(Picture picture, Element element) {
        int horizontalScalingFactor = picture.getHorizontalScalingFactor();
        int verticalScalingFactor = picture.getVerticalScalingFactor();
        if (horizontalScalingFactor > 0) {
            element.setAttribute("content-width", (((picture.getDxaGoal() * horizontalScalingFactor) / 1000) / 20) + "pt");
        } else {
            element.setAttribute("content-width", (picture.getDxaGoal() / 20) + "pt");
        }
        if (verticalScalingFactor > 0) {
            element.setAttribute("content-height", (((picture.getDyaGoal() * verticalScalingFactor) / 1000) / 20) + "pt");
        } else {
            element.setAttribute("content-height", (picture.getDyaGoal() / 20) + "pt");
        }
        if (horizontalScalingFactor <= 0 || verticalScalingFactor <= 0) {
            element.setAttribute("scaling", "uniform");
        } else {
            element.setAttribute("scaling", "non-uniform");
        }
        element.setAttribute("vertical-align", "text-bottom");
        if (picture.getDyaCropTop() == 0 && picture.getDxaCropRight() == 0 && picture.getDyaCropBottom() == 0 && picture.getDxaCropLeft() == 0) {
            return;
        }
        element.setAttribute("clip", C0644w3.k(C0589l2.b(picture.getDyaCropTop() / 20, picture.getDxaCropRight() / 20, "rect(", "pt, ", "pt, "), picture.getDyaCropBottom() / 20, "pt, ", picture.getDxaCropLeft() / 20, "pt)"));
        element.setAttribute("overflow", CellUtil.HIDDEN);
    }

    public static void setTableCellProperties(TableRow tableRow, TableCell tableCell, Element element, boolean z4, boolean z7, boolean z10, boolean z11) {
        element.setAttribute("width", (tableCell.getWidth() / 1440.0f) + "in");
        element.setAttribute("padding-start", (((float) tableRow.getGapHalf()) / 1440.0f) + "in");
        element.setAttribute("padding-end", (((float) tableRow.getGapHalf()) / 1440.0f) + "in");
        BorderCode topBorder = (tableCell.getBrcTop() == null || tableCell.getBrcTop().getBorderType() == 0) ? z4 ? tableRow.getTopBorder() : tableRow.getHorizontalBorder() : tableCell.getBrcTop();
        BorderCode bottomBorder = (tableCell.getBrcBottom() == null || tableCell.getBrcBottom().getBorderType() == 0) ? z7 ? tableRow.getBottomBorder() : tableRow.getHorizontalBorder() : tableCell.getBrcBottom();
        BorderCode leftBorder = (tableCell.getBrcLeft() == null || tableCell.getBrcLeft().getBorderType() == 0) ? z10 ? tableRow.getLeftBorder() : tableRow.getVerticalBorder() : tableCell.getBrcLeft();
        BorderCode rightBorder = (tableCell.getBrcRight() == null || tableCell.getBrcRight().getBorderType() == 0) ? z11 ? tableRow.getRightBorder() : tableRow.getVerticalBorder() : tableCell.getBrcRight();
        setBorder(element, bottomBorder, "bottom");
        setBorder(element, leftBorder, TtmlNode.LEFT);
        setBorder(element, rightBorder, TtmlNode.RIGHT);
        setBorder(element, topBorder, "top");
    }

    public static void setTableRowProperties(TableRow tableRow, Element element) {
        if (tableRow.getRowHeight() > 0) {
            element.setAttribute("height", (tableRow.getRowHeight() / 1440.0f) + "in");
        }
        if (tableRow.cantSplit()) {
            return;
        }
        element.setAttribute("keep-together.within-column", "always");
    }
}
