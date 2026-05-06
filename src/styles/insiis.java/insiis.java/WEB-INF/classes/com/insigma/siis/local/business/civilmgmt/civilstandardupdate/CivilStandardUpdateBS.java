/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.civilstandardupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa02;
/*    */ import com.insigma.siis.local.module.civilmgmt.civilstandardupdate.CivilStandardUpdateDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilStandardUpdateBS
/*    */   extends BSSupport
/*    */ {
/*    */   public CivilStandardUpdateDTO getStandard() throws AppException {
/* 21 */     CivilStandardUpdateDTO dto = new CivilStandardUpdateDTO();
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     String sql = "select eaa022,eaa023 from aa02 t where t.eaa022 in ('800', '801') and t.eaa021 =(select max(eaa021) from aa02 a where a.eaa022 in ('800', '801'))";
/* 24 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 25 */     if (it != null && it.size() > 0) {
/* 26 */       Object[] obj1 = it.get(0);
/* 27 */       if (obj1 != null) {
/* 28 */         if (obj1[0].toString().equals("800")) {
/* 29 */           dto.setHkc183(new Double(obj1[1].toString()));
/* 30 */         } else if (obj1[0].toString().equals("801")) {
/* 31 */           dto.setHkc182(new Double(obj1[1].toString()));
/*    */         } 
/*    */       }
/*    */ 
/*    */       
/* 36 */       Object[] obj2 = it.get(1);
/* 37 */       if (obj2 != null) {
/* 38 */         if (obj2[0].toString().equals("800")) {
/* 39 */           dto.setHkc183(new Double(obj2[1].toString()));
/* 40 */         } else if (obj2[0].toString().equals("801")) {
/* 41 */           dto.setHkc182(new Double(obj2[1].toString()));
/*    */         }
/*    */       
/*    */       }
/*    */     } else {
/*    */       
/* 47 */       throw new AppException("鑾峰彇鏈€鏂颁綆淇濇爣鍑嗗け璐?");
/*    */     } 
/* 49 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CivilStandardUpdateDTO dto) throws AppException {
/* 58 */     HBSession session = HBUtil.getHBSession();
/* 59 */     Aa02 aa02_cz = new Aa02();
/* 60 */     aa02_cz.setAaa027("330400");
/* 61 */     aa02_cz.setEaa021(Long.valueOf(Long.parseLong(dto.getEaa021())));
/* 62 */     aa02_cz.setEaa022("801");
/* 63 */     aa02_cz.setEaa023(Double.valueOf(Double.parseDouble(dto.getHkc182_set())));
/* 64 */     aa02_cz.setEaz072(Long.valueOf(HBUtil.getSequence("SQ_EAZ072")));
/* 65 */     session.save(aa02_cz);
/* 66 */     Aa02 aa02_nc = new Aa02();
/* 67 */     aa02_nc.setAaa027("330400");
/* 68 */     aa02_nc.setEaa021(Long.valueOf(Long.parseLong(dto.getEaa021())));
/* 69 */     aa02_nc.setEaa022("800");
/* 70 */     aa02_nc.setEaa023(Double.valueOf(Double.parseDouble(dto.getHkc183_set())));
/* 71 */     aa02_nc.setEaz072(Long.valueOf(HBUtil.getSequence("SQ_EAZ072")));
/* 72 */     session.save(aa02_nc);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\civilstandardupdate\CivilStandardUpdateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
