/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitTerminateDTO;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IncumbencyBenefitTerminateBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   private BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  31 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  36 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
/*     */   }
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  40 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  44 */     this.benefitChangeDTO = benefitChangeDTO;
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
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  58 */     String hql = "from Ict1 ic where ic.aac001=:aac001 and ic.aae140=:aae140";
/*  59 */     Query query = sess.createQuery(hql);
/*  60 */     query.setLong("aac001", aac001.longValue());
/*  61 */     query.setString("aae140", "15");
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
/*  81 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/*  88 */       trans = sess.beginTransaction();
/*     */ 
/*     */       
/*  91 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */       
/*  94 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(benefitChangedDTO.getAaz159());
/*  95 */       if (list == null || list.isEmpty()) {
/*  96 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熷湴娴佽浆鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 100 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 102 */       double eic007 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 103 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac027().doubleValue());
/* 104 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac029().doubleValue());
/*     */       
/* 106 */       double eic007s = Arith.add(statAccountMaintainDTO.getAae259().doubleValue(), statAccountMaintainDTO.getAae260().doubleValue());
/* 107 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae263().doubleValue());
/* 108 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae265().doubleValue());
/*     */ 
/*     */       
/* 111 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007, eic007s), 2)));
/*     */ 
/*     */       
/* 114 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*     */ 
/*     */       
/* 117 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(eic007, 2)));
/*     */     }
/* 119 */     catch (Exception e) {
/* 120 */       if (e instanceof AppException) {
/* 121 */         throw (AppException)e;
/*     */       }
/* 123 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 126 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 129 */     return benefitTerminateDTO;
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
/* 145 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 148 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 149 */       proc.setLong(1, aac001.longValue());
/* 150 */       proc.setLong(2, aaz159.longValue());
/* 151 */       proc.setLong(3, eac061.longValue());
/* 152 */       proc.setString(4, "2");
/* 153 */       proc.execute();
/* 154 */     } catch (Exception e) {
/* 155 */       if (e instanceof AppException) {
/* 156 */         throw (AppException)e;
/*     */       }
/* 158 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 165 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 168 */     Acd7 acd7 = new Acd7();
/* 169 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/* 170 */     sess.save(acd7);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     Ac72 ac72 = new Ac72();
/* 179 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 180 */     sess.save(ac72);
/*     */     
/* 182 */     Ac73Id id = null;
/* 183 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 186 */     if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 187 */       id = new Ac73Id();
/* 188 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 189 */       id.setAaa036("150004");
/* 190 */       ac73 = new Ac73();
/* 191 */       ac73.setId(id);
/* 192 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 193 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 196 */     if (this.benefitTerminateSaveDTO.getEic007s().doubleValue() != 0.0D) {
/* 197 */       id = new Ac73Id();
/* 198 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 199 */       id.setAaa036("150008");
/* 200 */       ac73 = new Ac73();
/* 201 */       ac73.setId(id);
/* 202 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007s());
/* 203 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 206 */     sess.flush();
/*     */ 
/*     */     
/* 209 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getEac061());
/*     */     
/* 211 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 216 */     HBSession sess = HBUtil.getHBSession();
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\IncumbencyBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
