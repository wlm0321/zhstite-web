/*    */ package WEB.com.insigma.siis.local.module.transfer.receipt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.ReceiptBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.ReceiptDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.AE85;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE85;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.receipt.ReceiptFrom;
/*    */ 
/*    */ public class ReceiptVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ReceiptDTO seleReceipt(String aac001) throws AppException {
/* 23 */     return (new ReceiptBS()).seleRecei(aac001);
/*    */   }
/*    */   public String save(ReceiptFrom from) throws AppException {
/* 26 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14924", "2");
/* 27 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 28 */     from.setAaz002(aaz002);
/* 29 */     from.setAaz308(aaz308);
/* 30 */     (new ReceiptBS()).save(from);
/* 31 */     AuditManager.addAudit(aaz002);
/* 32 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String jiaoyi(AE85 ae85, String lxhlx) throws AppException {
/* 40 */     String baowen = "upFile;," + ae85.getAae140() + ";#" + lxhlx + ";#" + DateFactory.getXuLieName(lxhlx) + ";#[HEAD]\n";
/* 41 */     HeadEntity he = new HeadEntity();
/* 42 */     he.setBaowenbanhao("01");
/* 43 */     he.setJilushu(1);
/* 44 */     he.setJiluzongshu(1);
/* 45 */     he.setGongneng(lxhlx);
/* 46 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 47 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE85]\n";
/* 48 */     PingBaoWenTi<AE85> ping = new PingBaoWenTi();
/* 49 */     baowen = String.valueOf(baowen) + ping.ping(ae85, "|") + "\n" + "[SITRBEND]";
/* 50 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 51 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 52 */     SBPZ_AE85 ae85f = new SBPZ_AE85();
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     sess.save(ae85);
/* 55 */     sess.save(ae85f);
/* 56 */     return tip;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     (new ReceiptBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\receipt\ReceiptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
