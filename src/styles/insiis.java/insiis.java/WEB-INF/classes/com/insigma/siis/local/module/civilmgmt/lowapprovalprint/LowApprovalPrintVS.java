/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.lowapprovalprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcp;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ 
/*    */ public class LowApprovalPrintVS extends VSSupport {
/*    */   public void updatePrintLog(String hkc001) throws AppException {
/* 15 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00016", "2");
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + hkc001).uniqueResult();
/* 18 */     Long hkc323 = Long.valueOf(hkcp.getHkc323().longValue() + 1L);
/* 19 */     hkcp.setHkc323(hkc323);
/* 20 */     hkcp.setHkc324(HBUtil.getSysdate());
/* 21 */     sess.update(hkcp);
/*    */     
/* 23 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + hkc001).uniqueResult();
/* 24 */     Long aac001 = hkc1.getAac001();
/* 25 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 26 */     HK25DTO dto1 = new HK25DTO();
/* 27 */     dto1.setHkc001(Long.valueOf(Long.parseLong(hkc001)));
/* 28 */     dto1.setAac001(aac001);
/* 29 */     dto1.setHkc310("P1");
/* 30 */     dto1.setHkc037((new CivilUtil()).takeUserArea());
/* 31 */     dto1.setHkc312("1");
/* 32 */     dto1.setHkc313("1");
/* 33 */     dto1.setHkc314("1");
/* 34 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 35 */     dto1.setHkc316("1");
/* 36 */     dto1.setHkc311(hkc311);
/*    */     
/* 38 */     (new CivilUtil()).saveHK25(dto1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\lowapprovalprint\LowApprovalPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
