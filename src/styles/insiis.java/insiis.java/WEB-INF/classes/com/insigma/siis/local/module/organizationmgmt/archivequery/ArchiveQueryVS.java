/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivequery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveQueryBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFundDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.organizationmgmt.archivequery.OrgFundInfoOfYearDTO;
/*     */ import com.insigma.siis.local.module.organizationmgmt.archivequery.StatsEmployeeInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchiveQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public FindOrgInfoRtnDTO findOrgInfo(String aab001) throws AppException {
/*  44 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  45 */     return bs.getAllOrginfo(aab001);
/*     */   }
/*     */   public String getAea001(Long aaz001) {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     List<Ab03> li_ab03 = sess.createQuery("from Ab03 where aaz312='AEA001' and aaz001=" + aaz001).list();
/*  50 */     if (li_ab03.size() > 0) {
/*  51 */       return ((Ab03)li_ab03.get(0)).getAaz313();
/*     */     }
/*  53 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ae52> getOrgAccInfo(Long aaz001) throws AppException {
/*  63 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  64 */     return bs.getOrgAccInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureAlterDTO> getAb02Info(Long aaz001, String aae140, Long aae030, Long aae031, String aab051) throws AppException {
/*  73 */     OrgInsureAlterBS bs = new OrgInsureAlterBS();
/*  74 */     return bs.getInsureInfo(aaz001, aae140, aae030, aae031, aab051);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getOrgArchiveQuery(Long aaz001) throws AppException {
/*  83 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  84 */     return bs.getOrgArchiveQuery(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData getPersonInfo(String tablename, String aae140, Long aaz001, String ezd001, String aac031, int start, int limit) throws AppException {
/*  92 */     SearchDTO searchDTO = new SearchDTO();
/*  93 */     searchDTO.setStart(start);
/*  94 */     searchDTO.setLimit(limit);
/*  95 */     PersonPublicBS bs = new PersonPublicBS();
/*  96 */     return bs.getPersonInfoByAaz001(searchDTO, tablename, aae140, aaz001, aac031, ezd001);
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
/*     */   public StatsEmployeeInfoDTO getAllPersonTotalInfo(String tablename, String aae140, Long aaz001, String ezd001, String aac031, String eac070, String aac008) throws AppException {
/* 109 */     PersonPublicBS bs = new PersonPublicBS();
/* 110 */     return bs.getAllPersonTotalInfo(tablename, aae140, aaz001, ezd001, aac031, eac070, aac008);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getRetireInfo(Long aaz001, String aae116) throws AppException {
/* 118 */     PersonPublicBS bs = new PersonPublicBS();
/* 119 */     return bs.getRetireInfo(aaz001, aae116);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getOrgChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag) throws AppException {
/* 130 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 131 */     return bs.getOrgChangeInfo(aaz002, changeFlag, archiveFlag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getInsureType(Long aaz001) throws AppException {
/* 140 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 141 */     return bs.getAae140KeyAndValue(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad10> getOrgFundInfo(Long aaz001, String aae140, String aae002beg, String aae002end, String ead136) throws AppException {
/* 148 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/* 149 */     Long aae002begin = null;
/* 150 */     Long aae002en = null;
/* 151 */     if (aae002beg != null && !aae002beg.equalsIgnoreCase("")) {
/* 152 */       aae002begin = DateUtil.strDateToNum(aae002beg);
/*     */     }
/* 154 */     if (aae002end != null && !aae002end.equalsIgnoreCase("")) {
/* 155 */       aae002en = DateUtil.strDateToNum(aae002end);
/*     */     }
/* 157 */     return bs.getOrgFundInfo(aaz001, aae140, aae002begin, aae002en, ead136);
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
/*     */   public List<OrgFundInfoOfYearDTO> getOrgFundInfoOfYear(Long aaz001, String aae140, String aae002start, String aae002finish) throws AppException {
/* 172 */     Long aae002beg = null;
/* 173 */     Long aae002end = null;
/* 174 */     if (aae002start != null && !aae002start.equalsIgnoreCase("")) {
/* 175 */       aae002beg = DateUtil.strDateToNum(aae002start);
/*     */     }
/* 177 */     if (aae002finish != null && !aae002finish.equalsIgnoreCase("")) {
/* 178 */       aae002end = DateUtil.strDateToNum(aae002finish);
/*     */     }
/* 180 */     return (new OrganizationPublicBS()).getOrgFundInfoOfYear(aaz001, aae140, aae002beg, aae002end);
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
/*     */   public List<Ab10> getOrgFundAb10Info(Long aaz001, String aae140, String aae002start, String aae002finish, String aae078) throws AppException {
/* 193 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/* 194 */     Long aae002beg = null;
/* 195 */     Long aae002end = null;
/* 196 */     if (aae002start != null && !aae002start.equalsIgnoreCase("")) {
/* 197 */       aae002beg = DateUtil.strDateToNum(aae002start);
/*     */     }
/* 199 */     if (aae002finish != null && !aae002finish.equalsIgnoreCase("")) {
/* 200 */       aae002end = DateUtil.strDateToNum(aae002finish);
/*     */     }
/* 202 */     return bs.getOrgAb10FundInfo(aaz001, aae140, aae002beg, aae002end, aae078);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgFundDTO> getOrgFundInfoByEad001(Long ead001, String aaa121) throws AppException {
/* 211 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/* 212 */     return bs.getOrgFundInfoByEad001(ead001, aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getOrgCollectInfoByEaz058(Long eaz058, Long ead001, Long eaz035) throws AppException {
/* 221 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 222 */     return bs.getOrgCollectInfoByEaz058(eaz058, ead001, eaz035);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InspectRegDTO> getInspectRegInfo(Long aaz001) throws AppException {
/* 232 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 233 */     return bs.getInspectRegInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getReadyToRetireInfo(Long aaz001) throws AppException {
/* 242 */     PersonPublicBS bs = new PersonPublicBS();
/* 243 */     return bs.getReadyToRetireInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getOrgPersonChangeInfo(Long aaz001, String flag) throws AppException {
/* 254 */     return (new OrgArchiveQueryBS()).getOrgPersonChangeInfo(aaz001, flag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getCollectAmountAlterInfo(Long aaz001) throws AppException {
/* 264 */     return (new OrgInfoPublicBS()).getCollectAmountAlterInfo(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveQueryDTO getCollectAmountAlterInfoByAaz308(Long aaz308) throws AppException {
/* 274 */     return (new OrgInfoPublicBS()).getCollectAmountAlterInfoByAaz308(aaz308);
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
/*     */   public List<InsureAlterDTO> getHangAccountInfo(Long aaz001, String aae140, Long aae030, Long aae031, String aab051) throws AppException {
/* 290 */     OrgInsureAlterBS bs = new OrgInsureAlterBS();
/* 291 */     return bs.getHangAccountInfo(aaz001, aae140, aae030, aae031, aab051);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void SendYgzw(String aaz001) throws Exception {
/* 297 */     YgDTO dto1 = new YgDTO();
/* 298 */     dto1.setAaa121("A3301");
/* 299 */     dto1.setAaz001(aaz001.toString());
/* 300 */     dto1.setFunctionid("A3301");
/* 301 */     dto1.setSyncStatus("I");
/* 302 */     dto1.setSystemid("003");
/* 303 */     dto1.setFromdata("0");
/* 304 */     dto1.setEae024("0");
/* 305 */     YgBS ygbs = new YgBS();
/* 306 */     ygbs.shenbao(dto1);
/*     */     
/*     */     try {
/* 309 */       Thread.sleep(2000L);
/* 310 */     } catch (InterruptedException e1) {
/*     */       
/* 312 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 317 */     YgDTO dto2 = new YgDTO();
/* 318 */     dto2.setAaa121("A3302");
/* 319 */     dto2.setAaz001(aaz001.toString());
/* 320 */     dto2.setFunctionid("A3302");
/* 321 */     dto2.setSyncStatus("I");
/* 322 */     dto2.setSystemid("003");
/* 323 */     dto2.setFromdata("0");
/* 324 */     dto2.setEae024("0");
/* 325 */     YgBS ygbs2 = new YgBS();
/* 326 */     ygbs2.shouli(dto2);
/*     */     
/*     */     try {
/* 329 */       Thread.sleep(2000L);
/* 330 */     } catch (InterruptedException e1) {
/*     */       
/* 332 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 337 */     YgDTO dto3 = new YgDTO();
/* 338 */     dto3.setAaa121("A3303");
/* 339 */     dto3.setAaz001(aaz001.toString());
/* 340 */     dto3.setFunctionid("A3303");
/* 341 */     dto3.setSyncStatus("I");
/* 342 */     dto3.setSystemid("003");
/* 343 */     dto3.setFromdata("0");
/* 344 */     dto3.setEae024("0");
/* 345 */     YgBS ygbs3 = new YgBS();
/*     */     try {
/* 347 */       ygbs3.banli(dto3);
/* 348 */     } catch (Exception e) {
/* 349 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 353 */       Thread.sleep(2000L);
/* 354 */     } catch (InterruptedException e1) {
/*     */       
/* 356 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 360 */     YgDTO dto4 = new YgDTO();
/* 361 */     dto4.setAaa121("A3304");
/* 362 */     dto4.setAaz001(aaz001.toString());
/* 363 */     dto4.setFunctionid("A3304");
/* 364 */     dto4.setSyncStatus("I");
/* 365 */     dto4.setSystemid("003");
/* 366 */     dto4.setFromdata("0");
/* 367 */     dto4.setEae024("0");
/* 368 */     YgBS ygbs4 = new YgBS();
/*     */     try {
/* 370 */       ygbs4.banjie(dto4);
/* 371 */     } catch (Exception e) {
/* 372 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 376 */       Thread.sleep(2000L);
/* 377 */     } catch (InterruptedException e1) {
/*     */       
/* 379 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 383 */     YgDTO dto5 = new YgDTO();
/* 384 */     dto5.setAaa121("A3305");
/* 385 */     dto5.setAaz001(aaz001.toString());
/* 386 */     dto5.setFunctionid("A3305");
/* 387 */     dto5.setSyncStatus("I");
/* 388 */     dto5.setSystemid("003");
/* 389 */     dto5.setFromdata("0");
/* 390 */     dto5.setEae024("0");
/* 391 */     YgBS ygbs5 = new YgBS();
/*     */     try {
/* 393 */       ygbs5.songda(dto5);
/* 394 */     } catch (Exception e) {
/* 395 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivequery\ArchiveQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
