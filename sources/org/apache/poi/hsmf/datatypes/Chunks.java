package org.apache.poi.hsmf.datatypes;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class Chunks implements ChunkGroup {
    private List<Chunk> allChunks = new ArrayList();
    public StringChunk conversationTopic;
    public StringChunk displayBCCChunk;
    public StringChunk displayCCChunk;
    public StringChunk displayFromChunk;
    public StringChunk displayToChunk;
    public StringChunk emailFromChunk;
    public ByteChunk htmlBodyChunkBinary;
    public StringChunk htmlBodyChunkString;
    public StringChunk messageClass;
    public StringChunk messageHeaders;
    public StringChunk messageId;
    public MessagePropertiesChunk messageProperties;
    public ByteChunk rtfBodyChunk;
    public StringChunk sentByServerType;
    public StringChunk subjectChunk;
    public MessageSubmissionChunk submissionChunk;
    public StringChunk textBodyChunk;

    public Chunk[] getAll() {
        List<Chunk> list = this.allChunks;
        return (Chunk[]) list.toArray(new Chunk[list.size()]);
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public Chunk[] getChunks() {
        return getAll();
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public void record(Chunk chunk) {
        if (chunk.getChunkId() == MAPIProperty.MESSAGE_CLASS.f27278id) {
            this.messageClass = (StringChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.INTERNET_MESSAGE_ID.f27278id) {
            this.messageId = (StringChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.MESSAGE_SUBMISSION_ID.f27278id) {
            this.submissionChunk = (MessageSubmissionChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.RECEIVED_BY_ADDRTYPE.f27278id) {
            this.sentByServerType = (StringChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.TRANSPORT_MESSAGE_HEADERS.f27278id) {
            this.messageHeaders = (StringChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.CONVERSATION_TOPIC.f27278id) {
            this.conversationTopic = (StringChunk) chunk;
        } else if (chunk.getChunkId() == MAPIProperty.SUBJECT.f27278id) {
            this.subjectChunk = (StringChunk) chunk;
        } else if (chunk.getChunkId() != MAPIProperty.ORIGINAL_SUBJECT.f27278id) {
            if (chunk.getChunkId() == MAPIProperty.DISPLAY_TO.f27278id) {
                this.displayToChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.DISPLAY_CC.f27278id) {
                this.displayCCChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.DISPLAY_BCC.f27278id) {
                this.displayBCCChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.SENDER_EMAIL_ADDRESS.f27278id) {
                this.emailFromChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.SENDER_NAME.f27278id) {
                this.displayFromChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.BODY.f27278id) {
                this.textBodyChunk = (StringChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.BODY_HTML.f27278id) {
                if (chunk instanceof StringChunk) {
                    this.htmlBodyChunkString = (StringChunk) chunk;
                }
                if (chunk instanceof ByteChunk) {
                    this.htmlBodyChunkBinary = (ByteChunk) chunk;
                }
            } else if (chunk.getChunkId() == MAPIProperty.RTF_COMPRESSED.f27278id) {
                this.rtfBodyChunk = (ByteChunk) chunk;
            } else if (chunk.getChunkId() == MAPIProperty.UNKNOWN.f27278id && (chunk instanceof MessagePropertiesChunk)) {
                this.messageProperties = (MessagePropertiesChunk) chunk;
            }
        }
        this.allChunks.add(chunk);
    }
}
