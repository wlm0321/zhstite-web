/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.HospLimitedItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf06;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class InstitusectionEventBS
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
/*     */   public List<HospLimitedItemDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  52 */     List<?> queryList = sess.createQuery("from Kf06 a ").list();
/*  53 */     if (queryList.isEmpty()) {
/*  54 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  56 */     List<HospLimitedItemDTO> dtolst = new ArrayList<HospLimitedItemDTO>();
/*     */     
/*  58 */     for (int i = 0; i < queryList.size(); i++) {
/*  59 */       HospLimitedItemDTO hliDTO = new HospLimitedItemDTO();
/*  60 */       CopyIgnoreProperty.copy(queryList.get(i), hliDTO);
/*  61 */       dtolst.add(hliDTO);
/*     */     } 
/*  63 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HospLimitedItemDTO> queryInfo(OrgInstitusectionDTO oiDTO) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     String sql = new String();
/*  76 */     if (!oiDTO.getSakf002().equals("")) {
/*  77 */       sql = String.valueOf(sql) + " and a.akf002 like '%" + oiDTO.getSakf002() + "%'";
/*     */     }
/*  79 */     List<?> queryList = sess.createQuery("from Kf06 a where 1=1 " + sql).list();
/*  80 */     if (queryList.isEmpty()) {
/*  81 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  83 */     List<HospLimitedItemDTO> dtolst = new ArrayList<HospLimitedItemDTO>();
/*     */     
/*  85 */     for (int i = 0; i < queryList.size(); i++) {
/*  86 */       HospLimitedItemDTO hliDTO = new HospLimitedItemDTO();
/*  87 */       CopyIgnoreProperty.copy(queryList.get(i), hliDTO);
/*  88 */       dtolst.add(hliDTO);
/*     */     } 
/*  90 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(OrgInstitusectionDTO oiDTO) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     if (!oiDTO.getAkf001().equals("")) {
/* 101 */       List<Kf06> kf06List = sess.createQuery("from Kf06 where akf001=:akf001").setString("akf001", oiDTO.getAkf001()).list();
/* 102 */       Kf06 kf06 = kf06List.get(0);
/* 103 */       kf06.setAae100(oiDTO.getAae100());
/* 104 */       kf06.setAkf002(oiDTO.getAkf002());
/* 105 */       kf06.setEkf003(oiDTO.getEkf003());
/* 106 */       kf06.setAka020(ImeMnemonicCode.getImeCOde(oiDTO.getAkf002(), 1));
/* 107 */       kf06.setAka021(ImeMnemonicCode.getImeCOde(oiDTO.getAkf002(), 3));
/*     */ 
/*     */       
/* 110 */       sess.update(kf06);
/*     */     } else {
/* 112 */       Kf06 kf06 = new Kf06();
/* 113 */       kf06.setAkf001(HBUtil.getSequence("SQ_AKF001"));
/* 114 */       kf06.setAae100(oiDTO.getAae100());
/* 115 */       kf06.setAkf002(oiDTO.getAkf002());
/* 116 */       kf06.setEkf003(oiDTO.getEkf003());
/* 117 */       kf06.setAka020(ImeMnemonicCode.getImeCOde(oiDTO.getAkf002(), 1));
/* 118 */       kf06.setAka021(ImeMnemonicCode.getImeCOde(oiDTO.getAkf002(), 3));
/* 119 */       kf06.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 120 */       kf06.setAae036(HBUtil.getSysdate());
/* 121 */       sess.save(kf06);
/*     */     } 
/* 123 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\InstitusectionEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
