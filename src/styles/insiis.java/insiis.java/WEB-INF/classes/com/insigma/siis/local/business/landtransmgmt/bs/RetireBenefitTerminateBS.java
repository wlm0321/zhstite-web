/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RetireBenefitTerminateBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   
/*     */   public BenefitTerminateDTO getBenefitTerminateSaveDTO() {
/*  36 */     return this.benefitTerminateSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitTerminateSaveDTO(BenefitTerminateDTO benefitTerminateSaveDTO) {
/*  41 */     this.benefitTerminateSaveDTO = benefitTerminateSaveDTO;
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  59 */     Query query = sess.createQuery(hql);
/*  60 */     query.setLong("aac001", aac001.longValue());
/*  61 */     query.setString("eae003", "15");
/*  62 */     List<Ac60> list = query.list();
/*     */     
/*  64 */     if (list.isEmpty()) {
/*  65 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡鍦版祦杞吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
/*     */     }
/*     */     
/*  68 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  71 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/*  72 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*     */     
/*  75 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  77 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/*  78 */     query = sess.createQuery(hql);
/*  79 */     query.setLong("aac001", aac001.longValue());
/*  80 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  82 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  83 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  84 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  85 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  86 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  87 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  89 */     SysCal sysCal = new SysCal();
/*     */     
/*  91 */     benefitChangedDTO.setEac061(new Long(sysCal.getPjym().intValue()));
/*     */     
/*  93 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*     */     
/*  95 */     query = sess.createQuery(hql);
/*  96 */     query.setLong("aac001", aac001.longValue());
/*  97 */     List<Ac61> list_ac61 = query.list();
/*     */     
/*  99 */     for (Ac61 ac61 : list_ac61) {
/* 100 */       if (ac61.getAaa036().equals("150001")) {
/* 101 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/* 102 */       }  if (ac61.getAaa036().equals("150002")) {
/* 103 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/* 107 */     return benefitChangedDTO;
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
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 122 */     String hql = "from Ict1 ic where ic.aac001=:aac001 and ic.aae140=:aae140";
/* 123 */     Query query = sess.createQuery(hql);
/* 124 */     query.setLong("aac001", aac001.longValue());
/* 125 */     query.setString("aae140", "15");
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
/* 145 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/* 152 */       trans = sess.beginTransaction();
/*     */ 
/*     */       
/* 155 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */       
/* 158 */       List<RetirePersonnelAccountDTO> list = ArchivesCommonBS.getRetirePersonnelAccount(benefitChangedDTO.getAaz159());
/* 159 */       if (list == null || list.isEmpty()) {
/* 160 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熷湴娴佽浆鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */       }
/*     */       
/* 163 */       RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*     */       
/* 165 */       Double eic007 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 166 */               Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*     */       
/* 168 */       double eic007s = Arith.round(Arith.sub(retirePersonnelAccountDTO.getAic201().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue()), 2);
/*     */ 
/*     */       
/* 171 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007.doubleValue(), eic007s), 2)));
/*     */ 
/*     */       
/* 174 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*     */       
/* 176 */       String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='15')";
/*     */ 
/*     */ 
/*     */       
/* 180 */       Query query = sess.createQuery(hql);
/* 181 */       query.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 182 */       query.setLong("eac064", benefitChangedDTO.getEac061().longValue());
/*     */       
/* 184 */       Iterator<?> iterator = query.iterate();
/* 185 */       Double eic015 = null;
/* 186 */       if (iterator.hasNext()) {
/* 187 */         eic015 = (Double)iterator.next();
/*     */       }
/*     */ 
/*     */       
/* 191 */       benefitTerminateDTO.setEic015(eic015);
/*     */ 
/*     */       
/* 194 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.sub(eic007.doubleValue(), eic015.doubleValue()), 2)));
/*     */     }
/* 196 */     catch (Exception e) {
/* 197 */       if (e instanceof AppException) {
/* 198 */         throw (AppException)e;
/*     */       }
/* 200 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 203 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 206 */     return benefitTerminateDTO;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 221 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 224 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 225 */       proc.setLong(1, aac001.longValue());
/* 226 */       proc.setLong(2, aaz159.longValue());
/* 227 */       proc.setLong(3, eac061.longValue());
/* 228 */       proc.setString(4, "2");
/* 229 */       proc.execute();
/* 230 */     } catch (Exception e) {
/* 231 */       if (e instanceof AppException) {
/* 232 */         throw (AppException)e;
/*     */       }
/* 234 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */   public List<BenefitItemDTO> queryAnnuitiesItems(Long aac001, Long eac061) throws AppException {
/* 250 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 252 */     String hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='15') group by b.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 256 */     Query query = sess.createQuery(hql);
/* 257 */     query.setLong("aac001", aac001.longValue());
/* 258 */     query.setLong("eac064", eac061.longValue());
/*     */     
/* 260 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 262 */     BenefitItemDTO dto = null;
/* 263 */     Iterator<?> iterator = query.iterate();
/* 264 */     while (iterator.hasNext()) {
/* 265 */       dto = new BenefitItemDTO();
/* 266 */       Object[] tmp = (Object[])iterator.next();
/* 267 */       dto.setAaa036((String)tmp[0]);
/* 268 */       dto.setAaa037(((Long)tmp[1]).toString());
/* 269 */       items.add(dto);
/*     */     } 
/*     */     
/* 272 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 283 */     super.save();
/*     */     
/* 285 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 293 */     Ac72 ac72 = new Ac72();
/* 294 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 295 */     sess.save(ac72);
/*     */     
/* 297 */     Ac73Id id = null;
/* 298 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 301 */     if (this.benefitTerminateSaveDTO.getEic015().doubleValue() != 0.0D) {
/* 302 */       id = new Ac73Id();
/* 303 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 304 */       id.setAaa036("150003");
/* 305 */       ac73 = new Ac73();
/* 306 */       ac73.setId(id);
/* 307 */       double eic015 = Arith.round(Arith.mul(this.benefitTerminateSaveDTO.getEic015().doubleValue(), -1.0D), 2);
/* 308 */       ac73.setAae019(Double.valueOf(eic015));
/* 309 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 312 */     if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 313 */       id = new Ac73Id();
/* 314 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 315 */       id.setAaa036("150004");
/* 316 */       ac73 = new Ac73();
/* 317 */       ac73.setId(id);
/* 318 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 319 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 322 */     if (this.benefitTerminateSaveDTO.getEic007s().doubleValue() != 0.0D) {
/* 323 */       id = new Ac73Id();
/* 324 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 325 */       id.setAaa036("150008");
/* 326 */       ac73 = new Ac73();
/* 327 */       ac73.setId(id);
/* 328 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007s());
/* 329 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 332 */     sess.flush();
/*     */ 
/*     */     
/* 335 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getEac061());
/*     */     
/* 337 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 348 */     super.load(aaz308);
/*     */     
/* 350 */     HBSession sess = HBUtil.getHBSession();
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
/*     */   public void audit() throws AppException {
/* 367 */     super.audit();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\RetireBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
