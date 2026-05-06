/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.zbturnsjb;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.oldage.zbturnsjb.ZbTurnsJbBS;
/*    */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*    */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*    */ import com.insigma.siis.local.module.oldagemgmt.zbturnsjb.ZbTurnsJbDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ZbTurnsJbVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ZbTurnsJbDTO getAc70Bass(Long aac001) throws AppException {
/* 21 */     return (new ZbTurnsJbBS()).getAc70Bass(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BankAccountDTO getReciAcc(String aae136) throws AppException {
/* 31 */     return BankAccountPublic.getBankAcc(aae136);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(ZbTurnsJbDTO dto) throws AppException {
/* 40 */     ZbTurnsJbBS bs = new ZbTurnsJbBS();
/*    */     
/* 42 */     ZbTurnsJbDTO saveDto = bs.save(dto);
/* 43 */     PrintManager.addBillPrint("JX01010029", "", "aaz308 " + dto.getAaz308(), true, 1);
/* 44 */     PrintManager.addBillPrint("JX01010030", "", "aaz308 " + dto.getAaz308(), true, 2);
/* 45 */     PrintManager.addBillPrint("JX01010031", "", "aaz308 " + dto.getAaz308(), true, 3);
/* 46 */     PrintManager.addBillPrint("JX01010032", "", "aaz308 " + dto.getAaz308(), true, 4);
/* 47 */     PrintManager.addBillPrint("JX01010033", "", "aaz308 " + dto.getAaz308(), true, 5);
/* 48 */     PrintManager.addBillPrint("JX01010034", "", "aaz308 " + dto.getAaz308(), true, 6);
/* 49 */     PrintManager.addBillPrint("JX01010035", "", "aaz308 " + dto.getAaz308(), true, 6);
/* 50 */     AuditManager.addAudit(saveDto.getAaz002());
/* 51 */     return saveDto.getAaz308();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 58 */     ZbTurnsJbBS bs = new ZbTurnsJbBS();
/* 59 */     bs.audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\zbturnsjb\ZbTurnsJbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
