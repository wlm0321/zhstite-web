/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.cardterminate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.TerminateCardEventBS;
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
/*    */ public class CardTerminateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/* 28 */     PersonPublicBS bs = new PersonPublicBS();
/* 29 */     return bs.getPersonInfo(eac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public CardInfoDTO getCardInfo(Long aac001) throws AppException {
/* 35 */     CardInfoBS bs = new CardInfoBS();
/* 36 */     return bs.getCardInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardInfoDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 44 */       aaz002 = BusinessLogBS.initializeBusLog("A20010", "1");
/*    */     }
/* 46 */     catch (Exception e) {
/* 47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 49 */     CardInfoBS bs = new CardInfoBS();
/* 50 */     int num = bs.countCardList(dto.getAac001());
/* 51 */     if (num <= 0) {
/* 52 */       throw new AppException("璇ュ崱鏃犳硶娉ㄩ攢");
/*    */     }
/* 54 */     TerminateCardEventBS eventBs = new TerminateCardEventBS();
/* 55 */     dto.setAaz002(aaz002);
/* 56 */     eventBs.setCardInfoDTO(dto);
/* 57 */     eventBs.save();
/* 58 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 68 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 93 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */     }
/* 95 */     catch (Exception e) {
/* 96 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\cardterminate\CardTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
