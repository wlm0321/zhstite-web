/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.InterfaceData;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.InterfaceData.InterfaceDataImportBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.InterfaceData.InterfaceDataImportDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.InterfaceData.InterfaceDataImportForm;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.InterfaceData.InterfaceDataImportInfoDTO;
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
/*     */ public class InterfaceDataImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InterfaceDataImportDTO> checkAccountInfoIsRight(String info) throws AppException {
/*  26 */     List<InterfaceDataImportDTO> items = new ArrayList<InterfaceDataImportDTO>();
/*  27 */     JSONArray jList = JSONArray.fromObject(info);
/*  28 */     for (int i = 0; i < jList.size(); i++) {
/*  29 */       JSONObject jObj = jList.getJSONObject(i);
/*  30 */       InterfaceDataImportDTO dto = new InterfaceDataImportDTO();
/*  31 */       if (jObj.containsKey("aae135s")) {
/*  32 */         dto.setAae135s(jObj.getString("aae135s"));
/*     */       }
/*  34 */       if (jObj.containsKey("aac003s")) {
/*  35 */         dto.setAac003s(jObj.getString("aac003s"));
/*     */       }
/*  37 */       if (jObj.containsKey("date")) {
/*  38 */         dto.setDate(jObj.getString("date"));
/*     */       }
/*  40 */       if (jObj.containsKey("eab009")) {
/*  41 */         dto.setEab009(jObj.getString("eab009"));
/*     */       }
/*  43 */       if (jObj.containsKey("hkc142")) {
/*  44 */         dto.setHkc142(jObj.getString("hkc142"));
/*     */       }
/*  46 */       if (jObj.containsKey("eab030")) {
/*  47 */         dto.setEab030(jObj.getString("eab030"));
/*     */       }
/*  49 */       if (jObj.containsKey("aac003")) {
/*  50 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  52 */       if (jObj.containsKey("aae135")) {
/*  53 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  55 */       if (jObj.containsKey("aac001")) {
/*  56 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */       }
/*  58 */       if (jObj.containsKey("hkc001")) {
/*  59 */         dto.setHkc001(Long.valueOf(jObj.getLong("hkc001")));
/*     */       }
/*  61 */       if (jObj.containsKey("hkc201")) {
/*  62 */         dto.setHkc201(jObj.getString("hkc201"));
/*     */       }
/*  64 */       if (jObj.containsKey("hkc202")) {
/*  65 */         dto.setHkc202(jObj.getString("hkc202"));
/*     */       }
/*  67 */       if (jObj.containsKey("hkc203")) {
/*  68 */         dto.setHkc203(jObj.getString("hkc203"));
/*     */       }
/*  70 */       if (jObj.containsKey("hkc204")) {
/*  71 */         dto.setHkc204(jObj.getString("hkc204"));
/*     */       }
/*  73 */       if (jObj.containsKey("hkc205")) {
/*  74 */         dto.setHkc205(jObj.getString("hkc205"));
/*     */       }
/*  76 */       if (jObj.containsKey("hkc206")) {
/*  77 */         dto.setHkc206(jObj.getString("hkc206"));
/*     */       }
/*  79 */       if (jObj.containsKey("hkc207")) {
/*  80 */         dto.setHkc207(jObj.getString("hkc207"));
/*     */       }
/*  82 */       if (jObj.containsKey("hkc208")) {
/*  83 */         dto.setHkc208(jObj.getString("hkc208"));
/*     */       }
/*  85 */       if (jObj.containsKey("hkc209")) {
/*  86 */         dto.setHkc209(jObj.getString("hkc209"));
/*     */       }
/*  88 */       if (jObj.containsKey("hkc210")) {
/*  89 */         dto.setHkc210(jObj.getString("hkc210"));
/*     */       }
/*  91 */       if (jObj.containsKey("hkc211")) {
/*  92 */         dto.setHkc211(jObj.getString("hkc211"));
/*     */       }
/*  94 */       if (jObj.containsKey("hkc212")) {
/*  95 */         dto.setHkc212(jObj.getString("hkc212"));
/*     */       }
/*  97 */       if (jObj.containsKey("hkc213")) {
/*  98 */         dto.setHkc213(jObj.getString("hkc213"));
/*     */       }
/* 100 */       if (jObj.containsKey("hkc214")) {
/* 101 */         dto.setHkc214(jObj.getString("hkc214"));
/*     */       }
/* 103 */       if (jObj.containsKey("hkc215")) {
/* 104 */         dto.setHkc215(jObj.getString("hkc215"));
/*     */       }
/* 106 */       if (jObj.containsKey("hkc216")) {
/* 107 */         dto.setHkc216(jObj.getString("hkc216"));
/*     */       }
/* 109 */       if (jObj.containsKey("hkc199")) {
/* 110 */         dto.setHkc199(jObj.getString("hkc199"));
/*     */       }
/* 112 */       dto.setFlag("1");
/* 113 */       if (dto.getAae135s() != null && 
/* 114 */         !dto.getAae135s().equalsIgnoreCase("")) {
/* 115 */         items.add(dto);
/*     */       }
/*     */     } 
/* 118 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InterfaceDataImportForm ImportForm) throws AppException {
/* 130 */     InterfaceDataImportBS bs = new InterfaceDataImportBS();
/* 131 */     List<InterfaceDataImportDTO> items = new ArrayList<InterfaceDataImportDTO>();
/* 132 */     JSONArray jList = JSONArray.fromObject(ImportForm.getSaveData());
/* 133 */     for (int i = 0; i < jList.size(); i++) {
/* 134 */       JSONObject jObj = jList.getJSONObject(i);
/* 135 */       InterfaceDataImportDTO dto = new InterfaceDataImportDTO();
/* 136 */       if (jObj.containsKey("eab009")) {
/* 137 */         dto.setEab009(jObj.getString("eab009"));
/*     */       }
/* 139 */       if (jObj.containsKey("eab030")) {
/* 140 */         dto.setEab030(jObj.getString("eab030"));
/*     */       }
/* 142 */       if (jObj.containsKey("date")) {
/* 143 */         dto.setDate(jObj.getString("date"));
/*     */       }
/* 145 */       if (jObj.containsKey("aac003s")) {
/* 146 */         dto.setAac003s(jObj.getString("aac003s"));
/*     */       }
/* 148 */       if (jObj.containsKey("aae135s")) {
/* 149 */         dto.setAae135s(jObj.getString("aae135s"));
/*     */       }
/* 151 */       if (jObj.containsKey("aac003")) {
/* 152 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/* 154 */       if (jObj.containsKey("aae135")) {
/* 155 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/* 157 */       if (jObj.containsKey("aac001")) {
/* 158 */         dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*     */       }
/* 160 */       if (jObj.containsKey("hkc001")) {
/* 161 */         dto.setHkc001(Long.valueOf(Long.parseLong(jObj.getString("hkc001"))));
/*     */       }
/* 163 */       if (jObj.containsKey("hkc201")) {
/* 164 */         dto.setHkc201(jObj.getString("hkc201"));
/*     */       }
/* 166 */       if (jObj.containsKey("hkc202")) {
/* 167 */         dto.setHkc202(jObj.getString("hkc202"));
/*     */       }
/* 169 */       if (jObj.containsKey("hkc203")) {
/* 170 */         dto.setHkc203(jObj.getString("hkc203"));
/*     */       }
/* 172 */       if (jObj.containsKey("hkc204")) {
/* 173 */         dto.setHkc204(jObj.getString("hkc204"));
/*     */       }
/* 175 */       if (jObj.containsKey("hkc205")) {
/* 176 */         dto.setHkc205(jObj.getString("hkc205"));
/*     */       }
/* 178 */       if (jObj.containsKey("hkc206")) {
/* 179 */         dto.setHkc206(jObj.getString("hkc206"));
/*     */       }
/* 181 */       if (jObj.containsKey("hkc207")) {
/* 182 */         dto.setHkc207(jObj.getString("hkc207"));
/*     */       }
/* 184 */       if (jObj.containsKey("hkc208")) {
/* 185 */         dto.setHkc208(jObj.getString("hkc208"));
/*     */       }
/* 187 */       if (jObj.containsKey("hkc209")) {
/* 188 */         dto.setHkc209(jObj.getString("hkc209"));
/*     */       }
/* 190 */       if (jObj.containsKey("hkc210")) {
/* 191 */         dto.setHkc210(jObj.getString("hkc210"));
/*     */       }
/* 193 */       if (jObj.containsKey("hkc211")) {
/* 194 */         dto.setHkc211(jObj.getString("hkc211"));
/*     */       }
/* 196 */       if (jObj.containsKey("hkc212")) {
/* 197 */         dto.setHkc212(jObj.getString("hkc212"));
/*     */       }
/* 199 */       if (jObj.containsKey("hkc213")) {
/* 200 */         dto.setHkc213(jObj.getString("hkc213"));
/*     */       }
/* 202 */       if (jObj.containsKey("hkc214")) {
/* 203 */         dto.setHkc214(jObj.getString("hkc214"));
/*     */       }
/* 205 */       if (jObj.containsKey("hkc215")) {
/* 206 */         dto.setHkc215(jObj.getString("hkc215"));
/*     */       }
/* 208 */       if (jObj.containsKey("hkc216")) {
/* 209 */         dto.setHkc216(jObj.getString("hkc216"));
/*     */       }
/* 211 */       if (jObj.containsKey("hkc199")) {
/* 212 */         dto.setHkc199(jObj.getString("hkc199"));
/*     */       }
/* 214 */       items.add(dto);
/*     */     } 
/* 216 */     InterfaceDataImportInfoDTO InterfaceDataImportInfoDTO = new InterfaceDataImportInfoDTO();
/* 217 */     InterfaceDataImportInfoDTO.setItems(items);
/* 218 */     bs.setImportInfodto(InterfaceDataImportInfoDTO);
/* 219 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10010", "2");
/* 220 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "hk30");
/* 221 */     bs.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\InterfaceData\InterfaceDataImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
