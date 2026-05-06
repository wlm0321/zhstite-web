/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchInfoDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch.EnterbenefitpatchFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class EnterbenefitpatchVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<EnterbenefitpatchInfoDTO> loadBasicInfo(String aac001, String aaz001, String eab009, String aae008, Long aae002) throws AppException {
/*  43 */     if (aaz001 != null && !aaz001.equals("") && 
/*  44 */       !BenefitPublicBS.isUserArea(Long.valueOf(aaz001))) {
/*  45 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */     
/*  48 */     return (new EnterbenefitpatchBS()).loadBasicInfo(aac001, aaz001, eab009, aae008, aae002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(EnterbenefitpatchFormDTO formdto) throws AppException {
/*  59 */     YgDTO ygdto = new YgDTO();
/*  60 */     ygdto.setAaa121("F13");
/*  61 */     ygdto.setFunctionid("18fc53bdf96ea3281ba22c033e23dda6");
/*  62 */     ygdto.setSyncStatus("I");
/*  63 */     ygdto.setSystemid("003");
/*  64 */     ygdto.setFromdata("0");
/*  65 */     ygdto.setEae024("0");
/*  66 */     YgBS ygbs = new YgBS();
/*     */ 
/*     */ 
/*     */     
/*  70 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10005", "2");
/*     */     
/*  72 */     String jsonstr = formdto.getGridAac001();
/*  73 */     if (jsonstr == null || jsonstr.equals("")) {
/*  74 */       throw new AppException("璇烽€夋嫨浜哄憳");
/*     */     }
/*     */     
/*  77 */     String[] aac001Array = jsonstr.split(",");
/*     */     
/*  79 */     EnterbenefitpatchBS bs = new EnterbenefitpatchBS();
/*     */ 
/*     */     
/*  82 */     SysCal syscal = new SysCal();
/*  83 */     for (int i = 0; i < aac001Array.length; i++) {
/*     */       
/*  85 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*  86 */       Long aac001 = Long.valueOf(aac001Array[i]);
/*  87 */       EnterbenefitpatchInfoDTO enterbenefitpatchInfoDTO = bs.loadBasicInfo(aac001, formdto.getAae002());
/*     */       
/*  89 */       ygdto.setAac001((String)aac001);
/*     */       
/*  91 */       AcceptConfirmDTO saveDTO = new AcceptConfirmDTO();
/*  92 */       saveDTO.setAac001(aac001);
/*  93 */       saveDTO.setAaz308(aaz308);
/*  94 */       saveDTO.setAaz002(aaz002);
/*  95 */       saveDTO.setAae002(syscal.getPyym());
/*  96 */       PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(saveDTO.getAac001(), "13");
/*  97 */       saveDTO.setAaz159(personelDto.getAaz159());
/*  98 */       saveDTO.setAaz001(enterbenefitpatchInfoDTO.getAaz001());
/*  99 */       saveDTO.setAae199(saveDTO.getAaz001());
/* 100 */       saveDTO.setAae140("13");
/* 101 */       saveDTO.setAic161("60");
/* 102 */       saveDTO.setAic162(DateUtil.stringToDate(enterbenefitpatchInfoDTO.getAic162(), "yyyyMM"));
/* 103 */       saveDTO.setEie001("0");
/* 104 */       saveDTO.setEie002("0");
/* 105 */       saveDTO.setEae032("0");
/* 106 */       saveDTO.setEae033("0");
/* 107 */       saveDTO.setEae007(new Long(DateUtil.addMonths((new Integer(enterbenefitpatchInfoDTO.getAic162())).intValue(), 1)));
/* 108 */       saveDTO.setAkc021("20");
/* 109 */       saveDTO.setAae200(new Long(0L));
/* 110 */       saveDTO.setAae201(Long.valueOf(enterbenefitpatchInfoDTO.getEic020().longValue() * 12L));
/* 111 */       saveDTO.setEae027(new Long(0L));
/* 112 */       saveDTO.setAaa154("000");
/* 113 */       saveDTO.setAaa152("00");
/* 114 */       saveDTO.setAac022(new Long(0L));
/* 115 */       saveDTO.setAae203(new Long(0L));
/* 116 */       saveDTO.setAac019("0");
/* 117 */       saveDTO.setEac065(new Long(0L));
/* 118 */       saveDTO.setAae204(new Long(0L));
/* 119 */       saveDTO.setEkc002(new Long(0L));
/* 120 */       saveDTO.setAic164(new Double(0.0D));
/* 121 */       saveDTO.setAic165(new Double(0.0D));
/* 122 */       saveDTO.setAic166(new Double(0.0D));
/* 123 */       saveDTO.setAic167(new Double(1.0D));
/* 124 */       saveDTO.setEac048("0");
/* 125 */       saveDTO.setEac115("2");
/* 126 */       saveDTO.setEic009(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/* 127 */       saveDTO.setAae145("11");
/* 128 */       saveDTO.setAae008(enterbenefitpatchInfoDTO.getAae008());
/* 129 */       saveDTO.setAae010(enterbenefitpatchInfoDTO.getAae010());
/* 130 */       saveDTO.setAae006(enterbenefitpatchInfoDTO.getAae006());
/* 131 */       saveDTO.setEab009(enterbenefitpatchInfoDTO.getEab009());
/*     */       
/* 133 */       int month = DateUtil.monthsBetween(saveDTO.getEae007().intValue(), syscal.getPjym().intValue()) + 1;
/* 134 */       if (month < 0) {
/* 135 */         month = 0;
/*     */       }
/*     */       
/* 138 */       saveDTO.setEac062(new Long(month));
/*     */       
/* 140 */       Double eac063 = Double.valueOf(0.0D);
/*     */       
/* 142 */       Long now_time = (new SysCal()).getPyym();
/*     */       
/* 144 */       for (int j = saveDTO.getEae007().intValue(); j < now_time.intValue(); j = DateUtil.addMonths(j, 1)) {
/* 145 */         eac063 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", Long.valueOf(j)) + eac063.doubleValue());
/*     */       }
/*     */       
/* 148 */       if (saveDTO.getEae007().intValue() >= 201101) {
/* 149 */         eac063 = Double.valueOf(Arith.round(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(saveDTO.getEae007().intValue(), now_time.intValue())), 2) + eac063.doubleValue());
/* 150 */       } else if (saveDTO.getEae007().intValue() < 201101) {
/* 151 */         eac063 = Double.valueOf(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(201101, now_time.intValue())) + eac063.doubleValue());
/*     */       } 
/* 153 */       saveDTO.setEac063(eac063);
/* 154 */       saveDTO.setAae030(enterbenefitpatchInfoDTO.getEae030());
/* 155 */       saveDTO.setAae031(enterbenefitpatchInfoDTO.getEae031());
/* 156 */       saveDTO.setEic019(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz289().toString());
/* 157 */       saveDTO.setEic020(Long.valueOf(enterbenefitpatchInfoDTO.getEic020().longValue() * 12L));
/* 158 */       saveDTO.setEic022(Long.valueOf(enterbenefitpatchInfoDTO.getEic020().longValue() * 12L));
/*     */       
/* 160 */       bs.setSaveDTO(saveDTO);
/*     */ 
/*     */       
/* 163 */       List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/* 164 */       BenefitConfirmItemDTO bendto = new BenefitConfirmItemDTO();
/* 165 */       bendto.setAaz308(aaz308);
/* 166 */       bendto.setAaa036("131010");
/* 167 */       bendto.setAae019(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/* 168 */       items.add(bendto);
/*     */       
/* 170 */       BenefitConfirmItemDTO bendto1 = new BenefitConfirmItemDTO();
/* 171 */       bendto1.setAaz308(aaz308);
/* 172 */       bendto1.setAaa036("139806");
/* 173 */       bendto1.setAae019(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym())));
/* 174 */       items.add(bendto1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 180 */       bs.setItems(items);
/* 181 */       bs.save();
/*     */ 
/*     */       
/* 184 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 185 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */       
/* 187 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 188 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 189 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 190 */       onceBenefitDTO.setEae003("13");
/* 191 */       onceBenefitDTO.setAaz001(saveDTO.getAaz001());
/* 192 */       onceBenefitDTO.setEac046(saveDTO.getEac063());
/* 193 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */       
/* 197 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */       
/* 200 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 201 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 202 */       onceBenefitItemDTO.setAaa036("131010");
/* 203 */       onceBenefitItemDTO.setAae019(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", (new SysCal()).getPjym())));
/* 204 */       onceBenefitItemDTO.setAae041(Long.valueOf(saveDTO.getEae007().longValue()));
/* 205 */       onceBenefitItemDTO.setAae042(null);
/* 206 */       onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(saveDTO.getEae007().intValue(), now_time.intValue())));
/* 207 */       Double eac063_1 = Double.valueOf(0.0D);
/* 208 */       for (int k = saveDTO.getEae007().intValue(); k < now_time.intValue(); k = DateUtil.addMonths(k, 1)) {
/* 209 */         eac063_1 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("73", Long.valueOf(k)) + eac063_1.doubleValue());
/*     */       }
/* 211 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(eac063_1.doubleValue(), 2)));
/* 212 */       onceBenefitList.add(onceBenefitItemDTO);
/* 213 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 216 */       OnceBenefitItemDTO onceBenefitItemDTO2 = new OnceBenefitItemDTO();
/* 217 */       onceBenefitItemDTO2.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 218 */       onceBenefitItemDTO2.setAaa036("139806");
/* 219 */       onceBenefitItemDTO2.setAae019(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym())));
/*     */       
/* 221 */       if (saveDTO.getEae007().intValue() >= 201101) {
/* 222 */         onceBenefitItemDTO2.setAae041(Long.valueOf(saveDTO.getEae007().intValue()));
/* 223 */         eac063_1 = Double.valueOf(Arith.round(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(saveDTO.getEae007().intValue(), now_time.intValue())), 2) + eac063_1.doubleValue());
/* 224 */         onceBenefitItemDTO2.setEac062(Long.valueOf(DateUtil.monthsBetween(saveDTO.getEae007().intValue(), now_time.intValue())));
/* 225 */       } else if (saveDTO.getEae007().intValue() < 201101) {
/* 226 */         onceBenefitItemDTO2.setAae041(Long.valueOf(201101L));
/* 227 */         eac063_1 = Double.valueOf(Arith.mul((new YearPolicyParaBS()).getYearPolicyPara("81", (new SysCal()).getPjym()), DateUtil.monthsBetween(201101, now_time.intValue())) + eac063_1.doubleValue());
/* 228 */         onceBenefitItemDTO2.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*     */       } 
/*     */       
/* 231 */       onceBenefitItemDTO2.setEac063(Double.valueOf(Arith.round(eac063_1.doubleValue(), 2)));
/* 232 */       onceBenefitItemDTO2.setAae042(null);
/* 233 */       onceBenefitList.add(onceBenefitItemDTO2);
/*     */ 
/*     */       
/* 236 */       onceBenefitEventBS.save();
/*     */       
/*     */       try {
/* 239 */         ygbs.jfjlbanli(ygdto);
/* 240 */       } catch (Exception e) {
/* 241 */         throw new AppException(e.getMessage());
/*     */       } 
/*     */     } 
/*     */     
/* 245 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 258 */     YgDTO ygdto = new YgDTO();
/* 259 */     ygdto.setAaa121("F13");
/*     */     
/* 261 */     ygdto.setFunctionid("7af1aeaae29c2cce43927b5b3e96a03b");
/* 262 */     ygdto.setSyncStatus("I");
/* 263 */     ygdto.setSystemid("003");
/* 264 */     ygdto.setFromdata("0");
/* 265 */     ygdto.setEae024("0");
/* 266 */     YgBS ygbs = new YgBS();
/*     */     
/* 268 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, ygdto, ygbs));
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
/* 326 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitpatch\EnterbenefitpatchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
