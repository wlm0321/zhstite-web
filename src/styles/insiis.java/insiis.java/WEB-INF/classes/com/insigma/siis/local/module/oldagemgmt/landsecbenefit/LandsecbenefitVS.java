/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.landsecbenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.LandsecbenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.landsecbenefit.LandsecbenefitFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class LandsecbenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  35 */     return (new LandsecbenefitBS()).canEnjoyFixBenefit(aac001);
/*     */   }
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  39 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  40 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, Long eic022) throws AppException {
/*  43 */     return (new LandsecbenefitBS()).calcBenefit(aac001, eae007, eic009, eic022);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  53 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */   
/*     */   public Long save(LandsecbenefitFormDTO benefitConfirmFormDTO) throws AppException {
/*  57 */     BenefitConfirmSaveDTO savedto = new BenefitConfirmSaveDTO();
/*  58 */     Long aaz002 = null;
/*  59 */     aaz002 = BusinessLogBS.initializeBusLog("I10041", "2");
/*  60 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  61 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getList2Data());
/*  62 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*  63 */     for (int i = 0; i < jList.size(); i++) {
/*  64 */       JSONObject jo = jList.getJSONObject(i);
/*  65 */       ListDTO dto = new ListDTO();
/*  66 */       dto.setAaz308(aaz308);
/*  67 */       dto.setAaa036(jo.getString("aaa036"));
/*  68 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  69 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  74 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  77 */     benefitConfirmFormDTO.setAaz002(aaz002);
/*  78 */     benefitConfirmFormDTO.setAaz308(aaz308);
/*  79 */     benefitConfirmFormDTO.setAae002(syscal.getPyym());
/*  80 */     benefitConfirmFormDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  81 */     benefitConfirmFormDTO.setAae140("10");
/*  82 */     benefitConfirmFormDTO.setEie001("0");
/*  83 */     benefitConfirmFormDTO.setEie002("1");
/*  84 */     benefitConfirmFormDTO.setEae032("0");
/*  85 */     benefitConfirmFormDTO.setEae033("0");
/*  86 */     benefitConfirmFormDTO.setAkc021("20");
/*  87 */     benefitConfirmFormDTO.setEae027(new Long(0L));
/*  88 */     benefitConfirmFormDTO.setAaa154("000");
/*  89 */     benefitConfirmFormDTO.setAaa152("00");
/*  90 */     benefitConfirmFormDTO.setAac022(new Long(0L));
/*  91 */     benefitConfirmFormDTO.setAae203(new Long(0L));
/*  92 */     benefitConfirmFormDTO.setAac019("0");
/*  93 */     benefitConfirmFormDTO.setEac065(new Long(0L));
/*  94 */     benefitConfirmFormDTO.setAae204(new Long(0L));
/*  95 */     benefitConfirmFormDTO.setEkc002(new Long(0L));
/*  96 */     benefitConfirmFormDTO.setAic164(new Double(0.0D));
/*  97 */     benefitConfirmFormDTO.setEac048("0");
/*  98 */     benefitConfirmFormDTO.setEac115("0");
/*  99 */     benefitConfirmFormDTO.setAae145("11");
/* 100 */     benefitConfirmFormDTO.setEic083(benefitConfirmFormDTO.getEic022());
/* 101 */     LandsecbenefitBS bs = new LandsecbenefitBS();
/*     */     
/* 103 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, savedto);
/* 104 */     savedto.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 105 */     savedto.setEae007(benefitConfirmFormDTO.getEae007());
/* 106 */     savedto.setAic166(Double.valueOf(0.0D));
/* 107 */     savedto.setAaz101(benefitConfirmFormDTO.getAaz001s());
/* 108 */     savedto.setEac115("0");
/* 109 */     savedto.setAaz308(aaz308);
/* 110 */     bs.setDto(savedto);
/*     */     
/* 112 */     bs.setItems(list);
/* 113 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 119 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 121 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 122 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, onceBenefitDTO);
/* 123 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 124 */     onceBenefitDTO.setEae003("10");
/* 125 */     onceBenefitDTO.setAaz001(benefitConfirmFormDTO.getAae199());
/* 126 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 127 */     onceBenefitDTO.setAae145("11");
/* 128 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 131 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 132 */     for (int j = 0; j < list.size(); j++) {
/* 133 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 134 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 135 */       onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 136 */       onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 137 */       if (((ListDTO)list.get(j)).getAaa036().equals("101962")) {
/* 138 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 139 */         onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/* 140 */       } else if (((ListDTO)list.get(j)).getAaa036().equals("103075") || ((ListDTO)list.get(j)).getAaa036().equals("103067") || (
/* 141 */         (ListDTO)list.get(j)).getAaa036().equals("103068")) {
/* 142 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 143 */         onceBenefitItemDTO.setAae042(null);
/* 144 */       } else if (((ListDTO)list.get(j)).getAaa036().equals("103084") || ((ListDTO)list.get(j)).getAaa036().equals("103076") || (
/* 145 */         (ListDTO)list.get(j)).getAaa036().equals("103077")) {
/* 146 */         onceBenefitItemDTO.setAae041(Long.valueOf(201301L));
/* 147 */         onceBenefitItemDTO.setAae042(null);
/*     */       } else {
/* 149 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 150 */         onceBenefitItemDTO.setAae042(null);
/*     */       } 
/* 152 */       onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 153 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*     */       
/* 155 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 158 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(benefitConfirmFormDTO.getAac001(), "13");
/* 159 */     int flag = 0;
/* 160 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int k;
/* 161 */     for (k = 0; k < oldLst.size(); k++) {
/* 162 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(k)).getAaa036();
/* 163 */       flag = 0;
/* 164 */       for (int m = 0; m < list.size(); m++) {
/* 165 */         if (aaa036.equals(((ListDTO)list.get(m)).getAaa036())) {
/* 166 */           flag = 1;
/*     */         }
/*     */       } 
/* 169 */       if (flag == 0) {
/* 170 */         aae019Lst.add(oldLst.get(k));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 175 */     for (k = 0; k < aae019Lst.size(); k++) {
/* 176 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 177 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 178 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(k)).getAaa036());
/* 179 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 180 */       onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007().longValue()));
/* 181 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 182 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 183 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 186 */     onceBenefitEventBS.setItems(onceBenefitList);
/* 187 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     AuditManager.addAudit(aaz002);
/* 194 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 200 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 217 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\landsecbenefit\LandsecbenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
