/*    */ package WEB.com.insigma.siis.local.module.fundcollection.dataofarrearageunitcl;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DataOfArrearageUnitCLBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.DataOfArrearageUnitDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DataOfArrearageUnitCLVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DataOfArrearageUnitDTO> getOrgPerson(String aaz001, String aae100) throws AppException {
/* 19 */     return (new DataOfArrearageUnitCLBS()).getOrgPerson(aaz001, aae100);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DataOfArrearageUnitDTO dto) throws AppException {
/* 26 */     Long aaz002 = null;
/*    */     try {
/* 28 */       aaz002 = BusinessLogBS.initializeBusLog("A10127", "1");
/* 29 */     } catch (Exception e) {
/* 30 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 32 */     dto.setAaz002(aaz002);
/* 33 */     DataOfArrearageUnitCLBS bs = new DataOfArrearageUnitCLBS();
/* 34 */     bs.save(dto);
/* 35 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/*    */     try {
/* 43 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 44 */     } catch (Exception e) {
/* 45 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\dataofarrearageunitcl\DataOfArrearageUnitCLVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
