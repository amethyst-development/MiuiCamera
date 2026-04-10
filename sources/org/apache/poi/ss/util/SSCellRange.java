package org.apache.poi.ss.util;

import Mf.f;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellRange;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class SSCellRange<K extends Cell> implements CellRange<K> {
    private final int _firstColumn;
    private final int _firstRow;
    private final K[] _flattenedArray;
    private final int _height;
    private final int _width;

    public static final class ArrayIterator<D> implements Iterator<D> {
        private final D[] _array;
        private int _index = 0;

        public ArrayIterator(D[] dArr) {
            this._array = dArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._index < this._array.length;
        }

        @Override // java.util.Iterator
        public D next() {
            int i10 = this._index;
            D[] dArr = this._array;
            if (i10 >= dArr.length) {
                throw new NoSuchElementException(String.valueOf(this._index));
            }
            this._index = i10 + 1;
            return dArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove cells from this CellRange.");
        }
    }

    private SSCellRange(int i10, int i11, int i12, int i13, K[] kArr) {
        this._firstRow = i10;
        this._firstColumn = i11;
        this._height = i12;
        this._width = i13;
        this._flattenedArray = kArr;
    }

    public static <B extends Cell> SSCellRange<B> create(int i10, int i11, int i12, int i13, List<B> list, Class<B> cls) {
        int size = list.size();
        if (i12 * i13 != size) {
            throw new IllegalArgumentException("Array size mismatch.");
        }
        Cell[] cellArr = (Cell[]) Array.newInstance((Class<?>) cls, size);
        list.toArray(cellArr);
        return new SSCellRange<>(i10, i11, i12, i13, cellArr);
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public K getCell(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 >= this._height) {
            StringBuilder sbG = f.g(i10, "Specified row ", " is outside the allowable range (0..");
            sbG.append(this._height - 1);
            sbG.append(").");
            throw new ArrayIndexOutOfBoundsException(sbG.toString());
        }
        if (i11 >= 0 && i11 < (i12 = this._width)) {
            return this._flattenedArray[(i12 * i10) + i11];
        }
        StringBuilder sbG2 = f.g(i11, "Specified colummn ", " is outside the allowable range (0..");
        sbG2.append(this._width - 1);
        sbG2.append(").");
        throw new ArrayIndexOutOfBoundsException(sbG2.toString());
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public K[][] getCells() {
        Class<?> cls = this._flattenedArray.getClass();
        K[][] kArr = (K[][]) ((Cell[][]) Array.newInstance(cls, this._height));
        Class<?> componentType = cls.getComponentType();
        for (int i10 = this._height - 1; i10 >= 0; i10--) {
            Cell[] cellArr = (Cell[]) Array.newInstance(componentType, this._width);
            int i11 = this._width;
            System.arraycopy(this._flattenedArray, i11 * i10, cellArr, 0, i11);
        }
        return kArr;
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public K[] getFlattenedCells() {
        return (K[]) ((Cell[]) this._flattenedArray.clone());
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public int getHeight() {
        return this._height;
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public String getReferenceText() {
        int i10 = this._firstRow;
        return new CellRangeAddress(i10, (this._height + i10) - 1, this._firstColumn, (this._width + r3) - 1).formatAsString();
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public K getTopLeftCell() {
        return this._flattenedArray[0];
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public int getWidth() {
        return this._width;
    }

    @Override // org.apache.poi.ss.usermodel.CellRange, java.lang.Iterable
    public Iterator<K> iterator() {
        return new ArrayIterator(this._flattenedArray);
    }

    @Override // org.apache.poi.ss.usermodel.CellRange
    public int size() {
        return this._height * this._width;
    }
}
