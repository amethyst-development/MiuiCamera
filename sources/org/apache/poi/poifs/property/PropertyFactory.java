package org.apache.poi.poifs.property;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.poifs.storage.ListManagedBlock;

/* JADX INFO: loaded from: classes7.dex */
class PropertyFactory {
    private PropertyFactory() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List<Property> convertToProperties(ListManagedBlock[] listManagedBlockArr) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (ListManagedBlock listManagedBlock : listManagedBlockArr) {
            convertToProperties(listManagedBlock.getData(), arrayList);
        }
        return arrayList;
    }

    public static void convertToProperties(byte[] bArr, List<Property> list) throws IOException {
        int length = bArr.length / 128;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            byte b = bArr[i10 + 66];
            if (b == 1) {
                list.add(new DirectoryProperty(list.size(), bArr, i10));
            } else if (b == 2) {
                list.add(new DocumentProperty(list.size(), bArr, i10));
            } else if (b != 5) {
                list.add(null);
            } else {
                list.add(new RootProperty(list.size(), bArr, i10));
            }
            i10 += 128;
        }
    }
}
