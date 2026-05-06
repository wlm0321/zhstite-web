/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.landbenefit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.LandbenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.oldagemgmt.landbenefit.LandbenefitFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class LandbenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  38 */     return (new LandbenefitBS()).canEnjoyFixBenefit(aac001);
/*     */   }
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  42 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  43 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, String eie001, Long eic022) throws AppException {
/*  46 */     return (new LandbenefitBS()).calcBenefit(aac001, eae007, eic009, eie001, eic022);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  56 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */   
/*     */   public Long save(LandbenefitFormDTO benefitConfirmFormDTO) throws AppException {
/*  60 */     BenefitConfirmSaveDTO savedto = new BenefitConfirmSaveDTO();
/*  61 */     Long aaz002 = null;
/*  62 */     aaz002 = BusinessLogBS.initializeBusLog("I10041", "2");
/*  63 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  64 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getList2Data());
/*  65 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*  66 */     for (int i = 0; i < jList.size(); i++) {
/*  67 */       JSONObject jo = jList.getJSONObject(i);
/*  68 */       ListDTO dto = new ListDTO();
/*  69 */       dto.setAaz308(aaz308);
/*  70 */       dto.setAaa036(jo.getString("aaa036"));
/*  71 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  72 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  77 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  80 */     benefitConfirmFormDTO.setAaz002(aaz002);
/*  81 */     benefitConfirmFormDTO.setAaz308(aaz308);
/*  82 */     benefitConfirmFormDTO.setAae002(syscal.getPyym());
/*  83 */     benefitConfirmFormDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  84 */     benefitConfirmFormDTO.setAae140("10");
/*  85 */     benefitConfirmFormDTO.setEie001(benefitConfirmFormDTO.getEie001());
/*  86 */     benefitConfirmFormDTO.setEie002("0");
/*  87 */     benefitConfirmFormDTO.setEae032("0");
/*  88 */     benefitConfirmFormDTO.setEae033("0");
/*  89 */     benefitConfirmFormDTO.setAkc021("20");
/*  90 */     benefitConfirmFormDTO.setEae027(new Long(0L));
/*  91 */     benefitConfirmFormDTO.setAaa154("000");
/*  92 */     benefitConfirmFormDTO.setAaa152("00");
/*  93 */     benefitConfirmFormDTO.setAac022(new Long(0L));
/*  94 */     benefitConfirmFormDTO.setAae203(new Long(0L));
/*  95 */     benefitConfirmFormDTO.setAac019("0");
/*  96 */     benefitConfirmFormDTO.setEac065(new Long(0L));
/*  97 */     benefitConfirmFormDTO.setAae204(new Long(0L));
/*  98 */     benefitConfirmFormDTO.setEkc002(new Long(0L));
/*  99 */     benefitConfirmFormDTO.setAic164(new Double(0.0D));
/* 100 */     benefitConfirmFormDTO.setEac048("0");
/* 101 */     benefitConfirmFormDTO.setEac115("0");
/* 102 */     benefitConfirmFormDTO.setAae145("11");
/* 103 */     benefitConfirmFormDTO.setEic083(benefitConfirmFormDTO.getEic022());
/* 104 */     LandbenefitBS bs = new LandbenefitBS();
/* 105 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*     */ 
/*     */     
/* 108 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, benefitChangeDTO);
/*     */ 
/*     */ 
/*     */     
/* 112 */     Long aaz308_acd7 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 113 */     BenefitChangeEventBS benefitChangeEventBS = new BenefitChangeEventBS();
/* 114 */     benefitChangeDTO.setAaz002(aaz002);
/* 115 */     benefitChangeDTO.setAaz308(aaz308_acd7);
/* 116 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 117 */     benefitChangeDTO.setEae003("13");
/* 118 */     benefitChangeDTO.setEac059("1003");
/* 119 */     benefitChangeDTO.setEac060("100305");
/* 120 */     benefitChangeDTO.setAaz001(benefitConfirmFormDTO.getAaz001s());
/* 121 */     benefitChangeDTO.setAaz159(benefitConfirmFormDTO.getAaz159());
/* 122 */     benefitChangeDTO.setEac061(syscal.getPjym());
/* 123 */     benefitChangeEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 124 */     benefitChangeEventBS.save();
/*     */ 
/*     */ 
/*     */     
/* 128 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, savedto);
/* 129 */     savedto.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/* 130 */     savedto.setEae007(benefitConfirmFormDTO.getEae007());
/* 131 */     savedto.setAic166(Double.valueOf(0.0D));
/* 132 */     savedto.setAaz101(benefitConfirmFormDTO.getAaz001s());
/* 133 */     savedto.setEac115("0");
/* 134 */     savedto.setAaz308(aaz308);
/* 135 */     bs.setDto(savedto);
/*     */     
/* 137 */     bs.setItems(list);
/* 138 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 143 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 144 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 146 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 147 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, onceBenefitDTO);
/* 148 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 149 */     onceBenefitDTO.setEae003("10");
/* 150 */     onceBenefitDTO.setAaz001(benefitConfirmFormDTO.getAae199());
/* 151 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 152 */     onceBenefitDTO.setAae145("11");
/* 153 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 156 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 157 */     for (int j = 0; j < list.size(); j++) {
/* 158 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 159 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 160 */       onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 161 */       onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 162 */       if (((ListDTO)list.get(j)).getAaa036().equals("101962")) {
/* 163 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 164 */         onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/* 165 */       } else if (((ListDTO)list.get(j)).getAaa036().equals("103075") || ((ListDTO)list.get(j)).getAaa036().equals("103067") || (
/* 166 */         (ListDTO)list.get(j)).getAaa036().equals("103068")) {
/* 167 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 168 */         onceBenefitItemDTO.setAae042(null);
/*     */       } else {
/* 170 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 171 */         onceBenefitItemDTO.setAae042(null);
/*     */       } 
/* 173 */       onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 174 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*     */       
/* 176 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 179 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(benefitConfirmFormDTO.getAac001(), "13");
/* 180 */     int flag = 0;
/* 181 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int k;
/* 182 */     for (k = 0; k < oldLst.size(); k++) {
/* 183 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(k)).getAaa036();
/* 184 */       flag = 0;
/* 185 */       for (int m = 0; m < list.size(); m++) {
/* 186 */         if (aaa036.equals(((ListDTO)list.get(m)).getAaa036())) {
/* 187 */           flag = 1;
/*     */         }
/*     */       } 
/* 190 */       if (flag == 0) {
/* 191 */         aae019Lst.add(oldLst.get(k));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 196 */     for (k = 0; k < aae019Lst.size(); k++) {
/* 197 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 198 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 199 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(k)).getAaa036());
/* 200 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 201 */       onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007().longValue()));
/* 202 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 203 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 204 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 207 */     onceBenefitEventBS.setItems(onceBenefitList);
/* 208 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     AuditManager.addAudit(aaz002);
/* 215 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 221 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 242 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     
/* 244 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\landbenefit\LandbenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
