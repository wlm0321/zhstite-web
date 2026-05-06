/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb21;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.nationaldrugsimport.NationalDrugsImportDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class NationalDrugsImportBS extends BSSupport {
/*     */   public List<NationalDrugsImportDTO> check(String listData) throws AppException {
/*  17 */     List<NationalDrugsImportDTO> batchList = new ArrayList<NationalDrugsImportDTO>();
/*  18 */     JSONArray list = JSONArray.fromObject(listData);
/*  19 */     for (int i = 0; i < list.size(); i++) {
/*  20 */       JSONObject jObj = list.getJSONObject(i);
/*  21 */       boolean checked = jObj.getBoolean("check");
/*  22 */       if (checked) {
/*  23 */         NationalDrugsImportDTO dto = new NationalDrugsImportDTO();
/*  24 */         StringBuffer error = new StringBuffer();
/*  25 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  27 */         if (jObj.containsKey("gam001") && jObj.getString("gam001").trim().length() != 0) {
/*  28 */           dto.setGam001(jObj.getString("gam001"));
/*     */         } else {
/*  30 */           error.append("鑽搧浠ｇ爜涓嶈兘涓虹┖!");
/*  31 */           dto.setCheck(Boolean.valueOf(false));
/*  32 */           dto.setError(error.toString());
/*  33 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  36 */         if (jObj.containsKey("gam002") && jObj.getString("gam002").trim().length() != 0) {
/*  37 */           dto.setGam002(jObj.getString("gam002"));
/*     */         } else {
/*  39 */           dto.setGam002("");
/*     */         } 
/*  41 */         if (jObj.containsKey("gam003") && jObj.getString("gam003").trim().length() != 0) {
/*  42 */           dto.setGam003(jObj.getString("gam003"));
/*     */         } else {
/*  44 */           dto.setGam003("");
/*     */         } 
/*  46 */         if (jObj.containsKey("gam004") && jObj.getString("gam004").trim().length() != 0) {
/*  47 */           dto.setGam004(jObj.getString("gam004"));
/*     */         } else {
/*  49 */           dto.setGam004("");
/*     */         } 
/*  51 */         if (jObj.containsKey("gam005") && jObj.getString("gam005").trim().length() != 0) {
/*  52 */           dto.setGam005(jObj.getString("gam005"));
/*     */         } else {
/*  54 */           dto.setGam005("");
/*     */         } 
/*  56 */         if (jObj.containsKey("gam006") && jObj.getString("gam006").trim().length() != 0) {
/*  57 */           dto.setGam006(jObj.getString("gam006"));
/*     */         } else {
/*  59 */           dto.setGam006("");
/*     */         } 
/*  61 */         if (jObj.containsKey("gam007") && jObj.getString("gam007").trim().length() != 0) {
/*  62 */           dto.setGam007(jObj.getString("gam007"));
/*     */         } else {
/*  64 */           dto.setGam007("");
/*     */         } 
/*  66 */         if (jObj.containsKey("gam008") && jObj.getString("gam008").trim().length() != 0) {
/*  67 */           dto.setGam008(jObj.getString("gam008"));
/*     */         } else {
/*  69 */           dto.setGam008("");
/*     */         } 
/*  71 */         if (jObj.containsKey("gam009") && jObj.getString("gam009").trim().length() != 0) {
/*  72 */           dto.setGam009(jObj.getString("gam009"));
/*     */         } else {
/*  74 */           dto.setGam009("");
/*     */         } 
/*  76 */         if (jObj.containsKey("gam010") && jObj.getString("gam010").trim().length() != 0) {
/*  77 */           dto.setGam010(jObj.getString("gam010"));
/*     */         } else {
/*  79 */           dto.setGam010("");
/*     */         } 
/*  81 */         if (jObj.containsKey("gam011") && jObj.getString("gam011").trim().length() != 0) {
/*  82 */           dto.setGam011(jObj.getString("gam011"));
/*     */         } else {
/*  84 */           dto.setGam011("");
/*     */         } 
/*  86 */         if (jObj.containsKey("gam012") && jObj.getString("gam012").trim().length() != 0) {
/*  87 */           dto.setGam012(jObj.getString("gam012"));
/*     */         } else {
/*  89 */           dto.setGam012("");
/*     */         } 
/*  91 */         if (jObj.containsKey("gam013") && jObj.getString("gam013").trim().length() != 0) {
/*  92 */           dto.setGam013(jObj.getString("gam013"));
/*     */         } else {
/*  94 */           dto.setGam013("");
/*     */         } 
/*  96 */         if (jObj.containsKey("gam014") && jObj.getString("gam014").trim().length() != 0) {
/*  97 */           dto.setGam014(jObj.getString("gam014"));
/*     */         } else {
/*  99 */           dto.setGam014("");
/*     */         } 
/* 101 */         if (jObj.containsKey("gam015") && jObj.getString("gam015").trim().length() != 0) {
/* 102 */           dto.setGam015(jObj.getString("gam015"));
/*     */         } else {
/* 104 */           dto.setGam015("");
/*     */         } 
/* 106 */         if (jObj.containsKey("gam016") && jObj.getString("gam016").trim().length() != 0) {
/* 107 */           dto.setGam016(jObj.getString("gam016"));
/*     */         } else {
/* 109 */           dto.setGam016("");
/*     */         } 
/* 111 */         if (jObj.containsKey("gam017") && jObj.getString("gam017").trim().length() != 0) {
/* 112 */           dto.setGam017(jObj.getString("gam017"));
/*     */         } else {
/* 114 */           dto.setGam017("");
/*     */         } 
/* 116 */         if (jObj.containsKey("gam018") && jObj.getString("gam018").trim().length() != 0) {
/* 117 */           dto.setGam018(jObj.getString("gam018"));
/*     */         } else {
/* 119 */           dto.setGam018("");
/*     */         } 
/* 121 */         if (jObj.containsKey("gam019") && jObj.getString("gam019").trim().length() != 0) {
/* 122 */           dto.setGam019(jObj.getString("gam019"));
/*     */         } else {
/* 124 */           dto.setGam019("");
/*     */         } 
/* 126 */         if (jObj.containsKey("gam020") && jObj.getString("gam020").trim().length() != 0) {
/* 127 */           dto.setGam020(jObj.getString("gam020"));
/*     */         } else {
/* 129 */           dto.setGam020("");
/*     */         } 
/* 131 */         if (jObj.containsKey("gam021") && jObj.getString("gam021").trim().length() != 0) {
/* 132 */           dto.setGam021(jObj.getString("gam021"));
/*     */         } else {
/* 134 */           dto.setGam021("");
/*     */         } 
/* 136 */         if (jObj.containsKey("gam022") && jObj.getString("gam022").trim().length() != 0) {
/* 137 */           dto.setGam022(jObj.getString("gam022"));
/*     */         } else {
/* 139 */           dto.setGam022("");
/*     */         } 
/*     */         
/* 142 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 146 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(NationalDrugsImportDTO dto) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 153 */       HBUtil.executeUpdate("delete from gb21");
/* 154 */     } catch (Exception e) {
/* 155 */       throw new AppException("鍒犻櫎鍘嗗彶鏁版嵁澶辫触." + e.toString());
/*     */     } 
/* 157 */     List<Gb21> list = DateFactory.JsonOne(Gb21.class, dto.getGrid1Data(), null);
/* 158 */     for (int i = 0; i < list.size(); i++) {
/* 159 */       ((Gb21)list.get(i)).setGam000(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_GAM000"))));
/* 160 */       sess.save(list.get(i));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\NationalDrugsImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
