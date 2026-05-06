/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medcaimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.medcaimportBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medcaimport.medcaimportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medcaimport.medcainfoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class medcaimportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<medcainfoDTO> checkmedcainfo(String info) throws AppException {
/*  19 */     List<medcainfoDTO> items = new ArrayList<medcainfoDTO>();
/*  20 */     JSONArray jList = JSONArray.fromObject(info);
/*  21 */     for (int i = 0; i < jList.size(); i++) {
/*  22 */       JSONObject jObj = jList.getJSONObject(i);
/*  23 */       medcainfoDTO dto = new medcainfoDTO();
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
/*  69 */       if (jObj.containsKey("eke004")) {
/*  70 */         dto.setEke004(jObj.getString("eke004"));
/*     */       }
/*  72 */       if (jObj.containsKey("aae030")) {
/*  73 */         dto.setAae030(new Long(jObj.getString("aae030")));
/*     */       }
/*  75 */       if (jObj.containsKey("aae031")) {
/*  76 */         dto.setAae031(new Long(jObj.getString("aae031")));
/*     */       }
/*  78 */       if (jObj.containsKey("aka063")) {
/*  79 */         dto.setAka063(jObj.getString("aka063"));
/*     */       }
/*  81 */       if (jObj.containsKey("aka039")) {
/*  82 */         dto.setAka039(jObj.getString("aka039"));
/*     */       }
/*  84 */       if (jObj.containsKey("aka065_1")) {
/*  85 */         dto.setAka065_1(jObj.getString("aka065_1"));
/*     */       }
/*  87 */       if (jObj.containsKey("aka065_2")) {
/*  88 */         dto.setAka065_2(jObj.getString("aka065_2"));
/*     */       }
/*  90 */       if (jObj.containsKey("aka065_3")) {
/*  91 */         dto.setAka065_3(jObj.getString("aka065_3"));
/*     */       }
/*  93 */       if (jObj.containsKey("aka065_4")) {
/*  94 */         dto.setAka065_4(jObj.getString("aka065_4"));
/*     */       }
/*  96 */       if (jObj.containsKey("aka065_5")) {
/*  97 */         dto.setAka065_5(jObj.getString("aka065_5"));
/*     */       }
/*  99 */       if (jObj.containsKey("aka065_6")) {
/* 100 */         dto.setAka065_6(jObj.getString("aka065_6"));
/*     */       }
/* 102 */       items.add(dto);
/*     */     } 
/* 104 */     medcaimportBS bs = new medcaimportBS();
/* 105 */     return bs.checkmedcainfo(items);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(medcaimportDTO info) throws AppException {
/* 111 */     medcaimportBS bs = new medcaimportBS();
/* 112 */     List<medcainfoDTO> items = new ArrayList<medcainfoDTO>();
/* 113 */     JSONArray jList = JSONArray.fromObject(info.getSaveData());
/* 114 */     for (int i = 0; i < jList.size(); i++) {
/* 115 */       JSONObject jObj = jList.getJSONObject(i);
/* 116 */       medcainfoDTO dto = new medcainfoDTO();
/* 117 */       if (jObj.containsKey("ake001")) {
/* 118 */         dto.setAke001(jObj.getString("ake001"));
/*     */       }
/* 120 */       if (jObj.containsKey("ake001")) {
/* 121 */         dto.setGam001(jObj.getString("ake001"));
/*     */       }
/* 123 */       if (jObj.containsKey("ake002")) {
/* 124 */         dto.setAke002(jObj.getString("ake002"));
/*     */       }
/* 126 */       if (jObj.containsKey("aka062")) {
/* 127 */         dto.setAka062(jObj.getString("aka062"));
/*     */       }
/* 129 */       if (jObj.containsKey("aka070")) {
/* 130 */         dto.setAka070(jObj.getString("aka070"));
/*     */       }
/* 132 */       if (jObj.containsKey("aae013")) {
/* 133 */         dto.setAae013(jObj.getString("aae013"));
/*     */       }
/* 135 */       if (jObj.containsKey("aka044")) {
/* 136 */         dto.setAka044(jObj.getString("aka044"));
/*     */       }
/* 138 */       if (jObj.containsKey("aka043")) {
/* 139 */         dto.setAka043(jObj.getString("aka043"));
/*     */       }
/* 141 */       if (jObj.containsKey("aka061")) {
/* 142 */         dto.setAka061(jObj.getString("aka061"));
/*     */       }
/* 144 */       if (jObj.containsKey("aka040")) {
/* 145 */         dto.setAka040(jObj.getString("aka040"));
/*     */       }
/* 147 */       if (jObj.containsKey("aka074")) {
/* 148 */         dto.setAka074(jObj.getString("aka074"));
/*     */       }
/* 150 */       if (jObj.containsKey("aka052")) {
/* 151 */         dto.setAka052(jObj.getString("aka052"));
/*     */       }
/* 153 */       if (jObj.containsKey("aka041")) {
/* 154 */         dto.setAka041(jObj.getString("aka041"));
/*     */       }
/* 156 */       if (jObj.containsKey("aka042")) {
/* 157 */         dto.setAka042(jObj.getString("aka042"));
/*     */       }
/* 159 */       if (jObj.containsKey("eke001")) {
/* 160 */         dto.setEke001(jObj.getString("eke001"));
/*     */       }
/* 162 */       if (jObj.containsKey("eke047")) {
/* 163 */         dto.setEke047(jObj.getString("eke047"));
/*     */       }
/* 165 */       if (jObj.containsKey("eke004")) {
/* 166 */         dto.setEke004(jObj.getString("eke004"));
/*     */       }
/* 168 */       if (jObj.containsKey("aae030")) {
/* 169 */         dto.setAae030(new Long(jObj.getString("aae030")));
/*     */       }
/* 171 */       if (jObj.containsKey("aae031")) {
/* 172 */         dto.setAae031(new Long(jObj.getString("aae031")));
/*     */       }
/* 174 */       if (jObj.containsKey("aka063")) {
/* 175 */         dto.setAka063(jObj.getString("aka063"));
/*     */       }
/* 177 */       if (jObj.containsKey("aka039")) {
/* 178 */         dto.setAka039(jObj.getString("aka039"));
/*     */       }
/* 180 */       if (jObj.containsKey("aka065_1")) {
/* 181 */         dto.setAka065_1(jObj.getString("aka065_1"));
/*     */       }
/* 183 */       if (jObj.containsKey("aka065_2")) {
/* 184 */         dto.setAka065_2(jObj.getString("aka065_2"));
/*     */       }
/* 186 */       if (jObj.containsKey("aka065_3")) {
/* 187 */         dto.setAka065_3(jObj.getString("aka065_3"));
/*     */       }
/* 189 */       if (jObj.containsKey("aka065_4")) {
/* 190 */         dto.setAka065_4(jObj.getString("aka065_4"));
/*     */       }
/* 192 */       if (jObj.containsKey("aka065_5")) {
/* 193 */         dto.setAka065_5(jObj.getString("aka065_5"));
/*     */       }
/* 195 */       if (jObj.containsKey("aka065_6")) {
/* 196 */         dto.setAka065_6(jObj.getString("aka065_6"));
/*     */       }
/* 198 */       items.add(dto);
/*     */     } 
/* 200 */     info.setItems(items);
/* 201 */     Long aaz002 = null;
/*     */     
/*     */     try {
/* 204 */       aaz002 = BusinessLogBS.initializeBusLog("K10065", "2");
/* 205 */     } catch (Exception e) {
/* 206 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 208 */     bs.save(info);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medcaimport\medcaimportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
