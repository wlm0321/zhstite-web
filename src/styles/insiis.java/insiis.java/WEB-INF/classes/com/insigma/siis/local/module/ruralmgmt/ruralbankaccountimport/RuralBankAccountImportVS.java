/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.ruralbankaccountimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralBankAccountBS;
/*    */ import com.insigma.siis.local.module.ruralmgmt.ruralbankaccountimport.RuralBankAccountImportDTO;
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
/*    */ public class RuralBankAccountImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info) throws AppException {
/* 30 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 31 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 33 */     for (int i = 0; i < jList.size(); i++) {
/* 34 */       JSONObject jObj = jList.getJSONObject(i);
/* 35 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 37 */       if (jObj.containsKey("aac003")) {
/* 38 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 40 */       if (jObj.containsKey("aae010")) {
/* 41 */         dto.setAae010(jObj.getString("aae010"));
/*    */       }
/* 43 */       if (jObj.containsKey("aae135")) {
/* 44 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 46 */       items.add(dto);
/*    */     } 
/* 48 */     RuralBankAccountBS bs = new RuralBankAccountBS();
/* 49 */     return bs.checkAccountInfoIsRight1(items);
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
/*    */   public void save(RuralBankAccountImportDTO bankAccountDTO) throws AppException {
/* 62 */     RuralBankAccountBS bankAccountBS = new RuralBankAccountBS();
/*    */ 
/*    */     
/* 65 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 66 */     JSONArray jList = JSONArray.fromObject(bankAccountDTO.getSaveData());
/*    */     
/* 68 */     for (int i = 0; i < jList.size(); i++) {
/* 69 */       JSONObject jObj = jList.getJSONObject(i);
/* 70 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 71 */       dto.setEac001(jObj.getString("eac001"));
/* 72 */       if (jObj.containsKey("aae135")) {
/* 73 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 75 */       if (jObj.containsKey("aac003")) {
/* 76 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 78 */       dto.setAae010(jObj.getString("aae010"));
/* 79 */       dto.setAae008(bankAccountDTO.getAae008());
/* 80 */       dto = bankAccountBS.checkAccountInfo(dto);
/* 81 */       items.add(dto);
/*    */     } 
/*    */     
/* 84 */     bankAccountBS.setItems(items);
/*    */     
/* 86 */     bankAccountBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\ruralbankaccountimport\RuralBankAccountImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
