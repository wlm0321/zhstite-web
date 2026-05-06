/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.orginsrelationmaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsRelationDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsRelationMaintainBS;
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
/*    */ 
/*    */ 
/*    */ public class OrgInsRelationMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<OrgInsRelationDTO> getOrgInsRelation(String aab019) throws AppException {
/* 24 */     OrgInsRelationMaintainBS bs = new OrgInsRelationMaintainBS();
/* 25 */     return bs.getOrgInsRelation(aab019);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OrgInsRelationDTO orginsrelDTO) throws AppException {
/* 33 */     OrgInsRelationMaintainBS bs = new OrgInsRelationMaintainBS();
/* 34 */     bs.save(orginsrelDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orginsrelationmaintain\OrgInsRelationMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
