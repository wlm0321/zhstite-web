/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbbenefitonlinepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBbeneFitOnlinePayBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac70;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ 
/*     */ public class JBbeneFitOnlinePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public String cheakState(Long aac001) {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     List<Ac70> li_ac70 = sess.createQuery("from Ac70 where aac001=" + aac001).list();
/*  40 */     if (li_ac70.size() > 0) {
/*  41 */       return "璇ヤ汉鍛樺瓨鍦ㄥ眳淇濊浆鑱屼繚";
/*     */     }
/*  43 */     List<Ea30> li_ea30 = sess.createQuery("from Ea30 where aac008='4' and aae140='12' and aac001=" + aac001).list();
/*  44 */     if (li_ea30.size() > 0) {
/*  45 */       return "璇ヤ汉鍛樺瓨鍦?21鍙锋枃灞呬繚杞拰鎶电即";
/*     */     }
/*  47 */     List<Ic05> li_ic05 = sess.createQuery("from Ic05 where aae140='12' and aac001=" + aac001).list();
/*  48 */     if (li_ic05.size() > 0) {
/*  49 */       return "璇ヤ汉鍛樺瓨鍦ㄥ眳淇濈粓姝?;
/*     */     }
/*  51 */     return "姝ｅ父";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*  60 */     return (new JBbeneFitOnlinePayBS()).getCheckPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonInsure(Long aac001, String aae140) throws AppException {
/*  70 */     (new JBbeneFitOnlinePayBS()).checkPersonInsure(aac001, aae140, "0");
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
/*     */   public BenefitCalculateDTO calculateBenefitOnline(Long aac001, String aae140, Long aae030, Long aac006, String eac044) throws AppException {
/*  84 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/*  85 */     JBbeneFitOnlinePayBS bsonline = new JBbeneFitOnlinePayBS();
/*  86 */     benefitCalculateDTO.setAac001(aac001);
/*  87 */     benefitCalculateDTO.setAae140(aae140);
/*  88 */     benefitCalculateDTO.setAae042(aae030);
/*  89 */     benefitCalculateDTO.setFlag1("0");
/*  90 */     benefitCalculateDTO = bsonline.benifitInitialization(benefitCalculateDTO);
/*  91 */     List<BenefitDTO> list_aaz159 = bsonline.calculateBenefitOnline(aac001, aae140);
/*     */     
/*  93 */     bsonline.OldAccountAccrual(list_aaz159, "2", aae030);
/*     */     
/*  95 */     bsonline.createElementInfo(aac001, aae030);
/*     */     
/*  97 */     Long aae041 = bsonline.getAae041(list_aaz159, aac001, "2");
/*  98 */     benefitCalculateDTO.setAae041(aae041);
/*     */     
/* 100 */     Double eic008 = bsonline.getEic008all(list_aaz159);
/* 101 */     benefitCalculateDTO.setEic008(eic008);
/*     */     
/* 103 */     Double eic014 = (Double)bsonline.getCalcAvgWageIndex(list_aaz159, aac001, aac006, eac044).getKey();
/* 104 */     benefitCalculateDTO.setEic014(eic014);
/*     */     
/* 106 */     KeyAndValueDTO<Double, Double> dto = bsonline.getIncumbencyPersonnelAccount(list_aaz159);
/* 107 */     benefitCalculateDTO.setEic005((Double)dto.getKey());
/* 108 */     benefitCalculateDTO.setEic006((Double)dto.getValue());
/* 109 */     if ("17".equals(aae140)) {
/* 110 */       benefitCalculateDTO.setEic007((Double)dto.getValue());
/*     */     } else {
/* 112 */       benefitCalculateDTO.setEic007((Double)dto.getKey());
/*     */     } 
/*     */     
/* 115 */     if ("12".equals(aae140)) {
/* 116 */       Double grjfzh = Double.valueOf(0.0D);
/* 117 */       grjfzh = bsonline.getIncumbencyPersonnelAccount2(aac001, "12");
/* 118 */       Double jfbtzh = Double.valueOf(0.0D);
/*     */       
/* 120 */       List<BenefitDTO> list_aaz1592 = bsonline.calculateBenefitOnline(aac001, "17");
/* 121 */       bsonline.OldAccountAccrual(list_aaz1592, "2", aae030);
/* 122 */       jfbtzh = bsonline.getIncumbencyPersonnelAccount2(aac001, "17");
/* 123 */       benefitCalculateDTO.setGrjfzh(grjfzh);
/* 124 */       benefitCalculateDTO.setJfbtzh(jfbtzh);
/*     */     } 
/*     */     
/* 127 */     return benefitCalculateDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitOncePayFormDTO benefitOncePayFormDTO) throws AppException {
/* 138 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 139 */     if (benefitOncePayFormDTO.getEac044().equals("18")) {
/* 140 */       logDto.setAaa121("T20019");
/*     */     } else {
/* 142 */       logDto.setAaa121("T20005");
/*     */     } 
/*     */     
/*     */     try {
/* 146 */       this.aaz002 = BusinessLogBS.initializeBusLog(logDto.getAaa121(), "2");
/* 147 */     } catch (Exception e) {
/* 148 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 150 */     JBbeneFitOnlinePayBS bs = new JBbeneFitOnlinePayBS(this.aaz002, benefitOncePayFormDTO);
/* 151 */     bs.save();
/* 152 */     AuditManager.addAudit(this.aaz002);
/* 153 */     PrintManager.addBillPrint("JX01010077", "", "aaz002 " + this.aaz002 + " aae133 " + benefitOncePayFormDTO.getAae133() + " eae021 " + benefitOncePayFormDTO.getEae021() + " aae136 " + benefitOncePayFormDTO.getAae136() + " aae005 " + benefitOncePayFormDTO.getAae005() + " aae008 " + benefitOncePayFormDTO.getAae008() + " aae010 " + benefitOncePayFormDTO.getAae010() + " aae009 " + benefitOncePayFormDTO.getAae009(), true, 1);
/* 154 */     PrintManager.addBillPrint("JX01010078", "", "aaz002 " + this.aaz002 + " aae133 " + benefitOncePayFormDTO.getAae133() + " eae021 " + benefitOncePayFormDTO.getEae021() + " aae136 " + benefitOncePayFormDTO.getAae136() + " aae005 " + benefitOncePayFormDTO.getAae005() + " aae008 " + benefitOncePayFormDTO.getAae008() + " aae010 " + benefitOncePayFormDTO.getAae010() + " aae009 " + benefitOncePayFormDTO.getAae009(), true, 2);
/*     */     
/* 156 */     PrintManager.addBillPrint("JX01010080", "", "aaz002 " + this.aaz002 + " aae133 " + benefitOncePayFormDTO.getAae133() + " eae021 " + benefitOncePayFormDTO.getEae021() + " aae136 " + benefitOncePayFormDTO.getAae136() + " aae005 " + benefitOncePayFormDTO.getAae005() + " aae008 " + benefitOncePayFormDTO.getAae008() + " aae010 " + benefitOncePayFormDTO.getAae010() + " aae009 " + benefitOncePayFormDTO.getAae009(), true, 3);
/*     */     
/* 158 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 165 */     JBbeneFitOnlinePayBS bs = new JBbeneFitOnlinePayBS(aaz002);
/* 166 */     bs.audit();
/* 167 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayFormDTO takeBindingBankCard(Long aac001) throws AppException {
/* 177 */     JBbeneFitOnlinePayBS bs = new JBbeneFitOnlinePayBS();
/* 178 */     return bs.takeBindingBankCard(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 187 */     return (new JBbeneFitOnlinePayBS()).getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbbenefitonlinepay\JBbeneFitOnlinePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
