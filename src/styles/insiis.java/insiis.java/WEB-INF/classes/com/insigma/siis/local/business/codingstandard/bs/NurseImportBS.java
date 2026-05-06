/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb05;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.nurseimport.NurseImportDTO;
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
/*     */ public class NurseImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<NurseImportDTO> check(String listData) throws AppException {
/*  27 */     List<NurseImportDTO> batchList = new ArrayList<NurseImportDTO>();
/*  28 */     JSONArray list = JSONArray.fromObject(listData);
/*  29 */     for (int i = 0; i < list.size(); i++) {
/*  30 */       JSONObject jObj = list.getJSONObject(i);
/*  31 */       boolean checked = jObj.getBoolean("check");
/*  32 */       if (checked) {
/*  33 */         NurseImportDTO dto = new NurseImportDTO();
/*  34 */         StringBuffer error = new StringBuffer();
/*  35 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  37 */         if (jObj.containsKey("gae001") && jObj.getString("gae001").trim().length() != 0) {
/*  38 */           dto.setGae001(jObj.getString("gae001"));
/*     */         } else {
/*  40 */           error.append("鍖讳繚鎶ゅ＋浠ｇ爜涓嶈兘涓虹┖!");
/*  41 */           dto.setCheck(Boolean.valueOf(false));
/*  42 */           dto.setError(error.toString());
/*  43 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  46 */         if (jObj.containsKey("gae002") && jObj.getString("gae002").trim().length() != 0) {
/*  47 */           dto.setGae002(jObj.getString("gae002"));
/*     */         } else {
/*  49 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  50 */           dto.setCheck(Boolean.valueOf(false));
/*  51 */           dto.setError(error.toString());
/*  52 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  55 */         if (jObj.containsKey("gae003") && jObj.getString("gae003").trim().length() != 0) {
/*  56 */           dto.setGae003(jObj.getString("gae003"));
/*     */         } else {
/*  58 */           error.append("鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/*  59 */           dto.setCheck(Boolean.valueOf(false));
/*  60 */           dto.setError(error.toString());
/*  61 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  64 */         if (jObj.containsKey("gae004") && jObj.getString("gae004").trim().length() != 0) {
/*  65 */           dto.setGae004(jObj.getString("gae004"));
/*     */         } else {
/*  67 */           error.append("鎬у埆涓嶈兘涓虹┖!");
/*  68 */           dto.setCheck(Boolean.valueOf(false));
/*  69 */           dto.setError(error.toString());
/*  70 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  73 */         if (jObj.containsKey("gae005") && jObj.getString("gae005").trim().length() != 0) {
/*  74 */           dto.setGae005(jObj.getString("gae005"));
/*     */         } else {
/*  76 */           error.append("璇佷欢绫诲瀷涓嶈兘涓虹┖!");
/*  77 */           dto.setCheck(Boolean.valueOf(false));
/*  78 */           dto.setError(error.toString());
/*  79 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  82 */         if (jObj.containsKey("gae006") && jObj.getString("gae006").trim().length() != 0) {
/*  83 */           dto.setGae006(jObj.getString("gae006"));
/*     */         } else {
/*  85 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/*  86 */           dto.setCheck(Boolean.valueOf(false));
/*  87 */           dto.setError(error.toString());
/*  88 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  91 */         if (jObj.containsKey("gae007") && jObj.getString("gae007").trim().length() != 0) {
/*  92 */           dto.setGae007(jObj.getString("gae007"));
/*     */         } else {
/*  94 */           dto.setGae007("");
/*     */         } 
/*  96 */         if (jObj.containsKey("gae008") && jObj.getString("gae008").trim().length() != 0) {
/*  97 */           dto.setGae008(jObj.getString("gae008"));
/*     */         } else {
/*  99 */           error.append("鎵т笟璇佷功缂栧彿涓嶈兘涓虹┖!");
/* 100 */           dto.setCheck(Boolean.valueOf(false));
/* 101 */           dto.setError(error.toString());
/* 102 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 105 */         if (jObj.containsKey("gae009") && jObj.getString("gae009").trim().length() != 0) {
/* 106 */           dto.setGae009(jObj.getString("gae009"));
/*     */         } else {
/* 108 */           error.append("鎵т笟鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/* 109 */           dto.setCheck(Boolean.valueOf(false));
/* 110 */           dto.setError(error.toString());
/* 111 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 114 */         if (jObj.containsKey("gae010") && jObj.getString("gae010").trim().length() != 0) {
/* 115 */           dto.setGae010(jObj.getString("gae010"));
/*     */         } else {
/* 117 */           error.append("鎵т笟绫诲埆涓嶈兘涓虹┖!");
/* 118 */           dto.setCheck(Boolean.valueOf(false));
/* 119 */           dto.setError(error.toString());
/* 120 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 123 */         if (jObj.containsKey("gae011") && jObj.getString("gae011").trim().length() != 0) {
/* 124 */           dto.setGae011(jObj.getString("gae011"));
/*     */         } else {
/* 126 */           error.append("涓撲笟鎶€鏈亴鍔′笉鑳戒负绌?");
/* 127 */           dto.setCheck(Boolean.valueOf(false));
/* 128 */           dto.setError(error.toString());
/* 129 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 132 */         if (jObj.containsKey("gae012") && jObj.getString("gae012").trim().length() != 0) {
/* 133 */           dto.setGae012(jObj.getString("gae012"));
/*     */         } else {
/* 135 */           dto.setGae012("");
/*     */         } 
/* 137 */         if (jObj.containsKey("gae013") && jObj.getString("gae013").trim().length() != 0) {
/* 138 */           dto.setGae013(jObj.getString("gae013"));
/*     */         } else {
/* 140 */           dto.setGae013("");
/*     */         } 
/* 142 */         if (jObj.containsKey("gae014") && jObj.getString("gae014").trim().length() != 0) {
/* 143 */           dto.setGae014(jObj.getString("gae014"));
/*     */         } else {
/* 145 */           error.append("鎵т笟鐘舵€佷笉鑳戒负绌?");
/* 146 */           dto.setCheck(Boolean.valueOf(false));
/* 147 */           dto.setError(error.toString());
/* 148 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 151 */         if (jObj.containsKey("gae015") && jObj.getString("gae015").trim().length() != 0) {
/* 152 */           dto.setGae015(jObj.getString("gae015"));
/*     */         } else {
/* 154 */           dto.setGae015("");
/*     */         } 
/* 156 */         if (jObj.containsKey("gae016") && jObj.getString("gae016").trim().length() != 0) {
/* 157 */           dto.setGae016(jObj.getString("gae016"));
/*     */         } else {
/* 159 */           dto.setGae016("");
/*     */         } 
/* 161 */         if (jObj.containsKey("gae017") && jObj.getString("gae017").trim().length() != 0) {
/* 162 */           dto.setGae017(jObj.getString("gae017"));
/*     */         } else {
/* 164 */           error.append("褰撳墠瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 165 */           dto.setCheck(Boolean.valueOf(false));
/* 166 */           dto.setError(error.toString());
/* 167 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 170 */         if (jObj.containsKey("gae018") && jObj.getString("gae018").trim().length() != 0) {
/* 171 */           dto.setGae018(jObj.getString("gae018"));
/*     */         } else {
/* 173 */           dto.setGae018("");
/*     */         } 
/*     */         
/* 176 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 180 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(NurseImportDTO dto) throws AppException {
/* 185 */     HBSession sess = HBUtil.getHBSession();
/* 186 */     List<Gb05> list = DateFactory.JsonOne(Gb05.class, dto.getGrid1Data(), null);
/* 187 */     for (int i = 0; i < list.size(); i++) {
/* 188 */       ((Gb05)list.get(i)).setGae000(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_GAE000"))));
/* 189 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\NurseImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
