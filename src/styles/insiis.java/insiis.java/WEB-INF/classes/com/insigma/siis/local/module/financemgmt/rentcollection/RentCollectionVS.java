/*    */ package WEB.com.insigma.siis.local.module.financemgmt.rentcollection;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad42DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.RentCollectionBS;
/*    */ import com.insigma.siis.local.business.finance.bs.RentCollectionDTO;
/*    */ import java.util.List;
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
/*    */ public class RentCollectionVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad42DTO> queryAd42(String eac064) throws AppException {
/* 26 */     return (new RentCollectionBS()).queryAd42(eac064);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad42DTO> selectAd42(String aaz308) throws AppException {
/* 35 */     return (new RentCollectionBS()).selectAd42(aaz308);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad42DTO> doCount(Long eac064) throws AppException {
/* 44 */     return (new RentCollectionBS()).doCount(eac064);
/*    */   }
/*    */   
/*    */   public void save(RentCollectionDTO dto) throws AppException {
/* 48 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10056", "2");
/*    */     
/* 50 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD42");
/* 51 */     if (dto.getAaz308() == null) {
/* 52 */       dto.setAaz308(aaz308);
/* 53 */       dto.setBiaoji("1");
/*    */     } else {
/* 55 */       dto.setBiaoji("0");
/* 56 */       dto.setAaz308s(aaz308);
/*    */     } 
/* 58 */     RentCollectionBS bs = new RentCollectionBS();
/* 59 */     bs.setRdto(dto);
/* 60 */     bs.save(dto);
/* 61 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 64 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 75 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\rentcollection\RentCollectionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
