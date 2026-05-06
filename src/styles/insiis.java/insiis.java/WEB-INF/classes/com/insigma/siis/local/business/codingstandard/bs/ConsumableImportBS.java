/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb22;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.consumableimport.ConsumableImportDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConsumableImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ConsumableImportDTO> check(String listData) throws AppException {
/*  27 */     List<ConsumableImportDTO> batchList = new ArrayList<ConsumableImportDTO>();
/*  28 */     JSONArray list = JSONArray.fromObject(listData);
/*  29 */     for (int i = 0; i < list.size(); i++) {
/*  30 */       JSONObject jObj = list.getJSONObject(i);
/*  31 */       boolean checked = jObj.getBoolean("check");
/*  32 */       if (checked) {
/*  33 */         ConsumableImportDTO dto = new ConsumableImportDTO();
/*  34 */         StringBuffer error = new StringBuffer();
/*  35 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  37 */         if (jObj.containsKey("gan001") && jObj.getString("gan001").trim().length() != 0) {
/*  38 */           dto.setGan001(jObj.getString("gan001"));
/*     */         } else {
/*  40 */           dto.setGan001("");
/*     */         } 
/*  42 */         if (jObj.containsKey("gan002") && jObj.getString("gan002").trim().length() != 0) {
/*  43 */           dto.setGan002(jObj.getString("gan002"));
/*     */         } else {
/*  45 */           dto.setGan002("");
/*     */         } 
/*  47 */         if (jObj.containsKey("gan003") && jObj.getString("gan003").trim().length() != 0) {
/*  48 */           dto.setGan003(jObj.getString("gan003"));
/*     */         } else {
/*  50 */           dto.setGan003("");
/*     */         } 
/*  52 */         if (jObj.containsKey("gan004") && jObj.getString("gan004").trim().length() != 0) {
/*  53 */           dto.setGan004(jObj.getString("gan004"));
/*     */         } else {
/*  55 */           dto.setGan004("");
/*     */         } 
/*  57 */         if (jObj.containsKey("gan005") && jObj.getString("gan005").trim().length() != 0) {
/*  58 */           dto.setGan005(jObj.getString("gan005"));
/*     */         } else {
/*  60 */           dto.setGan005("");
/*     */         } 
/*  62 */         if (jObj.containsKey("gan006") && jObj.getString("gan006").trim().length() != 0) {
/*  63 */           dto.setGan006(jObj.getString("gan006"));
/*     */         } else {
/*  65 */           dto.setGan006("");
/*     */         } 
/*  67 */         if (jObj.containsKey("gan007") && jObj.getString("gan007").trim().length() != 0) {
/*  68 */           dto.setGan007(jObj.getString("gan007"));
/*     */         } else {
/*  70 */           dto.setGan007("");
/*     */         } 
/*  72 */         if (jObj.containsKey("gan008") && jObj.getString("gan008").trim().length() != 0) {
/*  73 */           dto.setGan008(jObj.getString("gan008"));
/*     */         } else {
/*  75 */           dto.setGan008("");
/*     */         } 
/*  77 */         if (jObj.containsKey("gan009") && jObj.getString("gan009").trim().length() != 0) {
/*  78 */           dto.setGan009(jObj.getString("gan009"));
/*     */         } else {
/*  80 */           error.append("鍥藉鍖讳繚鑰楁潗鍒嗙被缂栫爜涓嶈兘涓虹┖!");
/*  81 */           dto.setCheck(Boolean.valueOf(false));
/*  82 */           dto.setError(error.toString());
/*  83 */           batchList.add(dto);
/*     */         } 
/*  85 */         if (jObj.containsKey("gan010") && jObj.getString("gan010").trim().length() != 0) {
/*  86 */           dto.setGan010(jObj.getString("gan010"));
/*     */         } else {
/*  88 */           dto.setGan010("");
/*     */         } 
/*  90 */         if (jObj.containsKey("gan011") && jObj.getString("gan011").trim().length() != 0) {
/*  91 */           dto.setGan011(jObj.getString("gan011"));
/*     */         } else {
/*  93 */           dto.setGan011("");
/*     */         } 
/*  95 */         if (jObj.containsKey("gan012") && jObj.getString("gan012").trim().length() != 0) {
/*  96 */           dto.setGan012(jObj.getString("gan012"));
/*     */         } else {
/*  98 */           dto.setGan012("");
/*     */         } 
/* 100 */         if (jObj.containsKey("gan013") && jObj.getString("gan013").trim().length() != 0) {
/* 101 */           dto.setGan013(jObj.getString("gan013"));
/*     */         } else {
/* 103 */           dto.setGan013("");
/*     */         } 
/* 105 */         if (jObj.containsKey("gan014") && jObj.getString("gan014").trim().length() != 0) {
/* 106 */           dto.setGan014(jObj.getString("gan014"));
/*     */         } else {
/* 108 */           dto.setGan014("");
/*     */         } 
/* 110 */         if (jObj.containsKey("gan015") && jObj.getString("gan015").trim().length() != 0) {
/* 111 */           dto.setGan015(jObj.getString("gan015"));
/*     */         } else {
/* 113 */           dto.setGan015("");
/*     */         } 
/* 115 */         if (jObj.containsKey("gan016") && jObj.getString("gan016").trim().length() != 0) {
/* 116 */           dto.setGan016(jObj.getString("gan016"));
/*     */         } else {
/* 118 */           dto.setGan016("");
/*     */         } 
/* 120 */         if (jObj.containsKey("gan017") && jObj.getString("gan017").trim().length() != 0) {
/* 121 */           dto.setGan017(jObj.getString("gan017"));
/*     */         } else {
/* 123 */           dto.setGan017("");
/*     */         } 
/* 125 */         if (jObj.containsKey("gan018") && jObj.getString("gan018").trim().length() != 0) {
/* 126 */           dto.setGan018(jObj.getString("gan018"));
/*     */         } else {
/* 128 */           dto.setGan018("");
/*     */         } 
/* 130 */         if (jObj.containsKey("gan019") && jObj.getString("gan019").trim().length() != 0) {
/* 131 */           dto.setGan019(jObj.getString("gan019"));
/*     */         } else {
/* 133 */           dto.setGan019("");
/*     */         } 
/* 135 */         if (jObj.containsKey("gan020") && jObj.getString("gan020").trim().length() != 0) {
/* 136 */           dto.setGan020(jObj.getString("gan020"));
/*     */         } else {
/* 138 */           dto.setGan020("");
/*     */         } 
/* 140 */         if (jObj.containsKey("gan021") && jObj.getString("gan021").trim().length() != 0) {
/* 141 */           dto.setGan021(jObj.getString("gan021"));
/*     */         } else {
/* 143 */           dto.setGan021("");
/*     */         } 
/* 145 */         if (jObj.containsKey("gan022") && jObj.getString("gan022").trim().length() != 0) {
/* 146 */           dto.setGan022(jObj.getString("gan022"));
/*     */         } else {
/* 148 */           dto.setGan022("");
/*     */         } 
/* 150 */         if (jObj.containsKey("gan023") && jObj.getString("gan023").trim().length() != 0) {
/* 151 */           dto.setGan023(jObj.getString("gan023"));
/*     */         } else {
/* 153 */           dto.setGan023("");
/*     */         } 
/* 155 */         if (jObj.containsKey("gan024") && jObj.getString("gan024").trim().length() != 0) {
/* 156 */           dto.setGan024(jObj.getString("gan024"));
/*     */         } else {
/* 158 */           dto.setGan024("");
/*     */         } 
/* 160 */         if (jObj.containsKey("gan025") && jObj.getString("gan025").trim().length() != 0) {
/* 161 */           dto.setGan025(jObj.getString("gan025"));
/*     */         } else {
/* 163 */           dto.setGan025("");
/*     */         } 
/* 165 */         if (jObj.containsKey("gan026") && jObj.getString("gan026").trim().length() != 0) {
/* 166 */           dto.setGan026(jObj.getString("gan026"));
/*     */         } else {
/* 168 */           dto.setGan026("");
/*     */         } 
/* 170 */         if (jObj.containsKey("gan027") && jObj.getString("gan027").trim().length() != 0) {
/* 171 */           dto.setGan027(jObj.getString("gan027"));
/*     */         } else {
/* 173 */           dto.setGan027("");
/*     */         } 
/* 175 */         if (jObj.containsKey("gan028") && jObj.getString("gan028").trim().length() != 0) {
/* 176 */           dto.setGan028(jObj.getString("gan028"));
/*     */         } else {
/* 178 */           dto.setGan028("");
/*     */         } 
/* 180 */         if (jObj.containsKey("gan029") && jObj.getString("gan029").trim().length() != 0) {
/* 181 */           dto.setGan029(jObj.getString("gan029"));
/*     */         } else {
/* 183 */           dto.setGan029("");
/*     */         } 
/* 185 */         if (jObj.containsKey("gan030") && jObj.getString("gan030").trim().length() != 0) {
/* 186 */           dto.setGan030(jObj.getString("gan030"));
/*     */         } else {
/* 188 */           dto.setGan030("");
/*     */         } 
/* 190 */         if (jObj.containsKey("gan031") && jObj.getString("gan031").trim().length() != 0) {
/* 191 */           dto.setGan031(jObj.getString("gan031"));
/*     */         } else {
/* 193 */           dto.setGan031("");
/*     */         } 
/* 195 */         if (jObj.containsKey("gan032") && jObj.getString("gan032").trim().length() != 0) {
/* 196 */           dto.setGan032(jObj.getString("gan032"));
/*     */         } else {
/* 198 */           dto.setGan032("");
/*     */         } 
/* 200 */         if (jObj.containsKey("gan033") && jObj.getString("gan033").trim().length() != 0) {
/* 201 */           dto.setGan033(jObj.getString("gan033"));
/*     */         } else {
/* 203 */           dto.setGan033("");
/*     */         } 
/* 205 */         if (jObj.containsKey("gan034") && jObj.getString("gan034").trim().length() != 0) {
/* 206 */           dto.setGan034(jObj.getString("gan034"));
/*     */         } else {
/* 208 */           dto.setGan034("");
/*     */         } 
/* 210 */         if (jObj.containsKey("gan035") && jObj.getString("gan035").trim().length() != 0) {
/* 211 */           dto.setGan035(jObj.getString("gan035"));
/*     */         } else {
/* 213 */           dto.setGan035("");
/*     */         } 
/*     */         
/* 216 */         if (jObj.containsKey("gan036") && jObj.getString("gan036").trim().length() != 0) {
/* 217 */           dto.setGan036(jObj.getString("gan036"));
/*     */         } else {
/* 219 */           dto.setGan036("");
/*     */         } 
/* 221 */         if (jObj.containsKey("gan037") && jObj.getString("gan037").trim().length() != 0) {
/* 222 */           dto.setGan037(jObj.getString("gan037"));
/*     */         } else {
/* 224 */           dto.setGan037("");
/*     */         } 
/* 226 */         if (jObj.containsKey("gan038") && jObj.getString("gan038").trim().length() != 0) {
/* 227 */           dto.setGan038(jObj.getString("gan038"));
/*     */         } else {
/* 229 */           dto.setGan038("");
/*     */         } 
/* 231 */         if (jObj.containsKey("gan039") && jObj.getString("gan039").trim().length() != 0) {
/* 232 */           dto.setGan039(jObj.getString("gan039"));
/*     */         } else {
/* 234 */           dto.setGan039("");
/*     */         } 
/* 236 */         if (jObj.containsKey("gan040") && jObj.getString("gan040").trim().length() != 0) {
/* 237 */           dto.setGan040(jObj.getString("gan040"));
/*     */         } else {
/* 239 */           dto.setGan040("");
/*     */         } 
/* 241 */         if (jObj.containsKey("gan041") && jObj.getString("gan041").trim().length() != 0) {
/* 242 */           dto.setGan041(jObj.getString("gan041"));
/*     */         } else {
/* 244 */           dto.setGan041("");
/*     */         } 
/* 246 */         if (jObj.containsKey("gan042") && jObj.getString("gan042").trim().length() != 0) {
/* 247 */           dto.setGan042(jObj.getString("gan042"));
/*     */         } else {
/* 249 */           dto.setGan042("");
/*     */         } 
/* 251 */         if (jObj.containsKey("gan043") && jObj.getString("gan043").trim().length() != 0) {
/* 252 */           dto.setGan043(jObj.getString("gan043"));
/*     */         } else {
/* 254 */           dto.setGan043("");
/*     */         } 
/* 256 */         if (jObj.containsKey("gan044") && jObj.getString("gan044").trim().length() != 0) {
/* 257 */           dto.setGan044(jObj.getString("gan044"));
/*     */         } else {
/* 259 */           dto.setGan044("");
/*     */         } 
/* 261 */         if (jObj.containsKey("gan045") && jObj.getString("gan045").trim().length() != 0) {
/* 262 */           dto.setGan045(jObj.getString("gan045"));
/*     */         } else {
/* 264 */           dto.setGan045("");
/*     */         } 
/* 266 */         if (jObj.containsKey("gan046") && jObj.getString("gan046").trim().length() != 0) {
/* 267 */           dto.setGan046(jObj.getString("gan046"));
/*     */         } else {
/* 269 */           dto.setGan046("");
/*     */         } 
/* 271 */         if (jObj.containsKey("gan047") && jObj.getString("gan047").trim().length() != 0) {
/* 272 */           dto.setGan047(jObj.getString("gan047"));
/*     */         } else {
/* 274 */           dto.setGan047("");
/*     */         } 
/* 276 */         if (jObj.containsKey("gan048") && jObj.getString("gan048").trim().length() != 0) {
/* 277 */           dto.setGan048(jObj.getString("gan048"));
/*     */         } else {
/* 279 */           dto.setGan048("");
/*     */         } 
/* 281 */         if (jObj.containsKey("gan049") && jObj.getString("gan049").trim().length() != 0) {
/* 282 */           dto.setGan049(jObj.getString("gan049"));
/*     */         } else {
/* 284 */           dto.setGan049("");
/*     */         } 
/* 286 */         if (jObj.containsKey("gan050") && jObj.getString("gan050").trim().length() != 0) {
/* 287 */           dto.setGan050(jObj.getString("gan050"));
/*     */         } else {
/* 289 */           dto.setGan050("");
/*     */         } 
/* 291 */         if (jObj.containsKey("gan051") && jObj.getString("gan051").trim().length() != 0) {
/* 292 */           dto.setGan051(jObj.getString("gan051"));
/*     */         } else {
/* 294 */           dto.setGan051("");
/*     */         } 
/* 296 */         if (jObj.containsKey("gan052") && jObj.getString("gan052").trim().length() != 0) {
/* 297 */           dto.setGan052(jObj.getString("gan052"));
/*     */         } else {
/* 299 */           dto.setGan052("");
/*     */         } 
/* 301 */         if (jObj.containsKey("gan053") && jObj.getString("gan053").trim().length() != 0) {
/* 302 */           dto.setGan053(jObj.getString("gan053"));
/*     */         } else {
/* 304 */           dto.setGan053("");
/*     */         } 
/* 306 */         if (jObj.containsKey("gan054") && jObj.getString("gan054").trim().length() != 0) {
/* 307 */           dto.setGan054(jObj.getString("gan054"));
/*     */         } else {
/* 309 */           dto.setGan054("");
/*     */         } 
/* 311 */         if (jObj.containsKey("gan055") && jObj.getString("gan055").trim().length() != 0) {
/* 312 */           dto.setGan055(jObj.getString("gan055"));
/*     */         } else {
/* 314 */           dto.setGan055("");
/*     */         } 
/* 316 */         if (jObj.containsKey("gan056") && jObj.getString("gan056").trim().length() != 0) {
/* 317 */           dto.setGan056(jObj.getString("gan056"));
/*     */         } else {
/* 319 */           dto.setGan056("");
/*     */         } 
/* 321 */         if (jObj.containsKey("gan057") && jObj.getString("gan057").trim().length() != 0) {
/* 322 */           dto.setGan057(jObj.getString("gan057"));
/*     */         } else {
/* 324 */           dto.setGan057("");
/*     */         } 
/* 326 */         if (jObj.containsKey("gan058") && jObj.getString("gan058").trim().length() != 0) {
/* 327 */           dto.setGan058(jObj.getString("gan058"));
/*     */         } else {
/* 329 */           dto.setGan058("");
/*     */         } 
/* 331 */         if (jObj.containsKey("gan059") && jObj.getString("gan059").trim().length() != 0) {
/* 332 */           dto.setGan059(jObj.getString("gan059"));
/*     */         } else {
/* 334 */           dto.setGan059("");
/*     */         } 
/* 336 */         if (jObj.containsKey("gan060") && jObj.getString("gan060").trim().length() != 0) {
/* 337 */           dto.setGan060(jObj.getString("gan060"));
/*     */         } else {
/* 339 */           dto.setGan060("");
/*     */         } 
/* 341 */         if (jObj.containsKey("gan061") && jObj.getString("gan061").trim().length() != 0) {
/* 342 */           dto.setGan061(jObj.getString("gan061"));
/*     */         } else {
/* 344 */           dto.setGan061("");
/*     */         } 
/* 346 */         if (jObj.containsKey("gan062") && jObj.getString("gan062").trim().length() != 0) {
/* 347 */           dto.setGan062(jObj.getString("gan062"));
/*     */         } else {
/* 349 */           dto.setGan062("");
/*     */         } 
/* 351 */         if (jObj.containsKey("gan063") && jObj.getString("gan063").trim().length() != 0) {
/* 352 */           dto.setGan063(jObj.getString("gan063"));
/*     */         } else {
/* 354 */           dto.setGan063("");
/*     */         } 
/* 356 */         if (jObj.containsKey("gan064") && jObj.getString("gan064").trim().length() != 0) {
/* 357 */           dto.setGan064(jObj.getString("gan064"));
/*     */         } else {
/* 359 */           dto.setGan064("");
/*     */         } 
/* 361 */         if (jObj.containsKey("gan065") && jObj.getString("gan065").trim().length() != 0) {
/* 362 */           dto.setGan065(jObj.getString("gan065"));
/*     */         } else {
/* 364 */           dto.setGan065("");
/*     */         } 
/* 366 */         if (jObj.containsKey("gan066") && jObj.getString("gan066").trim().length() != 0) {
/* 367 */           dto.setGan066(jObj.getString("gan066"));
/*     */         } else {
/* 369 */           dto.setGan066("");
/*     */         } 
/* 371 */         if (jObj.containsKey("gan067") && jObj.getString("gan067").trim().length() != 0) {
/* 372 */           dto.setGan067(jObj.getString("gan067"));
/*     */         } else {
/* 374 */           dto.setGan067("");
/*     */         } 
/* 376 */         if (jObj.containsKey("gan068") && jObj.getString("gan068").trim().length() != 0) {
/* 377 */           dto.setGan068(jObj.getString("gan068"));
/*     */         } else {
/* 379 */           dto.setGan068("");
/*     */         } 
/* 381 */         if (jObj.containsKey("gan069") && jObj.getString("gan069").trim().length() != 0) {
/* 382 */           dto.setGan069(jObj.getString("gan069"));
/*     */         } else {
/* 384 */           dto.setGan069("");
/*     */         } 
/* 386 */         if (jObj.containsKey("gan070") && jObj.getString("gan070").trim().length() != 0) {
/* 387 */           dto.setGan070(jObj.getString("gan070"));
/*     */         } else {
/* 389 */           dto.setGan070("");
/*     */         } 
/* 391 */         if (jObj.containsKey("gan071") && jObj.getString("gan071").trim().length() != 0) {
/* 392 */           dto.setGan071(jObj.getString("gan071"));
/*     */         } else {
/* 394 */           dto.setGan071("");
/*     */         } 
/*     */         
/* 397 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 401 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(ConsumableImportDTO dto) throws AppException {
/* 406 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 408 */       HBUtil.executeUpdate("delete from gb22");
/* 409 */     } catch (Exception e) {
/* 410 */       throw new AppException("鍒犻櫎鍘嗗彶鏁版嵁澶辫触." + e.toString());
/*     */     } 
/* 412 */     List<Gb22> list = DateFactory.JsonOne(Gb22.class, dto.getGrid1Data(), null);
/* 413 */     for (int i = 0; i < list.size(); i++)
/* 414 */       sess.save(list.get(i)); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\ConsumableImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
