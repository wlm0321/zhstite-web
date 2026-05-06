/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.paybydisease.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka27;
/*    */ import com.insigma.siis.local.business.medicalmgmt.paybydisease.entity.Kc65;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.medicalmgmt.paybydisease.DiseasesDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.paybydisease.StandardDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PayByDiseaseBS
/*    */   extends BSSupport
/*    */ {
/*    */   public DiseasesDTO getPaidDiseases(Long aaz308) throws AppException {
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     DiseasesDTO dto = new DiseasesDTO();
/* 24 */     Kc65 kc65 = (Kc65)session.createQuery("from Kc65 where aaz308=" + aaz308 + " and aae100='1'").uniqueResult();
/* 25 */     if (kc65 != null) {
/* 26 */       CopyIgnoreProperty.copy(kc65, dto);
/*    */     }
/* 28 */     return dto;
/*    */   }
/*    */   
/*    */   public StandardDTO getKa27(String aka120, String ake001) throws AppException {
/* 32 */     HBSession session = HBUtil.getHBSession();
/* 33 */     StandardDTO dto = new StandardDTO();
/* 34 */     String sql = "from Ka27 where aka120='" + aka120 + "' and ake001='" + ake001 + "' and to_char(sysdate,'yyyymmdd') between aae030 and nvl(aae031,99999999) and aae100='1'";
/* 35 */     Ka27 ka27 = (Ka27)session.createQuery(sql).uniqueResult();
/* 36 */     if (ka27 != null) {
/* 37 */       dto.setAaz321(ka27.getAaz321());
/* 38 */       dto.setEke008(ka27.getEke008());
/* 39 */       dto.setAae013(ka27.getAae013());
/*    */     } 
/* 41 */     return dto;
/*    */   }
/*    */   
/*    */   public void save(DiseasesDTO dto) throws AppException {
/* 45 */     HBSession sess = HBUtil.getHBSession();
/* 46 */     List<Kc65> list = DateFactory.JsonOne(Kc65.class, dto.getGrid1Data(), null);
/* 47 */     for (int i = 0; i < list.size(); i++) {
/* 48 */       ((Kc65)list.get(i)).setAaz322(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ322"))));
/* 49 */       ((Kc65)list.get(i)).setAae100("1");
/* 50 */       sess.save(list.get(i));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\paybydisease\bs\PayByDiseaseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
