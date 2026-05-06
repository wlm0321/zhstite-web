/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc72;
/*    */ import com.insigma.siis.local.module.medicalmgmt.spenddetailprint.SpendDetailPrintDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ public class SpendDetailPrintBS
/*    */   extends BSSupport {
/*    */   public void save(SpendDetailPrintDTO dto) throws AppException {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     if (dto.getFlag().equals("1")) {
/* 18 */       Kc72 kc72 = new Kc72();
/* 19 */       CopyIgnoreProperty.copy(dto, kc72);
/* 20 */       kc72.setAaz323(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ323"))));
/* 21 */       kc72.setAke007(DateUtil.sysDateToNum());
/* 22 */       kc72.setAae100("1");
/* 23 */       kc72.setAae011(
/* 24 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 25 */       kc72.setAae036(HBUtil.getSysdate());
/* 26 */       sess.save(kc72);
/* 27 */     } else if (dto.getFlag().equals("2")) {
/* 28 */       Kc72 kc72 = (Kc72)sess.get(Kc72.class, dto.getAaz323());
/* 29 */       kc72.setAae100("0");
/* 30 */       kc72.setAae011(
/* 31 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 32 */       kc72.setAae036(HBUtil.getSysdate());
/* 33 */       sess.update(kc72);
/*    */     } else {
/* 35 */       Kc72 kc72 = (Kc72)sess.get(Kc72.class, dto.getAaz323());
/* 36 */       kc72.setAae100("0");
/* 37 */       kc72.setAae011(
/* 38 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 39 */       kc72.setAae036(HBUtil.getSysdate());
/* 40 */       sess.update(kc72);
/*    */       
/* 42 */       Kc72 kc72s = new Kc72();
/* 43 */       CopyIgnoreProperty.copy(dto, kc72s);
/* 44 */       kc72s.setAaz323(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ323"))));
/* 45 */       kc72s.setAke007(DateUtil.sysDateToNum());
/* 46 */       kc72s.setAae100("1");
/* 47 */       kc72s.setAae011(
/* 48 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 49 */       kc72s.setAae036(HBUtil.getSysdate());
/* 50 */       sess.save(kc72s);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\SpendDetailPrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
