/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransToSuburbiaDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.entity.Acd9;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LandtransToSuburbiaBS
/*     */   implements IEvent
/*     */ {
/*     */   private LandtransToSuburbiaDTO landtransToSuburbiaDTO;
/*     */   
/*     */   public Object save() throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     Acd9 acd9 = new Acd9();
/*  48 */     BeanUtil.propertyCopy(this.landtransToSuburbiaDTO, acd9);
/*  49 */     sess.save(acd9);
/*  50 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Acd9 acd9 = (Acd9)sess.load(Acd9.class, aaz308);
/*  56 */     this.landtransToSuburbiaDTO = new LandtransToSuburbiaDTO();
/*  57 */     BeanUtil.propertyCopy(acd9, this.landtransToSuburbiaDTO);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     String hql = "from Ac02 a where a.aaz159=:aaz159";
/*  64 */     Query query = sess.createQuery(hql);
/*  65 */     query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/*  66 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/*  67 */     ac02.setAae140("12");
/*     */     
/*  69 */     sess.update(ac02);
/*     */     
/*  71 */     hql = "from Ac20 a where a.aaz159=:aaz159";
/*  72 */     query = sess.createQuery(hql);
/*  73 */     query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/*  74 */     List<Ac20> list_ac20 = query.list();
/*  75 */     for (Ac20 ac20 : list_ac20) {
/*  76 */       ac20.setAae140("12");
/*  77 */       ac20.setAae030(Long.valueOf(this.landtransToSuburbiaDTO.getEac061().longValue() * 100L + 1L));
/*  78 */       ac20.setAaz001(this.landtransToSuburbiaDTO.getAaz001());
/*  79 */       sess.update(ac20);
/*     */     } 
/*     */     
/*  82 */     hql = "from Ac43 a where a.aaz159=:aaz159";
/*  83 */     query = sess.createQuery(hql);
/*  84 */     query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/*  85 */     List<Ac43> list_ac43 = query.list();
/*  86 */     for (Ac43 ac43 : list_ac43) {
/*  87 */       ac43.setAae140("12");
/*  88 */       sess.update(ac43);
/*     */     } 
/*     */     
/*  91 */     hql = "from Ic53 a where a.aaz159=:aaz159";
/*  92 */     query = sess.createQuery(hql);
/*  93 */     query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/*  94 */     List<Ic53> list_ic53 = query.list();
/*  95 */     for (Ic53 ic53 : list_ic53) {
/*  96 */       ic53.setAaa119("12");
/*  97 */       sess.update(ic53);
/*     */     } 
/*     */     
/* 100 */     hql = "from Ic02 a where a.aaz159=:aaz159";
/* 101 */     query = sess.createQuery(hql);
/* 102 */     query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/* 103 */     List<Ic02> list_ic02 = query.list();
/* 104 */     for (Ic02 ic02 : list_ic02) {
/* 105 */       ic02.setAaa119("12");
/* 106 */       sess.update(ic02);
/*     */     } 
/* 108 */     sess.flush();
/*     */     
/* 110 */     if (this.landtransToSuburbiaDTO.getEac070().equals("2")) {
/*     */       
/* 112 */       hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003='15'";
/* 113 */       query = sess.createQuery(hql);
/* 114 */       query.setLong("aac001", this.landtransToSuburbiaDTO.getAac001().longValue());
/* 115 */       Ac60 ac60 = (Ac60)query.uniqueResult();
/* 116 */       if (ac60 == null) {
/* 117 */         throw new AppException("娌℃湁閫€浼戝熀纭€妗ｆ锛?);
/*     */       }
/* 119 */       Ac60 ac60_new = new Ac60();
/* 120 */       BeanUtil.propertyCopy(ac60, ac60_new);
/* 121 */       sess.delete(ac60);
/* 122 */       sess.flush();
/*     */       
/* 124 */       Ac60Id ac60id = new Ac60Id();
/* 125 */       ac60id.setEae003("12");
/* 126 */       ac60id.setAac001(this.landtransToSuburbiaDTO.getAac001());
/* 127 */       ac60_new.setId(ac60id);
/* 128 */       ac60_new.setEae007(this.landtransToSuburbiaDTO.getEac061());
/* 129 */       ac60_new.setAaz001(this.landtransToSuburbiaDTO.getAaz001());
/* 130 */       sess.save(ac60_new);
/*     */ 
/*     */ 
/*     */       
/* 134 */       hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='15'";
/* 135 */       query = sess.createQuery(hql);
/* 136 */       query.setLong("aac001", this.landtransToSuburbiaDTO.getAac001().longValue());
/* 137 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/* 138 */       if (ic10 == null) {
/* 139 */         throw new AppException("娌℃湁閫€浼戞。妗堬紒");
/*     */       }
/* 141 */       Ic10 ic10_new = new Ic10();
/* 142 */       BeanUtil.propertyCopy(ic10, ic10_new);
/* 143 */       sess.delete(ic10);
/* 144 */       sess.flush();
/*     */       
/* 146 */       Ic10Id ic10id = new Ic10Id();
/* 147 */       ic10id.setAae140("12");
/* 148 */       ic10id.setAac001(this.landtransToSuburbiaDTO.getAac001());
/* 149 */       ic10_new.setId(ic10id);
/* 150 */       sess.save(ic10_new);
/*     */ 
/*     */       
/* 153 */       hql = "from Ic12 a where a.aaz159=:aaz159";
/* 154 */       query = sess.createQuery(hql);
/* 155 */       query.setLong("aaz159", this.landtransToSuburbiaDTO.getAaz159().longValue());
/* 156 */       List<Ic12> list_ic12 = query.list();
/* 157 */       for (Ic12 ic12 : list_ic12) {
/* 158 */         ic12.setAae140("12");
/* 159 */         sess.update(ic12);
/*     */       } 
/* 161 */       sess.flush();
/*     */ 
/*     */       
/* 164 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15') order by ac.aaa036 desc";
/* 165 */       query = sess.createQuery(hql);
/* 166 */       query.setLong("aac001", this.landtransToSuburbiaDTO.getAac001().longValue());
/* 167 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 169 */       double temp = 0.0D;
/* 170 */       for (Ac61 ac61 : list_ac61) {
/* 171 */         if (ac61.getAaa036().equals("150002")) {
/* 172 */           ac61.setAaa036("120002");
/* 173 */           ac61.setAae041(this.landtransToSuburbiaDTO.getEac061());
/* 174 */           temp = ac61.getAae019().doubleValue();
/* 175 */           sess.update(ac61);
/* 176 */           sess.flush(); continue;
/* 177 */         }  if (ac61.getAaa036().equals("150001")) {
/* 178 */           ac61.setAaa036("120001");
/* 179 */           ac61.setAae041(this.landtransToSuburbiaDTO.getEac061());
/* 180 */           ac61.setAae019(Double.valueOf(Arith.round(Arith.sub((new YearPolicyParaBS()).getYearPolicyPara("15", (new SysCal()).getPyym()), temp), 1)));
/* 181 */           sess.update(ac61);
/* 182 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 187 */       if (this.landtransToSuburbiaDTO.getEzz001().longValue() != 0L && this.landtransToSuburbiaDTO.getEzz002().doubleValue() != 0.0D) {
/* 188 */         SysCal sysCal = new SysCal();
/* 189 */         int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */         
/* 192 */         Long aae041 = Long.valueOf(date);
/* 193 */         Long aae042 = Long.valueOf(DateUtil.addMonths(date, this.landtransToSuburbiaDTO.getEzz001().intValue() - 1));
/* 194 */         Ac61 ac61 = new Ac61();
/* 195 */         ac61.setAaa036("120010");
/* 196 */         ac61.setAac001(this.landtransToSuburbiaDTO.getAac001());
/* 197 */         ac61.setAae019(Double.valueOf(-Arith.div(this.landtransToSuburbiaDTO.getEzz002().doubleValue(), this.landtransToSuburbiaDTO.getEzz001().longValue())));
/* 198 */         ac61.setAae041(aae041);
/* 199 */         ac61.setAae042(aae042);
/* 200 */         Long aaz179 = Long.valueOf(HBUtil.getSequence("SQ_AAZ179"));
/* 201 */         ac61.setAaz179(aaz179);
/* 202 */         sess.save(ac61);
/*     */       } 
/* 204 */       sess.flush();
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
/*     */   public LandtransToSuburbiaDTO loadBasicInfo(Long aac001) throws AppException {
/* 219 */     LandtransToSuburbiaDTO landtransInfo = new LandtransToSuburbiaDTO();
/* 220 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 222 */     Query query = sess.createQuery("from Acd9 a, Aa50 b where a.aaz308=b.aaz308 and b.aae016='0' and a.aac001=:aac001 and a.eac059='7004'");
/* 223 */     query.setLong("aac001", aac001.longValue());
/* 224 */     if (!query.list().isEmpty()) {
/* 225 */       throw new AppException("璇ヤ汉鍛樺凡鍋氳繃鍦熷湴娴佽浆杞煄涔″眳姘戝吇鑰佺敵璇?杩樻湭瀹℃牳!");
/*     */     }
/* 227 */     query = sess
/* 228 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='15' and a.aac008='1'");
/* 229 */     query.setLong("aac001", aac001.longValue());
/* 230 */     List<Ac02> list_Ac02 = query.list();
/* 231 */     if (list_Ac02.isEmpty()) {
/* 232 */       throw new AppException("璇ヤ汉鍛樻湭鍙傚姞鍦熷湴娴佽浆鍏昏€佷繚闄╋紒");
/*     */     }
/* 234 */     if (list_Ac02.size() > 1) {
/* 235 */       throw new AppException("璇ヤ汉鍛樺弬鍔犱簡涓嶆涓€涓湡鍦版祦杞吇鑰佷繚闄╋紒");
/*     */     }
/* 237 */     Ac02 ac02 = list_Ac02.get(0);
/* 238 */     query = sess
/* 239 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz159=:aaz159");
/* 240 */     query.setLong("aac001", aac001.longValue());
/* 241 */     query.setLong("aaz159", ac02.getAaz159().longValue());
/* 242 */     List<Ac20> list_Ac20 = query.list();
/* 243 */     if (list_Ac20.isEmpty()) {
/* 244 */       throw new AppException("鏈壘鍒扮浉鍏冲崟浣嶄俊鎭紒");
/*     */     }
/* 246 */     if (list_Ac20.size() > 1) {
/* 247 */       throw new AppException("鎵惧埌澶氭潯鐩稿叧鍗曚綅淇℃伅锛?);
/*     */     }
/* 249 */     Ac20 ac20 = list_Ac20.get(0);
/* 250 */     landtransInfo.setAac001(aac001);
/* 251 */     landtransInfo.setAaz159(ac02.getAaz159());
/* 252 */     landtransInfo.setEac070(ac02.getEac070());
/*     */     
/* 254 */     landtransInfo.setAaz001(ac20.getAaz001());
/* 255 */     landtransInfo.setAaz289(ac20.getAaz289());
/* 256 */     if (ac02.getEac070().equals("2")) {
/* 257 */       query = sess
/* 258 */         .createQuery("from Ac60 a where a.id.aac001=:aac001 and a.aaz159=:aaz159 and a.id.eae003='15' and a.aae116='0'");
/* 259 */       query.setLong("aac001", aac001.longValue());
/* 260 */       query.setLong("aaz159", ac02.getAaz159().longValue());
/* 261 */       List<Ac60> list_Ac60 = query.list();
/* 262 */       if (list_Ac60.isEmpty()) {
/* 263 */         throw new AppException("鏈壘鍒拌浜哄憳鐨勯€€浼戜俊鎭紒");
/*     */       }
/* 265 */       if (list_Ac60.size() > 1) {
/* 266 */         throw new AppException("璇ヤ汉鍛樻湁澶氭潯姝ｅ父閫€浼戜俊鎭紒");
/*     */       }
/* 268 */       Ac60 ac60 = list_Ac60.get(0);
/* 269 */       landtransInfo.setEaa007(ac60.getEae007());
/* 270 */       query = sess
/* 271 */         .createQuery("from Ac61 b where b.aac001=:aac001 and b.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')");
/* 272 */       query.setLong("aac001", aac001.longValue());
/* 273 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 275 */       List<BenefitPayQueryDTO> grid = new ArrayList<BenefitPayQueryDTO>();
/* 276 */       BenefitItemDTO benefitItemDTO = null;
/* 277 */       for (Ac61 ac61 : list_ac61) {
/* 278 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/* 279 */         BeanUtil.propertyCopy(ac61, dto);
/* 280 */         benefitItemDTO = 
/* 281 */           BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 282 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 283 */         grid.add(dto);
/*     */       } 
/* 285 */       landtransInfo.setGrid(grid);
/*     */     } 
/* 287 */     SysCal sysCal = new SysCal();
/* 288 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/* 289 */     landtransInfo.setEac061(new Long(date));
/* 290 */     return landtransInfo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LandtransToSuburbiaDTO calculateBenefit(Long aac001, Long aaz159, String eac070, Long eac061) throws AppException {
/* 296 */     LandtransToSuburbiaDTO dto = new LandtransToSuburbiaDTO();
/* 297 */     HBSession sess = HBUtil.getHBSession();
/* 298 */     HBTransaction trans = null;
/*     */ 
/*     */     
/* 301 */     try { trans = sess.beginTransaction();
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
/*     */        }
/*     */     
/* 411 */     catch (Exception e)
/* 412 */     { if (e instanceof AppException) {
/* 413 */         throw (AppException)e;
/*     */       }
/* 415 */       throw new AppException("璁＄畻寰呴亣澶辫触", e); }
/*     */     finally
/*     */     
/* 418 */     { if (trans != null)
/* 419 */         trans.rollback();  }  if (trans != null) trans.rollback();
/*     */     
/* 421 */     return dto;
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
/*     */   public void calculatePsAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 440 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 443 */       CallableStatement proc = conn
/* 444 */         .prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 445 */       proc.setLong(1, aac001.longValue());
/* 446 */       proc.setLong(2, aaz159.longValue());
/* 447 */       proc.setLong(3, eac061.longValue());
/* 448 */       proc.setString(4, "2");
/* 449 */       proc.execute();
/* 450 */     } catch (Exception e) {
/* 451 */       if (e instanceof AppException) {
/* 452 */         throw (AppException)e;
/*     */       }
/* 454 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculatePsAccountPri(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 475 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 478 */       CallableStatement proc = conn
/* 479 */         .prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountPri(?,?,?,?) }");
/* 480 */       proc.setLong(1, aac001.longValue());
/* 481 */       proc.setLong(2, aaz159.longValue());
/* 482 */       proc.setLong(3, eac061.longValue());
/* 483 */       proc.setString(4, "2");
/* 484 */       proc.execute();
/* 485 */     } catch (Exception e) {
/* 486 */       if (e instanceof AppException) {
/* 487 */         throw (AppException)e;
/*     */       }
/* 489 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public LandtransToSuburbiaDTO getLandtransToSuburbiaDTO() {
/* 495 */     return this.landtransToSuburbiaDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLandtransToSuburbiaDTO(LandtransToSuburbiaDTO landtransToSuburbiaDTO) {
/* 500 */     this.landtransToSuburbiaDTO = landtransToSuburbiaDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransToSuburbiaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
