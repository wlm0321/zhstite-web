/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.incumbencytoretire;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.FillChargeBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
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
/*     */ public class IncumbencyToRetireVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonStateIsRetireOrNot(Long aac001) throws AppException {
/*  64 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  65 */     return bs.checkPersonStateIsRetireOrNot(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchiveregDTO> getPersonInsureInfo(Long aac001) throws AppException {
/*  76 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  77 */     List<ArchiveregDTO> dtoLst = bs.getPersonnelInsuranceInfo(aac001);
/*  78 */     List<ArchiveregDTO> archiveregDTOLst = new ArrayList<ArchiveregDTO>();
/*  79 */     for (int i = 0; i < dtoLst.size(); i++) {
/*  80 */       ArchiveregDTO dto = dtoLst.get(i);
/*  81 */       String sql = "select a.aaz159 from ac02 a where  a.aaz159=" + Long.valueOf(dto.getAaz159()) + " and a.aac008='1' and a.eac070 in ('1','2')";
/*  82 */       List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  83 */       if (hmLst.size() <= 0)
/*     */       {
/*     */         
/*  86 */         archiveregDTOLst.add(dto); } 
/*     */     } 
/*  88 */     return archiveregDTOLst;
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
/*     */   public List<CollectArrearageDTO> getCollectArrearage(Long aac001) throws AppException {
/* 104 */     return null;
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
/*     */   public List<KeyAndValueDTO> getTerminateEab001KeyAndValue(Long aac001) throws AppException {
/* 132 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 133 */     return bs.getAae140KeyAndValue(aac001, null, "3");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchiveregDTO> getPersonnelInsuranceInfoByAaz001(Long aac001, String eab001) throws AppException {
/* 144 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 145 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 146 */     Long aaz001 = orgBs.getOrgId(eab001);
/* 147 */     return bs.getPersonnelInsuranceInfoExceptRetireByAaz001(aac001, aaz001);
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
/*     */   public List<ArchiveregDTO.ArchiveInsurePara> getPersonnelTerminateInsuranceInfoByAaz001(Long aac001, String eab001) throws AppException {
/* 159 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 160 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 161 */     Long aaz001 = orgBs.getOrgId(eab001);
/* 162 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "3", "0", null, aaz001);
/* 163 */     if (pLst.size() == 0) {
/* 164 */       throw new AppException("鑱屽伐涓嶆槸鍦ㄨ亴缂磋垂涔熶笉鏄腑鏂姸鎬?鏃犳硶鍔炵悊鍦ㄨ亴杞€€浼?");
/*     */     }
/*     */     
/* 167 */     for (int i = 0; i < pLst.size(); i++) {
/* 168 */       ArchiveregDTO.ArchiveInsurePara p = pLst.get(i);
/* 169 */       if (p.getAae140().equalsIgnoreCase("20") || 
/* 170 */         p.getAae140().equalsIgnoreCase("21") || 
/* 171 */         p.getAae140().equalsIgnoreCase("22") || 
/* 172 */         p.getAae140().equalsIgnoreCase("23")) {
/* 173 */         pLst.remove(i);
/* 174 */         i--;
/*     */       } 
/*     */     } 
/* 177 */     return pLst;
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
/*     */   public List<Ac43DTO> getChargeNeedBackDetails(Long aac001, String aae035, String eac002) throws AppException {
/* 189 */     FundBackBS backBs = new FundBackBS();
/* 190 */     SysCal syscal = new SysCal();
/* 191 */     List<Ac43DTO> ac43Lst = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     return ac43Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkRetirePersonIsJoinTownInsure(Long aac001) throws AppException {
/* 208 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 209 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "1", "22");
/* 210 */     if (pLst.size() > 0) {
/* 211 */       return "nothing";
/*     */     }
/* 213 */     pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "3", "22");
/* 214 */     if (pLst.size() > 0) {
/* 215 */       return "nothing";
/*     */     }
/*     */     
/* 218 */     return (new PersonInsureCheckBS()).checkRetirePersonIsJoinTownInsure(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRetirePersonTownInsure(Long aac001, String marker) throws AppException {
/* 228 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 229 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "1", "22");
/* 230 */     if (pLst.size() > 0) {
/*     */       return;
/*     */     }
/* 233 */     pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "3", "22");
/* 234 */     if (pLst.size() > 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     if (marker != null && marker.equalsIgnoreCase("nomarker")) {
/* 242 */       ArchivesCommonBS.setRetirePersonTownInsure(aac001, "1");
/*     */     }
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
/*     */   public String checkRetirePersonAge(Long aac001, String eab001, String aae035) throws AppException {
/* 256 */     PersonPublicBS bs = new PersonPublicBS();
/* 257 */     PersonPublicDTO dto = bs.findPersonInfo(aac001);
/* 258 */     String sex = dto.getAac004();
/* 259 */     Long birthday = dto.getAac006();
/* 260 */     Long age = Long.valueOf(DateUtil.strDateToNum(String.valueOf(aae035.substring(0, 7)) + "31").longValue() - birthday.longValue());
/* 261 */     if (sex.equalsIgnoreCase("1") && age.longValue() < 600000L) {
/* 262 */       return "1";
/*     */     }
/* 264 */     if (sex.equalsIgnoreCase("2") && eab001.equalsIgnoreCase("0072500007") && age.longValue() < 550000L) {
/* 265 */       return "2";
/*     */     }
/* 267 */     if (sex.equalsIgnoreCase("2") && !eab001.equalsIgnoreCase("0072500007") && age.longValue() < 500000L) {
/* 268 */       return "3";
/*     */     }
/* 270 */     return "success";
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
/*     */   public void checkRetirePersonMedicalCollectTime(Long aac001, String time) throws AppException {
/* 282 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 283 */     PersonnelInsuranceBS personnelInsuranceBs = new PersonnelInsuranceBS();
/* 284 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = personnelInsuranceBs.getPersonnelInsuranceInfo(aac001, "1", "1", "20");
/* 285 */     if (pLst.size() == 0) {
/* 286 */       pLst = personnelInsuranceBs.getPersonnelInsuranceInfo(aac001, "1", "3", "20");
/*     */     }
/* 288 */     if (pLst.size() > 0) {
/* 289 */       ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/*     */ 
/*     */       
/* 292 */       ArchivesCommonBS commBs = new ArchivesCommonBS();
/* 293 */       List<Object> hpLst = commBs.getMedicalCollectNotConcatenationInfo(aac001, DateUtil.strDateToNum(time.substring(0, 7)));
/* 294 */       if (hpLst.size() > 0) {
/* 295 */         Boolean flag = (Boolean)hpLst.get(0);
/* 296 */         if (flag.booleanValue()) {
/* 297 */           String msgInfo = (String)hpLst.get(1);
/* 298 */           throw new AppException("璇ヤ汉鍛樻湭杩炵画缂磋垂," + msgInfo + " 璇ヤ汉鍛樺繀椤诲厛鍋氳亴宸ヨˉ缂?);
/*     */         } 
/*     */       } 
/*     */     } 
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
/*     */   public String[] save(ArchiveregDTO archiveregDto) throws AppException {
/* 352 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 353 */     logDto.setAaa121("A20007");
/* 354 */     Long aaz002 = null;
/*     */     try {
/* 356 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 357 */     } catch (Exception e) {
/* 358 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 361 */     String[] ss = new String[3];
/* 362 */     ss[0] = aaz002.toString();
/* 363 */     int k = 1;
/* 364 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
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
/* 431 */     AuditManager.addAudit(aaz002);
/* 432 */     return ss;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 447 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 480 */     Long aac001 = null;
/* 481 */     HBSession sess = HBUtil.getHBSession();
/* 482 */     Query query = sess.createQuery("from Ac05 a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC05' and rownum=1)");
/* 483 */     query.setLong("aaz002", aaz002.longValue());
/* 484 */     List<Ac05> ac05Lst = query.list();
/* 485 */     String aab019 = null;
/* 486 */     if (ac05Lst.size() > 0) {
/* 487 */       Ac05 ac05 = ac05Lst.get(0);
/*     */ 
/*     */       
/* 490 */       Ac20 ac20 = (Ac20)sess.load(Ac20.class, ac05.getAaz157());
/* 491 */       OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 497 */       FillChargeBS.accountBalanceacCrual(aaz002);
/*     */     } 
/* 499 */     Ac05 entity = new Ac05();
/* 500 */     List<Ac05> ac05List = ArchivesCommonBS.getEventInfoByAaz002ForEveryEvent(aaz002, 0, entity, "Ac05");
/*     */ 
/*     */ 
/*     */     
/* 504 */     for (int i = 0; i < ac05List.size(); i++);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\incumbencytoretire\IncumbencyToRetireVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
