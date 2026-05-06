/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ExpertInfoMainDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ExpertInfoMainQueryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.entity.Ka10;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExpertInfoMainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public ExpertInfoMainDTO getInfo(ExpertInfoMainQueryDTO eimqDTO) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     String sql = "from Ka10 a,Kb01 b where a.aaz107=b.aaz107";
/* 26 */     if (eimqDTO.getAaz107() != null) {
/* 27 */       sql = String.valueOf(sql) + " and a.aaz107=" + eimqDTO.getAaz107();
/*    */     }
/* 29 */     List<?> ka10List = sess.createQuery(sql).list();
/* 30 */     if (ka10List.isEmpty()) {
/* 31 */       throw new AppException("娌℃湁鐩稿簲璁板綍");
/*    */     }
/* 33 */     ExpertInfoMainDTO eimDTO = new ExpertInfoMainDTO();
/* 34 */     eimDTO.setKa10List(ka10List);
/* 35 */     return eimDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ExpertInfoMainDTO eimDTO) throws AppException {
/* 43 */     HBSession sess = HBUtil.getHBSession();
/* 44 */     if (eimDTO.getEkz040() != null) {
/* 45 */       Ka10 ka10 = sess.createQuery("from Ka10 a where a.ekz040=:ekz040").setLong("ekz040", eimDTO.getEkz040().longValue()).list().get(0);
/* 46 */       ka10.setAae013(eimDTO.getAae013());
/* 47 */       ka10.setEkc010(eimDTO.getEkc010());
/* 48 */       ka10.setEkc011(eimDTO.getEkc011());
/* 49 */       ka10.setAaz107(eimDTO.getAaz107());
/* 50 */       ka10.setAkf001(eimDTO.getAkf001());
/* 51 */       ka10.setEkz041(eimDTO.getEkz041());
/* 52 */       ka10.setAka020(eimDTO.getAka020());
/* 53 */       ka10.setAka021(eimDTO.getAka021());
/* 54 */       sess.update(ka10);
/*    */     } else {
/* 56 */       Ka10 ka10 = new Ka10();
/* 57 */       CopyIgnoreProperty.copy(eimDTO, ka10);
/* 58 */       ka10.setEkz040(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ040"))));
/* 59 */       sess.save(ka10);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\ExpertInfoMainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
