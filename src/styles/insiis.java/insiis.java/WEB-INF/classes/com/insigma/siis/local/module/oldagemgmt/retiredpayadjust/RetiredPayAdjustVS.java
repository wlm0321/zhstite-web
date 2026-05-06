/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.retiredpayadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetiredPayAdjustBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.retiredpayadjust.RetiredPayAdjustDTO;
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
/*     */ public class RetiredPayAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<RetiredPayAdjustDTO> checkPersonInfoIsRight(Long aaz001, Long aae041, String info) throws AppException {
/*  30 */     List<RetiredPayAdjustDTO> items = new ArrayList<RetiredPayAdjustDTO>();
/*  31 */     JSONArray jList = JSONArray.fromObject(info);
/*  32 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  34 */       JSONObject jObj = jList.getJSONObject(i);
/*  35 */       RetiredPayAdjustDTO dto = new RetiredPayAdjustDTO();
/*  36 */       if (jObj.containsKey("eac001")) {
/*  37 */         dto.setEac001(jObj.getString("eac001"));
/*     */       }
/*  39 */       if (jObj.containsKey("aac001")) {
/*  40 */         dto.setEac001(jObj.getString("aac001"));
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
/*  51 */       if (jObj.containsKey("zjltxf"))
/*     */       {
/*  53 */         dto.setZjltxf(Double.valueOf(jObj.getDouble("zjltxf")));
/*     */       }
/*  55 */       if (jObj.containsKey("zqzj"))
/*     */       {
/*  57 */         dto.setZqzj(Double.valueOf(jObj.getDouble("zqzj")));
/*     */       }
/*  59 */       if (jObj.containsKey("zjzj"))
/*     */       {
/*  61 */         dto.setZjzj(Double.valueOf(jObj.getDouble("zjzj")));
/*     */       }
/*  63 */       if (jObj.containsKey("eac046"))
/*     */       {
/*  65 */         dto.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/*     */       }
/*  67 */       items.add(dto);
/*     */     } 
/*  69 */     RetiredPayAdjustBS bs = new RetiredPayAdjustBS();
/*  70 */     bs.setList(items);
/*  71 */     return bs.checkPersonInfoIsRight(aaz001, aae041);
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
/*     */   public void save(RetiredPayAdjustDTO dto) throws AppException {
/*  88 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10050", "2");
/*     */     
/*  90 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE7");
/*     */ 
/*     */     
/*  93 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  96 */     BenefitBatchAdjustDTO benefitBatchAdjustDTO_a = new BenefitBatchAdjustDTO();
/*  97 */     benefitBatchAdjustDTO_a.setAae002(syscal.getPyym());
/*  98 */     benefitBatchAdjustDTO_a.setAaz002(aaz002);
/*  99 */     Long aaz308_a = BusinessLogBS.initializeBusEvent(aaz002, "ACE5");
/* 100 */     benefitBatchAdjustDTO_a.setAaz308(aaz308_a);
/* 101 */     benefitBatchAdjustDTO_a.setAaz001(dto.getAaz001());
/* 102 */     benefitBatchAdjustDTO_a.setEae003("11");
/* 103 */     benefitBatchAdjustDTO_a.setAaa036("111806");
/* 104 */     benefitBatchAdjustDTO_a.setEae029("0");
/* 105 */     benefitBatchAdjustDTO_a.setEae030(Double.valueOf(0.0D));
/* 106 */     if (dto.getAae041() != null && !dto.getAae041().equals("")) {
/* 107 */       benefitBatchAdjustDTO_a.setAae041(dto.getAae041());
/*     */     } else {
/* 109 */       benefitBatchAdjustDTO_a.setAae041(Long.valueOf(190001L));
/*     */     } 
/*     */     
/* 112 */     List<BenefitBatchAdjustItemDTO> items_a = new ArrayList<BenefitBatchAdjustItemDTO>();
/*     */ 
/*     */     
/* 115 */     BenefitBatchAdjustDTO benefitBatchAdjustDTO_b = new BenefitBatchAdjustDTO();
/* 116 */     benefitBatchAdjustDTO_b.setAae002(syscal.getPyym());
/* 117 */     benefitBatchAdjustDTO_b.setAaz002(aaz002);
/* 118 */     Long aaz308_b = BusinessLogBS.initializeBusEvent(aaz002, "ACE5");
/* 119 */     benefitBatchAdjustDTO_b.setAaz308(aaz308_b);
/* 120 */     benefitBatchAdjustDTO_b.setAaz001(dto.getAaz001());
/* 121 */     benefitBatchAdjustDTO_b.setEae003("11");
/* 122 */     benefitBatchAdjustDTO_b.setAaa036("111807");
/* 123 */     benefitBatchAdjustDTO_b.setEae029("0");
/* 124 */     benefitBatchAdjustDTO_b.setEae030(Double.valueOf(0.0D));
/*     */     
/* 126 */     if (dto.getAae041() != null && !dto.getAae041().equals("")) {
/* 127 */       benefitBatchAdjustDTO_b.setAae041(dto.getAae041());
/*     */     } else {
/* 129 */       benefitBatchAdjustDTO_b.setAae041(Long.valueOf(190001L));
/*     */     } 
/* 131 */     List<BenefitBatchAdjustItemDTO> items_b = new ArrayList<BenefitBatchAdjustItemDTO>();
/*     */     
/* 133 */     List<RetiredPayAdjustDTO> items = new ArrayList<RetiredPayAdjustDTO>();
/* 134 */     JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 135 */     for (int i = 0; i < jList.size(); i++) {
/* 136 */       JSONObject jObj = jList.getJSONObject(i);
/* 137 */       RetiredPayAdjustDTO dto_ = new RetiredPayAdjustDTO();
/* 138 */       if (jObj.containsKey("eac001")) {
/* 139 */         dto_.setEac001(jObj.getString("eac001"));
/*     */       }
/* 141 */       if (jObj.containsKey("aac001")) {
/* 142 */         dto_.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */       }
/* 144 */       if (jObj.containsKey("aac003")) {
/* 145 */         dto_.setAac003(jObj.getString("aac003"));
/*     */       }
/* 147 */       if (jObj.containsKey("aae135")) {
/* 148 */         dto_.setAae135(jObj.getString("aae135"));
/*     */       }
/* 150 */       if (jObj.containsKey("eic093")) {
/* 151 */         dto_.setEic093(jObj.getString("eic093").trim());
/*     */       }
/* 153 */       if (jObj.containsKey("zjltxf"))
/*     */       {
/* 155 */         dto_.setZjltxf(Double.valueOf(jObj.getDouble("zjltxf")));
/*     */       }
/* 157 */       if (jObj.containsKey("zqzj"))
/*     */       {
/* 159 */         dto_.setZqzj(Double.valueOf(jObj.getDouble("zqzj")));
/*     */       }
/* 161 */       if (jObj.containsKey("zjzj"))
/*     */       {
/* 163 */         dto_.setZjzj(Double.valueOf(jObj.getDouble("zjzj")));
/*     */       }
/* 165 */       if (jObj.containsKey("eac046"))
/*     */       {
/* 167 */         dto_.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/*     */       }
/* 169 */       dto_.setAaz001(dto.getAaz001());
/* 170 */       dto_.setAaz308(aaz308);
/* 171 */       items.add(dto_);
/*     */       
/* 173 */       if (dto_.getZjltxf().doubleValue() != 0.0D) {
/* 174 */         BenefitBatchAdjustItemDTO dto_a = new BenefitBatchAdjustItemDTO();
/* 175 */         dto_a.setAaz308(aaz308_a);
/* 176 */         dto_a.setAac001(dto_.getAac001());
/* 177 */         dto_a.setEae034(dto_.getZjltxf());
/* 178 */         items_a.add(dto_a);
/*     */       } 
/* 180 */       if (dto_.getZjzj().doubleValue() != 0.0D || dto_.getZqzj().doubleValue() != 0.0D) {
/* 181 */         BenefitBatchAdjustItemDTO dto_b = new BenefitBatchAdjustItemDTO();
/* 182 */         dto_b.setAaz308(aaz308_b);
/* 183 */         dto_b.setAac001(dto_.getAac001());
/* 184 */         dto_b.setEae034(Double.valueOf(dto_.getZjzj().doubleValue() + dto_.getZqzj().doubleValue()));
/* 185 */         items_a.add(dto_b);
/*     */       } 
/*     */     } 
/*     */     
/* 189 */     RetiredPayAdjustBS bs = new RetiredPayAdjustBS();
/* 190 */     bs.setBenefitBatchAdjustDTO_a(benefitBatchAdjustDTO_a);
/* 191 */     bs.setBenefitBatchAdjustDTO_b(benefitBatchAdjustDTO_b);
/* 192 */     bs.setItems_a(items_a);
/* 193 */     bs.setItems_b(items_b);
/* 194 */     bs.save(items);
/*     */ 
/*     */     
/* 197 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 201 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\retiredpayadjust\RetiredPayAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
