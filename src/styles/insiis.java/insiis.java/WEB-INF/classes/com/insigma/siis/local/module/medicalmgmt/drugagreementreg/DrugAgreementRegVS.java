/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugagreementreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.DrugAgreementRegBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugagreementreg.DrugAgreementRegDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DrugAgreementRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public List<DrugAgreementRegDTO> checkDrug(Long aaz107) throws AppException {
/* 20 */     DrugAgreementRegBS bs = new DrugAgreementRegBS();
/* 21 */     return bs.checkDrug(aaz107);
/*    */   }
/*    */   public void save(DrugAgreementRegDTO dto) throws AppException {
/* 24 */     DrugAgreementRegBS bs = new DrugAgreementRegBS();
/*    */     try {
/* 26 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/* 27 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC80");
/* 28 */     } catch (Exception e) {
/* 29 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 31 */     bs.save(dto);
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {
/* 35 */     BusinessLogBS.eventAudit(this.aaz002, (IEventAudit)new Object(this));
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
/*    */     try {
/* 55 */       BusinessLogBS.auditBusLog(this.aaz002, "1", "2");
/* 56 */     } catch (Exception e) {
/* 57 */       throw new AppException("瀹℃牳鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugagreementreg\DrugAgreementRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
