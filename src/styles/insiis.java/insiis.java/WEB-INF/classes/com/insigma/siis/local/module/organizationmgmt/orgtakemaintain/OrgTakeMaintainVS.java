/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.orgtakemaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTakeMaintainBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTakeMaintainDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrgTakeMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public OrgTakeMaintainDTO getTakeInfo(Long aaz001) throws AppException {
/* 19 */     OrgTakeMaintainBS bs = new OrgTakeMaintainBS();
/* 20 */     return bs.getTakeInfo(aaz001);
/*    */   }
/*    */   
/*    */   public void save(OrgTakeMaintainDTO dto) throws AppException {
/* 24 */     OrgTakeMaintainBS bs = new OrgTakeMaintainBS();
/* 25 */     bs.setDto(dto);
/* 26 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orgtakemaintain\OrgTakeMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
