/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personnotinsured;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonNotInsuredVS
/*    */   extends VSSupport
/*    */ {
/*    */   public boolean opinionOrganization(Long aaz001) throws AppException {
/* 20 */     return (new HZYLnewpeopleBS()).opinionOrganization(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PersonHZYLDTO getAcn2ByAcc001(Long aac001) throws AppException {
/* 31 */     return (new HZYLnewpeopleBS()).getAcn2ByAcc001(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(PersonNotInsuredDTO dto) throws AppException {
/* 36 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 37 */     Long aaz002 = null;
/*    */     try {
/* 39 */       aaz002 = BusinessLogBS.initializeBusLog("N20003", "1");
/* 40 */     } catch (Exception e) {
/* 41 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 43 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 44 */     bs.save2(dto, aaz002);
/* 45 */     AuditManager.addAudit(aaz002);
/* 46 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personnotinsured\PersonNotInsuredVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
