package com.xiaomi.idm.api.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PropertyProto {

    /* JADX INFO: renamed from: com.xiaomi.idm.api.proto.PropertyProto$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class GetProperties extends GeneratedMessageLite<GetProperties, Builder> implements GetPropertiesOrBuilder {
        private static final GetProperties DEFAULT_INSTANCE;
        private static volatile Parser<GetProperties> PARSER = null;
        public static final int PROPERTYID_FIELD_NUMBER = 1;
        private int propertyIdMemoizedSerializedSize = -1;
        private Internal.IntList propertyId_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<GetProperties, Builder> implements GetPropertiesOrBuilder {
            /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.api.proto.PropertyProto.GetProperties.Builder.<init>():void type: THIS */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllPropertyId(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((GetProperties) this.instance).addAllPropertyId(iterable);
                return this;
            }

            public Builder addPropertyId(int i10) {
                copyOnWrite();
                ((GetProperties) this.instance).addPropertyId(i10);
                return this;
            }

            public Builder clearPropertyId() {
                copyOnWrite();
                ((GetProperties) this.instance).clearPropertyId();
                return this;
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
            public int getPropertyId(int i10) {
                return ((GetProperties) this.instance).getPropertyId(i10);
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
            public int getPropertyIdCount() {
                return ((GetProperties) this.instance).getPropertyIdCount();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
            public List<Integer> getPropertyIdList() {
                return Collections.unmodifiableList(((GetProperties) this.instance).getPropertyIdList());
            }

            public Builder setPropertyId(int i10, int i11) {
                copyOnWrite();
                ((GetProperties) this.instance).setPropertyId(i10, i11);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            private Builder() {
                super(GetProperties.DEFAULT_INSTANCE);
            }
        }

        static {
            GetProperties getProperties = new GetProperties();
            DEFAULT_INSTANCE = getProperties;
            GeneratedMessageLite.registerDefaultInstance(GetProperties.class, getProperties);
        }

        private GetProperties() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPropertyId(Iterable<? extends Integer> iterable) {
            ensurePropertyIdIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.propertyId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPropertyId(int i10) {
            ensurePropertyIdIsMutable();
            this.propertyId_.addInt(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPropertyId() {
            this.propertyId_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensurePropertyIdIsMutable() {
            Internal.IntList intList = this.propertyId_;
            if (intList.isModifiable()) {
                return;
            }
            this.propertyId_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static GetProperties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GetProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GetProperties parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GetProperties> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPropertyId(int i10, int i11) {
            ensurePropertyIdIsMutable();
            this.propertyId_.setInt(i10, i11);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i10) {
                case 1:
                    return new GetProperties();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001'", new Object[]{"propertyId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetProperties> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (GetProperties.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
        public int getPropertyId(int i10) {
            return this.propertyId_.getInt(i10);
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
        public int getPropertyIdCount() {
            return this.propertyId_.size();
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesOrBuilder
        public List<Integer> getPropertyIdList() {
            return this.propertyId_;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Builder newBuilder(GetProperties getProperties) {
            return DEFAULT_INSTANCE.createBuilder(getProperties);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GetProperties parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GetProperties parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GetProperties parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GetProperties parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GetProperties parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GetProperties parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GetProperties parseFrom(InputStream inputStream) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetProperties parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetProperties parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GetProperties parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GetPropertiesOrBuilder extends MessageLiteOrBuilder {
        int getPropertyId(int i10);

        int getPropertyIdCount();

        List<Integer> getPropertyIdList();
    }

    public static final class GetPropertiesResponse extends GeneratedMessageLite<GetPropertiesResponse, Builder> implements GetPropertiesResponseOrBuilder {
        private static final GetPropertiesResponse DEFAULT_INSTANCE;
        private static volatile Parser<GetPropertiesResponse> PARSER = null;
        public static final int PROPERTYNODE_FIELD_NUMBER = 1;
        private Internal.ProtobufList<PropertyNode> propertyNode_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<GetPropertiesResponse, Builder> implements GetPropertiesResponseOrBuilder {
            /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponse.Builder.<init>():void type: THIS */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllPropertyNode(Iterable<? extends PropertyNode> iterable) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).addAllPropertyNode(iterable);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder addPropertyNode(PropertyNode propertyNode) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).addPropertyNode(propertyNode);
                return this;
            }

            public Builder clearPropertyNode() {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).clearPropertyNode();
                return this;
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
            public PropertyNode getPropertyNode(int i10) {
                return ((GetPropertiesResponse) this.instance).getPropertyNode(i10);
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
            public int getPropertyNodeCount() {
                return ((GetPropertiesResponse) this.instance).getPropertyNodeCount();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
            public List<PropertyNode> getPropertyNodeList() {
                return Collections.unmodifiableList(((GetPropertiesResponse) this.instance).getPropertyNodeList());
            }

            public Builder removePropertyNode(int i10) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).removePropertyNode(i10);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder setPropertyNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).setPropertyNode(i10, propertyNode);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            private Builder() {
                super(GetPropertiesResponse.DEFAULT_INSTANCE);
            }

            public Builder addPropertyNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).addPropertyNode(i10, propertyNode);
                return this;
            }

            public Builder setPropertyNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).setPropertyNode(i10, builder.build());
                return this;
            }

            public Builder addPropertyNode(PropertyNode.Builder builder) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).addPropertyNode(builder.build());
                return this;
            }

            public Builder addPropertyNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((GetPropertiesResponse) this.instance).addPropertyNode(i10, builder.build());
                return this;
            }
        }

        static {
            GetPropertiesResponse getPropertiesResponse = new GetPropertiesResponse();
            DEFAULT_INSTANCE = getPropertiesResponse;
            GeneratedMessageLite.registerDefaultInstance(GetPropertiesResponse.class, getPropertiesResponse);
        }

        private GetPropertiesResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPropertyNode(Iterable<? extends PropertyNode> iterable) {
            ensurePropertyNodeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.propertyNode_);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public void addPropertyNode(PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.add(propertyNode);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPropertyNode() {
            this.propertyNode_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensurePropertyNodeIsMutable() {
            Internal.ProtobufList<PropertyNode> protobufList = this.propertyNode_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.propertyNode_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static GetPropertiesResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GetPropertiesResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GetPropertiesResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GetPropertiesResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removePropertyNode(int i10) {
            ensurePropertyNodeIsMutable();
            this.propertyNode_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPropertyNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.set(i10, propertyNode);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i10) {
                case 1:
                    return new GetPropertiesResponse();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"propertyNode_", PropertyNode.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetPropertiesResponse> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (GetPropertiesResponse.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
        public PropertyNode getPropertyNode(int i10) {
            return this.propertyNode_.get(i10);
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
        public int getPropertyNodeCount() {
            return this.propertyNode_.size();
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.GetPropertiesResponseOrBuilder
        public List<PropertyNode> getPropertyNodeList() {
            return this.propertyNode_;
        }

        public PropertyNodeOrBuilder getPropertyNodeOrBuilder(int i10) {
            return this.propertyNode_.get(i10);
        }

        public List<? extends PropertyNodeOrBuilder> getPropertyNodeOrBuilderList() {
            return this.propertyNode_;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Builder newBuilder(GetPropertiesResponse getPropertiesResponse) {
            return DEFAULT_INSTANCE.createBuilder(getPropertiesResponse);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GetPropertiesResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GetPropertiesResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GetPropertiesResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPropertyNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.add(i10, propertyNode);
        }

        public static GetPropertiesResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GetPropertiesResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GetPropertiesResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GetPropertiesResponse parseFrom(InputStream inputStream) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetPropertiesResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetPropertiesResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GetPropertiesResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GetPropertiesResponseOrBuilder extends MessageLiteOrBuilder {
        PropertyNode getPropertyNode(int i10);

        int getPropertyNodeCount();

        List<PropertyNode> getPropertyNodeList();
    }

    public static final class PropertyNode extends GeneratedMessageLite<PropertyNode, Builder> implements PropertyNodeOrBuilder {
        private static final PropertyNode DEFAULT_INSTANCE;
        private static volatile Parser<PropertyNode> PARSER = null;
        public static final int PROPERTYID_FIELD_NUMBER = 1;
        public static final int STATUS_FIELD_NUMBER = 3;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int propertyId_;
        private int status_;
        private ByteString value_ = ByteString.EMPTY;

        public static final class Builder extends GeneratedMessageLite.Builder<PropertyNode, Builder> implements PropertyNodeOrBuilder {
            /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.api.proto.PropertyProto.PropertyNode.Builder.<init>():void type: THIS */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearPropertyId() {
                copyOnWrite();
                ((PropertyNode) this.instance).clearPropertyId();
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((PropertyNode) this.instance).clearStatus();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((PropertyNode) this.instance).clearValue();
                return this;
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
            public int getPropertyId() {
                return ((PropertyNode) this.instance).getPropertyId();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
            public int getStatus() {
                return ((PropertyNode) this.instance).getStatus();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
            public ByteString getValue() {
                return ((PropertyNode) this.instance).getValue();
            }

            public Builder setPropertyId(int i10) {
                copyOnWrite();
                ((PropertyNode) this.instance).setPropertyId(i10);
                return this;
            }

            public Builder setStatus(int i10) {
                copyOnWrite();
                ((PropertyNode) this.instance).setStatus(i10);
                return this;
            }

            public Builder setValue(ByteString byteString) {
                copyOnWrite();
                ((PropertyNode) this.instance).setValue(byteString);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            private Builder() {
                super(PropertyNode.DEFAULT_INSTANCE);
            }
        }

        static {
            PropertyNode propertyNode = new PropertyNode();
            DEFAULT_INSTANCE = propertyNode;
            GeneratedMessageLite.registerDefaultInstance(PropertyNode.class, propertyNode);
        }

        private PropertyNode() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPropertyId() {
            this.propertyId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = getDefaultInstance().getValue();
        }

        public static PropertyNode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PropertyNode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PropertyNode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PropertyNode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPropertyId(int i10) {
            this.propertyId_ = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(int i10) {
            this.status_ = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(ByteString byteString) {
            byteString.getClass();
            this.value_ = byteString;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i10) {
                case 1:
                    return new PropertyNode();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003\u0004", new Object[]{"propertyId_", "value_", "status_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PropertyNode> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (PropertyNode.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
        public int getPropertyId() {
            return this.propertyId_;
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.PropertyNodeOrBuilder
        public ByteString getValue() {
            return this.value_;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Builder newBuilder(PropertyNode propertyNode) {
            return DEFAULT_INSTANCE.createBuilder(propertyNode);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PropertyNode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PropertyNode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PropertyNode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PropertyNode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PropertyNode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PropertyNode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PropertyNode parseFrom(InputStream inputStream) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PropertyNode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PropertyNode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PropertyNode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PropertyNode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PropertyNodeOrBuilder extends MessageLiteOrBuilder {
        int getPropertyId();

        int getStatus();

        ByteString getValue();
    }

    public static final class SetProperties extends GeneratedMessageLite<SetProperties, Builder> implements SetPropertiesOrBuilder {
        private static final SetProperties DEFAULT_INSTANCE;
        private static volatile Parser<SetProperties> PARSER = null;
        public static final int PROPERTYNODE_FIELD_NUMBER = 1;
        private Internal.ProtobufList<PropertyNode> propertyNode_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<SetProperties, Builder> implements SetPropertiesOrBuilder {
            /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.api.proto.PropertyProto.SetProperties.Builder.<init>():void type: THIS */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllPropertyNode(Iterable<? extends PropertyNode> iterable) {
                copyOnWrite();
                ((SetProperties) this.instance).addAllPropertyNode(iterable);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder addPropertyNode(PropertyNode propertyNode) {
                copyOnWrite();
                ((SetProperties) this.instance).addPropertyNode(propertyNode);
                return this;
            }

            public Builder clearPropertyNode() {
                copyOnWrite();
                ((SetProperties) this.instance).clearPropertyNode();
                return this;
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
            public PropertyNode getPropertyNode(int i10) {
                return ((SetProperties) this.instance).getPropertyNode(i10);
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
            public int getPropertyNodeCount() {
                return ((SetProperties) this.instance).getPropertyNodeCount();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
            public List<PropertyNode> getPropertyNodeList() {
                return Collections.unmodifiableList(((SetProperties) this.instance).getPropertyNodeList());
            }

            public Builder removePropertyNode(int i10) {
                copyOnWrite();
                ((SetProperties) this.instance).removePropertyNode(i10);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder setPropertyNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((SetProperties) this.instance).setPropertyNode(i10, propertyNode);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            private Builder() {
                super(SetProperties.DEFAULT_INSTANCE);
            }

            public Builder addPropertyNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((SetProperties) this.instance).addPropertyNode(i10, propertyNode);
                return this;
            }

            public Builder setPropertyNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetProperties) this.instance).setPropertyNode(i10, builder.build());
                return this;
            }

            public Builder addPropertyNode(PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetProperties) this.instance).addPropertyNode(builder.build());
                return this;
            }

            public Builder addPropertyNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetProperties) this.instance).addPropertyNode(i10, builder.build());
                return this;
            }
        }

        static {
            SetProperties setProperties = new SetProperties();
            DEFAULT_INSTANCE = setProperties;
            GeneratedMessageLite.registerDefaultInstance(SetProperties.class, setProperties);
        }

        private SetProperties() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPropertyNode(Iterable<? extends PropertyNode> iterable) {
            ensurePropertyNodeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.propertyNode_);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public void addPropertyNode(PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.add(propertyNode);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPropertyNode() {
            this.propertyNode_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensurePropertyNodeIsMutable() {
            Internal.ProtobufList<PropertyNode> protobufList = this.propertyNode_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.propertyNode_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static SetProperties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SetProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SetProperties parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SetProperties> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removePropertyNode(int i10) {
            ensurePropertyNodeIsMutable();
            this.propertyNode_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPropertyNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.set(i10, propertyNode);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i10) {
                case 1:
                    return new SetProperties();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"propertyNode_", PropertyNode.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SetProperties> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SetProperties.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
        public PropertyNode getPropertyNode(int i10) {
            return this.propertyNode_.get(i10);
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
        public int getPropertyNodeCount() {
            return this.propertyNode_.size();
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesOrBuilder
        public List<PropertyNode> getPropertyNodeList() {
            return this.propertyNode_;
        }

        public PropertyNodeOrBuilder getPropertyNodeOrBuilder(int i10) {
            return this.propertyNode_.get(i10);
        }

        public List<? extends PropertyNodeOrBuilder> getPropertyNodeOrBuilderList() {
            return this.propertyNode_;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Builder newBuilder(SetProperties setProperties) {
            return DEFAULT_INSTANCE.createBuilder(setProperties);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SetProperties parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SetProperties parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SetProperties parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPropertyNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensurePropertyNodeIsMutable();
            this.propertyNode_.add(i10, propertyNode);
        }

        public static SetProperties parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SetProperties parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SetProperties parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SetProperties parseFrom(InputStream inputStream) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SetProperties parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SetProperties parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SetProperties parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetProperties) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SetPropertiesOrBuilder extends MessageLiteOrBuilder {
        PropertyNode getPropertyNode(int i10);

        int getPropertyNodeCount();

        List<PropertyNode> getPropertyNodeList();
    }

    public static final class SetPropertiesResponse extends GeneratedMessageLite<SetPropertiesResponse, Builder> implements SetPropertiesResponseOrBuilder {
        private static final SetPropertiesResponse DEFAULT_INSTANCE;
        private static volatile Parser<SetPropertiesResponse> PARSER = null;
        public static final int STATUSNODE_FIELD_NUMBER = 1;
        private Internal.ProtobufList<PropertyNode> statusNode_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<SetPropertiesResponse, Builder> implements SetPropertiesResponseOrBuilder {
            /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponse.Builder.<init>():void type: THIS */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllStatusNode(Iterable<? extends PropertyNode> iterable) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).addAllStatusNode(iterable);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder addStatusNode(PropertyNode propertyNode) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).addStatusNode(propertyNode);
                return this;
            }

            public Builder clearStatusNode() {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).clearStatusNode();
                return this;
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
            public PropertyNode getStatusNode(int i10) {
                return ((SetPropertiesResponse) this.instance).getStatusNode(i10);
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
            public int getStatusNodeCount() {
                return ((SetPropertiesResponse) this.instance).getStatusNodeCount();
            }

            @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
            public List<PropertyNode> getStatusNodeList() {
                return Collections.unmodifiableList(((SetPropertiesResponse) this.instance).getStatusNodeList());
            }

            public Builder removeStatusNode(int i10) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).removeStatusNode(i10);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Builder setStatusNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).setStatusNode(i10, propertyNode);
                return this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            private Builder() {
                super(SetPropertiesResponse.DEFAULT_INSTANCE);
            }

            public Builder addStatusNode(int i10, PropertyNode propertyNode) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).addStatusNode(i10, propertyNode);
                return this;
            }

            public Builder setStatusNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).setStatusNode(i10, builder.build());
                return this;
            }

            public Builder addStatusNode(PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).addStatusNode(builder.build());
                return this;
            }

            public Builder addStatusNode(int i10, PropertyNode.Builder builder) {
                copyOnWrite();
                ((SetPropertiesResponse) this.instance).addStatusNode(i10, builder.build());
                return this;
            }
        }

        static {
            SetPropertiesResponse setPropertiesResponse = new SetPropertiesResponse();
            DEFAULT_INSTANCE = setPropertiesResponse;
            GeneratedMessageLite.registerDefaultInstance(SetPropertiesResponse.class, setPropertiesResponse);
        }

        private SetPropertiesResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStatusNode(Iterable<? extends PropertyNode> iterable) {
            ensureStatusNodeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.statusNode_);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public void addStatusNode(PropertyNode propertyNode) {
            propertyNode.getClass();
            ensureStatusNodeIsMutable();
            this.statusNode_.add(propertyNode);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatusNode() {
            this.statusNode_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureStatusNodeIsMutable() {
            Internal.ProtobufList<PropertyNode> protobufList = this.statusNode_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.statusNode_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static SetPropertiesResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SetPropertiesResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SetPropertiesResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SetPropertiesResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeStatusNode(int i10) {
            ensureStatusNodeIsMutable();
            this.statusNode_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensureStatusNodeIsMutable();
            this.statusNode_.set(i10, propertyNode);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i10) {
                case 1:
                    return new SetPropertiesResponse();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"statusNode_", PropertyNode.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SetPropertiesResponse> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SetPropertiesResponse.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
        public PropertyNode getStatusNode(int i10) {
            return this.statusNode_.get(i10);
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
        public int getStatusNodeCount() {
            return this.statusNode_.size();
        }

        @Override // com.xiaomi.idm.api.proto.PropertyProto.SetPropertiesResponseOrBuilder
        public List<PropertyNode> getStatusNodeList() {
            return this.statusNode_;
        }

        public PropertyNodeOrBuilder getStatusNodeOrBuilder(int i10) {
            return this.statusNode_.get(i10);
        }

        public List<? extends PropertyNodeOrBuilder> getStatusNodeOrBuilderList() {
            return this.statusNode_;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Builder newBuilder(SetPropertiesResponse setPropertiesResponse) {
            return DEFAULT_INSTANCE.createBuilder(setPropertiesResponse);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SetPropertiesResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SetPropertiesResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SetPropertiesResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStatusNode(int i10, PropertyNode propertyNode) {
            propertyNode.getClass();
            ensureStatusNodeIsMutable();
            this.statusNode_.add(i10, propertyNode);
        }

        public static SetPropertiesResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SetPropertiesResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SetPropertiesResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SetPropertiesResponse parseFrom(InputStream inputStream) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SetPropertiesResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SetPropertiesResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SetPropertiesResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetPropertiesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SetPropertiesResponseOrBuilder extends MessageLiteOrBuilder {
        PropertyNode getStatusNode(int i10);

        int getStatusNodeCount();

        List<PropertyNode> getStatusNodeList();
    }

    private PropertyProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
