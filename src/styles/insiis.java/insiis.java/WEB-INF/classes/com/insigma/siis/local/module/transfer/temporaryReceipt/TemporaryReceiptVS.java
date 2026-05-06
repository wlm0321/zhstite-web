/*    */ package WEB.com.insigma.siis.local.module.transfer.temporaryReceipt;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryReceiptDTO;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryReciptBS;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC94;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC94;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.temporaryReceipt.TemporaryReceiptForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class TemporaryReceiptVS extends VSSupport {
/*    */   public TemporaryReceiptDTO seleInfo(String aac001, String aac002) throws AppException {
/* 21 */     return (new TemporaryReciptBS()).seleInfo(aac001, aac002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String save(TemporaryReceiptForm form) throws AppException {
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14927", "2");
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 30 */     form.setAaz002(aaz002);
/* 31 */     form.setAaz308(aaz308);
/* 32 */     (new TemporaryReciptBS()).save(form);
/* 33 */     AuditManager.addAudit(aaz002);
/* 34 */     return null;
/*    */   }
/*    */   public String jiaoyi(IC94 ic94) throws AppException {
/* 37 */     String baowen = "upFile;,110;#T04021;#" + DateFactory.getXuLieName("T04021") + ";#[HEAD]\n";
/* 38 */     HeadEntity he = new HeadEntity();
/* 39 */     he.setBaowenbanhao("01");
/* 40 */     he.setJilushu(1);
/* 41 */     he.setJiluzongshu(1);
/* 42 */     he.setGongneng("T04021");
/* 43 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 44 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC94]\n";
/* 45 */     PingBaoWenTi<IC94> ping = new PingBaoWenTi();
/* 46 */     baowen = String.valueOf(baowen) + ping.ping(ic94, "|") + "\n" + "[SITRBEND]";
/* 47 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 48 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 49 */     SBPZ_IC94 ic94f = new SBPZ_IC94();
/* 50 */     CopyIgnoreProperty.copy(ic94, ic94f);
/* 51 */     HBSession sess = HBUtil.getHBSession();
/* 52 */     sess.save(ic94);
/* 53 */     sess.save(ic94f);
/* 54 */     return tip;
/*    */   }
/*    */   public Object check(String str) {
/* 57 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     (new TemporaryReciptBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\temporaryReceipt\TemporaryReceiptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
