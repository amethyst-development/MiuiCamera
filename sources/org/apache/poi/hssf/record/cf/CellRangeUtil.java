package org.apache.poi.hssf.record.cf;

import K2.j;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.util.CellRangeAddress;

/* JADX INFO: loaded from: classes7.dex */
public final class CellRangeUtil {
    public static final int ENCLOSES = 4;
    public static final int INSIDE = 3;
    public static final int NO_INTERSECTION = 1;
    public static final int OVERLAP = 2;

    private CellRangeUtil() {
    }

    public static boolean contains(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        return le(cellRangeAddress.getFirstRow(), cellRangeAddress2.getFirstRow()) && ge(cellRangeAddress.getLastRow(), cellRangeAddress2.getLastRow()) && le(cellRangeAddress.getFirstColumn(), cellRangeAddress2.getFirstColumn()) && ge(cellRangeAddress.getLastColumn(), cellRangeAddress2.getLastColumn());
    }

    public static CellRangeAddress createEnclosingCellRange(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        if (cellRangeAddress2 == null) {
            return cellRangeAddress.copy();
        }
        return new CellRangeAddress(lt(cellRangeAddress2.getFirstRow(), cellRangeAddress.getFirstRow()) ? cellRangeAddress2.getFirstRow() : cellRangeAddress.getFirstRow(), gt(cellRangeAddress2.getLastRow(), cellRangeAddress.getLastRow()) ? cellRangeAddress2.getLastRow() : cellRangeAddress.getLastRow(), lt(cellRangeAddress2.getFirstColumn(), cellRangeAddress.getFirstColumn()) ? cellRangeAddress2.getFirstColumn() : cellRangeAddress.getFirstColumn(), gt(cellRangeAddress2.getLastColumn(), cellRangeAddress.getLastColumn()) ? cellRangeAddress2.getLastColumn() : cellRangeAddress.getLastColumn());
    }

    private static List cutHorizontally(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (CellRangeAddress cellRangeAddress : toArray(list)) {
            if (cellRangeAddress.getFirstRow() >= i10 || i10 >= cellRangeAddress.getLastRow()) {
                arrayList.add(cellRangeAddress);
            } else {
                arrayList.add(new CellRangeAddress(cellRangeAddress.getFirstRow(), i10, cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastColumn()));
                arrayList.add(new CellRangeAddress(i10 + 1, cellRangeAddress.getLastRow(), cellRangeAddress.getFirstColumn(), cellRangeAddress.getLastColumn()));
            }
        }
        return arrayList;
    }

    private static List cutVertically(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (CellRangeAddress cellRangeAddress : toArray(list)) {
            if (cellRangeAddress.getFirstColumn() >= i10 || i10 >= cellRangeAddress.getLastColumn()) {
                arrayList.add(cellRangeAddress);
            } else {
                arrayList.add(new CellRangeAddress(cellRangeAddress.getFirstRow(), cellRangeAddress.getLastRow(), cellRangeAddress.getFirstColumn(), i10));
                arrayList.add(new CellRangeAddress(cellRangeAddress.getFirstRow(), cellRangeAddress.getLastRow(), i10 + 1, cellRangeAddress.getLastColumn()));
            }
        }
        return arrayList;
    }

    private static boolean ge(int i10, int i11) {
        return !lt(i10, i11);
    }

    private static boolean gt(int i10, int i11) {
        return lt(i11, i10);
    }

    public static boolean hasExactSharedBorder(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        int firstRow = cellRangeAddress2.getFirstRow();
        int lastRow = cellRangeAddress2.getLastRow();
        int firstColumn = cellRangeAddress2.getFirstColumn();
        int lastColumn = cellRangeAddress2.getLastColumn();
        return ((cellRangeAddress.getFirstRow() <= 0 || cellRangeAddress.getFirstRow() - 1 != lastRow) && (firstRow <= 0 || firstRow + (-1) != cellRangeAddress.getLastRow())) ? ((cellRangeAddress.getFirstColumn() > 0 && cellRangeAddress.getFirstColumn() - 1 == lastColumn) || (firstColumn > 0 && cellRangeAddress.getLastColumn() == firstColumn - 1)) && cellRangeAddress.getFirstRow() == firstRow && cellRangeAddress.getLastRow() == lastRow : cellRangeAddress.getFirstColumn() == firstColumn && cellRangeAddress.getLastColumn() == lastColumn;
    }

    public static int intersect(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        int firstRow = cellRangeAddress2.getFirstRow();
        int lastRow = cellRangeAddress2.getLastRow();
        int firstColumn = cellRangeAddress2.getFirstColumn();
        int lastColumn = cellRangeAddress2.getLastColumn();
        if (gt(cellRangeAddress.getFirstRow(), lastRow) || lt(cellRangeAddress.getLastRow(), firstRow) || gt(cellRangeAddress.getFirstColumn(), lastColumn) || lt(cellRangeAddress.getLastColumn(), firstColumn)) {
            return 1;
        }
        if (contains(cellRangeAddress, cellRangeAddress2)) {
            return 3;
        }
        return contains(cellRangeAddress2, cellRangeAddress) ? 4 : 2;
    }

