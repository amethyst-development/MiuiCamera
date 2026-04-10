package org.apache.poi.hsmf.dev;

import A.N;
import A3.H2;
import V1.A;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.apache.poi.hsmf.datatypes.MAPIProperty;

/* JADX INFO: loaded from: classes7.dex */
public class TypesLister {
    private void list(ArrayList<MAPIProperty> arrayList, PrintStream printStream) {
        for (MAPIProperty mAPIProperty : arrayList) {
            String hexString = Integer.toHexString(mAPIProperty.f27278id);
            while (hexString.length() < 4) {
                hexString = SessionDescription.SUPPORTED_SDP_VERSION.concat(hexString);
            }
            int id2 = mAPIProperty.usualType.getId();
            String string = Integer.toString(id2);
            if (id2 > 0) {
                string = A.b(id2, H2.i(string, " / 0x"));
            }
            StringBuilder sbI = N.i("0x", hexString, " - ");
            sbI.append(mAPIProperty.name);
            printStream.println(sbI.toString());
            printStream.println("   " + mAPIProperty.f27278id + " - " + mAPIProperty.usualType.getName() + " (" + string + ") - " + mAPIProperty.mapiProperty);
        }
    }

    public static void main(String[] strArr) {
        TypesLister typesLister = new TypesLister();
        PrintStream printStream = System.out;
        typesLister.listByName(printStream);
        printStream.println();
        typesLister.listById(printStream);
    }

    public void listById(PrintStream printStream) {
        ArrayList<MAPIProperty> arrayList = new ArrayList<>(MAPIProperty.getAll());
        Collections.sort(arrayList, new Comparator<MAPIProperty>() { // from class: org.apache.poi.hsmf.dev.TypesLister.2
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(MAPIProperty mAPIProperty, MAPIProperty mAPIProperty2) {
                int i10 = mAPIProperty.f27278id;
                int i11 = mAPIProperty2.f27278id;
                if (i10 < i11) {
                    return -1;
                }
                return i10 > i11 ? 1 : 0;
            }
        });
        list(arrayList, printStream);
    }

    public void listByName(PrintStream printStream) {
        ArrayList<MAPIProperty> arrayList = new ArrayList<>(MAPIProperty.getAll());
        Collections.sort(arrayList, new Comparator<MAPIProperty>() { // from class: org.apache.poi.hsmf.dev.TypesLister.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(MAPIProperty mAPIProperty, MAPIProperty mAPIProperty2) {
                return mAPIProperty.name.compareTo(mAPIProperty2.name);
            }
        });
        list(arrayList, printStream);
    }
}
