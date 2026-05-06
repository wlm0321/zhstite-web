/*     */ package WEB.com.insigma.siis.local.module.fundcollection.disposablePayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectionDisposableBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectionDisposableFundBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DisposablePaymentBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffPay;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class disposablePaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  47 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getPersonnelInsuranceCompany(aac001);
/*  48 */     return list;
/*     */   }
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  52 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/*  63 */     return (new ArchivesPublicBS()).getInsuranceInfo(aac001, aaz001, "1");
/*     */   }
/*     */   
/*     */   public String getEndTime(Long aac006, Long add_months) throws AppException {
/*  67 */     return DateUtil.dateToString(DateUtil.addMonths(DateUtil.compactStringToDate(aac006.toString()), add_months.intValue()), "yyyyMM");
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
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/*  79 */     JSONArray jList = JSONArray.fromObject(grid);
/*  80 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/*  81 */     dto.setAaa115(aaa115);
/*  82 */     dto.setAaa121(aaa121);
/*  83 */     dto.setEaz133(eaz133);
/*  84 */     for (int i = 0; i < jList.size(); i++) {
/*  85 */       JSONObject jObj = jList.getJSONObject(i);
/*  86 */       boolean checked = jObj.getBoolean("check");
/*  87 */       if (checked) {
/*  88 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/*  89 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/*  90 */         double aic020 = jObj.getDouble("aic020");
/*  91 */         double eaa048 = jObj.getDouble("eaa048");
/*  92 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  93 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/*  94 */         String aac003 = jObj.getString("aac003");
/*  95 */         String aae140 = jObj.getString("aae140");
/*  96 */         String ezd001 = jObj.getString("ezd001");
/*  97 */         String aab033 = jObj.getString("aab033");
/*  98 */         dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 101 */     if ("A20064".equalsIgnoreCase(aaa121) || "A20062".equalsIgnoreCase(aaa121) || "A20054".equalsIgnoreCase(aaa121) || "A20044".equalsIgnoreCase(aaa121)) {
/* 102 */       return (new StaffPay()).calculate(dto, (SubsequentCollectionCalculateIntFace)new CollectionDisposableBS(), false);
/*     */     }
/* 104 */     return (new StaffPay()).calculate(dto, (SubsequentCollectionCalculateIntFace)new CollectionDisposableFundBS(), false);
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
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/*     */     List<Ac45DTO> list;
/* 117 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 118 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/* 120 */     if ("A20064".equalsIgnoreCase(dto.getAaa121()) || "A20062".equalsIgnoreCase(dto.getAaa121()) || "A20054".equalsIgnoreCase(dto.getAaa121()) || "A20044".equalsIgnoreCase(dto.getAaa121())) {
/* 121 */       list = (new StaffPay()).calculate(dto, (SubsequentCollectionCalculateIntFace)new CollectionDisposableBS(), false);
/*     */     } else {
/* 123 */       list = (new StaffPay()).calculate(dto, (SubsequentCollectionCalculateIntFace)new CollectionDisposableFundBS(), false);
/* 124 */     }  if (list == null || list.size() < 1) {
/* 125 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 128 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 129 */       dto.setSno(this.sno);
/* 130 */     } catch (Exception e) {
/* 131 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 133 */     (new DisposablePaymentBS(this.sno)).save(list);
/* 134 */     AuditManager.addAudit(this.sno);
/* 135 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 140 */     HBSession session = HBUtil.getHBSession();
/* 141 */     Ae02 ae02 = (Ae02)session.get(Ae02.class, businessID);
/* 142 */     if ("A20064".equalsIgnoreCase(ae02.getAaa121()) || "A20062".equalsIgnoreCase(ae02.getAaa121()) || "A20054".equalsIgnoreCase(ae02.getAaa121()) || "A20044".equalsIgnoreCase(ae02.getAaa121())) {
/* 143 */       (new DisposablePaymentBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new CollectionDisposableBS());
/*     */     } else {
/* 145 */       (new DisposablePaymentBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new CollectionDisposableFundBS());
/* 146 */     }  BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\disposablePayment\disposablePaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
