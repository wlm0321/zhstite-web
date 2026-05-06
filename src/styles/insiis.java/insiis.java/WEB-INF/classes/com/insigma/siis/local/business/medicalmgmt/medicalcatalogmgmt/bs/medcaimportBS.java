/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medcaimport.medcaimportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medcaimport.medcainfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class medcaimportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<medcainfoDTO> checkmedcainfo(List<medcainfoDTO> items) throws AppException {
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     for (medcainfoDTO dto : items) {
/*  27 */       StringBuffer error = new StringBuffer();
/*  28 */       if (dto.getAae031() == null) {
/*  29 */         if (dto.getAke001() == null || dto.getAke001().equals("")) {
/*  30 */           error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖");
/*  31 */           dto.setErrorMessage(error.toString());
/*  32 */           dto.setFlag("0");
/*     */         
/*     */         }
/*     */         else {
/*     */           
/*  37 */           List<Ka02> list = session.createQuery("from Ka02 where aae100='1' and ake001 =:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ").setString("ake001", dto.getAke001()).list();
/*  38 */           if (list.size() > 0) {
/*  39 */             error.append("璇ュ尰淇濈紪鐮佽嵂鍝佸凡瀛樺湪");
/*  40 */             dto.setErrorMessage(error.toString());
/*  41 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*  44 */         if (dto.getAke002() == null || dto.getAke002().equals("")) {
/*  45 */           error.append("鍖讳繚涓枃鍚嶇О涓嶈兘涓虹┖");
/*  46 */           dto.setErrorMessage(error.toString());
/*  47 */           dto.setFlag("0");
/*     */         } 
/*  49 */         if (dto.getAae030() == null || dto.getAae030().equals("")) {
/*  50 */           error.append("寮€濮嬫椂闂翠笉鑳戒负绌?);
/*  51 */           dto.setErrorMessage(error.toString());
/*  52 */           dto.setFlag("0");
/*     */         }
/*  54 */         else if (dto.getAae030().toString().length() != 8) {
/*  55 */           error.append("寮€濮嬫椂闂存牸寮忎笉姝ｇ‘");
/*  56 */           dto.setErrorMessage(error.toString());
/*  57 */           dto.setFlag("0");
/*     */         }
/*  59 */         else if (dto.getAae031() != null && !dto.getAae031().equals("")) {
/*  60 */           if (dto.getAae031().toString().length() != 8) {
/*  61 */             error.append("缁撴潫鏃堕棿鏍煎紡涓嶆纭?);
/*  62 */             dto.setErrorMessage(error.toString());
/*  63 */             dto.setFlag("0");
/*     */           }
/*  65 */           else if (dto.getAae030().longValue() > dto.getAae031().longValue()) {
/*  66 */             error.append("寮€濮嬫椂闂翠笉鑳藉ぇ浜庣粨鏉熸椂闂?);
/*  67 */             dto.setErrorMessage(error.toString());
/*  68 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  75 */         if (dto.getAka063() == null || dto.getAka063().equals("")) {
/*  76 */           error.append("鏀惰垂绫诲埆涓嶈兘涓虹┖");
/*  77 */           dto.setErrorMessage(error.toString());
/*  78 */           dto.setFlag("0");
/*     */         } else {
/*  80 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA063'  and aaa102 =:aaa102");
/*  81 */           query2.setLong("aaa102", (new Long(dto.getAka063())).longValue());
/*  82 */           List<Aa10> list = query2.list();
/*  83 */           if (list.size() <= 0) {
/*  84 */             error.append("鏀惰垂绫诲埆涓嶅瓨鍦?);
/*  85 */             dto.setErrorMessage(error.toString());
/*  86 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/*  90 */         if (dto.getAka039() == null || dto.getAka039().equals("")) {
/*  91 */           error.append("鐩綍鑼冨洿涓嶈兘涓虹┖");
/*  92 */           dto.setErrorMessage(error.toString());
/*  93 */           dto.setFlag("0");
/*     */         } else {
/*  95 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA039' and aae100=1 and aaa102 =:aaa102");
/*  96 */           query2.setLong("aaa102", (new Long(dto.getAka039())).longValue());
/*  97 */           List<Aa10> list = query2.list();
/*  98 */           if (list.size() <= 0) {
/*  99 */             error.append("鐩綍鑼冨洿涓嶅瓨鍦?);
/* 100 */             dto.setErrorMessage(error.toString());
/* 101 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 105 */         if (dto.getAka065_1() == null || dto.getAka065_1().equals("")) {
/* 106 */           error.append("鍩烘湰鍖荤枟姣斾緥涓嶈兘涓虹┖");
/* 107 */           dto.setErrorMessage(error.toString());
/* 108 */           dto.setFlag("0");
/*     */         } else {
/* 110 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 111 */           query2.setLong("aaa102", (new Long(dto.getAka065_1())).longValue());
/* 112 */           List<Aa10> list = query2.list();
/* 113 */           if (list.size() <= 0) {
/* 114 */             error.append("鍩烘湰鍖荤枟璇ユ瘮渚嬩笉瀛樺湪");
/* 115 */             dto.setErrorMessage(error.toString());
/* 116 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 120 */         if (dto.getAka065_2() == null || dto.getAka065_2().equals("")) {
/* 121 */           error.append("绂讳紤姣斾緥涓嶈兘涓虹┖");
/* 122 */           dto.setErrorMessage(error.toString());
/* 123 */           dto.setFlag("0");
/*     */         } else {
/* 125 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 126 */           query2.setLong("aaa102", (new Long(dto.getAka065_2())).longValue());
/* 127 */           List<Aa10> list = query2.list();
/* 128 */           if (list.size() <= 0) {
/* 129 */             error.append("绂讳紤姣斾緥涓嶅瓨鍦?);
/* 130 */             dto.setErrorMessage(error.toString());
/* 131 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 135 */         if (dto.getAka065_3() == null || dto.getAka065_3().equals("")) {
/* 136 */           error.append("鑰佸姙娉曟瘮渚嬩笉鑳戒负绌?);
/* 137 */           dto.setErrorMessage(error.toString());
/* 138 */           dto.setFlag("0");
/*     */         } else {
/* 140 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 141 */           query2.setLong("aaa102", (new Long(dto.getAka065_3())).longValue());
/* 142 */           List<Aa10> list = query2.list();
/* 143 */           if (list.size() <= 0) {
/* 144 */             error.append("璇ヨ€佸姙娉曟瘮渚嬩笉瀛樺湪");
/* 145 */             dto.setErrorMessage(error.toString());
/* 146 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 150 */         if (dto.getAka065_4() == null || dto.getAka065_4().equals("")) {
/* 151 */           error.append("宸ヤ激姣斾緥涓嶈兘涓虹┖");
/* 152 */           dto.setErrorMessage(error.toString());
/* 153 */           dto.setFlag("0");
/*     */         } else {
/* 155 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 156 */           query2.setLong("aaa102", (new Long(dto.getAka065_4())).longValue());
/* 157 */           List<Aa10> list = query2.list();
/* 158 */           if (list.size() <= 0) {
/* 159 */             error.append("璇ュ伐浼ゆ瘮渚嬩笉瀛樺湪");
/* 160 */             dto.setErrorMessage(error.toString());
/* 161 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 165 */         if (dto.getAka065_5() == null || dto.getAka065_5().equals("")) {
/* 166 */           dto.setErrorMessage("鐢熻偛姣斾緥涓嶈兘涓虹┖");
/* 167 */           dto.setFlag("0");
/*     */         } else {
/* 169 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 170 */           query2.setLong("aaa102", (new Long(dto.getAka065_5())).longValue());
/* 171 */           List<Aa10> list = query2.list();
/* 172 */           if (list.size() <= 0) {
/* 173 */             dto.setErrorMessage("璇ユ瘮渚嬩笉瀛樺湪");
/* 174 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 178 */         if (dto.getAka065_6() == null || dto.getAka065_6().equals("")) {
/* 179 */           dto.setErrorMessage("灞呮皯鍖荤枟姣斾緥涓嶈兘涓虹┖");
/* 180 */           dto.setFlag("0"); continue;
/*     */         } 
/* 182 */         Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 183 */         query1.setLong("aaa102", (new Long(dto.getAka065_6())).longValue());
/* 184 */         List<Aa10> aa10lst = query1.list();
/* 185 */         if (aa10lst.size() <= 0) {
/* 186 */           dto.setErrorMessage("璇ユ瘮渚嬩笉瀛樺湪");
/* 187 */           dto.setFlag("0");
/*     */         } 
/*     */         continue;
/*     */       } 
/* 191 */       if (dto.getAke001().equals("") || dto.getAke001() == null) {
/* 192 */         error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖");
/* 193 */         dto.setErrorMessage(error.toString());
/* 194 */         dto.setFlag("0"); continue;
/*     */       } 
/* 196 */       Query query = session.createQuery("from Ka02 where aae100='1' and ake001 =:ake001   ");
/* 197 */       query.setParameter("ake001", dto.getAke001());
/* 198 */       List<Ka02> ka02lst = query.list();
/* 199 */       if (ka02lst.size() <= 0) {
/* 200 */         error.append("璇ュ尰鍖讳繚缂栫爜鑽搧涓嶅瓨鍦ㄦ垨宸茬粡澶辨晥");
/* 201 */         dto.setErrorMessage(error.toString());
/* 202 */         dto.setFlag("0"); continue;
/*     */       } 
/* 204 */       if (dto.getAae031().longValue() < ((Ka02)ka02lst.get(0)).getAae030().longValue()) {
/* 205 */         error.append("鍋滅敤鏃堕棿灏忎簬寮€濮嬫椂闂?);
/* 206 */         dto.setErrorMessage(error.toString());
/* 207 */         dto.setFlag("0"); continue;
/*     */       } 
/* 209 */       if (((Ka02)ka02lst.get(0)).getAae031() != null)
/*     */       {
/*     */         
/* 212 */         if (dto.getAae031().longValue() > ((Ka02)ka02lst.get(0)).getAae031().longValue()) {
/* 213 */           error.append("鐜板仠鐢ㄦ椂闂村ぇ浜庡凡鍋滅敤鏃堕棿");
/* 214 */           dto.setErrorMessage(error.toString());
/* 215 */           dto.setFlag("0");
/*     */         } 
/*     */       }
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
/* 228 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(medcaimportDTO info) throws AppException {
/* 234 */     HBSession session = HBUtil.getHBSession();
/* 235 */     for (medcainfoDTO dto : info.getItems()) {
/*     */       
/* 237 */       if (dto.getAae031().longValue() == 0L || dto.getAae031() == null) {
/*     */         
/* 239 */         Ka02 ka021 = new Ka02();
/* 240 */         if (dto.getAae031().equals("0") || dto.getAae031().longValue() == 0L) {
/* 241 */           dto.setAae031(null);
/*     */         }
/* 243 */         CopyIgnoreProperty.copy(dto, ka021);
/* 244 */         ka021.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 245 */         ka021.setAke003("1");
/* 246 */         ka021.setAaa027("330400");
/* 247 */         ka021.setAka038("1");
/* 248 */         ka021.setAae100("1");
/* 249 */         ka021.setAka022("1");
/* 250 */         ka021.setAja006("1");
/* 251 */         ka021.setAla011("1");
/* 252 */         ka021.setAma011("1");
/* 253 */         ka021.setAka031("0");
/* 254 */         ka021.setAka032("0");
/* 255 */         ka021.setAka033("1");
/* 256 */         ka021.setAka036("0");
/* 257 */         ka021.setAka034("0");
/* 258 */         ka021.setEke039(ImeMnemonicCode.getImeCOde(dto.getAke002(), 1));
/* 259 */         ka021.setEke040(ImeMnemonicCode.getImeCOde(dto.getAke002(), 3));
/* 260 */         ka021.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 261 */         ka021.setAae036(HBUtil.getSysdate());
/* 262 */         ka021.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 263 */         ka021.setAae015(HBUtil.getSysdate());
/* 264 */         ka021.setAae016("1");
/* 265 */         ka021.setAka047("2");
/* 266 */         session.save(ka021);
/*     */         
/* 268 */         for (int j = 0; j < 6; j++) {
/* 269 */           Ka21 ka21 = new Ka21();
/* 270 */           if (j == 0) {
/* 271 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 272 */             query1.setLong("aaa102", (new Long(dto.getAka065_1())).longValue());
/* 273 */             List<Aa10> aa10lst = query1.list();
/* 274 */             if (aa10lst.size() > 0) {
/* 275 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 277 */             ka21.setAka065(dto.getAka065_1());
/* 278 */             ka21.setEae020("20");
/* 279 */             ka21.setEka018("10");
/*     */           } 
/* 281 */           if (j == 1) {
/* 282 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 283 */             query1.setLong("aaa102", (new Long(dto.getAka065_2())).longValue());
/* 284 */             List<Aa10> aa10lst = query1.list();
/* 285 */             if (aa10lst.size() > 0) {
/* 286 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 288 */             ka21.setAka065(dto.getAka065_2());
/* 289 */             ka21.setEae020("20");
/* 290 */             ka21.setEka018("30");
/*     */           } 
/* 292 */           if (j == 2) {
/* 293 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065' and aaa102 =:aaa102");
/* 294 */             query1.setLong("aaa102", (new Long(dto.getAka065_3())).longValue());
/* 295 */             List<Aa10> aa10lst = query1.list();
/* 296 */             if (aa10lst.size() > 0) {
/* 297 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 299 */             ka21.setAka065(dto.getAka065_3());
/* 300 */             ka21.setEae020("27");
/* 301 */             ka21.setEka018("40");
/*     */           } 
/* 303 */           if (j == 3) {
/* 304 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 305 */             query1.setLong("aaa102", (new Long(dto.getAka065_4())).longValue());
/* 306 */             List<Aa10> aa10lst = query1.list();
/* 307 */             if (aa10lst.size() > 0) {
/* 308 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 310 */             ka21.setAka065(dto.getAka065_4());
/* 311 */             ka21.setEae020("30");
/* 312 */             ka21.setEka018("60");
/*     */           } 
/* 314 */           if (j == 4) {
/* 315 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 316 */             query1.setLong("aaa102", (new Long(dto.getAka065_5())).longValue());
/* 317 */             List<Aa10> aa10lst = query1.list();
/* 318 */             if (aa10lst.size() > 0) {
/* 319 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 321 */             ka21.setAka065(dto.getAka065_5());
/* 322 */             ka21.setEae020("40");
/* 323 */             ka21.setEka018("70");
/*     */           } 
/* 325 */           if (j == 5) {
/* 326 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 327 */             query1.setLong("aaa102", (new Long(dto.getAka065_6())).longValue());
/* 328 */             List<Aa10> aa10lst = query1.list();
/* 329 */             if (aa10lst.size() > 0) {
/* 330 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 332 */             ka21.setAka065(dto.getAka065_6());
/* 333 */             ka21.setEae020("25");
/* 334 */             ka21.setEka018("80");
/*     */           } 
/* 336 */           ka21.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 337 */           ka21.setAke001(dto.getAke001());
/* 338 */           ka21.setAae030(dto.getAae030());
/* 339 */           if (!dto.getAae030().equals("") && dto.getAae031() != null && !dto.getAae030().equals("0") && dto.getAae031().longValue() != 0L) {
/* 340 */             ka21.setAae031(dto.getAae030());
/*     */           }
/* 342 */           ka21.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 343 */           ka21.setAae036(HBUtil.getSysdate());
/* 344 */           ka21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 345 */           ka21.setAae015(HBUtil.getSysdate());
/* 346 */           ka21.setAae016("1");
/* 347 */           ka21.setAae100("1");
/* 348 */           ka21.setAae013("鎵归噺瀵煎叆");
/* 349 */           session.save(ka21);
/*     */         }  continue;
/*     */       } 
/* 352 */       Query query = session.createQuery("from Ka02 where aae100='1' and ake001 =:ake001");
/* 353 */       query.setParameter("ake001", dto.getAke001());
/* 354 */       List<Ka02> ka02lst = query.list();
/* 355 */       Ka02 ka02 = new Ka02();
/* 356 */       ka02 = ka02lst.get(0);
/* 357 */       ka02.setAae031(dto.getAae031());
/* 358 */       ka02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 359 */       ka02.setAae015(HBUtil.getSysdate());
/* 360 */       session.update(ka02);
/* 361 */       Query query_ka21 = session.createQuery("from Ka21 where ake001 =:ake001");
/*     */       
/* 363 */       query_ka21.setParameter("ake001", dto.getAke001());
/* 364 */       List<Ka21> ka21lst = query_ka21.list();
/* 365 */       for (int i = 0; i < ka21lst.size(); i++) {
/* 366 */         Ka21 ka21 = new Ka21();
/* 367 */         ka21 = ka21lst.get(i);
/* 368 */         ka21.setAae031(dto.getAae031());
/* 369 */         ka21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 370 */         ka21.setAae015(HBUtil.getSysdate());
/* 371 */         session.update(ka21);
/*     */       } 
/*     */     } 
/*     */     
/* 375 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\medcaimportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
