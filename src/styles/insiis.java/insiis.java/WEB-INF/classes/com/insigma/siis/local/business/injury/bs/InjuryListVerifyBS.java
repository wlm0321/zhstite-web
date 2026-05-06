/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryMedCatalogDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryMedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka22;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz04;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kz07;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class InjuryListVerifyBS {
/*     */   public InjuryMedCatalogDTO findAcountInfoYP(InjuryMedDTO medDTO) throws AppException {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     InjuryMedCatalogDTO mcDTO = new InjuryMedCatalogDTO();
/*  27 */     List<Kz04> kz04List = sess
/*  28 */       .createQuery("from Kz04 where ala011='1' and aae016='0' and ake001=:ake001").setString(
/*  29 */         "ake001", medDTO.getAke001()).list();
/*  30 */     Kz04 kz04 = kz04List.get(0);
/*  31 */     if (kz04.getAae031() == null) {
/*  32 */       mcDTO.setAae031("");
/*     */     } else {
/*  34 */       mcDTO.setAae031(kz04.getAae031().toString());
/*     */     } 
/*  36 */     if (kz04.getAka068() == null) {
/*  37 */       mcDTO.setAka068("");
/*     */     } else {
/*  39 */       mcDTO.setAka068(kz04.getAka068().toString());
/*     */     } 
/*  41 */     if (kz04.getEke004() == null) {
/*  42 */       mcDTO.setEke004("");
/*     */     } else {
/*  44 */       mcDTO.setEke004(kz04.getEke004().toString());
/*     */     } 
/*  46 */     mcDTO.setKz04List(kz04List);
/*  47 */     StringBuffer sql = new StringBuffer();
/*  48 */     sql
/*  49 */       .append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Kz04 b,Kz06 a where b.ala011='1' and a.aae016='0' and b.aae016='0' and  a.ake001=b.ake001 and a.aae100='1' and b.ake001='" + 
/*  50 */         medDTO.getAke001() + "' order by a.eka018 ");
/*  51 */     Query query = sess.createQuery(sql.toString());
/*  52 */     List<?> ka21List = query.list();
/*     */     
/*  54 */     StringBuffer sql1 = new StringBuffer();
/*  55 */     sql1
/*  56 */       .append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031   from Kz04 b,Kz07 a where b.ala011='1' and a.aae016='0' and b.aae016='0' and a.ake001=b.ake001 and a.aae100='1' and b.ake001='" + 
/*     */         
/*  58 */         medDTO.getAke001() + "' ");
/*  59 */     Query query1 = sess.createQuery(sql1.toString());
/*  60 */     List<?> ka22List = query1.list();
/*  61 */     mcDTO.setKa21List(ka21List);
/*  62 */     mcDTO.setKa22List(ka22List);
/*  63 */     return mcDTO;
/*     */   }
/*     */   public InjuryMedCatalogDTO findAcountInfoZL(InjuryMedDTO medDTO) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     InjuryMedCatalogDTO mcDTO = new InjuryMedCatalogDTO();
/*  68 */     List<Kz05> kz05List = sess.createQuery("from Kz05 where ala011='1' and aae016='0' and ake001=:ake001").setString("ake001", medDTO.getAke001()).list();
/*  69 */     Kz05 kz05 = kz05List.get(0);
/*  70 */     if (kz05.getAae031() == null) {
/*  71 */       mcDTO.setAae031("");
/*     */     } else {
/*  73 */       mcDTO.setAae031(kz05.getAae031().toString());
/*     */     } 
/*  75 */     if (kz05.getAka068() == null) {
/*  76 */       mcDTO.setAka068("");
/*     */     } else {
/*  78 */       mcDTO.setAka068(kz05.getAka068().toString());
/*     */     } 
/*  80 */     mcDTO.setKz05List(kz05List);
/*  81 */     StringBuffer sql = new StringBuffer();
/*  82 */     sql.append("select a.eae020,a.eka018,a.aka065,a.aka057,a.aae030,a.aae031 ,a.aae100 ,a.aaz235 from Kz05 b,Kz06 a where b.ala011='1' and a.aae016='0' and b.aae016='0'  and a.ake001=b.ake001 and a.aae100='1' and b.ake001='" + medDTO.getAke001() + "' ");
/*  83 */     Query query = sess.createQuery(sql.toString());
/*  84 */     List<?> ka21List = query.list();
/*     */     
/*  86 */     StringBuffer sql1 = new StringBuffer();
/*  87 */     sql1.append("select a.eae020,a.ekz018,a.eke007,a.eke008,a.aae100,a.aaz236,a.aae030,a.aae031  from Kz05 b,Kz07 a where b.ala011='1' and a.aae016='0' and b.aae016='0' and  a.ake001=b.ake001 and a.aae100='1' and  b.ake001='" + medDTO.getAke001() + "' ");
/*     */     
/*  89 */     Query query1 = sess.createQuery(sql1.toString());
/*  90 */     List<?> ka22List = query1.list();
/*  91 */     mcDTO.setKa21List(ka21List);
/*  92 */     mcDTO.setKa22List(ka22List);
/*  93 */     return mcDTO;
/*     */   }
/*     */   public Object saveMedicine(String ake001) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     List<Kz04> kz04List = sess.createQuery("from Kz04 where ala011='1' and aae016='0' and ake001='" + ake001 + "' ").list();
/*  98 */     if (kz04List.size() == 0) {
/*  99 */       throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz04 ");
/*     */     }
/* 101 */     Kz04 kz04 = kz04List.get(0);
/*     */     
/* 103 */     List<Ka02> ka02List = sess.createQuery("from Ka02 where ala011='1' and aae016='1' and  ake001='" + ake001 + "' ").list();
/* 104 */     if (ka02List.size() > 0) {
/* 105 */       Ka02 ka02 = ka02List.get(0);
/* 106 */       ka02.setAae031(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 107 */       sess.delete(ka02);
/* 108 */       sess.flush();
/*     */     } 
/* 110 */     Ka02 ka02dto = new Ka02();
/*     */ 
/*     */     
/* 113 */     kz04.setAae016("1");
/* 114 */     kz04.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 115 */     kz04.setAae015(HBUtil.getSysdate());
/* 116 */     CopyIgnoreProperty.copy(kz04, ka02dto);
/* 117 */     sess.save(ka02dto);
/* 118 */     sess.update(kz04);
/* 119 */     if (kz04.getAae031() == null || kz04.getAae031().equals("")) {
/*     */       
/* 121 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where aae016='0' and ake001='" + ake001 + "'").list();
/* 122 */       if (kz06List.size() > 0) {
/* 123 */         for (int m = 0; m < kz06List.size(); m++) {
/* 124 */           Kz06 kz06 = kz06List.get(m);
/* 125 */           Calendar cal = Calendar.getInstance();
/*     */           
/* 127 */           DateUtil.compactStringToDate(kz06.getAae030().toString());
/* 128 */           cal.setTime(DateUtil.stringToDate(kz06.getAae030().toString(), "yyyyMMdd"));
/* 129 */           cal.add(5, -1);
/* 130 */           cal.getTime();
/*     */           
/* 132 */           Long aae030toaae031 = new Long(DateUtil.dateToString(cal.getTime(), "yyyyMMdd"));
/* 133 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 134 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 135 */           if (kz21List.size() > 0) {
/* 136 */             Ka21 ka21 = kz21List.get(0);
/* 137 */             ka21.setAae031(aae030toaae031);
/* 138 */             sess.update(ka21);
/*     */           } 
/* 140 */           kz06.setAae030(kz06.getAae030());
/* 141 */           kz06.setAae016("1");
/* 142 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 143 */           kz06.setAae015(HBUtil.getSysdate());
/* 144 */           Ka21 ka21_n = new Ka21();
/* 145 */           CopyIgnoreProperty.copy(kz06, ka21_n);
/* 146 */           sess.save(ka21_n);
/* 147 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 151 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where ekz018='60' and aae016='1' and  ake001='" + ake001 + "' ").list();
/* 152 */       if (ka22List.size() > 0) {
/* 153 */         for (int m = 0; m < ka22List.size(); m++) {
/* 154 */           Ka22 ka22 = ka22List.get(m);
/* 155 */           sess.delete(ka22);
/* 156 */           sess.flush();
/*     */         } 
/*     */       }
/* 159 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where ekz018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 160 */       if (kz07List.size() > 0) {
/* 161 */         for (int m = 0; m < kz07List.size(); m++) {
/* 162 */           Kz07 kz07 = kz07List.get(m);
/* 163 */           kz07.setAae016("1");
/* 164 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */           kz07.setAae015(HBUtil.getSysdate());
/* 166 */           Ka22 ka22_n = new Ka22();
/* 167 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/* 168 */           sess.save(ka22_n);
/* 169 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } else {
/*     */       
/* 174 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where eka018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 175 */       if (kz06List.size() > 0) {
/* 176 */         for (int m = 0; m < kz06List.size(); m++) {
/* 177 */           Kz06 kz06 = kz06List.get(m);
/*     */ 
/*     */           
/* 180 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 181 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 182 */           if (kz21List.size() > 0) {
/* 183 */             Ka21 ka21 = kz21List.get(0);
/* 184 */             ka21.setAae031(kz04.getAae031());
/* 185 */             sess.update(ka21);
/*     */           } 
/* 187 */           kz06.setAae031(kz04.getAae031());
/* 188 */           kz06.setAae016("1");
/* 189 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 190 */           kz06.setAae015(HBUtil.getSysdate());
/* 191 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 195 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where ekz018='60' and aae016='1' and  ake001='" + ake001 + "' ").list();
/* 196 */       if (ka22List.size() > 0) {
/* 197 */         for (int m = 0; m < ka22List.size(); m++) {
/* 198 */           Ka22 ka22 = ka22List.get(m);
/* 199 */           sess.delete(ka22);
/* 200 */           sess.flush();
/*     */         } 
/*     */       }
/* 203 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where ekz018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 204 */       if (kz07List.size() > 0) {
/* 205 */         for (int m = 0; m < kz07List.size(); m++) {
/* 206 */           Kz07 kz07 = kz07List.get(m);
/* 207 */           kz07.setAae016("1");
/* 208 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 209 */           kz07.setAae015(HBUtil.getSysdate());
/* 210 */           Ka22 ka22_n = new Ka22();
/* 211 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/*     */           
/* 213 */           sess.save(ka22_n);
/* 214 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } 
/* 218 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object saveTreatment(String ake001) throws AppException {
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     List<Kz05> kz05List = sess.createQuery("from Kz05 where ala011='1' and aae016='0' and ake001='" + ake001 + "' ").list();
/* 226 */     if (kz05List.size() == 0) {
/* 227 */       throw new AppException("鑽搧鐩綍涓嶅瓨鍦?kz05 ");
/*     */     }
/* 229 */     Kz05 kz05 = kz05List.get(0);
/*     */     
/* 231 */     List<Ka03> ka03List = sess.createQuery("from Ka03 where ala011='1' and aae016='1' and  ake001='" + ake001 + "' ").list();
/* 232 */     if (ka03List.size() > 0) {
/* 233 */       Ka03 ka03 = ka03List.get(0);
/* 234 */       ka03.setAae031(Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM"))));
/* 235 */       sess.delete(ka03);
/* 236 */       sess.flush();
/*     */     } 
/* 238 */     Ka03 ka03dto = new Ka03();
/*     */ 
/*     */     
/* 241 */     kz05.setAae016("1");
/* 242 */     kz05.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 243 */     kz05.setAae015(HBUtil.getSysdate());
/* 244 */     CopyIgnoreProperty.copy(kz05, ka03dto);
/* 245 */     sess.save(ka03dto);
/* 246 */     sess.update(kz05);
/* 247 */     if (kz05.getAae031() == null) {
/*     */       
/* 249 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where  eka018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 250 */       if (kz06List.size() > 0) {
/* 251 */         for (int m = 0; m < kz06List.size(); m++) {
/* 252 */           Kz06 kz06 = kz06List.get(m);
/* 253 */           Calendar cal = Calendar.getInstance();
/*     */           
/* 255 */           DateUtil.compactStringToDate(kz06.getAae030().toString());
/* 256 */           cal.setTime(DateUtil.stringToDate(kz06.getAae030().toString(), "yyyyMMdd"));
/* 257 */           cal.add(5, -1);
/* 258 */           cal.getTime();
/*     */           
/* 260 */           Long aae030toaae031 = new Long(DateUtil.dateToString(cal.getTime(), "yyyyMMdd"));
/* 261 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 262 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 263 */           if (kz21List.size() > 0) {
/* 264 */             Ka21 ka21 = kz21List.get(0);
/* 265 */             ka21.setAae031(aae030toaae031);
/* 266 */             sess.update(ka21);
/*     */           } 
/* 268 */           kz06.setAae030(kz06.getAae030());
/* 269 */           kz06.setAae016("1");
/* 270 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 271 */           kz06.setAae015(HBUtil.getSysdate());
/* 272 */           Ka21 ka21_n = new Ka21();
/* 273 */           CopyIgnoreProperty.copy(kz06, ka21_n);
/* 274 */           sess.save(ka21_n);
/* 275 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 279 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where ekz018='60' and aae016='1' and  ake001='" + ake001 + "' ").list();
/* 280 */       if (ka22List.size() > 0) {
/* 281 */         for (int m = 0; m < ka22List.size(); m++) {
/* 282 */           Ka22 ka22 = ka22List.get(m);
/* 283 */           sess.delete(ka22);
/* 284 */           sess.flush();
/*     */         } 
/*     */       }
/* 287 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where ekz018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 288 */       if (kz07List.size() > 0) {
/* 289 */         for (int m = 0; m < kz07List.size(); m++) {
/* 290 */           Kz07 kz07 = kz07List.get(m);
/* 291 */           kz07.setAae016("1");
/* 292 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 293 */           kz07.setAae015(HBUtil.getSysdate());
/* 294 */           Ka22 ka22_n = new Ka22();
/* 295 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/* 296 */           sess.save(ka22_n);
/* 297 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } else {
/*     */       
/* 302 */       List<Kz06> kz06List = sess.createQuery("from Kz06 where eka018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 303 */       if (kz06List.size() > 0) {
/* 304 */         for (int m = 0; m < kz06List.size(); m++) {
/* 305 */           Kz06 kz06 = kz06List.get(m);
/*     */ 
/*     */           
/* 308 */           List<Ka21> kz21List = sess.createQuery("from Ka21 where ake001='" + 
/* 309 */               ake001 + "'" + " and  eka018='" + kz06.getEka018() + "' and aae031 is null ").list();
/* 310 */           if (kz21List.size() > 0) {
/* 311 */             Ka21 ka21 = kz21List.get(0);
/* 312 */             ka21.setAae031(kz05.getAae031());
/* 313 */             sess.update(ka21);
/*     */           } 
/* 315 */           kz06.setAae031(kz05.getAae031());
/* 316 */           kz06.setAae016("1");
/* 317 */           kz06.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 318 */           kz06.setAae015(HBUtil.getSysdate());
/* 319 */           sess.update(kz06);
/*     */         } 
/*     */       }
/*     */       
/* 323 */       List<Ka22> ka22List = sess.createQuery("from Ka22 where ekz018='60' and  aae016='1' and  ake001='" + ake001 + "' ").list();
/* 324 */       if (ka22List.size() > 0) {
/* 325 */         for (int m = 0; m < ka22List.size(); m++) {
/* 326 */           Ka22 ka22 = ka22List.get(m);
/* 327 */           sess.delete(ka22);
/* 328 */           sess.flush();
/*     */         } 
/*     */       }
/* 331 */       List<Kz07> kz07List = sess.createQuery("from Kz07 where ekz018='60' and aae016='0' and ake001='" + ake001 + "'").list();
/* 332 */       if (kz07List.size() > 0) {
/* 333 */         for (int m = 0; m < kz07List.size(); m++) {
/* 334 */           Kz07 kz07 = kz07List.get(m);
/* 335 */           kz07.setAae016("1");
/* 336 */           kz07.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 337 */           kz07.setAae015(HBUtil.getSysdate());
/* 338 */           Ka22 ka22_n = new Ka22();
/* 339 */           CopyIgnoreProperty.copy(kz07, ka22_n);
/*     */           
/* 341 */           sess.save(ka22_n);
/* 342 */           sess.update(kz07);
/*     */         } 
/*     */       }
/*     */     } 
/* 346 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryListVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
