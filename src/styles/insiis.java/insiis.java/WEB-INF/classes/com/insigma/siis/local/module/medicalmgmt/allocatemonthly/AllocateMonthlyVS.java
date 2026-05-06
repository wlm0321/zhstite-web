/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthly;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import java.sql.SQLException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllocateMonthlyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  29 */     AllocateMonthlyBS ambs = new AllocateMonthlyBS();
/*  30 */     return ambs.query(amdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePlan(AllocateMonthlyDTO amdto) throws AppException {
/*  39 */     String aaa121 = "K10030";
/*  40 */     if (amdto.getEke108().equals("27")) {
/*  41 */       aaa121 = "K10058";
/*     */     }
/*  43 */     if (!amdto.getAkb022().equals("1")) {
/*  44 */       aaa121 = "K10068";
/*     */     }
/*  46 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*  47 */     amdto.setAaz002(aaz002);
/*  48 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/*  49 */     AllocateMonthlyBS ambs = new AllocateMonthlyBS();
/*  50 */     for (int i = 0; i < jList.size(); i++) {
/*  51 */       JSONObject jObj = jList.getJSONObject(i);
/*  52 */       boolean checked = jObj.getBoolean("check");
/*  53 */       if (checked) {
/*     */         try {
/*  55 */           amdto.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KF20"));
/*  56 */         } catch (Exception e) {
/*  57 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/*  59 */         amdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  60 */         ambs.deletePlan(amdto);
/*  61 */         amdto.setAae044(jObj.getString("aae044"));
/*  62 */         amdto.setFlag("0");
/*  63 */         ambs.savePlan(amdto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/*  75 */     AllocateMonthlyBS ambs = new AllocateMonthlyBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     if (amdto.getAka028() == null || amdto.getAka028().equals("")) {
/*  82 */       amdto.setAka028("0");
/*     */     }
/*  84 */     String aaa121 = "K10030";
/*  85 */     if (amdto.getEke108().equals("27")) {
/*  86 */       aaa121 = "K10058";
/*     */     }
/*  88 */     if (!amdto.getAkb022().equals("1")) {
/*  89 */       aaa121 = "K10068";
/*     */     }
/*  91 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*     */ 
/*     */     
/*  94 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/*  95 */     for (int i = 0; i < jList.size(); i++) {
/*  96 */       Long aaz272 = Long.valueOf(0L);
/*  97 */       JSONObject jObj = jList.getJSONObject(i);
/*  98 */       boolean checked = jObj.getBoolean("check");
/*  99 */       if (checked) {
/*     */         Long aaz308; try {
/* 101 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF20");
/* 102 */         } catch (Exception e) {
/* 103 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/* 105 */         amdto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 106 */         amdto.setAae044(jObj.getString("aae044"));
/* 107 */         amdto.setAaz002(aaz002);
/* 108 */         amdto.setAaz308(aaz308);
/*     */         
/* 110 */         amdto.setEke108(jObj.getString("eae020"));
/*     */ 
/*     */         
/* 113 */         if ("1".equals(amdto.getType())) {
/* 114 */           amdto.setFlag("0");
/* 115 */           aaz272 = Long.valueOf(1L);
/*     */         }
/* 117 */         else if ("2".equals(amdto.getType())) {
/*     */           
/* 119 */           aaz272 = ambs.save(amdto);
/*     */           
/* 121 */           amdto.setFlag("1");
/* 122 */           amdto.setAae013("鎵嬪伐鐢熸垚鏈堢粨绠楀悗琛ュ綍璁″垝");
/* 123 */           amdto.setAaz272(aaz272);
/*     */         } 
/* 125 */         if (aaz272.longValue() > 0L) {
/* 126 */           ambs.deletePlan(amdto);
/* 127 */           ambs.savePlan(amdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDTO amdto) throws Exception {
/* 134 */     (new AllocateMonthlyBS()).saveTiaoZhen(amdto);
/*     */   }
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 138 */     (new AllocateMonthlyBS()).saveToAll(grid1Data);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthly\AllocateMonthlyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
