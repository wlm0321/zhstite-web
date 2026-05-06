/*     */ package WEB.com.insigma.siis.local.module.maternitymgmt.maternityparammgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityParamBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.MaternityParamDTO;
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
/*     */ 
/*     */ public class MaternityParamVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<MaternityParamDTO> retriveMaternityParam() throws AppException {
/*  25 */     return (new MaternityParamBS()).retriveMaternityParam();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MaternityParamDTO maternityParamDTO) throws AppException {
/*  36 */     String delData = maternityParamDTO.getDelData();
/*  37 */     List<Long> delLst = new ArrayList<Long>();
/*  38 */     if (delData != null && !delData.equals("")) {
/*  39 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/*  40 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/*  41 */         Long eaz046 = Long.valueOf(jsonDelArray.getString(j));
/*  42 */         delLst.add(eaz046);
/*     */       } 
/*     */     } 
/*     */     
/*  46 */     String jsonstr = maternityParamDTO.getGridItemData();
/*  47 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  48 */     List<MaternityParamDTO> ma01Lst = new ArrayList<MaternityParamDTO>();
/*  49 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  51 */       MaternityParamDTO newMaternityParamDTO = new MaternityParamDTO();
/*  52 */       if (jObj.containsKey("eaz046")) {
/*  53 */         Long eaz046 = Long.valueOf(jObj.getString("eaz046"));
/*  54 */         newMaternityParamDTO.setEaz046(eaz046);
/*     */       } 
/*     */       
/*  57 */       String amc026 = jObj.getString("amc026");
/*  58 */       if (jObj.containsKey("amc028")) {
/*  59 */         Long amc028 = Long.valueOf(0L);
/*  60 */         if (jObj.getString("amc028") == null || jObj.getString("amc028").equals("")) {
/*  61 */           amc028 = null;
/*     */         } else {
/*  63 */           amc028 = Long.valueOf(jObj.getString("amc028"));
/*  64 */           if (amc028.longValue() == 0L) {
/*  65 */             amc028 = null;
/*     */           }
/*     */         } 
/*     */         
/*  69 */         newMaternityParamDTO.setAmc028(amc028);
/*     */       } 
/*     */       
/*  72 */       Long aae041 = Long.valueOf(0L);
/*     */ 
/*     */ 
/*     */       
/*  76 */       aae041 = Long.valueOf(jObj.getString("aae041"));
/*  77 */       if (jObj.containsKey("aae042")) {
/*  78 */         Long aae042 = Long.valueOf(0L);
/*  79 */         if (jObj.getString("aae042") == null || jObj.getString("aae042").equals("")) {
/*  80 */           aae042 = null;
/*     */         
/*     */         }
/*     */         else {
/*     */           
/*  85 */           aae042 = Long.valueOf(jObj.getString("aae042"));
/*  86 */           if (aae042.longValue() == 0L) {
/*  87 */             aae042 = null;
/*     */           }
/*     */         } 
/*  90 */         newMaternityParamDTO.setAae042(aae042);
/*     */       } 
/*  92 */       String aaa036 = jObj.getString("aaa036");
/*  93 */       Double eae010 = Double.valueOf(jObj.getString("eae010"));
/*  94 */       String eae012 = jObj.getString("eae012");
/*  95 */       String eae011 = jObj.getString("eae011");
/*  96 */       newMaternityParamDTO.setAmc026(amc026);
/*     */       
/*  98 */       newMaternityParamDTO.setAae041(aae041);
/*     */       
/* 100 */       newMaternityParamDTO.setAaa036(aaa036);
/* 101 */       newMaternityParamDTO.setEae010(eae010);
/* 102 */       newMaternityParamDTO.setEae012(eae012);
/* 103 */       newMaternityParamDTO.setEae011(eae011);
/* 104 */       ma01Lst.add(newMaternityParamDTO);
/*     */     } 
/*     */     
/* 107 */     MaternityParamBS maternityParamBS = new MaternityParamBS();
/* 108 */     maternityParamBS.setMa01ParamLst(ma01Lst);
/* 109 */     maternityParamBS.setDelLst(delLst);
/* 110 */     maternityParamBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\maternityparammgmt\MaternityParamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
