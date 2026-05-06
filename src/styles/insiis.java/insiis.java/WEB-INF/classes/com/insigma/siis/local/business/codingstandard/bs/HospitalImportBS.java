/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb01;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.hospitalimport.HospitalImportDTO;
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
/*     */ public class HospitalImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<HospitalImportDTO> check(String listData) throws AppException {
/*  29 */     List<HospitalImportDTO> batchList = new ArrayList<HospitalImportDTO>();
/*  30 */     JSONArray list = JSONArray.fromObject(listData);
/*  31 */     for (int i = 0; i < list.size(); i++) {
/*  32 */       JSONObject jObj = list.getJSONObject(i);
/*  33 */       boolean checked = jObj.getBoolean("check");
/*  34 */       if (checked) {
/*  35 */         HospitalImportDTO dto = new HospitalImportDTO();
/*  36 */         StringBuffer error = new StringBuffer();
/*  37 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  39 */         if (jObj.containsKey("gaa001") && jObj.getString("gaa001").trim().length() != 0) {
/*  40 */           dto.setGaa001(jObj.getString("gaa001"));
/*     */         } else {
/*  42 */           error.append("鍖荤枟鏈烘瀯浠ｇ爜涓嶈兘涓虹┖!");
/*  43 */           dto.setCheck(Boolean.valueOf(false));
/*  44 */           dto.setError(error.toString());
/*  45 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  48 */         if (jObj.containsKey("gaa002") && jObj.getString("gaa002").trim().length() != 0) {
/*  49 */           dto.setGaa002(jObj.getString("gaa002"));
/*     */         } else {
/*  51 */           error.append("鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/*  52 */           dto.setCheck(Boolean.valueOf(false));
/*  53 */           dto.setError(error.toString());
/*  54 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  57 */         if (jObj.containsKey("gaa003") && jObj.getString("gaa003").trim().length() != 0) {
/*  58 */           dto.setGaa003(jObj.getString("gaa003"));
/*     */         } else {
/*  60 */           dto.setGaa003("");
/*     */         } 
/*  62 */         if (jObj.containsKey("gaa004") && jObj.getString("gaa004").trim().length() != 0) {
/*  63 */           dto.setGaa004(jObj.getString("gaa004"));
/*     */         } else {
/*  65 */           error.append("娉曞畾浠ｈ〃浜轰笉鑳戒负绌?");
/*  66 */           dto.setCheck(Boolean.valueOf(false));
/*  67 */           dto.setError(error.toString());
/*  68 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  71 */         if (jObj.containsKey("gaa005") && jObj.getString("gaa005").trim().length() != 0) {
/*  72 */           dto.setGaa005(jObj.getString("gaa005"));
/*     */         } else {
/*  74 */           error.append("娉曚汉鍗曚綅鍚嶇О涓嶈兘涓虹┖!");
/*  75 */           dto.setCheck(Boolean.valueOf(false));
/*  76 */           dto.setError(error.toString());
/*  77 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  80 */         if (jObj.containsKey("gaa006") && jObj.getString("gaa006").trim().length() != 0) {
/*  81 */           dto.setGaa006(jObj.getString("gaa006"));
/*     */         } else {
/*  83 */           error.append("涓昏璐熻矗浜轰笉鑳戒负绌?");
/*  84 */           dto.setCheck(Boolean.valueOf(false));
/*  85 */           dto.setError(error.toString());
/*  86 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  89 */         if (jObj.containsKey("gaa007") && jObj.getString("gaa007").trim().length() != 0) {
/*  90 */           dto.setGaa007(jObj.getString("gaa007"));
/*     */         } else {
/*  92 */           dto.setGaa007("");
/*     */         } 
/*  94 */         if (jObj.containsKey("gaa008") && jObj.getString("gaa008").trim().length() != 0) {
/*  95 */           dto.setGaa008(Long.valueOf(jObj.getLong("gaa008")));
/*     */         } else {
/*  97 */           dto.setGaa008(null);
/*     */         } 
/*  99 */         if (jObj.containsKey("gaa009") && jObj.getString("gaa009").trim().length() != 0) {
/* 100 */           dto.setGaa009(jObj.getString("gaa009"));
/*     */         } else {
/* 102 */           dto.setGaa009("");
/*     */         } 
/* 104 */         if (jObj.containsKey("gaa010") && jObj.getString("gaa010").trim().length() != 0) {
/* 105 */           dto.setGaa010(jObj.getString("gaa010"));
/*     */         } else {
/* 107 */           error.append("缁忚惀鎬ц川涓嶈兘涓虹┖!");
/* 108 */           dto.setCheck(Boolean.valueOf(false));
/* 109 */           dto.setError(error.toString());
/* 110 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 113 */         if (jObj.containsKey("gaa011") && jObj.getString("gaa011").trim().length() != 0) {
/* 114 */           dto.setGaa011(jObj.getString("gaa011"));
/*     */         } else {
/* 116 */           dto.setGaa011("");
/*     */         } 
/* 118 */         if (jObj.containsKey("gaa012") && jObj.getString("gaa012").trim().length() != 0) {
/* 119 */           dto.setGaa012(jObj.getString("gaa012"));
/*     */         } else {
/* 121 */           dto.setGaa012("");
/*     */         } 
/* 123 */         if (jObj.containsKey("gaa013") && jObj.getString("gaa013").trim().length() != 0) {
/* 124 */           dto.setGaa013(jObj.getString("gaa013"));
/*     */         } else {
/* 126 */           error.append("鍦板尯涓嶈兘涓虹┖!");
/* 127 */           dto.setCheck(Boolean.valueOf(false));
/* 128 */           dto.setError(error.toString());
/* 129 */           batchList.add(dto);
/*     */         } 
/* 131 */         if (jObj.containsKey("gaa014") && jObj.getString("gaa014").trim().length() != 0) {
/* 132 */           dto.setGaa014(jObj.getString("gaa014"));
/*     */         } else {
/* 134 */           error.append("鍖荤枟鏈烘瀯绫诲埆涓嶈兘涓虹┖!");
/* 135 */           dto.setCheck(Boolean.valueOf(false));
/* 136 */           dto.setError(error.toString());
/* 137 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 140 */         if (jObj.containsKey("gaa015") && jObj.getString("gaa015").trim().length() != 0) {
/* 141 */           dto.setGaa015(jObj.getString("gaa015"));
/*     */         } else {
/* 143 */           dto.setGaa015("");
/*     */         } 
/* 145 */         if (jObj.containsKey("gaa016") && jObj.getString("gaa016").trim().length() != 0) {
/* 146 */           dto.setGaa016(jObj.getString("gaa016"));
/*     */         } else {
/* 148 */           error.append("鍖婚櫌绛夌骇涓嶈兘涓虹┖!");
/* 149 */           dto.setCheck(Boolean.valueOf(false));
/* 150 */           dto.setError(error.toString());
/* 151 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 154 */         if (jObj.containsKey("gaa017") && jObj.getString("gaa017").trim().length() != 0) {
/* 155 */           dto.setGaa017(jObj.getString("gaa017"));
/*     */         } else {
/* 157 */           dto.setGaa017("");
/*     */         } 
/* 159 */         if (jObj.containsKey("gaa018") && jObj.getString("gaa018").trim().length() != 0) {
/* 160 */           dto.setGaa018(jObj.getString("gaa018"));
/*     */         } else {
/* 162 */           dto.setGaa018("");
/*     */         } 
/* 164 */         if (jObj.containsKey("gaa019") && jObj.getString("gaa019").trim().length() != 0) {
/* 165 */           dto.setGaa019(jObj.getString("gaa019"));
/*     */         } else {
/* 167 */           error.append("缁忔祹绫诲瀷涓嶈兘涓虹┖!");
/* 168 */           dto.setCheck(Boolean.valueOf(false));
/* 169 */           dto.setError(error.toString());
/* 170 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 173 */         if (jObj.containsKey("gaa020") && jObj.getString("gaa020").trim().length() != 0) {
/* 174 */           dto.setGaa020(jObj.getString("gaa020"));
/*     */         } else {
/* 176 */           error.append("閾惰寮€鎴峰悕绉颁笉鑳戒负绌?");
/* 177 */           dto.setCheck(Boolean.valueOf(false));
/* 178 */           dto.setError(error.toString());
/* 179 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 182 */         if (jObj.containsKey("gaa021") && jObj.getString("gaa021").trim().length() != 0) {
/* 183 */           dto.setGaa021(jObj.getString("gaa021"));
/*     */         } else {
/* 185 */           error.append("閾惰璐﹀彿涓嶈兘涓虹┖!");
/* 186 */           dto.setCheck(Boolean.valueOf(false));
/* 187 */           dto.setError(error.toString());
/* 188 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 191 */         if (jObj.containsKey("gaa022") && jObj.getString("gaa022").trim().length() != 0) {
/* 192 */           dto.setGaa022(jObj.getString("gaa022"));
/*     */         } else {
/* 194 */           error.append("寮€鎴烽摱琛屼笉鑳戒负绌?");
/* 195 */           dto.setCheck(Boolean.valueOf(false));
/* 196 */           dto.setError(error.toString());
/* 197 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 200 */         if (jObj.containsKey("gaa023") && jObj.getString("gaa023").trim().length() != 0) {
/* 201 */           dto.setGaa023(jObj.getString("gaa023"));
/*     */         } else {
/* 203 */           error.append("鍖讳繚鍔炵數璇濅笉鑳戒负绌?");
/* 204 */           dto.setCheck(Boolean.valueOf(false));
/* 205 */           dto.setError(error.toString());
/* 206 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 209 */         if (jObj.containsKey("gaa024") && jObj.getString("gaa024").trim().length() != 0) {
/* 210 */           dto.setGaa024(jObj.getString("gaa024"));
/*     */         } else {
/* 212 */           error.append("鍒嗙鍖讳繚闄㈤瀵间笉鑳戒负绌?");
/* 213 */           dto.setCheck(Boolean.valueOf(false));
/* 214 */           dto.setError(error.toString());
/* 215 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 218 */         if (jObj.containsKey("gaa025") && jObj.getString("gaa025").trim().length() != 0) {
/* 219 */           dto.setGaa025(jObj.getString("gaa025"));
/*     */         } else {
/* 221 */           error.append("鍒嗙鍖讳繚闄㈤瀵肩數璇濅笉鑳戒负绌?");
/* 222 */           dto.setCheck(Boolean.valueOf(false));
/* 223 */           dto.setError(error.toString());
/* 224 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 227 */         if (jObj.containsKey("gaa026") && jObj.getString("gaa026").trim().length() != 0) {
/* 228 */           dto.setGaa026(jObj.getString("gaa026"));
/*     */         } else {
/* 230 */           error.append("鍖讳繚鍔炶礋璐ｄ汉涓嶈兘涓虹┖!");
/* 231 */           dto.setCheck(Boolean.valueOf(false));
/* 232 */           dto.setError(error.toString());
/* 233 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 236 */         if (jObj.containsKey("gaa027") && jObj.getString("gaa027").trim().length() != 0) {
/* 237 */           dto.setGaa027(jObj.getString("gaa027"));
/*     */         } else {
/* 239 */           error.append("鍖讳繚鍔炶礋璐ｄ汉鐢佃瘽涓嶈兘涓虹┖!");
/* 240 */           dto.setCheck(Boolean.valueOf(false));
/* 241 */           dto.setError(error.toString());
/* 242 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 245 */         if (jObj.containsKey("gaa028") && jObj.getString("gaa028").trim().length() != 0) {
/* 246 */           dto.setGaa028(jObj.getString("gaa028"));
/*     */         } else {
/* 248 */           error.append("褰撳墠瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 249 */           dto.setCheck(Boolean.valueOf(false));
/* 250 */           dto.setError(error.toString());
/* 251 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 254 */         if (jObj.containsKey("gaa029") && jObj.getString("gaa029").trim().length() != 0) {
/* 255 */           dto.setGaa029(jObj.getString("gaa029"));
/*     */         } else {
/* 257 */           error.append("鍏ュ簱鐘舵€佷笉鑳戒负绌?");
/* 258 */           dto.setCheck(Boolean.valueOf(false));
/* 259 */           dto.setError(error.toString());
/* 260 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 264 */         if (jObj.containsKey("gaa001") && jObj.getString("gaa001").trim().length() != 0) {
/* 265 */           Query query = HBUtil.getHBSession().createQuery("from Gb01 where gaa001=:gaa001");
/* 266 */           query.setString("gaa001", jObj.getString("gaa001"));
/* 267 */           List<Gb01> list1 = query.list();
/* 268 */           if (list1.size() > 0) {
/* 269 */             error.append("璇ュ尰鐤楁満鏋勪唬鐮? + jObj.getString("gaa001") + "鍦ㄧ郴缁熼噷宸插瓨鍦ㄦ暟鎹?");
/* 270 */             dto.setCheck(Boolean.valueOf(false));
/* 271 */             dto.setError(error.toString());
/* 272 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 277 */         batchList.add(dto);
/*     */       } 
/*     */       continue;
/*     */     } 
/* 281 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(HospitalImportDTO dto) throws AppException {
/* 286 */     HBSession sess = HBUtil.getHBSession();
/* 287 */     List<Gb01> list = DateFactory.JsonOne(Gb01.class, dto.getGrid1Data(), null);
/* 288 */     for (int i = 0; i < list.size(); i++)
/* 289 */       sess.save(list.get(i)); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\HospitalImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
