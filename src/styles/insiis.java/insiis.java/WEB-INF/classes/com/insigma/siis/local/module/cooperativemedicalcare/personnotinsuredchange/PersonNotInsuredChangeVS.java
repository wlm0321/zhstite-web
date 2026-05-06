/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personnotinsuredchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredChangeBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredChangeDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonNotInsuredChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/* 21 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean OpinionNotInsuredPerson(Long aac001) throws AppException {
/* 29 */     return (new PersonNotInsuredChangeBS()).OpinionNotInsuredPerson(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(PersonNotInsuredChangeDTO dto) throws AppException {
/* 34 */     Long aaz002 = null;
/*    */     try {
/* 36 */       aaz002 = BusinessLogBS.initializeBusLog("N20018", "1");
/* 37 */     } catch (Exception e) {
/* 38 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 40 */     dto.setAaz002(aaz002);
/* 41 */     PersonNotInsuredChangeBS bs = new PersonNotInsuredChangeBS();
/* 42 */     bs.save(dto);
/*    */     
/* 44 */     AuditManager.addAudit(aaz002);
/* 45 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personnotinsuredchange\PersonNotInsuredChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
