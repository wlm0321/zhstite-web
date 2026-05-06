/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.bankaccountupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountUpdateBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.bankaccountupdate.BankAccountUpdateFormDTO;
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
/*    */ public class BankAccountUpdateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String eac158, String param1) throws AppException {
/* 28 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 29 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 31 */     for (int i = 0; i < jList.size(); i++) {
/* 32 */       JSONObject jObj = jList.getJSONObject(i);
/* 33 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 35 */       if (jObj.containsKey("eac001")) {
/* 36 */         dto.setEac001(jObj.getString("eac001"));
/*    */       }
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
/* 49 */     BankAccountUpdateBS bankAccountUpdateBS = new BankAccountUpdateBS();
/* 50 */     return bankAccountUpdateBS.checkAccountInfoIsRight(items, eac158, param1);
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
/*    */   public void save(BankAccountUpdateFormDTO bankAccountUpdateFormDTO) throws AppException {
/* 65 */     BankAccountUpdateBS bankAccountUpdateBS = new BankAccountUpdateBS();
/*    */ 
/*    */     
/* 68 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 69 */     JSONArray jList = JSONArray.fromObject(bankAccountUpdateFormDTO.getSaveData());
/*    */     
/* 71 */     for (int i = 0; i < jList.size(); i++) {
/* 72 */       JSONObject jObj = jList.getJSONObject(i);
/* 73 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 74 */       dto.setEac001(jObj.getString("eac001"));
/* 75 */       if (jObj.containsKey("aae135")) {
/* 76 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 78 */       if (jObj.containsKey("aac003")) {
/* 79 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 81 */       dto.setAae010(jObj.getString("aae010"));
/* 82 */       dto.setAae008(bankAccountUpdateFormDTO.getAae008());
/* 83 */       dto = bankAccountUpdateBS.checkAccountInfo(dto);
/* 84 */       items.add(dto);
/*    */     } 
/*    */     
/* 87 */     bankAccountUpdateBS.setItems(items);
/*    */     
/* 89 */     bankAccountUpdateBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\bankaccountupdate\BankAccountUpdateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
