/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb04;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.physicianimport.PhysicianImportDTO;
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
/*     */ public class PhysicianImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PhysicianImportDTO> check(String listData) throws AppException {
/*  27 */     List<PhysicianImportDTO> batchList = new ArrayList<PhysicianImportDTO>();
/*  28 */     JSONArray list = JSONArray.fromObject(listData);
/*  29 */     for (int i = 0; i < list.size(); i++) {
/*  30 */       JSONObject jObj = list.getJSONObject(i);
/*  31 */       boolean checked = jObj.getBoolean("check");
/*  32 */       if (checked) {
/*  33 */         PhysicianImportDTO dto = new PhysicianImportDTO();
/*  34 */         StringBuffer error = new StringBuffer();
/*  35 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  37 */         if (jObj.containsKey("gad001") && jObj.getString("gad001").trim().length() != 0) {
/*  38 */           dto.setGad001(jObj.getString("gad001"));
/*     */         } else {
/*  40 */           error.append("鍖讳繚鍖诲笀浠ｇ爜涓嶈兘涓虹┖!");
/*  41 */           dto.setCheck(Boolean.valueOf(false));
/*  42 */           dto.setError(error.toString());
/*  43 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  46 */         if (jObj.containsKey("gad002") && jObj.getString("gad001").trim().length() != 0) {
/*  47 */           dto.setGad002(jObj.getString("gad002"));
/*     */         } else {
/*  49 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  50 */           dto.setCheck(Boolean.valueOf(false));
/*  51 */           dto.setError(error.toString());
/*  52 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  55 */         if (jObj.containsKey("gad003") && jObj.getString("gad001").trim().length() != 0) {
/*  56 */           dto.setGad003(jObj.getString("gad003"));
/*     */         } else {
/*  58 */           error.append("鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/*  59 */           dto.setCheck(Boolean.valueOf(false));
/*  60 */           dto.setError(error.toString());
/*  61 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  64 */         if (jObj.containsKey("gad004") && jObj.getString("gad001").trim().length() != 0) {
/*  65 */           dto.setGad004(jObj.getString("gad004"));
/*     */         } else {
/*  67 */           error.append("鎬у埆涓嶈兘涓虹┖!");
/*  68 */           dto.setCheck(Boolean.valueOf(false));
/*  69 */           dto.setError(error.toString());
/*  70 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  73 */         if (jObj.containsKey("gad005") && jObj.getString("gad001").trim().length() != 0) {
/*  74 */           dto.setGad005(jObj.getString("gad005"));
/*     */         } else {
/*  76 */           error.append("璇佷欢绫诲瀷涓嶈兘涓虹┖!");
/*  77 */           dto.setCheck(Boolean.valueOf(false));
/*  78 */           dto.setError(error.toString());
/*  79 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  82 */         if (jObj.containsKey("gad006") && jObj.getString("gad001").trim().length() != 0) {
/*  83 */           dto.setGad006(jObj.getString("gad006"));
/*     */         } else {
/*  85 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/*  86 */           dto.setCheck(Boolean.valueOf(false));
/*  87 */           dto.setError(error.toString());
/*  88 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  91 */         if (jObj.containsKey("gad007")) {
/*  92 */           dto.setGad007(jObj.getString("gad007"));
/*     */         } else {
/*  94 */           dto.setGad007("");
/*     */         } 
/*  96 */         if (jObj.containsKey("gad008") && jObj.getString("gad001").trim().length() != 0) {
/*  97 */           dto.setGad008(jObj.getString("gad008"));
/*     */         } else {
/*  99 */           error.append("鍖诲笀璧勬牸璇佷功缂栫爜涓嶈兘涓虹┖!");
/* 100 */           dto.setCheck(Boolean.valueOf(false));
/* 101 */           dto.setError(error.toString());
/* 102 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 105 */         if (jObj.containsKey("gad009") && jObj.getString("gad001").trim().length() != 0) {
/* 106 */           dto.setGad009(jObj.getString("gad009"));
/*     */         } else {
/* 108 */           error.append("鍖诲笀鎵т笟璇佷功缂栫爜涓嶈兘涓虹┖!");
/* 109 */           dto.setCheck(Boolean.valueOf(false));
/* 110 */           dto.setError(error.toString());
/* 111 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 114 */         if (jObj.containsKey("gad010") && jObj.getString("gad001").trim().length() != 0) {
/* 115 */           dto.setGad010(jObj.getString("gad010"));
/*     */         } else {
/* 117 */           error.append("鎵т笟鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/* 118 */           dto.setCheck(Boolean.valueOf(false));
/* 119 */           dto.setError(error.toString());
/* 120 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 123 */         if (jObj.containsKey("gad011") && jObj.getString("gad001").trim().length() != 0) {
/* 124 */           dto.setGad011(jObj.getString("gad011"));
/*     */         } else {
/* 126 */           error.append("鎵т笟绫诲埆涓嶈兘涓虹┖!");
/* 127 */           dto.setCheck(Boolean.valueOf(false));
/* 128 */           dto.setError(error.toString());
/* 129 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 132 */         if (jObj.containsKey("gad012") && jObj.getString("gad001").trim().length() != 0) {
/* 133 */           dto.setGad012(jObj.getString("gad012"));
/*     */         } else {
/* 135 */           error.append("鎵т笟鑼冨洿涓嶈兘涓虹┖!");
/* 136 */           dto.setCheck(Boolean.valueOf(false));
/* 137 */           dto.setError(error.toString());
/* 138 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 141 */         if (jObj.containsKey("gad013") && jObj.getString("gad001").trim().length() != 0) {
/* 142 */           dto.setGad013(jObj.getString("gad013"));
/*     */         } else {
/* 144 */           error.append("鎵т笟绾у埆涓嶈兘涓虹┖!");
/* 145 */           dto.setCheck(Boolean.valueOf(false));
/* 146 */           dto.setError(error.toString());
/* 147 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 150 */         if (jObj.containsKey("gad014") && jObj.getString("gad001").trim().length() != 0) {
/* 151 */           dto.setGad014(jObj.getString("gad014"));
/*     */         } else {
/* 153 */           error.append("涓撲笟鎶€鏈亴鍔′笉鑳戒负绌?");
/* 154 */           dto.setCheck(Boolean.valueOf(false));
/* 155 */           dto.setError(error.toString());
/* 156 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 159 */         if (jObj.containsKey("gad015")) {
/* 160 */           dto.setGad015(jObj.getString("gad015"));
/*     */         } else {
/* 162 */           dto.setGad015("");
/*     */         } 
/* 164 */         if (jObj.containsKey("gad016")) {
/* 165 */           dto.setGad016(jObj.getString("gad016"));
/*     */         } else {
/* 167 */           dto.setGad016("");
/*     */         } 
/* 169 */         if (jObj.containsKey("gad017") && jObj.getString("gad001").trim().length() != 0) {
/* 170 */           dto.setGad017(jObj.getString("gad017"));
/*     */         } else {
/* 172 */           error.append("鎵т笟鐘舵€佷笉鑳戒负绌?");
/* 173 */           dto.setCheck(Boolean.valueOf(false));
/* 174 */           dto.setError(error.toString());
/* 175 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 178 */         if (jObj.containsKey("gad018")) {
/* 179 */           dto.setGad018(jObj.getString("gad018"));
/*     */         } else {
/* 181 */           dto.setGad018("");
/*     */         } 
/* 183 */         if (jObj.containsKey("gad019")) {
/* 184 */           dto.setGad019(jObj.getString("gad019"));
/*     */         } else {
/* 186 */           dto.setGad019("");
/*     */         } 
/* 188 */         if (jObj.containsKey("gad020") && jObj.getString("gad001").trim().length() != 0) {
/* 189 */           dto.setGad020(jObj.getString("gad020"));
/*     */         } else {
/* 191 */           error.append("褰撳墠瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 192 */           dto.setCheck(Boolean.valueOf(false));
/* 193 */           dto.setError(error.toString());
/* 194 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 197 */         if (jObj.containsKey("gad021") && jObj.getString("gad001").trim().length() != 0) {
/* 198 */           dto.setGad021(jObj.getString("gad021"));
/*     */         } else {
/* 200 */           error.append("鍏ュ簱鐘舵€佷笉鑳戒负绌?");
/* 201 */           dto.setCheck(Boolean.valueOf(false));
/* 202 */           dto.setError(error.toString());
/* 203 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/* 207 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 211 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(PhysicianImportDTO dto) throws AppException {
/* 216 */     HBSession sess = HBUtil.getHBSession();
/* 217 */     List<Gb04> list = DateFactory.JsonOne(Gb04.class, dto.getGrid1Data(), null);
/* 218 */     for (int i = 0; i < list.size(); i++) {
/* 219 */       ((Gb04)list.get(i)).setGad000(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_GAD000"))));
/* 220 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\PhysicianImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
