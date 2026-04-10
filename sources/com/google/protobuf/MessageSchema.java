package com.google.protobuf;

import A.B2;
import A.N;
import A.X;
import androidx.constraintlayout.core.a;
import com.google.protobuf.ArrayDecoders;
import com.google.protobuf.ByteString;
import com.google.protobuf.FieldSet;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class MessageSchema<T> implements Schema<T> {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();

    /* JADX INFO: renamed from: com.google.protobuf.MessageSchema$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i10, int i11, MessageLite messageLite, boolean z4, boolean z7, int[] iArr2, int i12, int i13, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i10;
        this.maxFieldNumber = i11;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.proto3 = z4;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z7;
        this.intArray = iArr2;
        this.checkInitializedCount = i12;
        this.repeatedFieldOffsetStart = i13;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    private boolean arePresentForEquals(T t10, T t11, int i10) {
        return isFieldPresent(t10, i10) == isFieldPresent(t11, i10);
    }

    private static <T> boolean booleanAt(T t10, long j10) {
        return UnsafeUtil.getBoolean(t10, j10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: java.util.Map<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i10, int i11, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32;
        int iDecodeVarint322 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
        int i12 = registers.int1;
        if (i12 < 0 || i12 > i11 - iDecodeVarint322) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i13 = iDecodeVarint322 + i12;
        Object obj = metadata.defaultKey;
        Object obj2 = metadata.defaultValue;
        while (iDecodeVarint322 < i13) {
            int i14 = iDecodeVarint322 + 1;
            int i15 = bArr[iDecodeVarint322];
            if (i15 < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(i15, bArr, i14, registers);
                i15 = registers.int1;
            } else {
                iDecodeVarint32 = i14;
            }
            int i16 = i15 >>> 3;
            int i17 = i15 & 7;
            if (i16 != 1) {
                if (i16 == 2 && i17 == metadata.valueType.getWireType()) {
                    iDecodeVarint322 = decodeMapEntryValue(bArr, iDecodeVarint32, i11, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                } else {
                    iDecodeVarint322 = ArrayDecoders.skipField(i15, bArr, iDecodeVarint32, i11, registers);
                }
            } else if (i17 == metadata.keyType.getWireType()) {
                iDecodeVarint322 = decodeMapEntryValue(bArr, iDecodeVarint32, i11, metadata.keyType, null, registers);
                obj = registers.object1;
            } else {
                iDecodeVarint322 = ArrayDecoders.skipField(i15, bArr, iDecodeVarint32, i11, registers);
            }
        }
        if (iDecodeVarint322 != i13) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i13;
    }

    private int decodeMapEntryValue(byte[] bArr, int i10, int i11, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(bArr, i10, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i10));
                return i10 + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint642 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return iDecodeVarint642;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) cls), bArr, i10, i11, registers);
            case 15:
                int iDecodeVarint322 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return iDecodeVarint322;
            case 16:
                int iDecodeVarint643 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return iDecodeVarint643;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(bArr, i10, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t10, long j10) {
        return UnsafeUtil.getDouble(t10, j10);
    }

    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: java.util.Map<?, ?>, java.util.Map<K, V> */
    private final <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i10, UB ub2, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i10);
        Object object = UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i10)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i10)) == null) ? ub2 : (UB) filterUnknownEnumMap(i10, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub2, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int i10, int i11, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub2, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = unknownFieldSchema.newBuilder();
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub2, i11, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub2;
    }

    private static <T> float floatAt(T t10, long j10) {
        return UnsafeUtil.getFloat(t10, j10);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i10) {
        return (Internal.EnumVerifier) this.objects[a.e(i10, 3, 2, 1)];
    }

    private Object getMapFieldDefaultEntry(int i10) {
        return this.objects[(i10 / 3) * 2];
    }

    private Schema getMessageFieldSchema(int i10) {
        int i11 = (i10 / 3) * 2;
        Schema schema = (Schema) this.objects[i11];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i11 + 1]);
        this.objects[i11] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int getSerializedSizeProto2(T t10) {
        int i10;
        int i11;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeBytesSize;
        int iComputeSizeMessage;
        int iComputeSFixed32Size;
        boolean z4;
        int iComputeSizeFixed32List;
        Unsafe unsafe = UNSAFE;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int iB = 0;
        int i15 = 0;
        while (i14 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i14);
            int iNumberAt = numberAt(i14);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                i10 = this.buffer[i14 + 2];
                int i16 = i10 & i12;
                i11 = 1 << (i10 >>> 20);
                if (i16 != i13) {
                    i15 = unsafe.getInt(t10, i16);
                    i13 = i16;
                }
            } else {
                i10 = (!this.useCachedSizeField || iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i14 + 2] & i12;
                i11 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if ((i15 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if ((i15 & i11) != 0) {
                        Object object = unsafe.getObject(t10, jOffset);
                        iComputeBytesSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        iB = iComputeBytesSize + iB;
                    }
                    break;
                case 9:
                    if ((i15 & i11) != 0) {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                        iB += iComputeSizeMessage;
                    }
                    break;
                case 10:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if ((i15 & i11) != 0) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iB += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if ((i15 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 19:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 20:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 21:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 22:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 23:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 24:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 25:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 26:
                    iComputeSizeMessage = SchemaUtil.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t10, jOffset));
                    iB += iComputeSizeMessage;
                    break;
                case 27:
                    iComputeSizeMessage = SchemaUtil.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                    iB += iComputeSizeMessage;
                    break;
                case 28:
                    iComputeSizeMessage = SchemaUtil.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t10, jOffset));
                    iB += iComputeSizeMessage;
                    break;
                case 29:
                    iComputeSizeMessage = SchemaUtil.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 30:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 31:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 32:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 33:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 34:
                    z4 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t10, jOffset), false);
                    iB += iComputeSizeFixed32List;
                    break;
                case 35:
                    int iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag, iB);
                    }
                    break;
                case 36:
                    int iComputeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag, iB);
                    }
                    break;
                case 37:
                    int iComputeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeInt64ListNoTag, iB);
                    }
                    break;
                case 38:
                    int iComputeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeUInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeUInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeUInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeUInt64ListNoTag, iB);
                    }
                    break;
                case 39:
                    int iComputeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeInt32ListNoTag, iB);
                    }
                    break;
                case 40:
                    int iComputeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed64ListNoTag2);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag2, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag2, iB);
                    }
                    break;
                case 41:
                    int iComputeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed32ListNoTag2);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag2, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag2, iB);
                    }
                    break;
                case 42:
                    int iComputeSizeBoolListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeBoolListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeBoolListNoTag);
                        }
                        iB = B2.b(iComputeSizeBoolListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeBoolListNoTag, iB);
                    }
                    break;
                case 43:
                    int iComputeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeUInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeUInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeUInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeUInt32ListNoTag, iB);
                    }
                    break;
                case 44:
                    int iComputeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeEnumListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeEnumListNoTag);
                        }
                        iB = B2.b(iComputeSizeEnumListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeEnumListNoTag, iB);
                    }
                    break;
                case 45:
                    int iComputeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed32ListNoTag3);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag3, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag3, iB);
                    }
                    break;
                case 46:
                    int iComputeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeFixed64ListNoTag3);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag3, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag3, iB);
                    }
                    break;
                case 47:
                    int iComputeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeSInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeSInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeSInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeSInt32ListNoTag, iB);
                    }
                    break;
                case 48:
                    int iComputeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeSInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i10, iComputeSizeSInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeSInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeSInt64ListNoTag, iB);
                    }
                    break;
                case 49:
                    iComputeSizeMessage = SchemaUtil.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                    iB += iComputeSizeMessage;
                    break;
                case 50:
                    iComputeSizeMessage = this.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t10, jOffset), getMapFieldDefaultEntry(i14));
                    iB += iComputeSizeMessage;
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iB += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        Object object2 = unsafe.getObject(t10, jOffset);
                        iComputeBytesSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        iB = iComputeBytesSize + iB;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                        iB += iComputeSizeMessage;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iB += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iB += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t10, jOffset), getMessageFieldSchema(i14));
                        iB += iComputeBoolSize;
                    }
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
        int unknownFieldsSerializedSize = iB + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t10);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t10).getSerializedSize() : unknownFieldsSerializedSize;
    }

    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    private int getSerializedSizeProto3(T t10) {
        int iComputeDoubleSize;
        int iComputeBytesSize;
        int iComputeSizeMessage;
        Unsafe unsafe = UNSAFE;
        int iB = 0;
        for (int i10 = 0; i10 < this.buffer.length; i10 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i10);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i10);
            long jOffset = offset(iTypeAndOffsetAt);
            int i11 = (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i10 + 2] & 1048575;
            switch (iType) {
                case 0:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, UnsafeUtil.getLong(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, UnsafeUtil.getLong(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, UnsafeUtil.getInt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(t10, i10)) {
                        Object object = UnsafeUtil.getObject(t10, jOffset);
                        iComputeBytesSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        iB = iComputeBytesSize + iB;
                    }
                    break;
                case 9:
                    if (isFieldPresent(t10, i10)) {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t10, jOffset), getMessageFieldSchema(i10));
                        iB += iComputeSizeMessage;
                    }
                    break;
                case 10:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, UnsafeUtil.getInt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, UnsafeUtil.getInt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 14:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, UnsafeUtil.getInt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, UnsafeUtil.getLong(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(t10, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t10, jOffset), getMessageFieldSchema(i10));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 18:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 19:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 20:
                    iComputeSizeMessage = SchemaUtil.computeSizeInt64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 21:
                    iComputeSizeMessage = SchemaUtil.computeSizeUInt64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 22:
                    iComputeSizeMessage = SchemaUtil.computeSizeInt32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 23:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 24:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 25:
                    iComputeSizeMessage = SchemaUtil.computeSizeBoolList(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 26:
                    iComputeSizeMessage = SchemaUtil.computeSizeStringList(iNumberAt, listAt(t10, jOffset));
                    iB += iComputeSizeMessage;
                    break;
                case 27:
                    iComputeSizeMessage = SchemaUtil.computeSizeMessageList(iNumberAt, listAt(t10, jOffset), getMessageFieldSchema(i10));
                    iB += iComputeSizeMessage;
                    break;
                case 28:
                    iComputeSizeMessage = SchemaUtil.computeSizeByteStringList(iNumberAt, listAt(t10, jOffset));
                    iB += iComputeSizeMessage;
                    break;
                case 29:
                    iComputeSizeMessage = SchemaUtil.computeSizeUInt32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 30:
                    iComputeSizeMessage = SchemaUtil.computeSizeEnumList(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 31:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 32:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 33:
                    iComputeSizeMessage = SchemaUtil.computeSizeSInt32List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 34:
                    iComputeSizeMessage = SchemaUtil.computeSizeSInt64List(iNumberAt, listAt(t10, jOffset), false);
                    iB += iComputeSizeMessage;
                    break;
                case 35:
                    int iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag, iB);
                    }
                    break;
                case 36:
                    int iComputeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag, iB);
                    }
                    break;
                case 37:
                    int iComputeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeInt64ListNoTag, iB);
                    }
                    break;
                case 38:
                    int iComputeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeUInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeUInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeUInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeUInt64ListNoTag, iB);
                    }
                    break;
                case 39:
                    int iComputeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeInt32ListNoTag, iB);
                    }
                    break;
                case 40:
                    int iComputeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed64ListNoTag2);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag2, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag2, iB);
                    }
                    break;
                case 41:
                    int iComputeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed32ListNoTag2);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag2, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag2, iB);
                    }
                    break;
                case 42:
                    int iComputeSizeBoolListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeBoolListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeBoolListNoTag);
                        }
                        iB = B2.b(iComputeSizeBoolListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeBoolListNoTag, iB);
                    }
                    break;
                case 43:
                    int iComputeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeUInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeUInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeUInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeUInt32ListNoTag, iB);
                    }
                    break;
                case 44:
                    int iComputeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeEnumListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeEnumListNoTag);
                        }
                        iB = B2.b(iComputeSizeEnumListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeEnumListNoTag, iB);
                    }
                    break;
                case 45:
                    int iComputeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed32ListNoTag3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed32ListNoTag3);
                        }
                        iB = B2.b(iComputeSizeFixed32ListNoTag3, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed32ListNoTag3, iB);
                    }
                    break;
                case 46:
                    int iComputeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeFixed64ListNoTag3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeFixed64ListNoTag3);
                        }
                        iB = B2.b(iComputeSizeFixed64ListNoTag3, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeFixed64ListNoTag3, iB);
                    }
                    break;
                case 47:
                    int iComputeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeSInt32ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeSInt32ListNoTag);
                        }
                        iB = B2.b(iComputeSizeSInt32ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeSInt32ListNoTag, iB);
                    }
                    break;
                case 48:
                    int iComputeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t10, jOffset));
                    if (iComputeSizeSInt64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i11, iComputeSizeSInt64ListNoTag);
                        }
                        iB = B2.b(iComputeSizeSInt64ListNoTag, CodedOutputStream.computeTagSize(iNumberAt), iComputeSizeSInt64ListNoTag, iB);
                    }
                    break;
                case 49:
                    iComputeSizeMessage = SchemaUtil.computeSizeGroupList(iNumberAt, listAt(t10, jOffset), getMessageFieldSchema(i10));
                    iB += iComputeSizeMessage;
                    break;
                case 50:
                    iComputeSizeMessage = this.mapFieldSchema.getSerializedSize(iNumberAt, UnsafeUtil.getObject(t10, jOffset), getMapFieldDefaultEntry(i10));
                    iB += iComputeSizeMessage;
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        Object object2 = UnsafeUtil.getObject(t10, jOffset);
                        iComputeBytesSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        iB = iComputeBytesSize + iB;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t10, jOffset), getMessageFieldSchema(i10));
                        iB += iComputeSizeMessage;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t10, jOffset));
                        iB += iComputeDoubleSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t10, jOffset), getMessageFieldSchema(i10));
                        iB += iComputeDoubleSize;
                    }
                    break;
            }
        }
        return iB + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t10);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(t10));
    }

    private static <T> int intAt(T t10, long j10) {
        return UnsafeUtil.getInt(t10, j10);
    }

    private static boolean isEnforceUtf8(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean isFieldPresent(T t10, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? isFieldPresent(t10, i10) : (i12 & i13) != 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.google.protobuf.Schema */
    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i10, int i11) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i10));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!messageFieldSchema.isInitialized(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private boolean isMapInitialized(T t10, int i10, int i11) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(t10, offset(i10)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i11)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            SchemaFor = SchemaFor;
            if (SchemaFor == 0) {
                SchemaFor = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t10, T t11, int i10) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10) & 1048575;
        return UnsafeUtil.getInt(t10, jPresenceMaskAndOffsetAt) == UnsafeUtil.getInt(t11, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T t10, int i10, int i11) {
        return UnsafeUtil.getInt(t10, (long) (presenceMaskAndOffsetAt(i11) & 1048575)) == i10;
    }

    private static boolean isRequired(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List<?> listAt(Object obj, long j10) {
        return (List) UnsafeUtil.getObject(obj, j10);
    }

    private static <T> long longAt(T t10, long j10) {
        return UnsafeUtil.getLong(t10, j10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.google.protobuf.FieldSet<T extends com.google.protobuf.FieldSet$FieldDescriptorLite<T>> */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        r0 = r16.checkInitializedCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        if (r0 >= r16.repeatedFieldOffsetStart) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        r13 = filterMapUnknownEnumValues(r19, r16.intArray[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        if (r13 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        r17.setBuilderToMessage(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object objFilterMapUnknownEnumValues = null;
        Object mutableExtensions = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iPositionForFieldNumber = positionForFieldNumber(fieldNumber);
                if (iPositionForFieldNumber >= 0) {
                    int iTypeAndOffsetAt = typeAndOffsetAt(iPositionForFieldNumber);
                    try {
                        switch (type(iTypeAndOffsetAt)) {
                            case 0:
                                UnsafeUtil.putDouble(t10, offset(iTypeAndOffsetAt), reader.readDouble());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 1:
                                UnsafeUtil.putFloat(t10, offset(iTypeAndOffsetAt), reader.readFloat());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 2:
                                UnsafeUtil.putLong(t10, offset(iTypeAndOffsetAt), reader.readInt64());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 3:
                                UnsafeUtil.putLong(t10, offset(iTypeAndOffsetAt), reader.readUInt64());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 4:
                                UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), reader.readInt32());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 5:
                                UnsafeUtil.putLong(t10, offset(iTypeAndOffsetAt), reader.readFixed64());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 6:
                                UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), reader.readFixed32());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 7:
                                UnsafeUtil.putBoolean(t10, offset(iTypeAndOffsetAt), reader.readBool());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 8:
                                readString(t10, iTypeAndOffsetAt, reader);
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 9:
                                if (isFieldPresent(t10, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t10, iPositionForFieldNumber);
                                }
                                break;
                            case 10:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readBytes());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 11:
                                UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), reader.readUInt32());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 12:
                                int i10 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i10)) {
                                    UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), i10);
                                    setFieldPresent(t10, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i10, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 13:
                                UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), reader.readSFixed32());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 14:
                                UnsafeUtil.putLong(t10, offset(iTypeAndOffsetAt), reader.readSFixed64());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 15:
                                UnsafeUtil.putInt(t10, offset(iTypeAndOffsetAt), reader.readSInt32());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 16:
                                UnsafeUtil.putLong(t10, offset(iTypeAndOffsetAt), reader.readSInt64());
                                setFieldPresent(t10, iPositionForFieldNumber);
                                break;
                            case 17:
                                if (isFieldPresent(t10, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t10, iPositionForFieldNumber);
                                }
                                break;
                            case 18:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 19:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 20:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 21:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 22:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 23:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 24:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 25:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 26:
                                readStringList(t10, iTypeAndOffsetAt, reader);
                                break;
                            case 27:
                                readMessageList(t10, iTypeAndOffsetAt, reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 28:
                                reader.readBytesList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 29:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 30:
                                List<Integer> listMutableListAt = this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case 31:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 32:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 33:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 34:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 35:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 36:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 37:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 38:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 39:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 40:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 41:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 42:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 43:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 44:
                                List<Integer> listMutableListAt2 = this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt2);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt2, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case 45:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 46:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 47:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 48:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t10, offset(iTypeAndOffsetAt)));
                                break;
                            case 49:
                                readGroupList(t10, offset(iTypeAndOffsetAt), reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 50:
                                mergeMap(t10, iPositionForFieldNumber, getMapFieldDefaultEntry(iPositionForFieldNumber), extensionRegistryLite, reader);
                                break;
                            case 51:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Double.valueOf(reader.readDouble()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 52:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Float.valueOf(reader.readFloat()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 53:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Long.valueOf(reader.readInt64()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 54:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Long.valueOf(reader.readUInt64()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 55:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readInt32()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 56:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Long.valueOf(reader.readFixed64()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 57:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readFixed32()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 58:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Boolean.valueOf(reader.readBool()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 59:
                                readString(t10, iTypeAndOffsetAt, reader);
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 60:
                                if (isOneofPresent(t10, fieldNumber, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t10, iPositionForFieldNumber);
                                }
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 61:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readBytes());
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 62:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readUInt32()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 63:
                                int i11 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier2 = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier2 == null || enumFieldVerifier2.isInRange(i11)) {
                                    UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(i11));
                                    setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i11, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 64:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSFixed32()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 65:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSFixed64()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 66:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSInt32()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 67:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSInt64()));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 68:
                                UnsafeUtil.putObject(t10, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                setOneofPresent(t10, fieldNumber, iPositionForFieldNumber);
                                break;
                            default:
                                if (objFilterMapUnknownEnumValues == null) {
                                    objFilterMapUnknownEnumValues = unknownFieldSchema.newBuilder();
                                }
                                if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                    for (int i12 = this.checkInitializedCount; i12 < this.repeatedFieldOffsetStart; i12++) {
                                        objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t10, this.intArray[i12], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                    }
                                    if (objFilterMapUnknownEnumValues != null) {
                                        unknownFieldSchema.setBuilderToMessage(t10, objFilterMapUnknownEnumValues);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                            if (objFilterMapUnknownEnumValues == null) {
                                objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t10);
                            }
                            if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                for (int i13 = this.checkInitializedCount; i13 < this.repeatedFieldOffsetStart; i13++) {
                                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t10, this.intArray[i13], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                if (objFilterMapUnknownEnumValues != null) {
                                    unknownFieldSchema.setBuilderToMessage(t10, objFilterMapUnknownEnumValues);
                                    return;
                                }
                                return;
                            }
                        } else if (!reader.skipField()) {
                            for (int i14 = this.checkInitializedCount; i14 < this.repeatedFieldOffsetStart; i14++) {
                                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t10, this.intArray[i14], objFilterMapUnknownEnumValues, unknownFieldSchema);
                            }
                            if (objFilterMapUnknownEnumValues != null) {
                                unknownFieldSchema.setBuilderToMessage(t10, objFilterMapUnknownEnumValues);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        for (int i15 = this.checkInitializedCount; i15 < this.repeatedFieldOffsetStart; i15++) {
                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t10, this.intArray[i15], objFilterMapUnknownEnumValues, unknownFieldSchema);
                        }
                        if (objFilterMapUnknownEnumValues != null) {
                            unknownFieldSchema.setBuilderToMessage(t10, objFilterMapUnknownEnumValues);
                            return;
                        }
                        return;
                    }
                    Object objFindExtensionByNumber = !this.hasExtensions ? null : extensionSchema.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, fieldNumber);
                    if (objFindExtensionByNumber != null) {
                        if (mutableExtensions == null) {
                            mutableExtensions = extensionSchema.getMutableExtensions(t10);
                        }
                        objFilterMapUnknownEnumValues = extensionSchema.parseExtension(reader, objFindExtensionByNumber, extensionRegistryLite, mutableExtensions, objFilterMapUnknownEnumValues, unknownFieldSchema);
                    } else if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                        if (objFilterMapUnknownEnumValues == null) {
                            objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t10);
                        }
                        if (unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                        }
                    } else if (reader.skipField()) {
                    }
                }
            } catch (Throwable th2) {
                for (int i16 = this.checkInitializedCount; i16 < this.repeatedFieldOffsetStart; i16++) {
                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t10, this.intArray[i16], objFilterMapUnknownEnumValues, unknownFieldSchema);
                }
                if (objFilterMapUnknownEnumValues != null) {
                    unknownFieldSchema.setBuilderToMessage(t10, objFilterMapUnknownEnumValues);
                }
                throw th2;
            }
        }
    }

    private final <K, V> void mergeMap(Object obj, int i10, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i10));
        Object object = UnsafeUtil.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            UnsafeUtil.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(T t10, T t11, int i10) {
        long jOffset = offset(typeAndOffsetAt(i10));
        if (isFieldPresent(t11, i10)) {
            Object object = UnsafeUtil.getObject(t10, jOffset);
            Object object2 = UnsafeUtil.getObject(t11, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t10, jOffset, Internal.mergeMessage(object, object2));
                setFieldPresent(t10, i10);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t10, jOffset, object2);
                setFieldPresent(t10, i10);
            }
        }
    }

    private void mergeOneofMessage(T t10, T t11, int i10) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i10);
        int iNumberAt = numberAt(i10);
        long jOffset = offset(iTypeAndOffsetAt);
        if (isOneofPresent(t11, iNumberAt, i10)) {
            Object object = isOneofPresent(t10, iNumberAt, i10) ? UnsafeUtil.getObject(t10, jOffset) : null;
            Object object2 = UnsafeUtil.getObject(t11, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t10, jOffset, Internal.mergeMessage(object, object2));
                setOneofPresent(t10, iNumberAt, i10);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t10, jOffset, object2);
                setOneofPresent(t10, iNumberAt, i10);
            }
        }
    }

    private void mergeSingleField(T t10, T t11, int i10) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i10);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i10);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putDouble(t10, jOffset, UnsafeUtil.getDouble(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 1:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putFloat(t10, jOffset, UnsafeUtil.getFloat(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 2:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putLong(t10, jOffset, UnsafeUtil.getLong(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 3:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putLong(t10, jOffset, UnsafeUtil.getLong(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 4:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 5:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putLong(t10, jOffset, UnsafeUtil.getLong(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 6:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 7:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putBoolean(t10, jOffset, UnsafeUtil.getBoolean(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 8:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putObject(t10, jOffset, UnsafeUtil.getObject(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 9:
                mergeMessage(t10, t11, i10);
                break;
            case 10:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putObject(t10, jOffset, UnsafeUtil.getObject(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 11:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 12:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 13:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 14:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putLong(t10, jOffset, UnsafeUtil.getLong(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 15:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putInt(t10, jOffset, UnsafeUtil.getInt(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 16:
                if (isFieldPresent(t11, i10)) {
                    UnsafeUtil.putLong(t10, jOffset, UnsafeUtil.getLong(t11, jOffset));
                    setFieldPresent(t10, i10);
                }
                break;
            case 17:
                mergeMessage(t10, t11, i10);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t10, t11, jOffset);
                break;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, t10, t11, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t11, iNumberAt, i10)) {
                    UnsafeUtil.putObject(t10, jOffset, UnsafeUtil.getObject(t11, jOffset));
                    setOneofPresent(t10, iNumberAt, i10);
                }
                break;
            case 60:
                mergeOneofMessage(t10, t11, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t11, iNumberAt, i10)) {
                    UnsafeUtil.putObject(t10, jOffset, UnsafeUtil.getObject(t11, jOffset));
                    setOneofPresent(t10, iNumberAt, i10);
                }
                break;
            case 68:
                mergeOneofMessage(t10, t11, i10);
                break;
        }
    }

    public static <T> MessageSchema<T> newSchema(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    public static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        int i10;
        boolean z4 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i11 = 0;
        int i12 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i11++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i12++;
            }
        }
        int[] iArr2 = i11 > 0 ? new int[i11] : null;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i13 < fields.length) {
            FieldInfo fieldInfo2 = fields[i13];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i14, objArr);
            if (i15 < checkInitialized.length && checkInitialized[i15] == fieldNumber3) {
                checkInitialized[i15] = i14;
                i15++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i16] = i14;
                i16++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    i10 = i14;
                    iArr3[i17] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                    i17++;
                }
                i13++;
                i14 = i10 + 3;
            }
            i10 = i14;
            i13++;
            i14 = i10 + 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), z4, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0396  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z4;
        Object[] objArr;
        int iObjectFieldOffset;
        Object[] objArr2;
        int iObjectFieldOffset2;
        int i27;
        int i28;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        java.lang.reflect.Field fieldReflectField;
        char cCharAt9;
        int i31;
        int i32;
        java.lang.reflect.Field fieldReflectField2;
        java.lang.reflect.Field fieldReflectField3;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        boolean z7 = rawMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        int i37 = 55296;
        if (stringInfo.charAt(0) >= 55296) {
            int i38 = 1;
            while (true) {
                i10 = i38 + 1;
                if (stringInfo.charAt(i38) < 55296) {
                    break;
                }
                i38 = i10;
            }
        } else {
            i10 = 1;
        }
        int i39 = i10 + 1;
        int iCharAt6 = stringInfo.charAt(i10);
        if (iCharAt6 >= 55296) {
            int i40 = iCharAt6 & 8191;
            int i41 = 13;
            while (true) {
                i36 = i39 + 1;
                cCharAt13 = stringInfo.charAt(i39);
                if (cCharAt13 < 55296) {
                    break;
                }
                i40 |= (cCharAt13 & 8191) << i41;
                i41 += 13;
                i39 = i36;
            }
            iCharAt6 = i40 | (cCharAt13 << i41);
            i39 = i36;
        }
        if (iCharAt6 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            i11 = 0;
            iArr = EMPTY_INT_ARRAY;
            i12 = 0;
        } else {
            int i42 = i39 + 1;
            int iCharAt7 = stringInfo.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i20 = i42 + 1;
                    cCharAt8 = stringInfo.charAt(i42);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i20;
                }
                iCharAt7 = i43 | (cCharAt8 << i44);
                i42 = i20;
            }
            int i45 = i42 + 1;
            int iCharAt8 = stringInfo.charAt(i42);
            if (iCharAt8 >= 55296) {
                int i46 = iCharAt8 & 8191;
                int i47 = 13;
                while (true) {
                    i19 = i45 + 1;
                    cCharAt7 = stringInfo.charAt(i45);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i19;
                }
                iCharAt8 = i46 | (cCharAt7 << i47);
                i45 = i19;
            }
            int i48 = i45 + 1;
            iCharAt = stringInfo.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i18 = i48 + 1;
                    cCharAt6 = stringInfo.charAt(i48);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i18;
                }
                iCharAt = i49 | (cCharAt6 << i50);
                i48 = i18;
            }
            int i51 = i48 + 1;
            iCharAt2 = stringInfo.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt5 = stringInfo.charAt(i51);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt2 = i52 | (cCharAt5 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            iCharAt3 = stringInfo.charAt(i51);
            if (iCharAt3 >= 55296) {
                int i55 = iCharAt3 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt4 = stringInfo.charAt(i54);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt3 = i55 | (cCharAt4 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            iCharAt4 = stringInfo.charAt(i54);
            if (iCharAt4 >= 55296) {
                int i58 = iCharAt4 & 8191;
                int i59 = 13;
                while (true) {
                    i15 = i57 + 1;
                    cCharAt3 = stringInfo.charAt(i57);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i15;
                }
                iCharAt4 = i58 | (cCharAt3 << i59);
                i57 = i15;
            }
            int i60 = i57 + 1;
            int iCharAt9 = stringInfo.charAt(i57);
            if (iCharAt9 >= 55296) {
                int i61 = iCharAt9 & 8191;
                int i62 = 13;
                while (true) {
                    i14 = i60 + 1;
                    cCharAt2 = stringInfo.charAt(i60);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i14;
                }
                iCharAt9 = i61 | (cCharAt2 << i62);
                i60 = i14;
            }
            int i63 = i60 + 1;
            iCharAt5 = stringInfo.charAt(i60);
            if (iCharAt5 >= 55296) {
                int i64 = iCharAt5 & 8191;
                int i65 = 13;
                while (true) {
                    i13 = i63 + 1;
                    cCharAt = stringInfo.charAt(i63);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i64 |= (cCharAt & 8191) << i65;
                    i65 += 13;
                    i63 = i13;
                }
                iCharAt5 = i64 | (cCharAt << i65);
                i63 = i13;
            }
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
            i11 = (iCharAt7 * 2) + iCharAt8;
            i12 = iCharAt7;
            i39 = i63;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr2 = new int[iCharAt3 * 3];
        Object[] objArr3 = new Object[iCharAt3 * 2];
        int i66 = iCharAt5 + iCharAt4;
        int i67 = iCharAt5;
        int i68 = i66;
        int i69 = 0;
        int i70 = 0;
        while (i39 < length) {
            int i71 = i39 + 1;
            int iCharAt10 = stringInfo.charAt(i39);
            if (iCharAt10 >= i37) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i35 = i73 + 1;
                    cCharAt12 = stringInfo.charAt(i73);
                    i21 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt12 & 8191) << i74;
                    i74 += 13;
                    i73 = i35;
                    length = i21;
                }
                iCharAt10 = i72 | (cCharAt12 << i74);
                i22 = i35;
            } else {
                i21 = length;
                i22 = i71;
            }
            int i75 = i22 + 1;
            int iCharAt11 = stringInfo.charAt(i22);
            if (iCharAt11 >= 55296) {
                int i76 = iCharAt11 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i34 = i77 + 1;
                    cCharAt11 = stringInfo.charAt(i77);
                    i23 = iCharAt5;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i76 |= (cCharAt11 & 8191) << i78;
                    i78 += 13;
                    i77 = i34;
                    iCharAt5 = i23;
                }
                iCharAt11 = i76 | (cCharAt11 << i78);
                i24 = i34;
            } else {
                i23 = iCharAt5;
                i24 = i75;
            }
            int i79 = iCharAt11 & 255;
            int i80 = iCharAt2;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i70] = i69;
                i70++;
            }
            int i81 = i70;
            if (i79 >= 51) {
                int i82 = i24 + 1;
                int iCharAt12 = stringInfo.charAt(i24);
                char c6 = 55296;
                if (iCharAt12 >= 55296) {
                    int i83 = iCharAt12 & 8191;
                    int i84 = 13;
                    while (true) {
                        i33 = i82 + 1;
                        cCharAt10 = stringInfo.charAt(i82);
                        if (cCharAt10 < c6) {
                            break;
                        }
                        i83 |= (cCharAt10 & 8191) << i84;
                        i84 += 13;
                        i82 = i33;
                        c6 = 55296;
                    }
                    iCharAt12 = i83 | (cCharAt10 << i84);
                    i82 = i33;
                }
                int i85 = i79 - 51;
                int i86 = i82;
                if (i85 == 9 || i85 == 17) {
                    i25 = iCharAt;
                    i32 = 2;
                    objArr3[a.e(i69, 3, 2, 1)] = objects[i11];
                    i11++;
                } else if (i85 != 12 || z7) {
                    i25 = iCharAt;
                    i32 = 2;
                } else {
                    i25 = iCharAt;
                    i32 = 2;
                    objArr3[a.e(i69, 3, 2, 1)] = objects[i11];
                    i11++;
                }
                int i87 = iCharAt12 * i32;
                Object obj = objects[i87];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldReflectField2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objects[i87] = fieldReflectField2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                int i88 = i87 + 1;
                Object obj2 = objects[i88];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldReflectField3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objects[i88] = fieldReflectField3;
                }
                i26 = iCharAt10;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                z4 = z7;
                objArr2 = objArr3;
                i29 = i11;
                i39 = i86;
                i30 = iObjectFieldOffset4;
                i28 = 0;
            } else {
                i25 = iCharAt;
                int i89 = i11 + 1;
                java.lang.reflect.Field fieldReflectField4 = reflectField(cls, (String) objects[i11]);
                if (i79 == 9 || i79 == 17) {
                    i26 = iCharAt10;
                    z4 = z7;
                    objArr3[a.e(i69, 3, 2, 1)] = fieldReflectField4.getType();
                } else {
                    if (i79 == 27 || i79 == 49) {
                        i26 = iCharAt10;
                        z4 = z7;
                        i31 = i11 + 2;
                        objArr3[a.e(i69, 3, 2, 1)] = objects[i89];
                    } else {
                        if (i79 == 12 || i79 == 30 || i79 == 44) {
                            if (!z7) {
                                i26 = iCharAt10;
                                z4 = z7;
                                i31 = i11 + 2;
                                objArr3[a.e(i69, 3, 2, 1)] = objects[i89];
                            }
                        } else if (i79 == 50) {
                            int i90 = i67 + 1;
                            iArr[i67] = i69;
                            int i91 = (i69 / 3) * 2;
                            int i92 = i11 + 2;
                            objArr3[i91] = objects[i89];
                            if ((iCharAt11 & 2048) != 0) {
                                i89 = i11 + 3;
                                objArr3[i91 + 1] = objects[i92];
                                i26 = iCharAt10;
                                z4 = z7;
                                i67 = i90;
                            } else {
                                i26 = iCharAt10;
                                i67 = i90;
                                i89 = i92;
                                z4 = z7;
                            }
                        }
                        i26 = iCharAt10;
                        z4 = z7;
                    }
                    objArr = objArr3;
                    i89 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                    if ((iCharAt11 & 4096) == 4096 || i79 > 17) {
                        objArr2 = objArr;
                        iObjectFieldOffset2 = 1048575;
                        i27 = i24;
                        i28 = 0;
                    } else {
                        int i93 = i24 + 1;
                        int iCharAt13 = stringInfo.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i94 = iCharAt13 & 8191;
                            int i95 = 13;
                            while (true) {
                                i27 = i93 + 1;
                                cCharAt9 = stringInfo.charAt(i93);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i94 |= (cCharAt9 & 8191) << i95;
                                i95 += 13;
                                i93 = i27;
                            }
                            iCharAt13 = i94 | (cCharAt9 << i95);
                        } else {
                            i27 = i93;
                        }
                        int i96 = (iCharAt13 / 32) + (i12 * 2);
                        Object obj3 = objects[i96];
                        if (obj3 instanceof java.lang.reflect.Field) {
                            fieldReflectField = (java.lang.reflect.Field) obj3;
                        } else {
                            fieldReflectField = reflectField(cls, (String) obj3);
                            objects[i96] = fieldReflectField;
                        }
                        objArr2 = objArr;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                        i28 = iCharAt13 % 32;
                    }
                    if (i79 >= 18 && i79 <= 49) {
                        iArr[i68] = iObjectFieldOffset;
                        i68++;
                    }
                    i29 = i89;
                    i30 = iObjectFieldOffset;
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i39 = i27;
                }
                objArr = objArr3;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt11 & 4096) == 4096) {
                    objArr2 = objArr;
                    iObjectFieldOffset2 = 1048575;
                    i27 = i24;
                    i28 = 0;
                    if (i79 >= 18) {
                        iArr[i68] = iObjectFieldOffset;
                        i68++;
                    }
                    i29 = i89;
                    i30 = iObjectFieldOffset;
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i39 = i27;
                }
            }
            int i97 = i69 + 1;
            iArr2[i69] = i26;
            int i98 = i69 + 2;
            String str = stringInfo;
            iArr2[i97] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i79 << 20) | i30;
            i69 += 3;
            iArr2[i98] = (i28 << 20) | iObjectFieldOffset3;
            i11 = i29;
            iCharAt2 = i80;
            stringInfo = str;
            length = i21;
            iCharAt5 = i23;
            i70 = i81;
            iCharAt = i25;
            i37 = 55296;
            objArr3 = objArr2;
            z7 = z4;
        }
        return new MessageSchema<>(iArr2, objArr3, iCharAt, iCharAt2, rawMessageInfo.getDefaultInstance(), z7, false, iArr, iCharAt5, i66, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int numberAt(int i10) {
        return this.buffer[i10];
    }

    private static long offset(int i10) {
        return i10 & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T t10, long j10) {
        return ((Boolean) UnsafeUtil.getObject(t10, j10)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t10, long j10) {
        return ((Double) UnsafeUtil.getObject(t10, j10)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t10, long j10) {
        return ((Float) UnsafeUtil.getObject(t10, j10)).floatValue();
    }

    private static <T> int oneofIntAt(T t10, long j10) {
        return ((Integer) UnsafeUtil.getObject(t10, j10)).intValue();
    }

    private static <T> long oneofLongAt(T t10, long j10) {
        return ((Long) UnsafeUtil.getObject(t10, j10)).longValue();
    }

    private <K, V> int parseMapField(T t10, byte[] bArr, int i10, int i11, int i12, long j10, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t10, j10, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i10, i11, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j11 = this.buffer[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                unsafe.putObject(t10, j10, Long.valueOf(registers.long1));
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                unsafe.putObject(t10, j10, Integer.valueOf(registers.int1));
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint642 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                unsafe.putObject(t10, j10, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint642;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iDecodeVarint322 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                int i22 = registers.int1;
                if (i22 == 0) {
                    unsafe.putObject(t10, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint322, iDecodeVarint322 + i22)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, iDecodeVarint322, i22, Internal.UTF_8));
                    iDecodeVarint322 += i22;
                }
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint322;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iDecodeMessageField = ArrayDecoders.decodeMessageField(getMessageFieldSchema(i17), bArr, i10, i11, registers);
                Object object = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                if (object == null) {
                    unsafe.putObject(t10, j10, registers.object1);
                } else {
                    unsafe.putObject(t10, j10, Internal.mergeMessage(object, registers.object1));
                }
                unsafe.putInt(t10, j11, i13);
                return iDecodeMessageField;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iDecodeBytes = ArrayDecoders.decodeBytes(bArr, i10, registers);
                unsafe.putObject(t10, j10, registers.object1);
                unsafe.putInt(t10, j11, i13);
                return iDecodeBytes;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint323 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                int i23 = registers.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i17);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i23)) {
                    unsafe.putObject(t10, j10, Integer.valueOf(i23));
                    unsafe.putInt(t10, j11, i13);
                } else {
                    getMutableUnknownFields(t10).storeField(i12, Long.valueOf(i23));
                }
                return iDecodeVarint323;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint324 = ArrayDecoders.decodeVarint32(bArr, i10, registers);
                unsafe.putObject(t10, j10, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint324;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iDecodeVarint643 = ArrayDecoders.decodeVarint64(bArr, i10, registers);
                unsafe.putObject(t10, j10, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(t10, j11, i13);
                return iDecodeVarint643;
            case 68:
                if (i14 != 3) {
                    return i10;
                }
                int iDecodeGroupField = ArrayDecoders.decodeGroupField(getMessageFieldSchema(i17), bArr, i10, i11, (i12 & (-8)) | 4, registers);
                Object object2 = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                if (object2 == null) {
                    unsafe.putObject(t10, j10, registers.object1);
                } else {
                    unsafe.putObject(t10, j10, Internal.mergeMessage(object2, registers.object1));
                }
                unsafe.putInt(t10, j11, i13);
                return iDecodeGroupField;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0297, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0299, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r1 = r18;
        r8 = r19;
        r6 = r23;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02b1, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02e7, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0306, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0086. Please report as an issue. */
    @CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int parseProto3Message(T t10, byte[] bArr, int i10, int i11, ArrayDecoders.Registers registers) throws IOException {
        int i12;
        int iDecodeVarint32;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe;
        int i16;
        int i17;
        int i18;
        int iDecodeVarint64;
        int iDecodeMessageField;
        int i19;
        int i20;
        int i21;
        MessageSchema<T> messageSchema = this;
        T t11 = t10;
        byte[] bArr2 = bArr;
        int i22 = i11;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int i23 = -1;
        int iDecodeUnknownField = i10;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1048575;
        while (iDecodeUnknownField < i22) {
            int i28 = iDecodeUnknownField + 1;
            byte b = bArr2[iDecodeUnknownField];
            if (b < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(b, bArr2, i28, registers2);
                i12 = registers2.int1;
            } else {
                i12 = b;
                iDecodeVarint32 = i28;
            }
            int i29 = i12 >>> 3;
            int i30 = i12 & 7;
            int iPositionForFieldNumber = i29 > i24 ? messageSchema.positionForFieldNumber(i29, i25 / 3) : messageSchema.positionForFieldNumber(i29);
            if (iPositionForFieldNumber == i23) {
                i13 = iDecodeVarint32;
                i14 = i29;
                i15 = i23;
                unsafe = unsafe2;
                i16 = 0;
            } else {
                int i31 = messageSchema.buffer[iPositionForFieldNumber + 1];
                int iType = type(i31);
                long jOffset = offset(i31);
                if (iType <= 17) {
                    int i32 = messageSchema.buffer[iPositionForFieldNumber + 2];
                    int i33 = 1 << (i32 >>> 20);
                    int i34 = 1048575;
                    int i35 = i32 & 1048575;
                    if (i35 != i27) {
                        if (i27 != 1048575) {
                            unsafe2.putInt(t11, i27, i26);
                            i34 = 1048575;
                        }
                        if (i35 != i34) {
                            i26 = unsafe2.getInt(t11, i35);
                        }
                        i27 = i35;
                    }
                    switch (iType) {
                        case 0:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 1) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                UnsafeUtil.putDouble(t11, jOffset, ArrayDecoders.decodeDouble(bArr2, iDecodeVarint32));
                                iDecodeUnknownField = iDecodeVarint32 + 8;
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 1:
                            i14 = i29;
                            registers2 = registers;
                            i18 = i26;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 5) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                UnsafeUtil.putFloat(t11, jOffset, ArrayDecoders.decodeFloat(bArr2, iDecodeVarint32));
                                iDecodeUnknownField = iDecodeVarint32 + 4;
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 0) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putLong(t10, jOffset, registers2.long1);
                                i26 = i18 | i33;
                                i25 = i17;
                                iDecodeUnknownField = iDecodeVarint64;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 0) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putInt(t11, jOffset, registers2.int1);
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 1) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                unsafe2.putLong(t10, jOffset, ArrayDecoders.decodeFixed64(bArr2, iDecodeVarint32));
                                iDecodeUnknownField = iDecodeVarint32 + 8;
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i14 = i29;
                            registers2 = registers;
                            i18 = i26;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 5) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                unsafe2.putInt(t11, jOffset, ArrayDecoders.decodeFixed32(bArr2, iDecodeVarint32));
                                iDecodeUnknownField = iDecodeVarint32 + 4;
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 7:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 0) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                int iDecodeVarint642 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                UnsafeUtil.putBoolean(t11, jOffset, registers2.long1 != 0);
                                i26 = i18 | i33;
                                iDecodeUnknownField = iDecodeVarint642;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 8:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            if (i30 != 2) {
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeUnknownField = (536870912 & i31) == 0 ? ArrayDecoders.decodeString(bArr2, iDecodeVarint32, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putObject(t11, jOffset, registers2.object1);
                                i26 = i18 | i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 9:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 2) {
                                i18 = i26;
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeMessageField = ArrayDecoders.decodeMessageField(messageSchema.getMessageFieldSchema(i17), bArr2, iDecodeVarint32, i22, registers2);
                                Object object = unsafe2.getObject(t11, jOffset);
                                if (object == null) {
                                    unsafe2.putObject(t11, jOffset, registers2.object1);
                                } else {
                                    unsafe2.putObject(t11, jOffset, Internal.mergeMessage(object, registers2.object1));
                                }
                                i26 |= i33;
                                iDecodeUnknownField = iDecodeMessageField;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 10:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 2) {
                                i18 = i26;
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeMessageField = ArrayDecoders.decodeBytes(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putObject(t11, jOffset, registers2.object1);
                                i26 |= i33;
                                iDecodeUnknownField = iDecodeMessageField;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 12:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 0) {
                                i18 = i26;
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeMessageField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putInt(t11, jOffset, registers2.int1);
                                i26 |= i33;
                                iDecodeUnknownField = iDecodeMessageField;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 15:
                            i14 = i29;
                            registers2 = registers;
                            i17 = iPositionForFieldNumber;
                            if (i30 != 0) {
                                i18 = i26;
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe2.putInt(t11, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                i26 |= i33;
                                i25 = i17;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 16:
                            if (i30 != 0) {
                                i14 = i29;
                                i17 = iPositionForFieldNumber;
                                i18 = i26;
                                i26 = i18;
                                i13 = iDecodeVarint32;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                            } else {
                                registers2 = registers;
                                iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                i17 = iPositionForFieldNumber;
                                i14 = i29;
                                unsafe2.putLong(t10, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                i26 |= i33;
                                i25 = i17;
                                iDecodeUnknownField = iDecodeVarint64;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        default:
                            i14 = i29;
                            i17 = iPositionForFieldNumber;
                            i18 = i26;
                            i26 = i18;
                            i13 = iDecodeVarint32;
                            i16 = i17;
                            unsafe = unsafe2;
                            i15 = -1;
                            break;
                    }
                } else {
                    i14 = i29;
                    int i36 = i26;
                    registers2 = registers;
                    if (iType == 27) {
                        if (i30 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(t11, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t11, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            iDecodeUnknownField = ArrayDecoders.decodeMessageList(messageSchema.getMessageFieldSchema(iPositionForFieldNumber), i12, bArr, iDecodeVarint32, i11, protobufListMutableCopyWithCapacity2, registers);
                            i25 = iPositionForFieldNumber;
                            i26 = i36;
                            i24 = i14;
                            i23 = -1;
                            messageSchema = this;
                        } else {
                            i21 = iDecodeVarint32;
                            i19 = i27;
                            i16 = iPositionForFieldNumber;
                            unsafe = unsafe2;
                            i20 = i36;
                            i15 = -1;
                        }
                    } else if (iType <= 49) {
                        i20 = i36;
                        int i37 = iDecodeVarint32;
                        i19 = i27;
                        i16 = iPositionForFieldNumber;
                        i15 = -1;
                        unsafe = unsafe2;
                        iDecodeUnknownField = parseRepeatedField(t10, bArr, iDecodeVarint32, i11, i12, i14, i30, iPositionForFieldNumber, i31, iType, jOffset, registers);
                    } else {
                        i19 = i27;
                        i16 = iPositionForFieldNumber;
                        unsafe = unsafe2;
                        i20 = i36;
                        i15 = -1;
                        i21 = iDecodeVarint32;
                        if (iType != 50) {
                            iDecodeUnknownField = parseOneofField(t10, bArr, i21, i11, i12, i14, i30, i31, iType, jOffset, i16, registers);
                        } else if (i30 == 2) {
                            iDecodeUnknownField = parseMapField(t10, bArr, i21, i11, i16, jOffset, registers);
                        }
                    }
                    i13 = i21;
                    i26 = i20;
                    i27 = i19;
                }
                i25 = i16;
                unsafe2 = unsafe;
            }
            iDecodeUnknownField = ArrayDecoders.decodeUnknownField(i12, bArr, i13, i11, getMutableUnknownFields(t10), registers);
            messageSchema = this;
            t11 = t10;
            bArr2 = bArr;
            i22 = i11;
            registers2 = registers;
            i24 = i14;
            i23 = i15;
            i25 = i16;
            unsafe2 = unsafe;
        }
        int i38 = i26;
        Unsafe unsafe3 = unsafe2;
        if (i27 != 1048575) {
            unsafe3.putInt(t10, i27, i38);
        }
        if (iDecodeUnknownField == i11) {
            return iDecodeUnknownField;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    private int parseRepeatedField(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t10, j11);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t10, j11, protobufListMutableCopyWithCapacity2);
        }
        switch (i16) {
            case 18:
            case 35:
                return i14 == 2 ? ArrayDecoders.decodePackedDoubleList(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 1 ? ArrayDecoders.decodeDoubleList(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 19:
            case 36:
                return i14 == 2 ? ArrayDecoders.decodePackedFloatList(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 5 ? ArrayDecoders.decodeFloatList(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 20:
            case 21:
            case 37:
            case 38:
                return i14 == 2 ? ArrayDecoders.decodePackedVarint64List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 0 ? ArrayDecoders.decodeVarint64List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 22:
            case 29:
            case 39:
            case 43:
                return i14 == 2 ? ArrayDecoders.decodePackedVarint32List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 0 ? ArrayDecoders.decodeVarint32List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 23:
            case 32:
            case 40:
            case 46:
                return i14 == 2 ? ArrayDecoders.decodePackedFixed64List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 1 ? ArrayDecoders.decodeFixed64List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 24:
            case 31:
            case 41:
            case 45:
                return i14 == 2 ? ArrayDecoders.decodePackedFixed32List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 5 ? ArrayDecoders.decodeFixed32List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 25:
            case 42:
                return i14 == 2 ? ArrayDecoders.decodePackedBoolList(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 0 ? ArrayDecoders.decodeBoolList(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 26:
                return i14 == 2 ? (j10 & IjkMediaMeta.AV_CH_STEREO_LEFT) == 0 ? ArrayDecoders.decodeStringList(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : ArrayDecoders.decodeStringListRequireUtf8(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 27:
                return i14 == 2 ? ArrayDecoders.decodeMessageList(getMessageFieldSchema(i15), i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 28:
                return i14 == 2 ? ArrayDecoders.decodeBytesList(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 30:
            case 44:
                if (i14 == 2) {
                    iDecodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i10, protobufListMutableCopyWithCapacity2, registers);
                } else {
                    if (i14 != 0) {
                        return i10;
                    }
                    iDecodeVarint32List = ArrayDecoders.decodeVarint32List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.filterUnknownEnumList(i13, (List<Integer>) protobufListMutableCopyWithCapacity2, getEnumFieldVerifier(i15), unknownFieldSetLite, (UnknownFieldSchema<UT, UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return iDecodeVarint32List;
            case 33:
            case 47:
                return i14 == 2 ? ArrayDecoders.decodePackedSInt32List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 0 ? ArrayDecoders.decodeSInt32List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 34:
            case 48:
                return i14 == 2 ? ArrayDecoders.decodePackedSInt64List(bArr, i10, protobufListMutableCopyWithCapacity2, registers) : i14 == 0 ? ArrayDecoders.decodeSInt64List(i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            case 49:
                return i14 == 3 ? ArrayDecoders.decodeGroupList(getMessageFieldSchema(i15), i12, bArr, i10, i11, protobufListMutableCopyWithCapacity2, registers) : i10;
            default:
                return i10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int positionForFieldNumber(int i10) {
        if (i10 < this.minFieldNumber || i10 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i10, 0);
    }

    private int presenceMaskAndOffsetAt(int i10) {
        return this.buffer[i10 + 2];
    }

    private <E> void readGroupList(Object obj, long j10, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j10), schema, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i10, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i10)), schema, extensionRegistryLite);
    }

    private void readString(Object obj, int i10, Reader reader) throws IOException {
        if (isEnforceUtf8(i10)) {
            UnsafeUtil.putObject(obj, offset(i10), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i10), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i10), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i10, Reader reader) throws IOException {
        if (isEnforceUtf8(i10)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i10)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i10)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbI = N.i("Field ", str, " for ");
            X.m(cls, sbI, " not found. Known fields are ");
            sbI.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbI.toString());
        }
    }

    private void setFieldPresent(T t10, int i10) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10);
        long j10 = 1048575 & iPresenceMaskAndOffsetAt;
        if (j10 == 1048575) {
            return;
        }
        UnsafeUtil.putInt(t10, j10, (1 << (iPresenceMaskAndOffsetAt >>> 20)) | UnsafeUtil.getInt(t10, j10));
    }

    private void setOneofPresent(T t10, int i10, int i11) {
        UnsafeUtil.putInt(t10, presenceMaskAndOffsetAt(i11) & 1048575, i10);
    }

    private int slowPositionForFieldNumber(int i10, int i11) {
        int length = (this.buffer.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iNumberAt = numberAt(i13);
            if (i10 == iNumberAt) {
                return i13;
            }
            if (i10 < iNumberAt) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i10, Object[] objArr) {
        int iObjectFieldOffset;
        int iId;
        long jObjectFieldOffset;
        int iObjectFieldOffset2;
        int iNumberOfTrailingZeros;
        OneofInfo oneof = fieldInfo.getOneof();
        if (oneof == null) {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getField());
            iId = type.id();
            if (!type.isList() && !type.isMap()) {
                java.lang.reflect.Field presenceField = fieldInfo.getPresenceField();
                iObjectFieldOffset2 = presenceField == null ? 1048575 : (int) UnsafeUtil.objectFieldOffset(presenceField);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
            } else if (fieldInfo.getCachedSizeField() == null) {
                iObjectFieldOffset2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jObjectFieldOffset = UnsafeUtil.objectFieldOffset(fieldInfo.getCachedSizeField());
            }
            iArr[i10] = fieldInfo.getFieldNumber();
            iArr[i10 + 1] = (fieldInfo.isRequired() ? 268435456 : 0) | (!fieldInfo.isEnforceUtf8() ? 536870912 : 0) | (iId << 20) | iObjectFieldOffset;
            iArr[i10 + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << 20);
            Class<?> messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objArr[a.e(i10, 3, 2, 1)] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[a.e(i10, 3, 2, 1)] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            int i11 = (i10 / 3) * 2;
            objArr[i11] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i11 + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[i11 + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        iId = fieldInfo.getType().id() + 51;
        iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
        jObjectFieldOffset = UnsafeUtil.objectFieldOffset(oneof.getCaseField());
        iObjectFieldOffset2 = (int) jObjectFieldOffset;
        iNumberOfTrailingZeros = 0;
        iArr[i10] = fieldInfo.getFieldNumber();
        if (!fieldInfo.isEnforceUtf8()) {
        }
        iArr[i10 + 1] = (fieldInfo.isRequired() ? 268435456 : 0) | (!fieldInfo.isEnforceUtf8() ? 536870912 : 0) | (iId << 20) | iObjectFieldOffset;
        iArr[i10 + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << 20);
        Class<?> messageFieldClass2 = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
        }
    }

    private static int type(int i10) {
        return (i10 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i10) {
        return this.buffer[i10 + 1];
    }

    /* JADX DEBUG: Type inference failed for r3v3. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void writeFieldsInAscendingOrderProto2(T t10, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        int i10;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t10);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        }
        int length = this.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i13);
            int iNumberAt = numberAt(i13);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                int i15 = this.buffer[i13 + 2];
                int i16 = i15 & i11;
                if (i16 != i12) {
                    i14 = unsafe.getInt(t10, i16);
                    i12 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                i10 = 0;
            }
            while (entry != null && this.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if ((i10 & i14) != 0) {
                        writer.writeDouble(iNumberAt, doubleAt(t10, jOffset));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 1:
                    if ((i10 & i14) != 0) {
                        writer.writeFloat(iNumberAt, floatAt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 2:
                    if ((i10 & i14) != 0) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 3:
                    if ((i10 & i14) != 0) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 4:
                    if ((i10 & i14) != 0) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 5:
                    if ((i10 & i14) != 0) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 6:
                    if ((i10 & i14) != 0) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 7:
                    if ((i10 & i14) != 0) {
                        writer.writeBool(iNumberAt, booleanAt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 8:
                    if ((i10 & i14) != 0) {
                        writeString(iNumberAt, unsafe.getObject(t10, jOffset), writer);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 9:
                    if ((i10 & i14) != 0) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 10:
                    if ((i10 & i14) != 0) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 11:
                    if ((i10 & i14) != 0) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 12:
                    if ((i10 & i14) != 0) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 13:
                    if ((i10 & i14) != 0) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 14:
                    if ((i10 & i14) != 0) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 15:
                    if ((i10 & i14) != 0) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 16:
                    if ((i10 & i14) != 0) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t10, jOffset));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 17:
                    if ((i10 & i14) != 0) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, getMessageFieldSchema(i13));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i13), (List) unsafe.getObject(t10, jOffset), writer, getMessageFieldSchema(i13));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(t10, jOffset), i13);
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t10, jOffset));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t10, jOffset));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t10, jOffset));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t10, jOffset));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t10, jOffset));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t10, jOffset));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writeString(iNumberAt, unsafe.getObject(t10, jOffset), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i13));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t10, jOffset));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t10, jOffset));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t10, jOffset));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t10, jOffset));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t10, jOffset), getMessageFieldSchema(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t10, writer);
    }

    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void writeFieldsInAscendingOrderProto3(T t10, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t10);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        }
        int length = this.buffer.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i10);
            int iNumberAt = numberAt(i10);
            while (entry != null && this.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeDouble(iNumberAt, doubleAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeFloat(iNumberAt, floatAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeUInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeFixed64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeFixed32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeBool(iNumberAt, booleanAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t10, i10)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i10));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeUInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeEnum(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeSFixed32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeSFixed64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeSInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeSInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t10, i10)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i10));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i10));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i10), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i10));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), i10);
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i10));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, i10)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t10, writer);
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void writeFieldsInDescendingOrder(T t10, Writer writer) throws IOException {
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t10, writer);
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t10);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t10, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t10, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t10, length)) {
                        writer.writeInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t10, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t10, length)) {
                        writer.writeInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t10, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t10, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t10, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t10, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t10, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t10, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t10, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t10, length)) {
                        writer.writeEnum(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t10, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t10, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t10, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t10, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t10, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), length);
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t10, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t10, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    private <K, V> void writeMapHelper(Writer writer, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            writer.writeMap(i10, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i11)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i10, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i10, (String) obj);
        } else {
            writer.writeBytes(i10, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10, Writer writer) throws IOException {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(t10), writer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.protobuf.Schema
    public boolean equals(T t10, T t11) {
        int length = this.buffer.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!equals(t10, t11, i10)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t10).equals(this.unknownFieldSchema.getFromMessage(t11))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t10).equals(this.extensionSchema.getExtensions(t11));
        }
        return true;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // com.google.protobuf.Schema
    public int getSerializedSize(T t10) {
        return this.proto3 ? getSerializedSizeProto3(t10) : getSerializedSizeProto2(t10);
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(T t10) {
        int i10;
        int iHashLong;
        int i11;
        int iOneofIntAt;
        int length = this.buffer.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i13);
            int iNumberAt = numberAt(i13);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(t10, jOffset)));
                    i12 = iHashLong + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.getFloat(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 7:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iHashLong = ((String) UnsafeUtil.getObject(t10, jOffset)).hashCode();
                    i12 = iHashLong + i10;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(t10, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                    i12 = iHashLong + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t10, jOffset);
                    i12 = i11 + iOneofIntAt;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t10, jOffset));
                    i12 = iHashLong + i10;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(t10, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i12 * 53;
                    iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                    i12 = iHashLong + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                    i12 = iHashLong + i10;
                    break;
                case 51:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t10, jOffset)));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = ((String) UnsafeUtil.getObject(t10, jOffset)).hashCode();
                        i12 = iHashLong + i10;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                        i12 = iHashLong + i10;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                        i12 = iHashLong + i10;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i11 = i12 * 53;
                        iOneofIntAt = oneofIntAt(t10, jOffset);
                        i12 = i11 + iOneofIntAt;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t10, jOffset));
                        i12 = iHashLong + i10;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t10, iNumberAt, i13)) {
                        i10 = i12 * 53;
                        iHashLong = UnsafeUtil.getObject(t10, jOffset).hashCode();
                        i12 = iHashLong + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.unknownFieldSchema.getFromMessage(t10).hashCode() + (i12 * 53);
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t10).hashCode() : iHashCode2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    @Override // com.google.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isInitialized(T t10) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.checkInitializedCount) {
            int i15 = this.intArray[i14];
            int iNumberAt = numberAt(i15);
            int iTypeAndOffsetAt = typeAndOffsetAt(i15);
            int i16 = this.buffer[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i13 = UNSAFE.getInt(t10, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t10, i15, i10, i11, i18)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t10, i15, i10, i11, i18) && !isInitialized(t10, iTypeAndOffsetAt, getMessageFieldSchema(i15))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t10, iTypeAndOffsetAt, i15)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t10, iNumberAt, i15) && !isInitialized(t10, iTypeAndOffsetAt, getMessageFieldSchema(i15))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t10, iTypeAndOffsetAt, i15)) {
                    return false;
                }
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t10).isInitialized();
    }

    @Override // com.google.protobuf.Schema
    public void makeImmutable(T t10) {
        int i10;
        int i11 = this.checkInitializedCount;
        while (true) {
            i10 = this.repeatedFieldOffsetStart;
            if (i11 >= i10) {
                break;
            }
            long jOffset = offset(typeAndOffsetAt(this.intArray[i11]));
            Object object = UnsafeUtil.getObject(t10, jOffset);
            if (object != null) {
                UnsafeUtil.putObject(t10, jOffset, this.mapFieldSchema.toImmutable(object));
            }
            i11++;
        }
        int length = this.intArray.length;
        while (i10 < length) {
            this.listFieldSchema.makeImmutableListAt(t10, this.intArray[i10]);
            i10++;
        }
        this.unknownFieldSchema.makeImmutable(t10);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.buffer.length; i10 += 3) {
            mergeSingleField(t10, t11, i10);
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, t10, t11);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, t10, t11);
        }
    }

    @Override // com.google.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX DEBUG: Type inference failed for r6v3. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x008f. Please report as an issue. */
    @CanIgnoreReturnValue
    public int parseProto2Message(T t10, byte[] bArr, int i10, int i11, int i12, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe;
        int i13;
        MessageSchema<T> messageSchema;
        int i14;
        T t11;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        T t12;
        T t13;
        int i25;
        T t14;
        int i26;
        int i27;
        MessageSchema<T> messageSchema2 = this;
        T t15 = t10;
        byte[] bArr2 = bArr;
        int i28 = i11;
        int i29 = i12;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i10;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = -1;
        int i34 = 1048575;
        while (true) {
            if (iDecodeUnknownField < i28) {
                int i35 = iDecodeUnknownField + 1;
                byte b = bArr2[iDecodeUnknownField];
                if (b < 0) {
                    int iDecodeVarint32 = ArrayDecoders.decodeVarint32(b, bArr2, i35, registers2);
                    i15 = registers2.int1;
                    i35 = iDecodeVarint32;
                } else {
                    i15 = b;
                }
                int i36 = i15 >>> 3;
                int i37 = i15 & 7;
                int iPositionForFieldNumber = i36 > i33 ? messageSchema2.positionForFieldNumber(i36, i30 / 3) : messageSchema2.positionForFieldNumber(i36);
                if (iPositionForFieldNumber == -1) {
                    i16 = i36;
                    i17 = i35;
                    i18 = i15;
                    i19 = i32;
                    i20 = i34;
                    unsafe = unsafe2;
                    i13 = i29;
                    i21 = 0;
                } else {
                    int i38 = messageSchema2.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i38);
                    long jOffset = offset(i38);
                    int i39 = i15;
                    if (iType <= 17) {
                        int i40 = messageSchema2.buffer[iPositionForFieldNumber + 2];
                        int i41 = 1 << (i40 >>> 20);
                        int i42 = i40 & 1048575;
                        if (i42 != i34) {
                            if (i34 != 1048575) {
                                unsafe2.putInt(t15, i34, i32);
                            }
                            i22 = unsafe2.getInt(t15, i42);
                            i20 = i42;
                        } else {
                            i20 = i34;
                            i22 = i32;
                        }
                        switch (iType) {
                            case 0:
                                t12 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 1) {
                                    UnsafeUtil.putDouble(t12, jOffset, ArrayDecoders.decodeDouble(bArr2, i35));
                                    iDecodeUnknownField = i35 + 8;
                                    i32 = i22 | i41;
                                    i28 = i11;
                                    t15 = t12;
                                    i30 = i23;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 1:
                                t12 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 5) {
                                    UnsafeUtil.putFloat(t12, jOffset, ArrayDecoders.decodeFloat(bArr2, i35));
                                    iDecodeUnknownField = i35 + 4;
                                    i32 = i22 | i41;
                                    i28 = i11;
                                    t15 = t12;
                                    i30 = i23;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 2:
                            case 3:
                                T t16 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 0) {
                                    int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr2, i35, registers2);
                                    t13 = t16;
                                    unsafe2.putLong(t10, jOffset, registers2.long1);
                                    i32 = i22 | i41;
                                    i30 = i23;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i31 = i24;
                                    t15 = t13;
                                    i33 = i16;
                                    i34 = i20;
                                    i28 = i11;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 4:
                            case 11:
                                t12 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr2, i35, registers2);
                                    unsafe2.putInt(t12, jOffset, registers2.int1);
                                    i32 = i22 | i41;
                                    i28 = i11;
                                    t15 = t12;
                                    i30 = i23;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 5:
                            case 14:
                                T t17 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 1) {
                                    t13 = t17;
                                    unsafe2.putLong(t10, jOffset, ArrayDecoders.decodeFixed64(bArr2, i35));
                                    iDecodeUnknownField = i35 + 8;
                                    i32 = i22 | i41;
                                    i30 = i23;
                                    i31 = i24;
                                    t15 = t13;
                                    i33 = i16;
                                    i34 = i20;
                                    i28 = i11;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 6:
                            case 13:
                                i25 = i11;
                                t14 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 5) {
                                    unsafe2.putInt(t14, jOffset, ArrayDecoders.decodeFixed32(bArr2, i35));
                                    iDecodeUnknownField = i35 + 4;
                                    int i43 = i22 | i41;
                                    t15 = t14;
                                    i28 = i25;
                                    i30 = i23;
                                    i31 = i24;
                                    i34 = i20;
                                    i29 = i12;
                                    i32 = i43;
                                    i33 = i16;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 7:
                                i25 = i11;
                                t14 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint64(bArr2, i35, registers2);
                                    UnsafeUtil.putBoolean(t14, jOffset, registers2.long1 != 0);
                                    int i432 = i22 | i41;
                                    t15 = t14;
                                    i28 = i25;
                                    i30 = i23;
                                    i31 = i24;
                                    i34 = i20;
                                    i29 = i12;
                                    i32 = i432;
                                    i33 = i16;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 8:
                                i25 = i11;
                                t14 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                bArr2 = bArr;
                                i24 = i39;
                                if (i37 == 2) {
                                    iDecodeUnknownField = (i38 & 536870912) == 0 ? ArrayDecoders.decodeString(bArr2, i35, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr2, i35, registers2);
                                    unsafe2.putObject(t14, jOffset, registers2.object1);
                                    int i4322 = i22 | i41;
                                    t15 = t14;
                                    i28 = i25;
                                    i30 = i23;
                                    i31 = i24;
                                    i34 = i20;
                                    i29 = i12;
                                    i32 = i4322;
                                    i33 = i16;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 9:
                                t14 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                i24 = i39;
                                bArr2 = bArr;
                                if (i37 == 2) {
                                    i25 = i11;
                                    iDecodeUnknownField = ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(i23), bArr2, i35, i25, registers2);
                                    if ((i22 & i41) == 0) {
                                        unsafe2.putObject(t14, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t14, jOffset, Internal.mergeMessage(unsafe2.getObject(t14, jOffset), registers2.object1));
                                    }
                                    int i43222 = i22 | i41;
                                    t15 = t14;
                                    i28 = i25;
                                    i30 = i23;
                                    i31 = i24;
                                    i34 = i20;
                                    i29 = i12;
                                    i32 = i43222;
                                    i33 = i16;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 10:
                                t12 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                i24 = i39;
                                bArr2 = bArr;
                                if (i37 == 2) {
                                    iDecodeUnknownField = ArrayDecoders.decodeBytes(bArr2, i35, registers2);
                                    unsafe2.putObject(t12, jOffset, registers2.object1);
                                    i32 = i22 | i41;
                                    i28 = i11;
                                    t15 = t12;
                                    i30 = i23;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 12:
                                t12 = t15;
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                i24 = i39;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr2, i35, registers2);
                                    int i44 = registers2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = messageSchema2.getEnumFieldVerifier(i23);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i44)) {
                                        unsafe2.putInt(t12, jOffset, i44);
                                        i32 = i22 | i41;
                                        i28 = i11;
                                        t15 = t12;
                                        i30 = i23;
                                        i31 = i24;
                                        i33 = i16;
                                        i34 = i20;
                                        i29 = i12;
                                    } else {
                                        getMutableUnknownFields(t10).storeField(i24, Long.valueOf(i44));
                                        i28 = i11;
                                        t15 = t12;
                                        i32 = i22;
                                        i30 = i23;
                                        i31 = i24;
                                        i33 = i16;
                                        i34 = i20;
                                        i29 = i12;
                                    }
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 15:
                                i23 = iPositionForFieldNumber;
                                i24 = i39;
                                bArr2 = bArr;
                                i16 = i36;
                                if (i37 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr2, i35, registers2);
                                    t12 = t10;
                                    unsafe2.putInt(t12, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                    i32 = i22 | i41;
                                    i28 = i11;
                                    t15 = t12;
                                    i30 = i23;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 16:
                                i23 = iPositionForFieldNumber;
                                i16 = i36;
                                if (i37 == 0) {
                                    bArr2 = bArr;
                                    int iDecodeVarint642 = ArrayDecoders.decodeVarint64(bArr2, i35, registers2);
                                    i24 = i39;
                                    unsafe2.putLong(t10, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                    i32 = i22 | i41;
                                    t15 = t10;
                                    i28 = i11;
                                    i30 = i23;
                                    iDecodeUnknownField = iDecodeVarint642;
                                    i31 = i24;
                                    i33 = i16;
                                    i34 = i20;
                                    i29 = i12;
                                } else {
                                    i24 = i39;
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            case 17:
                                if (i37 == 3) {
                                    iDecodeUnknownField = ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), bArr, i35, i11, (i36 << 3) | 4, registers);
                                    if ((i22 & i41) == 0) {
                                        unsafe2.putObject(t15, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t15, jOffset, Internal.mergeMessage(unsafe2.getObject(t15, jOffset), registers2.object1));
                                    }
                                    i32 = i22 | i41;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i12;
                                    i30 = iPositionForFieldNumber;
                                    i31 = i39;
                                    i33 = i36;
                                    i34 = i20;
                                } else {
                                    i23 = iPositionForFieldNumber;
                                    i16 = i36;
                                    i24 = i39;
                                    i13 = i12;
                                    i17 = i35;
                                    i19 = i22;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i18 = i24;
                                }
                                break;
                            default:
                                i23 = iPositionForFieldNumber;
                                i24 = i39;
                                i16 = i36;
                                i13 = i12;
                                i17 = i35;
                                i19 = i22;
                                i21 = i23;
                                unsafe = unsafe2;
                                i18 = i24;
                                break;
                        }
                    } else {
                        i16 = i36;
                        T t18 = t15;
                        bArr2 = bArr;
                        if (iType != 27) {
                            i21 = iPositionForFieldNumber;
                            i19 = i32;
                            i20 = i34;
                            if (iType <= 49) {
                                int i45 = i35;
                                unsafe = unsafe2;
                                i27 = i39;
                                iDecodeUnknownField = parseRepeatedField(t10, bArr, i35, i11, i39, i16, i37, i21, i38, iType, jOffset, registers);
                                if (iDecodeUnknownField != i45) {
                                    messageSchema2 = this;
                                    t15 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i12;
                                    registers2 = registers;
                                    i33 = i16;
                                    i31 = i27;
                                    i30 = i21;
                                    i32 = i19;
                                    i34 = i20;
                                    unsafe2 = unsafe;
                                } else {
                                    i13 = i12;
                                    i17 = iDecodeUnknownField;
                                    i18 = i27;
                                }
                            } else {
                                i26 = i35;
                                unsafe = unsafe2;
                                i27 = i39;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(t10, bArr, i26, i11, i27, i16, i37, i38, iType, jOffset, i21, registers);
                                    if (iDecodeUnknownField != i26) {
                                        messageSchema2 = this;
                                        t15 = t10;
                                        bArr2 = bArr;
                                        i28 = i11;
                                        i29 = i12;
                                        registers2 = registers;
                                        i33 = i16;
                                        i31 = i27;
                                        i30 = i21;
                                        i32 = i19;
                                        i34 = i20;
                                        unsafe2 = unsafe;
                                    } else {
                                        i13 = i12;
                                        i17 = iDecodeUnknownField;
                                        i18 = i27;
                                    }
                                } else if (i37 == 2) {
                                    iDecodeUnknownField = parseMapField(t10, bArr, i26, i11, i21, jOffset, registers);
                                    if (iDecodeUnknownField != i26) {
                                        messageSchema2 = this;
                                        t15 = t10;
                                        bArr2 = bArr;
                                        i28 = i11;
                                        i29 = i12;
                                        registers2 = registers;
                                        i33 = i16;
                                        i31 = i27;
                                        i30 = i21;
                                        i32 = i19;
                                        i34 = i20;
                                        unsafe2 = unsafe;
                                    } else {
                                        i13 = i12;
                                        i17 = iDecodeUnknownField;
                                        i18 = i27;
                                    }
                                }
                            }
                        } else if (i37 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(t18, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t18, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            i20 = i34;
                            iDecodeUnknownField = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), i39, bArr, i35, i11, protobufListMutableCopyWithCapacity2, registers);
                            t15 = t10;
                            i28 = i11;
                            i31 = i39;
                            i33 = i16;
                            i30 = iPositionForFieldNumber;
                            i32 = i32;
                            i34 = i20;
                            i29 = i12;
                        } else {
                            i21 = iPositionForFieldNumber;
                            i19 = i32;
                            i20 = i34;
                            i26 = i35;
                            unsafe = unsafe2;
                            i27 = i39;
                        }
                        i13 = i12;
                        i17 = i26;
                        i18 = i27;
                    }
                }
                if (i18 != i13 || i13 == 0) {
                    iDecodeUnknownField = (!this.hasExtensions || registers.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? ArrayDecoders.decodeUnknownField(i18, bArr, i17, i11, getMutableUnknownFields(t10), registers) : ArrayDecoders.decodeExtensionOrUnknownField(i18, bArr, i17, i11, t10, this.defaultInstance, this.unknownFieldSchema, registers);
                    t15 = t10;
                    bArr2 = bArr;
                    i28 = i11;
                    i31 = i18;
                    messageSchema2 = this;
                    registers2 = registers;
                    i33 = i16;
                    i30 = i21;
                    i32 = i19;
                    i34 = i20;
                    unsafe2 = unsafe;
                    i29 = i13;
                } else {
                    i14 = 1048575;
                    messageSchema = this;
                    iDecodeUnknownField = i17;
                    i31 = i18;
                    i32 = i19;
                    i34 = i20;
                }
            } else {
                unsafe = unsafe2;
                i13 = i29;
                messageSchema = messageSchema2;
                i14 = 1048575;
            }
        }
        if (i34 != i14) {
            t11 = t10;
            unsafe.putInt(t11, i34, i32);
        } else {
            t11 = t10;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i46 = messageSchema.checkInitializedCount; i46 < messageSchema.repeatedFieldOffsetStart; i46++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t11, messageSchema.intArray[i46], unknownFieldSetLite, messageSchema.unknownFieldSchema);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t11, unknownFieldSetLite);
        }
        if (i13 == 0) {
            if (iDecodeUnknownField != i11) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iDecodeUnknownField > i11 || i31 != i13) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iDecodeUnknownField;
    }

    @Override // com.google.protobuf.Schema
    public void writeTo(T t10, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t10, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(t10, writer);
        } else {
            writeFieldsInAscendingOrderProto2(t10, writer);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private boolean isFieldPresent(T t10, int i10) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10);
        long j10 = 1048575 & iPresenceMaskAndOffsetAt;
        if (j10 != 1048575) {
            return ((1 << (iPresenceMaskAndOffsetAt >>> 20)) & UnsafeUtil.getInt(t10, j10)) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i10);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.getDouble(t10, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.getFloat(t10, jOffset)) != 0;
            case 2:
                return UnsafeUtil.getLong(t10, jOffset) != 0;
            case 3:
                return UnsafeUtil.getLong(t10, jOffset) != 0;
            case 4:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 5:
                return UnsafeUtil.getLong(t10, jOffset) != 0;
            case 6:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 7:
                return UnsafeUtil.getBoolean(t10, jOffset);
            case 8:
                Object object = UnsafeUtil.getObject(t10, jOffset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof ByteString) {
                    return !ByteString.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.getObject(t10, jOffset) != null;
            case 10:
                return !ByteString.EMPTY.equals(UnsafeUtil.getObject(t10, jOffset));
            case 11:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 12:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 13:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 14:
                return UnsafeUtil.getLong(t10, jOffset) != 0;
            case 15:
                return UnsafeUtil.getInt(t10, jOffset) != 0;
            case 16:
                return UnsafeUtil.getLong(t10, jOffset) != 0;
            case 17:
                return UnsafeUtil.getObject(t10, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private int positionForFieldNumber(int i10, int i11) {
        if (i10 < this.minFieldNumber || i10 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i10, i11);
    }

    /* JADX DEBUG: Type inference failed for r1v0. Raw type applied. Possible types: com.google.protobuf.UnknownFieldSchema<?, ?>, com.google.protobuf.UnknownFieldSchema<UT, UB> */
    /* JADX DEBUG: Type inference failed for r2v0. Raw type applied. Possible types: com.google.protobuf.ExtensionSchema<?>, com.google.protobuf.ExtensionSchema<ET extends com.google.protobuf.FieldSet$FieldDescriptorLite<ET>> */
    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t10, reader, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t10, byte[] bArr, int i10, int i11, ArrayDecoders.Registers registers) throws IOException {
        if (this.proto3) {
            parseProto3Message(t10, bArr, i10, i11, registers);
        } else {
            parseProto2Message(t10, bArr, i10, i11, 0, registers);
        }
    }

    private boolean equals(T t10, T t11, int i10) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i10);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (arePresentForEquals(t10, t11, i10) && Double.doubleToLongBits(UnsafeUtil.getDouble(t10, jOffset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(t11, jOffset))) {
                    break;
                }
                break;
            case 1:
                if (arePresentForEquals(t10, t11, i10) && Float.floatToIntBits(UnsafeUtil.getFloat(t10, jOffset)) == Float.floatToIntBits(UnsafeUtil.getFloat(t11, jOffset))) {
                    break;
                }
                break;
            case 2:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getLong(t10, jOffset) == UnsafeUtil.getLong(t11, jOffset)) {
                    break;
                }
                break;
            case 3:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getLong(t10, jOffset) == UnsafeUtil.getLong(t11, jOffset)) {
                    break;
                }
                break;
            case 4:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 5:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getLong(t10, jOffset) == UnsafeUtil.getLong(t11, jOffset)) {
                    break;
                }
                break;
            case 6:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 7:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getBoolean(t10, jOffset) == UnsafeUtil.getBoolean(t11, jOffset)) {
                    break;
                }
                break;
            case 8:
                if (arePresentForEquals(t10, t11, i10) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t10, jOffset), UnsafeUtil.getObject(t11, jOffset))) {
                    break;
                }
                break;
            case 9:
                if (arePresentForEquals(t10, t11, i10) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t10, jOffset), UnsafeUtil.getObject(t11, jOffset))) {
                    break;
                }
                break;
            case 10:
                if (arePresentForEquals(t10, t11, i10) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t10, jOffset), UnsafeUtil.getObject(t11, jOffset))) {
                    break;
                }
                break;
            case 11:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 12:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 13:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 14:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getLong(t10, jOffset) == UnsafeUtil.getLong(t11, jOffset)) {
                    break;
                }
                break;
            case 15:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getInt(t10, jOffset) == UnsafeUtil.getInt(t11, jOffset)) {
                    break;
                }
                break;
            case 16:
                if (arePresentForEquals(t10, t11, i10) && UnsafeUtil.getLong(t10, jOffset) == UnsafeUtil.getLong(t11, jOffset)) {
                    break;
                }
                break;
            case 17:
                if (arePresentForEquals(t10, t11, i10) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t10, jOffset), UnsafeUtil.getObject(t11, jOffset))) {
                    break;
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (isOneofCaseEqual(t10, t11, i10) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t10, jOffset), UnsafeUtil.getObject(t11, jOffset))) {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.google.protobuf.Schema */
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i10, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i10)));
    }
}
