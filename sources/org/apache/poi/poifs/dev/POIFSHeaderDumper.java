package org.apache.poi.poifs.dev;

import java.io.FileInputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.apache.poi.poifs.common.POIFSBigBlockSize;
import org.apache.poi.poifs.property.PropertyTable;
import org.apache.poi.poifs.storage.BlockAllocationTableReader;
import org.apache.poi.poifs.storage.HeaderBlock;
import org.apache.poi.poifs.storage.ListManagedBlock;
import org.apache.poi.poifs.storage.RawDataBlockList;
import org.apache.poi.poifs.storage.SmallBlockTableReader;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.IntList;

/* JADX INFO: loaded from: classes7.dex */
public class POIFSHeaderDumper {
    public static void displayBATReader(BlockAllocationTableReader blockAllocationTableReader) throws Exception {
        System.out.println("Sectors, as referenced from the FAT:");
        Field declaredField = blockAllocationTableReader.getClass().getDeclaredField("_entries");
        declaredField.setAccessible(true);
        IntList intList = (IntList) declaredField.get(blockAllocationTableReader);
        for (int i10 = 0; i10 < intList.size(); i10++) {
            int i11 = intList.get(i10);
            String string = Integer.toString(i11);
            if (i11 == -2) {
                string = "End Of Chain";
            } else if (i11 == -4) {
                string = "DI Fat Block";
            } else if (i11 == -3) {
                string = "Normal Fat Block";
            } else if (i11 == -1) {
                string = "Block Not Used (Free)";
            }
            System.out.println("  Block  # " + i10 + " -> " + string);
        }
        System.out.println("");
    }

    public static void displayHeader(HeaderBlock headerBlock) throws Exception {
        PrintStream printStream = System.out;
        printStream.println("Header Details:");
        printStream.println(" Block size: " + headerBlock.getBigBlockSize().getBigBlockSize());
        printStream.println(" BAT (FAT) header blocks: " + headerBlock.getBATArray().length);
        printStream.println(" BAT (FAT) block count: " + headerBlock.getBATCount());
        printStream.println(" XBAT (FAT) block count: " + headerBlock.getXBATCount());
        printStream.println(" XBAT (FAT) block 1 at: " + headerBlock.getXBATIndex());
        printStream.println(" SBAT (MiniFAT) block count: " + headerBlock.getSBATCount());
        printStream.println(" SBAT (MiniFAT) block 1 at: " + headerBlock.getSBATStart());
        printStream.println(" Property table at: " + headerBlock.getPropertyStart());
        printStream.println("");
    }

    public static void displayRawBlocksSummary(RawDataBlockList rawDataBlockList) throws Exception {
        PrintStream printStream = System.out;
        printStream.println("Raw Blocks Details:");
        printStream.println(" Number of blocks: " + rawDataBlockList.blockCount());
        Method declaredMethod = rawDataBlockList.getClass().getSuperclass().getDeclaredMethod("get", Integer.TYPE);
        declaredMethod.setAccessible(true);
        for (int i10 = 0; i10 < Math.min(16, rawDataBlockList.blockCount()); i10++) {
            ListManagedBlock listManagedBlock = (ListManagedBlock) declaredMethod.invoke(rawDataBlockList, Integer.valueOf(i10));
            int iMin = Math.min(48, listManagedBlock.getData().length);
            byte[] bArr = new byte[iMin];
            System.arraycopy(listManagedBlock.getData(), 0, bArr, 0, iMin);
            PrintStream printStream2 = System.out;
            printStream2.println(" Block #" + i10 + ":");
            printStream2.println(HexDump.dump(bArr, 0L, 0));
        }
        System.out.println("");
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            System.err.println("Must specify at least one file to view");
            System.exit(1);
        }
        for (String str : strArr) {
            viewFile(str);
        }
    }

    public static void viewFile(String str) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(str);
        HeaderBlock headerBlock = new HeaderBlock(fileInputStream);
        displayHeader(headerBlock);
        POIFSBigBlockSize bigBlockSize = headerBlock.getBigBlockSize();
        RawDataBlockList rawDataBlockList = new RawDataBlockList(fileInputStream, bigBlockSize);
        displayRawBlocksSummary(rawDataBlockList);
        displayBATReader(new BlockAllocationTableReader(headerBlock.getBigBlockSize(), headerBlock.getBATCount(), headerBlock.getBATArray(), headerBlock.getXBATCount(), headerBlock.getXBATIndex(), rawDataBlockList));
        SmallBlockTableReader.getSmallDocumentBlocks(bigBlockSize, rawDataBlockList, new PropertyTable(headerBlock, rawDataBlockList).getRoot(), headerBlock.getSBATStart());
    }
}
