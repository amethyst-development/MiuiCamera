package org.apache.poi.hdgf.chunks;

import Mf.f;
import java.util.ArrayList;
import org.apache.poi.hdgf.chunks.ChunkFactory;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class Chunk {
    protected ChunkFactory.CommandDefinition[] commandDefinitions;
    private Command[] commands;
    private byte[] contents;
    private ChunkHeader header;
    private POILogger logger = POILogFactory.getLogger(Chunk.class);
    private String name;
    private ChunkSeparator separator;
    private ChunkTrailer trailer;

    public static class BlockOffsetCommand extends Command {
        private int offset;

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(int i10) {
            this.offset = i10;
            this.value = Integer.valueOf(i10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX WARN: Illegal instructions before constructor call */
        private BlockOffsetCommand(ChunkFactory.CommandDefinition commandDefinition) {
            AnonymousClass1 anonymousClass1 = null;
            super(commandDefinition, anonymousClass1);
        }
    }

    public Chunk(ChunkHeader chunkHeader, ChunkTrailer chunkTrailer, ChunkSeparator chunkSeparator, byte[] bArr) {
        this.header = chunkHeader;
        this.trailer = chunkTrailer;
        this.separator = chunkSeparator;
        this.contents = bArr;
    }

    public byte[] _getContents() {
        return this.contents;
    }

    public ChunkFactory.CommandDefinition[] getCommandDefinitions() {
        return this.commandDefinitions;
    }

    public Command[] getCommands() {
        return this.commands;
    }

    public ChunkHeader getHeader() {
        return this.header;
    }

    public String getName() {
        return this.name;
    }

    public int getOnDiskSize() {
        int sizeInBytes = this.header.getSizeInBytes() + this.contents.length;
        ChunkTrailer chunkTrailer = this.trailer;
        if (chunkTrailer != null) {
            sizeInBytes += chunkTrailer.trailerData.length;
        }
        ChunkSeparator chunkSeparator = this.separator;
        return chunkSeparator != null ? sizeInBytes + chunkSeparator.separatorData.length : sizeInBytes;
    }

    public ChunkSeparator getSeparator() {
        return this.separator;
    }

    public ChunkTrailer getTrailer() {
        return this.trailer;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0136 A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:45:0x009f, B:48:0x00bf, B:49:0x00cc, B:50:0x00d6, B:54:0x00df, B:55:0x00e7, B:56:0x00f3, B:57:0x00fe, B:59:0x0103, B:61:0x010a, B:64:0x0112, B:66:0x0116, B:69:0x011d, B:71:0x0122, B:72:0x0123, B:73:0x0136, B:75:0x013a), top: B:84:0x009f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processCommands() {
        byte[] bArr;
        if (this.commandDefinitions == null) {
            throw new IllegalStateException("You must supply the command definitions before calling processCommands!");
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            ChunkFactory.CommandDefinition[] commandDefinitionArr = this.commandDefinitions;
            if (i10 >= commandDefinitionArr.length) {
                this.commands = (Command[]) arrayList.toArray(new Command[arrayList.size()]);
                return;
            }
            int type = commandDefinitionArr[i10].getType();
            int offset = this.commandDefinitions[i10].getOffset();
            if (type == 10) {
                this.name = this.commandDefinitions[i10].getName();
            } else if (type != 18) {
                Command blockOffsetCommand = (type == 11 || type == 21) ? new BlockOffsetCommand(this.commandDefinitions[i10]) : new Command(this.commandDefinitions[i10]);
                if (type != 11 && type != 12 && type != 21 && type != 28 && type != 29) {
                    switch (type) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            break;
                        default:
                            switch (type) {
                                case 16:
                                case 17:
                                case 18:
                                    break;
                                default:
                                    if (offset >= 19) {
                                        offset -= 19;
                                    }
                                    break;
                            }
                            break;
                    }
                }
                byte[] bArr2 = this.contents;
                if (offset >= bArr2.length) {
                    POILogger pOILogger = this.logger;
                    StringBuilder sbG = f.g(offset, "Command offset ", " past end of data at ");
                    sbG.append(this.contents.length);
                    pOILogger.log(5, sbG.toString());
                } else if (type != 11) {
                    boolean z4 = true;
                    if (type != 12) {
                        if (type != 21) {
                            if (type == 25) {
                                blockOffsetCommand.value = Short.valueOf(LittleEndian.getShort(bArr2, offset));
                            } else if (type != 26) {
                                switch (type) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                        if (((1 << type) & bArr2[offset]) <= 0) {
                                            z4 = false;
                                        }
                                        blockOffsetCommand.value = Boolean.valueOf(z4);
                                        break;
                                    case 8:
                                        blockOffsetCommand.value = Byte.valueOf(bArr2[offset]);
                                        break;
                                    case 9:
                                        blockOffsetCommand.value = new Double(LittleEndian.getDouble(bArr2, offset));
                                        break;
                                    default:
                                        try {
                                            this.logger.log(3, "Command of type " + type + " not processed!");
                                        } catch (Exception e) {
                                            this.logger.log(7, (Object) ("Unexpected error processing command, ignoring and continuing. Command: " + blockOffsetCommand), (Throwable) e);
                                        }
                                        break;
                                }
                            } else {
                                blockOffsetCommand.value = Integer.valueOf(LittleEndian.getInt(bArr2, offset));
                            }
                        } else if (offset < bArr2.length - 3) {
                            ((BlockOffsetCommand) blockOffsetCommand).setOffset((int) LittleEndian.getUInt(bArr2, offset));
                        }
                    } else if (bArr2.length < 8) {
                        blockOffsetCommand.value = "";
                    } else {
                        int i11 = 8;
                        int length = 8;
                        while (true) {
                            bArr = this.contents;
                            if (i11 < bArr.length - 1 && length == 8) {
                                if (bArr[i11] == 0 && bArr[i11 + 1] == 0) {
                                    length = i11;
                                }
                                i11++;
                            }
                        }
                        if (length == 8) {
                            length = bArr.length;
                        }
                        blockOffsetCommand.value = new String(bArr, 8, length - 8, this.header.getChunkCharset().name());
                    }
                    arrayList.add(blockOffsetCommand);
                }
            }
            i10++;
        }
    }

    public static class Command {
        private ChunkFactory.CommandDefinition definition;
        protected Object value;

        public ChunkFactory.CommandDefinition getDefinition() {
            return this.definition;
        }

        public Object getValue() {
            return this.value;
        }

        private Command(ChunkFactory.CommandDefinition commandDefinition, Object obj) {
            this.definition = commandDefinition;
            this.value = obj;
        }

        private Command(ChunkFactory.CommandDefinition commandDefinition) {
            this(commandDefinition, (Object) null);
        }
    }
}
