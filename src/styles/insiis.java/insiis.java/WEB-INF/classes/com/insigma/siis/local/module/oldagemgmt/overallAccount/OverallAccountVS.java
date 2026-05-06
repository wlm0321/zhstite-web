/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.overallAccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.Ica4BSDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.OverallAccountBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.OverallAccountBSDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ica5;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OverallAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public List<Ica5> findById(Long aac001) throws AppException {
/* 27 */     return (new OverallAccountBS()).findById(aac001);
/*    */   }
/*    */   
/*    */   public void save(OverallAccountBSDTO dto) throws AppException {
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     OverallAccountBS bs = new OverallAccountBS();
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 64 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 65 */     logDto.setAaa121("I20008");
/*    */     try {
/* 67 */       this.aaz002 = BusinessLogBS.initializeBusLog("A10101", "1");
/* 68 */     } catch (Exception e) {
/* 69 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */     
/* 72 */     Ica4BSDTO ica4dto = new Ica4BSDTO();
/* 73 */     ica4dto.setAaz002(this.aaz002);
/* 74 */     bs.save(dto, ica4dto);
/* 75 */     AuditManager.addAudit(this.aaz002);
/*    */     
/* 77 */     Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 78 */     if (!sysfun.getAuflag().equals("1") && dto.getAuflag().equals("1")) {
/* 79 */       AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
/*    */     }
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 93 */     OverallAccountBS bs = new OverallAccountBS();
/* 94 */     bs.audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\overallAccount\OverallAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
