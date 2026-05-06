/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaofuneralsubsidylist;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoFuneralSubsidyListBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icnb;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaofuneralsubsidylist.JubaoFuneralSubsidyListDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ public class JubaoFuneralSubsidyListVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Double findAaa038(String aae031) throws AppException {
/* 19 */     JubaoFuneralSubsidyListBS bs = new JubaoFuneralSubsidyListBS();
/* 20 */     return bs.findAaa038(aae031);
/*    */   }
/*    */   
/*    */   public boolean findAac001(Long aac001) throws AppException {
/* 24 */     JubaoFuneralSubsidyListBS bs = new JubaoFuneralSubsidyListBS();
/* 25 */     List<Icnb> icnbLst = bs.findAac001BS(aac001);
/* 26 */     if (icnbLst != null && !icnbLst.isEmpty()) {
/* 27 */       return false;
/*    */     }
/* 29 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(JubaoFuneralSubsidyListDTO DTO) throws AppException {
/* 40 */     JubaoFuneralSubsidyListBS bsSave = new JubaoFuneralSubsidyListBS();
/* 41 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20100", "2");
/* 42 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICNB");
/* 43 */     DTO.setAaz308(aaz308);
/* 44 */     DTO.setAaz002(aaz002);
/* 45 */     DTO.setAae002(Long.valueOf((new SysCal()).getPyym().longValue()));
/* 46 */     bsSave.save(DTO);
/* 47 */     AuditManager.addAudit(aaz002);
/* 48 */     PrintManager.addBillPrint("JX02010146", "", "sno " + aaz002, true, 1);
/* 49 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 53 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 65 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaofuneralsubsidylist\JubaoFuneralSubsidyListVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
