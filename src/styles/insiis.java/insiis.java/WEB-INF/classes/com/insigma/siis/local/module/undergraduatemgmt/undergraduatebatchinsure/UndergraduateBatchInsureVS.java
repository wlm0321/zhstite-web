/*    */ package WEB.com.insigma.siis.local.module.undergraduatemgmt.undergraduatebatchinsure;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateBatchInsureDTO;
/*    */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateBatchInsureEventBS;
/*    */ 
/*    */ 
/*    */ public class UndergraduateBatchInsureVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(UndergraduateBatchInsureDTO dto) throws AppException {
/* 15 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20110", "1");
/* 16 */     UndergraduateBatchInsureEventBS bs = new UndergraduateBatchInsureEventBS();
/* 17 */     dto.setAaz002(aaz002);
/* 18 */     bs.setDto(dto);
/* 19 */     bs.save();
/* 20 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 27 */     UndergraduateBatchInsureEventBS bs = new UndergraduateBatchInsureEventBS();
/* 28 */     bs.setAaz002(aaz002);
/* 29 */     bs.audit();
/* 30 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\undergraduatemgm\\undergraduatebatchinsure\UndergraduateBatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
