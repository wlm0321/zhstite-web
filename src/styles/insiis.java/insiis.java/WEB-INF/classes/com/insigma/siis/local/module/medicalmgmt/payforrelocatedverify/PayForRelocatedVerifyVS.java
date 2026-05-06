/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.payforrelocatedverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.payforpatientrelocatedmgmt.bs.PayForRelocatedVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.payforpatientrelocatedmgmt.bs.PayForRelocatedVerifyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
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
/*    */ public class PayForRelocatedVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryKc94(PayForEspeialServantDTO pfesdto) {
/* 30 */     PayForRelocatedVerifyBS pfrvbs = new PayForRelocatedVerifyBS();
/* 31 */     return pfrvbs.getKc94(pfesdto);
/*    */   }
/*    */   
/*    */   public void doAudit(PayForRelocatedVerifyDTO pfrvdto) throws AppException {
/* 35 */     PayForRelocatedVerifyBS pfrvbs = new PayForRelocatedVerifyBS();
/* 36 */     JSONArray jList = JSONArray.fromObject(pfrvdto.getGrid1Data());
/* 37 */     for (int i = 0; i < jList.size(); i++) {
/* 38 */       JSONObject jObj = jList.getJSONObject(i);
/* 39 */       boolean checked = jObj.getBoolean("check");
/* 40 */       if (checked) {
/* 41 */         Long aaz308 = Long.valueOf(jObj.getLong("aaz308"));
/*    */         
/* 43 */         if (pfrvdto.getFlag().equals("1")) {
/* 44 */           pfrvbs.doSave(aaz308);
/*    */         } else {
/*    */           
/* 47 */           pfrvbs.unSave(aaz308);
/*    */         } 
/*    */       } 
/*    */     } 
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 63 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     
/*    */     try {
/* 81 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 82 */     } catch (Exception e) {
/* 83 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\payforrelocatedverify\PayForRelocatedVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
