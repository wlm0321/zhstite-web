/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica2Id;
/*     */ import com.insigma.siis.local.common.EnumArea;
/*     */ import com.insigma.siis.local.common.UserArea;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitPublicBS
/*     */ {
/*     */   public void createElementInfo(Long aac001, Long aaz002, Long aae042) throws AppException {
/*  40 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/*  41 */     query_ac02.setLong("aac001", aac001.longValue());
/*  42 */     query_ac02.setString("aae140", "10");
/*  43 */     List<Ac02> list_ac02 = query_ac02.list();
/*  44 */     if (list_ac02.size() > 0) {
/*  45 */       Ac02 ac02 = list_ac02.get(0);
/*  46 */       List<OldAgeElementDTO> list = (new OldAgeElementBS()).newElementInfo(aac001, ac02.getAaz159(), aae042);
/*  47 */       if (!list.isEmpty()) {
/*  48 */         HBSession sess = HBUtil.getHBSession();
/*     */         
/*  50 */         List<Ic13> ic13Lst = sess.createQuery("from Ic13 t where t.id.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  51 */         for (int j = 0; j < ic13Lst.size(); j++) {
/*  52 */           sess.delete(ic13Lst.get(j));
/*     */         }
/*  54 */         sess.flush();
/*     */         
/*  56 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA2");
/*  57 */         for (OldAgeElementDTO dto : list) {
/*  58 */           Ica2 ica2 = new Ica2();
/*  59 */           BeanUtil.propertyCopy(dto, ica2);
/*  60 */           Ica2Id id1 = new Ica2Id();
/*  61 */           BeanUtil.propertyCopy(dto, id1);
/*  62 */           ica2.setAaz002(aaz002);
/*  63 */           id1.setAaz308(aaz308);
/*  64 */           ica2.setId(id1);
/*  65 */           sess.save(ica2);
/*     */           
/*  67 */           Ic13 ic13 = new Ic13();
/*  68 */           Ic13Id id = new Ic13Id();
/*  69 */           BeanUtil.propertyCopy(dto, ic13);
/*  70 */           BeanUtil.propertyCopy(dto, id);
/*  71 */           ic13.setId(id);
/*  72 */           sess.save(ic13);
/*     */         } 
/*  74 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculatePsAccount(Long aac001, Long aaz159, Long aaz159s, Long eac038, String eac040) throws AppException {
/*  82 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/*  84 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountMain(?,?,?,?,?) }");
/*  85 */       proc.setLong(1, aac001.longValue());
/*  86 */       proc.setLong(2, aaz159.longValue());
/*  87 */       proc.setLong(3, aaz159s.longValue());
/*  88 */       proc.setLong(4, eac038.longValue());
/*  89 */       proc.setString(5, eac040);
/*  90 */       proc.execute();
/*  91 */     } catch (Exception e) {
/*  92 */       if (e instanceof AppException) {
/*  93 */         throw (AppException)e;
/*     */       }
/*  95 */       throw new AppException("涓汉甯愭埛缁撴伅澶辫触", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculateRtAccount(Long aac001, Long aaz159, Long eac061) throws AppException {
/* 103 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 105 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculateRtAccount(?,?,?,?) }");
/* 106 */       proc.setLong(1, aac001.longValue());
/* 107 */       proc.setLong(2, aaz159.longValue());
/* 108 */       proc.setLong(3, eac061.longValue());
/* 109 */       proc.setString(4, "2");
/* 110 */       proc.execute();
/* 111 */     } catch (Exception e) {
/* 112 */       if (e instanceof AppException) {
/* 113 */         throw (AppException)e;
/*     */       }
/* 115 */       throw new AppException("閫€浼戜汉鍛樹釜浜鸿处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SuburbiaAccountDTO getIncumbencySuburbiaAccount(Long aaz159, Long aaz159s) throws AppException {
/* 122 */     SuburbiaAccountDTO dto = new SuburbiaAccountDTO();
/*     */     
/* 124 */     List<StatAccountMaintainDTO> list = PersonnelCollectBS.getIncumbencyPersonnelAccount(aaz159);
/* 125 */     List<StatAccountMaintainDTO> list1 = PersonnelCollectBS.getIncumbencyPersonnelAccount(aaz159s);
/* 126 */     if (list == null || list.isEmpty() || list1 == null || list1.isEmpty()) {
/* 127 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*     */     }
/*     */     
/* 130 */     StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/* 131 */     StatAccountMaintainDTO statAccountMaintainDTO1 = list1.get(0);
/* 132 */     double eic006 = Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2);
/* 133 */     double eic005 = Arith.add(Arith.add(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 
/* 134 */           statAccountMaintainDTO.getEac027().doubleValue()), statAccountMaintainDTO.getEac029().doubleValue());
/*     */     
/* 136 */     double eic005_1 = Arith.add(Arith.add(Arith.add(statAccountMaintainDTO1.getEac028().doubleValue(), statAccountMaintainDTO1.getEac030().doubleValue()), 
/* 137 */           0.0D), 0.0D);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     dto.setAic165(Double.valueOf(Arith.round(eic005, 2)));
/*     */ 
/*     */     
/* 145 */     if (Arith.add(eic005_1, eic005) == 0.0D) {
/* 146 */       dto.setAic167(new Double(0.0D));
/*     */     } else {
/* 148 */       dto.setAic167(Double.valueOf(Arith.div(eic005, Arith.add(eic005_1, eic005), 4)));
/*     */     } 
/*     */     
/* 151 */     statAccountMaintainDTO = list1.get(0);
/* 152 */     dto.setEnc003(Double.valueOf(Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2)));
/* 153 */     dto.setEnc005(Double.valueOf(Arith.round(Arith.add(statAccountMaintainDTO.getEac027().doubleValue(), statAccountMaintainDTO.getEac029().doubleValue()), 2)));
/*     */     
/* 155 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SuburbiaAccountDTO getRetireSuburbiaAccount(Long aaz159) throws AppException {
/* 161 */     SuburbiaAccountDTO dto = new SuburbiaAccountDTO();
/*     */     
/* 163 */     List<RetirePersonnelAccountDTO> list = PersonnelCollectBS.getRetirePersonnelAccount(aaz159);
/* 164 */     if (list == null || list.isEmpty()) {
/* 165 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€侀€€浼戣处鎴蜂俊鎭紒");
/*     */     }
/*     */     
/* 168 */     RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/* 169 */     double aic202 = Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/* 170 */           Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2);
/*     */     
/* 172 */     dto.setAic165(Double.valueOf(Arith.round(aic202, 2)));
/*     */     
/* 174 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SuburbiaAccountDTO getArmyIncumbencySuburbiaAccount(Long aaz159, Long aac022) throws AppException {
/* 181 */     SuburbiaAccountDTO dto = new SuburbiaAccountDTO();
/* 182 */     double localavg = (new YearPolicyParaBS()).getYearPolicyPara("76", (new SysCal()).getPyym());
/* 183 */     double year = Math.ceil(Arith.div(aac022.longValue(), 12.0D));
/*     */     
/* 185 */     dto.setEnc002(Double.valueOf(Arith.round(Arith.mul(Arith.mul(localavg, 0.08D), year), 2)));
/* 186 */     dto.setEnc004(Double.valueOf(Arith.round(Arith.mul(Arith.mul(localavg, 0.015D), year), 2)));
/* 187 */     dto.setEnc006(Double.valueOf(Arith.round(Arith.mul(Arith.mul(localavg, 0.015D), year), 2)));
/*     */     
/* 189 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isUserArea(Long aaz001) throws AppException {
/* 195 */     if (aaz001 == null) {
/* 196 */       throw new AppException("浼犲叆鍗曚綅涓虹┖,涓嶈兘鍒ゆ柇");
/*     */     }
/*     */     
/* 199 */     HBSession sess = HBUtil.getHBSession();
/* 200 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 201 */     Query query = sess.createQuery(hql);
/* 202 */     query.setLong("aaz001", aaz001.longValue());
/* 203 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 204 */     if (ab01 == null) {
/* 205 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 207 */     String eab009 = ab01.getEab009();
/* 208 */     String eab030 = ab01.getEab030();
/*     */     
/* 210 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 211 */     query = sess.createQuery(hql);
/* 212 */     query.setLong("aaz001", aaz001.longValue());
/* 213 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 214 */     if (ae10 == null) {
/* 215 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 217 */     String aab301 = ae10.getAab301();
/* 218 */     boolean flag = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 229 */     hql = "from Aa10 a where a.aaa100='AAA111' and a.aaa105 like '%" + username + "%'";
/* 230 */     query = sess.createQuery(hql);
/* 231 */     List<Aa10> list_aa10 = query.list();
/*     */     
/* 233 */     if (list_aa10.isEmpty()) {
/* 234 */       return true;
/*     */     }
/* 236 */     Aa10 aa10 = list_aa10.get(0);
/* 237 */     String aaa102 = aa10.getAaa102();
/* 238 */     hql = "from Ab03 a where a.aaz312='AAA111' and a.aaz001=:aaz001";
/* 239 */     query = sess.createQuery(hql);
/* 240 */     query.setLong("aaz001", aaz001.longValue());
/* 241 */     if (aaa102.equals("ALL")) {
/* 242 */       return true;
/*     */     }
/* 244 */     List<Ab03> list = query.list();
/* 245 */     if (!list.isEmpty()) {
/* 246 */       Ab03 ab03 = list.get(0);
/*     */       
/* 248 */       if (aaa102.equals(ab03.getAaz313())) {
/* 249 */         return true;
/*     */       }
/* 251 */       hql = "from Aa10 a where a.aaa100='AAA111' and a.aaa102='" + ab03.getAaz313() + "'";
/* 252 */       query = sess.createQuery(hql);
/* 253 */       aa10 = query.list().get(0);
/* 254 */       throw new AppException("璇ュ崟浣嶄负锛? + aa10.getAaa103() + "涓撶鍗曚綅");
/*     */     } 
/*     */     
/* 257 */     if (aab301 != null && !aab301.equals("")) {
/* 258 */       flag = UserArea.isUserArea(EnumArea.AAB301, aab301);
/*     */     }
/* 260 */     if (eab009 != null && !eab009.equals("")) {
/* 261 */       flag = UserArea.isUserArea(EnumArea.EAB009, eab009);
/*     */     }
/* 263 */     if (eab030 != null && !eab030.equals("")) {
/* 264 */       flag = UserArea.isUserArea(EnumArea.EAB030, eab030);
/*     */     }
/*     */ 
/*     */     
/* 268 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isUserAreaSYYL(Long aaz001) throws AppException {
/* 279 */     if (aaz001 == null) {
/* 280 */       throw new AppException("浼犲叆鍗曚綅涓虹┖,涓嶈兘鍒ゆ柇");
/*     */     }
/*     */     
/* 283 */     HBSession sess = HBUtil.getHBSession();
/* 284 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 285 */     Query query = sess.createQuery(hql);
/* 286 */     query.setLong("aaz001", aaz001.longValue());
/* 287 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 288 */     if (ab01 == null) {
/* 289 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 291 */     String eab009 = ab01.getEab009();
/* 292 */     String eab030 = ab01.getEab030();
/*     */     
/* 294 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 295 */     query = sess.createQuery(hql);
/* 296 */     query.setLong("aaz001", aaz001.longValue());
/* 297 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 298 */     if (ae10 == null) {
/* 299 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 301 */     String aab301 = ae10.getAab301();
/*     */     
/* 303 */     boolean flag = true;
/*     */ 
/*     */     
/* 306 */     String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 307 */     hql = "from Aa10 a where a.aaa100='AAA111' and a.aaa105 like '%" + username + "%'";
/* 308 */     query = sess.createQuery(hql);
/* 309 */     List<Aa10> list_aa10 = query.list();
/*     */     
/* 311 */     if (list_aa10.isEmpty()) {
/* 312 */       return false;
/*     */     }
/* 314 */     Aa10 aa10 = list_aa10.get(0);
/*     */     
/* 316 */     String aaa102 = aa10.getAaa102();
/*     */     
/* 318 */     hql = "from Aa10 a where a.aaa100='AAA112' and a.aaa102='" + aab301 + "'";
/* 319 */     query = sess.createQuery(hql);
/* 320 */     List<Aa10> list = query.list();
/* 321 */     if (!list.isEmpty()) {
/* 322 */       aa10 = list.get(0);
/* 323 */       if (aaa102.equals("ALL")) {
/* 324 */         return true;
/*     */       }
/* 326 */       if (aaa102.equals(aa10.getAaa105())) {
/* 327 */         return true;
/*     */       }
/*     */       
/* 330 */       hql = "from Aa10 a where a.aaa100='AAA111' and a.aaa102='" + aa10.getAaa105() + "'";
/* 331 */       query = sess.createQuery(hql);
/* 332 */       aa10 = query.list().get(0);
/* 333 */       throw new AppException("璇ュ崟浣嶄负锛? + aa10.getAaa103() + "涓撶鍗曚綅");
/*     */     } 
/*     */     
/* 336 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\BenefitPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
