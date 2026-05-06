/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.entity.Ka09;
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
/*    */ 
/*    */ public class EspecialCategoryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public EspecialCategoryDTO getInfo(EspecialCategoryDTO eDTO) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     List<Ka09> ka09List = sess.createQuery("from Ka09 where 1=1 ").list();
/* 26 */     if (ka09List.isEmpty()) {
/* 27 */       throw new AppException("娌℃湁鐩稿簲璁板綍");
/*    */     }
/* 29 */     EspecialCategoryDTO ecDTO = new EspecialCategoryDTO();
/* 30 */     ecDTO.setKa09List(ka09List);
/* 31 */     return ecDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EspecialCategoryDTO ecDTO) throws AppException {
/* 39 */     HBSession sess = HBUtil.getHBSession();
/* 40 */     if (ecDTO.getEkz037() != null) {
/* 41 */       Ka09 ka09 = sess.createQuery("from Ka09 a where a.ekz037=:ekz037").setLong("ekz037", ecDTO.getEkz037().longValue()).list().get(0);
/* 42 */       ka09.setAae013(ecDTO.getAae013());
/* 43 */       ka09.setAae100(ecDTO.getAae100());
/* 44 */       ka09.setAka020(ecDTO.getAka020());
/* 45 */       ka09.setAka021(ecDTO.getAka021());
/* 46 */       ka09.setEkz038(ecDTO.getEkz038());
/* 47 */       ka09.setEkz039(ecDTO.getEkz039());
/* 48 */       sess.update(ka09);
/*    */     } else {
/* 50 */       Ka09 ka09 = new Ka09();
/* 51 */       CopyIgnoreProperty.copy(ecDTO, ka09);
/* 52 */       ka09.setEkz037(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ037"))));
/* 53 */       sess.save(ka09);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\EspecialCategoryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
