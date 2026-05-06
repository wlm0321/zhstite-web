/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitterminateBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireBenefitTerminateBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate.SuburRetireTerminateFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class RetireBenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  54 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  55 */     benefitTerminateBS.checkJoinInsurance(aac001);
/*     */     
/*  57 */     return benefitTerminateBS.loadBasicMessage(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long aaz159, Long eac061) throws AppException {
/*  71 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  72 */     benefitChangedDTO.setAac001(aac001);
/*  73 */     benefitChangedDTO.setAaz159(aaz159);
/*  74 */     benefitChangedDTO.setEac061(eac061);
/*     */     
/*  76 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/*  77 */     return benefitTerminateBS.calculateBenefit(benefitChangedDTO);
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
/*     */   public Long save(SuburRetireTerminateFormDTO benefitTerminateFormDTO) throws AppException {
/*  93 */     String aaa121 = "T20004";
/*  94 */     if (benefitTerminateFormDTO.getEac060().equals("800318")) {
/*  95 */       aaa121 = "T20050";
/*     */     }
/*  97 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*     */     
/*  99 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */ 
/*     */     
/* 102 */     SysCal syscal = new SysCal();
/*     */     
/* 104 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 106 */     if ("800314".equals(benefitTerminateFormDTO.getEac060())) {
/* 107 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 108 */       queryKc51.setLong("aac001", benefitTerminateFormDTO.getAac001().longValue());
/* 109 */       List<Kc51> kc51List = queryKc51.list();
/* 110 */       if (kc51List.size() > 0) {
/* 111 */         ((Kc51)kc51List.get(0)).setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/* 112 */         ((Kc51)kc51List.get(0)).setAae013("灞呮皯鍏昏€佹浜＄粓姝竴娆℃€ф敮浠樼粓姝?);
/* 113 */         ((Kc51)kc51List.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */         ((Kc51)kc51List.get(0)).setAae036(HBUtil.getSysdate());
/* 115 */         sess.update(kc51List.get(0));
/* 116 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 122 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 123 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 125 */     benefitChangeDTO.setAaz308(aaz308);
/* 126 */     benefitChangeDTO.setAaz002(aaz002);
/* 127 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 128 */     benefitChangeDTO.setEae003("12");
/* 129 */     benefitChangeDTO.setEac059("6003");
/*     */     
/* 131 */     RetireBenefitTerminateBS benefitTerminateBS = new RetireBenefitTerminateBS();
/* 132 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 135 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 136 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/*     */     
/* 138 */     benefitTerminateSaveDTO.setEic006(benefitTerminateFormDTO.getXcysycxbtye());
/*     */ 
/*     */     
/* 141 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 142 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 143 */     benefitTerminateSaveDTO.setAae002(syscal.getPyym());
/* 144 */     benefitTerminateSaveDTO.setAae140("12");
/* 145 */     benefitTerminateSaveDTO.setEac070("2");
/*     */     
/* 147 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */     
/* 150 */     benefitTerminateBS.save();
/*     */ 
/*     */ 
/*     */     
/* 154 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*     */     
/* 156 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 158 */     BenefitItemDTO benefitItemDTO = null;
/* 159 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*     */     
/* 161 */     if (benefitTerminateFormDTO.getEic007().doubleValue() != 0.0D) {
/* 162 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 163 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*     */ 
/*     */       
/* 166 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 167 */         onceBenefitItemDTO.setAaa036("122000");
/* 168 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 169 */         onceBenefitItemDTO.setAaa036("120006");
/*     */       } else {
/* 171 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/*     */ 
/*     */       
/* 175 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/* 176 */       onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/* 177 */       onceBenefitItemDTO.setAae019(benefitTerminateFormDTO.getEic007());
/* 178 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 179 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 180 */       onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/* 181 */       onceBenefitItemDTO.setEac063(benefitTerminateFormDTO.getEic007());
/* 182 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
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
/* 220 */     if (benefitTerminateFormDTO.getEic015().doubleValue() != 0.0D) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 225 */       OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 226 */       onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/*     */       
/* 228 */       if (benefitTerminateFormDTO.getAac013().equals("3")) {
/* 229 */         onceBenefitItemDTO_old.setAaa036("122001");
/* 230 */       } else if (benefitTerminateFormDTO.getAac013().equals("2")) {
/* 231 */         onceBenefitItemDTO_old.setAaa036("121920");
/*     */       } else {
/* 233 */         throw new AppException("璇ヤ汉鎴风睄鎬ц川鍑洪敊锛岃鍏堜慨鏀癸紒锛?);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 239 */       onceBenefitItemDTO_old.setAaa037("鎵ｅ噺鍏昏€侀噾");
/* 240 */       onceBenefitItemDTO_old.setAae019(benefitTerminateFormDTO.getEic015());
/* 241 */       onceBenefitItemDTO_old.setAae041(syscal.getPjym());
/* 242 */       onceBenefitItemDTO_old.setAae042(syscal.getPjym());
/* 243 */       onceBenefitItemDTO_old.setEac062(Long.valueOf(1L));
/* 244 */       onceBenefitItemDTO_old.setEac063(benefitTerminateFormDTO.getEic015());
/* 245 */       onceBenefitList.add(onceBenefitItemDTO_old);
/*     */     } 
/*     */ 
/*     */     
/* 249 */     if (benefitTerminateFormDTO.getXcysycxbtye().doubleValue() != 0.0D) {
/*     */       
/* 251 */       OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/* 252 */       onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/*     */       
/* 254 */       onceBenefitItemDTO_old.setAaa036("129998");
/* 255 */       onceBenefitItemDTO_old.setAaa037("涔℃潙鍖荤敓涓€娆℃€цˉ鍔╀綑棰濋€€鍥?);
/* 256 */       onceBenefitItemDTO_old.setAae019(benefitTerminateFormDTO.getXcysycxbtye());
/* 257 */       onceBenefitItemDTO_old.setAae041(syscal.getPjym());
/* 258 */       onceBenefitItemDTO_old.setAae042(syscal.getPjym());
/* 259 */       onceBenefitItemDTO_old.setEac062(Long.valueOf(1L));
/* 260 */       onceBenefitItemDTO_old.setEac063(benefitTerminateFormDTO.getXcysycxbtye());
/* 261 */       onceBenefitList.add(onceBenefitItemDTO_old);
/*     */     } 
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
/* 274 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 275 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 277 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 278 */     BeanUtil.propertyCopy(benefitTerminateSaveDTO, onceBenefitDTO);
/* 279 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 280 */     onceBenefitDTO.setEae003(benefitTerminateSaveDTO.getAae140());
/* 281 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 282 */     onceBenefitEventBS.save();
/*     */     
/* 284 */     AuditManager.addAudit(aaz002);
/* 285 */     PrintManager.addBillPrint("JX02010067", "", "YWRZID " + aaz002, true, 1);
/* 286 */     PrintManager.addBillPrint("JX02010079", "", "YWRZID " + aaz002, true, 1);
/*     */ 
/*     */     
/* 289 */     return aaz002;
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
/* 302 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 333 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */     
/* 335 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> findOther(Long aac001) throws AppException {
/* 345 */     BenefitterminateBS bs = new BenefitterminateBS();
/* 346 */     return bs.findOther(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) {
/* 353 */     return BankAccountPublic.getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\retirebenefitterminate\RetireBenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
