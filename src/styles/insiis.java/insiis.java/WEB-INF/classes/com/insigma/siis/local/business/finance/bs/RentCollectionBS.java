/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad42DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.RentCollectionDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad42;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class RentCollectionBS extends BSSupport {
/*     */   public RentCollectionDTO getRdto() {
/*  22 */     return this.rdto;
/*     */   } private RentCollectionDTO rdto;
/*     */   public void setRdto(RentCollectionDTO rdto) {
/*  25 */     this.rdto = rdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad42DTO> queryAd42(String eac064) throws AppException {
/*  34 */     HBSession session = HBUtil.getHBSession();
/*  35 */     String hql = "select a.aaz308,a.eac064,a.ead214,a.ead215,a.ead005,a.ead213 from Ad42 a where a.ead213 in('100001','100033','100034','300001','400001') and a.eac064='" + eac064 + "' group by a.ead213,a.aaz308,a.eac064,a.ead214,a.ead215,a.ead005 order by a.ead213";
/*  36 */     SQLQuery sQLQuery = session.createSQLQuery(hql);
/*  37 */     List<?> list = sQLQuery.list();
/*  38 */     List<Ad42DTO> listAd42DTO = new ArrayList<Ad42DTO>();
/*  39 */     if (list.size() > 0) {
/*  40 */       for (int i = 0; i < list.size(); i++) {
/*  41 */         Ad42DTO dto = new Ad42DTO();
/*  42 */         CopyIgnoreProperty.copy(list.get(i), dto);
/*  43 */         dto.setAaz308(Long.valueOf(((BigDecimal)((Object[])list.get(i))[0]).longValue()));
/*  44 */         dto.setEac064(Long.valueOf(((BigDecimal)((Object[])list.get(i))[1]).longValue()));
/*  45 */         dto.setEad214(Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()));
/*  46 */         dto.setEad215(Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()));
/*  47 */         dto.setEad005((String)((Object[])list.get(i))[4]);
/*  48 */         dto.setEad213((String)((Object[])list.get(i))[5]);
/*  49 */         listAd42DTO.add(dto);
/*     */       } 
/*     */     }
/*     */     
/*  53 */     return listAd42DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad42DTO> selectAd42(String aaz308) throws AppException {
/*  62 */     HBSession session = HBUtil.getHBSession();
/*  63 */     String hql = "from Ad42 a where a.aaz308='" + aaz308 + "'";
/*  64 */     Query query = session.createQuery(hql);
/*  65 */     List<?> list = query.list();
/*  66 */     List<Ad42DTO> listAd42DTO = new ArrayList<Ad42DTO>();
/*  67 */     if (list.size() > 0) {
/*  68 */       for (int i = 0; i < list.size(); i++) {
/*  69 */         Ad42DTO dto = new Ad42DTO();
/*  70 */         CopyIgnoreProperty.copy(list.get(i), dto);
/*  71 */         listAd42DTO.add(dto);
/*     */       } 
/*     */     }
/*     */     
/*  75 */     return listAd42DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad42DTO> doCount(Long eac064) throws AppException {
/*  84 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  86 */     String hql = "from Ad42 a where a.eac064=to_char(add_months(to_date(to_char('" + eac064 + "'),'yyyymm'),-1),'yyyymm')  and to_char(to_date(to_char('" + eac064 + "'),'yyyymm'),'mm')!='01'";
/*  87 */     Query query = session.createQuery(hql);
/*  88 */     List<?> list = query.list();
/*  89 */     List<Ad42DTO> listAd42DTO = new ArrayList<Ad42DTO>();
/*  90 */     if (list.size() > 0) {
/*  91 */       for (int i = 0; i < list.size(); i++) {
/*  92 */         Ad42DTO dto = new Ad42DTO();
/*  93 */         CopyIgnoreProperty.copy(list.get(i), dto);
/*  94 */         listAd42DTO.add(dto);
/*     */       } 
/*     */     }
/*     */     
/*  98 */     return listAd42DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(RentCollectionDTO dto) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     dto.setEad149("0");
/* 109 */     dto.setAae036(HBUtil.getSysdate());
/* 110 */     dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 111 */     dto.setEaz002("0");
/* 112 */     if (dto.getEad028() != null) {
/* 113 */       String sql = "from Ad15 a where a.ead028='" + dto.getEad028() + "'";
/* 114 */       Query querys = sess.createQuery(sql);
/* 115 */       List<?> lists = querys.list();
/* 116 */       for (int i = 0; i < lists.size(); i++) {
/* 117 */         sess.delete(lists.get(i));
/*     */       }
/* 119 */       String sql2 = "from Ad13 a where a.ead028='" + dto.getEad028() + "'";
/* 120 */       Query querys2 = sess.createQuery(sql2);
/* 121 */       List<?> lists2 = querys2.list();
/* 122 */       for (int j = 0; j < lists2.size(); j++) {
/* 123 */         sess.delete(lists2.get(j));
/*     */       }
/*     */     } else {
/* 126 */       dto.setEad028(Long.valueOf(HBUtil.getSequence("SQ_EAD028")));
/*     */     } 
/*     */     
/* 129 */     if (dto.getBiaoji().equals("1")) {
/* 130 */       saveAd42(dto);
/* 131 */       saveAd42s(dto);
/*     */     } else {
/* 133 */       String hql = "from Ad42 a where a.aaz308='" + dto.getAaz308() + "'";
/* 134 */       Query query = sess.createQuery(hql);
/* 135 */       List<?> list = query.list();
/* 136 */       for (int i = 0; i < list.size(); i++) {
/* 137 */         sess.delete(list.get(i));
/*     */       }
/* 139 */       dto.setAaz308(dto.getAaz308s());
/* 140 */       saveAd42(dto);
/* 141 */       saveAd42s(dto);
/*     */     } 
/* 143 */     sess.flush();
/* 144 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 152 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 154 */     String hql = "select a.ead028,a.ead142,a.ead004,a.ead143,a.ead144,a.ead145,a.ead146,a.ead147,a.ead148,a.ead149,a.ead213,a.ead212 from Ad42 a where a.aaz308='" + aaz308 + "'";
/* 155 */     SQLQuery sQLQuery1 = session.createSQLQuery(hql);
/* 156 */     List<?> list = sQLQuery1.list();
/* 157 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 159 */       if (!((String)((Object[])list.get(i))[10]).equals("1000331") && !((String)((Object[])list.get(i))[10]).equals("1000332") && !((String)((Object[])list.get(i))[10]).equals("100001")) {
/* 160 */         Ad15 dto = new Ad15();
/* 161 */         CopyIgnoreProperty.copy(list.get(i), dto);
/* 162 */         dto.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 163 */         dto.setEad028(Long.valueOf(((BigDecimal)((Object[])list.get(i))[0]).longValue()));
/* 164 */         dto.setEad142((String)((Object[])list.get(i))[1]);
/* 165 */         dto.setEad004((String)((Object[])list.get(i))[2]);
/* 166 */         dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()));
/* 167 */         dto.setEad144(Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()));
/* 168 */         dto.setEad145((String)((Object[])list.get(i))[5]);
/* 169 */         dto.setEad146((String)((Object[])list.get(i))[6]);
/* 170 */         dto.setEad147((String)((Object[])list.get(i))[7]);
/* 171 */         dto.setEad148((String)((Object[])list.get(i))[8]);
/* 172 */         dto.setEad149("0");
/* 173 */         session.save(dto);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 178 */       List<?> lists = sQLQuery1.list();
/* 179 */       Ad42 ad42_get = new Ad42();
/* 180 */       CopyIgnoreProperty.copy(lists.get(i), ad42_get);
/* 181 */       Ad42 ad42 = (Ad42)session.load(Ad42.class, Long.valueOf(((BigDecimal)((Object[])list.get(i))[11]).longValue()));
/* 182 */       ad42.setEaz002("1");
/* 183 */       ad42.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 184 */       ad42.setEaz004(HBUtil.getSysdate());
/* 185 */       session.update(ad42);
/*     */     } 
/*     */     
/* 188 */     String sql = "select a.ead028,sum(a.ead214) ead041,a.ead014,a.aaz308,a.aae036,a.ead005,a.eac064 from Ad42 a where a.ead213 not in('1000331','1000332','100001') and a.aaz308='" + aaz308 + "' group by a.aaz308,a.aae036,a.ead028,a.ead014,a.ead005,a.eac064";
/* 189 */     SQLQuery sQLQuery2 = session.createSQLQuery(sql);
/* 190 */     List<?> list1 = sQLQuery2.list();
/*     */     
/* 192 */     if (list1.size() > 0) {
/* 193 */       Ad13 dto = new Ad13();
/* 194 */       CopyIgnoreProperty.copy(list1.get(0), dto);
/* 195 */       dto.setEad030(new Long("0"));
/* 196 */       dto.setAaa121("D10056");
/* 197 */       dto.setEad040("002");
/* 198 */       dto.setEad130("1");
/* 199 */       dto.setEad028(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[0]).longValue()));
/* 200 */       dto.setEad041(Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list1.get(0))[1]).doubleValue()).doubleValue() / 2.0D));
/*     */       
/* 202 */       dto.setEad014(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[2]).longValue()));
/* 203 */       dto.setAaz308(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[3]).longValue()));
/* 204 */       dto.setEad005((String)((Object[])list1.get(0))[5]);
/*     */       
/* 206 */       String time = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/* 207 */       String datatime = time.substring(0, 10);
/* 208 */       dto.setEad131(DateUtil.stringToDate(datatime, "yyyy-MM-dd"));
/* 209 */       dto.setAae036(HBUtil.getSysdate());
/* 210 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 211 */       session.save(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveAd42(RentCollectionDTO dto) throws AppException {
/* 220 */     HBSession sess = HBUtil.getHBSession();
/* 221 */     dto.setEad143(new Double("0.0"));
/* 222 */     Ad42 ad42 = new Ad42();
/* 223 */     CopyIgnoreProperty.copy(dto, ad42);
/* 224 */     ad42.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 225 */     ad42.setEad144(dto.getEad214());
/* 226 */     ad42.setEad213(dto.getEad213());
/* 227 */     ad42.setEad004("4010101");
/* 228 */     ad42.setEad214(dto.getEad214());
/* 229 */     ad42.setEad215(dto.getEad215());
/* 230 */     ad42.setEad145("01");
/* 231 */     ad42.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 232 */     sess.save(ad42);
/* 233 */     Ad42 ad422 = new Ad42();
/* 234 */     CopyIgnoreProperty.copy(dto, ad422);
/* 235 */     ad422.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 236 */     ad422.setEad144(dto.getEad2142());
/* 237 */     ad422.setEad213(dto.getEad2132());
/* 238 */     ad422.setEad214(dto.getEad2142());
/* 239 */     ad422.setEad215(dto.getEad2152());
/* 240 */     ad422.setEad004("4010102");
/* 241 */     ad422.setEad145("01");
/* 242 */     ad422.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 243 */     sess.save(ad422);
/* 244 */     Ad42 ad423 = new Ad42();
/* 245 */     CopyIgnoreProperty.copy(dto, ad423);
/* 246 */     ad423.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 247 */     ad423.setEad144(dto.getEad2143());
/* 248 */     ad423.setEad213(dto.getEad2133());
/* 249 */     ad423.setEad004("4010101");
/* 250 */     ad423.setEad214(dto.getEad2143());
/* 251 */     ad423.setEad215(dto.getEad2153());
/* 252 */     ad423.setEad145("06");
/* 253 */     ad423.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 254 */     sess.save(ad423);
/* 255 */     Ad42 ad424 = new Ad42();
/* 256 */     CopyIgnoreProperty.copy(dto, ad424);
/* 257 */     ad424.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 258 */     ad424.setEad144(dto.getEad2144());
/* 259 */     ad424.setEad213(dto.getEad2134());
/* 260 */     ad424.setEad214(dto.getEad2144());
/* 261 */     ad424.setEad215(dto.getEad2154());
/* 262 */     ad424.setEad004("4010102");
/* 263 */     ad424.setEad145("06");
/* 264 */     ad424.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 265 */     sess.save(ad424);
/* 266 */     Ad42 ad425s = new Ad42();
/* 267 */     CopyIgnoreProperty.copy(dto, ad425s);
/* 268 */     ad425s.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 269 */     ad425s.setEad144(dto.getEad2145s());
/* 270 */     ad425s.setEad213(dto.getEad2135s());
/* 271 */     ad425s.setEad214(dto.getEad2145s());
/* 272 */     ad425s.setEad215(dto.getEad2155s());
/* 273 */     ad425s.setEad004("5011302");
/* 274 */     ad425s.setEad145("01");
/* 275 */     ad425s.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 276 */     sess.save(ad425s);
/* 277 */     Ad42 ad425a = new Ad42();
/* 278 */     CopyIgnoreProperty.copy(dto, ad425a);
/* 279 */     ad425a.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 280 */     ad425a.setEad144(dto.getEad2145a());
/* 281 */     ad425a.setEad213(dto.getEad2135a());
/* 282 */     ad425a.setEad214(dto.getEad2145a());
/* 283 */     ad425a.setEad215(dto.getEad2155a());
/* 284 */     ad425a.setEad004("5011302");
/* 285 */     ad425a.setEad145("01");
/* 286 */     ad425a.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 287 */     sess.save(ad425a);
/* 288 */     Ad42 ad426 = new Ad42();
/* 289 */     CopyIgnoreProperty.copy(dto, ad426);
/* 290 */     ad426.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 291 */     ad426.setEad144(dto.getEad2146());
/* 292 */     ad426.setEad213(dto.getEad2136());
/* 293 */     ad426.setEad214(dto.getEad2146());
/* 294 */     ad426.setEad215(dto.getEad2156());
/* 295 */     ad426.setEad004("4020101");
/* 296 */     ad426.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 297 */     sess.save(ad426);
/* 298 */     Ad42 ad427 = new Ad42();
/* 299 */     CopyIgnoreProperty.copy(dto, ad427);
/* 300 */     ad427.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 301 */     ad427.setEad144(dto.getEad2147());
/* 302 */     ad427.setEad213(dto.getEad2137());
/* 303 */     ad427.setEad214(dto.getEad2147());
/* 304 */     ad427.setEad215(dto.getEad2157());
/* 305 */     ad427.setEad004("4020102");
/* 306 */     ad427.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 307 */     sess.save(ad427);
/* 308 */     Ad42 ad428 = new Ad42();
/* 309 */     CopyIgnoreProperty.copy(dto, ad428);
/* 310 */     ad428.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 311 */     ad428.setEad144(dto.getEad2148());
/* 312 */     ad428.setEad213(dto.getEad2138());
/* 313 */     ad428.setEad214(dto.getEad2148());
/* 314 */     ad428.setEad215(dto.getEad2158());
/* 315 */     ad428.setEad145("01");
/* 316 */     ad428.setEad004("40301");
/* 317 */     ad428.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 318 */     sess.save(ad428);
/* 319 */     Ad42 ad429 = new Ad42();
/* 320 */     CopyIgnoreProperty.copy(dto, ad429);
/* 321 */     ad429.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 322 */     ad429.setEad144(dto.getEad2149());
/* 323 */     ad429.setEad213(dto.getEad2139());
/* 324 */     ad429.setEad214(dto.getEad2149());
/* 325 */     ad429.setEad215(dto.getEad2159());
/* 326 */     ad429.setEad145("01");
/* 327 */     ad429.setEad004("4040101");
/* 328 */     ad429.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 329 */     sess.save(ad429);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveAd42s(RentCollectionDTO dto) throws AppException {
/* 337 */     dto.setEad144(new Double("0.0"));
/* 338 */     HBSession sess = HBUtil.getHBSession();
/* 339 */     Ad42 ad42 = new Ad42();
/* 340 */     CopyIgnoreProperty.copy(dto, ad42);
/* 341 */     ad42.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 342 */     ad42.setEad214(Double.valueOf(dto.getEad2141().doubleValue() - dto.getEad2145().doubleValue()));
/* 343 */     ad42.setEad143(Double.valueOf(dto.getEad2141().doubleValue() - dto.getEad2145().doubleValue()));
/* 344 */     ad42.setEad215(Double.valueOf(dto.getEad2151().doubleValue() - dto.getEad2155().doubleValue()));
/* 345 */     ad42.setEad004("1040105");
/* 346 */     ad42.setEad213(dto.getEad2131());
/* 347 */     ad42.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 348 */     sess.save(ad42);
/* 349 */     Ad42 ad42s = new Ad42();
/* 350 */     CopyIgnoreProperty.copy(dto, ad42s);
/* 351 */     ad42s.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 352 */     ad42s.setEad214(dto.getEad2141());
/* 353 */     ad42s.setEad143(dto.getEad2141());
/* 354 */     ad42s.setEad215(dto.getEad2151());
/* 355 */     ad42s.setEad004("1040105");
/* 356 */     ad42s.setEad213("100001");
/* 357 */     ad42s.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 358 */     sess.save(ad42s);
/* 359 */     Ad42 ad425 = new Ad42();
/* 360 */     CopyIgnoreProperty.copy(dto, ad425);
/* 361 */     ad425.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 362 */     ad425.setEad143(dto.getEad2145());
/* 363 */     ad425.setEad213(dto.getEad2135());
/* 364 */     ad425.setEad214(dto.getEad2145());
/* 365 */     ad425.setEad215(dto.getEad2155());
/* 366 */     ad425.setEad004("5011302");
/* 367 */     ad425.setEad145("01");
/* 368 */     ad425.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 369 */     sess.save(ad425);
/* 370 */     Ad42 ad426 = new Ad42();
/* 371 */     CopyIgnoreProperty.copy(dto, ad426);
/* 372 */     ad426.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 373 */     ad426.setEad143(dto.getEad2141s());
/* 374 */     ad426.setEad213(dto.getEad2131s());
/* 375 */     ad426.setEad214(dto.getEad2141s());
/* 376 */     ad426.setEad215(dto.getEad2151s());
/* 377 */     ad426.setEad004("10410");
/* 378 */     ad426.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 379 */     sess.save(ad426);
/* 380 */     Ad42 ad428 = new Ad42();
/* 381 */     CopyIgnoreProperty.copy(dto, ad428);
/* 382 */     ad428.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 383 */     ad428.setEad143(dto.getEad2148());
/* 384 */     ad428.setEad213(dto.getEad2138());
/* 385 */     ad428.setEad214(dto.getEad2148());
/* 386 */     ad428.setEad215(dto.getEad2158());
/* 387 */     ad428.setEad004("10407");
/* 388 */     ad428.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 389 */     sess.save(ad428);
/* 390 */     Ad42 ad429 = new Ad42();
/* 391 */     CopyIgnoreProperty.copy(dto, ad429);
/* 392 */     ad429.setEad142(String.valueOf(dto.getEac064().longValue() % 100L) + "鏈堜唤绀句細淇濋櫓鍩洪噾鍦扮◣寰佹敹");
/* 393 */     ad429.setEad143(dto.getEad2149());
/* 394 */     ad429.setEad213(dto.getEad2139());
/* 395 */     ad429.setEad214(dto.getEad2149());
/* 396 */     ad429.setEad215(dto.getEad2159());
/* 397 */     ad429.setEad004("10404");
/* 398 */     ad429.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/* 399 */     sess.save(ad429);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\RentCollectionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
