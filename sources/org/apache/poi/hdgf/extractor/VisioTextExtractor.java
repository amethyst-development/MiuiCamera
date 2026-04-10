package org.apache.poi.hdgf.extractor;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hdgf.HDGFDiagram;
import org.apache.poi.hdgf.chunks.Chunk;
import org.apache.poi.hdgf.streams.ChunkStream;
import org.apache.poi.hdgf.streams.PointerContainingStream;
import org.apache.poi.hdgf.streams.Stream;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class VisioTextExtractor extends POIOLE2TextExtractor {
    private HDGFDiagram hdgf;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VisioTextExtractor(HDGFDiagram hDGFDiagram) {
        super(hDGFDiagram);
        this.hdgf = hDGFDiagram;
    }

    private void findText(Stream stream, ArrayList<String> arrayList) {
        Chunk.Command command;
        if (stream instanceof PointerContainingStream) {
            PointerContainingStream pointerContainingStream = (PointerContainingStream) stream;
            for (int i10 = 0; i10 < pointerContainingStream.getPointedToStreams().length; i10++) {
                findText(pointerContainingStream.getPointedToStreams()[i10], arrayList);
            }
        }
        if (stream instanceof ChunkStream) {
            ChunkStream chunkStream = (ChunkStream) stream;
            for (int i11 = 0; i11 < chunkStream.getChunks().length; i11++) {
                Chunk chunk = chunkStream.getChunks()[i11];
                if (chunk != null && chunk.getName() != null && chunk.getName().equals("Text") && chunk.getCommands().length > 0 && (command = chunk.getCommands()[0]) != null && command.getValue() != null) {
                    String string = command.getValue().toString();
                    if (!string.equals("") && !string.equals("\n")) {
                        arrayList.add(string);
                    }
                }
            }
        }
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("   VisioTextExtractor <file.vsd>");
            System.exit(1);
        }
        System.out.print(new VisioTextExtractor(new FileInputStream(strArr[0])).getText());
    }

    public String[] getAllText() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < this.hdgf.getTopLevelStreams().length; i10++) {
            findText(this.hdgf.getTopLevelStreams()[i10], arrayList);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        String[] allText = getAllText();
        for (int i10 = 0; i10 < allText.length; i10++) {
            stringBuffer.append(allText[i10]);
            if (!allText[i10].endsWith("\r") && !allText[i10].endsWith("\n")) {
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public VisioTextExtractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public VisioTextExtractor(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    public VisioTextExtractor(DirectoryNode directoryNode) throws IOException {
        this(new HDGFDiagram(directoryNode));
    }

    @Deprecated
    public VisioTextExtractor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HDGFDiagram(directoryNode, pOIFSFileSystem));
    }

    public VisioTextExtractor(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }
}
