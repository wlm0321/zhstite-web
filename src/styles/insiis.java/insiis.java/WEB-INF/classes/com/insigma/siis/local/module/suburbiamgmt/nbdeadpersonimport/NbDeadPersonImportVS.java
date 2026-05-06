/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.nbdeadpersonimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.NbPersonImportBS;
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
/*    */ public class NbDeadPersonImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(String info, String eac158) throws AppException {
/* 27 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 28 */     JSONArray jList = JSONArray.fromObject(info);
/*    */     
/* 30 */     for (int i = 0; i < jList.size(); i++) {
/* 31 */       JSONObject jObj = jList.getJSONObject(i);
/* 32 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*    */       
/* 34 */       if (jObj.containsKey("aac003")) {
/* 35 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 37 */       if (jObj.containsKey("aae135")) {
/* 38 */         dto.setAae135(jObj.getString("aae135"));
/*    */         
/* 40 */         IdCardManageBS bs = new IdCardManageBS();
/* 41 */         dto.setAae135(bs.checkIdCard(dto.getAae135()));
/*    */       } 
/* 43 */       if (jObj.containsKey("aae019")) {
/* 44 */         dto.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/*    */       }
/* 46 */       if (jObj.containsKey("aae101")) {
/* 47 */         dto.setAae101(jObj.getString("aae101"));
/*    */       }
/* 49 */       if (jObj.containsKey("aae100")) {
/* 50 */         dto.setAae100(jObj.getString("aae100"));
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 56 */       items.add(dto);
/*    */     } 
/* 58 */     NbPersonImportBS bankAccountUpdateBS = new NbPersonImportBS();
/* 59 */     return bankAccountUpdateBS.checkAccountInfoIsRight(items, eac158);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\nbdeadpersonimport\NbDeadPersonImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
