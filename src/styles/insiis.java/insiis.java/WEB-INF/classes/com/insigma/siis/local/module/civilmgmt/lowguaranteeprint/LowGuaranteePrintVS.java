/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.lowguaranteeprint;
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
/*    */ public class LowGuaranteePrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void updatePrintLog(String hkc001) throws AppException {
/* 17 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00015", "2");
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + hkc001).uniqueResult();
/* 20 */     Long hkc323 = Long.valueOf(hkcp.getHkc323().longValue() + 1L);
/* 21 */     hkcp.setHkc323(hkc323);
/* 22 */     hkcp.setHkc324(HBUtil.getSysdate());
/* 23 */     sess.update(hkcp);
/*    */     
/* 25 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + hkc001).uniqueResult();
/* 26 */     Long aac001 = hkc1.getAac001();
/* 27 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 28 */     HK25DTO dto1 = new HK25DTO();
/* 29 */     dto1.setHkc001(Long.valueOf(Long.parseLong(hkc001)));
/* 30 */     dto1.setAac001(aac001);
/* 31 */     dto1.setHkc310("P");
/*    */     
/* 33 */     dto1.setHkc037((new CivilUtil()).takeUserArea());
/* 34 */     dto1.setHkc312("1");
/* 35 */     dto1.setHkc313("1");
/* 36 */     dto1.setHkc314("1");
/* 37 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 38 */     dto1.setHkc316("1");
/* 39 */     dto1.setHkc311(hkc311);
/*    */     
/* 41 */     (new CivilUtil()).saveHK25(dto1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\lowguaranteeprint\LowGuaranteePrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
