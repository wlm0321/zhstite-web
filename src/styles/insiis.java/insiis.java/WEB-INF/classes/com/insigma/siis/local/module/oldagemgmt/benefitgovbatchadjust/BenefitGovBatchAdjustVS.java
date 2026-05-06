/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitgovbatchadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitgovbatchadjust.BenefitGovBatchAdjustFormDTO;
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
/*     */ public class BenefitGovBatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> checkPersonInfoIsRight(Long aaz001, String aae041, String info) throws AppException {
/*  34 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/*  35 */     JSONArray jList = JSONArray.fromObject(info);
/*  36 */     for (int i = 0; i < jList.size(); i++) {
/*  37 */       JSONObject jObj = jList.getJSONObject(i);
/*  38 */       PersonInfoDTO dto = new PersonInfoDTO();
/*  39 */       if (jObj.containsKey("eac001")) {
/*  40 */         dto.setEac001(jObj.getString("eac001"));
/*     */       }
/*  42 */       if (jObj.containsKey("aac003")) {
/*  43 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  45 */       if (jObj.containsKey("aae135")) {
/*  46 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  48 */       if (jObj.containsKey("eic093")) {
/*  49 */         dto.setEic093(jObj.getString("eic093").trim());
/*     */       }
/*  51 */       if (jObj.containsKey("eic095")) {
/*  52 */         dto.setEic095(Double.valueOf(jObj.getDouble("eic095")));
/*     */       }
/*  54 */       if (jObj.containsKey("eic100")) {
/*  55 */         dto.setEic100(Double.valueOf(jObj.getDouble("eic100")));
/*     */       }
/*     */       
/*  58 */       items.add(dto);
/*     */     } 
/*  60 */     BenefitGovBatchAdjustBS benefitGovBatchAdjustBS = new BenefitGovBatchAdjustBS();
/*  61 */     return benefitGovBatchAdjustBS.checkPersonInfoIsRight(aaz001, aae041, items);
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
/*     */   public void save(BenefitGovBatchAdjustFormDTO benefitGovBatchAdjustFormDTO) throws AppException {
/*  78 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10044", "2");
/*     */     
/*  80 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE5");
/*     */ 
/*     */     
/*  83 */     SysCal syscal = new SysCal();
/*     */     
/*  85 */     BenefitBatchAdjustDTO benefitBatchAdjustDTO = new BenefitBatchAdjustDTO();
/*  86 */     benefitBatchAdjustDTO.setAae002(syscal.getPyym());
/*  87 */     benefitBatchAdjustDTO.setAaz002(aaz002);
/*  88 */     benefitBatchAdjustDTO.setAaz308(aaz308);
/*  89 */     benefitBatchAdjustDTO.setAaz001(benefitGovBatchAdjustFormDTO.getAaz001());
/*  90 */     benefitBatchAdjustDTO.setEae003("11");
/*  91 */     benefitBatchAdjustDTO.setAaa036("111801");
/*  92 */     benefitBatchAdjustDTO.setEae029("0");
/*  93 */     benefitBatchAdjustDTO.setEae030(Double.valueOf(0.0D));
/*     */     
/*  95 */     if (benefitGovBatchAdjustFormDTO.getAae041() != null && !benefitGovBatchAdjustFormDTO.getAae041().equals("")) {
/*  96 */       benefitBatchAdjustDTO.setAae041(Long.valueOf(Long.parseLong(benefitGovBatchAdjustFormDTO.getAae041())));
/*     */     } else {
/*  98 */       benefitBatchAdjustDTO.setAae041(Long.valueOf(190001L));
/*     */     } 
/* 100 */     BenefitGovBatchAdjustBS benefitGovBatchAdjustBS = new BenefitGovBatchAdjustBS();
/* 101 */     benefitGovBatchAdjustBS.setBenefitBatchAdjustDTO(benefitBatchAdjustDTO);
/*     */ 
/*     */ 
/*     */     
/* 105 */     List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/* 106 */     JSONArray jList = JSONArray.fromObject(benefitGovBatchAdjustFormDTO.getListData());
/*     */     
/* 108 */     for (int i = 0; i < jList.size(); i++) {
/* 109 */       JSONObject jObj = jList.getJSONObject(i);
/* 110 */       BenefitBatchAdjustItemDTO dto = new BenefitBatchAdjustItemDTO();
/* 111 */       dto.setAaz308(aaz308);
/* 112 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 113 */       dto.setEae034(Double.valueOf(jObj.getDouble("eae034")));
/* 114 */       dto.setEic093(jObj.getString("eic093"));
/* 115 */       dto.setEic094(jObj.getString("eic094"));
/* 116 */       dto.setEic095(Double.valueOf(jObj.getDouble("eic095")));
/* 117 */       dto.setEic096(Double.valueOf(jObj.getDouble("eic096")));
/* 118 */       dto.setEic097(Double.valueOf(jObj.getDouble("eic097")));
/* 119 */       dto.setEic098(Double.valueOf(jObj.getDouble("eic098")));
/* 120 */       dto.setEic099(Double.valueOf(jObj.getDouble("eic099")));
/* 121 */       dto.setEic100(Double.valueOf(jObj.getDouble("eic100")));
/* 122 */       dto.setEic101(Double.valueOf(jObj.getDouble("eic101")));
/* 123 */       dto.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/* 124 */       dto.setEic102(jObj.getString("eic102"));
/* 125 */       items.add(dto);
/*     */     } 
/* 127 */     benefitGovBatchAdjustBS.setItems(items);
/* 128 */     benefitGovBatchAdjustBS.save();
/* 129 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 133 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitgovbatchadjust\BenefitGovBatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
