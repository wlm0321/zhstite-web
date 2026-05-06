/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ea30;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class NetContinueAddAutoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void updatePersonInfo(Long aac001) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     String name = "hzzdsh";
/*  56 */     SysCal syscal = new SysCal();
/*  57 */     Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/*  58 */     Ae02 ae02 = new Ae02();
/*  59 */     ae02.setAaz002(aaz002);
/*  60 */     ae02.setAaa121("A21107");
/*  61 */     ae02.setAae002(syscal.getOpym());
/*  62 */     ae02.setAae011(name);
/*  63 */     ae02.setAae217(HBUtil.getSysdate());
/*  64 */     ae02.setAae016("0");
/*  65 */     sess.save(ae02);
/*     */     
/*  67 */     Long aaz308 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  72 */     Query query_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac008='1'");
/*  73 */     query_1.setLong("aac001", aac001.longValue());
/*  74 */     List<Ac02> ac02Lst = query_1.list();
/*  75 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  76 */       for (int i = 0; i < ac02Lst.size(); i++) {
/*  77 */         Ac02 ac02 = ac02Lst.get(i);
/*     */         
/*  79 */         aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/*  80 */         Aa50 aa50 = new Aa50();
/*  81 */         aa50.setAaz308(aaz308);
/*  82 */         aa50.setAaz309("AC05");
/*  83 */         aa50.setAaz002(aaz002);
/*  84 */         aa50.setAae011("hzzdsh");
/*  85 */         aa50.setAae036(HBUtil.getSysdate());
/*  86 */         aa50.setAae016("0");
/*  87 */         sess.save(aa50);
/*     */         
/*  89 */         Ac05 ac05 = new Ac05();
/*  90 */         ac05.setAaz308(aaz308);
/*  91 */         ac05.setAac050("32");
/*  92 */         ac05.setAaz159(ac02.getAaz159());
/*  93 */         ac05.setAae035(syscal.getOpym());
/*  94 */         ac05.setAae160("101");
/*  95 */         ac05.setAae036(HBUtil.getSysdate());
/*  96 */         ac05.setAae011(name);
/*  97 */         sess.save(ac05);
/*  98 */         Ac24 ac24 = new Ac24();
/*  99 */         ac24.setAaz308(aaz308);
/* 100 */         ac24.setEae001("AC02");
/* 101 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 102 */         ac24.setAae122("AAC008");
/* 103 */         ac24.setAae123("1");
/* 104 */         ac24.setAae124("4");
/* 105 */         ac24.setAae121("涓汉鍙備繚鐘舵€?);
/* 106 */         sess.save(ac24);
/*     */         
/* 108 */         Ea30 ea30 = new Ea30();
/* 109 */         CopyIgnoreProperty.copy(ac02, ea30);
/* 110 */         ac02.setAac008("4");
/* 111 */         ac02.setAaz308(aaz308);
/* 112 */         sess.update(ac02);
/* 113 */         ea30.setEac124(Long.valueOf(HBUtil.getSequence("SQ_EAC124")));
/* 114 */         ea30.setAae031(syscal.getOpym());
/* 115 */         ea30.setAaz308(aaz308);
/* 116 */         ea30.setAae002(syscal.getOpym());
/* 117 */         sess.save(ea30);
/*     */       } 
/*     */     }
/*     */     
/* 121 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('12','17') and a.aac031='1'");
/* 122 */     query.setLong("aac001", aac001.longValue());
/* 123 */     List<Ac20> acLst = query.list();
/* 124 */     if (acLst != null && !acLst.isEmpty()) {
/* 125 */       for (int i = 0; i < acLst.size(); i++) {
/* 126 */         Ea31 ea31 = new Ea31();
/* 127 */         Ac20 ac20 = acLst.get(i);
/* 128 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 129 */         ac20.setAac031("3");
/* 130 */         sess.update(ac20);
/* 131 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 132 */         ea31.setAae031(syscal.getOpym());
/* 133 */         ea31.setAae002(syscal.getOpym());
/* 134 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 137 */     sess.flush();
/* 138 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAc20Ea31(Long aac001) throws AppException {
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     String name = "hzzdsh";
/* 145 */     SysCal syscal = new SysCal();
/* 146 */     Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/* 147 */     Ae02 ae02 = new Ae02();
/* 148 */     ae02.setAaz002(aaz002);
/* 149 */     ae02.setAaa121("A21007");
/* 150 */     ae02.setAae002(syscal.getOpym());
/* 151 */     ae02.setAae011(name);
/* 152 */     ae02.setAae217(HBUtil.getSysdate());
/* 153 */     ae02.setAae016("0");
/* 154 */     sess.save(ae02);
/*     */     
/* 156 */     Long aaz308 = null;
/* 157 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001 in (4837,1169,47206,47231,3689)");
/* 158 */     query.setLong("aac001", aac001.longValue());
/* 159 */     List<Ac20> acLst = query.list();
/* 160 */     if (acLst != null && !acLst.isEmpty()) {
/* 161 */       for (int i = 0; i < acLst.size(); i++) {
/* 162 */         Ac20 ac20 = acLst.get(i);
/*     */         
/* 164 */         aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 165 */         Aa50 aa50 = new Aa50();
/* 166 */         aa50.setAaz308(aaz308);
/* 167 */         aa50.setAaz309("AC05");
/* 168 */         aa50.setAaz002(aaz002);
/* 169 */         aa50.setAae011("hzzdsh");
/* 170 */         aa50.setAae036(HBUtil.getSysdate());
/* 171 */         aa50.setAae016("0");
/* 172 */         sess.save(aa50);
/*     */         
/* 174 */         Ac05 ac05 = new Ac05();
/* 175 */         ac05.setAaz308(aaz308);
/* 176 */         ac05.setAac050("31");
/* 177 */         ac05.setAaz159(ac20.getAaz159());
/* 178 */         ac05.setAaz157(ac20.getAaz157());
/* 179 */         ac05.setAae035(syscal.getOpym());
/* 180 */         ac05.setAae160("100");
/* 181 */         ac05.setAae036(HBUtil.getSysdate());
/* 182 */         ac05.setAae011(name);
/* 183 */         sess.save(ac05);
/*     */         
/* 185 */         Ac24 ac24 = new Ac24();
/* 186 */         ac24.setAaz308(aaz308);
/* 187 */         ac24.setEae001("AC20");
/* 188 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 189 */         ac24.setAae122("AAC031");
/* 190 */         ac24.setAae123("1");
/* 191 */         ac24.setAae124("3");
/* 192 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 193 */         sess.save(ac24);
/*     */         
/* 195 */         Ea31 ea31 = new Ea31();
/* 196 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 197 */         ac20.setAac031("3");
/* 198 */         ac20.setAaz308(aaz308);
/* 199 */         sess.update(ac20);
/* 200 */         ea31.setAaz308(aaz308);
/* 201 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 202 */         ea31.setAae031(syscal.getOpym());
/* 203 */         ea31.setAae002(syscal.getOpym());
/* 204 */         ea31.setAac031("3");
/* 205 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 208 */     sess.flush();
/*     */     
/*     */     try {
/* 211 */       CallableStatement proc = sess.connection().prepareCall(
/* 212 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 213 */       proc.setLong(1, aac001.longValue());
/* 214 */       proc.setLong(2, syscal.getOpym().longValue());
/* 215 */       proc.setString(3, "1");
/* 216 */       proc.setString(4, name);
/* 217 */       proc.registerOutParameter(5, 4);
/* 218 */       proc.registerOutParameter(6, 12);
/* 219 */       proc.execute();
/* 220 */       int return_ret = proc.getInt(5);
/* 221 */       String return_msg = proc.getString(6);
/* 222 */       proc.close();
/* 223 */       if (return_ret == -1) {
/* 224 */         throw new AppException(return_msg);
/*     */       }
/* 226 */     } catch (Exception e) {
/* 227 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 229 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void modifyAc20Ea31(Long aac001) throws AppException {
/* 234 */     HBSession sess = HBUtil.getHBSession();
/* 235 */     String name = "hzzdsh";
/* 236 */     SysCal syscal = new SysCal();
/* 237 */     Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/* 238 */     Ae02 ae02 = new Ae02();
/* 239 */     ae02.setAaz002(aaz002);
/* 240 */     ae02.setAaa121("A21010");
/* 241 */     ae02.setAae002(syscal.getOpym());
/* 242 */     ae02.setAae011(name);
/* 243 */     ae02.setAae217(HBUtil.getSysdate());
/* 244 */     ae02.setAae016("0");
/* 245 */     sess.save(ae02);
/* 246 */     Long aaz308 = null;
/* 247 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001");
/* 248 */     query.setLong("aac001", aac001.longValue());
/* 249 */     List<Ac20> acLst = query.list();
/* 250 */     if (acLst != null && !acLst.isEmpty()) {
/* 251 */       for (int i = 0; i < acLst.size(); i++) {
/* 252 */         Ac20 ac20 = acLst.get(i);
/*     */         
/* 254 */         aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 255 */         Aa50 aa50 = new Aa50();
/* 256 */         aa50.setAaz308(aaz308);
/* 257 */         aa50.setAaz309("AC05");
/* 258 */         aa50.setAaz002(aaz002);
/* 259 */         aa50.setAae011("hzzdsh");
/* 260 */         aa50.setAae036(HBUtil.getSysdate());
/* 261 */         aa50.setAae016("0");
/* 262 */         sess.save(aa50);
/*     */         
/* 264 */         Ac05 ac05 = new Ac05();
/* 265 */         ac05.setAaz308(aaz308);
/* 266 */         ac05.setAac050("31");
/* 267 */         ac05.setAaz159(ac20.getAaz159());
/* 268 */         ac05.setAaz157(ac20.getAaz157());
/* 269 */         ac05.setAae035(syscal.getOpym());
/* 270 */         ac05.setAae160("100");
/* 271 */         ac05.setAae036(HBUtil.getSysdate());
/* 272 */         ac05.setAae011(name);
/* 273 */         sess.save(ac05);
/*     */         
/* 275 */         Ac24 ac24 = new Ac24();
/* 276 */         ac24.setAaz308(aaz308);
/* 277 */         ac24.setEae001("AC20");
/* 278 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 279 */         ac24.setAae122("AAC031");
/* 280 */         ac24.setAae123("1");
/* 281 */         ac24.setAae124("3");
/* 282 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 283 */         sess.save(ac24);
/*     */         
/* 285 */         Ea31 ea31 = new Ea31();
/* 286 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 287 */         ac20.setAac031("3");
/* 288 */         ac20.setAaz308(aaz308);
/* 289 */         sess.update(ac20);
/* 290 */         ea31.setAaz308(aaz308);
/* 291 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 292 */         ea31.setAae031(syscal.getOpym());
/* 293 */         ea31.setAae002(syscal.getOpym());
/* 294 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 297 */     sess.flush();
/*     */     
/*     */     try {
/* 300 */       CallableStatement proc = sess.connection().prepareCall(
/* 301 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 302 */       proc.setLong(1, aac001.longValue());
/* 303 */       proc.setLong(2, syscal.getOpym().longValue());
/* 304 */       proc.setString(3, "1");
/* 305 */       proc.setString(4, name);
/* 306 */       proc.registerOutParameter(5, 4);
/* 307 */       proc.registerOutParameter(6, 12);
/* 308 */       proc.execute();
/* 309 */       int return_ret = proc.getInt(5);
/* 310 */       String return_msg = proc.getString(6);
/* 311 */       proc.close();
/* 312 */       if (return_ret == -1) {
/* 313 */         throw new AppException(return_msg);
/*     */       }
/* 315 */     } catch (Exception e) {
/* 316 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 318 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void alertAc20Ea31(Long aac001) throws AppException {
/* 323 */     HBSession sess = HBUtil.getHBSession();
/* 324 */     String name = "hzzdsh";
/* 325 */     SysCal syscal = new SysCal();
/* 326 */     Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/* 327 */     Ae02 ae02 = new Ae02();
/* 328 */     ae02.setAaz002(aaz002);
/* 329 */     ae02.setAaa121("A21011");
/* 330 */     ae02.setAae002(syscal.getOpym());
/* 331 */     ae02.setAae011(name);
/* 332 */     ae02.setAae217(HBUtil.getSysdate());
/* 333 */     ae02.setAae016("0");
/* 334 */     sess.save(ae02);
/*     */     
/* 336 */     Long aaz308 = null;
/* 337 */     Query query = sess.createQuery("from Ac20 a where  a.aac001=:aac001");
/* 338 */     query.setLong("aac001", aac001.longValue());
/* 339 */     List<Ac20> acLst = query.list();
/* 340 */     if (acLst != null && !acLst.isEmpty()) {
/* 341 */       for (int i = 0; i < acLst.size(); i++) {
/* 342 */         Ac20 ac20 = acLst.get(i);
/*     */         
/* 344 */         aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 345 */         Aa50 aa50 = new Aa50();
/* 346 */         aa50.setAaz308(aaz308);
/* 347 */         aa50.setAaz309("AC05");
/* 348 */         aa50.setAaz002(aaz002);
/* 349 */         aa50.setAae011("hzzdsh");
/* 350 */         aa50.setAae036(HBUtil.getSysdate());
/* 351 */         aa50.setAae016("0");
/* 352 */         sess.save(aa50);
/*     */         
/* 354 */         Ac05 ac05 = new Ac05();
/* 355 */         ac05.setAaz308(aaz308);
/* 356 */         ac05.setAac050("31");
/* 357 */         ac05.setAaz159(ac20.getAaz159());
/* 358 */         ac05.setAaz157(ac20.getAaz157());
/* 359 */         ac05.setAae035(syscal.getOpym());
/* 360 */         ac05.setAae160("100");
/* 361 */         ac05.setAae036(HBUtil.getSysdate());
/* 362 */         ac05.setAae011(name);
/* 363 */         sess.save(ac05);
/*     */         
/* 365 */         Ac24 ac24 = new Ac24();
/* 366 */         ac24.setAaz308(aaz308);
/* 367 */         ac24.setEae001("AC20");
/* 368 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 369 */         ac24.setAae122("AAC031");
/* 370 */         ac24.setAae123("1");
/* 371 */         ac24.setAae124("3");
/* 372 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 373 */         sess.save(ac24);
/*     */         
/* 375 */         Ea31 ea31 = new Ea31();
/* 376 */         CopyIgnoreProperty.copy(ac20, ea31);
/* 377 */         ac20.setAac031("3");
/* 378 */         ac20.setAaz308(aaz308);
/* 379 */         sess.update(ac20);
/* 380 */         ea31.setAaz308(aaz308);
/* 381 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 382 */         ea31.setAae031(syscal.getOpym());
/* 383 */         ea31.setAae002(syscal.getOpym());
/* 384 */         ea31.setAac031("3");
/* 385 */         sess.save(ea31);
/*     */       } 
/*     */     }
/* 388 */     sess.flush();
/*     */     
/*     */     try {
/* 391 */       CallableStatement proc = sess.connection().prepareCall(
/* 392 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandless(?,?,?,?,?,?)}");
/* 393 */       proc.setLong(1, aac001.longValue());
/* 394 */       proc.setLong(2, syscal.getOpym().longValue());
/* 395 */       proc.setString(3, "1");
/* 396 */       proc.setString(4, name);
/* 397 */       proc.registerOutParameter(5, 4);
/* 398 */       proc.registerOutParameter(6, 12);
/* 399 */       proc.execute();
/* 400 */       int return_ret = proc.getInt(5);
/* 401 */       String return_msg = proc.getString(6);
/* 402 */       proc.close();
/* 403 */       if (return_ret == -1) {
/* 404 */         throw new AppException(return_msg);
/*     */       }
/* 406 */     } catch (Exception e) {
/* 407 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetContinueAddAutoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
