/*    */ package WEB.com.insigma.siis.local.business.civilrelief.capitaspending;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa02;
/*    */ import com.insigma.siis.local.module.civilrelief.capitaspending.CapitaspendingDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CapitaspendingBS
/*    */   extends BSSupport
/*    */ {
/*    */   public CapitaspendingDTO getStandard() throws AppException {
/* 22 */     CapitaspendingDTO dto = new CapitaspendingDTO();
/* 23 */     HBSession session = HBUtil.getHBSession();
/* 24 */     String sql = "select eaa022,eaa023 from aa02 t where t.eaa022 = '802'";
/* 25 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 26 */     if (it != null && it.size() > 0) {
/* 27 */       for (int i = 0; i < it.size(); i++) {
/* 28 */         Object[] obj1 = it.get(i);
/* 29 */         if (obj1 != null) {
/* 30 */           dto.setHkc182(new Double(obj1[1].toString()));
/*    */         }
/*    */       } 
/*    */     } else {
/* 34 */       throw new AppException("鑾峰彇鍩庨晣灞呮皯浜哄潎鏀嚭澶辫触!");
/*    */     } 
/* 36 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CapitaspendingDTO dto) throws AppException {
/* 45 */     HBSession session = HBUtil.getHBSession();
/* 46 */     Aa02 aa02 = new Aa02();
/* 47 */     aa02.setAaa027("330400");
/* 48 */     aa02.setEaa021(Long.valueOf(Long.parseLong(dto.getEaa021())));
/* 49 */     aa02.setEaa022("802");
/* 50 */     aa02.setEaa023(Double.valueOf(Double.parseDouble(dto.getHkc182_set())));
/* 51 */     aa02.setEaz072(Long.valueOf(HBUtil.getSequence("SQ_EAZ072")));
/* 52 */     session.save(aa02);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilrelief\capitaspending\CapitaspendingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
