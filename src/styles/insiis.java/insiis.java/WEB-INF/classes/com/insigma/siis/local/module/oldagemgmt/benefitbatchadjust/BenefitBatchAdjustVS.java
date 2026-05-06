/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitbatchadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitbatchadjust.BenefitBatchAdjustFormDTO;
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
/*     */ public class BenefitBatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BenefitItemDTO> loadAllBenefitItem(BenefitItemDTO benefitItemDTO) throws AppException {
/*  37 */     BenefitBatchAdjustBS benefitBatchAdjustBS = new BenefitBatchAdjustBS();
/*  38 */     return benefitBatchAdjustBS.loadAllBenefitItem(benefitItemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> searchPersonInfo(Long aaz001, String eae003, String aaa036) throws AppException {
/*  49 */     return (new BenefitBatchAdjustBS()).searchPersonInfo(aaz001, eae003, aaa036);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> searchPersonInfoDepend(Long aaz001, String eae003, String aaa036, String eac049, String aae144, String aae019s) throws AppException {
/*  59 */     return (new BenefitBatchAdjustBS()).searchPersonInfoDepend(aaz001, eae003, aaa036, eac049, aae144, aae019s);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkAlreadyConfirm(Long aaz001, String eae003, String aaa036) throws AppException {
/*  69 */     (new BenefitBatchAdjustBS()).checkAlreadyConfirm(aaz001, eae003, aaa036);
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
/*     */   public void save(BenefitBatchAdjustFormDTO benefitBatchAdjustFormDTO) throws AppException {
/*  85 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10015", "2");
/*     */     
/*  87 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE5");
/*     */ 
/*     */     
/*  90 */     SysCal syscal = new SysCal();
/*     */     
/*  92 */     BenefitBatchAdjustDTO benefitBatchAdjustDTO = new BenefitBatchAdjustDTO();
/*  93 */     BeanUtil.propertyCopy(benefitBatchAdjustFormDTO, benefitBatchAdjustDTO);
/*  94 */     benefitBatchAdjustDTO.setAae002(syscal.getPyym());
/*  95 */     benefitBatchAdjustDTO.setAaz002(aaz002);
/*  96 */     benefitBatchAdjustDTO.setAaz308(aaz308);
/*     */     
/*  98 */     BenefitBatchAdjustBS benefitBatchAdjustBS = new BenefitBatchAdjustBS();
/*  99 */     benefitBatchAdjustBS.setBenefitBatchAdjustDTO(benefitBatchAdjustDTO);
/*     */ 
/*     */ 
/*     */     
/* 103 */     List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/* 104 */     JSONArray jList = JSONArray.fromObject(benefitBatchAdjustFormDTO.getItemsData());
/*     */     
/* 106 */     for (int i = 0; i < jList.size(); i++) {
/* 107 */       JSONObject jObj = jList.getJSONObject(i);
/* 108 */       BenefitBatchAdjustItemDTO dto = new BenefitBatchAdjustItemDTO();
/* 109 */       dto.setAaz308(aaz308);
/* 110 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 111 */       dto.setEae034(Double.valueOf(jObj.getDouble("eae034")));
/* 112 */       items.add(dto);
/*     */     } 
/*     */     
/* 115 */     benefitBatchAdjustBS.setItems(items);
/*     */     
/* 117 */     benefitBatchAdjustBS.save();
/*     */     
/* 119 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 125 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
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
/*     */   public List<PersonInfoDTO> checkAccountInfoIsRight(String info, String eae003, String aaa036, Long aaz001) throws AppException {
/* 148 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 149 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/* 151 */     for (int i = 0; i < jList.size(); i++) {
/* 152 */       JSONObject jObj = jList.getJSONObject(i);
/* 153 */       PersonInfoDTO dto = new PersonInfoDTO();
/*     */       
/* 155 */       if (jObj.containsKey("eac001")) {
/* 156 */         dto.setEac001(jObj.getString("eac001"));
/*     */       }
/* 158 */       if (jObj.containsKey("aac003")) {
/* 159 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/* 161 */       if (jObj.containsKey("eae034")) {
/* 162 */         dto.setEae034(jObj.getString("eae034"));
/*     */       }
/* 164 */       if (jObj.containsKey("aae135")) {
/* 165 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/* 167 */       System.out.println(String.valueOf(dto.getEac001()) + ";" + dto.getAac003() + ";" + dto.getEae034() + ";" + dto.getAae135());
/* 168 */       items.add(dto);
/*     */     } 
/* 170 */     BenefitBatchAdjustBS benefitBatchAdjustBS = new BenefitBatchAdjustBS();
/* 171 */     return benefitBatchAdjustBS.checkAccountInfoIsRight(items, eae003, aaa036, aaz001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitbatchadjust\BenefitBatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
