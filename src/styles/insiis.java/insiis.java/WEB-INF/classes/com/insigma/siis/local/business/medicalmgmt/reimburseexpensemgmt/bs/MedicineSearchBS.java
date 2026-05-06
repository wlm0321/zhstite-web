/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineBrief;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ 
/*     */ public class MedicineSearchBS
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   
/*     */   public MedicineSearchCandidateDTO searchMedicine(SearchDTO searchDTO) throws AppException {
/*  46 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/*  48 */     long totalCount = 0L;
/*  49 */     StringBuffer sb = new StringBuffer();
/*  50 */     HBSession session = HBUtil.getHBSession();
/*  51 */     sb.append("select count(*) from VCataloglist a where a.id.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' " + 
/*  52 */         " and rownum<" + 2147483647);
/*  53 */     Query query = session.createQuery(sb.toString());
/*  54 */     totalCount = ((Long)query.uniqueResult()).longValue();
/*  55 */     StringBuffer sbq = new StringBuffer();
/*     */     
/*  57 */     sbq.append("select a.id.ake001,a.id.ake002,a.id.ake003 ,a.id.aka063,a.id.aka020,a.id.aka021,a.id.aka065,a.id.aka070  from VCataloglist a where a.id.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' " + 
/*  58 */         " and rownum<" + 2147483647);
/*  59 */     Query query1 = session.createQuery(sbq.toString());
/*  60 */     query1.setFirstResult(searchDTO.getStart());
/*  61 */     query1.setMaxResults(searchDTO.getLimit());
/*  62 */     List<?> YPList = query1.list();
/*  63 */     if (YPList.size() > 0) {
/*  64 */       for (int i = 0; i < YPList.size(); i++) {
/*  65 */         MedicineBrief mb = new MedicineBrief();
/*  66 */         mb.setAke001((String)((Object[])YPList.get(i))[0]);
/*  67 */         mb.setAke002((String)((Object[])YPList.get(i))[1]);
/*  68 */         mb.setAke003(CodeManager.getValueByCode("AKE003", (String)((Object[])YPList.get(i))[2]));
/*  69 */         mb.setAka063((String)((Object[])YPList.get(i))[3]);
/*  70 */         mb.setAka020((String)((Object[])YPList.get(i))[4]);
/*  71 */         mb.setAka021((String)((Object[])YPList.get(i))[5]);
/*  72 */         mb.setAka065(CodeManager.getValueByCode("AKA065", (String)((Object[])YPList.get(i))[6]));
/*  73 */         mb.setAka070(CodeManager.getValueByCode("AKA070", (String)((Object[])YPList.get(i))[7]));
/*  74 */         returnList.add(mb);
/*     */       } 
/*     */     }
/*  77 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/*  78 */     candidate.setData(returnList);
/*  79 */     candidate.setTotalCount(totalCount);
/*  80 */     return candidate;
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
/*     */ 
/*     */   
/*     */   public MedicineSearchCandidateDTO searchMedicinenew(SearchDTO searchDTO) throws AppException {
/*  95 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/*  97 */     long totalCount = 0L;
/*  98 */     StringBuffer sb = new StringBuffer();
/*  99 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 101 */     sb.append("select count(*)   from V_ka02ka03list a where  (a.ake002 like '%" + searchDTO.getSearchText() + "%' or a.ake001 like '%" + searchDTO.getSearchText() + "%'  or a.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' ) " + 
/* 102 */         " and rownum<" + 2147483647);
/*     */     
/* 104 */     SQLQuery sQLQuery1 = session.createSQLQuery(sb.toString());
/* 105 */     totalCount = Long.valueOf(sQLQuery1.uniqueResult().toString()).longValue();
/* 106 */     StringBuffer sbq = new StringBuffer();
/*     */ 
/*     */ 
/*     */     
/* 110 */     sbq.append("select a.ake001,a.ake002,a.ake003 ,a.aka063 ,a.aka020 ,a.aka021,a.aka065,a.aka070,a.eke001  from V_ka02ka03list a where   (a.ake002 like '%" + searchDTO.getSearchText() + "%' or a.ake001 like '%" + searchDTO.getSearchText() + "%'  or a.aka020 like '%" + searchDTO.getSearchText().toUpperCase() + "%' ) " + 
/* 111 */         " and rownum<" + 2147483647);
/* 112 */     SQLQuery sQLQuery2 = session.createSQLQuery(sbq.toString());
/* 113 */     sQLQuery2.setFirstResult(searchDTO.getStart());
/* 114 */     sQLQuery2.setMaxResults(searchDTO.getLimit());
/* 115 */     List<?> YPList = sQLQuery2.list();
/* 116 */     if (YPList.size() > 0) {
/* 117 */       for (int i = 0; i < YPList.size(); i++) {
/* 118 */         MedicineBrief mb = new MedicineBrief();
/* 119 */         mb.setAke001((String)((Object[])YPList.get(i))[0]);
/* 120 */         mb.setAke002((String)((Object[])YPList.get(i))[1]);
/* 121 */         mb.setKey((String)((Object[])YPList.get(i))[0]);
/* 122 */         mb.setValue((String)((Object[])YPList.get(i))[1]);
/* 123 */         mb.setAke003(CodeManager.getValueByCode("AKE003", (String)((Object[])YPList.get(i))[2]));
/* 124 */         mb.setAka063(CodeManager.getValueByCode("AKA063", (String)((Object[])YPList.get(i))[3]));
/* 125 */         mb.setAka020((String)((Object[])YPList.get(i))[4]);
/* 126 */         mb.setAka021((String)((Object[])YPList.get(i))[5]);
/* 127 */         mb.setAka065(CodeManager.getValueByCode("AKA065", (String)((Object[])YPList.get(i))[6]));
/* 128 */         mb.setAka070((String)((Object[])YPList.get(i))[7]);
/* 129 */         mb.setEke001((String)((Object[])YPList.get(i))[8]);
/* 130 */         returnList.add(mb);
/*     */       } 
/*     */     }
/* 133 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/* 134 */     candidate.setData(returnList);
/* 135 */     candidate.setTotalCount(totalCount);
/* 136 */     return candidate;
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
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/* 256 */     MedicineDetailsDTO detailsDTO = new MedicineDetailsDTO();
/* 257 */     eiDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/*     */     
/* 259 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 261 */     Query query = sess
/* 262 */       .createQuery("from Ka03 a where a.ake001='" + eiDTO.getAke001() + "'");
/*     */     
/* 264 */     List<Ka03> Ka03Lst = query.list();
/* 265 */     if (Ka03Lst.size() != 0) {
/* 266 */       Ka03 ka03 = Ka03Lst.get(0);
/* 267 */       BeanUtil.propertyCopy(ka03, detailsDTO);
/* 268 */       detailsDTO.setAka068(ka03.getAka068());
/* 269 */       detailsDTO.setAka052(ka03.getAka052());
/* 270 */       detailsDTO.setAke004(ka03.getAke004());
/* 271 */       detailsDTO.setAaz231(ka03.getAaz231());
/* 272 */       detailsDTO.setAka063(ka03.getAka063());
/* 273 */       detailsDTO.setAke003(ka03.getAke003());
/*     */     } else {
/* 275 */       Query query2 = sess.createQuery("from Ka02 a where a.ake001='" + eiDTO.getAke001() + "'");
/* 276 */       List<Ka02> Ka02Lst = query2.list();
/* 277 */       if (Ka02Lst.size() != 0) {
/* 278 */         Ka02 ka02 = Ka02Lst.get(0);
/* 279 */         BeanUtil.propertyCopy(ka02, detailsDTO);
/* 280 */         detailsDTO.setAka068(ka02.getAka068());
/* 281 */         detailsDTO.setAka074(ka02.getAka074());
/* 282 */         detailsDTO.setAka052(ka02.getAka052());
/* 283 */         detailsDTO.setAke004(ka02.getAke004());
/* 284 */         detailsDTO.setAka070(ka02.getAka070());
/* 285 */         detailsDTO.setAaz231(ka02.getAaz231());
/* 286 */         detailsDTO.setAka063(ka02.getAka063());
/*     */ 
/*     */         
/* 289 */         detailsDTO.setAke003(ka02.getAke003());
/*     */         
/* 291 */         detailsDTO.setAke001(ka02.getAke001());
/*     */       }
/* 293 */       else if (eiDTO.getAke001().length() <= 3) {
/* 294 */         String c = eiDTO.getAke001().trim();
/* 295 */         Query query5 = sess.createQuery("from Ka05 a where a.eka007='" + c + "'");
/*     */         
/* 297 */         List<Ka05> Ka05Lst = query5.list();
/* 298 */         Ka05 ka05 = Ka05Lst.get(0);
/* 299 */         BeanUtil.propertyCopy(ka05, detailsDTO);
/* 300 */         detailsDTO.setAaz231(ka05.getEka034());
/* 301 */         detailsDTO.setAka063(ka05.getAka063());
/* 302 */         detailsDTO.setAke003(ka05.getAke003());
/*     */         
/* 304 */         detailsDTO.setAke001(ka05.getEka007());
/*     */       } 
/*     */     } 
/*     */     
/* 308 */     eiDTO.setAke003(detailsDTO.getAke003());
/* 309 */     MedicineDetailsDTO dto = getInfoByTime(eiDTO);
/* 310 */     detailsDTO.setDjxe(dto.getDjxe());
/* 311 */     detailsDTO.setAka065(dto.getAka065());
/* 312 */     detailsDTO.setAka069(dto.getAka069());
/* 313 */     return detailsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineDetailsDTO getInfoByTime(ExpenseItemDTO eiDTO) throws AppException {
/* 322 */     MedicineDetailsDTO detailsDTO = new MedicineDetailsDTO();
/*     */     
/* 324 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 326 */     Query query = sess.createQuery("from Kb01 a where a.aaz107=" + eiDTO.getAaz107());
/* 327 */     List<Kb01> Kb01Lst = query.list();
/* 328 */     Kb01 kb01 = Kb01Lst.get(0);
/*     */ 
/*     */     
/*     */     try {
/* 332 */       CallableStatement proc = sess.connection().prepareCall("{? = call ORAFGETDJXE(?,?,?,?)}");
/*     */       
/* 334 */       proc.setString(2, eiDTO.getAke001());
/* 335 */       proc.setString(3, eiDTO.getAkc021());
/*     */       
/* 337 */       Date sqlDate = new Date(DateUtil.parseDate(eiDTO.getAae031()).getTime());
/* 338 */       proc.setDate(4, sqlDate);
/* 339 */       proc.setString(5, kb01.getAkb023());
/*     */       
/* 341 */       proc.registerOutParameter(1, 8);
/*     */       
/* 343 */       proc.execute();
/*     */       
/* 345 */       Double xe = Double.valueOf(proc.getDouble(1));
/* 346 */       detailsDTO.setDjxe(xe);
/* 347 */     } catch (SQLException e) {
/* 348 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 353 */       CallableStatement cs = sess.connection().prepareCall("{? = call ORAFGETZFBLCENTER(?,?,?,?,?,?,?,?,?,?,? )}");
/* 354 */       cs.setString(2, eiDTO.getAae140());
/* 355 */       cs.setString(3, eiDTO.getAkc021());
/* 356 */       cs.setString(4, eiDTO.getAka130());
/* 357 */       cs.setString(5, eiDTO.getJbbm());
/* 358 */       cs.setString(6, eiDTO.getAke003());
/* 359 */       cs.setString(7, eiDTO.getAke001());
/* 360 */       cs.setDouble(8, DateUtil.strDateToNum(eiDTO.getAae031()).longValue());
/* 361 */       cs.setLong(9, eiDTO.getAac001().longValue());
/*     */       
/* 363 */       cs.registerOutParameter(1, 8);
/* 364 */       cs.registerOutParameter(10, 8);
/* 365 */       cs.registerOutParameter(11, 12);
/* 366 */       cs.registerOutParameter(12, 12);
/*     */       
/* 368 */       cs.execute();
/*     */       
/* 370 */       Double zfbl = Double.valueOf(cs.getDouble(10));
/* 371 */       detailsDTO.setAka065(cs.getString(11));
/* 372 */       String errmsg = cs.getString(12);
/* 373 */       detailsDTO.setAka069(zfbl);
/* 374 */       Double retValue = Double.valueOf(cs.getDouble(1));
/* 375 */       if (retValue.doubleValue() < 0.0D) {
/* 376 */         throw new AppException(errmsg);
/*     */       }
/* 378 */     } catch (SQLException e) {
/* 379 */       e.printStackTrace();
/*     */     } 
/* 381 */     return detailsDTO;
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
/*     */   public MedicineDetailsDTO getMedicineByCode(String aka021) throws AppException {
/* 393 */     MedicineDetailsDTO detailsDTO = new MedicineDetailsDTO();
/*     */     
/* 395 */     return detailsDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\MedicineSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
