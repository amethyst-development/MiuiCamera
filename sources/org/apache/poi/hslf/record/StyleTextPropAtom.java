package org.apache.poi.hslf.record;

import A.B2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;
import org.apache.poi.hslf.model.textproperties.AlignmentTextProp;
import org.apache.poi.hslf.model.textproperties.CharFlagsTextProp;
import org.apache.poi.hslf.model.textproperties.ParagraphFlagsTextProp;
import org.apache.poi.hslf.model.textproperties.TextProp;
import org.apache.poi.hslf.model.textproperties.TextPropCollection;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class StyleTextPropAtom extends RecordAtom {
    private static long _type = 4001;
    private byte[] _header;
    private LinkedList<TextPropCollection> charStyles;
    private boolean initialised;
    private LinkedList<TextPropCollection> paragraphStyles;
    private byte[] rawContents;
    private byte[] reserved;
    public static TextProp[] paragraphTextPropTypes = {new TextProp(0, 1, "hasBullet"), new TextProp(0, 2, "hasBulletFont"), new TextProp(0, 4, "hasBulletColor"), new TextProp(0, 8, "hasBulletSize"), new ParagraphFlagsTextProp(), new TextProp(2, 128, "bullet.char"), new TextProp(2, 16, "bullet.font"), new TextProp(2, 64, "bullet.size"), new TextProp(4, 32, "bullet.color"), new AlignmentTextProp(), new TextProp(2, 256, "text.offset"), new TextProp(2, 1024, "bullet.offset"), new TextProp(2, 4096, "linespacing"), new TextProp(2, 8192, "spacebefore"), new TextProp(2, 16384, "spaceafter"), new TextProp(2, 32768, "defaultTabSize"), new TextProp(2, 1048576, "tabStops"), new TextProp(2, 65536, "fontAlign"), new TextProp(2, 655360, "wrapFlags"), new TextProp(2, 2097152, "textDirection")};
    public static TextProp[] characterTextPropTypes = {new TextProp(0, 1, TtmlNode.BOLD), new TextProp(0, 2, TtmlNode.ITALIC), new TextProp(0, 4, TtmlNode.UNDERLINE), new TextProp(0, 8, "unused1"), new TextProp(0, 16, "shadow"), new TextProp(0, 32, "fehint"), new TextProp(0, 64, "unused2"), new TextProp(0, 128, "kumi"), new TextProp(0, 256, "unused3"), new TextProp(0, 512, "emboss"), new TextProp(0, 1024, "nibble1"), new TextProp(0, 2048, "nibble2"), new TextProp(0, 4096, "nibble3"), new TextProp(0, 8192, "nibble4"), new TextProp(0, 16384, "unused4"), new TextProp(0, 32768, "unused5"), new CharFlagsTextProp(), new TextProp(2, 65536, "font.index"), new TextProp(0, 1048576, "pp10ext"), new TextProp(2, 2097152, "asian.font.index"), new TextProp(2, 4194304, "ansi.font.index"), new TextProp(2, 8388608, "symbol.font.index"), new TextProp(2, 131072, "font.size"), new TextProp(4, 262144, "font.color"), new TextProp(2, 524288, "superscript")};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StyleTextPropAtom(byte[] bArr, int i10, int i11) {
        this.initialised = false;
        if (i11 < 18) {
            if (bArr.length - i10 < 18) {
                throw new RuntimeException("Not enough data to form a StyleTextPropAtom (min size 18 bytes long) - found " + (bArr.length - i10));
            }
            i11 = 18;
        }
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        byte[] bArr3 = new byte[i11 - 8];
        this.rawContents = bArr3;
        System.arraycopy(bArr, i10 + 8, bArr3, 0, bArr3.length);
        this.reserved = new byte[0];
        this.paragraphStyles = new LinkedList<>();
        this.charStyles = new LinkedList<>();
    }

    private int getCharactersCovered(LinkedList<TextPropCollection> linkedList) {
        Iterator<TextPropCollection> it = linkedList.iterator();
        int charactersCovered = 0;
        while (it.hasNext()) {
            charactersCovered += it.next().getCharactersCovered();
        }
        return charactersCovered;
    }

    private void updateRawContents() throws IOException {
        if (this.initialised) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i10 = 0; i10 < this.paragraphStyles.size(); i10++) {
                this.paragraphStyles.get(i10).writeOut(byteArrayOutputStream);
            }
            for (int i11 = 0; i11 < this.charStyles.size(); i11++) {
                this.charStyles.get(i11).writeOut(byteArrayOutputStream);
            }
            this.rawContents = byteArrayOutputStream.toByteArray();
        }
    }

    public TextPropCollection addCharacterTextPropCollection(int i10) {
        TextPropCollection textPropCollection = new TextPropCollection(i10);
        this.charStyles.add(textPropCollection);
        return textPropCollection;
    }

    public TextPropCollection addParagraphTextPropCollection(int i10) {
        TextPropCollection textPropCollection = new TextPropCollection(i10, (short) 0);
        this.paragraphStyles.add(textPropCollection);
        return textPropCollection;
    }

    public LinkedList<TextPropCollection> getCharacterStyles() {
        return this.charStyles;
    }

    public int getCharacterTextLengthCovered() {
        return getCharactersCovered(this.charStyles);
    }

    public LinkedList<TextPropCollection> getParagraphStyles() {
        return this.paragraphStyles;
    }

    public int getParagraphTextLengthCovered() {
        return getCharactersCovered(this.paragraphStyles);
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    public void setCharacterStyles(LinkedList<TextPropCollection> linkedList) {
        this.charStyles = linkedList;
    }

    public void setParagraphStyles(LinkedList<TextPropCollection> linkedList) {
        this.paragraphStyles = linkedList;
    }

    public void setParentTextSize(int i10) {
        byte[] bArr;
        byte[] bArr2;
        int i11;
        int i12;
        int i13 = i10;
        int iBuildTextPropList = 0;
        int i14 = 0;
        while (true) {
            bArr = this.rawContents;
            if (iBuildTextPropList >= bArr.length || i14 >= i13) {
                break;
            }
            int i15 = LittleEndian.getInt(bArr, iBuildTextPropList);
            i14 += i15;
            short s9 = LittleEndian.getShort(this.rawContents, iBuildTextPropList + 4);
            int i16 = LittleEndian.getInt(this.rawContents, iBuildTextPropList + 6);
            int i17 = iBuildTextPropList + 10;
            TextPropCollection textPropCollection = new TextPropCollection(i15, s9);
            iBuildTextPropList = i17 + textPropCollection.buildTextPropList(i16, paragraphTextPropTypes, this.rawContents, i17);
            this.paragraphStyles.add(textPropCollection);
            if (iBuildTextPropList < this.rawContents.length && i14 == i10) {
                i13++;
            }
        }
        if (bArr.length > 0 && i14 != (i12 = i10 + 1)) {
            Record.logger.log(5, B2.e(i14, i12, "Problem reading paragraph style runs: textHandled = ", ", text.size+1 = "));
        }
        int i18 = i10;
        int i19 = 0;
        while (true) {
            bArr2 = this.rawContents;
            if (iBuildTextPropList >= bArr2.length || i19 >= i18) {
                break;
            }
            int i20 = LittleEndian.getInt(bArr2, iBuildTextPropList);
            i19 += i20;
            int i21 = LittleEndian.getInt(this.rawContents, iBuildTextPropList + 4);
            int i22 = iBuildTextPropList + 8;
            TextPropCollection textPropCollection2 = new TextPropCollection(i20, (short) -1);
            iBuildTextPropList = i22 + textPropCollection2.buildTextPropList(i21, characterTextPropTypes, this.rawContents, i22);
            this.charStyles.add(textPropCollection2);
            if (iBuildTextPropList < this.rawContents.length && i19 == i10) {
                i18++;
            }
        }
        if (bArr2.length > 0 && i19 != (i11 = i10 + 1)) {
            Record.logger.log(5, B2.e(i19, i11, "Problem reading character style runs: textHandled = ", ", text.size+1 = "));
        }
        byte[] bArr3 = this.rawContents;
        if (iBuildTextPropList < bArr3.length) {
            byte[] bArr4 = new byte[bArr3.length - iBuildTextPropList];
            this.reserved = bArr4;
            System.arraycopy(bArr3, iBuildTextPropList, bArr4, 0, bArr4.length);
        }
        this.initialised = true;
    }

    public void setRawContents(byte[] bArr) {
        this.rawContents = bArr;
        this.reserved = new byte[0];
        this.initialised = false;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("StyleTextPropAtom:\n");
        if (this.initialised) {
            stringBuffer.append("Paragraph properties\n");
            for (TextPropCollection textPropCollection : getParagraphStyles()) {
                stringBuffer.append("  chars covered: " + textPropCollection.getCharactersCovered());
                stringBuffer.append("  special mask flags: 0x" + HexDump.toHex(textPropCollection.getSpecialMask()) + "\n");
                for (TextProp textProp : textPropCollection.getTextPropList()) {
                    stringBuffer.append("    " + textProp.getName() + " = " + textProp.getValue());
                    StringBuilder sb2 = new StringBuilder(" (0x");
                    sb2.append(HexDump.toHex(textProp.getValue()));
                    sb2.append(")\n");
                    stringBuffer.append(sb2.toString());
                }
                stringBuffer.append("  para bytes that would be written: \n");
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    textPropCollection.writeOut(byteArrayOutputStream);
                    stringBuffer.append(HexDump.dump(byteArrayOutputStream.toByteArray(), 0L, 0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            stringBuffer.append("Character properties\n");
            for (TextPropCollection textPropCollection2 : getCharacterStyles()) {
                stringBuffer.append("  chars covered: " + textPropCollection2.getCharactersCovered());
                stringBuffer.append("  special mask flags: 0x" + HexDump.toHex(textPropCollection2.getSpecialMask()) + "\n");
                for (TextProp textProp2 : textPropCollection2.getTextPropList()) {
                    stringBuffer.append("    " + textProp2.getName() + " = " + textProp2.getValue());
                    StringBuilder sb3 = new StringBuilder(" (0x");
                    sb3.append(HexDump.toHex(textProp2.getValue()));
                    sb3.append(")\n");
                    stringBuffer.append(sb3.toString());
                }
                stringBuffer.append("  char bytes that would be written: \n");
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    textPropCollection2.writeOut(byteArrayOutputStream2);
                    stringBuffer.append(HexDump.dump(byteArrayOutputStream2.toByteArray(), 0L, 0));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            stringBuffer.append("Uninitialised, dumping Raw Style Data\n");
        }
        stringBuffer.append("  original byte stream \n");
        stringBuffer.append(HexDump.dump(this.rawContents, 0L, 0));
        return stringBuffer.toString();
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        updateRawContents();
        LittleEndian.putInt(this._header, 4, this.rawContents.length + this.reserved.length);
        outputStream.write(this._header);
        outputStream.write(this.rawContents);
        outputStream.write(this.reserved);
    }

    public StyleTextPropAtom(int i10) {
        this.initialised = false;
        byte[] bArr = new byte[8];
        this._header = bArr;
        this.rawContents = new byte[0];
        this.reserved = new byte[0];
        LittleEndian.putInt(bArr, 2, (short) _type);
        LittleEndian.putInt(this._header, 4, 10);
        this.paragraphStyles = new LinkedList<>();
        this.charStyles = new LinkedList<>();
        this.paragraphStyles.add(new TextPropCollection(i10, (short) 0));
        this.charStyles.add(new TextPropCollection(i10));
        this.initialised = true;
    }
}
