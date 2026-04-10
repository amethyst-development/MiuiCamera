package com.xiaomi.camera.mivi.qcom.bean;

import A.N;
import Dj.a;
import Dj.d;
import android.text.TextUtils;
import com.xiaomi.camera.mivi.util.ImageFormatUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import vendor.xiaomi.hardware.aidlbgservice.CallbackData;
import vendor.xiaomi.hardware.aidlbgservice.Image;

/* JADX INFO: loaded from: classes5.dex */
public class RequestData {
    private int mCameraId;
    private String mImageName;
    private String mMetadata;
    private List<CallbackDataMetadata> mMetadataList;
    private int mType = 0;
    private long mTimestampUs = 0;
    private ArrayList<ImageData> mImages = new ArrayList<>();
    private int mSessionId = 0;
    private int mFrameNumber = 0;
    private int mOrientation = 0;
    private boolean isHeifCapture = false;
    private int mClientId = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static RequestData opt(CallbackData callbackData) {
        ImageData imageData;
        boolean z4;
        RequestData requestData = new RequestData();
        requestData.mType = callbackData.b;
        requestData.mTimestampUs = callbackData.e;
        String str = callbackData.f29430f;
        requestData.mMetadata = str;
        requestData.mMetadataList = CallbackDataMetadata.unmarshal(str);
        requestData.mCameraId = callbackData.f29428a;
        requestData.mImageName = requestData.getMetadataValueOf(CallbackDataMetadataKey.JPEG_NAME);
        Image[] imageArr = callbackData.f29431g;
        int length = imageArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                imageData = null;
                z4 = false;
                break;
            }
            Image image = imageArr[i10];
            if (image.f29436a == 34) {
                z4 = true;
                requestData.isHeifCapture = true;
                imageData = new ImageData(image.b, image.f29437c, 1212500294);
                break;
            }
            i10++;
        }
        if (z4) {
            requestData.mImages.add(imageData);
        } else {
            for (Image image2 : callbackData.f29431g) {
                requestData.mImages.add(new ImageData(image2.b, image2.f29437c, ImageFormatUtil.imageFormatToPublic(image2.f29436a)));
            }
        }
        requestData.mSessionId = callbackData.d;
        requestData.mFrameNumber = callbackData.f29429c;
        requestData.mClientId = callbackData.f29433i;
        return requestData;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return isImageDataEquals(this.mImages, ((RequestData) obj).mImages);
    }

    public int getCameraId() {
        return this.mCameraId;
    }

    public int getClientId() {
        return this.mClientId;
    }

    public int getFrameNumber() {
        return this.mFrameNumber;
    }

    public String getImageName() {
        return this.mImageName;
    }

    public ArrayList<ImageData> getImages() {
        return this.mImages;
    }

    public String getMetadata() {
        return this.mMetadata;
    }

    public List<CallbackDataMetadata> getMetadataList() {
        return this.mMetadataList;
    }

    public String getMetadataValueOf(String str) {
        List<CallbackDataMetadata> list;
        if (!TextUtils.isEmpty(str) && (list = this.mMetadataList) != null && list.size() > 0) {
            for (CallbackDataMetadata callbackDataMetadata : this.mMetadataList) {
                if (str.equals(callbackDataMetadata.key)) {
                    return callbackDataMetadata.value;
                }
            }
        }
        return null;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getSessionId() {
        return this.mSessionId;
    }

    public long getTimestampUs() {
        return this.mTimestampUs;
    }

    public int getType() {
        return this.mType;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mType), this.mMetadata, this.mImages);
    }

    public boolean isHeifCapture() {
        return this.isHeifCapture;
    }

    public boolean isImageDataEquals(ArrayList<ImageData> arrayList, ArrayList<ImageData> arrayList2) {
        if (arrayList == arrayList2) {
            return true;
        }
        if (arrayList == null || arrayList2 == null) {
            return false;
        }
        return arrayList.size() == arrayList2.size() && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList);
    }

    public void setCameraId(int i10) {
        this.mCameraId = i10;
    }

    public void setClientId(int i10) {
        this.mClientId = i10;
    }

    public void setImages(ArrayList<ImageData> arrayList) {
        this.mImages = arrayList;
    }

    public void setMetadata(String str) {
        this.mMetadata = str;
    }

    public void setSessionId(int i10) {
        this.mSessionId = i10;
    }

    public void setTimestampUs(long j10) {
        this.mTimestampUs = j10;
    }

    public void setType(int i10) {
        this.mType = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RequestData{mType=");
        sb2.append(this.mType);
        sb2.append(", mTimestampUs=");
        sb2.append(this.mTimestampUs);
        sb2.append(", mMetadata='");
        sb2.append(this.mMetadata);
        sb2.append(", mMetadataList=");
        sb2.append(this.mMetadataList);
        sb2.append(", mCameraId=");
        sb2.append(this.mCameraId);
        sb2.append(", mImages=");
        sb2.append(this.mImages);
        sb2.append(", mSessionId=");
        sb2.append(this.mSessionId);
        sb2.append(", mFrameNumber=");
        sb2.append(this.mFrameNumber);
        sb2.append(", mOrientation=");
        sb2.append(this.mOrientation);
        sb2.append(", isHeifCapture=");
        sb2.append(this.isHeifCapture);
        sb2.append(", mImageName='");
        sb2.append(this.mImageName);
        sb2.append(", mClientId=");
        return N.h(sb2, this.mClientId, '}');
    }

    public static RequestData opt(a aVar) {
        RequestData requestData = new RequestData();
        requestData.mType = aVar.b;
        requestData.mTimestampUs = aVar.e;
        requestData.mMetadata = aVar.f2089g;
        requestData.mCameraId = aVar.f2086a;
        for (d dVar : aVar.f2090h) {
            requestData.mImages.add(new ImageData(dVar.b, dVar.f2093c, ImageFormatUtil.imageFormatToPublic(dVar.f2092a)));
        }
        requestData.mSessionId = aVar.d;
        requestData.mFrameNumber = aVar.f2087c;
        return requestData;
    }
}
