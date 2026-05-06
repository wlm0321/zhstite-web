/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.mailaddressadmin;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MailAddressAdminBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MailAddressAdminDTO;
/*    */ 
/*    */ public class MailAddressAdminVS
/*    */   extends VSSupport {
/*    */   public void save(MailAddressAdminDTO mcDTO) throws AppException {
/* 12 */     Long aaz002 = null;
/*    */     
/* 14 */     aaz002 = BusinessLogBS.initializeBusLog("K10009", "2");
/*    */     
/* 16 */     mcDTO.setAaz002(aaz002);
/* 17 */     MailAddressAdminBS bs = new MailAddressAdminBS();
/* 18 */     if (mcDTO.getFlag().equals("1")) {
/* 19 */       if (bs.repeatUpeat(mcDTO)) {
/* 20 */         bs.save(mcDTO);
/*    */       } else {
/* 22 */         throw new AppException("榛樿璐︽埛宸插瓨鍦?);
/*    */       }
/*    */     
/*    */     }
/* 26 */     else if (mcDTO.getFlag().equals("2")) {
/* 27 */       bs.delKc54(Long.valueOf(mcDTO.getEke100().longValue()));
/*    */     }
/* 29 */     else if (mcDTO.getFlag().equals("3")) {
/* 30 */       if (bs.repeatUpeat(mcDTO)) {
/* 31 */         bs.onUpdate(mcDTO);
/*    */       } else {
/* 33 */         throw new AppException("榛樿璐︽埛宸插瓨鍦?);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\mailaddressadmin\MailAddressAdminVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
