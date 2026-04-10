package org.apache.poi.hdgf;

import Mf.f;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.poi.POIDocument;
import org.apache.poi.hdgf.chunks.ChunkFactory;
import org.apache.poi.hdgf.pointers.Pointer;
import org.apache.poi.hdgf.pointers.PointerFactory;
import org.apache.poi.hdgf.streams.PointerContainingStream;
import org.apache.poi.hdgf.streams.Stream;
import org.apache.poi.hdgf.streams.StringsStream;
import org.apache.poi.hdgf.streams.TrailerStream;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class HDGFDiagram extends POIDocument {
    private static final String VISIO_HEADER = "Visio (TM) Drawing\r\n";
    private byte[] _docstream;
    private ChunkFactory chunkFactory;
    private long docSize;
    private PointerFactory ptrFactory;
    private TrailerStream trailer;
    private Pointer trailerPointer;
    private short version;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HDGFDiagram(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public static void main(String[] strArr) throws Exception {
        new HDGFDiagram(new POIFSFileSystem(new FileInputStream(strArr[0]))).debug();
    }

    public void debug() {
        PrintStream printStream = System.err;
        printStream.println("Trailer is at " + this.trailerPointer.getOffset());
        printStream.println("Trailer has type " + this.trailerPointer.getType());
        printStream.println("Trailer has length " + this.trailerPointer.getLength());
        printStream.println("Trailer has format " + ((int) this.trailerPointer.getFormat()));
        for (int i10 = 0; i10 < this.trailer.getPointedToStreams().length; i10++) {
            Stream stream = this.trailer.getPointedToStreams()[i10];
            Pointer pointer = stream.getPointer();
            PrintStream printStream2 = System.err;
            printStream2.println("Looking at pointer " + i10);
            printStream2.println("\tType is " + pointer.getType() + "\t\t" + Integer.toHexString(pointer.getType()));
            printStream2.println("\tOffset is " + pointer.getOffset() + "\t\t" + Long.toHexString((long) pointer.getOffset()));
            printStream2.println("\tAddress is " + pointer.getAddress() + "\t" + Long.toHexString((long) pointer.getAddress()));
            printStream2.println("\tLength is " + pointer.getLength() + "\t\t" + Long.toHexString((long) pointer.getLength()));
            printStream2.println("\tFormat is " + ((int) pointer.getFormat()) + "\t\t" + Long.toHexString((long) pointer.getFormat()));
            StringBuilder sb2 = new StringBuilder("\tCompressed is ");
            sb2.append(pointer.destinationCompressed());
            printStream2.println(sb2.toString());
            printStream2.println("\tStream is " + stream.getClass());
            if (stream instanceof PointerContainingStream) {
                PointerContainingStream pointerContainingStream = (PointerContainingStream) stream;
                if (pointerContainingStream.getPointedToStreams() != null && pointerContainingStream.getPointedToStreams().length > 0) {
                    printStream2.println("\tContains " + pointerContainingStream.getPointedToStreams().length + " other pointers/streams");
                    for (int i11 = 0; i11 < pointerContainingStream.getPointedToStreams().length; i11++) {
                        Pointer pointer2 = pointerContainingStream.getPointedToStreams()[i11].getPointer();
                        PrintStream printStream3 = System.err;
                        StringBuilder sbG = f.g(i11, "\t\t", " - Type is ");
                        sbG.append(pointer2.getType());
                        sbG.append("\t\t");
                        sbG.append(Integer.toHexString(pointer2.getType()));
                        printStream3.println(sbG.toString());
                        printStream3.println("\t\t" + i11 + " - Length is " + pointer2.getLength() + "\t\t" + Long.toHexString(pointer2.getLength()));
                    }
                }
            }
            if (stream instanceof StringsStream) {
                PrintStream printStream4 = System.err;
                printStream4.println("\t\t**strings**");
                printStream4.println("\t\t" + ((StringsStream) stream)._getContentsLength());
            }
        }
    }

    public long getDocumentSize() {
        return this.docSize;
    }

    public Stream[] getTopLevelStreams() {
        return this.trailer.getPointedToStreams();
    }

    public TrailerStream getTrailerStream() {
        return this.trailer;
    }

    @Override // org.apache.poi.POIDocument
    public void write(OutputStream outputStream) {
        throw new IllegalStateException("Writing is not yet implemented, see http://poi.apache.org/hdgf/");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HDGFDiagram(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    @Deprecated
    public HDGFDiagram(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public HDGFDiagram(DirectoryNode directoryNode) throws IOException {
        super(directoryNode);
        this._docstream = new byte[((DocumentEntry) directoryNode.getEntry("VisioDocument")).getSize()];
        directoryNode.createDocumentInputStream("VisioDocument").read(this._docstream);
        String str = new String(this._docstream, 0, 20);
        if (str.equals(VISIO_HEADER)) {
            this.version = LittleEndian.getShort(this._docstream, 26);
            this.docSize = LittleEndian.getUInt(this._docstream, 28);
            this.ptrFactory = new PointerFactory(this.version);
            this.chunkFactory = new ChunkFactory(this.version);
            Pointer pointerCreatePointer = this.ptrFactory.createPointer(this._docstream, 36);
            this.trailerPointer = pointerCreatePointer;
            TrailerStream trailerStream = (TrailerStream) Stream.createStream(pointerCreatePointer, this._docstream, this.chunkFactory, this.ptrFactory);
            this.trailer = trailerStream;
            trailerStream.findChildren(this._docstream);
            return;
        }
        throw new IllegalArgumentException("Wasn't a valid visio document, started with ".concat(str));
    }
}
