/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.minorailments;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.MinorAilmentsBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MinorAilmentsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.MinorAilmentsSaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.minorailments.MinorAilmentsFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class MinorAilmentsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<MinorAilmentsDTO> searchPersonInfo(String aaa111, String param1, String aaa036) throws AppException {
/*  36 */     return (new MinorAilmentsBS()).searchPersonInfo(aaa111, param1, aaa036);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MinorAilmentsFormDTO formDTO) throws AppException {
/*  42 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10035", "2");
/*  43 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC15");
/*     */ 
/*     */     
/*  46 */     SysCal syscal = new SysCal();
/*  47 */     JSONArray jList = JSONArray.fromObject(formDTO.getListData());
/*  48 */     List<MinorAilmentsSaveDTO> list_dto = new ArrayList<MinorAilmentsSaveDTO>();
/*  49 */     for (int i = 0; i < jList.size(); i++) {
/*  50 */       JSONObject jObj = jList.getJSONObject(i);
/*  51 */       MinorAilmentsSaveDTO savedto = new MinorAilmentsSaveDTO();
/*  52 */       savedto.setAac001(Long.valueOf(jObj.getString("aac001")));
/*  53 */       savedto.setAaz308(Long.valueOf(jObj.getString("aaz308")));
/*  54 */       savedto.setEae003(jObj.getString("eae003"));
/*  55 */       savedto.setAaa036(jObj.getString("aaa036"));
/*  56 */       savedto.setAaa037(jObj.getString("aaa037"));
/*  57 */       savedto.setEac046(Double.valueOf(jObj.getString("eac046")));
/*     */       
/*  59 */       MinorAilmentsBS minorAilmentsBS = new MinorAilmentsBS();
/*  60 */       MinorAilmentsDTO dto1 = new MinorAilmentsDTO();
/*  61 */       if (formDTO.getParams() != null && formDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/*  62 */         dto1 = minorAilmentsBS.findac602(savedto.getAac001());
/*     */       } else {
/*  64 */         dto1 = minorAilmentsBS.findac60(savedto.getAac001());
/*     */       } 
/*     */       
/*  67 */       CopyIgnoreProperty.copy(dto1, savedto);
/*  68 */       savedto.setAaz308old(aaz308);
/*  69 */       list_dto.add(savedto);
/*     */     } 
/*     */ 
/*     */     
/*  73 */     MinorAilmentsBS bs = new MinorAilmentsBS();
/*  74 */     bs.setList_dto(list_dto);
/*  75 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     for (int j = 0; j < list_dto.size(); j++) {
/*  81 */       MinorAilmentsSaveDTO dto = list_dto.get(j);
/*     */ 
/*     */       
/*  84 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  85 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/*  87 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  88 */       CopyIgnoreProperty.copy(dto, onceBenefitDTO);
/*  89 */       CopyIgnoreProperty.copy(dto, onceBenefitDTO);
/*  90 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  91 */       onceBenefitDTO.setEae003(dto.getEae003());
/*  92 */       onceBenefitDTO.setAae002(syscal.getPjym());
/*  93 */       onceBenefitDTO.setAaz002(aaz002);
/*  94 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */       
/*  97 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  98 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  99 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 100 */       onceBenefitItemDTO.setAaa036(dto.getAaa036());
/* 101 */       onceBenefitItemDTO.setAae019(dto.getEac046());
/* 102 */       onceBenefitItemDTO.setAaa037(dto.getAaa037());
/* 103 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 104 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 105 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 106 */       onceBenefitItemDTO.setEac063(dto.getEac046());
/* 107 */       onceBenefitList.add(onceBenefitItemDTO);
/* 108 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 111 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 151 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\minorailments\MinorAilmentsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
