/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.fpacquisitionverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FpAcquisitionVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FpAcquisitionVerifyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.QueryFingerAlterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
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
/*    */ public class FpAcquisitionVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> applyQuery(QueryFingerAlterDTO qfadto) {
/* 26 */     return (new FpAcquisitionVerifyBS()).applyQuery(qfadto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedDetListDTO queryItem(Long aaz217) {
/* 34 */     return (new FpAcquisitionVerifyBS()).queryItem(aaz217);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(FpAcquisitionVerifyDTO favdto) throws AppException {
/* 41 */     FpAcquisitionVerifyBS bs = new FpAcquisitionVerifyBS();
/* 42 */     JSONArray jList = JSONArray.fromObject(favdto.getGridkc11Data());
/* 43 */     for (int i = 0; i < jList.size(); i++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(i);
/* 45 */       boolean checked = jObj.getBoolean("check");
/* 46 */       FpAcquisitionVerifyDTO favdto1 = new FpAcquisitionVerifyDTO();
/* 47 */       if (checked) {
/* 48 */         favdto1.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 49 */         favdto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 50 */         favdto1.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 51 */         favdto1.setAkc190(jObj.getString("akc190"));
/* 52 */         if (jObj.getString("eke066").equals("") || jObj.getString("eke066") == null) {
/* 53 */           throw new AppException("鎶辨瓑!璇疯緭鍏?姣斿缁撴灉!");
/*    */         }
/* 55 */         favdto1.setEke066(jObj.getString("eke066"));
/* 56 */         if (jObj.getString("eke067").equals("") || jObj.getString("eke067").equals("null")) {
/* 57 */           throw new AppException("鎶辨瓑!璇疯緭鍏?鏄惁鏈汉!");
/*    */         }
/* 59 */         favdto1.setEke067(jObj.getString("eke067"));
/* 60 */         if (jObj.getString("eke068").equals("") || jObj.getString("eke068").equals("null")) {
/* 61 */           throw new AppException("鎶辨瓑!璇疯緭鍏?鏄惁浣忛櫌!");
/*    */         }
/* 63 */         favdto1.setEke068(jObj.getString("eke068"));
/* 64 */         if (jObj.getString("eke069").equals("") || jObj.getString("eke069").equals("null")) {
/* 65 */           throw new AppException("鎶辨瓑!璇疯緭鍏?浣忛櫌鏄惁鍚堟硶!");
/*    */         }
/* 67 */         favdto1.setEke069(jObj.getString("eke069"));
/* 68 */         favdto1.setAae013(jObj.getString("aae013"));
/* 69 */         if (jObj.getJSONObject("ekz022").isNullObject()) {
/* 70 */           bs.addKc11(favdto1);
/*    */         } else {
/* 72 */           bs.unAudit(favdto1);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\fpacquisitionverify\FpAcquisitionVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
