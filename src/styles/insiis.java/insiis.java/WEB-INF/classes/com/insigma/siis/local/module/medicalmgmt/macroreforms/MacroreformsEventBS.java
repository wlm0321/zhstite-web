/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.macroreforms;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka27;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.macroreforms.MacroreformsDTO;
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
/*    */ 
/*    */ public class MacroreformsEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<MacroreformsDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     List<?> queryList = sess.createQuery("from Ka27 a where 1=1 ").list();
/* 35 */     if (queryList.isEmpty()) {
/* 36 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*    */     }
/* 38 */     List<MacroreformsDTO> dtolst = new ArrayList<MacroreformsDTO>();
/*    */     
/* 40 */     for (int i = 0; i < queryList.size(); i++) {
/* 41 */       MacroreformsDTO pimDTO = new MacroreformsDTO();
/* 42 */       CopyIgnoreProperty.copy(queryList.get(i), pimDTO);
/* 43 */       dtolst.add(pimDTO);
/*    */     } 
/* 45 */     return dtolst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(MacroreformsDTO pimDTO) throws AppException {
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     if (pimDTO.getAaz321() != null) {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 60 */       List<Ka27> ka27List = sess.createQuery("from Ka27 where aaz321=:aaz321").setLong("aaz321", pimDTO.getAaz321().longValue()).list();
/* 61 */       Ka27 Ka27 = ka27List.get(0);
/* 62 */       Ka27.setAae013(pimDTO.getAae013());
/* 63 */       Ka27.setEke008(pimDTO.getEke008());
/*    */       
/* 65 */       sess.update(Ka27);
/*    */     } else {
/* 67 */       List<Ka27> queryList = sess.createQuery("from Ka27 a where a.aka120= '" + pimDTO.getAka120() + "' and a.aae100 = '1' and a.ake001= '" + pimDTO.getAke001() + "'").list();
/* 68 */       if (queryList.size() > 0) {
/* 69 */         return "-1";
/*    */       }
/* 71 */       Ka27 Ka27 = new Ka27();
/* 72 */       CopyIgnoreProperty.copy(pimDTO, Ka27);
/* 73 */       Ka27.setAaz321(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ321"))));
/* 74 */       Ka27.setAae030(Long.valueOf(Long.parseLong(pimDTO.getAae014())));
/* 75 */       if (pimDTO.getAae015() != null && !pimDTO.getAae015().equals("")) {
/* 76 */         Ka27.setAae031(Long.valueOf(Long.parseLong(pimDTO.getAae015())));
/*    */       }
/* 78 */       sess.save(Ka27);
/*    */     } 
/* 80 */     return null;
/*    */   }
/*    */   public DiseaseCategoryDTO getIme(String aka110) throws AppException {
/* 83 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/* 84 */     dto.setAka020(ImeMnemonicCode.getImeCOde(aka110, 1));
/* 85 */     dto.setAka021(ImeMnemonicCode.getImeCOde(aka110, 3));
/* 86 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\macroreforms\MacroreformsEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
