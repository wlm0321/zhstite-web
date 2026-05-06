/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.bankaccountimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountImportBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.bankaccountimport.BankAccountImportFormDTO;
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
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String param1, String eac158) throws AppException {
/* 31 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 32 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 34 */     for (int i = 0; i < jList.size(); i++) {
/* 35 */       JSONObject jObj = jList.getJSONObject(i);
/* 36 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 38 */       if (jObj.containsKey("eac001")) {
/* 39 */         dto.setEac001(jObj.getString("eac001"));
/*    */       }
/* 41 */       if (jObj.containsKey("aac003")) {
/* 42 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 44 */       if (jObj.containsKey("aae010")) {
/* 45 */         dto.setAae010(jObj.getString("aae010"));
/*    */       }
/* 47 */       if (jObj.containsKey("aae135")) {
/* 48 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 50 */       items.add(dto);
/*    */     } 
/* 52 */     BankAccountImportBS bankAccountImportBS = new BankAccountImportBS();
/* 53 */     return bankAccountImportBS.checkAccountInfoIsRight(items, param1, eac158);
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
/* 67 */     BankAccountImportBS bankAccountImportBS = new BankAccountImportBS();
/*    */ 
/*    */     
/* 70 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 71 */     JSONArray jList = JSONArray.fromObject(bankAccountImportFormDTO.getSaveData());
/*    */     
/* 73 */     for (int i = 0; i < jList.size(); i++) {
/* 74 */       JSONObject jObj = jList.getJSONObject(i);
/* 75 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 76 */       dto.setEac001(jObj.getString("eac001"));
/* 77 */       if (jObj.containsKey("aae135")) {
/* 78 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 80 */       if (jObj.containsKey("aac003")) {
/* 81 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 83 */       dto.setAae010(jObj.getString("aae010"));
/* 84 */       dto.setAae008(bankAccountImportFormDTO.getAae008());
/* 85 */       dto = bankAccountImportBS.checkAccountInfo(dto);
/* 86 */       items.add(dto);
/*    */     } 
/*    */     
/* 89 */     bankAccountImportBS.setItems(items);
/*    */     
/* 91 */     bankAccountImportBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\bankaccountimport\BankAccountImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
