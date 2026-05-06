/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.dbaccounts;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.DbAccountBS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.dbaccounts.DbAccountsForm;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DbAccountsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BankAccountInfoDTO> checkAccount(String info) throws AppException {
/*  35 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/*  36 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  38 */     for (int i = 0; i < jList.size(); i++) {
/*  39 */       JSONObject jObj = jList.getJSONObject(i);
/*  40 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*     */       
/*  42 */       if (jObj.containsKey("AAC003")) {
/*  43 */         dto.setAAC003(jObj.getString("AAC003"));
/*     */       }
/*  45 */       if (jObj.containsKey("AAE135")) {
/*  46 */         dto.setAAE135(jObj.getString("AAE135"));
/*     */       }
/*  48 */       if (jObj.containsKey("AAE135S")) {
/*  49 */         dto.setAAE135S(jObj.getString("AAE135S"));
/*     */       }
/*  51 */       if (jObj.containsKey("AAE002S")) {
/*  52 */         dto.setAAE002S(Long.valueOf(jObj.getLong("AAE002S")));
/*     */       }
/*  54 */       if (jObj.containsKey("AAB301S")) {
/*  55 */         dto.setAAB301S(jObj.getString("AAB301S"));
/*     */       }
/*     */       
/*  58 */       items.add(dto);
/*     */     } 
/*  60 */     DbAccountBS bs = new DbAccountBS();
/*  61 */     return bs.checkAccountInfoIsRight1(items);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DbAccountsForm bankAccountUpdateFormDTO) throws AppException {
/*  76 */     DbAccountBS bankAccountBS = new DbAccountBS();
/*     */ 
/*     */     
/*  79 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/*  80 */     JSONArray jList = JSONArray.fromObject(bankAccountUpdateFormDTO.getSaveData());
/*     */     
/*  82 */     for (int i = 0; i < jList.size(); i++) {
/*  83 */       JSONObject jObj = jList.getJSONObject(i);
/*  84 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*  85 */       if (jObj.containsKey("AAC003")) {
/*  86 */         dto.setAAC003(jObj.getString("AAC003"));
/*     */       }
/*  88 */       if (jObj.containsKey("AAE135")) {
/*  89 */         dto.setAAE135(jObj.getString("AAE135"));
/*     */       }
/*  91 */       if (jObj.containsKey("AAE135S")) {
/*  92 */         dto.setAAE135S(jObj.getString("AAE135S"));
/*     */       }
/*  94 */       if (jObj.containsKey("AAE002S")) {
/*  95 */         dto.setAAE002S(Long.valueOf(jObj.getLong("AAE002S")));
/*     */       }
/*  97 */       if (jObj.containsKey("AAB301S")) {
/*  98 */         dto.setAAB301S(jObj.getString("AAB301S"));
/*     */       }
/*     */       
/* 101 */       dto.setEac068(bankAccountUpdateFormDTO.getEac068());
/*     */       
/* 103 */       dto = bankAccountBS.checkAccountInfo(dto);
/* 104 */       items.add(dto);
/*     */     } 
/*     */     
/* 107 */     bankAccountBS.setItems(items);
/*     */     
/* 109 */     bankAccountBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\dbaccounts\DbAccountsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
