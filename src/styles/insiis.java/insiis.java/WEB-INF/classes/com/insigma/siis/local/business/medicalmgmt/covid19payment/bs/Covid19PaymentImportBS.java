/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.covid19payment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.covid19payment.entity.Kc85;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.medicalmgmt.covid19paymentimport.Covid19PaymentImportDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class Covid19PaymentImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Covid19PaymentImportDTO> check(String listData) throws AppException {
/*  30 */     List<Covid19PaymentImportDTO> batchList = new ArrayList<Covid19PaymentImportDTO>();
/*  31 */     JSONArray list = JSONArray.fromObject(listData);
/*  32 */     for (int i = 0; i < list.size(); i++) {
/*  33 */       JSONObject jObj = list.getJSONObject(i);
/*  34 */       boolean checked = jObj.getBoolean("check");
/*  35 */       if (checked) {
/*  36 */         Covid19PaymentImportDTO dto = new Covid19PaymentImportDTO();
/*  37 */         StringBuffer error = new StringBuffer();
/*  38 */         dto.setCheck(Boolean.valueOf(true));
/*  39 */         dto.setNum(Long.valueOf(jObj.getLong("num")));
/*     */         
/*  41 */         if (jObj.containsKey("aae002")) {
/*  42 */           dto.setAae002(jObj.getString("aae002"));
/*     */         } else {
/*  44 */           error.append("娓呯畻鏈熷埆涓嶈兘涓虹┖!");
/*  45 */           dto.setCheck(Boolean.valueOf(false));
/*  46 */           dto.setError(error.toString());
/*  47 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  50 */         if (jObj.containsKey("aab303")) {
/*  51 */           dto.setAab303(jObj.getString("aab303"));
/*     */         } else {
/*  53 */           error.append("灏卞尰鐪佷笉鑳戒负绌?");
/*  54 */           dto.setCheck(Boolean.valueOf(false));
/*  55 */           dto.setError(error.toString());
/*  56 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  59 */         if (jObj.containsKey("aab302")) {
/*  60 */           dto.setAab302(jObj.getString("aab302"));
/*     */         } else {
/*  62 */           error.append("灏卞尰鍦颁笉鑳戒负绌?");
/*  63 */           dto.setCheck(Boolean.valueOf(false));
/*  64 */           dto.setError(error.toString());
/*  65 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  68 */         if (jObj.containsKey("aab300")) {
/*  69 */           dto.setAab300(jObj.getString("aab300"));
/*     */         } else {
/*  71 */           error.append("鍙備繚鐪佷笉鑳戒负绌?");
/*  72 */           dto.setCheck(Boolean.valueOf(false));
/*  73 */           dto.setError(error.toString());
/*  74 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  77 */         if (jObj.containsKey("aab301")) {
/*  78 */           dto.setAab301(jObj.getString("aab301"));
/*     */         } else {
/*  80 */           error.append("鍙備繚鍦颁笉鑳戒负绌?");
/*  81 */           dto.setCheck(Boolean.valueOf(false));
/*  82 */           dto.setError(error.toString());
/*  83 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  86 */         if (jObj.containsKey("aaz107")) {
/*  87 */           dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*     */         } else {
/*  89 */           error.append("鍖荤枟鏈烘瀯鏈湴浠ｇ爜涓嶈兘涓虹┖!");
/*  90 */           dto.setCheck(Boolean.valueOf(false));
/*  91 */           dto.setError(error.toString());
/*  92 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  95 */         if (jObj.containsKey("aaz108")) {
/*  96 */           dto.setAaz108(Long.valueOf(jObj.getLong("aaz108")));
/*     */         } else {
/*  98 */           error.append("鍖荤枟鏈烘瀯寮傚湴浠ｇ爜涓嶈兘涓虹┖!");
/*  99 */           dto.setCheck(Boolean.valueOf(false));
/* 100 */           dto.setError(error.toString());
/* 101 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 104 */         if (jObj.containsKey("aae044")) {
/* 105 */           dto.setAae044(jObj.getString("aae044"));
/*     */         } else {
/* 107 */           error.append("鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/* 108 */           dto.setCheck(Boolean.valueOf(false));
/* 109 */           dto.setError(error.toString());
/* 110 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 113 */         if (jObj.containsKey("aka101")) {
/* 114 */           dto.setAka101(jObj.getString("aka101"));
/*     */         } else {
/* 116 */           error.append("鍖婚櫌绛夌骇涓嶈兘涓虹┖!");
/* 117 */           dto.setCheck(Boolean.valueOf(false));
/* 118 */           dto.setError(error.toString());
/* 119 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 122 */         if (jObj.containsKey("aka130")) {
/* 123 */           dto.setAka130(jObj.getString("aka130"));
/*     */         } else {
/* 125 */           error.append("鍖荤枟绫诲埆涓嶈兘涓虹┖!");
/* 126 */           dto.setCheck(Boolean.valueOf(false));
/* 127 */           dto.setError(error.toString());
/* 128 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 131 */         if (jObj.containsKey("aaz216")) {
/* 132 */           dto.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/*     */         } else {
/* 134 */           error.append("缁撶畻淇℃伅id涓嶈兘涓虹┖!");
/* 135 */           dto.setCheck(Boolean.valueOf(false));
/* 136 */           dto.setError(error.toString());
/* 137 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 140 */         if (jObj.containsKey("ake010")) {
/* 141 */           dto.setAke010(jObj.getString("ake010"));
/*     */         } else {
/* 143 */           error.append("缁撶畻鏃ユ湡涓嶈兘涓虹┖!");
/* 144 */           dto.setCheck(Boolean.valueOf(false));
/* 145 */           dto.setError(error.toString());
/* 146 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 149 */         if (jObj.containsKey("aac003")) {
/* 150 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/* 152 */           error.append("鎮ｈ€呭鍚嶄笉鑳戒负绌?");
/* 153 */           dto.setCheck(Boolean.valueOf(false));
/* 154 */           dto.setError(error.toString());
/* 155 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 158 */         if (jObj.containsKey("aaa029")) {
/* 159 */           dto.setAaa029(jObj.getString("aaa029"));
/*     */         } else {
/* 161 */           error.append("璇佷欢绫诲瀷涓嶈兘涓虹┖!");
/* 162 */           dto.setCheck(Boolean.valueOf(false));
/* 163 */           dto.setError(error.toString());
/* 164 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 167 */         if (jObj.containsKey("aae135")) {
/* 168 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/* 170 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/* 171 */           dto.setCheck(Boolean.valueOf(false));
/* 172 */           dto.setError(error.toString());
/* 173 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 176 */         if (jObj.containsKey("aac002")) {
/* 177 */           dto.setAac002(Long.valueOf(jObj.getLong("aac002")));
/*     */         } else {
/* 179 */           error.append("骞撮緞涓嶈兘涓虹┖!");
/* 180 */           dto.setCheck(Boolean.valueOf(false));
/* 181 */           dto.setError(error.toString());
/* 182 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 185 */         if (jObj.containsKey("aac004")) {
/* 186 */           dto.setAac004(jObj.getString("aac004"));
/*     */         } else {
/* 188 */           error.append("鎬у埆涓嶈兘涓虹┖!");
/* 189 */           dto.setCheck(Boolean.valueOf(false));
/* 190 */           dto.setError(error.toString());
/* 191 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 194 */         if (jObj.containsKey("aae005")) {
/* 195 */           dto.setAae005(jObj.getString("aae005"));
/*     */         } else {
/* 197 */           error.append("鑱旂郴鏂瑰紡涓嶈兘涓虹┖!");
/* 198 */           dto.setCheck(Boolean.valueOf(false));
/* 199 */           dto.setError(error.toString());
/* 200 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 203 */         if (jObj.containsKey("aab304")) {
/* 204 */           dto.setAab304(jObj.getString("aab304"));
/*     */         } else {
/* 206 */           error.append("灏卞尰鍦扮偣涓嶈兘涓虹┖!");
/* 207 */           dto.setCheck(Boolean.valueOf(false));
/* 208 */           dto.setError(error.toString());
/* 209 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 212 */         if (jObj.containsKey("akc191")) {
/* 213 */           dto.setAkc191(jObj.getString("akc191"));
/*     */         } else {
/* 215 */           error.append("璇婃柇绫诲瀷涓嶈兘涓虹┖!");
/* 216 */           dto.setCheck(Boolean.valueOf(false));
/* 217 */           dto.setError(error.toString());
/* 218 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 221 */         if (jObj.containsKey("ekc005")) {
/* 222 */           dto.setEkc005(jObj.getString("ekc005"));
/*     */         } else {
/* 224 */           error.append("鍑洪櫌涓昏瘖鏂笉鑳戒负绌?");
/* 225 */           dto.setCheck(Boolean.valueOf(false));
/* 226 */           dto.setError(error.toString());
/* 227 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 230 */         if (jObj.containsKey("akc196")) {
/* 231 */           dto.setAkc196(jObj.getString("akc196"));
/*     */         } else {
/* 233 */           error.append("鍑洪櫌涓昏瘖鏂紪鐮佷笉鑳戒负绌?");
/* 234 */           dto.setCheck(Boolean.valueOf(false));
/* 235 */           dto.setError(error.toString());
/* 236 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 239 */         if (jObj.containsKey("ekc006")) {
/* 240 */           dto.setEkc006(jObj.getString("ekc006"));
/*     */         } else {
/* 242 */           dto.setEkc006("");
/*     */         } 
/* 244 */         if (jObj.containsKey("akc197")) {
/* 245 */           dto.setAkc197(jObj.getString("akc197"));
/*     */         } else {
/* 247 */           dto.setAkc197("");
/*     */         } 
/* 249 */         if (jObj.containsKey("ekc007")) {
/* 250 */           dto.setEkc007(jObj.getString("ekc007"));
/*     */         } else {
/* 252 */           dto.setEkc007("");
/*     */         } 
/* 254 */         if (jObj.containsKey("akc198")) {
/* 255 */           dto.setAkc198(jObj.getString("akc198"));
/*     */         } else {
/* 257 */           dto.setAkc198("");
/*     */         } 
/* 259 */         if (jObj.containsKey("ekz013")) {
/* 260 */           dto.setEkz013(jObj.getString("ekz013"));
/*     */         } else {
/* 262 */           dto.setEkz013("");
/*     */         } 
/* 264 */         if (jObj.containsKey("aae140")) {
/* 265 */           dto.setAae140(jObj.getString("aae140"));
/*     */         } else {
/* 267 */           error.append("闄╃涓嶈兘涓虹┖!");
/* 268 */           dto.setCheck(Boolean.valueOf(false));
/* 269 */           dto.setError(error.toString());
/* 270 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 273 */         if (jObj.containsKey("eke130")) {
/* 274 */           dto.setEke130(jObj.getString("eke130"));
/*     */         } else {
/* 276 */           error.append("鍏ラ櫌鏃ユ湡涓嶈兘涓虹┖!");
/* 277 */           dto.setCheck(Boolean.valueOf(false));
/* 278 */           dto.setError(error.toString());
/* 279 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 282 */         if (jObj.containsKey("eke131")) {
/* 283 */           dto.setEke131(jObj.getString("eke131"));
/*     */         } else {
/* 285 */           error.append("鍑洪櫌鏃ユ湡涓嶈兘涓虹┖!");
/* 286 */           dto.setCheck(Boolean.valueOf(false));
/* 287 */           dto.setError(error.toString());
/* 288 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 291 */         if (jObj.containsKey("akc264")) {
/* 292 */           dto.setAkc264(Double.valueOf(jObj.getDouble("akc264")));
/*     */         } else {
/* 294 */           error.append("鎬诲尰鐤楄垂鐢ㄤ笉鑳戒负绌?");
/* 295 */           dto.setCheck(Boolean.valueOf(false));
/* 296 */           dto.setError(error.toString());
/* 297 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 300 */         if (jObj.containsKey("akc253")) {
/* 301 */           dto.setAkc253(Double.valueOf(jObj.getDouble("akc253")));
/*     */         } else {
/* 303 */           error.append("闈炲尰鐤楄垂鐢ㄤ笉鑳戒负绌?");
/* 304 */           dto.setCheck(Boolean.valueOf(false));
/* 305 */           dto.setError(error.toString());
/* 306 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 309 */         if (jObj.containsKey("eke060")) {
/* 310 */           dto.setEke060(Double.valueOf(jObj.getDouble("eke060")));
/*     */         } else {
/* 312 */           error.append("涓嶅悎鐞嗚垂鐢ㄤ笉鑳戒负绌?");
/* 313 */           dto.setCheck(Boolean.valueOf(false));
/* 314 */           dto.setError(error.toString());
/* 315 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 318 */         if (jObj.containsKey("akb081")) {
/* 319 */           dto.setAkb081(Double.valueOf(jObj.getDouble("akb081")));
/*     */         } else {
/* 321 */           error.append("鏍稿噯鎬诲尰鐤楄垂鐢ㄤ笉鑳戒负绌?");
/* 322 */           dto.setCheck(Boolean.valueOf(false));
/* 323 */           dto.setError(error.toString());
/* 324 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 327 */         if (jObj.containsKey("elc007")) {
/* 328 */           dto.setElc007(Double.valueOf(jObj.getDouble("elc007")));
/*     */         } else {
/* 330 */           error.append("鍖讳繚鏀粯鎬婚涓嶈兘涓虹┖!");
/* 331 */           dto.setCheck(Boolean.valueOf(false));
/* 332 */           dto.setError(error.toString());
/* 333 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 336 */         if (jObj.containsKey("ake039")) {
/* 337 */           dto.setAke039(Double.valueOf(jObj.getDouble("ake039")));
/*     */         } else {
/* 339 */           error.append("鑱屽伐灞呮皯鍖讳繚鏀粯閲戦涓嶈兘涓虹┖!");
/* 340 */           dto.setCheck(Boolean.valueOf(false));
/* 341 */           dto.setError(error.toString());
/* 342 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 345 */         if (jObj.containsKey("ake029")) {
/* 346 */           dto.setAke029(Double.valueOf(jObj.getDouble("ake029")));
/*     */         } else {
/* 348 */           error.append("琛ュ厖淇濋櫓鏀粯閲戦涓嶈兘涓虹┖!");
/* 349 */           dto.setCheck(Boolean.valueOf(false));
/* 350 */           dto.setError(error.toString());
/* 351 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 354 */         if (jObj.containsKey("eke045")) {
/* 355 */           dto.setEke045(Double.valueOf(jObj.getDouble("eke045")));
/*     */         } else {
/* 357 */           error.append("鍖荤枟鏁戝姪閲戦涓嶈兘涓虹┖!");
/* 358 */           dto.setCheck(Boolean.valueOf(false));
/* 359 */           dto.setError(error.toString());
/* 360 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 363 */         if (jObj.containsKey("akb067")) {
/* 364 */           dto.setAkb067(Double.valueOf(jObj.getDouble("akb067")));
/*     */         } else {
/* 366 */           error.append("涓汉璐熸媴閲戦涓嶈兘涓虹┖!");
/* 367 */           dto.setCheck(Boolean.valueOf(false));
/* 368 */           dto.setError(error.toString());
/* 369 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 372 */         if (jObj.containsKey("akb068")) {
/* 373 */           dto.setAkb068(Double.valueOf(jObj.getDouble("akb068")));
/*     */         } else {
/* 375 */           error.append("鍦版柟璐㈡斂琛ュ姪閲戦涓嶈兘涓虹┖!");
/* 376 */           dto.setCheck(Boolean.valueOf(false));
/* 377 */           dto.setError(error.toString());
/* 378 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 381 */         if (jObj.containsKey("aae013")) {
/* 382 */           dto.setAae013(jObj.getString("aae013"));
/*     */         } else {
/* 384 */           dto.setAae013("");
/*     */         } 
/*     */         
/* 387 */         Query query = HBUtil.getHBSession().createQuery("from Kc85 where aaz216=:aaz216 ");
/* 388 */         query.setLong("aaz216", dto.getAaz216().longValue());
/* 389 */         List<Kc85> list1 = query.list();
/* 390 */         if (list1.size() > 0) {
/* 391 */           dto.setCheck(Boolean.valueOf(false));
/* 392 */           dto.setError("璇ョ粨绠椾俊鎭痠d宸插瓨鍦ㄥ鍏ユ暟鎹紝涓嶅厑璁搁噸澶嶅鍏?");
/* 393 */           batchList.add(dto);
/*     */         }
/*     */         else {
/*     */           
/* 397 */           batchList.add(dto);
/*     */         } 
/*     */       } 
/* 400 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(Covid19PaymentImportDTO dto) throws AppException {
/* 405 */     HBSession sess = HBUtil.getHBSession();
/* 406 */     List<Kc85> list = DateFactory.JsonOne(Kc85.class, dto.getGrid1Data(), null);
/* 407 */     for (int i = 0; i < list.size(); i++) {
/* 408 */       ((Kc85)list.get(i)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 409 */       ((Kc85)list.get(i)).setAae036(HBUtil.getSysdate());
/* 410 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\covid19payment\bs\Covid19PaymentImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
