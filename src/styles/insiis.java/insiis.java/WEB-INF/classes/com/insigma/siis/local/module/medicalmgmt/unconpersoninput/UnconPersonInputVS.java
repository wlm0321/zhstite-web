/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.unconpersoninput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.UnconPersonInputBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.UnconPersonInputDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnconPersonInputVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   void doSave(UnconPersonInputDTO upidto) throws AppException {
/* 21 */     UnconPersonInputBS upibs = new UnconPersonInputBS();
/* 22 */     JSONArray jList = JSONArray.fromObject(upidto.getGrid1Data());
/* 23 */     for (int i = 0; i < jList.size(); i++) {
/* 24 */       JSONObject jObj = jList.getJSONObject(i);
/* 25 */       boolean checked = jObj.getBoolean("check");
/* 26 */       if (checked) {
/*    */         try {
/* 28 */           this.aaz002 = BusinessLogBS.initializeBusLog("K10052", "2");
/* 29 */           this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KCZ1");
/* 30 */         } catch (Exception e) {
/* 31 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 33 */         upidto.setAaz216(Long.valueOf(jObj.getLong("aaz216")));
/* 34 */         upidto.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 35 */         upidto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 36 */         upidto.setAaz002(this.aaz002);
/* 37 */         upidto.setAaz308(this.aaz308);
/* 38 */         upibs.doSave(upidto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgm\\unconpersoninput\UnconPersonInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
