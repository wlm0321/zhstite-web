/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.batchterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BatchTerminateDTO> checkBatchTerminate(String ab01Data) throws AppException {
/*  39 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  40 */     OrgTerminateRegEventBS eventBs = new OrgTerminateRegEventBS();
/*  41 */     JSONArray ab01List = JSONArray.fromObject(ab01Data);
/*  42 */     List<BatchTerminateDTO> dtoLst = new ArrayList<BatchTerminateDTO>();
/*  43 */     BatchTerminateDTO dto = null;
/*  44 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  45 */     for (int i = 0; i < ab01List.size(); i++) {
/*  46 */       JSONObject jObj = ab01List.getJSONObject(i);
/*  47 */       boolean checked = jObj.getBoolean("check");
/*  48 */       if (checked) {
/*  49 */         dto = new BatchTerminateDTO();
/*  50 */         String error = "";
/*  51 */         Boolean check = Boolean.valueOf(true);
/*  52 */         String aab030 = jObj.getString("aab030");
/*  53 */         if (bs.checkTaxid(aab030)) {
/*  54 */           check = Boolean.valueOf(false);
/*  55 */           error = String.valueOf(error) + " 璇ョ◣鍙蜂笉瀛樺湪";
/*     */         } 
/*  57 */         if (aab030.length() > 15) {
/*  58 */           check = Boolean.valueOf(false);
/*  59 */           error = String.valueOf(error) + " 璇ョ◣鍙烽暱搴﹀ぇ浜?5浣?;
/*     */         } 
/*  61 */         OrgInfoPublicDTO orgDto = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  67 */         dto.setAab030(aab030);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  78 */         dto.setCheck(check);
/*  79 */         dto.setError(error);
/*  80 */         dtoLst.add(dto);
/*  81 */         dto.setCheckid(i);
/*  82 */         dto.setSno(sno);
/*  83 */         dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/*  84 */         BatchCheckBS.save(dto, Batchcheck.class);
/*     */       } 
/*     */     } 
/*  87 */     dtoLst = BatchCheckBS.OrgBatchImportCheck(dtoLst, sno);
/*  88 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchTerminateDTO> getCanNotTerminateOrgInfo(String ab01Data) throws AppException {
/*  99 */     JSONArray ab01List = JSONArray.fromObject(ab01Data);
/* 100 */     List<BatchTerminateDTO> dtoLst = new ArrayList<BatchTerminateDTO>();
/* 101 */     BatchTerminateDTO dto = null;
/* 102 */     for (int i = 0; i < ab01List.size(); i++) {
/* 103 */       JSONObject jObj = ab01List.getJSONObject(i);
/* 104 */       boolean checked = jObj.getBoolean("check");
/* 105 */       if (!checked) {
/* 106 */         dto = new BatchTerminateDTO();
/* 107 */         String aab030 = jObj.getString("aab030");
/* 108 */         String errorInfo = jObj.getString("error");
/* 109 */         dto.setAab030(aab030);
/* 110 */         dto.setError(errorInfo);
/* 111 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/* 114 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BatchTerminateDTO batchTerminateDto) throws AppException {
/* 121 */     Long aaz002 = null;
/*     */     try {
/* 123 */       aaz002 = BusinessLogBS.initializeBusLog("A10023", "1");
/*     */     }
/* 125 */     catch (Exception e) {
/* 126 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 128 */     PersonnelInsuranceBS personBs = new PersonnelInsuranceBS();
/* 129 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 130 */     JSONArray ab01List = JSONArray.fromObject(batchTerminateDto.getAb01Data());
/*     */     
/* 132 */     for (int i = 0; i < ab01List.size(); i++) {
/* 133 */       JSONObject jObj = ab01List.getJSONObject(i);
/* 134 */       boolean checked = jObj.getBoolean("check");
/* 135 */       if (checked) {
/* 136 */         OrgTerminateRegDTO dto = new OrgTerminateRegDTO();
/* 137 */         dto.setAaz002(aaz002);
/* 138 */         dto.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 139 */         dto.setAae035(batchTerminateDto.getAae035());
/* 140 */         dto.setEab016(batchTerminateDto.getEab016());
/* 141 */         OrgTerminateRegEventBS bs = new OrgTerminateRegEventBS();
/* 142 */         bs.setOrgInfoDTO(dto);
/* 143 */         bs.save();
/*     */ 
/*     */         
/* 146 */         List<PersonPublicDTO> personDtoLst = personBs.getAac001ByAaz001(dto.getAaz001());
/* 147 */         for (int j = 0; j < personDtoLst.size(); j++) {
/* 148 */           PersonPublicDTO personPublicDTO = personDtoLst.get(j);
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
/* 174 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 184 */     OrgTerminateRegEventBS orgTerminateBs = new OrgTerminateRegEventBS();
/* 185 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 186 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, orgTerminateBs, alterBs));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 218 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 219 */     } catch (Exception e) {
/* 220 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\batchterminate\BatchTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
