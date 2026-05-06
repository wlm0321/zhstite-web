/*    */ package WEB.com.insigma.siis.local.business.qmcbInfoSelect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*    */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*    */ 
/*    */ public class QmcbReissueBS {
/*    */   public QmcbInfoBackDTO reissue(String eaj001, Long aac001, String kind) throws AppException {
/*  9 */     QmcbService qs = new QmcbService();
/* 10 */     Long long_1 = aac001;
/* 11 */     Long aae074 = Long.valueOf(0L);
/* 12 */     if (eaj001.equals("6010")) {
/* 13 */       return qs.Qmcb_6010((String)long_1, aae074);
/*    */     }
/* 15 */     if (eaj001.equals("6011")) {
/* 16 */       return qs.Qmcb_6011((String)long_1, aae074);
/*    */     }
/* 18 */     if (eaj001.equals("6020")) {
/* 19 */       return qs.Qmcb_6020((String)long_1, aae074);
/*    */     }
/* 21 */     if (eaj001.equals("6021")) {
/* 22 */       String tip = qs.Qmcb_6021((String)long_1, aae074).getMsg();
/* 23 */       tip = String.valueOf(tip) + qs.Qmcb_6030((String)long_1, aae074).getMsg() + qs.Qmcb_6031_yl((String)long_1, aae074).getMsg() + qs.Qmcb_6031_jb((String)long_1, aae074).getMsg() + qs.Qmcb_6031_gs((String)long_1, aae074).getMsg() + qs.Qmcb_6031_yb((String)long_1, aae074).getMsg() + qs.Qmcb_6031_sy((String)long_1, aae074).getMsg();
/* 24 */       return qs.Qmcb_6021((String)long_1, aae074);
/*    */     } 
/* 26 */     if (eaj001.equals("6030")) {
/* 27 */       return qs.Qmcb_6030((String)long_1, aae074);
/*    */     }
/* 29 */     if (eaj001.equals("6031")) {
/* 30 */       if (kind.equals("yl"))
/* 31 */         return qs.Qmcb_6031_yl((String)long_1, aae074); 
/* 32 */       if (kind.equals("jb"))
/* 33 */         return qs.Qmcb_6031_jb((String)long_1, aae074); 
/* 34 */       if (kind.equals("gs"))
/* 35 */         return qs.Qmcb_6031_gs((String)long_1, aae074); 
/* 36 */       if (kind.equals("yb"))
/* 37 */         return qs.Qmcb_6031_yb((String)long_1, aae074); 
/* 38 */       if (kind.equals("sy"))
/* 39 */         return qs.Qmcb_6031_sy((String)long_1, aae074); 
/*    */     } 
/* 41 */     if (eaj001.equals("6040")) {
/* 42 */       return qs.Qmcb_6040((String)long_1, aae074);
/*    */     }
/* 44 */     if (eaj001.equals("6110")) {
/* 45 */       return qs.Qmcb_6110((String)long_1, aae074);
/*    */     }
/* 47 */     if (eaj001.equals("6111")) {
/* 48 */       return qs.Qmcb_6111((String)long_1, aae074);
/*    */     }
/* 50 */     if (eaj001.equals("6120")) {
/* 51 */       return qs.Qmcb_6120((String)long_1, aae074);
/*    */     }
/* 53 */     if (eaj001.equals("6130")) {
/* 54 */       return qs.Qmcb_6130((String)long_1, aae074);
/*    */     }
/* 56 */     if (eaj001.equals("6131")) {
/* 57 */       return qs.Qmcb_6131((String)long_1, kind, aae074);
/*    */     }
/* 59 */     QmcbInfoBackDTO qib = new QmcbInfoBackDTO();
/* 60 */     qib.setMsg("浜ゆ槗閿欒閫夋嫨閿欒");
/* 61 */     qib.setRet("-1");
/* 62 */     return qib;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\qmcbInfoSelect\bs\QmcbReissueBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
