/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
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
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IncumbencyBenefitTerminateBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   private BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  39 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  44 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
/*     */   }
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  48 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  52 */     this.benefitChangeDTO = benefitChangeDTO;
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
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  66 */     String hql = "from Ict1 ic where ic.aac001=:aac001";
/*  67 */     Query query = sess.createQuery(hql);
/*  68 */     query.setLong("aac001", aac001.longValue());
/*  69 */     Ict1 ict1 = (Ict1)query.uniqueResult();
/*     */     
/*  71 */     if (ict1 != null) {
/*  72 */       throw new AppException("宸茬粡鍔炵悊杩囧煄涔″眳姘戝吇鑰佺粓姝㈡敮浠橈紒");
/*     */     }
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
/*     */   public BenefitTerminateDTO calculateBenefit(BenefitChangedDTO benefitChangedDTO) throws AppException {
/*  88 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/*  95 */       trans = sess.beginTransaction();
/*     */ 
/*     */       
/*  98 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getAaz159s(), benefitChangedDTO.getEac061(), "2");
/*     */ 
/*     */       
/* 101 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount(benefitChangedDTO.getAaz159());
/* 102 */       if (list == null || list.isEmpty()) {
/* 103 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */       }
/*     */ 
/*     */       
/* 107 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*     */       
/* 109 */       double eic007 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/* 110 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac027().doubleValue());
/* 111 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac029().doubleValue());
/*     */       
/* 113 */       double eic007s = Arith.add(statAccountMaintainDTO.getAae259().doubleValue(), statAccountMaintainDTO.getAae260().doubleValue());
/* 114 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae263().doubleValue());
/* 115 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae265().doubleValue());
/*     */ 
/*     */       
/* 118 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007, eic007s), 2)));
/*     */ 
/*     */       
/* 121 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*     */ 
/*     */       
/* 124 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(eic007, 2)));
/*     */     }
/* 126 */     catch (Exception e) {
/* 127 */       if (e instanceof AppException) {
/* 128 */         throw (AppException)e;
/*     */       }
/* 130 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 133 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 136 */     return benefitTerminateDTO;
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
/*     */   public SuburbiaAccountDTO calcBenefit(BenefitChangedDTO benefitChangedDTO) throws AppException {
/* 151 */     SuburbiaAccountDTO accountDTO = new SuburbiaAccountDTO();
/* 152 */     BenefitPublicBS bs = new BenefitPublicBS();
/* 153 */     HBSession sess = HBUtil.getHBSession();
/* 154 */     HBTransaction trans = null;
/*     */     try {
/* 156 */       trans = sess.beginTransaction();
/*     */       
/* 158 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getAaz159s(), benefitChangedDTO.getEac061(), "2");
/* 159 */       accountDTO = BenefitPublicBS.getIncumbencySuburbiaAccount(benefitChangedDTO.getAaz159(), benefitChangedDTO.getAaz159s());
/* 160 */     } catch (Exception e) {
/* 161 */       if (e instanceof AppException) {
/* 162 */         throw (AppException)e;
/*     */       }
/* 164 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 167 */       if (trans != null) trans.rollback(); 
/*     */     } 
/* 169 */     return accountDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long aaz159s, Long eac038, String eac040) throws AppException {
/* 185 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 188 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountMain(?,?,?,?,?) }");
/* 189 */       proc.setLong(1, aac001.longValue());
/* 190 */       proc.setLong(2, aaz159.longValue());
/* 191 */       proc.setLong(3, aaz159s.longValue());
/* 192 */       proc.setLong(4, eac038.longValue());
/* 193 */       proc.setString(5, "2");
/* 194 */       proc.execute();
/* 195 */     } catch (Exception e) {
/* 196 */       if (e instanceof AppException) {
/* 197 */         throw (AppException)e;
/*     */       }
/* 199 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 210 */     Acd7 acd7 = new Acd7();
/* 211 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/* 212 */     sess.save(acd7);
/*     */ 
/*     */     
/* 215 */     Ict1 ict1 = new Ict1();
/* 216 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ict1);
/* 217 */     sess.save(ict1);
/*     */ 
/*     */     
/* 220 */     Ac72 ac72 = new Ac72();
/* 221 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 222 */     sess.save(ac72);
/*     */     
/* 224 */     Ac73Id id = null;
/* 225 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 228 */     if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 229 */       id = new Ac73Id();
/* 230 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 231 */       id.setAaa036("120004");
/* 232 */       ac73 = new Ac73();
/* 233 */       ac73.setId(id);
/* 234 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 235 */       sess.save(ac73);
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
/* 248 */     sess.flush();
/*     */ 
/*     */     
/* 251 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getAaz159s(), this.benefitTerminateSaveDTO.getEac061(), "12");
/*     */     
/* 253 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 258 */     HBSession sess = HBUtil.getHBSession();
/* 259 */     Ict1 ict1 = (Ict1)sess.load(Ict1.class, aaz308);
/* 260 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 261 */     this.benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 262 */     BeanUtil.propertyCopy(ict1, this.benefitTerminateSaveDTO);
/* 263 */     BeanUtil.propertyCopy(ac72, this.benefitTerminateSaveDTO);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\IncumbencyBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
