package org.apache.poi.hdgf.chunks;

import Mf.f;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkFactory {
    private static String chunkTableName = "/org/apache/poi/hdgf/chunks_parse_cmds.tbl";
    private static POILogger logger = POILogFactory.getLogger(ChunkFactory.class);
    private Hashtable<Integer, CommandDefinition[]> chunkCommandDefinitions = new Hashtable<>();
    private int version;

    public class CommandDefinition {
        private String name;
        private int offset;
        private int type;

        public CommandDefinition(int i10, int i11, String str) {
            this.type = i10;
            this.offset = i11;
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        public int getOffset() {
            return this.offset;
        }

        public int getType() {
            return this.type;
        }
    }

    public ChunkFactory(int i10) throws IOException {
        this.version = i10;
        processChunkParseCommands();
    }

    private void processChunkParseCommands() throws IOException {
        InputStream resourceAsStream = ChunkFactory.class.getResourceAsStream(chunkTableName);
        if (resourceAsStream == null) {
            throw new IllegalStateException("Unable to find HDGF chunk definition on the classpath - " + chunkTableName);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                resourceAsStream.close();
                return;
            }
            if (!line.startsWith("#") && !line.startsWith(" ") && !line.startsWith("\t") && line.length() != 0) {
                if (!line.startsWith(TtmlNode.START)) {
                    throw new IllegalStateException("Expecting start xxx, found ".concat(line));
                }
                int i10 = Integer.parseInt(line.substring(6));
                ArrayList arrayList = new ArrayList();
                while (true) {
                    String line2 = bufferedReader.readLine();
                    if (line2.startsWith(TtmlNode.END)) {
                        break;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(line2, " ");
                    arrayList.add(new CommandDefinition(Integer.parseInt(stringTokenizer.nextToken()), Integer.parseInt(stringTokenizer.nextToken()), stringTokenizer.nextToken("\uffff").substring(1)));
                }
                this.chunkCommandDefinitions.put(Integer.valueOf(i10), (CommandDefinition[]) arrayList.toArray(new CommandDefinition[arrayList.size()]));
            }
        }
    }

    public Chunk createChunk(byte[] bArr, int i10) {
        ChunkTrailer chunkTrailer;
        ChunkHeader chunkHeaderCreateChunkHeader = ChunkHeader.createChunkHeader(this.version, bArr, i10);
        if (chunkHeaderCreateChunkHeader.length < 0) {
            throw new IllegalArgumentException("Found a chunk with a negative length, which isn't allowed");
        }
        int sizeInBytes = chunkHeaderCreateChunkHeader.getSizeInBytes() + chunkHeaderCreateChunkHeader.getLength() + i10;
        if (sizeInBytes > bArr.length) {
            logger.log(5, "Header called for " + chunkHeaderCreateChunkHeader.getLength() + " bytes, but that would take us passed the end of the data!");
            int length = bArr.length;
            chunkHeaderCreateChunkHeader.length = (bArr.length - i10) - chunkHeaderCreateChunkHeader.getSizeInBytes();
            if (chunkHeaderCreateChunkHeader.hasTrailer()) {
                chunkHeaderCreateChunkHeader.length -= 8;
                length -= 8;
            }
            sizeInBytes = length;
            if (chunkHeaderCreateChunkHeader.hasSeparator()) {
                chunkHeaderCreateChunkHeader.length -= 4;
                sizeInBytes -= 4;
            }
        }
        ChunkSeparator chunkSeparator = null;
        if (!chunkHeaderCreateChunkHeader.hasTrailer()) {
            chunkTrailer = null;
        } else if (sizeInBytes <= bArr.length - 8) {
            chunkTrailer = new ChunkTrailer(bArr, sizeInBytes);
            sizeInBytes += 8;
        } else {
            POILogger pOILogger = logger;
            StringBuilder sbG = f.g(sizeInBytes, "Header claims a length to ", " there's then no space for the trailer in the data (");
            sbG.append(bArr.length);
            sbG.append(")");
            pOILogger.log(7, sbG.toString());
            chunkTrailer = null;
        }
        if (chunkHeaderCreateChunkHeader.hasSeparator()) {
            if (sizeInBytes <= bArr.length - 4) {
                chunkSeparator = new ChunkSeparator(bArr, sizeInBytes);
            } else {
                POILogger pOILogger2 = logger;
                StringBuilder sbG2 = f.g(sizeInBytes, "Header claims a length to ", " there's then no space for the separator in the data (");
                sbG2.append(bArr.length);
                sbG2.append(")");
                pOILogger2.log(7, sbG2.toString());
            }
        }
        int length2 = chunkHeaderCreateChunkHeader.getLength();
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, chunkHeaderCreateChunkHeader.getSizeInBytes() + i10, bArr2, 0, length2);
        Chunk chunk = new Chunk(chunkHeaderCreateChunkHeader, chunkTrailer, chunkSeparator, bArr2);
        CommandDefinition[] commandDefinitionArr = this.chunkCommandDefinitions.get(Integer.valueOf(chunkHeaderCreateChunkHeader.getType()));
        if (commandDefinitionArr == null) {
            commandDefinitionArr = new CommandDefinition[0];
        }
        chunk.commandDefinitions = commandDefinitionArr;
        chunk.processCommands();
        return chunk;
    }

    public int getVersion() {
        return this.version;
    }
}
