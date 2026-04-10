package com.faceunity.core.model.makeup;

import com.faceunity.core.controller.makeup.MakeupParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUFeaturesData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0003\bè\u0001\u0018\u00002\u00020\u0001:\u0002\u0098\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0005J\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0017j\b\u0012\u0004\u0012\u00020\u0002`\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0016R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010%\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010#R\u0016\u0010'\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010(\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010#R\u0016\u0010)\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010*\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010+\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u0010,\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\u0016\u0010-\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u0010.\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010;\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010#R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00107R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00103R\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00107R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00107R\u0016\u0010A\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00107R\u0016\u0010B\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00107R\u0016\u0010C\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00107R\u0016\u0010D\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00107R\u0016\u0010E\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00107R\u0016\u0010F\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00107R\u0016\u0010G\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00107R\u0016\u0010H\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00107R\u0016\u0010I\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00107R\u0016\u0010J\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00107R\u0016\u0010K\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00107R\u0018\u0010L\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00100R\u0018\u0010M\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00100R\u0018\u0010N\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00100R\u0018\u0010O\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00100R\u0018\u0010P\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00100R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00100R\u0018\u0010R\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00100R\u0018\u0010S\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00100R\u0018\u0010T\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00100R\u0018\u0010U\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00100R.\u0010W\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00100\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010\u0005R\u0018\u0010[\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00100R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00100R\u0018\u0010]\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u00100R\u0016\u0010^\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00103R\u0016\u0010_\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00103R\u0016\u0010`\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00103R\u0016\u0010a\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00103R\u0016\u0010b\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00103R\u0016\u0010c\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00103R\u0016\u0010d\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00103R\u0016\u0010e\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00103R\u0016\u0010f\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\bg\u0010YR$\u0010l\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010o\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010i\"\u0004\bn\u0010kR$\u0010r\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010i\"\u0004\bq\u0010kR$\u0010u\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010i\"\u0004\bt\u0010kR$\u0010x\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010i\"\u0004\bw\u0010kR$\u0010{\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010i\"\u0004\bz\u0010kR$\u0010~\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010i\"\u0004\b}\u0010kR&\u0010\u0081\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010i\"\u0005\b\u0080\u0001\u0010kR'\u0010\u0084\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010i\"\u0005\b\u0083\u0001\u0010kR'\u0010\u0087\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010i\"\u0005\b\u0086\u0001\u0010kR'\u0010\u008a\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010i\"\u0005\b\u0089\u0001\u0010kR'\u0010\u008d\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010i\"\u0005\b\u008c\u0001\u0010kR+\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u0010Y\"\u0005\b\u008f\u0001\u0010\u0005R)\u0010\u0095\u0001\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R)\u0010\u009a\u0001\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u009e\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0005\b\u0010\u0010\u009d\u0001R0\u0010¢\u0001\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u00078F@FX\u0087\u000e¢\u0006\u0017\u0012\u0005\b¡\u0001\u0010\u0016\u001a\u0006\b\u009f\u0001\u0010\u0097\u0001\"\u0006\b \u0001\u0010\u0099\u0001R)\u0010¥\u0001\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b£\u0001\u0010\u0097\u0001\"\u0006\b¤\u0001\u0010\u0099\u0001R'\u0010¨\u0001\u001a\u00020!2\u0006\u0010V\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¦\u0001\u0010i\"\u0005\b§\u0001\u0010kR)\u0010«\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010\u009c\u0001\"\u0006\bª\u0001\u0010\u009d\u0001R)\u0010®\u0001\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u0097\u0001\"\u0006\b\u00ad\u0001\u0010\u0099\u0001R)\u0010±\u0001\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¯\u0001\u0010\u0092\u0001\"\u0006\b°\u0001\u0010\u0094\u0001R)\u0010´\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010\u009c\u0001\"\u0006\b³\u0001\u0010\u009d\u0001R)\u0010·\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bµ\u0001\u0010\u009c\u0001\"\u0006\b¶\u0001\u0010\u009d\u0001R)\u0010º\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010\u009c\u0001\"\u0006\b¹\u0001\u0010\u009d\u0001R)\u0010½\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b»\u0001\u0010\u009c\u0001\"\u0006\b¼\u0001\u0010\u009d\u0001R)\u0010À\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¾\u0001\u0010\u009c\u0001\"\u0006\b¿\u0001\u0010\u009d\u0001R)\u0010Ã\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0001\u0010\u009c\u0001\"\u0006\bÂ\u0001\u0010\u009d\u0001R)\u0010Æ\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÄ\u0001\u0010\u009c\u0001\"\u0006\bÅ\u0001\u0010\u009d\u0001R)\u0010É\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÇ\u0001\u0010\u009c\u0001\"\u0006\bÈ\u0001\u0010\u009d\u0001R)\u0010Ì\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010\u009c\u0001\"\u0006\bË\u0001\u0010\u009d\u0001R)\u0010Ï\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÍ\u0001\u0010\u009c\u0001\"\u0006\bÎ\u0001\u0010\u009d\u0001R)\u0010Ò\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÐ\u0001\u0010\u009c\u0001\"\u0006\bÑ\u0001\u0010\u009d\u0001R)\u0010Õ\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÓ\u0001\u0010\u009c\u0001\"\u0006\bÔ\u0001\u0010\u009d\u0001R)\u0010Ø\u0001\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÖ\u0001\u0010\u009c\u0001\"\u0006\b×\u0001\u0010\u009d\u0001R+\u0010Û\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÙ\u0001\u0010Y\"\u0005\bÚ\u0001\u0010\u0005R+\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÜ\u0001\u0010Y\"\u0005\bÝ\u0001\u0010\u0005R+\u0010á\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bß\u0001\u0010Y\"\u0005\bà\u0001\u0010\u0005R+\u0010ä\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bâ\u0001\u0010Y\"\u0005\bã\u0001\u0010\u0005R+\u0010ç\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bå\u0001\u0010Y\"\u0005\bæ\u0001\u0010\u0005R+\u0010ê\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bè\u0001\u0010Y\"\u0005\bé\u0001\u0010\u0005R+\u0010í\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bë\u0001\u0010Y\"\u0005\bì\u0001\u0010\u0005R+\u0010ð\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bî\u0001\u0010Y\"\u0005\bï\u0001\u0010\u0005R+\u0010ó\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bñ\u0001\u0010Y\"\u0005\bò\u0001\u0010\u0005R+\u0010ö\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bô\u0001\u0010Y\"\u0005\bõ\u0001\u0010\u0005R+\u0010ù\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b÷\u0001\u0010Y\"\u0005\bø\u0001\u0010\u0005R+\u0010ü\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bú\u0001\u0010Y\"\u0005\bû\u0001\u0010\u0005R)\u0010ÿ\u0001\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bý\u0001\u0010\u0092\u0001\"\u0006\bþ\u0001\u0010\u0094\u0001R)\u0010\u0082\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0002\u0010\u0092\u0001\"\u0006\b\u0081\u0002\u0010\u0094\u0001R)\u0010\u0085\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0002\u0010\u0092\u0001\"\u0006\b\u0084\u0002\u0010\u0094\u0001R)\u0010\u0088\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0086\u0002\u0010\u0092\u0001\"\u0006\b\u0087\u0002\u0010\u0094\u0001R)\u0010\u008b\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0002\u0010\u0092\u0001\"\u0006\b\u008a\u0002\u0010\u0094\u0001R)\u0010\u008e\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008c\u0002\u0010\u0092\u0001\"\u0006\b\u008d\u0002\u0010\u0094\u0001R)\u0010\u0091\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0002\u0010\u0092\u0001\"\u0006\b\u0090\u0002\u0010\u0094\u0001R)\u0010\u0094\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0002\u0010\u0092\u0001\"\u0006\b\u0093\u0002\u0010\u0094\u0001R)\u0010\u0097\u0002\u001a\u0002012\u0006\u0010V\u001a\u0002018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0002\u0010\u0092\u0001\"\u0006\b\u0096\u0002\u0010\u0094\u0001¨\u0006\u0099\u0002"}, d2 = {"Lcom/faceunity/core/model/makeup/Makeup;", "Lcom/faceunity/core/model/makeup/SimpleMakeup;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "combinedBundle", "", "isReset", "LWe/s;", "setCombinedConfig", "(Lcom/faceunity/core/entity/FUBundleData;Z)V", "Lcom/faceunity/core/entity/FUColorRGBData;", "color", "Lcom/faceunity/core/model/makeup/Makeup$VersionFlagEnum;", "version", "setLipColor", "(Lcom/faceunity/core/entity/FUColorRGBData;Lcom/faceunity/core/model/makeup/Makeup$VersionFlagEnum;)V", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "()V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getChildBundles", "()Ljava/util/ArrayList;", "Ljava/util/LinkedHashMap;", "", "", "getFieldParams", "()Ljava/util/LinkedHashMap;", "resetMakeup", "", "mLipIntensity", "D", "mPupilIntensity", "mEyeShadowIntensity", "mEyeLineIntensity", "mEyeLashIntensity", "mEyeBrowIntensity", "mBlusherIntensity", "mFoundationIntensity", "mHeightLightIntensity", "mShadowIntensity", "mFilterIntensity", "mCurrentFilterScale", "mLipBundle", "Lcom/faceunity/core/entity/FUBundleData;", "", "mLipType", "I", "mEnableTwoLipColor", "Z", "mLipColor", "Lcom/faceunity/core/entity/FUColorRGBData;", "mLipColorVersion", "Lcom/faceunity/core/model/makeup/Makeup$VersionFlagEnum;", "mEnableLipHighLight", "mLipHighLightStrength", "mLipColor2", "mEnableBrowWarp", "mBrowWarpType", "mEyeLinerColor", "mEyeLashColor", "mBlusherColor", "mBlusherColor2", "mFoundationColor", "mHighLightColor", "mShadowColor", "mEyeBrowColor", "mPupilColor", "mEyeShadowColor", "mEyeShadowColor2", "mEyeShadowColor3", "mEyeShadowColor4", "mEyeBrowBundle", "mEyeShadowBundle", "mEyeShadowBundle2", "mEyeShadowBundle3", "mEyeShadowBundle4", "mPupilBundle", "mEyeLashBundle", "mEyeLinerBundle", "mBlusherBundle", "mBlusherBundle2", "value", "blusherBundle2", "getBlusherBundle2", "()Lcom/faceunity/core/entity/FUBundleData;", "setBlusherBundle2", "mFoundationBundle", "mHighLightBundle", "mShadowBundle", "mEyeShadowTexBlend", "mEyeShadowTexBlend2", "mEyeShadowTexBlend3", "mEyeShadowTexBlend4", "mEyeLashTexBlend", "mEyeLinerTexBlend", "mBlusherTexBlend", "mBlusherTexBlend2", "mPupilTexBlend", "getControlBundle", "getLipIntensity", "()D", "setLipIntensity", "(D)V", "lipIntensity", "getPupilIntensity", "setPupilIntensity", "pupilIntensity", "getEyeShadowIntensity", "setEyeShadowIntensity", "eyeShadowIntensity", "getEyeLineIntensity", "setEyeLineIntensity", "eyeLineIntensity", "getEyeLashIntensity", "setEyeLashIntensity", "eyeLashIntensity", "getEyeBrowIntensity", "setEyeBrowIntensity", "eyeBrowIntensity", "getBlusherIntensity", "setBlusherIntensity", "blusherIntensity", "getFoundationIntensity", "setFoundationIntensity", "foundationIntensity", "getHeightLightIntensity", "setHeightLightIntensity", "heightLightIntensity", "getShadowIntensity", "setShadowIntensity", "shadowIntensity", "getFilterIntensity", "setFilterIntensity", "filterIntensity", "getCurrentFilterScale", "setCurrentFilterScale", "currentFilterScale", "getLipBundle", "setLipBundle", "lipBundle", "getLipType", "()I", "setLipType", "(I)V", "lipType", "getEnableTwoLipColor", "()Z", "setEnableTwoLipColor", "(Z)V", "enableTwoLipColor", "getLipColor", "()Lcom/faceunity/core/entity/FUColorRGBData;", "(Lcom/faceunity/core/entity/FUColorRGBData;)V", "lipColor", "getLipHighLightEnable", "setLipHighLightEnable", "getLipHighLightEnable$annotations", "lipHighLightEnable", "getEnableLipHighLight", "setEnableLipHighLight", "enableLipHighLight", "getLipHighLightStrength", "setLipHighLightStrength", "lipHighLightStrength", "getLipColor2", "setLipColor2", "lipColor2", "getEnableBrowWarp", "setEnableBrowWarp", "enableBrowWarp", "getBrowWarpType", "setBrowWarpType", "browWarpType", "getEyeLinerColor", "setEyeLinerColor", "eyeLinerColor", "getEyeLashColor", "setEyeLashColor", "eyeLashColor", "getBlusherColor", "setBlusherColor", "blusherColor", "getBlusherColor2", "setBlusherColor2", "blusherColor2", "getFoundationColor", "setFoundationColor", "foundationColor", "getHighLightColor", "setHighLightColor", "highLightColor", "getShadowColor", "setShadowColor", "shadowColor", "getEyeBrowColor", "setEyeBrowColor", "eyeBrowColor", "getPupilColor", "setPupilColor", "pupilColor", "getEyeShadowColor", "setEyeShadowColor", "eyeShadowColor", "getEyeShadowColor2", "setEyeShadowColor2", "eyeShadowColor2", "getEyeShadowColor3", "setEyeShadowColor3", "eyeShadowColor3", "getEyeShadowColor4", "setEyeShadowColor4", "eyeShadowColor4", "getEyeBrowBundle", "setEyeBrowBundle", "eyeBrowBundle", "getEyeShadowBundle", "setEyeShadowBundle", "eyeShadowBundle", "getEyeShadowBundle2", "setEyeShadowBundle2", "eyeShadowBundle2", "getEyeShadowBundle3", "setEyeShadowBundle3", "eyeShadowBundle3", "getEyeShadowBundle4", "setEyeShadowBundle4", "eyeShadowBundle4", "getPupilBundle", "setPupilBundle", "pupilBundle", "getEyeLashBundle", "setEyeLashBundle", "eyeLashBundle", "getEyeLinerBundle", "setEyeLinerBundle", "eyeLinerBundle", "getBlusherBundle", "setBlusherBundle", "blusherBundle", "getFoundationBundle", "setFoundationBundle", "foundationBundle", "getHighLightBundle", "setHighLightBundle", "highLightBundle", "getShadowBundle", "setShadowBundle", "shadowBundle", "getEyeShadowTexBlend", "setEyeShadowTexBlend", "eyeShadowTexBlend", "getEyeShadowTexBlend2", "setEyeShadowTexBlend2", "eyeShadowTexBlend2", "getEyeShadowTexBlend3", "setEyeShadowTexBlend3", "eyeShadowTexBlend3", "getEyeShadowTexBlend4", "setEyeShadowTexBlend4", "eyeShadowTexBlend4", "getEyeLashTexBlend", "setEyeLashTexBlend", "eyeLashTexBlend", "getEyeLinerTexBlend", "setEyeLinerTexBlend", "eyeLinerTexBlend", "getBlusherTexBlend", "setBlusherTexBlend", "blusherTexBlend", "getBlusherTexBlend2", "setBlusherTexBlend2", "blusherTexBlend2", "getPupilTexBlend", "setPupilTexBlend", "pupilTexBlend", "VersionFlagEnum", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Makeup extends SimpleMakeup {
    private FUBundleData blusherBundle2;
    private final FUBundleData controlBundle;
    private FUBundleData mBlusherBundle;
    private FUBundleData mBlusherBundle2;
    private FUColorRGBData mBlusherColor;
    private FUColorRGBData mBlusherColor2;
    private double mBlusherIntensity;
    private int mBlusherTexBlend;
    private int mBlusherTexBlend2;
    private int mBrowWarpType;
    private double mCurrentFilterScale;
    private boolean mEnableBrowWarp;
    private boolean mEnableLipHighLight;
    private boolean mEnableTwoLipColor;
    private FUBundleData mEyeBrowBundle;
    private FUColorRGBData mEyeBrowColor;
    private double mEyeBrowIntensity;
    private FUBundleData mEyeLashBundle;
    private FUColorRGBData mEyeLashColor;
    private double mEyeLashIntensity;
    private int mEyeLashTexBlend;
    private double mEyeLineIntensity;
    private FUBundleData mEyeLinerBundle;
    private FUColorRGBData mEyeLinerColor;
    private int mEyeLinerTexBlend;
    private FUBundleData mEyeShadowBundle;
    private FUBundleData mEyeShadowBundle2;
    private FUBundleData mEyeShadowBundle3;
    private FUBundleData mEyeShadowBundle4;
    private FUColorRGBData mEyeShadowColor;
    private FUColorRGBData mEyeShadowColor2;
    private FUColorRGBData mEyeShadowColor3;
    private FUColorRGBData mEyeShadowColor4;
    private double mEyeShadowIntensity;
    private int mEyeShadowTexBlend;
    private int mEyeShadowTexBlend2;
    private int mEyeShadowTexBlend3;
    private int mEyeShadowTexBlend4;
    private double mFilterIntensity;
    private FUBundleData mFoundationBundle;
    private FUColorRGBData mFoundationColor;
    private double mFoundationIntensity;
    private double mHeightLightIntensity;
    private FUBundleData mHighLightBundle;
    private FUColorRGBData mHighLightColor;
    private FUBundleData mLipBundle;
    private FUColorRGBData mLipColor;
    private FUColorRGBData mLipColor2;
    private VersionFlagEnum mLipColorVersion;
    private double mLipHighLightStrength;
    private double mLipIntensity;
    private int mLipType;
    private FUBundleData mPupilBundle;
    private FUColorRGBData mPupilColor;
    private double mPupilIntensity;
    private int mPupilTexBlend;
    private FUBundleData mShadowBundle;
    private FUColorRGBData mShadowColor;
    private double mShadowIntensity;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/model/makeup/Makeup$VersionFlagEnum;", "", "(Ljava/lang/String;I)V", "V1", "V2", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum VersionFlagEnum {
        V1,
        V2
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Makeup(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mCurrentFilterScale = 1.0d;
        this.mLipColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mLipColorVersion = VersionFlagEnum.V1;
        this.mLipColor2 = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeLinerColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeLashColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mBlusherColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mBlusherColor2 = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mFoundationColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mHighLightColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mShadowColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeBrowColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mPupilColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeShadowColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeShadowColor2 = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeShadowColor3 = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEyeShadowColor4 = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
    }

    private final ArrayList<FUBundleData> getChildBundles() {
        ArrayList<FUBundleData> arrayList = new ArrayList<>();
        FUBundleData fUBundleData = this.mLipBundle;
        if (fUBundleData != null) {
            arrayList.add(fUBundleData);
        }
        FUBundleData fUBundleData2 = this.mEyeBrowBundle;
        if (fUBundleData2 != null) {
            arrayList.add(fUBundleData2);
        }
        FUBundleData fUBundleData3 = this.mEyeShadowBundle;
        if (fUBundleData3 != null) {
            arrayList.add(fUBundleData3);
        }
        FUBundleData fUBundleData4 = this.mEyeShadowBundle2;
        if (fUBundleData4 != null) {
            arrayList.add(fUBundleData4);
        }
        FUBundleData fUBundleData5 = this.mEyeShadowBundle3;
        if (fUBundleData5 != null) {
            arrayList.add(fUBundleData5);
        }
        FUBundleData fUBundleData6 = this.mEyeShadowBundle4;
        if (fUBundleData6 != null) {
            arrayList.add(fUBundleData6);
        }
        FUBundleData fUBundleData7 = this.mPupilBundle;
        if (fUBundleData7 != null) {
            arrayList.add(fUBundleData7);
        }
        FUBundleData fUBundleData8 = this.mEyeLashBundle;
        if (fUBundleData8 != null) {
            arrayList.add(fUBundleData8);
        }
        FUBundleData fUBundleData9 = this.mEyeLinerBundle;
        if (fUBundleData9 != null) {
            arrayList.add(fUBundleData9);
        }
        FUBundleData fUBundleData10 = this.mBlusherBundle;
        if (fUBundleData10 != null) {
            arrayList.add(fUBundleData10);
        }
        FUBundleData fUBundleData11 = this.mBlusherBundle2;
        if (fUBundleData11 != null) {
            arrayList.add(fUBundleData11);
        }
        FUBundleData fUBundleData12 = this.mFoundationBundle;
        if (fUBundleData12 != null) {
            arrayList.add(fUBundleData12);
        }
        FUBundleData fUBundleData13 = this.mHighLightBundle;
        if (fUBundleData13 != null) {
            arrayList.add(fUBundleData13);
        }
        FUBundleData fUBundleData14 = this.mShadowBundle;
        if (fUBundleData14 != null) {
            arrayList.add(fUBundleData14);
        }
        return arrayList;
    }

    private final LinkedHashMap<String, Object> getFieldParams() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(MakeupParam.LIP_TYPE, Integer.valueOf(this.mLipType));
        linkedHashMap.put(MakeupParam.IS_TWO_COLOR, Double.valueOf(this.mEnableTwoLipColor ? 1.0d : 0.0d));
        linkedHashMap.put(MakeupParam.MAKEUP_LIP_HIGH_LIGHT_ENABLE, Double.valueOf(this.mEnableLipHighLight ? 1.0d : 0.0d));
        linkedHashMap.put(MakeupParam.MAKEUP_LIP_HIGH_LIGHT_STRENGTH, Double.valueOf(this.mLipHighLightStrength));
        linkedHashMap.put(MakeupParam.BROW_WARP, Double.valueOf(this.mEnableBrowWarp ? 1.0d : 0.0d));
        linkedHashMap.put(MakeupParam.BROW_WARP_TYPE, Integer.valueOf(this.mBrowWarpType));
        linkedHashMap.put("makeup_intensity", Double.valueOf(getMMakeupIntensity()));
        linkedHashMap.put("makeup_intensity_lip", Double.valueOf(this.mLipIntensity));
        linkedHashMap.put("makeup_intensity_eyeLiner", Double.valueOf(this.mEyeLineIntensity));
        linkedHashMap.put("makeup_intensity_blusher", Double.valueOf(this.mBlusherIntensity));
        linkedHashMap.put("makeup_intensity_pupil", Double.valueOf(this.mPupilIntensity));
        linkedHashMap.put("makeup_intensity_eyeBrow", Double.valueOf(this.mEyeBrowIntensity));
        linkedHashMap.put("makeup_intensity_eye", Double.valueOf(this.mEyeShadowIntensity));
        linkedHashMap.put("makeup_intensity_eyelash", Double.valueOf(this.mEyeLashIntensity));
        linkedHashMap.put(MakeupParam.FOUNDATION_INTENSITY, Double.valueOf(this.mFoundationIntensity));
        linkedHashMap.put(MakeupParam.HIGHLIGHT_INTENSITY, Double.valueOf(this.mHeightLightIntensity));
        linkedHashMap.put(MakeupParam.SHADOW_INTENSITY, Double.valueOf(this.mShadowIntensity));
        linkedHashMap.put("filter_level", Double.valueOf(this.mFilterIntensity * this.mCurrentFilterScale));
        if (this.mLipColorVersion == VersionFlagEnum.V2) {
            linkedHashMap.put(MakeupParam.MAKEUP_LIP_COLOR_V2, this.mLipColor.toScaleRGBArray());
        } else {
            linkedHashMap.put("makeup_lip_color", this.mLipColor.toScaleRGBArray());
        }
        linkedHashMap.put(MakeupParam.MAKEUP_LIP_COLOR2, this.mLipColor2.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_LINER_COLOR, this.mEyeLinerColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_LASH_COLOR, this.mEyeLashColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_BLUSHER_COLOR, this.mBlusherColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_BLUSHER_COLOR2, this.mBlusherColor2.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_FOUNDATION_COLOR, this.mFoundationColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_HIGH_LIGHT_COLOR, this.mHighLightColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_SHADOW_COLOR, this.mShadowColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_BROW_COLOR, this.mEyeBrowColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_PUPIL_COLOR, this.mPupilColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_SHADOW_COLOR, this.mEyeShadowColor.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_SHADOW_COLOR2, this.mEyeShadowColor2.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_SHADOW_COLOR3, this.mEyeShadowColor3.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.MAKEUP_EYE_SHADOW_COLOR4, this.mEyeShadowColor4.toScaleRGBArray());
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_SHADOW, Integer.valueOf(this.mEyeShadowTexBlend));
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_SHADOW2, Integer.valueOf(this.mEyeShadowTexBlend2));
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_SHADOW3, Integer.valueOf(this.mEyeShadowTexBlend3));
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_SHADOW4, Integer.valueOf(this.mEyeShadowTexBlend4));
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_LASH, Integer.valueOf(this.mEyeLashTexBlend));
        linkedHashMap.put(MakeupParam.BLEND_TEX_EYE_LINER, Integer.valueOf(this.mEyeLinerTexBlend));
        linkedHashMap.put(MakeupParam.BLEND_TEX_BLUSHER, Integer.valueOf(this.mBlusherTexBlend));
        linkedHashMap.put(MakeupParam.BLEND_TEX_BLUSHER2, Integer.valueOf(this.mBlusherTexBlend2));
        linkedHashMap.put(MakeupParam.BLEND_TEX_PUPIL, Integer.valueOf(this.mPupilTexBlend));
        return linkedHashMap;
    }

    public static /* synthetic */ void getLipHighLightEnable$annotations() {
    }

    private final void resetMakeup() {
        setLipType(0);
        setEnableLipHighLight(false);
        setLipHighLightStrength(0.0d);
        setEnableTwoLipColor(false);
        setEnableBrowWarp(false);
        setBrowWarpType(0);
        setCurrentFilterScale(1.0d);
        setFilterIntensity(0.0d);
        setMakeupIntensity(1.0d);
        setEyeLineIntensity(0.0d);
        setLipIntensity(0.0d);
        setBlusherIntensity(0.0d);
        setPupilIntensity(0.0d);
        setEyeBrowIntensity(0.0d);
        setEyeShadowIntensity(0.0d);
        setEyeLashIntensity(0.0d);
        setFoundationIntensity(0.0d);
        setHeightLightIntensity(0.0d);
        setShadowIntensity(0.0d);
        setLipBundle(null);
        setEyeBrowBundle(null);
        setEyeShadowBundle(null);
        setEyeShadowBundle2(null);
        setEyeShadowBundle3(null);
        setEyeShadowBundle4(null);
        setPupilBundle(null);
        setEyeLashBundle(null);
        setEyeLinerBundle(null);
        setBlusherBundle(null);
        setBlusherBundle2(null);
        setFoundationBundle(null);
        setHighLightBundle(null);
        setShadowBundle(null);
        setLipColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setLipColor2(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeLinerColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeLashColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setBlusherColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setBlusherColor2(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setFoundationColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setHighLightColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setShadowColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeBrowColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setPupilColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeShadowColor(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeShadowColor2(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeShadowColor3(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeShadowColor4(new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d));
        setEyeShadowTexBlend(0);
        setEyeShadowTexBlend2(0);
        setEyeShadowTexBlend3(0);
        setEyeShadowTexBlend4(0);
        setEyeLashTexBlend(0);
        setEyeLinerTexBlend(0);
        setBlusherTexBlend(0);
        setBlusherTexBlend2(0);
        setPupilTexBlend(1);
    }

    @Override // com.faceunity.core.model.makeup.SimpleMakeup, com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap<String, Object> fieldParams = getFieldParams();
        ArrayList<FUBundleData> childBundles = getChildBundles();
        FUBundleData mCombinedBundle$lib_core_release = getMCombinedBundle$lib_core_release();
        if (mCombinedBundle$lib_core_release != null) {
            childBundles.add(0, mCombinedBundle$lib_core_release);
        }
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, fieldParams, null, childBundles, getMIsEnable$lib_core_release(), 8, null);
    }

    /* JADX INFO: renamed from: getBlusherBundle, reason: from getter */
    public final FUBundleData getMBlusherBundle() {
        return this.mBlusherBundle;
    }

    /* JADX INFO: renamed from: getBlusherBundle2, reason: from getter */
    public final FUBundleData getMBlusherBundle2() {
        return this.mBlusherBundle2;
    }

    /* JADX INFO: renamed from: getBlusherColor, reason: from getter */
    public final FUColorRGBData getMBlusherColor() {
        return this.mBlusherColor;
    }

    /* JADX INFO: renamed from: getBlusherColor2, reason: from getter */
    public final FUColorRGBData getMBlusherColor2() {
        return this.mBlusherColor2;
    }

    /* JADX INFO: renamed from: getBlusherIntensity, reason: from getter */
    public final double getMBlusherIntensity() {
        return this.mBlusherIntensity;
    }

    /* JADX INFO: renamed from: getBlusherTexBlend, reason: from getter */
    public final int getMBlusherTexBlend() {
        return this.mBlusherTexBlend;
    }

    /* JADX INFO: renamed from: getBlusherTexBlend2, reason: from getter */
    public final int getMBlusherTexBlend2() {
        return this.mBlusherTexBlend2;
    }

    /* JADX INFO: renamed from: getBrowWarpType, reason: from getter */
    public final int getMBrowWarpType() {
        return this.mBrowWarpType;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getCurrentFilterScale, reason: from getter */
    public final double getMCurrentFilterScale() {
        return this.mCurrentFilterScale;
    }

    /* JADX INFO: renamed from: getEnableBrowWarp, reason: from getter */
    public final boolean getMEnableBrowWarp() {
        return this.mEnableBrowWarp;
    }

    /* JADX INFO: renamed from: getEnableLipHighLight, reason: from getter */
    public final boolean getMEnableLipHighLight() {
        return this.mEnableLipHighLight;
    }

    /* JADX INFO: renamed from: getEnableTwoLipColor, reason: from getter */
    public final boolean getMEnableTwoLipColor() {
        return this.mEnableTwoLipColor;
    }

    /* JADX INFO: renamed from: getEyeBrowBundle, reason: from getter */
    public final FUBundleData getMEyeBrowBundle() {
        return this.mEyeBrowBundle;
    }

    /* JADX INFO: renamed from: getEyeBrowColor, reason: from getter */
    public final FUColorRGBData getMEyeBrowColor() {
        return this.mEyeBrowColor;
    }

    /* JADX INFO: renamed from: getEyeBrowIntensity, reason: from getter */
    public final double getMEyeBrowIntensity() {
        return this.mEyeBrowIntensity;
    }

    /* JADX INFO: renamed from: getEyeLashBundle, reason: from getter */
    public final FUBundleData getMEyeLashBundle() {
        return this.mEyeLashBundle;
    }

    /* JADX INFO: renamed from: getEyeLashColor, reason: from getter */
    public final FUColorRGBData getMEyeLinerColor() {
        return this.mEyeLinerColor;
    }

    /* JADX INFO: renamed from: getEyeLashIntensity, reason: from getter */
    public final double getMEyeLashIntensity() {
        return this.mEyeLashIntensity;
    }

    /* JADX INFO: renamed from: getEyeLashTexBlend, reason: from getter */
    public final int getMEyeLashTexBlend() {
        return this.mEyeLashTexBlend;
    }

    /* JADX INFO: renamed from: getEyeLineIntensity, reason: from getter */
    public final double getMEyeLineIntensity() {
        return this.mEyeLineIntensity;
    }

    /* JADX INFO: renamed from: getEyeLinerBundle, reason: from getter */
    public final FUBundleData getMEyeLinerBundle() {
        return this.mEyeLinerBundle;
    }

    public final FUColorRGBData getEyeLinerColor() {
        return this.mEyeLinerColor;
    }

    /* JADX INFO: renamed from: getEyeLinerTexBlend, reason: from getter */
    public final int getMEyeLinerTexBlend() {
        return this.mEyeLinerTexBlend;
    }

    /* JADX INFO: renamed from: getEyeShadowBundle, reason: from getter */
    public final FUBundleData getMEyeShadowBundle() {
        return this.mEyeShadowBundle;
    }

    /* JADX INFO: renamed from: getEyeShadowBundle2, reason: from getter */
    public final FUBundleData getMEyeShadowBundle2() {
        return this.mEyeShadowBundle2;
    }

    /* JADX INFO: renamed from: getEyeShadowBundle3, reason: from getter */
    public final FUBundleData getMEyeShadowBundle3() {
        return this.mEyeShadowBundle3;
    }

    /* JADX INFO: renamed from: getEyeShadowBundle4, reason: from getter */
    public final FUBundleData getMEyeShadowBundle4() {
        return this.mEyeShadowBundle4;
    }

    /* JADX INFO: renamed from: getEyeShadowColor, reason: from getter */
    public final FUColorRGBData getMEyeShadowColor() {
        return this.mEyeShadowColor;
    }

    /* JADX INFO: renamed from: getEyeShadowColor2, reason: from getter */
    public final FUColorRGBData getMEyeShadowColor2() {
        return this.mEyeShadowColor2;
    }

    /* JADX INFO: renamed from: getEyeShadowColor3, reason: from getter */
    public final FUColorRGBData getMEyeShadowColor3() {
        return this.mEyeShadowColor3;
    }

    /* JADX INFO: renamed from: getEyeShadowColor4, reason: from getter */
    public final FUColorRGBData getMEyeShadowColor4() {
        return this.mEyeShadowColor4;
    }

    /* JADX INFO: renamed from: getEyeShadowIntensity, reason: from getter */
    public final double getMEyeShadowIntensity() {
        return this.mEyeShadowIntensity;
    }

    /* JADX INFO: renamed from: getEyeShadowTexBlend, reason: from getter */
    public final int getMEyeShadowTexBlend() {
        return this.mEyeShadowTexBlend;
    }

    /* JADX INFO: renamed from: getEyeShadowTexBlend2, reason: from getter */
    public final int getMEyeShadowTexBlend2() {
        return this.mEyeShadowTexBlend2;
    }

    /* JADX INFO: renamed from: getEyeShadowTexBlend3, reason: from getter */
    public final int getMEyeShadowTexBlend3() {
        return this.mEyeShadowTexBlend3;
    }

    /* JADX INFO: renamed from: getEyeShadowTexBlend4, reason: from getter */
    public final int getMEyeShadowTexBlend4() {
        return this.mEyeShadowTexBlend4;
    }

    /* JADX INFO: renamed from: getFilterIntensity, reason: from getter */
    public final double getMFilterIntensity() {
        return this.mFilterIntensity;
    }

    /* JADX INFO: renamed from: getFoundationBundle, reason: from getter */
    public final FUBundleData getMFoundationBundle() {
        return this.mFoundationBundle;
    }

    /* JADX INFO: renamed from: getFoundationColor, reason: from getter */
    public final FUColorRGBData getMFoundationColor() {
        return this.mFoundationColor;
    }

    /* JADX INFO: renamed from: getFoundationIntensity, reason: from getter */
    public final double getMFoundationIntensity() {
        return this.mFoundationIntensity;
    }

    /* JADX INFO: renamed from: getHeightLightIntensity, reason: from getter */
    public final double getMHeightLightIntensity() {
        return this.mHeightLightIntensity;
    }

    /* JADX INFO: renamed from: getHighLightBundle, reason: from getter */
    public final FUBundleData getMHighLightBundle() {
        return this.mHighLightBundle;
    }

    /* JADX INFO: renamed from: getHighLightColor, reason: from getter */
    public final FUColorRGBData getMHighLightColor() {
        return this.mHighLightColor;
    }

    /* JADX INFO: renamed from: getLipBundle, reason: from getter */
    public final FUBundleData getMLipBundle() {
        return this.mLipBundle;
    }

    /* JADX INFO: renamed from: getLipColor, reason: from getter */
    public final FUColorRGBData getMLipColor() {
        return this.mLipColor;
    }

    /* JADX INFO: renamed from: getLipColor2, reason: from getter */
    public final FUColorRGBData getMLipColor2() {
        return this.mLipColor2;
    }

    public final boolean getLipHighLightEnable() {
        return getMEnableLipHighLight();
    }

    /* JADX INFO: renamed from: getLipHighLightStrength, reason: from getter */
    public final double getMLipHighLightStrength() {
        return this.mLipHighLightStrength;
    }

    /* JADX INFO: renamed from: getLipIntensity, reason: from getter */
    public final double getMLipIntensity() {
        return this.mLipIntensity;
    }

    /* JADX INFO: renamed from: getLipType, reason: from getter */
    public final int getMLipType() {
        return this.mLipType;
    }

    /* JADX INFO: renamed from: getPupilBundle, reason: from getter */
    public final FUBundleData getMPupilBundle() {
        return this.mPupilBundle;
    }

    /* JADX INFO: renamed from: getPupilColor, reason: from getter */
    public final FUColorRGBData getMPupilColor() {
        return this.mPupilColor;
    }

    /* JADX INFO: renamed from: getPupilIntensity, reason: from getter */
    public final double getMPupilIntensity() {
        return this.mPupilIntensity;
    }

    /* JADX INFO: renamed from: getPupilTexBlend, reason: from getter */
    public final int getMPupilTexBlend() {
        return this.mPupilTexBlend;
    }

    /* JADX INFO: renamed from: getShadowBundle, reason: from getter */
    public final FUBundleData getMShadowBundle() {
        return this.mShadowBundle;
    }

    /* JADX INFO: renamed from: getShadowColor, reason: from getter */
    public final FUColorRGBData getMShadowColor() {
        return this.mShadowColor;
    }

    /* JADX INFO: renamed from: getShadowIntensity, reason: from getter */
    public final double getMShadowIntensity() {
        return this.mShadowIntensity;
    }

    public final void setBlusherBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mBlusherBundle, fUBundleData);
        this.mBlusherBundle = fUBundleData;
    }

    public final void setBlusherBundle2(FUBundleData fUBundleData) {
        replaceItemBundle(this.blusherBundle2, fUBundleData);
        this.blusherBundle2 = fUBundleData;
    }

    public final void setBlusherColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mBlusherColor = value;
        setItemParam(MakeupParam.MAKEUP_BLUSHER_COLOR, value.toScaleRGBArray());
    }

    public final void setBlusherColor2(FUColorRGBData value) {
        l.f(value, "value");
        this.mBlusherColor2 = value;
        setItemParam(MakeupParam.MAKEUP_BLUSHER_COLOR2, value.toScaleRGBArray());
    }

    public final void setBlusherIntensity(double d) {
        this.mBlusherIntensity = d;
        setItemParam("makeup_intensity_blusher", Double.valueOf(d));
    }

    public final void setBlusherTexBlend(int i10) {
        this.mBlusherTexBlend = i10;
        setItemParam(MakeupParam.BLEND_TEX_BLUSHER, Integer.valueOf(i10));
    }

    public final void setBlusherTexBlend2(int i10) {
        this.mBlusherTexBlend2 = i10;
        setItemParam(MakeupParam.BLEND_TEX_BLUSHER2, Integer.valueOf(i10));
    }

    public final void setBrowWarpType(int i10) {
        this.mBrowWarpType = i10;
        setItemParam(MakeupParam.BROW_WARP_TYPE, Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setCombinedConfig(FUBundleData combinedBundle, boolean isReset) {
        if (!getHasLoaded()) {
            setMCombinedBundle$lib_core_release(combinedBundle);
            return;
        }
        FUBundleData mCombinedBundle$lib_core_release = getMCombinedBundle$lib_core_release();
        if (mCombinedBundle$lib_core_release == null && combinedBundle == null) {
            return;
        }
        if (mCombinedBundle$lib_core_release == null || combinedBundle == null || !combinedBundle.isEqual(mCombinedBundle$lib_core_release)) {
            if (isReset) {
                getMModelController().replaceChildBundleData(getMModelId(), mCombinedBundle$lib_core_release, combinedBundle);
                resetMakeup();
            } else {
                getMModelController().updateCombinedConfig(getMModelId(), mCombinedBundle$lib_core_release, combinedBundle, getFieldParams(), getChildBundles());
            }
            setMCombinedBundle$lib_core_release(combinedBundle);
        }
    }

    public final void setCurrentFilterScale(double d) {
        this.mCurrentFilterScale = d;
        setItemParam("filter_level", Double.valueOf(this.mFilterIntensity * d));
    }

    public final void setEnableBrowWarp(boolean z4) {
        this.mEnableBrowWarp = z4;
        setItemParam(MakeupParam.BROW_WARP, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEnableLipHighLight(boolean z4) {
        this.mEnableLipHighLight = z4;
        setItemParam(MakeupParam.MAKEUP_LIP_HIGH_LIGHT_ENABLE, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEnableTwoLipColor(boolean z4) {
        this.mEnableTwoLipColor = z4;
        setItemParam(MakeupParam.IS_TWO_COLOR, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEyeBrowBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeBrowBundle, fUBundleData);
        setItemParam(MakeupParam.BROW_WARP_TYPE, Integer.valueOf(getMBrowWarpType()));
        this.mEyeBrowBundle = fUBundleData;
    }

    public final void setEyeBrowColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeBrowColor = value;
        setItemParam(MakeupParam.MAKEUP_EYE_BROW_COLOR, value.toScaleRGBArray());
    }

    public final void setEyeBrowIntensity(double d) {
        this.mEyeBrowIntensity = d;
        setItemParam("makeup_intensity_eyeBrow", Double.valueOf(d));
    }

    public final void setEyeLashBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeLashBundle, fUBundleData);
        this.mEyeLashBundle = fUBundleData;
    }

    public final void setEyeLashColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeLashColor = value;
        setItemParam(MakeupParam.MAKEUP_EYE_LASH_COLOR, value.toScaleRGBArray());
    }

    public final void setEyeLashIntensity(double d) {
        this.mEyeLashIntensity = d;
        setItemParam("makeup_intensity_eyelash", Double.valueOf(d));
    }

    public final void setEyeLashTexBlend(int i10) {
        this.mEyeLashTexBlend = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_LASH, Integer.valueOf(i10));
    }

    public final void setEyeLineIntensity(double d) {
        this.mEyeLineIntensity = d;
        setItemParam("makeup_intensity_eyeLiner", Double.valueOf(d));
    }

    public final void setEyeLinerBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeLinerBundle, fUBundleData);
        this.mEyeLinerBundle = fUBundleData;
    }

    public final void setEyeLinerColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeLinerColor = value;
        setItemParam(MakeupParam.MAKEUP_EYE_LINER_COLOR, value.toScaleRGBArray());
    }

    public final void setEyeLinerTexBlend(int i10) {
        this.mEyeLinerTexBlend = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_LINER, Integer.valueOf(i10));
    }

    public final void setEyeShadowBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeShadowBundle, fUBundleData);
        this.mEyeShadowBundle = fUBundleData;
    }

    public final void setEyeShadowBundle2(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeShadowBundle2, fUBundleData);
        this.mEyeShadowBundle2 = fUBundleData;
    }

    public final void setEyeShadowBundle3(FUBundleData fUBundleData) {
        replaceItemBundle(getMEyeShadowBundle3(), fUBundleData);
        this.mEyeShadowBundle3 = fUBundleData;
    }

    public final void setEyeShadowBundle4(FUBundleData fUBundleData) {
        replaceItemBundle(this.mEyeShadowBundle4, fUBundleData);
        this.mEyeShadowBundle4 = fUBundleData;
    }

    public final void setEyeShadowColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeShadowColor = value;
        setItemParam(MakeupParam.MAKEUP_EYE_SHADOW_COLOR, value.toScaleRGBArray());
    }

    public final void setEyeShadowColor2(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeShadowColor2 = value;
        setItemParam(MakeupParam.MAKEUP_EYE_SHADOW_COLOR2, value.toScaleRGBArray());
    }

    public final void setEyeShadowColor3(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeShadowColor3 = value;
        setItemParam(MakeupParam.MAKEUP_EYE_SHADOW_COLOR3, value.toScaleRGBArray());
    }

    public final void setEyeShadowColor4(FUColorRGBData value) {
        l.f(value, "value");
        this.mEyeShadowColor4 = value;
        setItemParam(MakeupParam.MAKEUP_EYE_SHADOW_COLOR4, value.toScaleRGBArray());
    }

    public final void setEyeShadowIntensity(double d) {
        this.mEyeShadowIntensity = d;
        setItemParam("makeup_intensity_eye", Double.valueOf(d));
    }

    public final void setEyeShadowTexBlend(int i10) {
        this.mEyeShadowTexBlend = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_SHADOW, Integer.valueOf(i10));
    }

    public final void setEyeShadowTexBlend2(int i10) {
        this.mEyeShadowTexBlend2 = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_SHADOW2, Integer.valueOf(i10));
    }

    public final void setEyeShadowTexBlend3(int i10) {
        this.mEyeShadowTexBlend3 = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_SHADOW3, Integer.valueOf(i10));
    }

    public final void setEyeShadowTexBlend4(int i10) {
        this.mEyeShadowTexBlend4 = i10;
        setItemParam(MakeupParam.BLEND_TEX_EYE_SHADOW4, Integer.valueOf(i10));
    }

    public final void setFilterIntensity(double d) {
        this.mFilterIntensity = d;
        setItemParam("filter_level", Double.valueOf(d * this.mCurrentFilterScale));
    }

    public final void setFoundationBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mFoundationBundle, fUBundleData);
        this.mFoundationBundle = fUBundleData;
    }

    public final void setFoundationColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mFoundationColor = value;
        setItemParam(MakeupParam.MAKEUP_FOUNDATION_COLOR, value.toScaleRGBArray());
    }

    public final void setFoundationIntensity(double d) {
        this.mFoundationIntensity = d;
        setItemParam(MakeupParam.FOUNDATION_INTENSITY, Double.valueOf(d));
    }

    public final void setHeightLightIntensity(double d) {
        this.mHeightLightIntensity = d;
        setItemParam(MakeupParam.HIGHLIGHT_INTENSITY, Double.valueOf(d));
    }

    public final void setHighLightBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mHighLightBundle, fUBundleData);
        this.mHighLightBundle = fUBundleData;
    }

    public final void setHighLightColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mHighLightColor = value;
        setItemParam(MakeupParam.MAKEUP_HIGH_LIGHT_COLOR, value.toScaleRGBArray());
    }

    public final void setLipBundle(FUBundleData fUBundleData) {
        this.mLipBundle = fUBundleData;
        replaceItemBundle(getMLipBundle(), fUBundleData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setLipColor(FUColorRGBData color, VersionFlagEnum version) {
        l.f(color, "color");
        l.f(version, "version");
        this.mLipColor = color;
        this.mLipColorVersion = version;
        setLipColor();
    }

    public final void setLipColor2(FUColorRGBData value) {
        l.f(value, "value");
        this.mLipColor2 = value;
        setItemParam(MakeupParam.MAKEUP_LIP_COLOR2, value.toScaleRGBArray());
    }

    public final void setLipHighLightEnable(boolean z4) {
        setEnableLipHighLight(z4);
    }

    public final void setLipHighLightStrength(double d) {
        this.mLipHighLightStrength = d;
        setItemParam(MakeupParam.MAKEUP_LIP_HIGH_LIGHT_STRENGTH, Double.valueOf(d));
    }

    public final void setLipIntensity(double d) {
        this.mLipIntensity = d;
        setItemParam("makeup_intensity_lip", Double.valueOf(d));
    }

    public final void setLipType(int i10) {
        this.mLipType = i10;
        setItemParam(MakeupParam.LIP_TYPE, Integer.valueOf(i10));
    }

    public final void setPupilBundle(FUBundleData fUBundleData) {
        replaceItemBundle(this.mPupilBundle, fUBundleData);
        this.mPupilBundle = fUBundleData;
    }

    public final void setPupilColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mPupilColor = value;
        setItemParam(MakeupParam.MAKEUP_PUPIL_COLOR, value.toScaleRGBArray());
    }

    public final void setPupilIntensity(double d) {
        this.mPupilIntensity = d;
        setItemParam("makeup_intensity_pupil", Double.valueOf(d));
    }

    public final void setPupilTexBlend(int i10) {
        this.mPupilTexBlend = i10;
        setItemParam(MakeupParam.BLEND_TEX_PUPIL, Integer.valueOf(i10));
    }

    public final void setShadowBundle(FUBundleData fUBundleData) {
        this.mShadowBundle = fUBundleData;
        replaceItemBundle(fUBundleData, fUBundleData);
    }

    public final void setShadowColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mShadowColor = value;
        setItemParam(MakeupParam.MAKEUP_SHADOW_COLOR, value.toScaleRGBArray());
    }

    public final void setShadowIntensity(double d) {
        this.mShadowIntensity = d;
        setItemParam(MakeupParam.SHADOW_INTENSITY, Double.valueOf(d));
    }

    public final void setLipColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mLipColor = value;
        this.mLipColorVersion = VersionFlagEnum.V1;
        setLipColor();
    }

    private final void setLipColor() {
        setItemParam(this.mLipColorVersion == VersionFlagEnum.V2 ? MakeupParam.MAKEUP_LIP_COLOR_V2 : "makeup_lip_color", this.mLipColor.toScaleRGBArray());
    }

    @Override // com.faceunity.core.model.makeup.SimpleMakeup
    public void setCombinedConfig(FUBundleData combinedBundle) {
        if (!getHasLoaded()) {
            setMCombinedBundle$lib_core_release(combinedBundle);
            return;
        }
        FUBundleData mCombinedBundle$lib_core_release = getMCombinedBundle$lib_core_release();
        if (mCombinedBundle$lib_core_release == null && combinedBundle == null) {
            return;
        }
        if (mCombinedBundle$lib_core_release == null || combinedBundle == null || !combinedBundle.isEqual(mCombinedBundle$lib_core_release)) {
            getMModelController().replaceChildBundleData(getMModelId(), getMCombinedBundle$lib_core_release(), combinedBundle);
            resetMakeup();
            setMCombinedBundle$lib_core_release(combinedBundle);
        }
    }
}
