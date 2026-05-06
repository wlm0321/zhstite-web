/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.deadpersonimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.DeadPersonImportBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.deadpersonimport.DeadPersonImportFormDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DeadPersonImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String eac158) throws AppException {
/* 21 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 22 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 24 */     for (int i = 0; i < jList.size(); i++) {
/* 25 */       JSONObject jObj = jList.getJSONObject(i);
/* 26 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 31 */       if (jObj.containsKey("aac003")) {
/* 32 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 34 */       if (jObj.containsKey("aae135")) {
/* 35 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 37 */       if (jObj.containsKey("deaddate")) {
/* 38 */         dto.setDeaddate(jObj.getString("deaddate"));
/*    */       }
/* 40 */       items.add(dto);
/*    */     } 
/* 42 */     DeadPersonImportBS bankAccountUpdateBS = new DeadPersonImportBS();
/* 43 */     return bankAccountUpdateBS.checkAccountInfoIsRight(items, eac158);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DeadPersonImportFormDTO dto) throws AppException {
/* 51 */     DeadPersonImportBS bs = new DeadPersonImportBS();
/*    */     
/* 53 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 54 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/* 55 */     for (int i = 0; i < jList.size(); i++) {
/* 56 */       JSONObject jObj = jList.getJSONObject(i);
/* 57 */       BankAccountInfoDTO dto1 = new BankAccountInfoDTO();
/*    */       
/* 59 */       if (jObj.containsKey("eaz998")) {
/* 60 */         dto1.setEaz998(jObj.getString("eaz998"));
/*    */       }
/* 62 */       if (jObj.containsKey("aac001")) {
/* 63 */         dto1.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*    */       }
/* 65 */       if (jObj.containsKey("szf")) {
/* 66 */         dto1.setSzf(Double.valueOf(jObj.getDouble("szf")));
/*    */       }
/* 68 */       items.add(dto1);
/*    */     } 
/* 70 */     bs.setItems(items);
/* 71 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\deadpersonimport\DeadPersonImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
