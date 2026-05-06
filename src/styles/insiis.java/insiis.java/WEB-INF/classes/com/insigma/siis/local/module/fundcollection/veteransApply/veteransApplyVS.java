/*     */ package WEB.com.insigma.siis.local.module.fundcollection.veteransApply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ty01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMedCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.veteransApplyBS;
/*     */ import com.insigma.siis.local.module.fundcollection.FillMedYear.FillMedDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.ThreeParameter;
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
/*     */ 
/*     */ 
/*     */ public class veteransApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  53 */     List<KeyAndValueDTO<Long, String>> list = (new veteransApplyBS()).getMedInsuranceCompany(aac001);
/*  54 */     if (list == null || list.size() < 1) {
/*  55 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  57 */     return list;
/*     */   }
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  61 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ty01 getTy01(Long aac001) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     Query query = session.createQuery("from Ty01 a where   a.aac001=:aac001 ");
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     List<Ty01> ty01Lst = query.list();
/*  71 */     Ty01 ty01 = new Ty01();
/*  72 */     if (ty01Lst != null && !ty01Lst.isEmpty()) {
/*  73 */       ty01 = ty01Lst.get(0);
/*     */     } else {
/*  75 */       throw new AppException("璇ヤ汉鍛樻湭鍦ㄩ€€褰瑰啗浜哄悕鍗曚腑锛岃鏍稿疄锛?);
/*     */     } 
/*     */     
/*  78 */     ty01.getAac030_az();
/*  79 */     ty01.getAac031_az();
/*  80 */     ty01.getAac030_fy();
/*  81 */     ty01.getAac031_fy();
/*  82 */     return ty01;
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
/*  94 */     FillMedDTO list = (new veteransApplyBS()).getMedInsuranceInfo(aac001, aaz001, aae140);
/*  95 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getCollectMonths(Long aac001) throws Exception {
/* 105 */     return (new FillmedYearApplyBS()).getCollectMonths(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, Long> getAae200AndAae030(Long aaz157) throws AppException {
/* 115 */     return (new FillmedYearApplyBS()).getAae200AndAae030(aaz157);
/*     */   }
/*     */   
/*     */   public ThreeParameter<Long, Long, String> getPaymentageLimit(Long aaz159) throws AppException {
/* 119 */     return (new PersonnelCollectBS()).getPersonPaymentMonths(aaz159, "1", "20");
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
/* 131 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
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
/* 157 */     JSONArray jList = JSONArray.fromObject(grid);
/* 158 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 159 */     dto.setAaa115(aaa115);
/* 160 */     dto.setAaa121(aaa121);
/* 161 */     dto.setEaz133(eaz133);
/* 162 */     for (int i = 0; i < jList.size(); i++) {
/* 163 */       JSONObject jObj = jList.getJSONObject(i);
/* 164 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 165 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 166 */       double aic020 = jObj.getDouble("aic020");
/* 167 */       double eaa048 = jObj.getDouble("eaa048");
/* 168 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 169 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 170 */       String aac003 = jObj.getString("aac003");
/* 171 */       String aae140 = jObj.getString("aae140");
/* 172 */       String ezd001 = jObj.getString("ezd001");
/* 173 */       String aab033 = jObj.getString("aab033");
/* 174 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 175 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/* 177 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/* 186 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 187 */     logDto.setAaa121(dto.getAaa121());
/* 188 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/* 189 */     if (list == null || list.size() < 1) {
/* 190 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 193 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 194 */       dto.setSno(this.sno);
/* 195 */     } catch (Exception e) {
/* 196 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 198 */     (new veteransApplyBS(this.sno)).save(list, dto);
/*     */     
/* 200 */     AuditManager.addAudit(this.sno);
/* 201 */     PrintManager.addBillPrint("JX01010061", "", "sno " + this.sno, true, 1);
/* 202 */     PrintManager.addBillPrint("JX01010081", "", "sno " + this.sno, true, 1);
/* 203 */     PrintManager.addBillPrint("JX01010082", "", "sno " + this.sno, true, 1);
/* 204 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 211 */     (new veteransApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS());
/* 212 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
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
/* 225 */     ArchivesCommonBS commBs = new ArchivesCommonBS();
/* 226 */     List<Object> hpLst = commBs.getMedicalCollectNotConcatenationInfo(aac001, aae003);
/* 227 */     if (hpLst.size() > 0) {
/* 228 */       Boolean flag = (Boolean)hpLst.get(0);
/* 229 */       if (flag.booleanValue())
/*     */       {
/*     */         
/* 232 */         return Boolean.valueOf(true);
/*     */       }
/*     */       
/* 235 */       return Boolean.valueOf(false);
/*     */     } 
/*     */ 
/*     */     
/* 239 */     return Boolean.valueOf(false);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\veteransApply\veteransApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
