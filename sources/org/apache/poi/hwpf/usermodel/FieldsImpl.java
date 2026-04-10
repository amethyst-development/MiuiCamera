package org.apache.poi.hwpf.usermodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.hwpf.model.FieldsDocumentPart;
import org.apache.poi.hwpf.model.FieldsTables;
import org.apache.poi.hwpf.model.PlexOfField;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class FieldsImpl implements Fields {
    private PlexOfFieldComparator comparator = new PlexOfFieldComparator();
    private Map<FieldsDocumentPart, Map<Integer, FieldImpl>> _fieldsByOffset = new HashMap(FieldsDocumentPart.values().length);

    public static final class PlexOfFieldComparator implements Comparator<PlexOfField> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private PlexOfFieldComparator() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(PlexOfField plexOfField, PlexOfField plexOfField2) {
            int fcStart = plexOfField.getFcStart();
            int fcStart2 = plexOfField2.getFcStart();
            if (fcStart < fcStart2) {
                return -1;
            }
            return fcStart == fcStart2 ? 0 : 1;
        }
    }

    public FieldsImpl(FieldsTables fieldsTables) {
        for (FieldsDocumentPart fieldsDocumentPart : FieldsDocumentPart.values()) {
            this._fieldsByOffset.put(fieldsDocumentPart, parseFieldStructure(fieldsTables.getFieldsPLCF(fieldsDocumentPart)));
        }
    }

    private static <T> int binarySearch(List<PlexOfField> list, int i10, int i11, int i12) {
        checkIndexForBinarySearch(list.size(), i10, i11);
        int i13 = i11 - 1;
        int i14 = -1;
        int i15 = i10;
        while (i15 <= i13) {
            i14 = (i15 + i13) >>> 1;
            int fcStart = list.get(i14).getFcStart();
            if (fcStart == i12) {
                return i14;
            }
            if (fcStart < i12) {
                i15 = i14 + 1;
            } else {
                i13 = i14 - 1;
            }
        }
        if (i14 >= 0) {
            return (-i14) - 1;
        }
        int i16 = i11;
        while (i10 < i11) {
            if (i12 < list.get(i10).getFcStart()) {
                i16 = i10;
            }
            i10++;
        }
        return (-i16) - 1;
    }

    private static void checkIndexForBinarySearch(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        if (i10 < i12 || i11 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    private Map<Integer, FieldImpl> parseFieldStructure(List<PlexOfField> list) {
        if (list == null || list.isEmpty()) {
            return new HashMap();
        }
        Collections.sort(list, this.comparator);
        ArrayList<FieldImpl> arrayList = new ArrayList((list.size() / 3) + 1);
        parseFieldStructureImpl(list, 0, list.size(), arrayList);
        HashMap map = new HashMap(arrayList.size());
        for (FieldImpl fieldImpl : arrayList) {
            map.put(Integer.valueOf(fieldImpl.getFieldStartOffset()), fieldImpl);
        }
        return map;
    }

    private void parseFieldStructureImpl(List<PlexOfField> list, int i10, int i11, List<FieldImpl> list2) {
        while (i10 < i11) {
            PlexOfField plexOfField = list.get(i10);
            if (plexOfField.getFld().getBoundaryType() != 19) {
                i10++;
            } else {
                i10++;
                int iBinarySearch = binarySearch(list, i10, i11, plexOfField.getFcEnd());
                if (iBinarySearch >= 0) {
                    PlexOfField plexOfField2 = list.get(iBinarySearch);
                    int boundaryType = plexOfField2.getFld().getBoundaryType();
                    if (boundaryType == 20) {
                        int iBinarySearch2 = binarySearch(list, iBinarySearch, i11, plexOfField2.getFcEnd());
                        if (iBinarySearch2 >= 0) {
                            PlexOfField plexOfField3 = list.get(iBinarySearch2);
                            if (plexOfField3.getFld().getBoundaryType() == 21) {
                                list2.add(new FieldImpl(plexOfField, plexOfField2, plexOfField3));
                                if (plexOfField.getFcStart() + 1 < plexOfField2.getFcStart() - 1) {
                                    parseFieldStructureImpl(list, i10, iBinarySearch, list2);
                                }
                                if (plexOfField2.getFcStart() + 1 < plexOfField3.getFcStart() - 1) {
                                    parseFieldStructureImpl(list, iBinarySearch + 1, iBinarySearch2, list2);
                                }
                                i10 = iBinarySearch2 + 1;
                            }
                        }
                    } else if (boundaryType == 21) {
                        list2.add(new FieldImpl(plexOfField, null, plexOfField2));
                        if (plexOfField.getFcStart() + 1 < plexOfField2.getFcStart() - 1) {
                            parseFieldStructureImpl(list, i10, iBinarySearch, list2);
                        }
                        i10 = iBinarySearch + 1;
                    }
                }
            }
        }
    }

    @Override // org.apache.poi.hwpf.usermodel.Fields
    public Collection<Field> getFields(FieldsDocumentPart fieldsDocumentPart) {
        Map<Integer, FieldImpl> map = this._fieldsByOffset.get(fieldsDocumentPart);
        return (map == null || map.isEmpty()) ? Collections.emptySet() : Collections.unmodifiableCollection(map.values());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFieldByStartOffset(Lorg/apache/poi/hwpf/model/FieldsDocumentPart;I)Lorg/apache/poi/hwpf/usermodel/Field; */
    @Override // org.apache.poi.hwpf.usermodel.Fields
    public FieldImpl getFieldByStartOffset(FieldsDocumentPart fieldsDocumentPart, int i10) {
        Map<Integer, FieldImpl> map = this._fieldsByOffset.get(fieldsDocumentPart);
        if (map == null || map.isEmpty()) {
            return null;
        }
        return map.get(Integer.valueOf(i10));
    }
}
