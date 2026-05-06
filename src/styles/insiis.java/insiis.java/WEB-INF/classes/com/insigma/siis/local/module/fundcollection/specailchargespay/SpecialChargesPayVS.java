/*    */ package WEB.com.insigma.siis.local.module.fundcollection.specailchargespay;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.fundcollection.specailchargespay.SpecialChargesPayDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpecialChargesPayVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(SpecialChargesPayDTO dto) throws AppException {
/* 39 */     Long aaz002 = null;
/*    */     try {
/* 41 */       if (dto.getEad130().equals("0")) {
/* 42 */         aaz002 = BusinessLogBS.initializeBusLog("A20022", "1");
/*    */       } else {
/*    */         
/* 45 */         aaz002 = BusinessLogBS.initializeBusLog("A20129", "1");
/*    */       } 
/* 47 */     } catch (Exception e) {
/* 48 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 50 */     dto.setAaz002(aaz002);
/* 51 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 52 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "");
/* 53 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 57 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/* 70 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 71 */     } catch (Exception e) {
/* 72 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specailchargespay\SpecialChargesPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
