package org.apache.poi.hdgf.dev;

import A3.H2;
import androidx.concurrent.futures.a;
import java.io.FileInputStream;
import java.io.PrintStream;
import org.apache.poi.hdgf.HDGFDiagram;
import org.apache.poi.hdgf.chunks.Chunk;
import org.apache.poi.hdgf.pointers.Pointer;
import org.apache.poi.hdgf.streams.ChunkStream;
import org.apache.poi.hdgf.streams.PointerContainingStream;
import org.apache.poi.hdgf.streams.Stream;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class VSDDumper {
    public static void dumpStream(Stream stream, int i10) {
        String strG = "";
        for (int i11 = 0; i11 < i10; i11++) {
            strG = a.g(strG, "    ");
        }
        String strG2 = a.g(strG, "    ");
        String strG3 = a.g(strG2, "    ");
        Pointer pointer = stream.getPointer();
        PrintStream printStream = System.out;
        StringBuilder sbI = H2.i(strG, "Stream at\t");
        sbI.append(pointer.getOffset());
        sbI.append(" - ");
        sbI.append(Integer.toHexString(pointer.getOffset()));
        printStream.println(sbI.toString());
        printStream.println(strG + "  Type is\t" + pointer.getType() + " - " + Integer.toHexString(pointer.getType()));
        printStream.println(strG + "  Format is\t" + ((int) pointer.getFormat()) + " - " + Integer.toHexString(pointer.getFormat()));
        printStream.println(strG + "  Length is\t" + pointer.getLength() + " - " + Integer.toHexString(pointer.getLength()));
        if (pointer.destinationCompressed()) {
            int i_getContentsLength = stream._getContentsLength();
            printStream.println(strG + "  DC.Length is\t" + i_getContentsLength + " - " + Integer.toHexString(i_getContentsLength));
        }
        StringBuilder sbI2 = H2.i(strG, "  Compressed is\t");
        sbI2.append(pointer.destinationCompressed());
        printStream.println(sbI2.toString());
        printStream.println(strG + "  Stream is\t" + stream.getClass().getName());
        byte[] bArr_getContents = stream._getStore()._getContents();
        String string = "";
        if (bArr_getContents.length >= 8) {
            for (int i12 = 0; i12 < 8; i12++) {
                if (i12 > 0) {
                    string = a.g(string, ", ");
                }
                StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
                sbG.append((int) bArr_getContents[i12]);
                string = sbG.toString();
            }
        }
        PrintStream printStream2 = System.out;
        printStream2.println(strG + "  First few bytes are\t" + string);
        if (stream instanceof PointerContainingStream) {
            PointerContainingStream pointerContainingStream = (PointerContainingStream) stream;
            StringBuilder sbI3 = H2.i(strG, "  Has ");
            sbI3.append(pointerContainingStream.getPointedToStreams().length);
            sbI3.append(" children:");
            printStream2.println(sbI3.toString());
            for (int i13 = 0; i13 < pointerContainingStream.getPointedToStreams().length; i13++) {
                dumpStream(pointerContainingStream.getPointedToStreams()[i13], i10 + 1);
            }
        }
        if (stream instanceof ChunkStream) {
            ChunkStream chunkStream = (ChunkStream) stream;
            PrintStream printStream3 = System.out;
            StringBuilder sbI4 = H2.i(strG, "  Has ");
            sbI4.append(chunkStream.getChunks().length);
            sbI4.append(" chunks:");
            printStream3.println(sbI4.toString());
            for (int i14 = 0; i14 < chunkStream.getChunks().length; i14++) {
                Chunk chunk = chunkStream.getChunks()[i14];
                PrintStream printStream4 = System.out;
                StringBuilder sbI5 = H2.i(strG2, "");
                sbI5.append(chunk.getName());
                printStream4.println(sbI5.toString());
                printStream4.println(strG2 + "  Length is " + chunk._getContents().length + " (" + Integer.toHexString(chunk._getContents().length) + ")");
                printStream4.println(strG2 + "  OD Size is " + chunk.getOnDiskSize() + " (" + Integer.toHexString(chunk.getOnDiskSize()) + ")");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strG2);
                sb2.append("  T / S is ");
                sb2.append(chunk.getTrailer());
                sb2.append(" / ");
                sb2.append(chunk.getSeparator());
                printStream4.println(sb2.toString());
                printStream4.println(strG2 + "  Holds " + chunk.getCommands().length + " commands");
                for (int i15 = 0; i15 < chunk.getCommands().length; i15++) {
                    Chunk.Command command = chunk.getCommands()[i15];
                    PrintStream printStream5 = System.out;
                    StringBuilder sbI6 = H2.i(strG3, "");
                    sbI6.append(command.getDefinition().getName());
                    sbI6.append(" ");
                    sbI6.append(command.getValue());
                    printStream5.println(sbI6.toString());
                }
            }
        }
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("  VSDDumper <filename>");
            System.exit(1);
        }
        HDGFDiagram hDGFDiagram = new HDGFDiagram(new POIFSFileSystem(new FileInputStream(strArr[0])));
        PrintStream printStream2 = System.out;
        printStream2.println("Opened " + strArr[0]);
        printStream2.println("The document claims a size of " + hDGFDiagram.getDocumentSize() + "   (" + Long.toHexString(hDGFDiagram.getDocumentSize()) + ")");
        printStream2.println();
        dumpStream(hDGFDiagram.getTrailerStream(), 0);
    }
}
