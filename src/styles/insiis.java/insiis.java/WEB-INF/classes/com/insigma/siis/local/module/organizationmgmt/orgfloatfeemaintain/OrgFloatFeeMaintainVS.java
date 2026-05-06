/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.orgfloatfeemaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFloatFeeMaintainBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFloatFeeMaintainDTO;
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
/*    */ public class OrgFloatFeeMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<OrgFloatFeeMaintainDTO> getOrgFloatFeeInfo() throws AppException {
/* 22 */     OrgFloatFeeMaintainBS bs = new OrgFloatFeeMaintainBS();
/* 23 */     return bs.getOrgFloatFeeInfo();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OrgFloatFeeMaintainDTO feeDto) throws AppException {
/* 31 */     OrgFloatFeeMaintainBS bs = new OrgFloatFeeMaintainBS();
/* 32 */     bs.save(feeDto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public OrgFloatFeeMaintainDTO load(Long aaz001) throws AppException {
/* 39 */     OrgFloatFeeMaintainBS bs = new OrgFloatFeeMaintainBS();
/* 40 */     return bs.load(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<OrgFloatFeeMaintainDTO> getFloatFeeByAaz001(Long aaz001) throws AppException {
/* 47 */     OrgFloatFeeMaintainBS bs = new OrgFloatFeeMaintainBS();
/* 48 */     return bs.getOrgFeeInfoByAaz001(aaz001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orgfloatfeemaintain\OrgFloatFeeMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
