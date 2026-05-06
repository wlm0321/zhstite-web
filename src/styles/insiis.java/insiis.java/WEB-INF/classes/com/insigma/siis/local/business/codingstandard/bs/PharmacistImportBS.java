/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb03;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.pharmacistimport.PharmacistImportDTO;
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
/*     */ public class PharmacistImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PharmacistImportDTO> check(String listData) throws AppException {
/*  27 */     List<PharmacistImportDTO> batchList = new ArrayList<PharmacistImportDTO>();
/*  28 */     JSONArray list = JSONArray.fromObject(listData);
/*  29 */     for (int i = 0; i < list.size(); i++) {
/*  30 */       JSONObject jObj = list.getJSONObject(i);
/*  31 */       boolean checked = jObj.getBoolean("check");
/*  32 */       if (checked) {
/*  33 */         PharmacistImportDTO dto = new PharmacistImportDTO();
/*  34 */         StringBuffer error = new StringBuffer();
/*  35 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  37 */         if (jObj.containsKey("gac001") && jObj.getString("gac001").trim().length() != 0) {
/*  38 */           dto.setGac001(jObj.getString("gac001"));
/*     */         } else {
/*  40 */           error.append("鍖讳繚鑽笀浠ｇ爜涓嶈兘涓虹┖!");
/*  41 */           dto.setCheck(Boolean.valueOf(false));
/*  42 */           dto.setError(error.toString());
/*  43 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  46 */         if (jObj.containsKey("gac002") && jObj.getString("gac002").trim().length() != 0) {
/*  47 */           dto.setGac002(jObj.getString("gac002"));
/*     */         } else {
/*  49 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  50 */           dto.setCheck(Boolean.valueOf(false));
/*  51 */           dto.setError(error.toString());
/*  52 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  55 */         if (jObj.containsKey("gac003") && jObj.getString("gac003").trim().length() != 0) {
/*  56 */           dto.setGac003(jObj.getString("gac003"));
/*     */         } else {
/*  58 */           error.append("鍖荤枟鏈烘瀯鍚嶇О涓嶈兘涓虹┖!");
/*  59 */           dto.setCheck(Boolean.valueOf(false));
/*  60 */           dto.setError(error.toString());
/*  61 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  64 */         if (jObj.containsKey("gac004") && jObj.getString("gac004").trim().length() != 0) {
/*  65 */           dto.setGac004(jObj.getString("gac004"));
/*     */         } else {
/*  67 */           error.append("鎬у埆涓嶈兘涓虹┖!");
/*  68 */           dto.setCheck(Boolean.valueOf(false));
/*  69 */           dto.setError(error.toString());
/*  70 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  73 */         if (jObj.containsKey("gac005") && jObj.getString("gac005").trim().length() != 0) {
/*  74 */           dto.setGac005(jObj.getString("gac005"));
/*     */         } else {
/*  76 */           error.append("璇佷欢绫诲瀷涓嶈兘涓虹┖!");
/*  77 */           dto.setCheck(Boolean.valueOf(false));
/*  78 */           dto.setError(error.toString());
/*  79 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  82 */         if (jObj.containsKey("gac006") && jObj.getString("gac006").trim().length() != 0) {
/*  83 */           dto.setGac006(jObj.getString("gac006"));
/*     */         } else {
/*  85 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/*  86 */           dto.setCheck(Boolean.valueOf(false));
/*  87 */           dto.setError(error.toString());
/*  88 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  91 */         if (jObj.containsKey("gac007") && jObj.getString("gac007").trim().length() != 0) {
/*  92 */           dto.setGac007(jObj.getString("gac007"));
/*     */         } else {
/*  94 */           dto.setGac007("");
/*     */         } 
/*  96 */         if (jObj.containsKey("gac008") && jObj.getString("gac008").trim().length() != 0) {
/*  97 */           dto.setGac008(jObj.getString("gac008"));
/*     */         } else {
/*  99 */           error.append("鎵т笟鍦板尯涓嶈兘涓虹┖!");
/* 100 */           dto.setCheck(Boolean.valueOf(false));
/* 101 */           dto.setError(error.toString());
/* 102 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 105 */         if (jObj.containsKey("gac009") && jObj.getString("gac009").trim().length() != 0) {
/* 106 */           dto.setGac009(jObj.getString("gac009"));
/*     */         } else {
/* 108 */           error.append("鎵т笟绫诲埆涓嶈兘涓虹┖!");
/* 109 */           dto.setCheck(Boolean.valueOf(false));
/* 110 */           dto.setError(error.toString());
/* 111 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 114 */         if (jObj.containsKey("gac010") && jObj.getString("gac010").trim().length() != 0) {
/* 115 */           dto.setGac010(jObj.getString("gac010"));
/*     */         } else {
/* 117 */           error.append("鎵т笟鑼冨洿涓嶈兘涓虹┖!");
/* 118 */           dto.setCheck(Boolean.valueOf(false));
/* 119 */           dto.setError(error.toString());
/* 120 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 123 */         if (jObj.containsKey("gac011") && jObj.getString("gac011").trim().length() != 0) {
/* 124 */           dto.setGac011(jObj.getString("gac011"));
/*     */         } else {
/* 126 */           error.append("鎵т笟鍗曚綅涓嶈兘涓虹┖!");
/* 127 */           dto.setCheck(Boolean.valueOf(false));
/* 128 */           dto.setError(error.toString());
/* 129 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 132 */         if (jObj.containsKey("gac012") && jObj.getString("gac012").trim().length() != 0) {
/* 133 */           dto.setGac012(jObj.getString("gac012"));
/*     */         } else {
/* 135 */           error.append("娉ㄥ唽璇佸彿涓嶈兘涓虹┖!");
/* 136 */           dto.setCheck(Boolean.valueOf(false));
/* 137 */           dto.setError(error.toString());
/* 138 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 141 */         if (jObj.containsKey("gac013") && jObj.getString("gac013").trim().length() != 0) {
/* 142 */           dto.setGac013(jObj.getString("gac013"));
/*     */         } else {
/* 144 */           error.append("璧勬牸璇佸彿涓嶈兘涓虹┖!");
/* 145 */           dto.setCheck(Boolean.valueOf(false));
/* 146 */           dto.setError(error.toString());
/* 147 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 150 */         if (jObj.containsKey("gac014") && jObj.getString("gac014").trim().length() != 0) {
/* 151 */           dto.setGac014(jObj.getString("gac014"));
/*     */         } else {
/* 153 */           error.append("娉ㄥ唽鏃ユ湡涓嶈兘涓虹┖!");
/* 154 */           dto.setCheck(Boolean.valueOf(false));
/* 155 */           dto.setError(error.toString());
/* 156 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 159 */         if (jObj.containsKey("gac015") && jObj.getString("gac015").trim().length() != 0) {
/* 160 */           dto.setGac015(jObj.getString("gac015"));
/*     */         } else {
/* 162 */           dto.setGac015("");
/*     */         } 
/* 164 */         if (jObj.containsKey("gac016") && jObj.getString("gac016").trim().length() != 0) {
/* 165 */           dto.setGac016(jObj.getString("gac016"));
/*     */         } else {
/* 167 */           error.append("璧勬牸璇佷功绫诲埆涓嶈兘涓虹┖!");
/* 168 */           dto.setCheck(Boolean.valueOf(false));
/* 169 */           dto.setError(error.toString());
/* 170 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 173 */         if (jObj.containsKey("gac017") && jObj.getString("gac017").trim().length() != 0) {
/* 174 */           dto.setGac017(jObj.getString("gac017"));
/*     */         } else {
/* 176 */           dto.setGac017("");
/*     */         } 
/* 178 */         if (jObj.containsKey("gac018") && jObj.getString("gac018").trim().length() != 0) {
/* 179 */           dto.setGac018(jObj.getString("gac018"));
/*     */         } else {
/* 181 */           dto.setGac018("");
/*     */         } 
/* 183 */         if (jObj.containsKey("gac019") && jObj.getString("gac019").trim().length() != 0) {
/* 184 */           dto.setGac019(jObj.getString("gac019"));
/*     */         } else {
/* 186 */           error.append("鎵т笟鐘舵€佷笉鑳戒负绌?");
/* 187 */           dto.setCheck(Boolean.valueOf(false));
/* 188 */           dto.setError(error.toString());
/* 189 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 192 */         if (jObj.containsKey("gac020") && jObj.getString("gac020").trim().length() != 0) {
/* 193 */           dto.setGac020(jObj.getString("gac020"));
/*     */         } else {
/* 195 */           dto.setGac020("");
/*     */         } 
/* 197 */         if (jObj.containsKey("gac021") && jObj.getString("gac021").trim().length() != 0) {
/* 198 */           dto.setGac021(jObj.getString("gac021"));
/*     */         } else {
/* 200 */           dto.setGac021("");
/*     */         } 
/* 202 */         if (jObj.containsKey("gac022") && jObj.getString("gac022").trim().length() != 0) {
/* 203 */           dto.setGac022(jObj.getString("gac022"));
/*     */         } else {
/* 205 */           error.append("褰撳墠瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 206 */           dto.setCheck(Boolean.valueOf(false));
/* 207 */           dto.setError(error.toString());
/* 208 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 211 */         if (jObj.containsKey("gac023") && jObj.getString("gac023").trim().length() != 0) {
/* 212 */           dto.setGac023(jObj.getString("gac023"));
/*     */         } else {
/* 214 */           error.append("鍏ュ簱鐘舵€佷笉鑳戒负绌?");
/* 215 */           dto.setCheck(Boolean.valueOf(false));
/* 216 */           dto.setError(error.toString());
/* 217 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/* 221 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 225 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(PharmacistImportDTO dto) throws AppException {
/* 230 */     HBSession sess = HBUtil.getHBSession();
/* 231 */     List<Gb03> list = DateFactory.JsonOne(Gb03.class, dto.getGrid1Data(), null);
/* 232 */     for (int i = 0; i < list.size(); i++) {
/* 233 */       ((Gb03)list.get(i)).setGac000(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_GAC000"))));
/* 234 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\PharmacistImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
