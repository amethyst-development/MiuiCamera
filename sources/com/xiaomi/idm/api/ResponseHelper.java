package com.xiaomi.idm.api;

import com.google.protobuf.ByteString;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.constant.ResponseCode;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseHelper {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IDMServiceProto.IDMResponse buildResponse(int i10) {
        return buildResponse(i10, ResponseCode.RequestCode.getResponseMsg(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static IDMServiceProto.IDMResponse buildResponse(ResponseCode.RequestCode requestCode) {
        return buildResponse(requestCode.getCode(), requestCode.getMsg());
    }

    public static IDMServiceProto.IDMResponse buildResponse(int i10, String str) {
        return buildResponse(i10, str, null, null);
    }

    public static IDMServiceProto.IDMResponse buildResponse(int i10, IDMServiceProto.IDMRequest iDMRequest, byte[] bArr) {
        return buildResponse(i10, ResponseCode.RequestCode.getResponseMsg(i10), iDMRequest, bArr);
    }

    public static IDMServiceProto.IDMResponse buildResponse(ResponseCode.RequestCode requestCode, IDMServiceProto.IDMRequest iDMRequest, byte[] bArr) {
        return buildResponse(requestCode.getCode(), requestCode.getMsg(), iDMRequest, bArr);
    }

    public static IDMServiceProto.IDMResponse buildResponse(IDMServiceProto.IDMRequest iDMRequest, byte[] bArr) {
        return buildResponse(ResponseCode.RequestCode.REQUEST_SUCCEED.getCode(), null, iDMRequest, bArr);
    }

    public static IDMServiceProto.IDMResponse buildResponse(int i10, String str, IDMServiceProto.IDMRequest iDMRequest, byte[] bArr) {
        String requestId;
        String serviceId;
        String clientId = "";
        if (str == null) {
            str = "";
        }
        if (iDMRequest == null) {
            requestId = "";
        } else {
            requestId = iDMRequest.getRequestId();
        }
        if (iDMRequest == null) {
            serviceId = "";
        } else {
            serviceId = iDMRequest.getServiceId();
        }
        if (iDMRequest != null) {
            clientId = iDMRequest.getClientId();
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        return IDMServiceProto.IDMResponse.newBuilder().setCode(i10).setMsg(str).setRequestId(requestId).setServiceId(serviceId).setClientId(clientId).setResponse(ByteString.copyFrom(bArr)).build();
    }
}
