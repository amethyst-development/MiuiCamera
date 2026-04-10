package org.apache.poi.hmef.attribute;

import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.common.net.HttpHeaders;
import com.xiaomi.engine.CameraOperationMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class TNEFProperty {
    public static final int LEVEL_ATTACHMENT = 2;
    public static final int LEVEL_END_OF_FILE = -1;
    public static final int LEVEL_MESSAGE = 1;
    public static final int PTYPE_APPTIME = 7;
    public static final int PTYPE_BINARY = 258;
    public static final int PTYPE_BOOLEAN = 11;
    public static final int PTYPE_CLASSID = 72;
    public static final int PTYPE_CURRENCY = 6;
    public static final int PTYPE_DOUBLE = 5;
    public static final int PTYPE_ERROR = 10;
    public static final int PTYPE_I2 = 2;
    public static final int PTYPE_I8 = 20;
    public static final int PTYPE_LONG = 3;
    public static final int PTYPE_MULTIVALUED = 4096;
    public static final int PTYPE_NULL = 1;
    public static final int PTYPE_OBJECT = 13;
    public static final int PTYPE_R4 = 4;
    public static final int PTYPE_STRING8 = 30;
    public static final int PTYPE_SYSTIME = 64;
    public static final int PTYPE_UNICODE = 31;
    public static final int PTYPE_UNSPECIFIED = 0;
    public static final int TYPE_BYTE = 6;
    public static final int TYPE_DATE = 3;
    public static final int TYPE_DWORD = 8;
    public static final int TYPE_LONG = 5;
    public static final int TYPE_MAX = 9;
    public static final int TYPE_SHORT = 4;
    public static final int TYPE_STRING = 1;
    public static final int TYPE_TEXT = 2;
    public static final int TYPE_TRIPLES = 0;
    public static final int TYPE_WORD = 7;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final int f27272id;
    public final String mapiProperty;
    public final String name;
    public final int usualType;
    private static Map<Integer, List<TNEFProperty>> properties = new HashMap();
    public static final TNEFProperty ID_AIDOWNER = new TNEFProperty(8, 5, "AidOwner", "PR_OWNER_APPT_ID");
    public static final TNEFProperty ID_ATTACHCREATEDATE = new TNEFProperty(32786, 3, "AttachCreateDate", "PR_CREATION_TIME");
    public static final TNEFProperty ID_ATTACHDATA = new TNEFProperty(32783, 6, "AttachData", "PR_ATTACH_DATA_BIN");
    public static final TNEFProperty ID_ATTACHMENT = new TNEFProperty(36869, 6, "Attachment", null);
    public static final TNEFProperty ID_ATTACHMETAFILE = new TNEFProperty(32785, 6, "AttachMetaFile", "PR_ATTACH_RENDERING");
    public static final TNEFProperty ID_ATTACHMODIFYDATE = new TNEFProperty(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT_YUV2ENGINE, 3, "AttachModifyDate", "PR_LAST_MODIFICATION_TIME");
    public static final TNEFProperty ID_ATTACHRENDERDATA = new TNEFProperty(36866, 6, "AttachRenderData", "attAttachRenddata");
    public static final TNEFProperty ID_ATTACHTITLE = new TNEFProperty(ArcWideSelfieDef.ResultCode.AWS_WARN_DEVICE_ROTATE, 1, "AttachTitle", "PR_ATTACH_FILENAME");
    public static final TNEFProperty ID_ATTACHTRANSPORTFILENAME = new TNEFProperty(36865, 6, "AttachTransportFilename", "PR_ATTACH_TRANSPORT_NAME");
    public static final TNEFProperty ID_BODY = new TNEFProperty(32780, 2, "Body", "PR_BODY");
    public static final TNEFProperty ID_CONVERSATIONID = new TNEFProperty(32779, 1, "ConversationId", "PR_CONVERSATION_KEY");
    public static final TNEFProperty ID_DATEEND = new TNEFProperty(7, 3, "DateEnd", "PR_END_DATE");
    public static final TNEFProperty ID_DATEMODIFIED = new TNEFProperty(ArcWideSelfieDef.ResultCode.AWS_WARN_DEVICE_MOVE_FRONT_BACK, 3, "DateModified", "PR_LAST_MODIFICATION_TIME ");
    public static final TNEFProperty ID_DATERECEIVED = new TNEFProperty(CameraOperationMode.SESSION_OPERATION_MODE_FACE_UNLOCK, 3, "DateReceived", "PR_MESSAGE_DELIVERY_TIME ");
    public static final TNEFProperty ID_DATESENT = new TNEFProperty(32773, 3, "DateSent", "PR_CLIENT_SUBMIT_TIME ");
    public static final TNEFProperty ID_DATESTART = new TNEFProperty(6, 3, "DateStart", "PR_START_DATE ");
    public static final TNEFProperty ID_DELEGATE = new TNEFProperty(2, 6, "Delegate", "PR_RCVD_REPRESENTING_xxx ");
    public static final TNEFProperty ID_FROM = new TNEFProperty(32768, 1, HttpHeaders.FROM, "PR_SENDER_ENTRYID");
    public static final TNEFProperty ID_MAPIPROPERTIES = new TNEFProperty(36867, 6, "MapiProperties", null);
    public static final TNEFProperty ID_MESSAGECLASS = new TNEFProperty(CameraOperationMode.SESSION_OPERATION_MODE_PANORMA, 7, "MessageClass", "PR_MESSAGE_CLASS ");
    public static final TNEFProperty ID_MESSAGEID = new TNEFProperty(32777, 1, "MessageId", "PR_SEARCH_KEY");
    public static final TNEFProperty ID_MESSAGESTATUS = new TNEFProperty(CameraOperationMode.SESSION_OPERATION_MODE_QCFA_FRONT, 6, "MessageStatus", "PR_MESSAGE_FLAGS");
    public static final TNEFProperty ID_NULL = new TNEFProperty(0, -1, "Null", null);
    public static final TNEFProperty ID_OEMCODEPAGE = new TNEFProperty(36871, 6, "OemCodepage", "AttOemCodepage");
    public static final TNEFProperty ID_ORIGINALMESSAGECLASS = new TNEFProperty(6, 7, "OriginalMessageClass", "PR_ORIG_MESSAGE_CLASS");
    public static final TNEFProperty ID_OWNER = new TNEFProperty(0, 6, "Owner", "PR_RCVD_REPRESENTING_xxx");
    public static final TNEFProperty ID_PARENTID = new TNEFProperty(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT, 1, "ParentId", "PR_PARENT_KEY");
    public static final TNEFProperty ID_PRIORITY = new TNEFProperty(32781, 4, "Priority", "PR_IMPORTANCE");
    public static final TNEFProperty ID_RECIPIENTTABLE = new TNEFProperty(36868, 6, "RecipientTable", "PR_MESSAGE_RECIPIENTS");
    public static final TNEFProperty ID_REQUESTRESPONSE = new TNEFProperty(9, 4, "RequestResponse", "PR_RESPONSE_REQUESTED");
    public static final TNEFProperty ID_SENTFOR = new TNEFProperty(1, 6, "SentFor", "PR_SENT_REPRESENTING_xxx");
    public static final TNEFProperty ID_SUBJECT = new TNEFProperty(32772, 1, "Subject", "PR_SUBJECT");
    public static final TNEFProperty ID_TNEFVERSION = new TNEFProperty(36870, 8, "TnefVersion", "attTnefVersion");
    public static final TNEFProperty ID_UNKNOWN = new TNEFProperty(-1, -1, "Unknown", null);

    private TNEFProperty(int i10, int i11, String str, String str2) {
        this.f27272id = i10;
        this.usualType = i11;
        this.name = str;
        this.mapiProperty = str2;
        if (!properties.containsKey(Integer.valueOf(i10))) {
            properties.put(Integer.valueOf(i10), new ArrayList());
        }
        properties.get(Integer.valueOf(i10)).add(this);
    }

    public static TNEFProperty getBest(int i10, int i11) {
        List<TNEFProperty> list = properties.get(Integer.valueOf(i10));
        if (list == null) {
            return ID_UNKNOWN;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        for (TNEFProperty tNEFProperty : list) {
            if (tNEFProperty.usualType == i11) {
                return tNEFProperty;
            }
        }
        return list.get(0);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.name);
        stringBuffer.append(" [");
        stringBuffer.append(this.f27272id);
        stringBuffer.append("]");
        if (this.mapiProperty != null) {
            stringBuffer.append(" (");
            stringBuffer.append(this.mapiProperty);
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }
}
