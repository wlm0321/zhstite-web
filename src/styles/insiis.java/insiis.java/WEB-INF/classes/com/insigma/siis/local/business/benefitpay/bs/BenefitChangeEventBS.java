/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CalculateBenefitDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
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
/*     */ public class BenefitChangeEventBS
/*     */   implements IEvent
/*     */ {
/*     */   BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitConfirmDTO calculateBenefit(CalculateBenefitDTO calculateBenefitDTO) throws AppException {
/*  43 */     BenefitConfirmDTO benefitConfirmDTO = new BenefitConfirmDTO();
/*     */     
/*  45 */     benefitConfirmDTO.setEac046(Double.valueOf("0.00"));
/*     */     
/*  47 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/*  49 */     Double localavg = null;
/*     */     
/*  51 */     OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*     */     
/*  53 */     localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("01", Long.valueOf(calculateBenefitDTO.getEac061())));
/*  54 */     benefitConfirmDTO.setLocalavg(localavg);
/*  55 */     if (calculateBenefitDTO.getEac060().equals("300302")) {
/*  56 */       onceBenefitItemDTO.setAaa036("300102");
/*     */ 
/*     */       
/*  59 */       onceBenefitItemDTO.setAae019(Double.valueOf(Arith.round(Arith.div(localavg.doubleValue(), 2.0D), 2)));
/*  60 */       benefitConfirmDTO.setEac046(onceBenefitItemDTO.getAae019());
/*     */     } 
/*     */     
/*  63 */     benefitConfirmDTO.setEic015(Double.valueOf("0.00"));
/*     */     
/*  65 */     return benefitConfirmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Acd7 acd7 = new Acd7();
/*  76 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/*  77 */     sess.save(acd7);
/*     */ 
/*     */     
/*  80 */     String eac059 = acd7.getEac059();
/*  81 */     if (!acd7.getEae003().equals("20") && (eac059.equals("1002") || eac059.equals("2002") || eac059.equals("3002") || eac059.equals("4002") || eac059.equals("5002") || eac059.equals("6002") || eac059.equals("7002") || eac059.equals("9002"))) {
/*  82 */       SysCal syscal = new SysCal();
/*  83 */       if (acd7.getEac061().longValue() <= syscal.getPjym().longValue()) {
/*  84 */         Long aaz308 = BusinessLogBS.initializeBusEvent(acd7.getAaz002(), "ACD1");
/*     */         
/*  86 */         List<FixBenefitItemDTO> fbiList = BenefitPayBS.retrieveFixBenefitItemsWithout(acd7.getAac001(), acd7.getEae003());
/*  87 */         List<OnceBenefitItemDTO> obiList = new ArrayList<OnceBenefitItemDTO>();
/*  88 */         for (int i = 0; i < fbiList.size(); i++) {
/*  89 */           FixBenefitItemDTO fbiDTO = fbiList.get(i);
/*  90 */           OnceBenefitItemDTO obiDTO = new OnceBenefitItemDTO();
/*  91 */           obiDTO.setAaz308(aaz308);
/*  92 */           obiDTO.setAaa036(fbiDTO.getAaa036());
/*  93 */           obiDTO.setAae019(fbiDTO.getAae019());
/*  94 */           obiDTO.setAae041(acd7.getEac061());
/*  95 */           obiDTO.setAae042(null);
/*  96 */           obiList.add(obiDTO);
/*     */         } 
/*  98 */         Double eac046 = BenefitPayBS.calcOnceBenefit(acd7.getAac001(), obiList);
/*     */         
/* 100 */         Ac60Id id = new Ac60Id();
/* 101 */         id.setAac001(acd7.getAac001());
/* 102 */         id.setEae003(acd7.getEae003());
/* 103 */         Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 104 */         OnceBenefitDTO obDTO = new OnceBenefitDTO();
/* 105 */         BeanUtil.propertyCopy(ac60, obDTO);
/* 106 */         obDTO.setAaz308(aaz308);
/* 107 */         obDTO.setAaz002(acd7.getAaz002());
/* 108 */         obDTO.setAae002(acd7.getAae002());
/* 109 */         obDTO.setAac001(acd7.getAac001());
/* 110 */         obDTO.setEae003(acd7.getEae003());
/* 111 */         obDTO.setEac046(eac046);
/* 112 */         obDTO.setAae013(acd7.getAae013());
/*     */         
/* 114 */         OnceBenefitEventBS obeBS = new OnceBenefitEventBS();
/* 115 */         obeBS.setOnceBenefitDTO(obDTO);
/* 116 */         obeBS.setItems(obiList);
/* 117 */         obeBS.save();
/*     */       } 
/*     */     } 
/* 120 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     Acd7 acd7 = (Acd7)sess.load(Acd7.class, aaz308);
/* 132 */     this.benefitChangeDTO = new BenefitChangeDTO();
/* 133 */     BeanUtil.propertyCopy(acd7, this.benefitChangeDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 143 */     String eac059 = this.benefitChangeDTO.getEac059();
/* 144 */     String aae116 = null;
/*     */     
/* 146 */     if (eac059.equals("1001") || eac059.equals("2001") || eac059.equals("3001") || eac059.equals("4001") || eac059.equals("5001") || eac059.equals("6001") || eac059.equals("7001") || eac059.equals("9001")) {
/* 147 */       aae116 = "1";
/*     */     }
/* 149 */     else if (eac059.equals("1002") || eac059.equals("2002") || eac059.equals("3002") || eac059.equals("4002") || eac059.equals("5002") || eac059.equals("6002") || eac059.equals("7002") || eac059.equals("8002") || eac059.equals("9002")) {
/* 150 */       aae116 = "0";
/*     */     }
/* 152 */     else if (eac059.equals("1003") || eac059.equals("2003") || eac059.equals("3003") || eac059.equals("4003") || eac059.equals("5003") || eac059.equals("6003") || eac059.equals("7003") || eac059.equals("9003")) {
/* 153 */       aae116 = "2";
/*     */     } else {
/* 155 */       throw new AppException("鏈煡鍙樺姩绫诲瀷");
/*     */     } 
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     Ac60Id id = new Ac60Id();
/* 159 */     id.setAac001(this.benefitChangeDTO.getAac001());
/* 160 */     id.setEae003(this.benefitChangeDTO.getEae003());
/* 161 */     Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 162 */     ac60.setAae116(aae116);
/* 163 */     sess.update(ac60);
/*     */ 
/*     */     
/* 166 */     if (eac059.equals("1002") || eac059.equals("2002") || eac059.equals("3002") || eac059.equals("4002") || eac059.equals("5002") || eac059.equals("6002") || eac059.equals("7002") || eac059.equals("8002") || eac059.equals("9002")) {
/* 167 */       List<Acd1> acd1List = sess.createQuery("from Acd1 a where a.aaz002=" + this.benefitChangeDTO.getAaz002() + " and a.aac001=" + this.benefitChangeDTO.getAac001()).list();
/* 168 */       for (int i = 0; i < acd1List.size(); i++) {
/* 169 */         OnceBenefitEventBS obeBS = new OnceBenefitEventBS();
/* 170 */         obeBS.load(((Acd1)acd1List.get(i)).getAaz308());
/* 171 */         obeBS.audit();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/* 177 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/* 181 */     this.benefitChangeDTO = benefitChangeDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\BenefitChangeEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