    private static boolean le(int i10, int i11) {
        return i10 == i11 || lt(i10, i11);
    }

    private static boolean lt(int i10, int i11) {
        if (i10 == -1) {
            return false;
        }
        return i11 == -1 || i10 < i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CellRangeAddress[] mergeCellRanges(CellRangeAddress[] cellRangeAddressArr) {
        if (cellRangeAddressArr.length < 1) {
            return cellRangeAddressArr;
        }
        ArrayList arrayList = new ArrayList();
        for (CellRangeAddress cellRangeAddress : cellRangeAddressArr) {
            arrayList.add(cellRangeAddress);
        }
        return toArray(mergeCellRanges(arrayList));
    }

    private static CellRangeAddress[] mergeRanges(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        int iIntersect = intersect(cellRangeAddress, cellRangeAddress2);
        if (iIntersect == 1) {
            if (hasExactSharedBorder(cellRangeAddress, cellRangeAddress2)) {
                return new CellRangeAddress[]{createEnclosingCellRange(cellRangeAddress, cellRangeAddress2)};
            }
            return null;
        }
        if (iIntersect == 2) {
            return resolveRangeOverlap(cellRangeAddress, cellRangeAddress2);
        }
        if (iIntersect == 3) {
            return new CellRangeAddress[]{cellRangeAddress};
        }
        if (iIntersect == 4) {
            return new CellRangeAddress[]{cellRangeAddress2};
        }
        throw new RuntimeException(j.g(iIntersect, "unexpected intersection result (", ")"));
    }

    public static CellRangeAddress[] resolveRangeOverlap(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        if (cellRangeAddress.isFullColumnRange()) {
            if (cellRangeAddress.isFullRowRange()) {
                return null;
            }
            return sliceUp(cellRangeAddress, cellRangeAddress2);
        }
        if (cellRangeAddress.isFullRowRange()) {
            if (cellRangeAddress2.isFullColumnRange()) {
                return null;
            }
            return sliceUp(cellRangeAddress, cellRangeAddress2);
        }
        if (!cellRangeAddress2.isFullColumnRange() && !cellRangeAddress2.isFullRowRange()) {
            return sliceUp(cellRangeAddress, cellRangeAddress2);
        }
        return sliceUp(cellRangeAddress2, cellRangeAddress);
    }

    private static CellRangeAddress[] sliceUp(CellRangeAddress cellRangeAddress, CellRangeAddress cellRangeAddress2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cellRangeAddress2);
        List listCutHorizontally = arrayList;
        if (!cellRangeAddress.isFullColumnRange()) {
            listCutHorizontally = cutHorizontally(cellRangeAddress.getLastRow() + 1, cutHorizontally(cellRangeAddress.getFirstRow(), arrayList));
        }
        List listCutVertically = listCutHorizontally;
        if (!cellRangeAddress.isFullRowRange()) {
            listCutVertically = cutVertically(cellRangeAddress.getLastColumn() + 1, cutVertically(cellRangeAddress.getFirstColumn(), listCutHorizontally));
        }
        CellRangeAddress[] array = toArray(listCutVertically);
        listCutVertically.clear();
        listCutVertically.add(cellRangeAddress);
        for (CellRangeAddress cellRangeAddress3 : array) {
            if (intersect(cellRangeAddress, cellRangeAddress3) != 4) {
                listCutVertically.add(cellRangeAddress3);
            }
        }
        return toArray(listCutVertically);
    }

    private static CellRangeAddress[] toArray(List list) {
        CellRangeAddress[] cellRangeAddressArr = new CellRangeAddress[list.size()];
        list.toArray(cellRangeAddressArr);
        return cellRangeAddressArr;
    }

    private static List mergeCellRanges(List list) {
        while (list.size() > 1) {
            int i10 = 0;
            boolean z4 = false;
            while (i10 < list.size()) {
                CellRangeAddress cellRangeAddress = (CellRangeAddress) list.get(i10);
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < list.size()) {
                    CellRangeAddress[] cellRangeAddressArrMergeRanges = mergeRanges(cellRangeAddress, (CellRangeAddress) list.get(i12));
                    if (cellRangeAddressArrMergeRanges != null) {
                        list.set(i10, cellRangeAddressArrMergeRanges[0]);
                        list.remove(i12);
                        i12--;
                        for (int i13 = 1; i13 < cellRangeAddressArrMergeRanges.length; i13++) {
                            i12++;
                            list.add(i12, cellRangeAddressArrMergeRanges[i13]);
                        }
                        z4 = true;
                    }
                    i12++;
                }
                i10 = i11;
            }
            if (!z4) {
                break;
            }
        }
        return list;
    }
}
