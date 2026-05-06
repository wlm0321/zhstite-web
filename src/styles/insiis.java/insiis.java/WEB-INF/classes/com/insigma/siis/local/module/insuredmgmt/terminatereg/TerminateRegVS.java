/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BackEventDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackEventBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class TerminateRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsRetireOrNot(Long aac001) throws AppException {
/*  60 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aac001=" + aac001;
/*  61 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/*  62 */     if (ac02Lst.size() > 0) {
/*  63 */       return Boolean.valueOf(false);
/*     */     }
/*  65 */     return Boolean.valueOf(true);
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
/*     */   public List<ArchiveregDTO> getPersonInsureInfo(Long aac001, String param) throws AppException {
/*  81 */     PersonPublicBS personBs = new PersonPublicBS();
/*  82 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  83 */     List<ArchiveregDTO> dtoLst = bs.getPersonnelInsuranceInfo(aac001);
/*  84 */     List<ArchiveregDTO> dtoLst2 = new ArrayList<ArchiveregDTO>();
/*  85 */     for (int i = 0; i < dtoLst.size(); i++) {
/*  86 */       ArchiveregDTO dto = dtoLst.get(i);
/*     */       try {
/*  88 */         personBs.getAaz159(aac001, dto.getAae140());
/*  89 */         dtoLst2.add(dto);
/*  90 */       } catch (Exception exception) {}
/*     */     } 
/*     */ 
/*     */     
/*  94 */     return dtoLst2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonChangeState(Long aac001) throws AppException {
/* 105 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 106 */     List<ArchiveregDTO.ArchiveInsurePara> archivePara = bs.getPersonnelInsuranceInfo(aac001, "1", "1", null);
/* 107 */     if (archivePara.size() > 0) {
/* 108 */       return "22";
/*     */     }
/* 110 */     return "21";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CollectArrearageDTO> getCollectArrearage(Long aac001) throws AppException {
/* 121 */     PersonnelCollectBS collectBs = new PersonnelCollectBS();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     return null;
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
/* 138 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 139 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 140 */     Long aaz001 = orgBs.getOrgId(eab001);
/* 141 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "3", "0", null, aaz001);
/* 142 */     if (pLst.size() == 0) {
/* 143 */       throw new AppException("鑱屽伐涓嶆槸鍦ㄨ亴缂磋垂涔熶笉鏄腑鏂姸鎬?鏃犳硶鍔炵悊浜哄憳鍑忓皯!");
/*     */     }
/* 145 */     return pLst;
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
/*     */   public List<Ac43DTO> getChargeNeedBackDetails(Long aac001, Long aaz001, String aae035, String eac002) throws AppException {
/* 157 */     FundBackBS backBs = new FundBackBS();
/* 158 */     SysCal syscal = new SysCal();
/* 159 */     List<Ac43DTO> ac43Lst = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     return ac43Lst;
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
/*     */   public List<KeyAndValueDTO> getTerminateEab001KeyAndValue(Long aac001) throws AppException {
/* 188 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 189 */     return bs.getAae140KeyAndValue(aac001, null, "3");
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
/* 200 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 201 */     PersonPublicBS personBs = new PersonPublicBS();
/* 202 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 203 */     Long aaz001 = orgBs.getOrgId(eab001);
/*     */     
/* 205 */     List<ArchiveregDTO> dtoLst2 = new ArrayList<ArchiveregDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     return dtoLst2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isInHospitalInfo(Long aac001) throws AppException {
/* 224 */     return MedicalCommonBS.isInHospitalInfo(aac001);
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
/*     */   public void save(ArchiveregDTO archiveregDto) throws AppException {
/* 240 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 241 */     logDto.setAaa121("A20007");
/* 242 */     Long aaz002 = null;
/*     */     try {
/* 244 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 245 */     } catch (Exception e) {
/* 246 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */ 
/*     */     
/* 250 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 251 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/*     */     
/* 253 */     String aae035 = archiveregDto.getAae035();
/* 254 */     for (int i = 0; i < jList.size(); i++) {
/* 255 */       JSONObject jObj = jList.getJSONObject(i);
/* 256 */       boolean checked = jObj.getBoolean("check");
/* 257 */       if (checked) {
/* 258 */         InsureDTO insureDto = new InsureDTO();
/* 259 */         insureDto.setAae140(jObj.getString("aae140"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 281 */         if (archiveregDto.isCheck()) {
/* 282 */           FundBackEventBS bs = new FundBackEventBS();
/* 283 */           FundBackBS backBs = new FundBackBS();
/* 284 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 285 */           eventDto.setAaz002(aaz002);
/* 286 */           eventDto.setAaz309("AC13");
/* 287 */           Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*     */           
/* 289 */           List<BackEventDetailsDTO> backeventdetailsDTOList = new ArrayList<BackEventDetailsDTO>();
/* 290 */           SysCal syscal = new SysCal();
/* 291 */           Long long_1 = syscal.getOpym();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 325 */     AuditManager.addAudit(aaz002);
/* 326 */     if (!archiveregDto.isCheck()) {
/* 327 */       Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 328 */       if (!sysfun.getAuflag().equals("1")) {
/* 329 */         AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 344 */     HBSession sess = HBUtil.getHBSession();
/* 345 */     Query query = sess.createQuery("from Ac05 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC05')");
/* 346 */     query.setLong("aaz002", aaz002.longValue());
/* 347 */     List<Ac05> ac05Lst = query.list();
/*     */     
/* 349 */     if (ac05Lst.size() > 0) {
/* 350 */       Ac05 ac05 = ac05Lst.get(0);
/*     */       
/* 352 */       if (ac05.getAac050().equalsIgnoreCase("22")) {
/* 353 */         Ac20 ac20 = (Ac20)sess.load(Ac20.class, ac05.getAaz157());
/* 354 */         OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 361 */     for (int i = 0; i < ac05Lst.size(); ) {
/* 362 */       Ac05 ac05 = ac05Lst.get(i);
/*     */       
/* 364 */       if (ac05.getAac050().equalsIgnoreCase("21") || ac05.getAac050().equalsIgnoreCase("23") || 
/* 365 */         ac05.getAac050().equalsIgnoreCase("24")) {
/* 366 */         FundCollectAlterBS fundAlterBs = new FundCollectAlterBS();
/* 367 */         fundAlterBs.deleteFundInfoWhenTerminate(ac05.getAaz159(), ac05.getAaz157(), ac05.getAae035());
/*     */         
/*     */         i++;
/*     */       } 
/*     */       break;
/*     */     } 
/* 373 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 412 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 413 */     } catch (Exception e) {
/* 414 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\TerminateRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
