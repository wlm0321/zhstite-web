/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.deadpersonterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.DeadpersonTerminateBS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.deadpersonterminate.DeadpersonTerminateFormDTO;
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
/*     */ public class DeadpersonTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(DeadpersonTerminateFormDTO dto) throws AppException {
/*  36 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20018", "2");
/*     */ 
/*     */ 
/*     */     
/*  40 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/*  41 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/*  42 */     for (int i = 0; i < jList.size(); i++) {
/*  43 */       JSONObject jObj = jList.getJSONObject(i);
/*  44 */       BankAccountInfoDTO dto1 = new BankAccountInfoDTO();
/*  45 */       if (jObj.containsKey("aac001")) {
/*  46 */         dto1.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */       }
/*  48 */       if (jObj.containsKey("aaz001")) {
/*  49 */         dto1.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*     */       }
/*  51 */       if (jObj.containsKey("eaz998")) {
/*  52 */         dto1.setEaz998(jObj.getString("eaz998"));
/*     */       }
/*  54 */       if (jObj.containsKey("aac013")) {
/*  55 */         dto1.setAac013(jObj.getString("aac013"));
/*     */       }
/*  57 */       if (jObj.containsKey("aaz159")) {
/*  58 */         dto1.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*     */       }
/*  60 */       if (jObj.containsKey("szf")) {
/*  61 */         dto1.setSzf(Double.valueOf(jObj.getDouble("szf")));
/*     */       }
/*  63 */       items.add(dto1);
/*     */     } 
/*     */     
/*  66 */     for (int j = 0; j < items.size(); j++) {
/*     */ 
/*     */       
/*  69 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*  70 */       SysCal syscal = new SysCal();
/*  71 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  72 */       BeanUtil.propertyCopy(items.get(j), benefitChangeDTO);
/*  73 */       benefitChangeDTO.setAaz308(aaz308);
/*  74 */       benefitChangeDTO.setAaz002(aaz002);
/*  75 */       benefitChangeDTO.setAae002(syscal.getPyym());
/*  76 */       benefitChangeDTO.setEae003("12");
/*  77 */       benefitChangeDTO.setEac059("6003");
/*  78 */       benefitChangeDTO.setEac046(((BankAccountInfoDTO)items.get(j)).getSzf());
/*  79 */       if (((BankAccountInfoDTO)items.get(j)).getEaz998().equals("2")) {
/*  80 */         benefitChangeDTO.setAae013("鏃犵即璐逛汉鍛樺緟閬囩粓姝?鎵归噺)");
/*  81 */       } else if (((BankAccountInfoDTO)items.get(j)).getEaz998().equals("1")) {
/*  82 */         benefitChangeDTO.setAae013("鏈夌即璐逛汉鍛樺緟閬囩粓姝?鎵归噺)");
/*     */       } else {
/*  84 */         benefitChangeDTO.setAae013("鍦ㄨ亴(鎵归噺)");
/*     */       } 
/*  86 */       benefitChangeDTO.setAaz159(((BankAccountInfoDTO)items.get(j)).getAaz159());
/*  87 */       benefitChangeDTO.setAaz001(((BankAccountInfoDTO)items.get(j)).getAaz001());
/*  88 */       benefitChangeDTO.setEac060("800314");
/*  89 */       benefitChangeDTO.setEac061(syscal.getPyym());
/*  90 */       DeadpersonTerminateBS bs = new DeadpersonTerminateBS();
/*  91 */       bs.setBenefitChangeDTO(benefitChangeDTO);
/*     */       
/*  93 */       bs.save();
/*     */ 
/*     */ 
/*     */       
/*  97 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */       
/*  99 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */       
/* 101 */       BenefitItemDTO benefitItemDTO = null;
/* 102 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */ 
/*     */       
/* 105 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 106 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*     */ 
/*     */       
/* 109 */       if (((BankAccountInfoDTO)items.get(j)).getAac013().equals("3")) {
/* 110 */         onceBenefitItemDTO.setAaa036("121999");
/* 111 */       } else if (((BankAccountInfoDTO)items.get(j)).getAac013().equals("2")) {
/* 112 */         onceBenefitItemDTO.setAaa036("121998");
/*     */       } else {
/* 114 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/*     */       
/* 117 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 118 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 119 */       onceBenefitItemDTO.setAae019(((BankAccountInfoDTO)items.get(j)).getSzf());
/* 120 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 121 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 122 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 123 */       onceBenefitItemDTO.setEac063(((BankAccountInfoDTO)items.get(j)).getSzf());
/* 124 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */ 
/*     */       
/* 127 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 128 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 130 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 131 */       BeanUtil.propertyCopy(benefitChangeDTO, onceBenefitDTO);
/* 132 */       onceBenefitDTO.setAae145("21");
/* 133 */       onceBenefitDTO.setEac046(((BankAccountInfoDTO)items.get(j)).getSzf());
/* 134 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 135 */       onceBenefitDTO.setEae003("12");
/* 136 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 137 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 142 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 147 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 161 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\deadpersonterminate\DeadpersonTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
