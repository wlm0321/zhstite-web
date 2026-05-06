/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.QueryDisDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class DiseaseMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/*  40 */     DiseaseCategoryDTO dto = new DiseaseCategoryDTO();
/*  41 */     dto.setAka020(ImeMnemonicCode.getImeCOde(ekz021, 1));
/*  42 */     dto.setAka021(ImeMnemonicCode.getImeCOde(ekz021, 3));
/*  43 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     Iterator<?> iterator = sess
/*  55 */       .createQuery("select distinct a.aka035,a.eke070 from Ka08 a ").iterate();
/*  56 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  57 */     while (iterator.hasNext()) {
/*     */       
/*  59 */       Object[] tmp = (Object[])iterator.next();
/*  60 */       String aka035 = (String)tmp[0];
/*  61 */       String eke070 = (String)tmp[1];
/*  62 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  63 */       dto.setKey(aka035);
/*  64 */       dto.setValue(eke070);
/*  65 */       keyLst.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     return keyLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DiseaseDTO> query(QueryDisDTO qdDTO) throws AppException {
/*  82 */     String sql = new String();
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     if (!qdDTO.getSaka121().equals("")) {
/*  85 */       sql = String.valueOf(sql) + " and a.aka121 like '%" + qdDTO.getSaka121() + "%'";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  90 */     if (!qdDTO.getSaka020().equals("")) {
/*  91 */       sql = String.valueOf(sql) + " and a.aka020 like '%" + qdDTO.getSaka020().toUpperCase() + "%'";
/*     */     }
/*  93 */     if (!qdDTO.getSaka021().equals("")) {
/*  94 */       sql = String.valueOf(sql) + " and a.aka021 like '%" + qdDTO.getSaka021().toUpperCase() + "%'";
/*     */     }
/*  96 */     List<Ka06> queryList = sess.createQuery("from Ka06 a where 1=1" + sql).list();
/*  97 */     if (queryList.isEmpty()) {
/*  98 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/* 100 */     List<DiseaseDTO> dtolst = new ArrayList<DiseaseDTO>();
/*     */     
/* 102 */     for (int i = 0; i < queryList.size(); i++) {
/* 103 */       DiseaseDTO dDTO = new DiseaseDTO();
/* 104 */       CopyIgnoreProperty.copy(queryList.get(i), dDTO);
/* 105 */       dtolst.add(dDTO);
/*     */     } 
/* 107 */     return dtolst;
/*     */   }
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
/*     */   public DiseaseDTO findEspecialInfo(String aka035) throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     DiseaseDTO dDTO = new DiseaseDTO();
/* 122 */     Query query = sess
/* 123 */       .createQuery("from Ka08 a where a.aka035=:aka035");
/* 124 */     query.setString("aka035", aka035);
/* 125 */     List<Ka08> ka08Lst = query.list();
/* 126 */     Ka08 ka08 = ka08Lst.get(0);
/* 127 */     dDTO.setEke070(ka08.getEke070());
/* 128 */     return dDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(DiseaseDTO dDTO) throws AppException {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     if (dDTO.getAaz164() != null) {
/* 139 */       List<Ka06> ka06List = sess.createQuery("from Ka06 where aaz164=:aaz164").setLong("aaz164", dDTO.getAaz164().longValue()).list();
/* 140 */       Ka06 ka06 = ka06List.get(0);
/* 141 */       ka06.setAka120(dDTO.getAka120());
/* 142 */       ka06.setAka121(dDTO.getAka121());
/* 143 */       ka06.setAka122(dDTO.getAka122());
/* 144 */       ka06.setAae030(DateUtil.strDateToNum(dDTO.getAae030()));
/* 145 */       if (!dDTO.getAae031().equals("")) {
/* 146 */         ka06.setAae031(DateUtil.strDateToNum(dDTO.getAae031()));
/*     */       }
/* 148 */       ka06.setAka020(dDTO.getAka020());
/* 149 */       ka06.setAka021(dDTO.getAka021());
/*     */       
/* 151 */       ka06.setAka035("0");
/*     */       
/* 153 */       ka06.setAae100(dDTO.getAae100());
/* 154 */       ka06.setAae013(dDTO.getAae013());
/* 155 */       sess.update(ka06);
/*     */     } else {
/*     */       
/* 158 */       Ka06 ka06 = new Ka06();
/* 159 */       ka06.setAaz164(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ164"))));
/* 160 */       ka06.setAka120(dDTO.getAka120());
/* 161 */       ka06.setAka121(dDTO.getAka121());
/* 162 */       ka06.setAka122(dDTO.getAka122());
/* 163 */       ka06.setAae030(DateUtil.strDateToNum(dDTO.getAae030()));
/* 164 */       if (!dDTO.getAae031().equals("")) {
/* 165 */         ka06.setAae031(DateUtil.strDateToNum(dDTO.getAae031()));
/*     */       }
/* 167 */       ka06.setAka020(dDTO.getAka020());
/* 168 */       ka06.setAka021(dDTO.getAka021());
/*     */       
/* 170 */       ka06.setAka035("0");
/*     */       
/* 172 */       ka06.setAae100(dDTO.getAae100());
/* 173 */       ka06.setAae013(dDTO.getAae013());
/* 174 */       sess.save(ka06);
/*     */     } 
/* 176 */     return null;
/*     */   }
/*     */   public String validAka020(MedDTO dto) throws AppException {
/* 179 */     HBSession sess = HBUtil.getHBSession();
/* 180 */     String sql = "";
/* 181 */     if (!dto.getAaz164().equals("")) {
/* 182 */       sql = String.valueOf(sql) + " and a.aaz164<>" + dto.getAaz164();
/*     */     }
/* 184 */     List<Ka05> queryList = sess.createQuery("from Ka06 a where a.aka120='" + dto.getAka120() + "' " + sql).list();
/*     */     
/* 186 */     if (queryList.size() > 0) {
/* 187 */       return "-1";
/*     */     }
/* 189 */     return "0";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\diseasecatalogmgmt\bs\DiseaseMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
