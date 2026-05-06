/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.endyearschange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.EndYearChangeBS;
/*     */ import com.insigma.siis.local.business.injury.bs.EndYearsChangeDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.endyearschange.EndYearsChangeFormDTO;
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
/*     */ 
/*     */ 
/*     */ public class EndYearsChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public EndYearsChangeDTO loadBasicMessage(Long aac001) throws AppException {
/*  41 */     EndYearChangeBS endYearChangeBS = new EndYearChangeBS();
/*  42 */     EndYearsChangeDTO dto = endYearChangeBS.loadBasicMessage(aac001, null);
/*     */     
/*  44 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  45 */     companyInfoDTO.setAaz001(dto.getAaz001());
/*     */     
/*  47 */     InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  48 */     companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*     */     
/*  50 */     dto.setEab001(companyInfoDTO.getAab001());
/*  51 */     dto.setAae044(companyInfoDTO.getAab004());
/*     */     
/*  53 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EndYearsChangeDTO doCount(Long aac001, Long eac061, Long eae007) throws AppException {
/*  64 */     EndYearChangeBS endYearChangeBS = new EndYearChangeBS();
/*  65 */     EndYearsChangeDTO endyearsChangedto = endYearChangeBS.doCount(aac001, eac061, eae007);
/*     */     
/*  67 */     return endyearsChangedto;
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
/*     */   public Long save(EndYearsChangeFormDTO endYearsChangeFormDTO) throws AppException {
/*  80 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10024", "2");
/*     */     
/*  82 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Lc34");
/*     */ 
/*     */     
/*  85 */     SysCal syscal = new SysCal();
/*     */     
/*  87 */     EndYearsChangeDTO endYearsChangeDTO = new EndYearsChangeDTO();
/*  88 */     BeanUtil.propertyCopy(endYearsChangeFormDTO, endYearsChangeDTO);
/*     */     
/*  90 */     endYearsChangeDTO.setAaz308(aaz308);
/*  91 */     endYearsChangeDTO.setAaz002(aaz002);
/*  92 */     endYearsChangeDTO.setAae002(syscal.getPjym());
/*  93 */     EndYearChangeBS endYearChangeBS = new EndYearChangeBS();
/*  94 */     endYearChangeBS.setEndYearsChangeDTO(endYearsChangeDTO);
/*  95 */     endYearChangeBS.save();
/*     */     
/*  97 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/*  99 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 100 */     JSONArray jList = JSONArray.fromObject(endYearsChangeDTO.getListData());
/* 101 */     Double eac046 = new Double("0.0");
/* 102 */     for (int i = 0; i < jList.size(); i++) {
/* 103 */       JSONObject jObj = jList.getJSONObject(i);
/*     */ 
/*     */       
/* 106 */       if (jObj.getDouble("aae019") != 0.0D) {
/*     */ 
/*     */         
/* 109 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 110 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 111 */         onceBenefitItemDTO.setAaa036(jObj.getString("aaa036"));
/* 112 */         onceBenefitItemDTO.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 113 */         onceBenefitItemDTO.setAae041(endYearsChangeDTO.getEae008());
/* 114 */         onceBenefitItemDTO.setAae042(endYearsChangeDTO.getEac061());
/* 115 */         onceBenefitItemDTO.setEac062(Long.valueOf(jObj.getLong("eac062")));
/* 116 */         onceBenefitItemDTO.setEac063(Double.valueOf(jObj.getDouble("eac063")));
/* 117 */         eac046 = Double.valueOf(eac046.doubleValue() + jObj.getDouble("aae019"));
/* 118 */         onceBenefitList.add(onceBenefitItemDTO);
/*     */       } 
/* 120 */     }  OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 121 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 123 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 124 */     BeanUtil.propertyCopy(endYearsChangeDTO, onceBenefitDTO);
/* 125 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 126 */     onceBenefitDTO.setEae003("30");
/* 127 */     onceBenefitDTO.setEac046(eac046);
/* 128 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 129 */     onceBenefitEventBS.save();
/* 130 */     AuditManager.addAudit(aaz002);
/* 131 */     Long ljjfnx = endYearsChangeDTO.getLjjfnx();
/* 132 */     Long aic001 = endYearsChangeDTO.getAic001();
/* 133 */     PrintManager.addBillPrint("JX02010153", "", " aaz002 " + aaz002 + " ljjfnx " + ljjfnx + " aic001 " + aic001, true, 1);
/* 134 */     return aaz002;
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
/* 145 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\endyearschange\EndYearsChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
