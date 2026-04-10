package org.apache.poi.hsmf.dev;

import A.N;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import org.apache.poi.hsmf.datatypes.Chunk;
import org.apache.poi.hsmf.datatypes.ChunkGroup;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.hsmf.datatypes.PropertiesChunk;
import org.apache.poi.hsmf.datatypes.PropertyValue;
import org.apache.poi.hsmf.parsers.POIFSChunkParser;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class HSMFDump {
    private POIFSFileSystem fs;

    public HSMFDump(POIFSFileSystem pOIFSFileSystem) {
        this.fs = pOIFSFileSystem;
    }

    public static void main(String[] strArr) throws Exception {
        for (String str : strArr) {
            new HSMFDump(new POIFSFileSystem(new FileInputStream(str))).dump();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void dump() throws IOException {
        dump(System.out);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void dump(PrintStream printStream) throws IOException {
        for (ChunkGroup chunkGroup : POIFSChunkParser.parse(this.fs)) {
            printStream.println(chunkGroup.getClass().getSimpleName());
            for (Chunk chunk : chunkGroup.getChunks()) {
                MAPIProperty mAPIProperty = MAPIProperty.get(chunk.getChunkId());
                if (chunk instanceof PropertiesChunk) {
                    PropertiesChunk propertiesChunk = (PropertiesChunk) chunk;
                    printStream.println("   Properties - " + propertiesChunk.getProperties().size() + ":");
                    for (MAPIProperty mAPIProperty2 : propertiesChunk.getProperties().keySet()) {
                        printStream.println("       * " + mAPIProperty2);
                        Iterator<PropertyValue> it = propertiesChunk.getValues(mAPIProperty2).iterator();
                        while (it.hasNext()) {
                            printStream.println("        = " + it.next().toString());
                        }
                    }
                } else {
                    String str = mAPIProperty.f27278id + " - " + mAPIProperty.name;
                    if (mAPIProperty == MAPIProperty.UNKNOWN) {
                        str = chunk.getChunkId() + " - (unknown)";
                    }
                    StringBuilder sbI = N.i("   ", str, " - ");
                    sbI.append(chunk.getType().getName());
                    printStream.println(sbI.toString());
                    printStream.println("       " + chunk.toString());
                }
            }
            printStream.println();
        }
    }
}
