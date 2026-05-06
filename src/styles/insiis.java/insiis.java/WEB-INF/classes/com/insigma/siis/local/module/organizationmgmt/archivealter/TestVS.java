/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.archivealter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*    */ import com.insigma.siis.local.common.Tax.TaxParam;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TestVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String getAab030(String aab001) throws AppException {
/* 18 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 19 */     String aab030 = bs.getOrgInfo(aab001).getAab030();
/* 20 */     return aab030;
/*    */   }
/*    */   public String save(FindOrgInfoRtnDTO dto) throws AppException {
/* 23 */     Long aaz001 = dto.getAaz001();
/* 24 */     String aab030 = dto.getAab030();
/* 25 */     return test(aaz001, aab030);
/*    */   }
/*    */ 
/*    */   
/*    */   public String test(Long aaz001, String aab030) throws AppException {
/* 30 */     return (new TaxParam()).getUnitReg(aaz001, "0");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\archivealter\TestVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
