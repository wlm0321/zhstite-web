/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackEventBS;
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
/*     */ 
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
/*     */   public boolean checkOrgInsureState(String eab001) throws AppException {
/*  50 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  51 */     Long aaz001 = bs.getOrgId(eab001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  65 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonPublicDTO> getPersonInfoByAaz001(String eab001) throws AppException {
/*  76 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  77 */     Long aaz001 = bs.getOrgId(eab001);
/*  78 */     PersonnelInsuranceBS personBs = new PersonnelInsuranceBS();
/*  79 */     return personBs.getPersonInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001) throws AppException {
/*  89 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  90 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*     */     
/*  92 */     PersonnelInsuranceBS personnelBs = new PersonnelInsuranceBS();
/*  93 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  94 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  95 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  96 */     for (int i = 0; i < ac01List.size(); i++) {
/*  97 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  98 */       boolean checked = jObj.getBoolean("check");
/*  99 */       if (checked) {
/* 100 */         Long aac001 = null;
/* 101 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 102 */         dto.setAac003(jObj.getString("aac003"));
/* 103 */         dto.setAae135(jObj.getString("aae135"));
/* 104 */         dto.setCheck(Boolean.valueOf(true));
/* 105 */         StringBuffer error = new StringBuffer();
/* 106 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 107 */         if (aae135.equalsIgnoreCase("Error")) {
/* 108 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 109 */           dto.setCheck(Boolean.valueOf(false));
/* 110 */           dto.setError(error.toString());
/* 111 */           batchList.add(dto);
/* 112 */           dto.setCheckid(i);
/* 113 */           dto.setSno(sno);
/* 114 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 115 */           BatchCheckBS.save(dto, Batchcheck.class);
/*     */         } else {
/*     */           
/* 118 */           dto.setAae135(aae135);
/*     */           
/* 120 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 121 */           if (personPubDto == null)
/* 122 */           { dto.setCheck(Boolean.valueOf(false));
/* 123 */             dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 124 */             batchList.add(dto);
/* 125 */             dto.setCheckid(i);
/* 126 */             dto.setSno(sno);
/* 127 */             dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 128 */             BatchCheckBS.save(dto, Batchcheck.class); }
/*     */           else
/*     */           
/* 131 */           { aac001 = personPubDto.getAac001();
/*     */ 
/*     */             
/* 134 */             List<ArchiveregDTO> insureList = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 163 */             dto.setError(error.toString());
/* 164 */             batchList.add(dto);
/* 165 */             dto.setCheckid(i);
/* 166 */             dto.setSno(sno);
/* 167 */             dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 168 */             BatchCheckBS.save(dto, Batchcheck.class); } 
/*     */         } 
/*     */       } 
/* 171 */     }  batchList = BatchCheckBS.PersonBatchImportCheck(batchList, sno);
/* 172 */     return batchList;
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
/*     */   public void save(ArchiveregDTO archiveregDto) throws AppException {
/* 189 */     Long aaz002 = null;
/*     */     try {
/* 191 */       aaz002 = BusinessLogBS.initializeBusLog("A20053", "1");
/* 192 */     } catch (Exception e) {
/* 193 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 196 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 197 */     PersonnelInsuranceBS personnelBs = new PersonnelInsuranceBS();
/* 198 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*     */     
/* 200 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAc01Data());
/* 201 */     String aae160 = archiveregDto.getAae160();
/*     */     
/* 203 */     for (int i = 0; i < jList.size(); i++) {
/* 204 */       JSONObject jObj = jList.getJSONObject(i);
/* 205 */       boolean checked = jObj.getBoolean("check");
/* 206 */       if (checked) {
/* 207 */         Long aac001 = null;
/* 208 */         if (jObj.containsKey("aac001")) {
/* 209 */           aac001 = Long.valueOf(jObj.getString("aac001"));
/*     */         }
/* 211 */         if (aac001 == null) {
/* 212 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(jObj.getString("aae135"));
/* 213 */           if (personPubDto != null)
/*     */           {
/*     */             
/* 216 */             aac001 = personPubDto.getAac001();
/*     */           }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 298 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 299 */     FundBackEventBS fundBackBs = new FundBackEventBS();
/* 300 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, alterBs, fundBackBs));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 333 */       (new PersonInsuAlterEventBS()).batchInsureTerminateExtends(aaz002, "batchterminate");
/* 334 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 335 */     } catch (Exception e) {
/* 336 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchterminate\BatchTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
