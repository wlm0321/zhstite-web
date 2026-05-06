/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc73;
/*    */ import com.insigma.siis.local.module.medicalmgmt.spendsummaryprint.SpendSummaryPrintDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ public class SpendSummaryPrintBS
/*    */   extends BSSupport {
/*    */   public void save(SpendSummaryPrintDTO dto) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     if (dto.getFlag().equals("1")) {
/* 18 */       Kc73 kc73 = new Kc73();
/* 19 */       CopyIgnoreProperty.copy(dto, kc73);
/* 20 */       kc73.setAaz325(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ325"))));
/* 21 */       kc73.setAke007(DateUtil.sysDateToNum());
/* 22 */       kc73.setAae100("1");
/* 23 */       kc73.setAae011(
/* 24 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 25 */       kc73.setAae036(HBUtil.getSysdate());
/* 26 */       sess.save(kc73);
/* 27 */     } else if (dto.getFlag().equals("2")) {
/* 28 */       Kc73 kc73 = (Kc73)sess.get(Kc73.class, dto.getAaz325());
/* 29 */       kc73.setAae100("0");
/* 30 */       kc73.setAae011(
/* 31 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 32 */       kc73.setAae036(HBUtil.getSysdate());
/* 33 */       sess.update(kc73);
/*    */     } else {
/* 35 */       Kc73 kc73 = (Kc73)sess.get(Kc73.class, dto.getAaz325());
/* 36 */       kc73.setAae100("0");
/* 37 */       kc73.setAae011(
/* 38 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 39 */       kc73.setAae036(HBUtil.getSysdate());
/* 40 */       sess.update(kc73);
/*    */       
/* 42 */       Kc73 kc73s = new Kc73();
/* 43 */       CopyIgnoreProperty.copy(dto, kc73s);
/* 44 */       kc73s.setAaz325(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ325"))));
/* 45 */       kc73s.setAke007(DateUtil.sysDateToNum());
/* 46 */       kc73s.setAae100("1");
/* 47 */       kc73s.setAae011(
/* 48 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 49 */       kc73s.setAae036(HBUtil.getSysdate());
/* 50 */       sess.save(kc73s);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\SpendSummaryPrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
