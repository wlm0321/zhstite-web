/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.cardlost;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*    */ public class CardLostVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/* 28 */     PersonPublicBS bs = new PersonPublicBS();
/* 29 */     return bs.getPersonInfo(eac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CardInfoDTO getCardInfo(Long aac001) throws AppException {
/* 36 */     CardInfoBS bs = new CardInfoBS();
/* 37 */     return bs.getCardInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardInfoDTO dto) throws AppException {
/* 44 */     Long aaz002 = null;
/*    */     try {
/* 46 */       aaz002 = BusinessLogBS.initializeBusLog("A20048", "1");
/*    */     }
/* 48 */     catch (Exception e) {
/* 49 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 51 */     CardInfoBS bs = new CardInfoBS();
/* 52 */     int num = bs.countCardList(dto.getAac001());
/* 53 */     if (num <= 0) {
/* 54 */       throw new AppException("璇ュ崱鏃犳硶鎸傚け");
/*    */     }
/* 56 */     CardInfoEventBS eventBs = new CardInfoEventBS();
/* 57 */     dto.setAaz002(aaz002);
/* 58 */     eventBs.setCardInfoDTO(dto);
/* 59 */     eventBs.save();
/* 60 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 70 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */     try {
/* 95 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */     }
/* 97 */     catch (Exception e) {
/* 98 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\cardlost\CardLostVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
