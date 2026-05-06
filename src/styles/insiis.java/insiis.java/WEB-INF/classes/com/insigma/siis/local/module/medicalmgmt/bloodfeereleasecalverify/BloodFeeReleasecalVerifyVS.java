/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecalverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BloodFeeReleasecalVerifyBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecalverify.BloodFeeReleasecalVerifyDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BloodFeeReleasecalVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void audit(BloodFeeReleasecalVerifyDTO bfdto) throws AppException {
/* 19 */     JSONArray jList = JSONArray.fromObject(bfdto.getKcicData());
/* 20 */     BloodFeeReleasecalVerifyBS bfvbs = new BloodFeeReleasecalVerifyBS();
/* 21 */     String flag = bfdto.getFlag();
/* 22 */     for (int i = 0; i < jList.size(); i++) {
/* 23 */       JSONObject jObj = jList.getJSONObject(i);
/* 24 */       boolean checked = jObj.getBoolean("check");
/* 25 */       if (checked) {
/* 26 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/* 27 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 28 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 29 */         String aaa121 = jObj.getString("aaa121");
/* 30 */         Double eke083 = Double.valueOf(jObj.getDouble("eke083"));
/* 31 */         bfdto.setAaz308(aaz308);
/* 32 */         bfdto.setAac001(aac001);
/* 33 */         bfdto.setAaz001(aaz001);
/* 34 */         bfdto.setAaa121(aaa121);
/* 35 */         bfdto.setEke083(eke083);
/* 36 */         if ("1".equals(flag)) {
/* 37 */           bfvbs.auditpass(bfdto);
/*    */         } else {
/* 39 */           bfvbs.auditnopass(bfdto);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bloodfeereleasecalverify\BloodFeeReleasecalVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
