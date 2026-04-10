package org.apache.poi.hslf.dev;

import Mf.f;
import java.io.PrintStream;
import java.util.LinkedList;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.model.textproperties.BitMaskTextProp;
import org.apache.poi.hslf.model.textproperties.TextProp;
import org.apache.poi.hslf.model.textproperties.TextPropCollection;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.SlideListWithText;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class TextStyleListing {
    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        Record[] records = new HSLFSlideShow(strArr[0]).getRecords();
        for (int i10 = 0; i10 < records.length; i10++) {
            if (records[i10].getRecordType() == 1000) {
                for (Record record : records[i10].getChildRecords()) {
                    if (record instanceof SlideListWithText) {
                        Record[] childRecords = record.getChildRecords();
                        int length = -1;
                        for (int i11 = 0; i11 < childRecords.length; i11++) {
                            Record record2 = childRecords[i11];
                            if (record2 instanceof TextCharsAtom) {
                                length = ((TextCharsAtom) record2).getText().length();
                            }
                            Record record3 = childRecords[i11];
                            if (record3 instanceof TextBytesAtom) {
                                length = ((TextBytesAtom) record3).getText().length();
                            }
                            Record record4 = childRecords[i11];
                            if (record4 instanceof StyleTextPropAtom) {
                                StyleTextPropAtom styleTextPropAtom = (StyleTextPropAtom) record4;
                                styleTextPropAtom.setParentTextSize(length);
                                showStyleTextPropAtom(styleTextPropAtom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void showStyleTextPropAtom(StyleTextPropAtom styleTextPropAtom) {
        PrintStream printStream = System.out;
        printStream.println("\nFound a StyleTextPropAtom");
        LinkedList<TextPropCollection> paragraphStyles = styleTextPropAtom.getParagraphStyles();
        printStream.println("Contains " + paragraphStyles.size() + " paragraph styles:");
        for (int i10 = 0; i10 < paragraphStyles.size(); i10++) {
            TextPropCollection textPropCollection = paragraphStyles.get(i10);
            PrintStream printStream2 = System.out;
            printStream2.println(" In paragraph styling " + i10 + ":");
            StringBuilder sb2 = new StringBuilder("  Characters covered is ");
            sb2.append(textPropCollection.getCharactersCovered());
            printStream2.println(sb2.toString());
            showTextProps(textPropCollection);
        }
        LinkedList<TextPropCollection> characterStyles = styleTextPropAtom.getCharacterStyles();
        System.out.println("Contains " + characterStyles.size() + " character styles:");
        for (int i11 = 0; i11 < characterStyles.size(); i11++) {
            TextPropCollection textPropCollection2 = characterStyles.get(i11);
            PrintStream printStream3 = System.out;
            printStream3.println("  In character styling " + i11 + ":");
            StringBuilder sb3 = new StringBuilder("    Characters covered is ");
            sb3.append(textPropCollection2.getCharactersCovered());
            printStream3.println(sb3.toString());
            showTextProps(textPropCollection2);
        }
    }

    public static void showTextProps(TextPropCollection textPropCollection) {
        LinkedList<TextProp> textPropList = textPropCollection.getTextPropList();
        System.out.println("    Contains " + textPropList.size() + " TextProps");
        for (int i10 = 0; i10 < textPropList.size(); i10++) {
            TextProp textProp = textPropList.get(i10);
            PrintStream printStream = System.out;
            StringBuilder sbG = f.g(i10, "      ", " - ");
            sbG.append(textProp.getName());
            printStream.println(sbG.toString());
            printStream.println("          = " + textProp.getValue());
            printStream.println("          @ " + textProp.getMask());
            if (textProp instanceof BitMaskTextProp) {
                BitMaskTextProp bitMaskTextProp = (BitMaskTextProp) textProp;
                String[] subPropNames = bitMaskTextProp.getSubPropNames();
                boolean[] subPropMatches = bitMaskTextProp.getSubPropMatches();
                for (int i11 = 0; i11 < subPropNames.length; i11++) {
                    PrintStream printStream2 = System.out;
                    StringBuilder sbG2 = f.g(i11, "            -> ", " - ");
                    sbG2.append(subPropNames[i11]);
                    printStream2.println(sbG2.toString());
                    printStream2.println("               " + i11 + " = " + subPropMatches[i11]);
                }
            }
        }
    }
}
