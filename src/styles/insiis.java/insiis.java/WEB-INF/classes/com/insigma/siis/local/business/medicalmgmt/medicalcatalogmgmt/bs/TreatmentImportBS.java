/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*     */ import com.insigma.siis.local.module.medicalmgmt.treatmentimport.TreatmentImportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.treatmentimport.TreatmentImportInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.ImeMnemonicCode;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TreatmentImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<TreatmentImportInfoDTO> checktreatmentinfo(List<TreatmentImportInfoDTO> items) throws AppException {
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     for (TreatmentImportInfoDTO dto : items) {
/*  27 */       StringBuffer error = new StringBuffer();
/*  28 */       if (dto.getAae031() == null) {
/*  29 */         if (dto.getAke001().equals("") || dto.getAke001() == null) {
/*  30 */           error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖");
/*  31 */           dto.setErrorMessage(error.toString());
/*  32 */           dto.setFlag("0");
/*     */         
/*     */         }
/*     */         else {
/*     */           
/*  37 */           List<Ka03> list = session.createQuery("from Ka03 where aae100='1' and ake001 =:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999)").setString("ake001", dto.getAke001()).list();
/*  38 */           if (list.size() > 0) {
/*  39 */             error.append("璇ュ尰淇濈紪鐮佽瘖鐤楀凡瀛樺湪");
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
/* 120 */         if (dto.getAka065_6() == null || dto.getAka065_6().equals("")) {
/* 121 */           error.append("灞呮皯姣斾緥涓嶈兘涓虹┖");
/* 122 */           dto.setErrorMessage(error.toString());
/* 123 */           dto.setFlag("0");
/*     */         } else {
/* 125 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 126 */           query2.setLong("aaa102", (new Long(dto.getAka065_6())).longValue());
/* 127 */           List<Aa10> list = query2.list();
/* 128 */           if (list.size() <= 0) {
/* 129 */             error.append("灞呮皯璇ユ瘮渚嬩笉瀛樺湪");
/* 130 */             dto.setErrorMessage(error.toString());
/* 131 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 135 */         if (dto.getAka065_2() == null || dto.getAka065_2().equals("")) {
/* 136 */           error.append("绂讳紤姣斾緥涓嶈兘涓虹┖");
/* 137 */           dto.setErrorMessage(error.toString());
/* 138 */           dto.setFlag("0");
/*     */         } else {
/* 140 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 141 */           query2.setLong("aaa102", (new Long(dto.getAka065_2())).longValue());
/* 142 */           List<Aa10> list = query2.list();
/* 143 */           if (list.size() <= 0) {
/* 144 */             error.append("绂讳紤姣斾緥涓嶅瓨鍦?);
/* 145 */             dto.setErrorMessage(error.toString());
/* 146 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 150 */         if (dto.getAka065_3() == null || dto.getAka065_3().equals("")) {
/* 151 */           error.append("鑰佸姙娉曟瘮渚嬩笉鑳戒负绌?);
/* 152 */           dto.setErrorMessage(error.toString());
/* 153 */           dto.setFlag("0");
/*     */         } else {
/* 155 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 156 */           query2.setLong("aaa102", (new Long(dto.getAka065_3())).longValue());
/* 157 */           List<Aa10> list = query2.list();
/* 158 */           if (list.size() <= 0) {
/* 159 */             error.append("璇ヨ€佸姙娉曟瘮渚嬩笉瀛樺湪");
/* 160 */             dto.setErrorMessage(error.toString());
/* 161 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 165 */         if (dto.getAka065_4() == null || dto.getAka065_4().equals("")) {
/* 166 */           error.append("宸ヤ激姣斾緥涓嶈兘涓虹┖");
/* 167 */           dto.setErrorMessage(error.toString());
/* 168 */           dto.setFlag("0");
/*     */         } else {
/* 170 */           Query query2 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 171 */           query2.setLong("aaa102", (new Long(dto.getAka065_4())).longValue());
/* 172 */           List<Aa10> list = query2.list();
/* 173 */           if (list.size() <= 0) {
/* 174 */             error.append("璇ュ伐浼ゆ瘮渚嬩笉瀛樺湪");
/* 175 */             dto.setErrorMessage(error.toString());
/* 176 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */         
/* 180 */         if (dto.getAka065_5() == null || dto.getAka065_5().equals("")) {
/* 181 */           dto.setErrorMessage("鐢熻偛姣斾緥涓嶈兘涓虹┖");
/* 182 */           dto.setFlag("0"); continue;
/*     */         } 
/* 184 */         Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 185 */         query1.setLong("aaa102", (new Long(dto.getAka065_5())).longValue());
/* 186 */         List<Aa10> aa10lst = query1.list();
/* 187 */         if (aa10lst.size() <= 0) {
/* 188 */           dto.setErrorMessage("璇ユ瘮渚嬩笉瀛樺湪");
/* 189 */           dto.setFlag("0");
/*     */         } 
/*     */         continue;
/*     */       } 
/* 193 */       if (dto.getAke001().equals("") || dto.getAke001() == null) {
/* 194 */         error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖");
/* 195 */         dto.setErrorMessage(error.toString());
/* 196 */         dto.setFlag("0"); continue;
/*     */       } 
/* 198 */       Query query = session.createQuery("from Ka03 where aae100='1' and ake001 =:ake001");
/* 199 */       query.setParameter("ake001", dto.getAke001());
/* 200 */       List<Ka03> ka03lst = query.list();
/* 201 */       if (ka03lst.size() <= 0) {
/* 202 */         error.append("璇ュ尰鍖讳繚缂栫爜璇婄枟涓嶅瓨鍦ㄦ垨宸茬粡澶辨晥");
/* 203 */         dto.setErrorMessage(error.toString());
/* 204 */         dto.setFlag("0"); continue;
/*     */       } 
/* 206 */       if (dto.getAae031().longValue() < ((Ka03)ka03lst.get(0)).getAae030().longValue()) {
/* 207 */         error.append("鍋滅敤鏃堕棿灏忎簬寮€濮嬫椂闂?);
/* 208 */         dto.setErrorMessage(error.toString());
/* 209 */         dto.setFlag("0"); continue;
/*     */       } 
/* 211 */       if (((Ka03)ka03lst.get(0)).getAae031() != null)
/*     */       {
/*     */         
/* 214 */         if (dto.getAae031().longValue() > ((Ka03)ka03lst.get(0)).getAae031().longValue()) {
/* 215 */           error.append("鐜板仠鐢ㄦ椂闂村ぇ浜庡凡鍋滅敤鏃堕棿");
/* 216 */           dto.setErrorMessage(error.toString());
/* 217 */           dto.setFlag("0");
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 225 */     return items;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(TreatmentImportDTO info) throws AppException {
/* 230 */     HBSession session = HBUtil.getHBSession();
/* 231 */     for (TreatmentImportInfoDTO dto : info.getItems()) {
/*     */       
/* 233 */       if (dto.getAae031().longValue() == 0L || dto.getAae031() == null) {
/*     */         
/* 235 */         Ka03 ka031 = new Ka03();
/* 236 */         if (dto.getAae031().equals("0") || dto.getAae031().longValue() == 0L) {
/* 237 */           dto.setAae031(null);
/*     */         }
/* 239 */         CopyIgnoreProperty.copy(dto, ka031);
/* 240 */         ka031.setAaz231(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz231"))));
/* 241 */         ka031.setAke003("2");
/* 242 */         ka031.setAaa027("330400");
/* 243 */         ka031.setAka038("1");
/* 244 */         ka031.setAae100("1");
/* 245 */         ka031.setAka022("1");
/* 246 */         ka031.setAja006("1");
/* 247 */         ka031.setAla011("1");
/* 248 */         ka031.setAma011("1");
/* 249 */         ka031.setAka031("0");
/* 250 */         ka031.setAka032("0");
/* 251 */         ka031.setAka033("1");
/* 252 */         ka031.setAka036("0");
/* 253 */         ka031.setAka034("0");
/* 254 */         ka031.setEke039(ImeMnemonicCode.getImeCOde(dto.getAke002(), 1));
/* 255 */         ka031.setEke040(ImeMnemonicCode.getImeCOde(dto.getAke002(), 3));
/* 256 */         ka031.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 257 */         ka031.setAae036(HBUtil.getSysdate());
/* 258 */         ka031.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 259 */         ka031.setAae015(HBUtil.getSysdate());
/* 260 */         ka031.setAae016("1");
/* 261 */         session.save(ka031);
/*     */         
/* 263 */         for (int j = 0; j < 6; j++) {
/* 264 */           Ka21 ka21 = new Ka21();
/* 265 */           if (j == 0) {
/* 266 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 267 */             query1.setLong("aaa102", (new Long(dto.getAka065_1())).longValue());
/* 268 */             List<Aa10> aa10lst = query1.list();
/* 269 */             if (aa10lst.size() > 0) {
/* 270 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 272 */             ka21.setAka065(dto.getAka065_1());
/* 273 */             ka21.setEae020("20");
/* 274 */             ka21.setEka018("10");
/*     */           } 
/* 276 */           if (j == 1) {
/* 277 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 278 */             query1.setLong("aaa102", (new Long(dto.getAka065_2())).longValue());
/* 279 */             List<Aa10> aa10lst = query1.list();
/* 280 */             if (aa10lst.size() > 0) {
/* 281 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 283 */             ka21.setAka065(dto.getAka065_2());
/* 284 */             ka21.setEae020("20");
/* 285 */             ka21.setEka018("30");
/*     */           } 
/* 287 */           if (j == 2) {
/* 288 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065' and aaa102 =:aaa102");
/* 289 */             query1.setLong("aaa102", (new Long(dto.getAka065_3())).longValue());
/* 290 */             List<Aa10> aa10lst = query1.list();
/* 291 */             if (aa10lst.size() > 0) {
/* 292 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 294 */             ka21.setAka065(dto.getAka065_3());
/* 295 */             ka21.setEae020("27");
/* 296 */             ka21.setEka018("40");
/*     */           } 
/* 298 */           if (j == 3) {
/* 299 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 300 */             query1.setLong("aaa102", (new Long(dto.getAka065_4())).longValue());
/* 301 */             List<Aa10> aa10lst = query1.list();
/* 302 */             if (aa10lst.size() > 0) {
/* 303 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 305 */             ka21.setAka065(dto.getAka065_4());
/* 306 */             ka21.setEae020("30");
/* 307 */             ka21.setEka018("60");
/*     */           } 
/* 309 */           if (j == 4) {
/* 310 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 311 */             query1.setLong("aaa102", (new Long(dto.getAka065_5())).longValue());
/* 312 */             List<Aa10> aa10lst = query1.list();
/* 313 */             if (aa10lst.size() > 0) {
/* 314 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 316 */             ka21.setAka065(dto.getAka065_5());
/* 317 */             ka21.setEae020("40");
/* 318 */             ka21.setEka018("70");
/*     */           } 
/* 320 */           if (j == 5) {
/* 321 */             Query query1 = session.createQuery("from Aa10 where aaa100='AKA065'  and aaa102 =:aaa102");
/* 322 */             query1.setLong("aaa102", (new Long(dto.getAka065_6())).longValue());
/* 323 */             List<Aa10> aa10lst = query1.list();
/* 324 */             if (aa10lst.size() > 0) {
/* 325 */               ka21.setAka057(new Double(((Aa10)aa10lst.get(0)).getAaa105()));
/*     */             }
/* 327 */             ka21.setAka065(dto.getAka065_6());
/* 328 */             ka21.setEae020("25");
/* 329 */             ka21.setEka018("80");
/*     */           } 
/* 331 */           ka21.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 332 */           ka21.setAke001(dto.getAke001());
/* 333 */           ka21.setAae030(dto.getAae030());
/* 334 */           if (!dto.getAae030().equals("") && dto.getAae031() != null && !dto.getAae030().equals("0") && dto.getAae031().longValue() != 0L) {
/* 335 */             ka21.setAae031(dto.getAae030());
/*     */           }
/* 337 */           ka21.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 338 */           ka21.setAae036(HBUtil.getSysdate());
/* 339 */           ka21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 340 */           ka21.setAae015(HBUtil.getSysdate());
/* 341 */           ka21.setAae016("1");
/* 342 */           ka21.setAae100("1");
/* 343 */           ka21.setAae013("鎵归噺瀵煎叆");
/* 344 */           session.save(ka21);
/*     */         }  continue;
/*     */       } 
/* 347 */       Query query = session.createQuery("from Ka03 where aae100='1' and ake001 =:ake001");
/* 348 */       query.setParameter("ake001", dto.getAke001());
/* 349 */       List<Ka03> ka03lst = query.list();
/* 350 */       Ka03 ka03 = new Ka03();
/* 351 */       ka03 = ka03lst.get(0);
/* 352 */       ka03.setAae031(dto.getAae031());
/* 353 */       ka03.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 354 */       ka03.setAae015(HBUtil.getSysdate());
/* 355 */       session.update(ka03);
/* 356 */       Query query_ka21 = session.createQuery("from Ka21 where ake001 =:ake001");
/*     */       
/* 358 */       query_ka21.setParameter("ake001", dto.getAke001());
/* 359 */       List<Ka21> ka21lst = query_ka21.list();
/* 360 */       for (int i = 0; i < ka21lst.size(); i++) {
/* 361 */         Ka21 ka21 = new Ka21();
/* 362 */         ka21 = ka21lst.get(i);
/* 363 */         ka21.setAae031(dto.getAae031());
/* 364 */         ka21.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 365 */         ka21.setAae015(HBUtil.getSysdate());
/* 366 */         session.update(ka21);
/*     */       } 
/*     */     } 
/*     */     
/* 370 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\TreatmentImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
