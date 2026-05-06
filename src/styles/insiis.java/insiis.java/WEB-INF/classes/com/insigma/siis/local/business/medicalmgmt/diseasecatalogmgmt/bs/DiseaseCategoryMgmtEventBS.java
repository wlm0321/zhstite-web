/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka07;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DiseaseCategoryMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/*  33 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/*  34 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ekz021, 1));
/*  35 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ekz021, 3));
/*  36 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DiseaseCategoryDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     List<Ka07> queryList = sess.createQuery("from Ka07 ").list();
/*  49 */     if (queryList.isEmpty()) {
/*  50 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  52 */     List<DiseaseCategoryDTO> dtolst = new ArrayList<DiseaseCategoryDTO>();
/*     */     
/*  54 */     for (int i = 0; i < queryList.size(); i++) {
/*  55 */       DiseaseCategoryDTO dcDTO = new DiseaseCategoryDTO();
/*  56 */       CopyIgnoreProperty.copy(queryList.get(i), dcDTO);
/*  57 */       dtolst.add(dcDTO);
/*     */     } 
/*  59 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(DiseaseCategoryDTO dcDTO) throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     if (dcDTO.getEkz019() != null) {
/*  70 */       List<Ka07> ka07List = sess.createQuery("from Ka07 where ekz019=:ekz019").setLong("ekz019", dcDTO.getEkz019().longValue()).list();
/*  71 */       Ka07 ka07 = ka07List.get(0);
/*  72 */       List<Ka07> queryList = sess.createQuery("from Ka07 ").list();
/*  73 */       for (int i = 0; i < queryList.size(); i++) {
/*  74 */         if (dcDTO.getEkz021().equals(((Ka07)queryList.get(i)).getEkz021()) && !((Ka07)queryList.get(i)).getEkz019().equals(ka07.getEkz019())) {
/*  75 */           throw new AppException("鐥呯鍒嗙被鍚嶇О閲嶅");
/*     */         }
/*     */       } 
/*  78 */       ka07.setEkz020(dcDTO.getEkz020());
/*  79 */       ka07.setEkz021(dcDTO.getEkz021());
/*  80 */       ka07.setAae100(dcDTO.getAae100());
/*  81 */       ka07.setAae013(dcDTO.getAae013());
/*  82 */       ka07.setAka020(ImeMnemonicCode.getImeCOde(dcDTO.getEkz021(), 1));
/*  83 */       ka07.setAka021(ImeMnemonicCode.getImeCOde(dcDTO.getEkz021(), 3));
/*  84 */       sess.update(ka07);
/*     */     } else {
/*  86 */       List<Ka07> queryList = sess.createQuery("from Ka07 ").list();
/*  87 */       for (int i = 0; i < queryList.size(); i++) {
/*  88 */         if (dcDTO.getEkz021().equals(((Ka07)queryList.get(i)).getEkz021())) {
/*  89 */           throw new AppException("鐥呯鍒嗙被鍚嶇О閲嶅");
/*     */         }
/*     */       } 
/*  92 */       Ka07 ka07 = new Ka07();
/*  93 */       ka07.setEkz019(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ019"))));
/*  94 */       ka07.setAka122(HBUtil.getSequence("SQ_AKA122"));
/*  95 */       ka07.setEkz020(dcDTO.getEkz020());
/*  96 */       ka07.setEkz021(dcDTO.getEkz021());
/*  97 */       ka07.setAae100(dcDTO.getAae100());
/*  98 */       ka07.setAae013(dcDTO.getAae013());
/*  99 */       ka07.setAka020(ImeMnemonicCode.getImeCOde(dcDTO.getEkz021(), 1));
/* 100 */       ka07.setAka021(ImeMnemonicCode.getImeCOde(dcDTO.getEkz021(), 3));
/* 101 */       sess.save(ka07);
/*     */     } 
/* 103 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\diseasecatalogmgmt\bs\DiseaseCategoryMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
