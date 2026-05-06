/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.bankaccountupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BankAccountUpdateBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.bankaccountupdate.BankAccountUpdateJbFormDTO;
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
/*    */ public class BankAccountUpdateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String eac158) throws AppException {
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
/* 52 */     BankAccountUpdateBS bankAccountUpdateBS = new BankAccountUpdateBS();
/* 53 */     return bankAccountUpdateBS.checkAccountInfoIsRight(items, eac158);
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
/*    */   public void save(BankAccountUpdateJbFormDTO bankAccountUpdateFormDTO) throws AppException {
/* 68 */     BankAccountUpdateBS bankAccountUpdateBS = new BankAccountUpdateBS();
/*    */ 
/*    */     
/* 71 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 72 */     JSONArray jList = JSONArray.fromObject(bankAccountUpdateFormDTO.getSaveData());
/*    */     
/* 74 */     for (int i = 0; i < jList.size(); i++) {
/* 75 */       JSONObject jObj = jList.getJSONObject(i);
/* 76 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 77 */       dto.setEac001(jObj.getString("eac001"));
/* 78 */       if (jObj.containsKey("aae135")) {
/* 79 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 81 */       if (jObj.containsKey("aac003")) {
/* 82 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 84 */       dto.setAae010(jObj.getString("aae010"));
/* 85 */       dto.setAae008(bankAccountUpdateFormDTO.getAae008());
/* 86 */       dto = bankAccountUpdateBS.checkAccountInfo(dto);
/* 87 */       items.add(dto);
/*    */     } 
/*    */     
/* 90 */     bankAccountUpdateBS.setItems(items);
/*    */     
/* 92 */     bankAccountUpdateBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\bankaccountupdate\BankAccountUpdateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
