package org.apache.poi.hsmf;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.POIDocument;
import org.apache.poi.hmef.attribute.MAPIRtfAttribute;
import org.apache.poi.hsmf.datatypes.AttachmentChunks;
import org.apache.poi.hsmf.datatypes.ByteChunk;
import org.apache.poi.hsmf.datatypes.Chunk;
import org.apache.poi.hsmf.datatypes.ChunkGroup;
import org.apache.poi.hsmf.datatypes.Chunks;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.hsmf.datatypes.MessageSubmissionChunk;
import org.apache.poi.hsmf.datatypes.NameIdChunks;
import org.apache.poi.hsmf.datatypes.PropertyValue;
import org.apache.poi.hsmf.datatypes.RecipientChunks;
import org.apache.poi.hsmf.datatypes.StringChunk;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.hsmf.exceptions.ChunkNotFoundException;
import org.apache.poi.hsmf.parsers.POIFSChunkParser;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class MAPIMessage extends POIDocument {
    private AttachmentChunks[] attachmentChunks;
    private Chunks mainChunks;
    private NameIdChunks nameIdChunks;
    private RecipientChunks[] recipientChunks;
    private boolean returnNullOnMissingChunk;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MAPIMessage() {
        super(new POIFSFileSystem());
        this.returnNullOnMissingChunk = false;
    }

    private String toSemicolonList(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z4 = true;
        for (String str : strArr) {
            if (str != null) {
                if (z4) {
                    z4 = false;
                } else {
                    stringBuffer.append("; ");
                }
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }

    public AttachmentChunks[] getAttachmentFiles() {
        return this.attachmentChunks;
    }

    public String getConversationTopic() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.conversationTopic);
    }

    public String getDisplayBCC() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.displayBCCChunk);
    }

    public String getDisplayCC() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.displayCCChunk);
    }

    public String getDisplayFrom() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.displayFromChunk);
    }

    public String getDisplayTo() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.displayToChunk);
    }

    public String[] getHeaders() throws ChunkNotFoundException {
        String stringFromChunk = getStringFromChunk(this.mainChunks.messageHeaders);
        if (stringFromChunk == null) {
            return null;
        }
        return stringFromChunk.split("\\r?\\n");
    }

    @Deprecated
    public String getHmtlBody() throws ChunkNotFoundException {
        return getHtmlBody();
    }

    public String getHtmlBody() throws ChunkNotFoundException {
        Chunks chunks = this.mainChunks;
        ByteChunk byteChunk = chunks.htmlBodyChunkBinary;
        return byteChunk != null ? byteChunk.getAs7bitString() : getStringFromChunk(chunks.htmlBodyChunkString);
    }

    public Chunks getMainChunks() {
        return this.mainChunks;
    }

    public String getMessageClass() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.messageClass);
    }

    public Calendar getMessageDate() throws ChunkNotFoundException {
        Chunks chunks = this.mainChunks;
        MessageSubmissionChunk messageSubmissionChunk = chunks.submissionChunk;
        if (messageSubmissionChunk != null) {
            return messageSubmissionChunk.getAcceptedAtTime();
        }
        if (chunks.messageProperties != null) {
            MAPIProperty[] mAPIPropertyArr = {MAPIProperty.CLIENT_SUBMIT_TIME, MAPIProperty.LAST_MODIFICATION_TIME, MAPIProperty.CREATION_TIME};
            for (int i10 = 0; i10 < 3; i10++) {
                PropertyValue value = this.mainChunks.messageProperties.getValue(mAPIPropertyArr[i10]);
                if (value != null) {
                    return ((PropertyValue.TimePropertyValue) value).getValue();
                }
            }
        }
        if (this.returnNullOnMissingChunk) {
            return null;
        }
        throw new ChunkNotFoundException();
    }

    public NameIdChunks getNameIdChunks() {
        return this.nameIdChunks;
    }

    public RecipientChunks[] getRecipientDetailsChunks() {
        return this.recipientChunks;
    }

    public String getRecipientEmailAddress() throws ChunkNotFoundException {
        return toSemicolonList(getRecipientEmailAddressList());
    }

    public String[] getRecipientEmailAddressList() throws ChunkNotFoundException {
        RecipientChunks[] recipientChunksArr = this.recipientChunks;
        if (recipientChunksArr == null || recipientChunksArr.length == 0) {
            throw new ChunkNotFoundException("No recipients section present");
        }
        int length = recipientChunksArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String recipientEmailAddress = this.recipientChunks[i10].getRecipientEmailAddress();
            if (recipientEmailAddress != null) {
                strArr[i10] = recipientEmailAddress;
            } else {
                if (!this.returnNullOnMissingChunk) {
                    throw new ChunkNotFoundException("No email address holding chunks found for the " + (i10 + 1) + "th recipient");
                }
                strArr[i10] = null;
            }
        }
        return strArr;
    }

    public String getRecipientNames() throws ChunkNotFoundException {
        return toSemicolonList(getRecipientNamesList());
    }

    public String[] getRecipientNamesList() throws ChunkNotFoundException {
        RecipientChunks[] recipientChunksArr = this.recipientChunks;
        if (recipientChunksArr == null || recipientChunksArr.length == 0) {
            throw new ChunkNotFoundException("No recipients section present");
        }
        int length = recipientChunksArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String recipientName = this.recipientChunks[i10].getRecipientName();
            if (recipientName == null) {
                throw new ChunkNotFoundException("No display name holding chunks found for the " + (i10 + 1) + "th recipient");
            }
            strArr[i10] = recipientName;
        }
        return strArr;
    }

    public String getRtfBody() throws ChunkNotFoundException {
        ByteChunk byteChunk = this.mainChunks.rtfBodyChunk;
        if (byteChunk == null) {
            if (this.returnNullOnMissingChunk) {
                return null;
            }
            throw new ChunkNotFoundException();
        }
        try {
            return new MAPIRtfAttribute(MAPIProperty.RTF_COMPRESSED, Types.BINARY.getId(), byteChunk.getValue()).getDataString();
        } catch (IOException e) {
            throw new RuntimeException("Shouldn't happen", e);
        }
    }

    public String getStringFromChunk(StringChunk stringChunk) throws ChunkNotFoundException {
        if (stringChunk != null) {
            return stringChunk.getValue();
        }
        if (this.returnNullOnMissingChunk) {
            return null;
        }
        throw new ChunkNotFoundException();
    }

    public String getSubject() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.subjectChunk);
    }

    public String getTextBody() throws ChunkNotFoundException {
        return getStringFromChunk(this.mainChunks.textBodyChunk);
    }

    public void guess7BitEncoding() {
        try {
            String[] headers = getHeaders();
            if (headers != null && headers.length > 0) {
                Pattern patternCompile = Pattern.compile("Content-Type:.*?charset=[\"']?([^;'\"]+)[\"']?", 2);
                for (String str : headers) {
                    if (str.startsWith("Content-Type")) {
                        Matcher matcher = patternCompile.matcher(str);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            if (strGroup.equalsIgnoreCase("utf-8")) {
                                return;
                            }
                            set7BitEncoding(strGroup);
                            return;
                        }
                    }
                }
            }
        } catch (ChunkNotFoundException unused) {
        }
        try {
            String hmtlBody = getHmtlBody();
            if (hmtlBody == null || hmtlBody.length() <= 0) {
                return;
            }
            Matcher matcher2 = Pattern.compile("<META\\s+HTTP-EQUIV=\"Content-Type\"\\s+CONTENT=\"text/html;\\s+charset=(.*?)\"").matcher(hmtlBody);
            if (matcher2.find()) {
                set7BitEncoding(matcher2.group(1));
            }
        } catch (ChunkNotFoundException unused2) {
        }
    }

    public boolean has7BitEncodingStrings() {
        for (Chunk chunk : this.mainChunks.getAll()) {
            if ((chunk instanceof StringChunk) && ((StringChunk) chunk).getType() == Types.ASCII_STRING) {
                return true;
            }
        }
        NameIdChunks nameIdChunks = this.nameIdChunks;
        if (nameIdChunks != null) {
            for (Chunk chunk2 : nameIdChunks.getAll()) {
                if ((chunk2 instanceof StringChunk) && ((StringChunk) chunk2).getType() == Types.ASCII_STRING) {
                    return true;
                }
            }
        }
        for (RecipientChunks recipientChunks : this.recipientChunks) {
            for (Chunk chunk3 : recipientChunks.getAll()) {
                if ((chunk3 instanceof StringChunk) && ((StringChunk) chunk3).getType() == Types.ASCII_STRING) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isReturnNullOnMissingChunk() {
        return this.returnNullOnMissingChunk;
    }

    public void set7BitEncoding(String str) {
        for (Chunk chunk : this.mainChunks.getAll()) {
            if (chunk instanceof StringChunk) {
                ((StringChunk) chunk).set7BitEncoding(str);
            }
        }
        NameIdChunks nameIdChunks = this.nameIdChunks;
        if (nameIdChunks != null) {
            for (Chunk chunk2 : nameIdChunks.getAll()) {
                if (chunk2 instanceof StringChunk) {
                    ((StringChunk) chunk2).set7BitEncoding(str);
                }
            }
        }
        for (RecipientChunks recipientChunks : this.recipientChunks) {
            for (Chunk chunk3 : recipientChunks.getAll()) {
                if (chunk3 instanceof StringChunk) {
                    ((StringChunk) chunk3).set7BitEncoding(str);
                }
            }
        }
    }

    public void setReturnNullOnMissingChunk(boolean z4) {
        this.returnNullOnMissingChunk = z4;
    }

    @Override // org.apache.poi.POIDocument
    public void write(OutputStream outputStream) throws IOException {
        throw new UnsupportedOperationException("Writing isn't yet supported for HSMF, sorry");
    }

    public MAPIMessage(String str) throws IOException {
        this(new FileInputStream(new File(str)));
    }

    public MAPIMessage(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }

    public MAPIMessage(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public MAPIMessage(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    @Deprecated
    public MAPIMessage(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public MAPIMessage(DirectoryNode directoryNode) throws IOException {
        super(directoryNode);
        this.returnNullOnMissingChunk = false;
        ChunkGroup[] chunkGroupArr = POIFSChunkParser.parse(directoryNode);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ChunkGroup chunkGroup : chunkGroupArr) {
            if (chunkGroup instanceof Chunks) {
                this.mainChunks = (Chunks) chunkGroup;
            } else if (chunkGroup instanceof NameIdChunks) {
                this.nameIdChunks = (NameIdChunks) chunkGroup;
            } else if (chunkGroup instanceof RecipientChunks) {
                arrayList2.add((RecipientChunks) chunkGroup);
            }
            if (chunkGroup instanceof AttachmentChunks) {
                arrayList.add((AttachmentChunks) chunkGroup);
            }
        }
        this.attachmentChunks = (AttachmentChunks[]) arrayList.toArray(new AttachmentChunks[arrayList.size()]);
        this.recipientChunks = (RecipientChunks[]) arrayList2.toArray(new RecipientChunks[arrayList2.size()]);
        Arrays.sort(this.attachmentChunks, new AttachmentChunks.AttachmentChunksSorter());
        Arrays.sort(this.recipientChunks, new RecipientChunks.RecipientChunksSorter());
    }
}
