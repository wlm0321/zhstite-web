/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.orginsurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.OrgInfoPublicBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.OrgInsureRegDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.orginsurereg.OrgInsureRegFormDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrgInsureRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void eab001Verify(String eab001) throws AppException {
/* 21 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 22 */     orgInfoPublicBS.eab001Verify(eab001);
/*    */   }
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
/*    */   public void save(OrgInsureRegFormDTO orgInsureRegFormDTO) throws AppException {
/* 38 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30007", "2");
/*    */     
/* 40 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AB01");
/*    */     
/* 42 */     OrgInsureRegDTO orgInsureRegDTO = new OrgInsureRegDTO();
/* 43 */     BeanUtil.propertyCopy(orgInsureRegFormDTO, orgInsureRegDTO);
/* 44 */     orgInsureRegDTO.setAaz002(aaz002);
/* 45 */     orgInsureRegDTO.setAaz308(aaz308);
/*    */     
/* 47 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 48 */     orgInfoPublicBS.setOrgInsureRegDTO(orgInsureRegDTO);
/*    */     
/* 50 */     orgInfoPublicBS.save();
/*    */     
/* 52 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\orginsurereg\OrgInsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
