/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civiladmin.entity.Kc61;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.TreatInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.YWSL;
/*     */ import com.insigma.siis.local.util.Arith;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedInfotBS
/*     */ {
/*     */   public static MedInfoDTO retrieveMedInfo(Long aac001, String eae020, String aae031) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  42 */     MedInfoDTO miDTO = new MedInfoDTO();
/*     */     
/*  44 */     miDTO = getLatestQualification(aac001, eae020, aae031);
/*  45 */     String eae020s = miDTO.getEae020s();
/*  46 */     String dylb = miDTO.getAkc021_key();
/*  47 */     String ybxz = miDTO.getEae020();
/*  48 */     Long aae031_a = miDTO.getAae031();
/*     */     
/*  50 */     List<Kc40> kc40List = sess.createQuery(
/*  51 */         "from Kc40 a where a.aac001=:aac001 and a.eae020 in " + eae020s + 
/*  52 */         " and a.aae001=" + miDTO.getAae001()).setLong(
/*  53 */         "aac001", aac001.longValue()).list();
/*  54 */     if (kc40List.size() > 0) {
/*  55 */       Double ekc099 = Double.valueOf(0.0D);
/*  56 */       Long akc200 = Long.valueOf(0L);
/*  57 */       Double ekc105 = Double.valueOf(0.0D);
/*  58 */       Double ekc096 = Double.valueOf(0.0D);
/*  59 */       Double ekb003 = Double.valueOf(0.0D);
/*  60 */       Double ekb011 = Double.valueOf(0.0D);
/*  61 */       Double ekb012 = Double.valueOf(0.0D);
/*  62 */       Double ekc017 = Double.valueOf(0.0D);
/*  63 */       Double ekc103 = Double.valueOf(0.0D);
/*  64 */       Double ekc107 = Double.valueOf(0.0D);
/*  65 */       Double zytcljzf = Double.valueOf(0.0D);
/*  66 */       Double ekb007 = Double.valueOf(0.0D);
/*  67 */       Double ljmzjz = Double.valueOf(0.0D);
/*     */       
/*  69 */       Double ekc041 = Double.valueOf(0.0D);
/*  70 */       Double lrdbbxjshj = Double.valueOf(0.0D);
/*     */ 
/*     */ 
/*     */       
/*  74 */       Double ekb017 = Double.valueOf(0.0D);
/*  75 */       Double ekc109 = Double.valueOf(0.0D);
/*  76 */       Double mztcsyed = Double.valueOf(0.0D);
/*  77 */       Double mxbtcsyed = Double.valueOf(0.0D);
/*  78 */       Double jmmztcsyxe = Double.valueOf(0.0D);
/*  79 */       Double jmmxbtcsyxe = Double.valueOf(0.0D);
/*     */       
/*  81 */       for (int i = 0; i < kc40List.size(); i++) {
/*  82 */         Kc40 kc40 = kc40List.get(i);
/*  83 */         ekc099 = Double.valueOf(ekc099.doubleValue() + kc40.getEkc099().doubleValue());
/*  84 */         akc200 = Long.valueOf(akc200.longValue() + kc40.getAkc200().longValue());
/*  85 */         ekc105 = Double.valueOf(ekc105.doubleValue() + kc40.getEkc105().doubleValue());
/*  86 */         ekc096 = Double.valueOf(ekc096.doubleValue() + kc40.getEkc096().doubleValue());
/*  87 */         ekb003 = Double.valueOf(ekb003.doubleValue() + kc40.getEkb003().doubleValue());
/*  88 */         ekb007 = Double.valueOf(ekb007.doubleValue() + kc40.getEkb007().doubleValue());
/*  89 */         if (kc40.getEkb011() != null) {
/*  90 */           ekb011 = Double.valueOf(ekb011.doubleValue() + kc40.getEkb011().doubleValue());
/*     */         }
/*  92 */         if (kc40.getEkb012() != null) {
/*  93 */           ekb012 = Double.valueOf(ekb012.doubleValue() + kc40.getEkb012().doubleValue());
/*     */         }
/*  95 */         if (kc40.getEkc017() != null) {
/*  96 */           ekc017 = Double.valueOf(ekc017.doubleValue() + kc40.getEkc017().doubleValue());
/*     */         }
/*     */         
/*  99 */         if (kc40.getEkc041() != null) {
/* 100 */           ekc041 = Double.valueOf(ekc041.doubleValue() + kc40.getEkc041().doubleValue());
/*     */         }
/*     */         
/* 103 */         if (kc40.getEkc103() != null) {
/* 104 */           ekc103 = Double.valueOf(ekc103.doubleValue() + kc40.getEkc103().doubleValue());
/*     */         }
/* 106 */         if (kc40.getEkc107() != null) {
/* 107 */           ekc107 = Double.valueOf(ekc107.doubleValue() + kc40.getEkc107().doubleValue());
/*     */         } else {
/* 109 */           kc40.setEkc107(Double.valueOf(0.0D));
/*     */         } 
/* 111 */         if (kc40.getEkb014() == null) {
/* 112 */           kc40.setEkb014(Double.valueOf(0.0D));
/*     */         }
/* 114 */         if (kc40.getEkb012() == null) {
/* 115 */           kc40.setEkb007(Double.valueOf(0.0D));
/*     */         }
/*     */         
/* 118 */         ljmzjz = Double.valueOf(ljmzjz.doubleValue() + Arith.add(kc40.getEkb014().doubleValue(), kc40.getEkb007().doubleValue()));
/*     */         
/* 120 */         if (kc40.getEkb017() != null) {
/* 121 */           ekb017 = Double.valueOf(ekb017.doubleValue() + kc40.getEkb017().doubleValue());
/*     */         }
/* 123 */         if (kc40.getEkc109() != null) {
/* 124 */           ekc109 = Double.valueOf(ekc109.doubleValue() + kc40.getEkc109().doubleValue());
/*     */         }
/*     */         
/* 127 */         zytcljzf = Double.valueOf(zytcljzf.doubleValue() + Arith.sub(kc40.getAke092().doubleValue(), kc40.getEkc107().doubleValue() + ekc109.doubleValue()));
/*     */         
/* 129 */         Long aae031s = Long.valueOf(0L);
/* 130 */         if (aae031.equals("0")) {
/* 131 */           aae031s = DateUtil.sysDateToNum();
/*     */         } else {
/* 133 */           aae031s = new Long(aae031);
/*     */         } 
/*     */         
/* 136 */         if (!miDTO.getEae020().equals("25")) {
/* 137 */           Double aka151 = Double.valueOf(0.0D);
/* 138 */           Connection connection = sess.connection();
/*     */           
/*     */           try {
/* 141 */             CallableStatement proc = connection
/* 142 */               .prepareCall("{?= call Sim_Medpublic.f_Getaka151(?,?,?,?,?,?,?,?,?) }");
/* 143 */             proc.setLong(1, 4L);
/* 144 */             proc.setString(2, miDTO.getEae020());
/* 145 */             proc.setString(3, dylb);
/* 146 */             proc.setLong(4, 0L);
/* 147 */             proc.setString(5, "12");
/* 148 */             proc.setString(6, "2201");
/* 149 */             proc.setLong(7, aae031s.longValue());
/* 150 */             proc.registerOutParameter(8, 4);
/* 151 */             proc.registerOutParameter(9, 4);
/* 152 */             proc.registerOutParameter(10, 12);
/* 153 */             proc.execute();
/*     */             
/* 155 */             aka151 = Double.valueOf(proc.getDouble(8));
/* 156 */             Double eka013 = Double.valueOf(proc.getDouble(9));
/* 157 */             aka151 = Double.valueOf(aka151.doubleValue() * eka013.doubleValue());
/* 158 */           } catch (SQLException e) {
/* 159 */             e.printStackTrace();
/*     */           } 
/*     */           
/* 162 */           if (aae031s.longValue() >= 20190101L) {
/* 163 */             Long aae003 = Long.valueOf(Long.parseLong(aae031s.toString().substring(0, 6)));
/* 164 */             YearPolicyParaBS bs = new YearPolicyParaBS();
/* 165 */             Double mxbtctged = Double.valueOf(bs.getYearPolicyPara("203", aae003));
/* 166 */             Double mxbtced = Double.valueOf(bs.getYearPolicyPara("202", aae003));
/* 167 */             Double ptmztced = Double.valueOf(bs.getYearPolicyPara("201", aae003));
/* 168 */             if (ekb017.doubleValue() > mxbtctged.doubleValue()) {
/* 169 */               mztcsyed = Double.valueOf(Arith.sub(mxbtced.doubleValue(), Arith.add(Arith.add(aka151.doubleValue(), ekb011.doubleValue()), ekb017.doubleValue())));
/*     */             } else {
/* 171 */               mztcsyed = Double.valueOf(Arith.sub(ptmztced.doubleValue(), Arith.add(aka151.doubleValue(), ekb011.doubleValue())));
/*     */             } 
/* 173 */             mxbtcsyed = Double.valueOf(Arith.sub(mxbtced.doubleValue(), Arith.add(Arith.add(aka151.doubleValue(), ekb011.doubleValue()), ekb017.doubleValue())));
/*     */           } else {
/* 175 */             Long aae003 = Long.valueOf(Long.parseLong(aae031s.toString().substring(0, 6)));
/* 176 */             YearPolicyParaBS bs = new YearPolicyParaBS();
/* 177 */             Double ptmztced = Double.valueOf(bs.getYearPolicyPara("201", aae003));
/* 178 */             mztcsyed = Double.valueOf(Arith.sub(ptmztced.doubleValue(), Arith.add(aka151.doubleValue(), ekb011.doubleValue())));
/* 179 */             mxbtcsyed = Double.valueOf(0.0D);
/*     */           }
/*     */         
/*     */         }
/* 183 */         else if (aae031s.longValue() >= 20190101L) {
/* 184 */           Long aae003 = Long.valueOf(Long.parseLong(aae031s.toString().substring(0, 6)));
/* 185 */           YearPolicyParaBS bs = new YearPolicyParaBS();
/* 186 */           Double jmmxbtgxe = Double.valueOf(bs.getYearPolicyPara("259", aae003));
/* 187 */           Double mxbtced = Double.valueOf(bs.getYearPolicyPara("258", aae003));
/* 188 */           Double ptmztced = Double.valueOf(bs.getYearPolicyPara("250", aae003));
/* 189 */           if (ekc109.doubleValue() > jmmxbtgxe.doubleValue()) {
/* 190 */             jmmztcsyxe = Double.valueOf(Arith.sub(mxbtced.doubleValue(), Arith.add(ekc107.doubleValue(), ekc109.doubleValue())));
/*     */           } else {
/* 192 */             jmmztcsyxe = Double.valueOf(Arith.sub(ptmztced.doubleValue(), ekc107.doubleValue()));
/*     */           } 
/* 194 */           jmmxbtcsyxe = Double.valueOf(Arith.sub(mxbtced.doubleValue(), Arith.add(ekc107.doubleValue(), ekc109.doubleValue())));
/*     */         } else {
/* 196 */           Long aae003 = Long.valueOf(Long.parseLong(aae031s.toString().substring(0, 6)));
/* 197 */           YearPolicyParaBS bs = new YearPolicyParaBS();
/* 198 */           Double ptmztced = Double.valueOf(bs.getYearPolicyPara("250", aae003));
/* 199 */           jmmztcsyxe = Double.valueOf(Arith.sub(ptmztced.doubleValue(), ekc107.doubleValue()));
/* 200 */           jmmxbtcsyxe = Double.valueOf(0.0D);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 205 */       lrdbbxjshj = Double.valueOf(Arith.add(ekc017.doubleValue(), ekc041.doubleValue()));
/* 206 */       miDTO.setEkc099(ekc099);
/* 207 */       miDTO.setAkc200(akc200);
/* 208 */       miDTO.setEkc105(ekc105);
/* 209 */       miDTO.setEkc096(ekc096);
/* 210 */       miDTO.setEkb003(ekb003);
/* 211 */       miDTO.setEkb011(ekb011);
/* 212 */       miDTO.setEkb012(ekb012);
/* 213 */       miDTO.setEkc103(ekc103);
/* 214 */       miDTO.setEkc017(ekc017);
/* 215 */       miDTO.setEkc107(ekc107);
/* 216 */       miDTO.setZytcljzf(zytcljzf);
/* 217 */       miDTO.setEkb007(ekb007);
/* 218 */       miDTO.setLjmzjz(ljmzjz);
/* 219 */       miDTO.setEkc041(ekc041);
/* 220 */       miDTO.setLrdbbxjshj(lrdbbxjshj);
/*     */       
/* 222 */       miDTO.setEkb017(ekb017);
/* 223 */       miDTO.setEkc109(ekc109);
/* 224 */       miDTO.setMztcsyed(mztcsyed);
/* 225 */       miDTO.setMxbtcsyed(mxbtcsyed);
/* 226 */       miDTO.setJmmztcsyxe(jmmztcsyxe);
/* 227 */       miDTO.setJmmxbtcsyxe(jmmxbtcsyxe);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 234 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 237 */       CallableStatement proc = conn
/* 238 */         .prepareCall("{ call SIM_MEDICARE.P_GetAccountBalance(?,?,?,?,?) }");
/*     */       
/* 240 */       proc.setLong(1, aac001.longValue());
/* 241 */       proc.registerOutParameter(2, 8);
/* 242 */       proc.registerOutParameter(3, 8);
/* 243 */       proc.registerOutParameter(4, 4);
/* 244 */       proc.registerOutParameter(5, 12);
/* 245 */       proc.execute();
/* 246 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 247 */       Double ekb030 = Double.valueOf(proc.getDouble(2));
/* 248 */       Double ekb031 = Double.valueOf(proc.getDouble(3));
/* 249 */       miDTO.setEkb030(ekb030);
/* 250 */       miDTO.setEkb031(ekb031);
/*     */       
/* 252 */       miDTO.setZongzhanghu(Double.valueOf(Arith.add(ekb030.doubleValue(), ekb031.doubleValue())));
/* 253 */       if (retcode.intValue() < 0) {
/* 254 */         throw new AppException(proc.getString(5));
/*     */       }
/* 256 */     } catch (SQLException e) {
/* 257 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 260 */     Long aae030 = Long.valueOf(0L);
/* 261 */     if (aae031.equals("0")) {
/* 262 */       aae030 = DateUtil.sysDateToNum();
/*     */     } else {
/* 264 */       aae030 = new Long(aae031);
/*     */     } 
/* 266 */     List<Kc53> kc53list = sess
/* 267 */       .createQuery(
/* 268 */         "from Kc53 a where a.aac001=:aac001 and to_char(eaa033,'yyyymmdd')<=:aae030 and to_char(eaa034,'yyyymmdd')>:aae030 and a.eaz026='1'")
/* 269 */       .setLong("aac001", aac001.longValue()).setLong("aae030", aae030.longValue()).list();
/* 270 */     if (kc53list.size() > 0) {
/* 271 */       miDTO.setEaz025(
/* 272 */           CodeManager.getValueByCode("EAZ025", ((Kc53)kc53list.get(0)).getEaz025()));
/*     */     }
/*     */     
/* 275 */     List<Kc41> kc41List = sess
/* 276 */       .createQuery(
/* 277 */         "from Kc41 a where a.aka083='31'  and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 278 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 279 */     List<TreatInfoDTO> dtolst = new ArrayList<TreatInfoDTO>();
/* 280 */     if (kc41List.size() > 0) {
/* 281 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 282 */       tiDTO.setAka083(
/* 283 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List.get(0)).getAka083()));
/* 284 */       dtolst.add(tiDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     miDTO.setDtolst(dtolst);
/*     */ 
/*     */     
/* 295 */     List<Kc41> kc41List1 = sess
/* 296 */       .createSQLQuery(
/* 297 */         "select * from Kc41 a where a.aka083='32' and a.aka084 in('0','1') and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)  and not exists(select 1 from kc45 where aaz267=a.aaz267)")
/*     */       
/* 299 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 300 */     List<TreatInfoDTO> dtolst1 = new ArrayList<TreatInfoDTO>();
/* 301 */     if (kc41List1.size() > 0) {
/* 302 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 303 */       tiDTO.setAka083("杞櫌鐧昏");
/* 304 */       dtolst1.add(tiDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 309 */     miDTO.setDtolst1(dtolst1);
/*     */ 
/*     */     
/* 312 */     List<Kc41> kc41List2 = sess
/* 313 */       .createQuery(
/* 314 */         "from Kc41 a where a.aka083='33' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 315 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 316 */     List<TreatInfoDTO> dtolst2 = new ArrayList<TreatInfoDTO>();
/* 317 */     if (kc41List2.size() > 0) {
/* 318 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 319 */       tiDTO.setAka083(
/* 320 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List2.get(0)).getAka083()));
/* 321 */       dtolst2.add(tiDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 326 */     miDTO.setDtolst2(dtolst2);
/*     */ 
/*     */     
/* 329 */     List<Kc41> kc41List3 = sess
/* 330 */       .createQuery(
/* 331 */         "from Kc41 a where a.aka083='34' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 332 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 333 */     List<TreatInfoDTO> dtolst3 = new ArrayList<TreatInfoDTO>();
/* 334 */     if (kc41List3.size() > 0) {
/* 335 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 336 */       tiDTO.setAka083(
/* 337 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List3.get(0)).getAka083()));
/* 338 */       dtolst3.add(tiDTO);
/*     */     } 
/* 340 */     miDTO.setDtolst3(dtolst3);
/*     */ 
/*     */     
/* 343 */     List<Kc41> kc41List4 = sess
/* 344 */       .createQuery(
/* 345 */         "from Kc41 a where a.aka083='35' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 346 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 347 */     List<TreatInfoDTO> dtolst4 = new ArrayList<TreatInfoDTO>();
/* 348 */     if (kc41List4.size() > 0) {
/* 349 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 350 */       tiDTO.setAka083(
/* 351 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List4.get(0)).getAka083()));
/* 352 */       dtolst4.add(tiDTO);
/*     */     } 
/* 354 */     miDTO.setDtolst4(dtolst4);
/*     */ 
/*     */     
/* 357 */     List<Kc41> kc41List5 = sess
/* 358 */       .createQuery(
/* 359 */         "from Kc41 a where a.aka083='41' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 360 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 361 */     List<TreatInfoDTO> dtolst5 = new ArrayList<TreatInfoDTO>();
/* 362 */     if (kc41List5.size() > 0) {
/* 363 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 364 */       tiDTO.setAka083(
/* 365 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List5.get(0)).getAka083()));
/* 366 */       dtolst5.add(tiDTO);
/*     */     } 
/* 368 */     miDTO.setDtolst5(dtolst5);
/*     */ 
/*     */     
/* 371 */     List<Kc41> kc41List6 = sess
/* 372 */       .createQuery(
/* 373 */         "from Kc41 a where a.aka083='42' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 374 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 375 */     List<TreatInfoDTO> dtolst6 = new ArrayList<TreatInfoDTO>();
/* 376 */     if (kc41List6.size() > 0) {
/* 377 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 378 */       tiDTO.setAka083(
/* 379 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List6.get(0)).getAka083()));
/* 380 */       dtolst6.add(tiDTO);
/*     */     } 
/* 382 */     miDTO.setDtolst6(dtolst6);
/*     */ 
/*     */     
/* 385 */     List<Kc41> kc41List7 = sess
/* 386 */       .createQuery(
/* 387 */         "from Kc41 a where a.aka083='43' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 388 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 389 */     List<TreatInfoDTO> dtolst7 = new ArrayList<TreatInfoDTO>();
/* 390 */     if (kc41List7.size() > 0) {
/* 391 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 392 */       tiDTO.setAka083(
/* 393 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List7.get(0)).getAka083()));
/* 394 */       dtolst7.add(tiDTO);
/*     */     } 
/* 396 */     miDTO.setDtolst7(dtolst7);
/*     */ 
/*     */     
/* 399 */     List<Kc41> kc41List8 = sess
/* 400 */       .createQuery(
/* 401 */         "from Kc41 a where a.aka083='36' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 402 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 403 */     List<TreatInfoDTO> dtolst8 = new ArrayList<TreatInfoDTO>();
/* 404 */     if (kc41List8.size() > 0) {
/* 405 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 406 */       tiDTO.setAka083(
/* 407 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List8.get(0)).getAka083()));
/* 408 */       dtolst8.add(tiDTO);
/*     */     } 
/* 410 */     miDTO.setDtolst8(dtolst8);
/*     */ 
/*     */     
/* 413 */     List<YWSL> ywsl = sess
/* 414 */       .createQuery(
/* 415 */         "from YWSL a where  a.aae100='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 416 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 417 */     List<TreatInfoDTO> dtolst9 = new ArrayList<TreatInfoDTO>();
/* 418 */     if (ywsl.size() > 0) {
/* 419 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 420 */       tiDTO.setAka083("璇诲崱璁板綍鐧昏");
/* 421 */       dtolst9.add(tiDTO);
/*     */     } 
/* 423 */     miDTO.setDtolst9(dtolst9);
/*     */ 
/*     */     
/* 426 */     List<Kc41> kc41List10 = sess
/* 427 */       .createSQLQuery(
/* 428 */         "select * from kc41 a where a.aka083='32' and a.aka084 in('0','1') and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)  and exists(select 1 from kc45 where aaz267=a.aaz267)")
/*     */       
/* 430 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 431 */     List<TreatInfoDTO> dtolst10 = new ArrayList<TreatInfoDTO>();
/* 432 */     if (kc41List10.size() > 0) {
/* 433 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 434 */       tiDTO.setAka083("甯傚杞櫌鐧昏");
/* 435 */       dtolst10.add(tiDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 440 */     miDTO.setDtolst10(dtolst10);
/*     */ 
/*     */     
/* 443 */     List<Kc41> kc41List11 = sess
/* 444 */       .createQuery(
/* 445 */         "from Kc41 a where a.aka083='37' and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031)")
/* 446 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 447 */     List<TreatInfoDTO> dtolst11 = new ArrayList<TreatInfoDTO>();
/* 448 */     if (kc41List11.size() > 0) {
/* 449 */       TreatInfoDTO tiDTO = new TreatInfoDTO();
/* 450 */       tiDTO.setAka083(
/* 451 */           CodeManager.getValueByCode("AKA083", ((Kc41)kc41List11.get(0)).getAka083()));
/* 452 */       dtolst11.add(tiDTO);
/*     */     } 
/* 454 */     miDTO.setDtolst11(dtolst11);
/*     */ 
/*     */     
/* 457 */     String honor = "";
/*     */     try {
/* 459 */       CallableStatement proc = conn
/* 460 */         .prepareCall("{ call Sim_Medpublic.P_GetPersonHonor(?,?,?,?,?) }");
/* 461 */       proc.setLong(1, aac001.longValue());
/* 462 */       proc.setLong(2, DateUtil.sysDateToNum().longValue());
/* 463 */       proc.registerOutParameter(3, 12);
/* 464 */       proc.registerOutParameter(4, 4);
/* 465 */       proc.registerOutParameter(5, 12);
/* 466 */       proc.execute();
/* 467 */       Integer i_errCode = Integer.valueOf(proc.getInt(4));
/* 468 */       honor = proc.getString(3);
/*     */       
/* 470 */       if (i_errCode.intValue() < 0) {
/* 471 */         throw new AppException(proc.getString(5));
/*     */       }
/* 473 */     } catch (SQLException e) {
/* 474 */       e.printStackTrace();
/*     */     } 
/* 476 */     if (honor.equals("000")) {
/* 477 */       miDTO.setAkc021(String.valueOf(CodeManager.getValueByCode("AKC021", dylb)) + "(" + 
/* 478 */           CodeManager.getValueByCode("EAE020", ybxz) + ")");
/*     */     } else {
/*     */       
/* 481 */       miDTO.setAkc021(String.valueOf(CodeManager.getValueByCode("AKC021", dylb)) + "(" + 
/* 482 */           CodeManager.getValueByCode("EAE020", ybxz) + ")" + "(" + 
/* 483 */           CodeManager.getValueByCode("AAA154", honor) + ")");
/*     */     } 
/*     */ 
/*     */     
/* 487 */     Long aaz308 = getRescueType(aac001, aae031_a, "13", "");
/* 488 */     if (aaz308.longValue() > 0L) {
/* 489 */       miDTO.setAkc021(String.valueOf(miDTO.getAkc021()) + "(娈嬬柧浜?");
/*     */     }
/* 491 */     aaz308 = getRescueType(aac001, aae031_a, "10", "");
/* 492 */     if (aaz308.longValue() > 0L) {
/* 493 */       miDTO.setAkc021(String.valueOf(miDTO.getAkc021()) + "(姘戞斂浼樻姎)");
/*     */     }
/* 495 */     aaz308 = getRescueType(aac001, aae031_a, "09", "");
/* 496 */     if (aaz308.longValue() > 0L) {
/* 497 */       miDTO.setAkc021(String.valueOf(miDTO.getAkc021()) + "(姘戞斂鏁戝姪)");
/*     */     }
/*     */     
/* 500 */     List<Kc61> kc61List_jz = sess
/* 501 */       .createQuery(
/* 502 */         "from Kc61 a where a.eae020='61' and a.aac001=:aac001 and aae100='1' and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031) ")
/* 503 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 504 */     if (kc61List_jz.size() > 0) {
/* 505 */       Kc61 kc61 = kc61List_jz.get(0);
/* 506 */       miDTO.setAkc021_jz_key(kc61.getEae020());
/* 507 */       miDTO.setAkc021_jz(
/* 508 */           CodeManager.getValueByCode("EAE020", kc61.getEae020()));
/*     */     } 
/* 510 */     List<Kc61> kc61List_yf = sess
/* 511 */       .createQuery(
/* 512 */         "from Kc61 a where a.eae020='62' and a.aac001=:aac001 and aae100='1' and a.aae030<=:aae031 and (a.aae031 is null or a.aae031 >=:aae031) ")
/* 513 */       .setLong("aac001", aac001.longValue()).setLong("aae031", aae031_a.longValue()).list();
/* 514 */     if (kc61List_yf.size() > 0) {
/* 515 */       Kc61 kc61 = kc61List_yf.get(0);
/* 516 */       miDTO.setAkc021_yf_key(kc61.getEae020());
/* 517 */       miDTO.setAkc021_yf(
/* 518 */           CodeManager.getValueByCode("EAE020", kc61.getEae020()));
/*     */     } 
/* 520 */     return miDTO;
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
/*     */   public static Long getRescueType(Long aac001, Long aae031, String eka014, String akc196) throws AppException {
/* 535 */     String aaz308s = "";
/* 536 */     Long aaz308 = Long.valueOf(0L);
/*     */     
/* 538 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 541 */       CallableStatement proc = conn
/* 542 */         .prepareCall("{ call Sim_Medpublic.p_GetRescueType(?,?,?,?,?,?,?,?,?,?,?) }");
/* 543 */       proc.setLong(1, aac001.longValue());
/* 544 */       proc.setLong(2, aae031.longValue());
/* 545 */       proc.setString(3, eka014);
/* 546 */       proc.setString(4, akc196);
/* 547 */       proc.registerOutParameter(5, 12);
/* 548 */       proc.registerOutParameter(6, 12);
/* 549 */       proc.registerOutParameter(7, 12);
/* 550 */       proc.registerOutParameter(8, 12);
/* 551 */       proc.registerOutParameter(9, 12);
/* 552 */       proc.registerOutParameter(10, 4);
/* 553 */       proc.registerOutParameter(11, 12);
/* 554 */       proc.execute();
/* 555 */       Integer i_errCode = Integer.valueOf(proc.getInt(10));
/* 556 */       aaz308s = proc.getString(5);
/*     */       
/* 558 */       if (i_errCode.intValue() < 0) {
/* 559 */         throw new AppException(proc.getString(11));
/*     */       }
/* 561 */     } catch (SQLException e) {
/* 562 */       e.printStackTrace();
/*     */     } 
/* 564 */     if (!aaz308s.equals("") && !aaz308s.equals(null) && 
/* 565 */       !aaz308s.equals("null")) {
/* 566 */       aaz308 = Long.valueOf(aaz308s);
/*     */     }
/* 568 */     return aaz308;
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
/*     */   public static MedInfoDTO getLatestQualification(Long aac001, String eae020, String aae031) throws AppException {
/* 582 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 584 */     Integer aae001 = null;
/* 585 */     String akc021 = null;
/* 586 */     String ybxz = null;
/* 587 */     String aae140 = null;
/* 588 */     Long aae031_a = null;
/* 589 */     Connection conn1 = sess.connection();
/*     */     
/*     */     try {
/* 592 */       CallableStatement proc1 = conn1
/* 593 */         .prepareCall("{ call SIM_MEDICARE.P_GetLatestQualification(?,?,?,?,?,?,?,?,?,?) }");
/*     */       
/* 595 */       proc1.setLong(1, aac001.longValue());
/* 596 */       if (aae031.equals("0")) {
/* 597 */         proc1.setLong(2, (new Long(DateUtil.sysDateToNum().longValue())).longValue());
/* 598 */         proc1.setString(3, "1");
/* 599 */         aae031_a = DateUtil.sysDateToNum();
/*     */       } else {
/* 601 */         proc1.setLong(2, (new Long(aae031)).longValue());
/* 602 */         proc1.setString(3, "2");
/* 603 */         aae031_a = new Long(aae031);
/*     */       } 
/*     */       
/* 606 */       proc1.setString(4, "0");
/* 607 */       proc1.registerOutParameter(5, 4);
/* 608 */       proc1.registerOutParameter(6, 12);
/* 609 */       proc1.registerOutParameter(7, 12);
/* 610 */       proc1.registerOutParameter(8, 12);
/* 611 */       proc1.registerOutParameter(9, 12);
/* 612 */       proc1.registerOutParameter(10, 4);
/* 613 */       proc1.execute();
/*     */ 
/*     */       
/* 616 */       aae001 = Integer.valueOf(DateUtil.sysDateToNum().toString()
/* 617 */           .substring(0, 4));
/* 618 */       ybxz = proc1.getString(6);
/* 619 */       aae140 = proc1.getString(7);
/* 620 */       akc021 = proc1.getString(8);
/* 621 */       Integer i_errCode = Integer.valueOf(proc1.getInt(10));
/* 622 */       if (i_errCode.intValue() < 0) {
/* 623 */         throw new AppException("璇ヤ汉鍛樺湪褰撳墠灏辫瘖鏃堕棿娈典笉浜彈鐩稿簲鍖荤枟寰呴亣");
/*     */       }
/*     */     }
/* 626 */     catch (SQLException e) {
/* 627 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 630 */     MedInfoDTO miDTO = new MedInfoDTO();
/* 631 */     miDTO.setAae001(new Long(aae001.intValue()));
/* 632 */     String eae020s = null;
/* 633 */     if (ybxz.equalsIgnoreCase("27")) {
/* 634 */       eae020s = "('27')";
/* 635 */     } else if (ybxz.equalsIgnoreCase("25")) {
/* 636 */       eae020s = "('25')";
/*     */     } else {
/* 638 */       eae020s = "('20','24','29')";
/*     */     } 
/* 640 */     miDTO.setAkc021_key(akc021);
/* 641 */     miDTO.setAae140(aae140);
/* 642 */     miDTO.setEae020s(eae020s);
/* 643 */     miDTO.setAae031(aae031_a);
/* 644 */     miDTO.setEae020(ybxz);
/* 645 */     return miDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\MedInfotBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
