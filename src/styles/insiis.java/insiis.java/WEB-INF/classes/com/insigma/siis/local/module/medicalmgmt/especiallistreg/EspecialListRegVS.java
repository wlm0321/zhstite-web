/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.especiallistreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialListRegBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialListRegDTO;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EspecialListRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public void doSave(EspecialListRegDTO elrdto) throws AppException {
/* 27 */     Long aaz3081 = elrdto.getAaz308();
/* 28 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 29 */     logDto.setAaa121("K10014");
/*    */     try {
/* 31 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/* 32 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 33 */     } catch (Exception e) {
/* 34 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 36 */     EspecialListRegBS eBS = new EspecialListRegBS();
/* 37 */     elrdto.setAaz002(this.aaz002);
/* 38 */     elrdto.setAaz308(this.aaz308);
/* 39 */     eBS.saveInfo(elrdto);
/* 40 */     if (aaz3081 == null) {
/* 41 */       AuditManager.addAudit(this.aaz002);
/*    */     }
/*    */   }
/*    */   
/*    */   public EgDTO checkMsg(EspecialListRegDTO elrdto) throws AppException, SQLException {
/* 46 */     EspecialListRegBS elrbs = new EspecialListRegBS();
/* 47 */     return elrbs.isTheBody(elrdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especiallistreg\EspecialListRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
