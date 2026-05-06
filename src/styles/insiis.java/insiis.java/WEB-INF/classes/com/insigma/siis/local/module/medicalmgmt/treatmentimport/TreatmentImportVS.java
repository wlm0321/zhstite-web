/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.treatmentimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.TreatmentImportBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.treatmentimport.TreatmentImportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.treatmentimport.TreatmentImportInfoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class TreatmentImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<TreatmentImportInfoDTO> checktreatmentinfo(String info) throws AppException {
/*  19 */     List<TreatmentImportInfoDTO> items = new ArrayList<TreatmentImportInfoDTO>();
/*  20 */     JSONArray jList = JSONArray.fromObject(info);
/*  21 */     for (int i = 0; i < jList.size(); i++) {
/*  22 */       JSONObject jObj = jList.getJSONObject(i);
/*  23 */       TreatmentImportInfoDTO dto = new TreatmentImportInfoDTO();
/*  24 */       if (jObj.containsKey("ake001")) {
/*  25 */         dto.setAke001(jObj.getString("ake001"));
/*     */       }
/*  27 */       if (jObj.containsKey("ake002")) {
/*  28 */         dto.setAke002(jObj.getString("ake002"));
/*     */       }
/*  30 */       if (jObj.containsKey("aka062")) {
/*  31 */         dto.setAka062(jObj.getString("aka062"));
/*     */       }
/*  33 */       if (jObj.containsKey("aka070")) {
/*  34 */         dto.setAka070(jObj.getString("aka070"));
/*     */       }
/*  36 */       if (jObj.containsKey("aae013")) {
/*  37 */         dto.setAae013(jObj.getString("aae013"));
/*     */       }
/*  39 */       if (jObj.containsKey("aka044")) {
/*  40 */         dto.setAka044(jObj.getString("aka044"));
/*     */       }
/*  42 */       if (jObj.containsKey("aka043")) {
/*  43 */         dto.setAka043(jObj.getString("aka043"));
/*     */       }
/*  45 */       if (jObj.containsKey("aka061")) {
/*  46 */         dto.setAka061(jObj.getString("aka061"));
/*     */       }
/*  48 */       if (jObj.containsKey("aka040")) {
/*  49 */         dto.setAka040(jObj.getString("aka040"));
/*     */       }
/*  51 */       if (jObj.containsKey("aka074")) {
/*  52 */         dto.setAka074(jObj.getString("aka074"));
/*     */       }
/*  54 */       if (jObj.containsKey("aka052")) {
/*  55 */         dto.setAka052(jObj.getString("aka052"));
/*     */       }
/*  57 */       if (jObj.containsKey("aka041")) {
/*  58 */         dto.setAka041(jObj.getString("aka041"));
/*     */       }
/*  60 */       if (jObj.containsKey("aka042")) {
/*  61 */         dto.setAka042(jObj.getString("aka042"));
/*     */       }
/*  63 */       if (jObj.containsKey("eke001")) {
/*  64 */         dto.setEke001(jObj.getString("eke001"));
/*     */       }
/*  66 */       if (jObj.containsKey("eke047")) {
/*  67 */         dto.setEke047(jObj.getString("eke047"));
/*     */       }
/*  69 */       if (jObj.containsKey("aka055")) {
/*  70 */         dto.setAka055(jObj.getString("aka055"));
/*     */       }
/*  72 */       if (jObj.containsKey("gan001")) {
/*  73 */         dto.setGan001(jObj.getString("gan001"));
/*     */       }
/*  75 */       if (jObj.containsKey("eke004")) {
/*  76 */         dto.setEke004(jObj.getString("eke004"));
/*     */       }
/*  78 */       if (jObj.containsKey("aae030")) {
/*  79 */         dto.setAae030(new Long(jObj.getString("aae030")));
/*     */       }
/*  81 */       if (jObj.containsKey("aae031")) {
/*  82 */         dto.setAae031(new Long(jObj.getString("aae031")));
/*     */       }
/*  84 */       if (jObj.containsKey("aka063")) {
/*  85 */         dto.setAka063(jObj.getString("aka063"));
/*     */       }
/*  87 */       if (jObj.containsKey("aka039")) {
/*  88 */         dto.setAka039(jObj.getString("aka039"));
/*     */       }
/*  90 */       if (jObj.containsKey("aka065_1")) {
/*  91 */         dto.setAka065_1(jObj.getString("aka065_1"));
/*     */       }
/*  93 */       if (jObj.containsKey("aka065_2")) {
/*  94 */         dto.setAka065_2(jObj.getString("aka065_2"));
/*     */       }
/*  96 */       if (jObj.containsKey("aka065_3")) {
/*  97 */         dto.setAka065_3(jObj.getString("aka065_3"));
/*     */       }
/*  99 */       if (jObj.containsKey("aka065_4")) {
/* 100 */         dto.setAka065_4(jObj.getString("aka065_4"));
/*     */       }
/* 102 */       if (jObj.containsKey("aka065_5")) {
/* 103 */         dto.setAka065_5(jObj.getString("aka065_5"));
/*     */       }
/* 105 */       if (jObj.containsKey("aka065_6")) {
/* 106 */         dto.setAka065_6(jObj.getString("aka065_6"));
/*     */       }
/* 108 */       items.add(dto);
/*     */     } 
/* 110 */     TreatmentImportBS bs = new TreatmentImportBS();
/* 111 */     return bs.checktreatmentinfo(items);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(TreatmentImportDTO info) throws AppException {
/* 116 */     TreatmentImportBS bs = new TreatmentImportBS();
/* 117 */     List<TreatmentImportInfoDTO> items = new ArrayList<TreatmentImportInfoDTO>();
/* 118 */     JSONArray jList = JSONArray.fromObject(info.getSaveData());
/* 119 */     for (int i = 0; i < jList.size(); i++) {
/* 120 */       JSONObject jObj = jList.getJSONObject(i);
/* 121 */       TreatmentImportInfoDTO dto = new TreatmentImportInfoDTO();
/* 122 */       if (jObj.containsKey("ake001")) {
/* 123 */         dto.setAke001(jObj.getString("ake001"));
/*     */       }
/* 125 */       if (jObj.containsKey("ake002")) {
/* 126 */         dto.setAke002(jObj.getString("ake002"));
/*     */       }
/* 128 */       if (jObj.containsKey("aka062")) {
/* 129 */         dto.setAka062(jObj.getString("aka062"));
/*     */       }
/* 131 */       if (jObj.containsKey("aka070")) {
/* 132 */         dto.setAka070(jObj.getString("aka070"));
/*     */       }
/* 134 */       if (jObj.containsKey("aae013")) {
/* 135 */         dto.setAae013(jObj.getString("aae013"));
/*     */       }
/* 137 */       if (jObj.containsKey("aka044")) {
/* 138 */         dto.setAka044(jObj.getString("aka044"));
/*     */       }
/* 140 */       if (jObj.containsKey("aka043")) {
/* 141 */         dto.setAka043(jObj.getString("aka043"));
/*     */       }
/* 143 */       if (jObj.containsKey("aka061")) {
/* 144 */         dto.setAka061(jObj.getString("aka061"));
/*     */       }
/* 146 */       if (jObj.containsKey("aka040")) {
/* 147 */         dto.setAka040(jObj.getString("aka040"));
/*     */       }
/* 149 */       if (jObj.containsKey("aka074")) {
/* 150 */         dto.setAka074(jObj.getString("aka074"));
/*     */       }
/* 152 */       if (jObj.containsKey("aka052")) {
/* 153 */         dto.setAka052(jObj.getString("aka052"));
/*     */       }
/* 155 */       if (jObj.containsKey("aka041")) {
/* 156 */         dto.setAka041(jObj.getString("aka041"));
/*     */       }
/* 158 */       if (jObj.containsKey("aka042")) {
/* 159 */         dto.setAka042(jObj.getString("aka042"));
/*     */       }
/* 161 */       if (jObj.containsKey("eke001")) {
/* 162 */         dto.setEke001(jObj.getString("eke001"));
/*     */       }
/* 164 */       if (jObj.containsKey("eke047")) {
/* 165 */         dto.setEke047(jObj.getString("eke047"));
/*     */       }
/* 167 */       if (jObj.containsKey("aka055")) {
/* 168 */         dto.setAka055(jObj.getString("aka055"));
/*     */       }
/* 170 */       if (jObj.containsKey("gan001")) {
/* 171 */         dto.setGan001(jObj.getString("gan001"));
/*     */       }
/* 173 */       if (jObj.containsKey("eke004")) {
/* 174 */         dto.setEke004(jObj.getString("eke004"));
/*     */       }
/* 176 */       if (jObj.containsKey("aae030")) {
/* 177 */         dto.setAae030(new Long(jObj.getString("aae030")));
/*     */       }
/* 179 */       if (jObj.containsKey("aae031")) {
/* 180 */         dto.setAae031(new Long(jObj.getString("aae031")));
/*     */       }
/* 182 */       if (jObj.containsKey("aka063")) {
/* 183 */         dto.setAka063(jObj.getString("aka063"));
/*     */       }
/* 185 */       if (jObj.containsKey("aka039")) {
/* 186 */         dto.setAka039(jObj.getString("aka039"));
/*     */       }
/* 188 */       if (jObj.containsKey("aka065_1")) {
/* 189 */         dto.setAka065_1(jObj.getString("aka065_1"));
/*     */       }
/* 191 */       if (jObj.containsKey("aka065_2")) {
/* 192 */         dto.setAka065_2(jObj.getString("aka065_2"));
/*     */       }
/* 194 */       if (jObj.containsKey("aka065_3")) {
/* 195 */         dto.setAka065_3(jObj.getString("aka065_3"));
/*     */       }
/* 197 */       if (jObj.containsKey("aka065_4")) {
/* 198 */         dto.setAka065_4(jObj.getString("aka065_4"));
/*     */       }
/* 200 */       if (jObj.containsKey("aka065_5")) {
/* 201 */         dto.setAka065_5(jObj.getString("aka065_5"));
/*     */       }
/* 203 */       if (jObj.containsKey("aka065_6")) {
/* 204 */         dto.setAka065_6(jObj.getString("aka065_6"));
/*     */       }
/* 206 */       items.add(dto);
/*     */     } 
/* 208 */     info.setItems(items);
/*     */ 
/*     */     
/*     */     try {
/* 212 */       Long aaz002 = BusinessLogBS.initializeBusLog("K10065", "2");
/* 213 */     } catch (Exception e) {
/* 214 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 216 */     bs.save(info);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\treatmentimport\TreatmentImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
