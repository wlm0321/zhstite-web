/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BenefitTerminateDTO;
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
/*  61 */     query.setString("eae003", "13");
/*  62 */     List<Ac60> list = query.list();
/*     */     
/*  64 */     if (list.isEmpty()) {
/*  65 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡淇濋€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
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
/*  77 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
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
/*  93 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/*     */     
/*  95 */     query = sess.createQuery(hql);
/*  96 */     query.setLong("aac001", aac001.longValue());
/*  97 */     List<Ac61> list_ac61 = query.list();
/*     */     
/*  99 */     for (Ac61 ac61 : list_ac61) {
/* 100 */       if (ac61.getAaa036().equals("130001")) {
/* 101 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/* 102 */       }  if (ac61.getAaa036().equals("130002")) {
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
/*     */   
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/* 121 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 123 */     String hql = "from Ict1 ic where ic.aac001=:aac001 and ic.aae140=:aae140";
/* 124 */     Query query = sess.createQuery(hql);
/* 125 */     query.setLong("aac001", aac001.longValue());
/* 126 */     query.setString("aae140", "13");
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
/* 146 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*     */     
/* 148 */     HBSession sess = HBUtil.getHBSession();
/* 149 */     HBTransaction trans = null;
/*     */ 
/*     */     
/*     */     try {
/* 153 */       trans = sess.beginTransaction();
/*     */ 
/*     */       
/* 156 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getEac061());
/*     */ 
/*     */       
/* 159 */       List<RetirePersonnelAccountDTO> list = ArchivesCommonBS.getRetirePersonnelAccount(benefitChangedDTO.getAaz159());
/* 160 */       if (list == null || list.isEmpty()) {
/* 161 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍦熶繚鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */       }
/*     */       
/* 164 */       RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*     */       
/* 166 */       Double eic007 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 167 */               Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*     */       
/* 169 */       double eic007s = Arith.round(Arith.sub(retirePersonnelAccountDTO.getAic201().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue()), 2);
/*     */ 
/*     */       
/* 172 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007.doubleValue(), eic007s), 2)));
/*     */ 
/*     */       
/* 175 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*     */       
/* 177 */       String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='13')";
/*     */ 
/*     */ 
/*     */       
/* 181 */       Query query = sess.createQuery(hql);
/* 182 */       query.setLong("aac001", benefitChangedDTO.getAac001().longValue());
/* 183 */       query.setLong("eac064", benefitChangedDTO.getEac061().longValue());
/*     */       
/* 185 */       Iterator<?> iterator = query.iterate();
/* 186 */       Double eic015 = null;
/* 187 */       if (iterator.hasNext()) {
/* 188 */         eic015 = (Double)iterator.next();
/*     */       }
/*     */ 
/*     */       
/* 192 */       benefitTerminateDTO.setEic015(eic015);
/*     */ 
/*     */       
/* 195 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(Arith.sub(eic007.doubleValue(), eic015.doubleValue()), 2)));
/*     */     }
/* 197 */     catch (Exception e) {
/* 198 */       if (e instanceof AppException) {
/* 199 */         throw (AppException)e;
/*     */       }
/* 201 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*     */     } finally {
/*     */       
/* 204 */       if (trans != null) trans.rollback();
/*     */     
/*     */     } 
/* 207 */     return benefitTerminateDTO;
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
/* 222 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 225 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 226 */       proc.setLong(1, aac001.longValue());
/* 227 */       proc.setLong(2, aaz159.longValue());
/* 228 */       proc.setLong(3, eac061.longValue());
/* 229 */       proc.setString(4, "2");
/* 230 */       proc.execute();
/* 231 */     } catch (Exception e) {
/* 232 */       if (e instanceof AppException) {
/* 233 */         throw (AppException)e;
/*     */       }
/* 235 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/* 251 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 258 */     String hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140='13') group by b.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 262 */     Query query = sess.createQuery(hql);
/* 263 */     query.setLong("aac001", aac001.longValue());
/* 264 */     query.setLong("eac064", eac061.longValue());
/*     */     
/* 266 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 268 */     BenefitItemDTO dto = null;
/* 269 */     Iterator<?> iterator = query.iterate();
/* 270 */     while (iterator.hasNext()) {
/* 271 */       dto = new BenefitItemDTO();
/* 272 */       Object[] tmp = (Object[])iterator.next();
/* 273 */       dto.setAaa036((String)tmp[0]);
/* 274 */       dto.setAaa037(((Long)tmp[1]).toString());
/* 275 */       items.add(dto);
/*     */     } 
/*     */     
/* 278 */     return items;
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
/*     */   public Object save() throws AppException {
/* 290 */     super.save();
/*     */     
/* 292 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 300 */     Ac72 ac72 = new Ac72();
/* 301 */     BeanUtil.propertyCopy(this.benefitTerminateSaveDTO, ac72);
/* 302 */     sess.save(ac72);
/*     */     
/* 304 */     Ac73Id id = null;
/* 305 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 308 */     if (this.benefitTerminateSaveDTO.getEic015().doubleValue() != 0.0D) {
/* 309 */       id = new Ac73Id();
/* 310 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 311 */       id.setAaa036("130003");
/* 312 */       ac73 = new Ac73();
/* 313 */       ac73.setId(id);
/* 314 */       double eic015 = Arith.round(Arith.mul(this.benefitTerminateSaveDTO.getEic015().doubleValue(), -1.0D), 2);
/* 315 */       ac73.setAae019(Double.valueOf(eic015));
/* 316 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 319 */     if (this.benefitTerminateSaveDTO.getEac060().equals("500302")) {
/* 320 */       if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 321 */         id = new Ac73Id();
/* 322 */         id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 323 */         id.setAaa036("130009");
/* 324 */         ac73 = new Ac73();
/* 325 */         ac73.setId(id);
/* 326 */         ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 327 */         sess.save(ac73);
/*     */       }
/*     */     
/* 330 */     } else if (this.benefitTerminateSaveDTO.getEic007().doubleValue() != 0.0D) {
/* 331 */       id = new Ac73Id();
/* 332 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 333 */       id.setAaa036("130004");
/* 334 */       ac73 = new Ac73();
/* 335 */       ac73.setId(id);
/* 336 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007());
/* 337 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 342 */     if (this.benefitTerminateSaveDTO.getEic007s().doubleValue() != 0.0D) {
/* 343 */       id = new Ac73Id();
/* 344 */       id.setAaz308(this.benefitTerminateSaveDTO.getAaz308());
/* 345 */       id.setAaa036("130008");
/* 346 */       ac73 = new Ac73();
/* 347 */       ac73.setId(id);
/* 348 */       ac73.setAae019(this.benefitTerminateSaveDTO.getEic007s());
/* 349 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 352 */     sess.flush();
/*     */ 
/*     */     
/* 355 */     calculatePsAccount(this.benefitTerminateSaveDTO.getAac001(), this.benefitTerminateSaveDTO.getAaz159(), this.benefitTerminateSaveDTO.getEac061());
/*     */     
/* 357 */     return null;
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
/* 368 */     super.load(aaz308);
/*     */     
/* 370 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 372 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 373 */     this.benefitTerminateSaveDTO = new BenefitTerminateDTO();
/*     */     
/* 375 */     BeanUtil.propertyCopy(ac72, this.benefitTerminateSaveDTO);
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
/*     */   public void audit() throws AppException {
/* 387 */     super.audit();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\RetireBenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
