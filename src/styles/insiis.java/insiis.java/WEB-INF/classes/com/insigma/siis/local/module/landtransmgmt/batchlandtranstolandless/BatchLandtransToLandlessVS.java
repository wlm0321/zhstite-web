/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.batchlandtranstolandless;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransCountDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToLandlessBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BatchLandtransToLandlessDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessBS;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToLandlessSaveDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralPublicBS;
/*     */ import com.insigma.siis.local.module.landtransmgmt.batchlandtranstolandless.BatchLandtransToLandlessFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BatchLandtransToLandlessVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CompanyInfoDTO corpInfoSearch(String eab001) throws AppException {
/*  44 */     return RuralPublicBS.corpInfoSearch(eab001);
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
/*     */   public List<BatchLandtransToLandlessDTO> loadBasicMessage(Long aaz001) throws AppException {
/*  57 */     return (new BatchLandtransToLandlessBS()).loadBasicMessage(aaz001);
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
/*     */   public BatchLandtransCountDTO calculateBenefit(String info, Long eac061, Long aaz289) throws AppException {
/*  70 */     List<BatchLandtransToLandlessDTO> list = new ArrayList<BatchLandtransToLandlessDTO>();
/*  71 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  73 */     for (int i = 0; i < jList.size(); i++) {
/*  74 */       JSONObject jObj = jList.getJSONObject(i);
/*  75 */       BatchLandtransToLandlessDTO dto = new BatchLandtransToLandlessDTO();
/*  76 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  77 */       dto.setEac001(jObj.getString("eac001"));
/*  78 */       dto.setAac003(jObj.getString("aac003"));
/*  79 */       dto.setAae135(jObj.getString("aae135"));
/*  80 */       dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  81 */       dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  82 */       dto.setEac070(jObj.getString("eac070"));
/*  83 */       dto.setEac061(eac061);
/*  84 */       dto.setAaz289(aaz289);
/*  85 */       list.add(dto);
/*     */     } 
/*     */     
/*  88 */     return (new BatchLandtransToLandlessBS()).calculateBenefit(list);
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
/*     */   public Long save(BatchLandtransToLandlessFormDTO batchLandtransToLandlessFormDTO) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("T40008", "2");
/*     */ 
/*     */     
/* 105 */     SysCal syscal = new SysCal();
/*     */     
/* 107 */     LandtransToLandlessBS landtransToLandlessBS = new LandtransToLandlessBS();
/*     */ 
/*     */     
/* 110 */     JSONArray jList = JSONArray.fromObject(batchLandtransToLandlessFormDTO.getListData());
/* 111 */     for (int i = 0; i < jList.size(); i++) {
/* 112 */       JSONObject jObj = jList.getJSONObject(i);
/* 113 */       LandtransToLandlessSaveDTO dto = new LandtransToLandlessSaveDTO();
/*     */       
/* 115 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD9");
/* 116 */       BeanUtil.propertyCopy(batchLandtransToLandlessFormDTO, dto);
/* 117 */       dto.setAaz002(aaz002);
/* 118 */       dto.setAaz308(aaz308);
/* 119 */       dto.setAae002(syscal.getPjym());
/* 120 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 121 */       dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*     */       
/* 123 */       dto.setAaz001(batchLandtransToLandlessFormDTO.getAaz001s());
/* 124 */       dto.setEac070(jObj.getString("eac070"));
/* 125 */       dto.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 126 */       dto.setAae239(Double.valueOf(jObj.getDouble("aae239")));
/* 127 */       dto.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/* 128 */       dto.setEac059("7005");
/* 129 */       dto.setEac060(batchLandtransToLandlessFormDTO.getEac060());
/* 130 */       dto.setEac061(batchLandtransToLandlessFormDTO.getEac061());
/* 131 */       dto.setAae013(batchLandtransToLandlessFormDTO.getAae013());
/* 132 */       dto.setEzz003(Double.valueOf(jObj.getDouble("ezz003")));
/*     */       
/* 134 */       landtransToLandlessBS.setLandtransToLandlessSaveDTO(dto);
/* 135 */       landtransToLandlessBS.save();
/*     */       
/* 137 */       if (dto.getEzz003().doubleValue() > 0.0D) {
/*     */ 
/*     */         
/* 140 */         long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */         
/* 142 */         List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */         
/* 144 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 145 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 146 */         onceBenefitItemDTO.setAaa036("150004");
/* 147 */         BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 148 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 149 */         onceBenefitItemDTO.setAae019(dto.getEzz003());
/* 150 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 151 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 152 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 153 */         onceBenefitItemDTO.setEac063(dto.getEzz003());
/* 154 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */         
/* 156 */         OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 157 */         onceBenefitEventBS.setItems(onceBenefitList);
/*     */         
/* 159 */         OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 160 */         BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 161 */         onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 162 */         onceBenefitDTO.setEae003("15");
/* 163 */         onceBenefitDTO.setEac046(dto.getEzz003());
/* 164 */         onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 165 */         onceBenefitEventBS.save();
/*     */       } 
/*     */     } 
/*     */     
/* 169 */     AuditManager.addAudit(aaz002);
/* 170 */     if (batchLandtransToLandlessFormDTO.getNum().longValue() > 0L) {
/* 171 */       PrintManager.addBillPrint("YW02010023", "", "YWRZID " + aaz002, true, 1);
/* 172 */       PrintManager.addBillPrint("YW02010024", "", "YWRZID " + aaz002, true, 2);
/*     */     } 
/*     */     
/* 175 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 187 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\batchlandtranstolandless\BatchLandtransToLandlessVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
