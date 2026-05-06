/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.bankaccountport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.bankaccountimport.BankAccountImportBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bankaccountimport.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.bankaccountport.BankAccountImportFormDTO;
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
/*    */ public class BankAccountImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String param1, String eac158, String aae008) throws AppException {
/* 31 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 32 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 34 */     for (int i = 0; i < jList.size(); i++) {
/* 35 */       JSONObject jObj = jList.getJSONObject(i);
/* 36 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 38 */       if (jObj.containsKey("aac003")) {
/* 39 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 41 */       if (jObj.containsKey("aae010")) {
/* 42 */         dto.setAae010(jObj.getString("aae010"));
/*    */       }
/* 44 */       if (jObj.containsKey("aae135")) {
/* 45 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 47 */       items.add(dto);
/*    */     } 
/* 49 */     BankAccountImportBS bankAccountImportBS = new BankAccountImportBS();
/* 50 */     return bankAccountImportBS.checkAccountInfoIsRight(items, param1, eac158, aae008);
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
/*    */   public void save(BankAccountImportFormDTO bankAccountImportFormDTO) throws AppException {
/* 64 */     BankAccountImportBS bankAccountImportBS = new BankAccountImportBS();
/*    */ 
/*    */     
/* 67 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 68 */     JSONArray jList = JSONArray.fromObject(bankAccountImportFormDTO.getSaveData());
/*    */     
/* 70 */     for (int i = 0; i < jList.size(); i++) {
/* 71 */       JSONObject jObj = jList.getJSONObject(i);
/* 72 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 74 */       if (jObj.containsKey("aae135")) {
/* 75 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 77 */       if (jObj.containsKey("aac003")) {
/* 78 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 80 */       dto.setAae010(jObj.getString("aae010"));
/* 81 */       dto.setAae008(bankAccountImportFormDTO.getAae008());
/* 82 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 83 */       items.add(dto);
/*    */     } 
/*    */     
/* 86 */     bankAccountImportBS.setItems(items);
/*    */     
/* 88 */     bankAccountImportBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\bankaccountport\BankAccountImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
