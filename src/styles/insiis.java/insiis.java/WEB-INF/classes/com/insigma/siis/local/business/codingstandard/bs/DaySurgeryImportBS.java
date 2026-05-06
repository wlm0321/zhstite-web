/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb07;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.daysurgeryimport.DaySurgeryImportDTO;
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
/*     */ public class DaySurgeryImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<DaySurgeryImportDTO> check(String listData) throws AppException {
/*  27 */     List<DaySurgeryImportDTO> batchList = new ArrayList<DaySurgeryImportDTO>();
/*  28 */     JSONArray list = JSONArray.fromObject(listData);
/*  29 */     for (int i = 0; i < list.size(); i++) {
/*  30 */       JSONObject jObj = list.getJSONObject(i);
/*  31 */       boolean checked = jObj.getBoolean("check");
/*  32 */       if (checked) {
/*  33 */         DaySurgeryImportDTO dto = new DaySurgeryImportDTO();
/*  34 */         StringBuffer error = new StringBuffer();
/*  35 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  37 */         if (jObj.containsKey("gag001") && jObj.getString("gag001").trim().length() != 0) {
/*  38 */           dto.setGag001(jObj.getString("gag001"));
/*     */         } else {
/*  40 */           error.append("ID涓嶈兘涓虹┖!");
/*  41 */           dto.setCheck(Boolean.valueOf(false));
/*  42 */           dto.setError(error.toString());
/*  43 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  46 */         if (jObj.containsKey("gag002") && jObj.getString("gag002").trim().length() != 0) {
/*  47 */           dto.setGag002(jObj.getString("gag002"));
/*     */         } else {
/*  49 */           error.append("鍥藉鐥呯浠ｇ爜涓嶈兘涓虹┖!");
/*  50 */           dto.setCheck(Boolean.valueOf(false));
/*  51 */           dto.setError(error.toString());
/*  52 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  55 */         if (jObj.containsKey("gag003") && jObj.getString("gag003").trim().length() != 0) {
/*  56 */           dto.setGag003(jObj.getString("gag003"));
/*     */         } else {
/*  58 */           error.append("鍥藉鐥呯鍚嶇О涓嶈兘涓虹┖!");
/*  59 */           dto.setCheck(Boolean.valueOf(false));
/*  60 */           dto.setError(error.toString());
/*  61 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  64 */         if (jObj.containsKey("gag004") && jObj.getString("gag004").trim().length() != 0) {
/*  65 */           dto.setGag004(jObj.getString("gag004"));
/*     */         } else {
/*  67 */           error.append("鏄犲皠鍚庣梾绉嶄唬鐮侊紙鍖讳繚鐗圛CD-10锛変笉鑳戒负绌?");
/*  68 */           dto.setCheck(Boolean.valueOf(false));
/*  69 */           dto.setError(error.toString());
/*  70 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  73 */         if (jObj.containsKey("gag005") && jObj.getString("gag005").trim().length() != 0) {
/*  74 */           dto.setGag005(jObj.getString("gag005"));
/*     */         } else {
/*  76 */           error.append("鏄犲皠鍚庣梾绉嶅悕绉帮紙鍖讳繚鐗圛CD-10锛変笉鑳戒负绌?");
/*  77 */           dto.setCheck(Boolean.valueOf(false));
/*  78 */           dto.setError(error.toString());
/*  79 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  82 */         if (jObj.containsKey("gag006") && jObj.getString("gag006").trim().length() != 0) {
/*  83 */           dto.setGag006(jObj.getString("gag006"));
/*     */         } else {
/*  85 */           error.append("鍥藉鎵嬫湳浠ｇ爜涓嶈兘涓虹┖!");
/*  86 */           dto.setCheck(Boolean.valueOf(false));
/*  87 */           dto.setError(error.toString());
/*  88 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  91 */         if (jObj.containsKey("gag007") && jObj.getString("gag007").trim().length() != 0) {
/*  92 */           dto.setGag007(jObj.getString("gag007"));
/*     */         } else {
/*  94 */           error.append("鍥藉鎵嬫湳鍚嶇О涓嶈兘涓虹┖!");
/*  95 */           dto.setCheck(Boolean.valueOf(false));
/*  96 */           dto.setError(error.toString());
/*  97 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 100 */         if (jObj.containsKey("gag008") && jObj.getString("gag008").trim().length() != 0) {
/* 101 */           dto.setGag008(jObj.getString("gag008"));
/*     */         } else {
/* 103 */           error.append("鏄犲皠鍚庣梾绉嶄唬鐮侊紙鍖讳繚鐗圛CD-9-CM3锛変笉鑳戒负绌?");
/* 104 */           dto.setCheck(Boolean.valueOf(false));
/* 105 */           dto.setError(error.toString());
/* 106 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 109 */         if (jObj.containsKey("gag009") && jObj.getString("gag009").trim().length() != 0) {
/* 110 */           dto.setGag009(jObj.getString("gag009"));
/*     */         } else {
/* 112 */           error.append("鏄犲皠鍚庣梾绉嶅悕绉帮紙鍖讳繚鐗圛CD-9-CM3锛変笉鑳戒负绌?");
/* 113 */           dto.setCheck(Boolean.valueOf(false));
/* 114 */           dto.setError(error.toString());
/* 115 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 118 */         if (jObj.containsKey("gag010") && jObj.getString("gag010").trim().length() != 0) {
/* 119 */           dto.setGag010(jObj.getString("gag010"));
/*     */         } else {
/* 121 */           error.append("鍦版柟鐥呯浠ｇ爜涓嶈兘涓虹┖!");
/* 122 */           dto.setCheck(Boolean.valueOf(false));
/* 123 */           dto.setError(error.toString());
/* 124 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 127 */         if (jObj.containsKey("gag011") && jObj.getString("gag011").trim().length() != 0) {
/* 128 */           dto.setGag011(jObj.getString("gag011"));
/*     */         } else {
/* 130 */           error.append("鍦版柟鐥呯鍚嶇О涓嶈兘涓虹┖!");
/* 131 */           dto.setCheck(Boolean.valueOf(false));
/* 132 */           dto.setError(error.toString());
/* 133 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 136 */         if (jObj.containsKey("gag012") && jObj.getString("gag012").trim().length() != 0) {
/* 137 */           dto.setGag012(jObj.getString("gag012"));
/*     */         } else {
/* 139 */           error.append("鍦版柟鎵嬫湳浠ｇ爜涓嶈兘涓虹┖!");
/* 140 */           dto.setCheck(Boolean.valueOf(false));
/* 141 */           dto.setError(error.toString());
/* 142 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 145 */         if (jObj.containsKey("gag013") && jObj.getString("gag013").trim().length() != 0) {
/* 146 */           dto.setGag013(jObj.getString("gag013"));
/*     */         } else {
/* 148 */           error.append("鍦版柟鎵嬫湳鍚嶇О涓嶈兘涓虹┖!");
/* 149 */           dto.setCheck(Boolean.valueOf(false));
/* 150 */           dto.setError(error.toString());
/* 151 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 154 */         if (jObj.containsKey("gag014") && jObj.getString("gag014").trim().length() != 0) {
/* 155 */           dto.setGag014(jObj.getString("gag014"));
/*     */         } else {
/* 157 */           error.append("瑕嗙洊鑼冨洿涓嶈兘涓虹┖!");
/* 158 */           dto.setCheck(Boolean.valueOf(false));
/* 159 */           dto.setError(error.toString());
/* 160 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 163 */         if (jObj.containsKey("gag015") && jObj.getString("gag015").trim().length() != 0) {
/* 164 */           dto.setGag015(jObj.getString("gag015"));
/*     */         } else {
/* 166 */           error.append("鐢熸晥鏃ユ湡涓嶈兘涓虹┖!");
/* 167 */           dto.setCheck(Boolean.valueOf(false));
/* 168 */           dto.setError(error.toString());
/* 169 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/* 172 */         if (jObj.containsKey("gag016") && jObj.getString("gag016").trim().length() != 0) {
/* 173 */           dto.setGag016(jObj.getString("gag016"));
/*     */         } else {
/* 175 */           dto.setGag016("");
/*     */         } 
/* 177 */         if (jObj.containsKey("gag017") && jObj.getString("gag017").trim().length() != 0) {
/* 178 */           dto.setGag017(jObj.getString("gag017"));
/*     */         } else {
/* 180 */           error.append("鏄惁鏈夋晥涓嶈兘涓虹┖!");
/* 181 */           dto.setCheck(Boolean.valueOf(false));
/* 182 */           dto.setError(error.toString());
/* 183 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/* 187 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(DaySurgeryImportDTO dto) throws AppException {
/* 196 */     HBSession sess = HBUtil.getHBSession();
/* 197 */     List<Gb07> list = DateFactory.JsonOne(Gb07.class, dto.getGrid1Data(), null);
/* 198 */     for (int i = 0; i < list.size(); i++)
/* 199 */       sess.save(list.get(i)); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\DaySurgeryImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
