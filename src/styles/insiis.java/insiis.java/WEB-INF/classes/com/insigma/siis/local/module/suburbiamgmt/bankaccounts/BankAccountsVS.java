/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.bankaccounts;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BankAccountBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.bankaccounts.BankAccountsForm;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BankAccountsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info) throws AppException {
/* 32 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 33 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 35 */     for (int i = 0; i < jList.size(); i++) {
/* 36 */       JSONObject jObj = jList.getJSONObject(i);
/* 37 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 39 */       if (jObj.containsKey("aac003")) {
/* 40 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 42 */       if (jObj.containsKey("aae010")) {
/* 43 */         dto.setAae010(jObj.getString("aae010"));
/*    */       }
/* 45 */       if (jObj.containsKey("aae135")) {
/* 46 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 48 */       items.add(dto);
/*    */     } 
/* 50 */     BankAccountBS bs = new BankAccountBS();
/* 51 */     return bs.checkAccountInfoIsRight1(items);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BankAccountsForm bankAccountUpdateFormDTO) throws AppException {
/* 66 */     BankAccountBS bankAccountBS = new BankAccountBS();
/*    */ 
/*    */     
/* 69 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 70 */     JSONArray jList = JSONArray.fromObject(bankAccountUpdateFormDTO.getSaveData());
/*    */     
/* 72 */     for (int i = 0; i < jList.size(); i++) {
/* 73 */       JSONObject jObj = jList.getJSONObject(i);
/* 74 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 75 */       dto.setEac001(jObj.getString("eac001"));
/* 76 */       if (jObj.containsKey("aae135")) {
/* 77 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 79 */       if (jObj.containsKey("aac003")) {
/* 80 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 82 */       dto.setAae010(jObj.getString("aae010"));
/* 83 */       dto.setAae008(bankAccountUpdateFormDTO.getAae008());
/* 84 */       dto = bankAccountBS.checkAccountInfo(dto);
/* 85 */       items.add(dto);
/*    */     } 
/*    */     
/* 88 */     bankAccountBS.setItems(items);
/*    */     
/* 90 */     bankAccountBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\bankaccounts\BankAccountsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
