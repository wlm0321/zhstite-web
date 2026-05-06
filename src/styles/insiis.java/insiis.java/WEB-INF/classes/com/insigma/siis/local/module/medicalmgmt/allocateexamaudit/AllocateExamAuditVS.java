/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocateexamaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.PhyExamApplyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.PhyExamApplyDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class AllocateExamAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryTreatment(PhyExamApplyDTO peadto) throws AppException {
/* 15 */     return (new PhyExamApplyBS()).queryTreatment(peadto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void doAudit(PhyExamApplyDTO peadto) {
/* 22 */     PhyExamApplyBS peabs = new PhyExamApplyBS();
/* 23 */     JSONArray jList = JSONArray.fromObject(peadto.getGrid1Data());
/* 24 */     String flag = peadto.getFlag();
/* 25 */     for (int i = 0; i < jList.size(); i++) {
/* 26 */       JSONObject jObj = jList.getJSONObject(i);
/* 27 */       Long ekz033 = Long.valueOf(jObj.getLong("ekz033"));
/* 28 */       if (flag.equals("1")) {
/* 29 */         peabs.audit(ekz033);
/*    */       } else {
/* 31 */         peabs.unAudit(ekz033);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocateexamaudit\AllocateExamAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
