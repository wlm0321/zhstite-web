/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.landsecspecialbenefit;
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
/*     */ import com.insigma.siis.local.business.oldage.bs.LandsecspecialBenefitBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.landsecspecialbenefit.LandsecspecialBenefitFormDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class LandsecspecialBenefitVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  33 */     return (new LandsecspecialBenefitBS()).canEnjoyFixBenefit(aac001);
/*     */   }
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  37 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*  38 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */   public RetireAdminAuditDTO calcBenefit(Long aac001, Long eae007, Double eic009, Long eic022) throws AppException {
/*  41 */     return (new LandsecspecialBenefitBS()).calcBenefit(aac001, eae007, eic009, eic022);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(LandsecspecialBenefitFormDTO benefitConfirmFormDTO) throws AppException {
/*  46 */     BenefitConfirmSaveDTO savedto = new BenefitConfirmSaveDTO();
/*  47 */     Long aaz002 = null;
/*  48 */     aaz002 = BusinessLogBS.initializeBusLog("I10041", "2");
/*  49 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  50 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getList2Data());
/*  51 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*  52 */     for (int i = 0; i < jList.size(); i++) {
/*  53 */       JSONObject jo = jList.getJSONObject(i);
/*  54 */       ListDTO dto = new ListDTO();
/*  55 */       dto.setAaz308(aaz308);
/*  56 */       dto.setAaa036(jo.getString("aaa036"));
/*  57 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  58 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  63 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  66 */     benefitConfirmFormDTO.setAaz002(aaz002);
/*  67 */     benefitConfirmFormDTO.setAaz308(aaz308);
/*  68 */     benefitConfirmFormDTO.setAae002(syscal.getPyym());
/*  69 */     benefitConfirmFormDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  70 */     benefitConfirmFormDTO.setAae140("10");
/*  71 */     benefitConfirmFormDTO.setEie001("0");
/*  72 */     benefitConfirmFormDTO.setEie002("1");
/*  73 */     benefitConfirmFormDTO.setEae032("0");
/*  74 */     benefitConfirmFormDTO.setEae033("0");
/*  75 */     benefitConfirmFormDTO.setAkc021("20");
/*  76 */     benefitConfirmFormDTO.setEae027(new Long(0L));
/*  77 */     benefitConfirmFormDTO.setAaa154("000");
/*  78 */     benefitConfirmFormDTO.setAaa152("00");
/*  79 */     benefitConfirmFormDTO.setAac022(new Long(0L));
/*  80 */     benefitConfirmFormDTO.setAae203(new Long(0L));
/*  81 */     benefitConfirmFormDTO.setAac019("0");
/*  82 */     benefitConfirmFormDTO.setEac065(new Long(0L));
/*  83 */     benefitConfirmFormDTO.setAae204(new Long(0L));
/*  84 */     benefitConfirmFormDTO.setEkc002(new Long(0L));
/*  85 */     benefitConfirmFormDTO.setAic164(new Double(0.0D));
/*  86 */     benefitConfirmFormDTO.setEac048("0");
/*  87 */     benefitConfirmFormDTO.setEac115("0");
/*  88 */     benefitConfirmFormDTO.setAae145("11");
/*  89 */     benefitConfirmFormDTO.setEic083(benefitConfirmFormDTO.getEic022());
/*  90 */     LandsecspecialBenefitBS bs = new LandsecspecialBenefitBS();
/*     */     
/*  92 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, savedto);
/*  93 */     savedto.setAic162(DateUtil.parseDate(benefitConfirmFormDTO.getAic162()));
/*  94 */     savedto.setEae007(benefitConfirmFormDTO.getEae007());
/*  95 */     savedto.setAic166(Double.valueOf(0.0D));
/*  96 */     savedto.setAaz101(benefitConfirmFormDTO.getAaz001s());
/*  97 */     savedto.setEac115("0");
/*  98 */     savedto.setAaz308(aaz308);
/*  99 */     bs.setDto(savedto);
/*     */     
/* 101 */     bs.setItems(list);
/* 102 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 108 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 110 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 111 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, onceBenefitDTO);
/* 112 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 113 */     onceBenefitDTO.setEae003("10");
/* 114 */     onceBenefitDTO.setAaz001(benefitConfirmFormDTO.getAae199());
/* 115 */     onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 116 */     onceBenefitDTO.setAae145("11");
/* 117 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */     
/* 120 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 121 */     for (int j = 0; j < list.size(); j++) {
/* 122 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 123 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 124 */       onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 125 */       onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 126 */       if (((ListDTO)list.get(j)).getAaa036().equals("101962")) {
/* 127 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 128 */         onceBenefitItemDTO.setAae042(Long.valueOf(201201L));
/* 129 */       } else if (((ListDTO)list.get(j)).getAaa036().equals("103075") || ((ListDTO)list.get(j)).getAaa036().equals("103067") || (
/* 130 */         (ListDTO)list.get(j)).getAaa036().equals("103068")) {
/* 131 */         onceBenefitItemDTO.setAae041(Long.valueOf(201201L));
/* 132 */         onceBenefitItemDTO.setAae042(null);
/*     */       } else {
/* 134 */         onceBenefitItemDTO.setAae041(benefitConfirmFormDTO.getEae007());
/* 135 */         onceBenefitItemDTO.setAae042(null);
/*     */       } 
/* 137 */       onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/* 138 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*     */       
/* 140 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 143 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(benefitConfirmFormDTO.getAac001(), "13");
/* 144 */     int flag = 0;
/* 145 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int k;
/* 146 */     for (k = 0; k < oldLst.size(); k++) {
/* 147 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(k)).getAaa036();
/* 148 */       flag = 0;
/* 149 */       for (int m = 0; m < list.size(); m++) {
/* 150 */         if (aaa036.equals(((ListDTO)list.get(m)).getAaa036())) {
/* 151 */           flag = 1;
/*     */         }
/*     */       } 
/* 154 */       if (flag == 0) {
/* 155 */         aae019Lst.add(oldLst.get(k));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 160 */     for (k = 0; k < aae019Lst.size(); k++) {
/* 161 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 162 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 163 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(k)).getAaa036());
/* 164 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 165 */       onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007().longValue()));
/* 166 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 167 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 168 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 171 */     onceBenefitEventBS.setItems(onceBenefitList);
/* 172 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     AuditManager.addAudit(aaz002);
/* 179 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 185 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 202 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\landsecspecialbenefit\LandsecspecialBenefitVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
