/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.PaymentItemMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*    */ import java.util.ArrayList;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PaymentItemMgmtEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<PaymentItemMgmtDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     List<?> queryList = sess.createQuery("from Ka05 a where 1=1 ").list();
/* 34 */     if (queryList.isEmpty()) {
/* 35 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*    */     }
/* 37 */     List<PaymentItemMgmtDTO> dtolst = new ArrayList<PaymentItemMgmtDTO>();
/*    */     
/* 39 */     for (int i = 0; i < queryList.size(); i++) {
/* 40 */       PaymentItemMgmtDTO pimDTO = new PaymentItemMgmtDTO();
/* 41 */       CopyIgnoreProperty.copy(queryList.get(i), pimDTO);
/* 42 */       dtolst.add(pimDTO);
/*    */     } 
/* 44 */     return dtolst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(PaymentItemMgmtDTO pimDTO) throws AppException {
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     if (pimDTO.getEka034() != null) {
/* 55 */       List<Ka05> queryList = sess.createQuery("from Ka05 a where a.aka110='" + pimDTO.getAka110() + "' and a.eka034<>" + pimDTO.getEka034() + " and a.aka063='" + pimDTO.getAka063() + "' ").list();
/* 56 */       if (queryList.size() > 0) {
/* 57 */         return "-1";
/*    */       }
/* 59 */       List<Ka05> ka05List = sess.createQuery("from Ka05 where eka034=:eka034").setLong("eka034", pimDTO.getEka034().longValue()).list();
/* 60 */       Ka05 ka05 = ka05List.get(0);
/* 61 */       CopyIgnoreProperty.copy(pimDTO, ka05);
/*    */       
/* 63 */       sess.update(ka05);
/*    */     } else {
/* 65 */       List<Ka05> queryList = sess.createQuery("from Ka05 a where a.aka110='" + pimDTO.getAka110() + "' and a.aka063='" + pimDTO.getAka063() + "' ").list();
/* 66 */       if (queryList.size() > 0) {
/* 67 */         return "-1";
/*    */       }
/* 69 */       Ka05 ka05 = new Ka05();
/* 70 */       CopyIgnoreProperty.copy(pimDTO, ka05);
/* 71 */       ka05.setEka007(HBUtil.getSequence("SQ_Eka007"));
/* 72 */       ka05.setEka034(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Eka034"))));
/* 73 */       sess.save(ka05);
/*    */     } 
/* 75 */     return null;
/*    */   }
/*    */   public DiseaseCategoryDTO getIme(String aka110) throws AppException {
/* 78 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/* 79 */     dto.setAka020(ImeMnemonicCode.getImeCOde(aka110, 1));
/* 80 */     dto.setAka021(ImeMnemonicCode.getImeCOde(aka110, 3));
/* 81 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\PaymentItemMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
