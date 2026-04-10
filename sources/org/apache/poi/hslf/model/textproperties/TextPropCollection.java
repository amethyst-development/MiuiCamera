package org.apache.poi.hslf.model.textproperties;

import A.Q;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedList;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class TextPropCollection {
    private int charactersCovered;
    private int maskSpecial;
    private short reservedField;
    private LinkedList<TextProp> textPropList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextPropCollection(int i10, short s9) {
        this.maskSpecial = 0;
        this.charactersCovered = i10;
        this.reservedField = s9;
        this.textPropList = new LinkedList<>();
    }

    public TextProp addWithName(String str) {
        TextProp textProp = null;
        int i10 = 0;
        while (true) {
            TextProp[] textPropArr = StyleTextPropAtom.characterTextPropTypes;
            if (i10 >= textPropArr.length) {
                break;
            }
            if (textPropArr[i10].getName().equals(str)) {
                textProp = StyleTextPropAtom.characterTextPropTypes[i10];
            }
            i10++;
        }
        int i11 = 0;
        while (true) {
            TextProp[] textPropArr2 = StyleTextPropAtom.paragraphTextPropTypes;
            if (i11 >= textPropArr2.length) {
                break;
            }
            if (textPropArr2[i11].getName().equals(str)) {
                textProp = StyleTextPropAtom.paragraphTextPropTypes[i11];
            }
            i11++;
        }
        if (textProp == null) {
            throw new IllegalArgumentException(Q.e("No TextProp with name ", str, " is defined to add from"));
        }
        TextProp textProp2 = (TextProp) textProp.clone();
        int i12 = 0;
        for (int i13 = 0; i13 < this.textPropList.size(); i13++) {
            if (textProp2.getMask() > this.textPropList.get(i13).getMask()) {
                i12++;
            }
        }
        this.textPropList.add(i12, textProp2);
        return textProp2;
    }

    public int buildTextPropList(int i10, TextProp[] textPropArr, byte[] bArr, int i11) {
        int i12;
        int size = 0;
        for (int i13 = 0; i13 < textPropArr.length; i13++) {
            if ((textPropArr[i13].getMask() & i10) != 0) {
                int i14 = i11 + size;
                if (i14 >= bArr.length) {
                    this.maskSpecial |= textPropArr[i13].getMask();
                    return size;
                }
                TextProp textProp = (TextProp) textPropArr[i13].clone();
                if (textProp.getSize() == 2) {
                    i12 = LittleEndian.getShort(bArr, i14);
                } else if (textProp.getSize() == 4) {
                    i12 = LittleEndian.getInt(bArr, i14);
                } else if (textProp.getSize() == 0) {
                    this.maskSpecial |= textPropArr[i13].getMask();
                } else {
                    i12 = 0;
                }
                textProp.setValue(i12);
                size += textProp.getSize();
                this.textPropList.add(textProp);
            }
        }
        return size;
    }

    public TextProp findByName(String str) {
        for (int i10 = 0; i10 < this.textPropList.size(); i10++) {
            TextProp textProp = this.textPropList.get(i10);
            if (textProp.getName().equals(str)) {
                return textProp;
            }
        }
        return null;
    }

    public int getCharactersCovered() {
        return this.charactersCovered;
    }

    public short getReservedField() {
        return this.reservedField;
    }

    public int getSpecialMask() {
        return this.maskSpecial;
    }

    public LinkedList<TextProp> getTextPropList() {
        return this.textPropList;
    }

    public void setReservedField(short s9) {
        this.reservedField = s9;
    }

    public void updateTextSize(int i10) {
        this.charactersCovered = i10;
    }

    public void writeOut(OutputStream outputStream) throws IOException {
        Record.writeLittleEndian(this.charactersCovered, outputStream);
        short s9 = this.reservedField;
        if (s9 > -1) {
            Record.writeLittleEndian(s9, outputStream);
        }
        int i10 = this.maskSpecial;
        for (int i11 = 0; i11 < this.textPropList.size(); i11++) {
            TextProp textProp = this.textPropList.get(i11);
            if (!(textProp instanceof BitMaskTextProp) || i10 == 0) {
                int writeMask = textProp.getWriteMask();
                i10 |= writeMask;
            }
        }
        Record.writeLittleEndian(i10, outputStream);
        for (int i12 = 0; i12 < this.textPropList.size(); i12++) {
            TextProp textProp2 = this.textPropList.get(i12);
            int value = textProp2.getValue();
            if (textProp2.getSize() == 2) {
                Record.writeLittleEndian((short) value, outputStream);
            } else if (textProp2.getSize() == 4) {
                Record.writeLittleEndian(value, outputStream);
            }
        }
    }

    public TextPropCollection(int i10) {
        this.maskSpecial = 0;
        this.charactersCovered = i10;
        this.reservedField = (short) -1;
        this.textPropList = new LinkedList<>();
    }
}
