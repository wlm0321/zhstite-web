/*     */ package WEB.com.insigma.siis.local.module.fundcollection.FillMedYear2020;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMedCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.FillMedYear.FillMedDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.ThreeParameter;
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
/*     */ public class FillmedYearApply2020VS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  47 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getMedInsuranceCompany(aac001);
/*  48 */     if (list == null || list.size() < 1) {
/*  49 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  51 */     return list;
/*     */   }
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  55 */     return (new StaffFill()).getEab014(aaz001);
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
/*     */   public FillMedDTO getInsur(Long aac001, Long aaz001, String aae140) throws AppException {
/*  67 */     FillMedDTO list = (new ArchivesPublicBS()).getMedInsuranceInfo(aac001, aaz001, aae140);
/*  68 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getCollectMonths(Long aac001) throws Exception {
/*  78 */     return (new FillmedYearApplyBS()).getCollectMonths(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, Long> getAae200AndAae030(Long aaz157) throws AppException {
/*  88 */     return (new FillmedYearApplyBS()).getAae200AndAae030(aaz157);
/*     */   }
/*     */   
/*     */   public ThreeParameter<Long, Long, String> getPaymentageLimit(Long aaz159) throws AppException {
/*  92 */     return (new PersonnelCollectBS()).getPersonPaymentMonths(aaz159, "1", "20");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public String getAab454(Long aaz001) throws AppException {
/* 104 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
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
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/* 130 */     JSONArray jList = JSONArray.fromObject(grid);
/* 131 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 132 */     dto.setAaa115(aaa115);
/* 133 */     dto.setAaa121(aaa121);
/* 134 */     dto.setEaz133(eaz133);
/* 135 */     for (int i = 0; i < jList.size(); i++) {
/* 136 */       JSONObject jObj = jList.getJSONObject(i);
/* 137 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 138 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 139 */       double aic020 = jObj.getDouble("aic020");
/* 140 */       double eaa048 = jObj.getDouble("eaa048");
/* 141 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 142 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 143 */       String aac003 = jObj.getString("aac003");
/* 144 */       String aae140 = jObj.getString("aae140");
/* 145 */       String ezd001 = jObj.getString("ezd001");
/* 146 */       String aab033 = jObj.getString("aab033");
/* 147 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 148 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/* 150 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/* 159 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 160 */     logDto.setAaa121(dto.getAaa121());
/* 161 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/* 162 */     if (list == null || list.size() < 1) {
/* 163 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 166 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 167 */       dto.setSno(this.sno);
/* 168 */     } catch (Exception e) {
/* 169 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 171 */     (new FillmedYearApplyBS(this.sno)).save(list);
/* 172 */     AuditManager.addAudit(this.sno);
/* 173 */     PrintManager.addBillPrint("JX01010061", "", "sno " + this.sno, true, 1);
/* 174 */     PrintManager.addBillPrint("JX01010081", "", "sno " + this.sno, true, 1);
/* 175 */     PrintManager.addBillPrint("JX01010082", "", "sno " + this.sno, true, 1);
/* 176 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 183 */     (new FillmedYearApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS());
/* 184 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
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
/*     */   public Boolean checkContinue(Long aac001, Long aae003) throws AppException {
/* 197 */     ArchivesCommonBS commBs = new ArchivesCommonBS();
/* 198 */     List<Object> hpLst = commBs.getMedicalCollectNotConcatenationInfo(aac001, aae003);
/* 199 */     if (hpLst.size() > 0) {
/* 200 */       Boolean flag = (Boolean)hpLst.get(0);
/* 201 */       if (flag.booleanValue())
/*     */       {
/*     */         
/* 204 */         return Boolean.valueOf(true);
/*     */       }
/*     */       
/* 207 */       return Boolean.valueOf(false);
/*     */     } 
/*     */ 
/*     */     
/* 211 */     return Boolean.valueOf(false);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\FillMedYear2020\FillmedYearApply2020VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
