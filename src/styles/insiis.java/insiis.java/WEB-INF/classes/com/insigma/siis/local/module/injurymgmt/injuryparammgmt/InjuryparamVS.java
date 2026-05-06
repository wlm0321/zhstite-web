/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryparammgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryparamBS;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryparamDTO;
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
/*     */ public class InjuryparamVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InjuryparamDTO> retriveInjuryParam() throws AppException {
/*  25 */     return (new InjuryparamBS()).retriveInjuryParam();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InjuryparamDTO injuryparamDTO) throws AppException {
/*  36 */     String delData = injuryparamDTO.getDelData();
/*  37 */     List<Long> delLst = new ArrayList<Long>();
/*  38 */     if (delData != null && !delData.equals("")) {
/*  39 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/*  40 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/*  41 */         Long eaz046 = Long.valueOf(jsonDelArray.getString(j));
/*  42 */         delLst.add(eaz046);
/*     */       } 
/*     */     } 
/*     */     
/*  46 */     String jsonstr = injuryparamDTO.getGridItemData();
/*  47 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  48 */     List<InjuryparamDTO> la03Lst = new ArrayList<InjuryparamDTO>();
/*  49 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  51 */       InjuryparamDTO newInjuryparamDTO = new InjuryparamDTO();
/*  52 */       if (jObj.containsKey("eaz046")) {
/*  53 */         Long eaz046 = Long.valueOf(jObj.getString("eaz046"));
/*  54 */         newInjuryparamDTO.setEaz046(eaz046);
/*     */       } 
/*     */       
/*  57 */       String ala041 = jObj.getString("ala041");
/*  58 */       if (jObj.containsKey("ala040")) {
/*  59 */         String ala040 = jObj.getString("ala040");
/*  60 */         newInjuryparamDTO.setAla040(ala040);
/*     */       } 
/*  62 */       if (jObj.containsKey("alc060")) {
/*  63 */         String alc060 = jObj.getString("alc060");
/*  64 */         newInjuryparamDTO.setAlc060(alc060);
/*     */       } 
/*     */       
/*  67 */       Long aae041 = Long.valueOf(0L);
/*     */ 
/*     */ 
/*     */       
/*  71 */       aae041 = Long.valueOf(jObj.getString("aae041"));
/*  72 */       if (jObj.containsKey("aae042")) {
/*  73 */         Long aae042 = Long.valueOf(0L);
/*  74 */         if (jObj.getString("aae042") == null || jObj.getString("aae042").equals("")) {
/*  75 */           aae042 = null;
/*     */         
/*     */         }
/*     */         else {
/*     */           
/*  80 */           aae042 = Long.valueOf(jObj.getString("aae042"));
/*  81 */           if (aae042.longValue() == 0L) {
/*  82 */             aae042 = null;
/*     */           }
/*     */         } 
/*  85 */         newInjuryparamDTO.setAae042(aae042);
/*     */       } 
/*  87 */       String aaa036 = jObj.getString("aaa036");
/*  88 */       Double eae010 = Double.valueOf(jObj.getString("eae010"));
/*  89 */       String eae011 = jObj.getString("eae011");
/*  90 */       newInjuryparamDTO.setAla041(ala041);
/*     */       
/*  92 */       newInjuryparamDTO.setAae041(aae041);
/*     */       
/*  94 */       newInjuryparamDTO.setAaa036(aaa036);
/*  95 */       newInjuryparamDTO.setEae010(eae010);
/*  96 */       newInjuryparamDTO.setEae011(eae011);
/*  97 */       la03Lst.add(newInjuryparamDTO);
/*     */     } 
/*     */     
/* 100 */     InjuryparamBS injuryparamBS = new InjuryparamBS();
/* 101 */     injuryparamBS.setLa03ParamLst(la03Lst);
/* 102 */     injuryparamBS.setDelLst(delLst);
/* 103 */     injuryparamBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryparammgmt\InjuryparamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
