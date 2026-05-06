/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.transactioncheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.TransactionCheckBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.TransactionCheckDTO;
/*     */ import java.io.IOException;
/*     */ import java.sql.SQLException;
/*     */ import jxl.read.biff.BiffException;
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
/*     */ public class TransactionCheckVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(TransactionCheckDTO tcdto) throws BiffException, IOException, SQLException, AppException {
/*  67 */     TransactionCheckBS tcbs = new TransactionCheckBS();
/*     */     
/*  69 */     if (tcdto.getFlag().equals("2")) {
/*  70 */       JSONArray jList = JSONArray.fromObject(tcdto.getGrid2Data());
/*  71 */       for (int i = 0; i < jList.size(); i++) {
/*  72 */         JSONObject jObj = jList.getJSONObject(i);
/*  73 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/*  74 */         tcbs.transactionInvalid(aaz308);
/*     */       } 
/*     */     } 
/*  77 */     if (tcdto.getFlag().equals("3")) {
/*  78 */       JSONArray List = JSONArray.fromObject(tcdto.getGrid3Data());
/*  79 */       for (int i = 0; i < List.size(); i++) {
/*  80 */         JSONObject jObj = List.getJSONObject(i);
/*  81 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/*  82 */         tcbs.transactionInvalid(aaz308);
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
/*     */ 
/*     */   
/*     */   public TransactionCheckDTO query(TransactionCheckDTO tcdto) throws SQLException, AppException {
/*  96 */     TransactionCheckBS tcbs = new TransactionCheckBS();
/*  97 */     return tcbs.query(tcdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear(TransactionCheckDTO tcdto) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void transactionInvalid(TransactionCheckDTO tcdto) throws SQLException, AppException {
/* 109 */     TransactionCheckBS tcbs = new TransactionCheckBS();
/* 110 */     JSONArray jList = JSONArray.fromObject(tcdto.getGrid1Data());
/* 111 */     for (int i = 0; i < jList.size(); i++) {
/* 112 */       JSONObject jObj = jList.getJSONObject(i);
/* 113 */       boolean checked = jObj.getBoolean("check");
/* 114 */       if (checked) {
/* 115 */         Long aaz216 = Long.valueOf(jObj.getLong("AAZ216"));
/* 116 */         tcbs.transactionInvalid(aaz216);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updatekC24(TransactionCheckDTO tcdto) {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\transactioncheck\TransactionCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
