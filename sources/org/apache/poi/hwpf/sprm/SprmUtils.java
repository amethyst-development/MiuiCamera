package org.apache.poi.hwpf.sprm;

import java.util.List;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class SprmUtils {
    public static int addSpecialSprm(short s9, byte[] bArr, List<byte[]> list) {
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        LittleEndian.putShort(bArr2, s9);
        LittleEndian.putShort(bArr2, 2, (short) (bArr.length + 1));
        list.add(bArr2);
        return length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int addSprm(short s9, boolean z4, List<byte[]> list) {
        return addSprm(s9, z4 ? 1 : 0, null, list);
    }

    public static int convertBrcToInt(short[] sArr) {
        byte[] bArr = new byte[4];
        LittleEndian.putShort(bArr, sArr[0]);
        LittleEndian.putShort(bArr, 2, sArr[1]);
        return LittleEndian.getInt(bArr);
    }

    public static byte[] getGrpprl(List<byte[]> list, int i10) {
        byte[] bArr = new byte[i10];
        int length = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            byte[] bArrRemove = list.remove(0);
            System.arraycopy(bArrRemove, 0, bArr, length, bArrRemove.length);
            length += bArrRemove.length;
        }
        return bArr;
    }

    public static byte[] shortArrayToByteArray(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        for (int i10 = 0; i10 < sArr.length; i10++) {
            LittleEndian.putShort(bArr, i10 * 2, sArr[i10]);
        }
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static int addSprm(short s9, int i10, byte[] bArr, List<byte[]> list) {
        byte[] bArr2;
        byte[] bArr3;
        switch ((57344 & s9) >> 13) {
            case 0:
            case 1:
                bArr2 = new byte[]{0, 0, (byte) i10};
                bArr3 = bArr2;
                break;
            case 2:
                bArr2 = new byte[4];
                LittleEndian.putShort(bArr2, 2, (short) i10);
                bArr3 = bArr2;
                break;
            case 3:
                bArr2 = new byte[6];
                LittleEndian.putInt(bArr2, 2, i10);
                bArr3 = bArr2;
                break;
            case 4:
            case 5:
                bArr2 = new byte[4];
                LittleEndian.putShort(bArr2, 2, (short) i10);
                bArr3 = bArr2;
                break;
            case 6:
                bArr3 = new byte[bArr.length + 3];
                bArr3[2] = (byte) bArr.length;
                System.arraycopy(bArr, 0, bArr3, 3, bArr.length);
                break;
            case 7:
                bArr2 = new byte[5];
                byte[] bArr4 = new byte[4];
                LittleEndian.putInt(bArr4, 0, i10);
                System.arraycopy(bArr4, 0, bArr2, 2, 3);
                bArr3 = bArr2;
                break;
            default:
                bArr3 = null;
                break;
        }
        LittleEndian.putShort(bArr3, 0, s9);
        list.add(bArr3);
        return bArr3.length;
    }
}
