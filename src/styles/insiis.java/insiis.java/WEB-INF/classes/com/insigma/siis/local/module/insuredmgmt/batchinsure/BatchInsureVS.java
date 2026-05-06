/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsure;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayBaseControlBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.EventInsureSaveBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.IEventInsureSave;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class BatchInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ab02> findOrgInsureInfo(Long aaz001) throws AppException {
/*  53 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonInsuState(Long aac001) throws AppException {
/*  63 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/*  64 */     bs.checkPersonInsureState(aac001);
/*  65 */     if (bs.checkPersonAndOrgInsureState(aac001, "1", "1"))
/*     */     {
/*  67 */       return "0";
/*     */     }
/*  69 */     if (bs.checkPersonAndOrgInsureState(aac001, "1", "3"))
/*     */     {
/*  71 */       return "12";
/*     */     }
/*  73 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAge(Long aac001) throws AppException {
/*  83 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/*  84 */     return bs.insureAgeCheck(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  94 */     IdCardManageBS bs = new IdCardManageBS();
/*  95 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAac001ByEac001(String eac001) throws AppException {
/* 106 */     PersonPublicBS bs = new PersonPublicBS();
/* 107 */     return bs.getAac001(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> getAae180ByPayBaseControl(String ab02Data, Double aae180) throws AppException {
/* 118 */     PayBaseControlBS bs = new PayBaseControlBS();
/* 119 */     Double aae180_final = aae180;
/* 120 */     JSONArray jList = JSONArray.fromObject(ab02Data);
/* 121 */     List<InsureDTO> insureList = EventInsureSaveBS.eventPersonnelInsureSave(jList, null, false, false, (IEventInsureSave)new Object(this, bs, aae180_final));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data) throws AppException {
/* 139 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 140 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 141 */     PersonInsureCheckBS bs = new PersonInsureCheckBS();
/* 142 */     PersonInsureCheckBS personInsureCheckBS = new PersonInsureCheckBS();
/* 143 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 144 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 145 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 146 */     for (int i = 0; i < ac01List.size(); i++) {
/* 147 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 148 */       boolean checked = jObj.getBoolean("check");
/* 149 */       if (checked) {
/* 150 */         Long aac001 = null;
/* 151 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 152 */         dto.setAac003(jObj.getString("aac003"));
/* 153 */         dto.setAae030(jObj.getString("aae030"));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 158 */         dto.setCheck(Boolean.valueOf(true));
/* 159 */         StringBuffer error = new StringBuffer();
/* 160 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 161 */         if (aae135.equalsIgnoreCase("Error")) {
/* 162 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 163 */           dto.setCheck(Boolean.valueOf(false));
/* 164 */           dto.setError(error.toString());
/* 165 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 168 */         dto.setAae135(aae135);
/*     */         
/* 170 */         String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 171 */         String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 172 */         PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 173 */         if (personPubDto == null) {
/* 174 */           Long sysdate = DateUtil.sysDateToNum();
/* 175 */           Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 176 */           if ((age.longValue() > 160000L || age.longValue() < 600000L) && sex.equals("1")) {
/* 177 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 178 */             dto.setCheck(Boolean.valueOf(false));
/* 179 */             dto.setError(error.toString());
/* 180 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 183 */           if ((age.longValue() > 160000L || age.longValue() < 500000L) && sex.equals("2")) {
/* 184 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 185 */             dto.setCheck(Boolean.valueOf(false));
/* 186 */             dto.setError(error.toString());
/* 187 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 191 */           aac001 = personPubDto.getAac001();
/* 192 */           if (bs.checkPersonInsureState(aac001)) {
/* 193 */             error.append(String.valueOf(jObj.getString("aac003")) + "渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/* 194 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 196 */           if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1")) {
/* 197 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 198 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 200 */           if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2")) {
/* 201 */             error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 202 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 204 */           if (personInsureCheckBS.checkPersonInsureState(aac001)) {
/* 205 */             error.append("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇 ");
/* 206 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/* 208 */           if (personInsureCheckBS.checkPersonAndOrgInsureState(aac001, "1", "1")) {
/*     */             
/* 210 */             error.append("宸茬粡鍜屽崟浣嶅缓绔嬭繃濮旀墭鍏崇郴,鏃犳硶鍙備繚 ");
/* 211 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*     */         } 
/* 214 */         dto.setError(error.toString());
/* 215 */         batchList.add(dto);
/* 216 */         dto.setCheckid(i);
/* 217 */         dto.setSno(sno);
/* 218 */         dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 219 */         BatchCheckBS.save(dto, Batchcheck.class);
/*     */       }  continue;
/*     */     } 
/* 222 */     batchList = BatchCheckBS.PersonBatchImportCheck(batchList, sno);
/* 223 */     return batchList;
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
/*     */   public String save(ArchiveregDTO archiveregDto) throws AppException {
/* 244 */     Long aaz002 = null;
/*     */     try {
/* 246 */       aaz002 = BusinessLogBS.initializeBusLog("A20052", "1");
/* 247 */     } catch (Exception e) {
/* 248 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 251 */     archiveregDto.setAaz002(aaz002);
/* 252 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 258 */     JSONArray ac01List = JSONArray.fromObject(archiveregDto.getAc01Data());
/* 259 */     for (int i = 0; i < ac01List.size(); i++) {
/* 260 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 261 */       boolean checked = jObj.getBoolean("check");
/* 262 */       if (checked) {
/* 263 */         BatchInsureBS.excelPersonBatchAdd(jObj, aaz002);
/*     */       }
/*     */     } 
/* 266 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/* 267 */     for (int j = 0; j < jList.size(); j++) {
/* 268 */       JSONObject jObj = jList.getJSONObject(j);
/* 269 */       boolean checked = jObj.getBoolean("check");
/* 270 */       if (checked) {
/* 271 */         BatchInsureBS.excelInsureBatchAdd(jObj, aaz002);
/*     */       }
/*     */     } 
/* 274 */     String errorInfo = BatchInsureBS.societyPersonBatchAdd(archiveregDto);
/* 275 */     AuditManager.addAudit(aaz002);
/* 276 */     return errorInfo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 287 */     (new PersonCollectionRelationEventBS()).batchInsureExtends(aaz002, "batchInsure");
/* 288 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsure\BatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
