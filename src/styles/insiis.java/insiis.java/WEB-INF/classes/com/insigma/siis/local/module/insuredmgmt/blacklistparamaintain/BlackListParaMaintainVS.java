/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.blacklistparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BlackListParaMaintainBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BlackListParaMaintainDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlackListParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BlackListParaMaintainDTO> getBlackListInfo() throws AppException {
/* 20 */     BlackListParaMaintainBS bs = new BlackListParaMaintainBS();
/* 21 */     return bs.getBlackListInfo();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BlackListParaMaintainDTO blDto) throws AppException {
/* 27 */     BlackListParaMaintainBS bs = new BlackListParaMaintainBS();
/* 28 */     bs.save(blDto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\blacklistparamaintain\BlackListParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
