/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.batchtransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrganizationInfoCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgBatchTransferDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class BatchTransferVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkTwoOrganizationInsureState(Long aaz001_from, Long aaz001_to) throws AppException {
/*  39 */     OrganizationInfoCheckBS bs = new OrganizationInfoCheckBS();
/*  40 */     return bs.checkTwoOrganizationInsureState(aaz001_from, aaz001_to);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkOrganizationIsLackOfCharge(Long aaz001) throws AppException {
/*  50 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  51 */     return bs.checkOrganizationIsLackOfCharge(aaz001);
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
/*     */   public List<PersonPublicDTO> getPersonInfoByAaz001(Long aaz001) throws AppException {
/*  74 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  75 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  76 */     List<PersonPublicDTO> personLst = bs.getPersonInfoByAaz001(aaz001);
/*  77 */     for (int i = 0; i < personLst.size(); i++) {
/*  78 */       PersonPublicDTO dto = personLst.get(i);
/*  79 */       List<ArchiveregDTO> dtoLst = bs
/*  80 */         .getPersonnelInsuranceInfoExceptAaz001(dto.getAac001(), 
/*  81 */           aaz001);
/*     */       
/*  83 */       String aae140 = "";
/*  84 */       String aae044 = "";
/*  85 */       String aae044_allOrg = "";
/*  86 */       Long aaz001_first = null;
/*  87 */       Long aaz001_other = null;
/*  88 */       if (dtoLst.size() > 0) {
/*  89 */         aaz001_first = orgBs.getInfoByAaz001(
/*  90 */             Long.valueOf(((ArchiveregDTO)dtoLst.get(0))
/*  91 */               .getAaz001())).getAaz001();
/*     */       }
/*  93 */       for (int j = 0; j < dtoLst.size(); ) {
/*  94 */         ArchiveregDTO archiveDto = dtoLst.get(j);
/*  95 */         if (archiveDto.getAaz001() == null) {
/*  96 */           throw new AppException("鍦ㄥ叾瀹冨崟浣嶅弬淇濈殑鍗曚綅鍦ㄦ暟鎹簱鎵句笉鍒帮紒");
/*     */         }
/*  98 */         if (archiveDto.getAac001() == null) {
/*  99 */           throw new AppException("浜哄憳ID涓嶅瓨鍦紒");
/*     */         }
/* 101 */         OrgInfoPublicDTO orgDto = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 127 */         aae044_allOrg = String.valueOf(aae044_allOrg) + aae044 + "(" + aae140 + ")";
/* 128 */         aae140 = "";
/*     */       } 
/*     */       
/* 131 */       dto.setAac013(aae044_allOrg);
/*     */     } 
/* 133 */     return personLst;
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
/*     */   public String save(OrgBatchTransferDTO orgBatchTransferDTO) throws AppException {
/* 170 */     Long aaz002 = null;
/*     */     try {
/* 172 */       String aaa121 = "A10050";
/* 173 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 174 */     } catch (Exception e) {
/* 175 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 178 */     Double aae180 = null;
/* 179 */     JSONArray jList = JSONArray.fromObject(orgBatchTransferDTO.getAb02Data());
/* 180 */     for (int i = 0; i < jList.size(); i++) {
/* 181 */       JSONObject jObj = jList.getJSONObject(i);
/* 182 */       boolean checked = jObj.getBoolean("check");
/* 183 */       if (checked) {
/* 184 */         if (i == 0) {
/* 185 */           aae180 = Double.valueOf(jObj.getDouble("aae180"));
/*     */         }
/* 187 */         String jsonchan = "{'aae140':" + jObj.getString("aae140") + ",'aaz289':" + jObj.getString("aaz289") + "," + 
/* 188 */           "'aab033':'" + jObj.getString("aab033") + "'}";
/* 189 */         JSONObject obj = JSONObject.fromObject(jsonchan.replaceAll("'", "\""));
/* 190 */         BatchInsureBS.excelInsureBatchAdd(obj, aaz002);
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     JSONArray ac01List = JSONArray.fromObject(orgBatchTransferDTO.getAc01Data());
/* 195 */     String aae030 = String.valueOf(DateUtil.sysDateToNum().toString().substring(0, 4)) + "-" + DateUtil.sysDateToNum().toString().substring(4, 6) + "-" + 
/* 196 */       DateUtil.sysDateToNum().toString().substring(6, 8);
/*     */     
/* 198 */     for (int j = 0; j < ac01List.size(); j++) {
/* 199 */       JSONObject jObj = ac01List.getJSONObject(j);
/* 200 */       boolean checked = jObj.getBoolean("check");
/* 201 */       if (checked) {
/* 202 */         String aac007 = String.valueOf(jObj.getString("aac007").substring(0, 4)) + "-" + jObj.getString("aac007").substring(4, 6) + "-" + jObj.getString("aac007").substring(6, 8);
/* 203 */         String jsonchan = "{'aac003':'" + jObj.getString("aac003") + "','aae135':'" + jObj.getString("aae135") + "'," + 
/* 204 */           "'aae030':'" + aae030 + "','aac007':'" + aac007 + "','aae180':" + aae180 + ",'aac001':" + jObj.getString("aac001") + ",'aac013':'9'}";
/* 205 */         JSONObject obj = JSONObject.fromObject(jsonchan.replaceAll("'", "\""));
/* 206 */         BatchInsureBS.excelPersonBatchTransfer(obj, aaz002);
/*     */       } 
/*     */     } 
/* 209 */     orgBatchTransferDTO.setAaz002(aaz002);
/* 210 */     String errorInfo = BatchInsureBS.personBatchTransfer(orgBatchTransferDTO);
/* 211 */     AuditManager.addAudit(aaz002);
/* 212 */     return errorInfo;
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
/*     */   public void audit(Long aaz002) throws AppException {
/*     */     try {
/* 231 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 232 */     } catch (Exception e) {
/* 233 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\batchtransfer\BatchTransferVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
