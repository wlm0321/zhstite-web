/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class IncumbencyBenefitTerminateBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   private BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  33 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  38 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
/*     */   }
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  42 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  46 */     this.benefitChangeDTO = benefitChangeDTO;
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
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     String hql = "from Ict1 ic where ic.aac001=:aac001 and ic.aae140=:aae140";
/*  61 */     Query query = sess.createQuery(hql);
/*  62 */     query.setLong("aac001", aac001.longValue());
/*  63 */     query.setString("aae140", "13");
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
/*     */   public BenefitTerminateDTO calculateBenefit(BenefitChangedDTO benefitChangedDTO) throws AppException {
/*  83 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/*  90 */       trans = sess.beginTransaction();
/*     */ 
/*     */       
/*  93 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */       
/*  96 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(benefitChangedDTO.getAaz159());
/*  97 */       if (list == null || list.isEmpty()) {
/*  98 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熶繚鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 102 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 104 */       double eic007 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 105 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac027().doubleValue());
/* 106 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac029().doubleValue());
/*     */       
/* 108 */       double eic007s = Arith.add(statAccountMaintainDTO.getAae259().doubleValue(), statAccountMaintainDTO.getAae260().doubleValue());
/* 109 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae263().doubleValue());
/* 110 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae265().doubleValue());
/*     */ 
/*     */       
/* 113 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007, eic007s), 2)));
/*     */ 
/*     */       
/* 116 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*     */ 
/*     */       
/* 119 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(eic007, 2)));
/*     */     }
/* 121 */     catch (Exception e) {
/* 122 */       if (e instanceof AppException) {
/* 123 */         throw (AppException)e;
/*     */       }
/* 125 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 128 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 131 */     return benefitTerminateDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 147 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 150 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 151 */       proc.setLong(1, aac001.longValue());
/* 152 */       proc.setLong(2, aaz159.longValue());
/* 153 */       proc.setLong(3, eac061.longValue());
/* 154 */       proc.setString(4, "2");
/* 155 */       proc.execute();
/* 156 */     } catch (Exception e) {
/* 157 */       if (e instanceof AppException) {
/* 158 */         throw (AppException)e;
/*     */       }
/* 160 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 171 */     Acd7 acd7 = new Acd7();
/* 172 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/* 173 */     sess.save(acd7);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 181 */     Ac72 ac72 = new Ac72();
/* 182 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 183 */     sess.save(ac72);
/*     */     
/* 185 */     Ac73Id id = null;
/* 186 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 189 */     if (this.benefitTerminateSaveDTO.getEac060().equals("500302")) {
/* 190 */       if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 191 */         id = new Ac73Id();
/* 192 */         id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 193 */         id.setAaa036("130009");
/* 194 */         ac73 = new Ac73();
/* 195 */         ac73.setId(id);
/* 196 */         ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 197 */         sess.save(ac73);
/*     */       }
/*     */     
/* 200 */     } else if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 201 */       id = new Ac73Id();
/* 202 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 203 */       id.setAaa036("130004");
/* 204 */       ac73 = new Ac73();
/* 205 */       ac73.setId(id);
/* 206 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 207 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */     
/* 211 */     if (this.benefitTerminateSaveDTO.getEic007s().doubleValue() != 0.0D) {
/* 212 */       id = new Ac73Id();
/* 213 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 214 */       id.setAaa036("130008");
/* 215 */       ac73 = new Ac73();
/* 216 */       ac73.setId(id);
/* 217 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007s());
/* 218 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 221 */     sess.flush();
/*     */ 
/*     */     
/* 224 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getEac061());
/*     */     
/* 226 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 231 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 233 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 234 */     this.benefitTerminateSaveDTO = new BenefitTerminateDTO();
/*     */     
/* 236 */     BeanUtil.propertyCopy(ac72, this.benefitTerminateSaveDTO);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\IncumbencyBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
