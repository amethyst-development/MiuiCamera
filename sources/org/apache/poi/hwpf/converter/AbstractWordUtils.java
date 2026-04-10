package org.apache.poi.hwpf.converter;

import A.S;
import A.W;
import androidx.core.view.ViewCompat;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.HWPFOldDocument;
import org.apache.poi.hwpf.OldWordFileFormatException;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.HWPFList;
import org.apache.poi.hwpf.usermodel.Table;
import org.apache.poi.hwpf.usermodel.TableCell;
import org.apache.poi.hwpf.usermodel.TableRow;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.xmlbeans.XmlErrorCodes;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractWordUtils {
    static final String EMPTY = "";
    public static final float TWIPS_PER_INCH = 1440.0f;
    public static final int TWIPS_PER_PT = 20;
    private static final POILogger logger = POILogFactory.getLogger(AbstractWordUtils.class);

    public static class NumberingState {
        private final Map<String, Integer> levels = new HashMap();
    }

    public static int[] buildTableCellEdgesArray(Table table) {
        TreeSet treeSet = new TreeSet();
        for (int i10 = 0; i10 < table.numRows(); i10++) {
            TableRow row = table.getRow(i10);
            for (int i11 = 0; i11 < row.numCells(); i11++) {
                TableCell cell = row.getCell(i11);
                treeSet.add(Integer.valueOf(cell.getLeftEdge()));
                treeSet.add(Integer.valueOf(cell.getWidth() + cell.getLeftEdge()));
            }
        }
        Integer[] numArr = (Integer[]) treeSet.toArray(new Integer[treeSet.size()]);
        int[] iArr = new int[numArr.length];
        for (int i12 = 0; i12 < numArr.length; i12++) {
            iArr[i12] = numArr[i12].intValue();
        }
        return iArr;
    }

    public static boolean canBeMerged(Node node, Node node2, String str) {
        if (node.getNodeType() == 1 && node2.getNodeType() == 1) {
            Element element = (Element) node;
            Element element2 = (Element) node2;
            if (equals(str, element.getTagName()) && equals(str, element2.getTagName())) {
                NamedNodeMap attributes = element.getAttributes();
                NamedNodeMap attributes2 = element2.getAttributes();
                if (attributes.getLength() != attributes2.getLength()) {
                    return false;
                }
                for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                    Attr attr = (Attr) attributes.item(i10);
                    Attr attr2 = isNotEmpty(attr.getNamespaceURI()) ? (Attr) attributes2.getNamedItemNS(attr.getNamespaceURI(), attr.getLocalName()) : (Attr) attributes2.getNamedItem(attr.getName());
                    if (attr2 == null || !equals(attr.getTextContent(), attr2.getTextContent())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void compactChildNodesR(Element element, String str) {
        NodeList childNodes = element.getChildNodes();
        int i10 = 0;
        while (i10 < childNodes.getLength() - 1) {
            Node nodeItem = childNodes.item(i10);
            Node nodeItem2 = childNodes.item(i10 + 1);
            if (canBeMerged(nodeItem, nodeItem2, str)) {
                while (nodeItem2.getChildNodes().getLength() > 0) {
                    nodeItem.appendChild(nodeItem2.getFirstChild());
                }
                nodeItem2.getParentNode().removeChild(nodeItem2);
                i10--;
            }
            i10++;
        }
        NodeList childNodes2 = element.getChildNodes();
        for (int i11 = 0; i11 < childNodes2.getLength() - 1; i11++) {
            Node nodeItem3 = childNodes2.item(i11);
            if (nodeItem3 instanceof Element) {
                compactChildNodesR((Element) nodeItem3, str);
            }
        }
    }

    public static boolean equals(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static String getBorderType(BorderCode borderCode) {
        if (borderCode == null) {
            throw new IllegalArgumentException("borderCode is null");
        }
        switch (borderCode.getBorderType()) {
            case 3:
                return XmlErrorCodes.DOUBLE;
            case 4:
            case 5:
            case 20:
            default:
                return "solid";
            case 6:
                return "dotted";
            case 7:
            case 8:
                return "dashed";
            case 9:
                return "dotted";
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
                return XmlErrorCodes.DOUBLE;
            case 22:
            case 23:
                return "dashed";
            case 24:
                return "ridge";
            case 25:
                return "grooved";
        }
    }

    public static String getBorderWidth(BorderCode borderCode) {
        int lineWidth = borderCode.getLineWidth();
        int i10 = lineWidth / 8;
        return i10 + "." + ((lineWidth - (i10 * 8)) * 125) + "pt";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x005e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: char */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    public static String getBulletText(NumberingState numberingState, HWPFList hWPFList, char c6) {
        int startAt;
        StringBuffer stringBuffer = new StringBuffer();
        for (char c10 : hWPFList.getNumberText(c6).toCharArray()) {
            if (c10 < 9) {
                int lsid = hWPFList.getLsid();
                String strF = S.f(lsid, "#", c10);
                if (hWPFList.isStartAtOverriden(c10) || !numberingState.levels.containsKey(strF)) {
                    startAt = hWPFList.getStartAt(c10);
                    numberingState.levels.put(strF, Integer.valueOf(startAt));
                } else {
                    startAt = ((Integer) numberingState.levels.get(strF)).intValue();
                    if (c6 == c10) {
                        startAt++;
                        numberingState.levels.put(strF, Integer.valueOf(startAt));
                    }
                }
                if (c6 == c10) {
                    while (true) {
                        c10++;
                        if (c10 >= 9) {
                            break;
                        }
                        numberingState.levels.remove(S.f(lsid, "#", c10));
                    }
                }
                stringBuffer.append(NumberFormatter.getNumber(startAt, hWPFList.getNumberFormat(c6)));
            } else {
                stringBuffer.append(c10);
            }
        }
        byte typeOfCharFollowingTheNumber = hWPFList.getTypeOfCharFollowingTheNumber(c6);
        if (typeOfCharFollowingTheNumber == 0) {
            stringBuffer.append("\t");
        } else if (typeOfCharFollowingTheNumber == 1) {
            stringBuffer.append(" ");
        }
        return stringBuffer.toString();
    }

    public static String getColor(int i10) {
        switch (i10) {
            case 2:
                return "blue";
            case 3:
                return "cyan";
            case 4:
                return "green";
            case 5:
                return "magenta";
            case 6:
                return "red";
            case 7:
                return "yellow";
            case 8:
                return "white";
            case 9:
                return "darkblue";
            case 10:
                return "darkcyan";
            case 11:
                return "darkgreen";
            case 12:
                return "darkmagenta";
            case 13:
                return "darkred";
            case 14:
                return "darkyellow";
            case 15:
                return "darkgray";
            case 16:
                return "lightgray";
            default:
                return "black";
        }
    }

    public static String getColor24(int i10) {
        if (i10 == -1) {
            throw new IllegalArgumentException("This colorref is empty");
        }
        int i11 = ((i10 & 16711680) >> 16) | ((i10 & 255) << 16) | (65280 & i10);
        switch (i11) {
            case 0:
                return "black";
            case 128:
                return "navy";
            case 255:
                return "blue";
            case 32768:
                return "green";
            case ArcWideSelfieDef.ResultCode.AWS_WARN_FACE_CLOSE_TO_BODER /* 32896 */:
                return "teal";
            case 65280:
                return "lime";
            case 65535:
                return "aqua";
            case 8388608:
                return "maroon";
            case 8388736:
                return "purple";
            case 8421376:
                return "olive";
            case 8421504:
                return "gray";
            case 12632256:
                return "silver";
            case 16711680:
                return "red";
            case 16711935:
                return "fuchsia";
            case 16776960:
                return "yellow";
            case ViewCompat.MEASURED_SIZE_MASK /* 16777215 */:
                return "white";
            default:
                StringBuilder sb2 = new StringBuilder("#");
                String hexString = Integer.toHexString(i11);
                for (int length = hexString.length(); length < 6; length++) {
                    sb2.append('0');
                }
                sb2.append(hexString);
                return sb2.toString();
        }
    }

    public static String getJustification(int i10) {
        switch (i10) {
            case 0:
                return TtmlNode.START;
            case 1:
                return TtmlNode.CENTER;
            case 2:
                return TtmlNode.END;
            case 3:
            case 4:
                return "justify";
            case 5:
                return TtmlNode.CENTER;
            case 6:
                return TtmlNode.LEFT;
            case 7:
                return TtmlNode.START;
            case 8:
                return TtmlNode.END;
            case 9:
                return "justify";
            default:
                return "";
        }
    }

    public static String getLanguage(int i10) {
        if (i10 == 1024) {
            return "";
        }
        if (i10 == 1033) {
            return "en-us";
        }
        if (i10 == 1049) {
            return "ru-ru";
        }
        if (i10 == 2057) {
            return "en-uk";
        }
        logger.log(5, "Uknown or unmapped language code: ", Integer.valueOf(i10));
        return "";
    }

    public static String getListItemNumberLabel(int i10, int i11) {
        if (i11 != 0) {
            W.k("NYI: toListItemNumberLabel(): ", i11, logger, 3);
        }
        return String.valueOf(i10);
    }

    public static String getOpacity(int i10) {
        int i11 = (int) ((((long) i10) & 4278190080L) >>> 24);
        if (i11 == 0 || i11 == 255) {
            return ".0";
        }
        return "" + (i11 / 255.0f);
    }

    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HWPFDocumentCore loadDoc(DirectoryNode directoryNode) throws IOException {
        try {
            return new HWPFDocument(directoryNode);
        } catch (OldWordFileFormatException unused) {
            return new HWPFOldDocument(directoryNode);
        }
    }

    public static String substringBeforeLast(String str, String str2) {
        int iLastIndexOf;
        return (isEmpty(str) || isEmpty(str2) || (iLastIndexOf = str.lastIndexOf(str2)) == -1) ? str : str.substring(0, iLastIndexOf);
    }

    public static HWPFDocumentCore loadDoc(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return loadDoc(fileInputStream);
        } finally {
            IOUtils.closeQuietly(fileInputStream);
        }
    }

    public static HWPFDocumentCore loadDoc(InputStream inputStream) throws IOException {
        return loadDoc(HWPFDocumentCore.verifyAndBuildPOIFS(inputStream));
    }

    public static HWPFDocumentCore loadDoc(POIFSFileSystem pOIFSFileSystem) throws IOException {
        return loadDoc(pOIFSFileSystem.getRoot());
    }
}
