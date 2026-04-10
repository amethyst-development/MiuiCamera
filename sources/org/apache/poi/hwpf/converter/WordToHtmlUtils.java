package org.apache.poi.hwpf.converter;

import A3.H2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.CharacterRun;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.TableCell;
import org.apache.poi.hwpf.usermodel.TableRow;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes7.dex */
public class WordToHtmlUtils extends AbstractWordUtils {
    public static void addBold(boolean z4, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder("font-weight:");
        sb3.append(z4 ? TtmlNode.BOLD : "normal");
        sb3.append(";");
        sb2.append(sb3.toString());
    }

    public static void addBorder(BorderCode borderCode, String str, StringBuilder sb2) {
        if (borderCode == null || borderCode.isEmpty()) {
            return;
        }
        if (AbstractWordUtils.isEmpty(str)) {
            sb2.append("border:");
        } else {
            sb2.append("border-");
            sb2.append(str);
        }
        sb2.append(":");
        if (borderCode.getLineWidth() < 8) {
            sb2.append("thin");
        } else {
            sb2.append(AbstractWordUtils.getBorderWidth(borderCode));
        }
        sb2.append(' ');
        sb2.append(AbstractWordUtils.getBorderType(borderCode));
        sb2.append(' ');
        sb2.append(AbstractWordUtils.getColor(borderCode.getColor()));
        sb2.append(';');
    }

    public static void addCharactersProperties(CharacterRun characterRun, StringBuilder sb2) {
        addBorder(characterRun.getBorder(), "", sb2);
        if (characterRun.isCapitalized()) {
            sb2.append("text-transform:uppercase;");
        }
        if (characterRun.getIco24() != -1) {
            sb2.append("color:" + AbstractWordUtils.getColor24(characterRun.getIco24()) + ";");
        }
        if (characterRun.isHighlighted()) {
            sb2.append("background-color:" + AbstractWordUtils.getColor(characterRun.getHighlightedColor()) + ";");
        }
        if (characterRun.isStrikeThrough()) {
            sb2.append("text-decoration:line-through;");
        }
        if (characterRun.isShadowed()) {
            sb2.append("text-shadow:" + (characterRun.getFontSize() / 24) + "pt;");
        }
        if (characterRun.isSmallCaps()) {
            sb2.append("font-variant:small-caps;");
        }
        if (characterRun.getSubSuperScriptIndex() == 1) {
            sb2.append("vertical-align:super;");
            sb2.append("font-size:smaller;");
        }
        if (characterRun.getSubSuperScriptIndex() == 2) {
            sb2.append("vertical-align:sub;");
            sb2.append("font-size:smaller;");
        }
        if (characterRun.getUnderlineCode() > 0) {
            sb2.append("text-decoration:underline;");
        }
        if (characterRun.isVanished()) {
            sb2.append("visibility:hidden;");
        }
    }

    public static void addFontFamily(String str, StringBuilder sb2) {
        if (AbstractWordUtils.isEmpty(str)) {
            return;
        }
        sb2.append("font-family:" + str + ";");
    }

    public static void addFontSize(int i10, StringBuilder sb2) {
        sb2.append("font-size:" + i10 + "pt;");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void addIndent(Paragraph paragraph, StringBuilder sb2) {
        addIndent(sb2, "text-indent", paragraph.getFirstLineIndent());
        addIndent(sb2, "margin-left", paragraph.getIndentFromLeft());
        addIndent(sb2, "margin-right", paragraph.getIndentFromRight());
        addIndent(sb2, "margin-top", paragraph.getSpacingBefore());
        addIndent(sb2, "margin-bottom", paragraph.getSpacingAfter());
    }

    public static void addJustification(Paragraph paragraph, StringBuilder sb2) {
        String justification = AbstractWordUtils.getJustification(paragraph.getJustification());
        if (AbstractWordUtils.isNotEmpty(justification)) {
            sb2.append("text-align:" + justification + ";");
        }
    }

    public static void addParagraphProperties(Paragraph paragraph, StringBuilder sb2) {
        addIndent(paragraph, sb2);
        addJustification(paragraph, sb2);
        addBorder(paragraph.getBottomBorder(), "bottom", sb2);
        addBorder(paragraph.getLeftBorder(), TtmlNode.LEFT, sb2);
        addBorder(paragraph.getRightBorder(), TtmlNode.RIGHT, sb2);
        addBorder(paragraph.getTopBorder(), "top", sb2);
        if (paragraph.pageBreakBefore()) {
            sb2.append("break-before:page;");
        }
        StringBuilder sb3 = new StringBuilder("hyphenate:");
        sb3.append(paragraph.isAutoHyphenated() ? TtmlNode.TEXT_EMPHASIS_AUTO : "none");
        sb3.append(";");
        sb2.append(sb3.toString());
        if (paragraph.keepOnPage()) {
            sb2.append("keep-together.within-page:always;");
        }
        if (paragraph.keepWithNext()) {
            sb2.append("keep-with-next.within-page:always;");
        }
    }

    public static void addTableCellProperties(TableRow tableRow, TableCell tableCell, boolean z4, boolean z7, boolean z10, boolean z11, StringBuilder sb2) {
        sb2.append("width:" + (tableCell.getWidth() / 1440.0f) + "in;");
        sb2.append("padding-start:" + (((float) tableRow.getGapHalf()) / 1440.0f) + "in;");
        sb2.append("padding-end:" + (((float) tableRow.getGapHalf()) / 1440.0f) + "in;");
        BorderCode topBorder = (tableCell.getBrcTop() == null || tableCell.getBrcTop().getBorderType() == 0) ? z4 ? tableRow.getTopBorder() : tableRow.getHorizontalBorder() : tableCell.getBrcTop();
        BorderCode bottomBorder = (tableCell.getBrcBottom() == null || tableCell.getBrcBottom().getBorderType() == 0) ? z7 ? tableRow.getBottomBorder() : tableRow.getHorizontalBorder() : tableCell.getBrcBottom();
        BorderCode leftBorder = (tableCell.getBrcLeft() == null || tableCell.getBrcLeft().getBorderType() == 0) ? z10 ? tableRow.getLeftBorder() : tableRow.getVerticalBorder() : tableCell.getBrcLeft();
        BorderCode rightBorder = (tableCell.getBrcRight() == null || tableCell.getBrcRight().getBorderType() == 0) ? z11 ? tableRow.getRightBorder() : tableRow.getVerticalBorder() : tableCell.getBrcRight();
        addBorder(bottomBorder, "bottom", sb2);
        addBorder(leftBorder, TtmlNode.LEFT, sb2);
        addBorder(rightBorder, TtmlNode.RIGHT, sb2);
        addBorder(topBorder, "top", sb2);
    }

    public static void addTableRowProperties(TableRow tableRow, StringBuilder sb2) {
        if (tableRow.getRowHeight() > 0) {
            sb2.append("height:" + (tableRow.getRowHeight() / 1440.0f) + "in;");
        }
        if (tableRow.cantSplit()) {
            return;
        }
        sb2.append("keep-together:always;");
    }

    public static void compactSpans(Element element) {
        AbstractWordUtils.compactChildNodesR(element, TtmlNode.TAG_SPAN);
    }

    private static void addIndent(StringBuilder sb2, String str, int i10) {
        if (i10 == 0) {
            return;
        }
        StringBuilder sbI = H2.i(str, ":");
        sbI.append(i10 / 1440.0f);
        sbI.append("in;");
        sb2.append(sbI.toString());
    }
}
