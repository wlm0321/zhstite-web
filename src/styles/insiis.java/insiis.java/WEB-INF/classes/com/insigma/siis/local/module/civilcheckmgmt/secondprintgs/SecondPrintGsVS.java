/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.secondprintgs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.secondprintgs.SecondPrintGsDTO;
/*    */ 
/*    */ public class SecondPrintGsVS extends VSSupport {
/*    */   public void save(SecondPrintGsDTO dto) throws AppException {
/* 11 */     Long aaz002 = BusinessLogBS.initializeBusLog("H10008", "2");
/*    */     
/* 13 */     PrintManager.addBillPrint("JX04010112", " ", "hkc001 " + dto.getHkc001() + " aac003 " + dto.getAac003(), true, 1);
/* 14 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\secondprintgs\SecondPrintGsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
