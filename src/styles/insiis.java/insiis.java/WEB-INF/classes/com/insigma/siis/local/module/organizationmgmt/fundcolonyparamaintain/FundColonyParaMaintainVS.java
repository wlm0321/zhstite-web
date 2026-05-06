/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.fundcolonyparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FundColonyParaMaintainBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FundColonyParaMaintainDTO;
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
/*    */ public class FundColonyParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FundColonyParaMaintainDTO> query() throws AppException {
/* 21 */     return (new FundColonyParaMaintainBS()).query();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundColonyParaMaintainDTO dto) throws AppException {
/* 29 */     (new FundColonyParaMaintainBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\fundcolonyparamaintain\FundColonyParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
