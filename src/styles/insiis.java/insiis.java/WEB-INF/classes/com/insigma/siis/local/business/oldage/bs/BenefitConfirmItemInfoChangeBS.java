/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeAccountDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeLowFeeDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitConfirmItemInfoChangeBS {
/*     */   public static List<OldAgeAccountDTO> loadOldAgeAccount(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  23 */     String aac001 = null;
/*  24 */     for (CalcRuleDTO dto : iaa1Lst) {
/*  25 */       if (dto.getEia004().equals("0100")) {
/*  26 */         aac001 = dto.getEia008();
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  31 */     String aae140 = "11";
/*  32 */     Query query_ic02 = HBUtil.getHBSession().createQuery("from Ic02 a where a.aac001=" + aac001 + " and a.aaa119='11'");
/*  33 */     List<Ic02> list_ic02 = query_ic02.list();
/*  34 */     if (list_ic02.isEmpty()) {
/*  35 */       aae140 = "10";
/*     */     }
/*     */     
/*  38 */     List<OldAgeAccountDTO> items = new ArrayList<OldAgeAccountDTO>();
/*  39 */     if (aac001 != null && !aac001.trim().equals("")) {
/*  40 */       HBSession sess = HBUtil.getHBSession();
/*  41 */       CommonQueryBS query = new CommonQueryBS();
/*  42 */       query.setConnection(sess.connection());
/*  43 */       String sql = "select '' hz,a.aae001,a.aic080+a.eac012 aic020,a.aic079+a.eac013 aaa111,a.eac028+a.eac030 eac028,a.eac027+a.eac029 eac029,a.eac028+a.eac030+a.eac027+a.eac029 eac030 from ic02 a where a.aac001=" + 
/*  44 */         aac001 + " and a.aaa119='" + aae140 + "' order by a.aae001";
/*  45 */       query.setQuerySQL(sql);
/*  46 */       Vector<?> vector = query.query();
/*  47 */       Iterator<?> iterator = vector.iterator();
/*  48 */       while (iterator.hasNext()) {
/*  49 */         HashMap tmp = (HashMap)iterator.next();
/*  50 */         OldAgeAccountDTO dto = new OldAgeAccountDTO();
/*  51 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  52 */         items.add(dto);
/*     */       } 
/*     */     } 
/*  55 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<OldAgeElementDTO> loadElementItems(List<CalcRuleDTO> iaa1Lst) throws AppException {
/*  62 */     String aac001 = null;
/*  63 */     for (CalcRuleDTO dto : iaa1Lst) {
/*  64 */       if (dto.getEia004().equals("0100")) {
/*  65 */         aac001 = dto.getEia008();
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  70 */     List<OldAgeElementDTO> items = new ArrayList<OldAgeElementDTO>();
/*     */     
/*  72 */     if (aac001 != null && !aac001.trim().equals("")) {
/*  73 */       HBSession sess = HBUtil.getHBSession();
/*  74 */       CommonQueryBS query = new CommonQueryBS();
/*  75 */       query.setConnection(sess.connection());
/*  76 */       String sql = "select c.aab001,d.aab004,a.aae001,a.eac003,a.aic020,a.eae026,a.eic002,a.eic003,nvl(b.grzhlj,0) grzhlj from ic13 a,(SELECT aae001,(x.eac027+x.eac028+x.eac029+x.eac030) grzhlj FROM ic02 x,ac02 y WHERE x.aac001=" + 
/*  77 */         aac001 + " and x.aaa119='10' and x.aac001=y.aac001 and y.aae140='10' and x.aaz159=y.aaz159) b," + 
/*  78 */         "ab01 c,ae10 d " + 
/*  79 */         "WHERE a.aac001=" + aac001 + " and a.aaz001=c.aaz001 and a.aaz001=d.aaz001 and a.aae001=b.aae001(+) order by a.aae001";
/*  80 */       query.setQuerySQL(sql);
/*  81 */       Vector<?> vector = query.query();
/*  82 */       Iterator<?> iterator = vector.iterator();
/*  83 */       while (iterator.hasNext()) {
/*  84 */         HashMap tmp = (HashMap)iterator.next();
/*  85 */         OldAgeElementDTO dto = new OldAgeElementDTO();
/*  86 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  87 */         if (dto.getAab001().equals("98")) {
/*  88 */           dto.setAab001("");
/*     */         }
/*  90 */         items.add(dto);
/*     */       } 
/*     */       
/*  93 */       if (items.size() > 0) {
/*  94 */         OldAgeElementDTO dto1 = new OldAgeElementDTO();
/*  95 */         OldAgeElementDTO dto2 = new OldAgeElementDTO();
/*  96 */         OldAgeElementDTO dto3 = new OldAgeElementDTO();
/*  97 */         dto1.setAab004("1997骞村簳鍓?);
/*  98 */         dto2.setAab004("1998骞村悗");
/*  99 */         dto3.setAab004("鎬昏");
/*     */         
/* 101 */         long month97 = 0L;
/* 102 */         double jfjs97 = 0.0D;
/* 103 */         double jfzh97 = 0.0D;
/* 104 */         double jfzhbz97 = 0.0D;
/*     */         
/* 106 */         long month98 = 0L;
/* 107 */         double jfjs98 = 0.0D;
/* 108 */         double jfzh98 = 0.0D;
/* 109 */         double jfzhbz98 = 0.0D;
/*     */         
/* 111 */         long month = 0L;
/* 112 */         double jfjs = 0.0D;
/* 113 */         double jfzh = 0.0D;
/* 114 */         double jfzhbz = 0.0D;
/*     */         
/* 116 */         for (OldAgeElementDTO dto : items) {
/* 117 */           if (dto.getAae001().intValue() <= 1997) {
/* 118 */             month97 += dto.getEac003().longValue();
/* 119 */             jfjs97 += dto.getAic020().doubleValue();
/* 120 */             jfzh97 += dto.getEic003().doubleValue();
/* 121 */             jfzhbz97 += dto.getEic002().doubleValue();
/*     */           } else {
/* 123 */             month98 += dto.getEac003().longValue();
/* 124 */             jfjs98 += dto.getAic020().doubleValue();
/* 125 */             jfzh98 += dto.getEic003().doubleValue();
/* 126 */             jfzhbz98 += dto.getEic002().doubleValue();
/*     */           } 
/* 128 */           month += dto.getEac003().longValue();
/* 129 */           jfjs += dto.getAic020().doubleValue();
/* 130 */           jfzh += dto.getEic003().doubleValue();
/* 131 */           jfzhbz += dto.getEic002().doubleValue();
/*     */         } 
/*     */         
/* 134 */         dto1.setEac003(Long.valueOf(month97));
/* 135 */         dto1.setAic020(Double.valueOf(jfjs97));
/* 136 */         dto1.setEic003(Double.valueOf(jfzh97));
/* 137 */         dto1.setEic002(Double.valueOf(jfzhbz97));
/*     */         
/* 139 */         dto2.setEac003(Long.valueOf(month98));
/* 140 */         dto2.setAic020(Double.valueOf(jfjs98));
/* 141 */         dto2.setEic003(Double.valueOf(jfzh98));
/* 142 */         dto2.setEic002(Double.valueOf(jfzhbz98));
/*     */         
/* 144 */         dto3.setEac003(Long.valueOf(month));
/* 145 */         dto3.setAic020(Double.valueOf(jfjs));
/* 146 */         dto3.setEic003(Double.valueOf(jfzh));
/* 147 */         dto3.setEic002(Double.valueOf(jfzhbz));
/*     */         
/* 149 */         items.add(dto1);
/* 150 */         items.add(dto2);
/* 151 */         items.add(dto3);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 157 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<OldAgeLowFeeDTO> loadoldAgeLowFee(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 164 */     String aac001 = null;
/* 165 */     String eic071 = null;
/* 166 */     String eic016 = null;
/* 167 */     String eic017 = null;
/* 168 */     for (CalcRuleDTO dto : iaa1Lst) {
/* 169 */       if (dto.getEia004().equals("0100")) {
/* 170 */         aac001 = dto.getEia008();
/*     */       }
/* 172 */       if (dto.getEia004().equals("1004")) {
/* 173 */         eic071 = dto.getEia008();
/*     */       }
/* 175 */       if (dto.getEia004().equals("1040")) {
/* 176 */         eic016 = String.valueOf((new Long(dto.getEia008())).longValue() / 12L) + "骞? + ((new Long(dto.getEia008())).longValue() % 12L) + "鏈?;
/*     */       }
/* 178 */       if (dto.getEia004().equals("4170")) {
/* 179 */         eic017 = dto.getEia008();
/*     */       }
/*     */     } 
/*     */     
/* 183 */     List<OldAgeLowFeeDTO> items = new ArrayList<OldAgeLowFeeDTO>();
/*     */     
/* 185 */     if (eic071 != null && eic071.trim().equals("1") && aac001 != null && !aac001.trim().equals("")) {
/* 186 */       HBSession sess = HBUtil.getHBSession();
/* 187 */       CommonQueryBS query = new CommonQueryBS();
/* 188 */       query.setConnection(sess.connection());
/* 189 */       String sql = "select floor(a.aae003/100) aae001,mod(min(a.aae003),100) ksyf,mod(max(a.aae003),100) jsyf,nvl(sum(a.eac003),0) eac003 from ac43 a WHERE a.aac001=" + 
/* 190 */         aac001 + " and a.aae140='10' and a.eac002='0' and a.ezd001='10'" + 
/* 191 */         " group by floor(a.aae003/100) order by floor(a.aae003/100)";
/* 192 */       query.setQuerySQL(sql);
/* 193 */       Vector<?> vector = query.query();
/* 194 */       Iterator<?> iterator = vector.iterator();
/* 195 */       while (iterator.hasNext()) {
/* 196 */         HashMap tmp = (HashMap)iterator.next();
/* 197 */         OldAgeLowFeeDTO dto = new OldAgeLowFeeDTO();
/* 198 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 199 */         items.add(dto);
/*     */       } 
/*     */       
/* 202 */       ((OldAgeLowFeeDTO)items.get(0)).setEic016(eic016);
/* 203 */       ((OldAgeLowFeeDTO)items.get(0)).setEic017(eic017);
/*     */     } 
/*     */     
/* 206 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<CalcResultItemsDTO> calcResultItems(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 213 */     CalcResultItemsDTO dto15 = new CalcResultItemsDTO("", "琚緛鍦板啘姘戝熀鏈敓娲讳繚闅滈噾");
/* 214 */     CalcResultItemsDTO dto1 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓婁竴骞村叏鐪佸湪宀楄亴宸ユ湀骞冲潎宸ヨ祫");
/* 215 */     CalcResultItemsDTO dto2 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "骞冲潎缂磋垂宸ヨ祫鎸囨暟");
/* 216 */     CalcResultItemsDTO dto3 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 217 */     CalcResultItemsDTO dto4 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "璁″彂姣斾緥%");
/* 218 */     CalcResultItemsDTO dto5 = new CalcResultItemsDTO("鍩虹鍏昏€侀噾", "閲戦");
/* 219 */     CalcResultItemsDTO dto6 = new CalcResultItemsDTO("涓汉璐︽埛鍏昏€侀噾", "涓汉璐︽埛鍌ㄥ瓨棰?);
/* 220 */     CalcResultItemsDTO dto19 = new CalcResultItemsDTO("涓汉璐︽埛鍏昏€侀噾", "涓汉璐︽埛鍌ㄥ瓨棰?寰佸湴)");
/* 221 */     CalcResultItemsDTO dto7 = new CalcResultItemsDTO("涓汉璐︽埛鍏昏€侀噾", "闄や互璁″彂鏈堟暟");
/* 222 */     CalcResultItemsDTO dto8 = new CalcResultItemsDTO("涓汉璐︽埛鍏昏€侀噾", "閲戦");
/* 223 */     CalcResultItemsDTO dto9 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳鍓嶅钩鍧囨寚鏁?);
/* 224 */     CalcResultItemsDTO dto10 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "涓汉鎸囨暟鍖栨湀骞冲潎缂磋垂宸ヨ祫");
/* 225 */     CalcResultItemsDTO dto11 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "1997骞村簳绱Н缂磋垂骞撮檺");
/* 226 */     CalcResultItemsDTO dto12 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "姣斾緥%");
/* 227 */     CalcResultItemsDTO dto13 = new CalcResultItemsDTO("杩囨浮鎬у吇鑰侀噾", "閲戦");
/* 228 */     CalcResultItemsDTO dto14 = new CalcResultItemsDTO("", "鍩烘湰鍏昏€侀噾鍚堣");
/* 229 */     CalcResultItemsDTO dto16 = new CalcResultItemsDTO();
/* 230 */     CalcResultItemsDTO dto17 = new CalcResultItemsDTO();
/* 231 */     CalcResultItemsDTO dto18 = new CalcResultItemsDTO();
/* 232 */     CalcResultItemsDTO dto20 = new CalcResultItemsDTO("", "鏈€浣庝繚闅滅嚎");
/* 233 */     CalcResultItemsDTO dto21 = new CalcResultItemsDTO("", "宸查€€浼戝緟閬囪皟鏁?);
/* 234 */     CalcResultItemsDTO dto22 = new CalcResultItemsDTO("", "鍏昏€侀噾琛ヨ创");
/*     */     
/* 236 */     dto17.setXmzc("琛ヨ冻閲戦");
/* 237 */     dto17.setXmmc("灏侀《姣斾緥");
/* 238 */     dto17.setLbfjf("璁ゅ畾閲戦");
/* 239 */     dto17.setXbfjf("杩囨浮鎬ц皟鑺傞噾");
/* 240 */     dto17.setLlbfjf("鏍稿畾鍏昏€侀噾");
/*     */     
/* 242 */     boolean flag1 = false;
/* 243 */     boolean flag2 = false;
/* 244 */     boolean flag3 = false;
/* 245 */     boolean flag4 = false;
/* 246 */     boolean flag5 = false;
/*     */     
/* 248 */     String eic017 = null;
/* 249 */     String llbf = null;
/* 250 */     String lbf = null;
/* 251 */     String xbf = null;
/* 252 */     String eac048 = null;
/* 253 */     String tzj = null;
/* 254 */     String bzdb = null;
/*     */     
/* 256 */     for (CalcRuleDTO dto : iaa1Lst) {
/* 257 */       if (dto.getEia004().equals("1010") && dto.getEia008().equals("0")) {
/* 258 */         flag1 = true;
/*     */       }
/*     */       
/* 261 */       if (dto.getEia004().equals("1010") && dto.getEia008().equals("1")) {
/* 262 */         flag1 = true;
/* 263 */         flag2 = true;
/* 264 */         flag3 = true;
/*     */       } 
/*     */ 
/*     */       
/* 268 */       if (dto.getEia004().equals("1010") && dto.getEia008().equals("2")) {
/* 269 */         flag2 = true;
/* 270 */         flag3 = true;
/*     */       } 
/*     */ 
/*     */       
/* 274 */       if (dto.getEia004().equals("1010") && dto.getEia008().equals("3")) {
/* 275 */         flag2 = true;
/*     */       }
/*     */       
/* 278 */       if (dto.getEia004().equals("1010") && dto.getEia008().equals("4")) {
/* 279 */         flag3 = true;
/*     */       }
/*     */       
/* 282 */       if (dto.getEia004().equals("1003") && dto.getEia008().equals("1")) {
/* 283 */         flag4 = true;
/*     */       }
/*     */       
/* 286 */       if (dto.getEia004().equals("1862")) {
/* 287 */         bzdb = dto.getEia008();
/*     */       }
/* 289 */       if (dto.getEia004().equals("1870")) {
/* 290 */         tzj = dto.getEia008();
/*     */       }
/* 292 */       if (dto.getEia004().equals("4170")) {
/* 293 */         eic017 = dto.getEia008();
/*     */       }
/* 295 */       if (dto.getEia004().equals("1820")) {
/* 296 */         llbf = dto.getEia008();
/*     */       }
/* 298 */       if (dto.getEia004().equals("2020")) {
/* 299 */         lbf = dto.getEia008();
/*     */       }
/* 301 */       if (dto.getEia004().equals("3070")) {
/* 302 */         xbf = dto.getEia008();
/*     */       }
/* 304 */       if (dto.getEia004().equals("5071")) {
/* 305 */         eac048 = dto.getEia008();
/*     */       }
/*     */     } 
/*     */     
/* 309 */     for (CalcRuleDTO dto : iaa1Lst) {
/* 310 */       if (dto.getEia004().equals("0900") && dto.getEia008().equals("1")) {
/* 311 */         flag1 = false;
/* 312 */         flag2 = true;
/* 313 */         flag3 = false;
/* 314 */         flag5 = true;
/*     */         
/* 316 */         dto17.setXmzc("");
/* 317 */         dto17.setXmmc("");
/* 318 */         dto17.setXbfjf("");
/* 319 */         dto17.setLbfjf("");
/*     */       } 
/*     */     } 
/*     */     
/* 323 */     for (CalcRuleDTO dto : iaa1Lst) {
/*     */       
/* 325 */       if (flag3 && !flag1 && !flag2) {
/*     */         
/* 327 */         if (dto.getEia004().equals("1202") && !flag5) {
/* 328 */           dto17.setXmzc("");
/* 329 */           dto17.setXbfjf("绀惧尯缁煎悎琛ヨ创");
/* 330 */           dto18.setXbfjf(dto.getEia008());
/*     */         } 
/*     */         
/* 333 */         if (dto.getEia004().equals("5031") && !flag5) {
/* 334 */           dto17.setXmmc("杩囨浮鎬ц皟鑺傞噾");
/* 335 */           dto18.setXmmc(dto.getEia008());
/*     */         } 
/*     */         
/* 338 */         if (dto.getEia004().equals("5110") && !flag5) {
/* 339 */           dto17.setLbfjf("鏍稿畾鍏昏€侀噾");
/* 340 */           dto18.setLbfjf(dto.getEia008());
/*     */         } 
/*     */         
/* 343 */         if (dto.getEia004().equals("7009")) {
/* 344 */           dto17.setLlbfjf("鍙戞斁鍏昏€侀噾");
/* 345 */           dto18.setLlbfjf(dto.getEia008());
/*     */         } 
/*     */       } else {
/* 348 */         if (dto.getEia004().equals("4020") && !flag5) {
/* 349 */           dto18.setXmzc(dto.getEia008());
/*     */         }
/*     */         
/* 352 */         if (dto.getEia004().equals("4010") && !flag5) {
/* 353 */           dto18.setXmmc(dto.getEia008());
/*     */         }
/*     */         
/* 356 */         if (dto.getEia004().equals("5041") && !flag5) {
/* 357 */           dto18.setLbfjf(dto.getEia008());
/*     */         }
/*     */         
/* 360 */         if (dto.getEia004().equals("5031") && !flag5) {
/* 361 */           dto18.setXbfjf(dto.getEia008());
/*     */         }
/*     */         
/* 364 */         if (dto.getEia004().equals("7009")) {
/* 365 */           dto18.setLlbfjf(dto.getEia008());
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 373 */       if (flag1) {
/* 374 */         if (dto.getEia004().equals("1800")) {
/* 375 */           dto1.setLlbfjf(dto.getEia008());
/*     */         }
/* 377 */         if (dto.getEia004().equals("1810")) {
/* 378 */           dto4.setLlbfjf(dto.getEia008());
/*     */         }
/* 380 */         if (dto.getEia004().equals("1820")) {
/*     */           
/* 382 */           Double a = Double.valueOf(Arith.round(Arith.mul((new Double(dto.getEia008())).doubleValue(), (new Double(eic017)).doubleValue()), 2));
/* 383 */           dto5.setLlbfjf(a.toString());
/*     */         } 
/* 385 */         if (dto.getEia004().equals("1090")) {
/* 386 */           dto6.setLlbfjf(dto.getEia008());
/*     */         }
/* 388 */         if (dto.getEia004().equals("1830")) {
/* 389 */           dto7.setLlbfjf("120");
/* 390 */           dto8.setLlbfjf(dto.getEia008());
/*     */         } 
/* 392 */         if (dto.getEia004().equals("1060")) {
/* 393 */           dto9.setLlbfjf(dto.getEia008());
/*     */         }
/* 395 */         if (dto.getEia004().equals("1850")) {
/* 396 */           dto10.setLlbfjf(dto.getEia008());
/*     */         }
/* 398 */         if (dto.getEia004().equals("1071")) {
/* 399 */           dto11.setLlbfjf(dto.getEia008());
/*     */         }
/* 401 */         if (dto.getEia004().equals("1840")) {
/* 402 */           dto12.setLlbfjf(dto.getEia008());
/*     */         }
/* 404 */         if (dto.getEia004().equals("1860")) {
/* 405 */           dto13.setLlbfjf(dto.getEia008());
/*     */         }
/* 407 */         if (dto.getEia004().equals("1880")) {
/*     */           
/* 409 */           Double a = Double.valueOf(Arith.add(Arith.sub((new Double(dto.getEia008())).doubleValue(), (new Double(llbf)).doubleValue()), Arith.mul((new Double(llbf)).doubleValue(), (new Double(eic017)).doubleValue())));
/* 410 */           a = Double.valueOf(Arith.round(Arith.sub(Arith.sub(a.doubleValue(), (new Double(tzj)).doubleValue()), (new Double(bzdb)).doubleValue()), 2));
/* 411 */           dto14.setLlbfjf(a.toString());
/*     */         } 
/* 413 */         if (dto.getEia004().equals("4031")) {
/* 414 */           if (eac048.equals("1")) {
/* 415 */             dto20.setLlbfjf(dto.getEia008());
/*     */           } else {
/* 417 */             dto20.setLlbfjf("涓嶄韩鍙?);
/*     */           } 
/*     */         }
/* 420 */         if (dto.getEia004().equals("1870") && 
/* 421 */           flag1 && flag2 && flag3) {
/* 422 */           dto21.setLlbfjf(dto.getEia008());
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 427 */       if (flag2) {
/* 428 */         if (dto.getEia004().equals("2000")) {
/* 429 */           dto1.setLbfjf(dto.getEia008());
/*     */         }
/* 431 */         if (dto.getEia004().equals("2010")) {
/* 432 */           dto4.setLbfjf(dto.getEia008());
/*     */         }
/* 434 */         if (dto.getEia004().equals("2020")) {
/*     */           
/* 436 */           Double a = Double.valueOf(Arith.round(Arith.mul((new Double(dto.getEia008())).doubleValue(), (new Double(eic017)).doubleValue()), 2));
/* 437 */           dto5.setLbfjf(a.toString());
/*     */         } 
/* 439 */         if (dto.getEia004().equals("1090")) {
/* 440 */           dto6.setLbfjf(dto.getEia008());
/*     */         }
/* 442 */         if (dto.getEia004().equals("2030")) {
/* 443 */           dto7.setLbfjf("120");
/* 444 */           dto8.setLbfjf(dto.getEia008());
/*     */         } 
/* 446 */         if (dto.getEia004().equals("1060")) {
/* 447 */           dto9.setLbfjf(dto.getEia008());
/*     */         }
/* 449 */         if (dto.getEia004().equals("2050")) {
/* 450 */           dto10.setLbfjf(dto.getEia008());
/*     */         }
/* 452 */         if (dto.getEia004().equals("1071")) {
/* 453 */           dto11.setLbfjf(dto.getEia008());
/*     */         }
/* 455 */         if (dto.getEia004().equals("2040")) {
/* 456 */           dto12.setLbfjf(dto.getEia008());
/*     */         }
/* 458 */         if (dto.getEia004().equals("2060")) {
/* 459 */           dto13.setLbfjf(dto.getEia008());
/*     */         }
/* 461 */         if (dto.getEia004().equals("2070")) {
/*     */           
/* 463 */           Double a = Double.valueOf(Arith.round(Arith.add(Arith.sub((new Double(dto.getEia008())).doubleValue(), (new Double(lbf)).doubleValue()), Arith.mul((new Double(lbf)).doubleValue(), (new Double(eic017)).doubleValue())), 2));
/* 464 */           dto14.setLbfjf(a.toString());
/*     */         } 
/* 466 */         if (dto.getEia004().equals("1120")) {
/* 467 */           dto19.setLbfjf(dto.getEia008());
/*     */         }
/* 469 */         if (dto.getEia004().equals("4030")) {
/* 470 */           if (eac048.equals("1")) {
/* 471 */             dto20.setLbfjf(dto.getEia008());
/*     */           } else {
/* 473 */             dto20.setLbfjf("涓嶄韩鍙?);
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 479 */       if (flag3) {
/* 480 */         if (dto.getEia004().equals("3000")) {
/* 481 */           dto1.setXbfjf(dto.getEia008());
/*     */         }
/* 483 */         if (dto.getEia004().equals("3040")) {
/* 484 */           dto2.setXbfjf(dto.getEia008());
/*     */         }
/* 486 */         if (dto.getEia004().equals("3050")) {
/* 487 */           dto3.setXbfjf(dto.getEia008());
/*     */         }
/* 489 */         if (dto.getEia004().equals("3060")) {
/* 490 */           dto4.setXbfjf(dto.getEia008());
/*     */         }
/* 492 */         if (dto.getEia004().equals("3070")) {
/*     */           
/* 494 */           Double a = Double.valueOf(Arith.round(Arith.mul((new Double(dto.getEia008())).doubleValue(), (new Double(eic017)).doubleValue()), 2));
/* 495 */           dto5.setXbfjf(a.toString());
/*     */         } 
/* 497 */         if (dto.getEia004().equals("1090")) {
/* 498 */           dto6.setXbfjf(dto.getEia008());
/*     */         }
/* 500 */         if (dto.getEia004().equals("3080")) {
/* 501 */           dto7.setXbfjf(dto.getEia008());
/*     */         }
/* 503 */         if (dto.getEia004().equals("3090")) {
/* 504 */           dto8.setXbfjf(dto.getEia008());
/*     */         }
/* 506 */         if (dto.getEia004().equals("3101")) {
/* 507 */           dto9.setXbfjf(dto.getEia008());
/*     */         }
/* 509 */         if (dto.getEia004().equals("3110")) {
/* 510 */           dto10.setXbfjf(dto.getEia008());
/*     */         }
/* 512 */         if (dto.getEia004().equals("1075")) {
/* 513 */           dto11.setXbfjf(dto.getEia008());
/*     */         }
/* 515 */         if (dto.getEia004().equals("3100")) {
/* 516 */           dto12.setXbfjf(dto.getEia008());
/*     */         }
/* 518 */         if (dto.getEia004().equals("3120")) {
/* 519 */           dto13.setXbfjf(dto.getEia008());
/*     */         }
/* 521 */         if (dto.getEia004().equals("1201")) {
/* 522 */           dto22.setXbfjf(dto.getEia008());
/*     */         }
/* 524 */         if (dto.getEia004().equals("3130")) {
/*     */           
/* 526 */           Double a = Double.valueOf(Arith.round(Arith.add(Arith.sub((new Double(dto.getEia008())).doubleValue(), (new Double(xbf)).doubleValue()), Arith.mul((new Double(xbf)).doubleValue(), (new Double(eic017)).doubleValue())), 2));
/* 527 */           dto14.setXbfjf(a.toString());
/*     */         } 
/* 529 */         if (dto.getEia004().equals("3051")) {
/* 530 */           dto15.setXbfjf(dto.getEia008());
/*     */         }
/* 532 */         if (dto.getEia004().equals("4030")) {
/* 533 */           if (eac048.equals("1")) {
/* 534 */             dto20.setXbfjf(dto.getEia008()); continue;
/*     */           } 
/* 536 */           dto20.setXbfjf("涓嶄韩鍙?);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 542 */     List<CalcResultItemsDTO> items = new ArrayList<CalcResultItemsDTO>();
/* 543 */     if (flag4) {
/* 544 */       items.add(dto15);
/*     */     }
/* 546 */     items.add(dto1);
/* 547 */     items.add(dto2);
/* 548 */     items.add(dto3);
/* 549 */     items.add(dto4);
/* 550 */     items.add(dto5);
/* 551 */     items.add(dto6);
/* 552 */     if (flag4) {
/* 553 */       items.add(dto19);
/*     */     }
/* 555 */     items.add(dto7);
/* 556 */     items.add(dto8);
/* 557 */     items.add(dto9);
/* 558 */     items.add(dto10);
/* 559 */     items.add(dto11);
/* 560 */     items.add(dto12);
/* 561 */     items.add(dto13);
/* 562 */     if (flag1 && flag2 && flag3) {
/* 563 */       items.add(dto21);
/*     */     }
/* 565 */     if (flag3 && !flag1 && !flag2) {
/* 566 */       items.add(dto22);
/*     */     }
/* 568 */     items.add(dto14);
/* 569 */     items.add(dto20);
/* 570 */     items.add(dto16);
/*     */     
/* 572 */     items.add(dto17);
/* 573 */     items.add(dto18);
/*     */ 
/*     */     
/* 576 */     return items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitConfirmItemInfoChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
