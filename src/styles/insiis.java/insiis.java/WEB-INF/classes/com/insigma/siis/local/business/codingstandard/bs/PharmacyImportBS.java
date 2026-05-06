/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb02;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.pharmacyimport.PharmacyImportDTO;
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
/*     */ public class PharmacyImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PharmacyImportDTO> check(String listData) throws AppException {
/*  29 */     List<PharmacyImportDTO> batchList = new ArrayList<PharmacyImportDTO>();
/*  30 */     JSONArray list = JSONArray.fromObject(listData);
/*  31 */     for (int i = 0; i < list.size(); i++) {
/*  32 */       JSONObject jObj = list.getJSONObject(i);
/*  33 */       boolean checked = jObj.getBoolean("check");
/*  34 */       if (checked) {
/*  35 */         PharmacyImportDTO dto = new PharmacyImportDTO();
/*  36 */         StringBuffer error = new StringBuffer();
/*  37 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  39 */         if (jObj.containsKey("gab001") && jObj.getString("gab001").trim().length() != 0) {
/*  40 */           dto.setGab001(jObj.getString("gab001"));
/*     */         } else {
/*  42 */           error.append("闆跺敭鑽簵浠ｇ爜涓嶈兘涓虹┖!");
/*  43 */           dto.setCheck(Boolean.valueOf(false));
/*  44 */           dto.setError(error.toString());
/*  45 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  48 */         if (jObj.containsKey("gab002") && jObj.getString("gab002").trim().length() != 0) {
/*  49 */           dto.setGab002(jObj.getString("gab002"));
/*     */         } else {
/*  51 */           error.append("闆跺敭鑽簵鍚嶇О涓嶈兘涓虹┖!");
/*  52 */           dto.setCheck(Boolean.valueOf(false));
/*  53 */           dto.setError(error.toString());
/*  54 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  57 */         if (jObj.containsKey("gab003") && jObj.getString("gab003").trim().length() != 0) {
/*  58 */           dto.setGab003(jObj.getString("gab003"));
/*     */         } else {
/*  60 */           error.append("缁熶竴绀句細淇＄敤浠ｇ爜涓嶈兘涓虹┖!");
/*  61 */           dto.setCheck(Boolean.valueOf(false));
/*  62 */           dto.setError(error.toString());
/*  63 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  66 */         if (jObj.containsKey("gab004") && jObj.getString("gab004").trim().length() != 0) {
/*  67 */           dto.setGab004(jObj.getString("gab004"));
/*     */         } else {
/*  69 */           error.append("娉曞畾浠ｈ〃浜轰笉鑳戒负绌?");
/*  70 */           dto.setCheck(Boolean.valueOf(false));
/*  71 */           dto.setError(error.toString());
/*  72 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  75 */         if (jObj.containsKey("gab005") && jObj.getString("gab005").trim().length() != 0) {
/*  76 */           dto.setGab005(jObj.getString("gab005"));
/*     */         } else {
/*  78 */           error.append("娉ㄥ唽璧勬湰涓嶈兘涓虹┖!");
/*  79 */           dto.setCheck(Boolean.valueOf(false));
/*  80 */           dto.setError(error.toString());
/*  81 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  84 */         if (jObj.containsKey("gab006") && jObj.getString("gab006").trim().length() != 0) {
/*  85 */           dto.setGab006(jObj.getString("gab006"));
/*     */         } else {
/*  87 */           error.append("娉曞畾浠ｈ〃浜鸿瘉浠剁被鍨嬩笉鑳戒负绌?");
/*  88 */           dto.setCheck(Boolean.valueOf(false));
/*  89 */           dto.setError(error.toString());
/*  90 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  93 */         if (jObj.containsKey("gab007") && jObj.getString("gab007").trim().length() != 0) {
/*  94 */           dto.setGab007(jObj.getString("gab007"));
/*     */         } else {
/*  96 */           dto.setGab007("");
/*     */         } 
/*  98 */         if (jObj.containsKey("gab008") && jObj.getString("gab008").trim().length() != 0) {
/*  99 */           dto.setGab008(jObj.getString("gab008"));
/*     */         } else {
/* 101 */           error.append("浣忔墍涓嶈兘涓虹┖!");
/* 102 */           dto.setCheck(Boolean.valueOf(false));
/* 103 */           dto.setError(error.toString());
/* 104 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 107 */         if (jObj.containsKey("gab009") && jObj.getString("gab009").trim().length() != 0) {
/* 108 */           dto.setGab009(jObj.getString("gab009"));
/*     */         } else {
/* 110 */           error.append("鑽搧缁忚惀璁稿彲璇佸彿涓嶈兘涓虹┖!");
/* 111 */           dto.setCheck(Boolean.valueOf(false));
/* 112 */           dto.setError(error.toString());
/* 113 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 116 */         if (jObj.containsKey("gab010") && jObj.getString("gab010").trim().length() != 0) {
/* 117 */           dto.setGab010(jObj.getString("gab010"));
/*     */         } else {
/* 119 */           error.append("缁忚惀鏂瑰紡涓嶈兘涓虹┖!");
/* 120 */           dto.setCheck(Boolean.valueOf(false));
/* 121 */           dto.setError(error.toString());
/* 122 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 125 */         if (jObj.containsKey("gab011") && jObj.getString("gab011").trim().length() != 0) {
/* 126 */           dto.setGab011(jObj.getString("gab011"));
/*     */         } else {
/* 128 */           error.append("鍙戣瘉鏃ユ湡涓嶈兘涓虹┖!");
/* 129 */           dto.setCheck(Boolean.valueOf(false));
/* 130 */           dto.setError(error.toString());
/* 131 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 134 */         if (jObj.containsKey("gab012") && jObj.getString("gab012").trim().length() != 0) {
/* 135 */           dto.setGab012(jObj.getString("gab012"));
/*     */         } else {
/* 137 */           error.append("鏈夋晥鏈熻嚦涓嶈兘涓虹┖!");
/* 138 */           dto.setCheck(Boolean.valueOf(false));
/* 139 */           dto.setError(error.toString());
/* 140 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 143 */         if (jObj.containsKey("gab013") && jObj.getString("gab013").trim().length() != 0) {
/* 144 */           dto.setGab013(jObj.getString("gab013"));
/*     */         } else {
/* 146 */           error.append("缁忚惀鑼冨洿涓嶈兘涓虹┖!");
/* 147 */           dto.setCheck(Boolean.valueOf(false));
/* 148 */           dto.setError(error.toString());
/* 149 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 152 */         if (jObj.containsKey("gab014") && jObj.getString("gab014").trim().length() != 0) {
/* 153 */           dto.setGab014(jObj.getString("gab014"));
/*     */         } else {
/* 155 */           error.append("浼佷笟璐熻矗浜轰笉鑳戒负绌?");
/* 156 */           dto.setCheck(Boolean.valueOf(false));
/* 157 */           dto.setError(error.toString());
/* 158 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 161 */         if (jObj.containsKey("gab015") && jObj.getString("gab015").trim().length() != 0) {
/* 162 */           dto.setGab015(jObj.getString("gab015"));
/*     */         } else {
/* 164 */           error.append("浼佷笟璐熻矗浜鸿仈绯绘柟寮忎笉鑳戒负绌?");
/* 165 */           dto.setCheck(Boolean.valueOf(false));
/* 166 */           dto.setError(error.toString());
/* 167 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 170 */         if (jObj.containsKey("gab016") && jObj.getString("gab016").trim().length() != 0) {
/* 171 */           dto.setGab016(jObj.getString("gab016"));
/*     */         } else {
/* 173 */           error.append("缁忚惀鐘舵€佷笉鑳戒负绌?");
/* 174 */           dto.setCheck(Boolean.valueOf(false));
/* 175 */           dto.setError(error.toString());
/* 176 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 179 */         if (jObj.containsKey("gab017") && jObj.getString("gab017").trim().length() != 0) {
/* 180 */           dto.setGab017(jObj.getString("gab017"));
/*     */         } else {
/* 182 */           error.append("鍦板尯涓嶈兘涓虹┖!");
/* 183 */           dto.setCheck(Boolean.valueOf(false));
/* 184 */           dto.setError(error.toString());
/* 185 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 188 */         if (jObj.containsKey("gab018") && jObj.getString("gab018").trim().length() != 0) {
/* 189 */           dto.setGab018(jObj.getString("gab018"));
/*     */         } else {
/* 191 */           dto.setGab018("");
/*     */         } 
/* 193 */         if (jObj.containsKey("gab019") && jObj.getString("gab019").trim().length() != 0) {
/* 194 */           dto.setGab019(jObj.getString("gab019"));
/*     */         } else {
/* 196 */           error.append("閾惰寮€鎴峰悕绉颁笉鑳戒负绌?");
/* 197 */           dto.setCheck(Boolean.valueOf(false));
/* 198 */           dto.setError(error.toString());
/* 199 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 202 */         if (jObj.containsKey("gab020") && jObj.getString("gab020").trim().length() != 0) {
/* 203 */           dto.setGab020(jObj.getString("gab020"));
/*     */         } else {
/* 205 */           error.append("閾惰璐﹀彿涓嶈兘涓虹┖!");
/* 206 */           dto.setCheck(Boolean.valueOf(false));
/* 207 */           dto.setError(error.toString());
/* 208 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 211 */         if (jObj.containsKey("gab021") && jObj.getString("gab021").trim().length() != 0) {
/* 212 */           dto.setGab021(jObj.getString("gab021"));
/*     */         } else {
/* 214 */           error.append("鍖讳繚鑱旂郴浜轰笉鑳戒负绌?");
/* 215 */           dto.setCheck(Boolean.valueOf(false));
/* 216 */           dto.setError(error.toString());
/* 217 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 220 */         if (jObj.containsKey("gab022") && jObj.getString("gab022").trim().length() != 0) {
/* 221 */           dto.setGab022(jObj.getString("gab022"));
/*     */         } else {
/* 223 */           error.append("鍖讳繚鑱旂郴浜虹數璇濅笉鑳戒负绌?");
/* 224 */           dto.setCheck(Boolean.valueOf(false));
/* 225 */           dto.setError(error.toString());
/* 226 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 229 */         if (jObj.containsKey("gab023") && jObj.getString("gab023").trim().length() != 0) {
/* 230 */           dto.setGab023(jObj.getString("gab023"));
/*     */         } else {
/* 232 */           dto.setGab023("");
/*     */         } 
/* 234 */         if (jObj.containsKey("gab024") && jObj.getString("gab024").trim().length() != 0) {
/* 235 */           dto.setGab024(jObj.getString("gab024"));
/*     */         } else {
/* 237 */           error.append("褰撳墠瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 238 */           dto.setCheck(Boolean.valueOf(false));
/* 239 */           dto.setError(error.toString());
/* 240 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 243 */         if (jObj.containsKey("gab025") && jObj.getString("gab025").trim().length() != 0) {
/* 244 */           dto.setGab025(jObj.getString("gab025"));
/*     */         } else {
/* 246 */           error.append("鍏ュ簱鐘舵€佷笉鑳戒负绌?");
/* 247 */           dto.setCheck(Boolean.valueOf(false));
/* 248 */           dto.setError(error.toString());
/* 249 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 253 */         if (jObj.containsKey("gab001") && jObj.getString("gab001").trim().length() != 0) {
/* 254 */           Query query = HBUtil.getHBSession().createQuery("from Gb02 where gab001=:gab001");
/* 255 */           query.setString("gab001", jObj.getString("gab001"));
/* 256 */           List<Gb02> list1 = query.list();
/* 257 */           if (list1.size() > 0) {
/* 258 */             error.append("璇ラ浂鍞嵂搴椾唬鐮? + jObj.getString("gab001") + "鍦ㄧ郴缁熼噷宸插瓨鍦ㄦ暟鎹?");
/* 259 */             dto.setCheck(Boolean.valueOf(false));
/* 260 */             dto.setError(error.toString());
/* 261 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 266 */         batchList.add(dto);
/*     */       } 
/*     */       continue;
/*     */     } 
/* 270 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(PharmacyImportDTO dto) throws AppException {
/* 275 */     HBSession sess = HBUtil.getHBSession();
/* 276 */     List<Gb02> list = DateFactory.JsonOne(Gb02.class, dto.getGrid1Data(), null);
/* 277 */     for (int i = 0; i < list.size(); i++)
/* 278 */       sess.save(list.get(i)); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\PharmacyImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
