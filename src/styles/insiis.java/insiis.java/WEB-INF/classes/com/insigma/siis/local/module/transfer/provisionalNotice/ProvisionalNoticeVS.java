/*    */ package WEB.com.insigma.siis.local.module.transfer.provisionalNotice;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.ProvisinalNoticeBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.ProvisionalNoticeDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC92;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC92;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.provisionalNotice.ProvisionalNoticeForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class ProvisionalNoticeVS extends VSSupport {
/*    */   public String save(ProvisionalNoticeForm form) throws AppException {
/* 20 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14923", "2");
/* 21 */     form.setAaz002(aaz002);
/* 22 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 23 */     form.setAaz308(aaz308);
/* 24 */     (new ProvisinalNoticeBS()).save(form);
/* 25 */     AuditManager.addAudit(aaz002);
/* 26 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String jiaoyi(IC92 ic92) throws AppException {
/* 33 */     String baowen = "upFile;,110;#T02011;#" + DateFactory.getXuLieName("T02011") + ";#[HEAD]\n";
/* 34 */     HeadEntity he = new HeadEntity();
/* 35 */     he.setBaowenbanhao("01");
/* 36 */     he.setJilushu(1);
/* 37 */     he.setJiluzongshu(1);
/* 38 */     he.setGongneng("T02011");
/* 39 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 40 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC92]\n";
/* 41 */     PingBaoWenTi<IC92> ping = new PingBaoWenTi();
/* 42 */     baowen = String.valueOf(baowen) + ping.ping(ic92, "|") + "\n" + "[SITRBEND]";
/* 43 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 44 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 45 */     SBPZ_IC92 ic92f = new SBPZ_IC92();
/* 46 */     CopyIgnoreProperty.copy(ic92, ic92f);
/* 47 */     HBSession sess = HBUtil.getHBSession();
/* 48 */     sess.save(ic92);
/* 49 */     sess.save(ic92f);
/* 50 */     return tip;
/*    */   }
/*    */   public Object check(String aae135) {
/* 53 */     return null;
/*    */   }
/*    */   public ProvisionalNoticeDTO seleInfo(String aae135) throws AppException {
/* 56 */     return (new ProvisinalNoticeBS()).seleInfo(aae135);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     (new ProvisinalNoticeBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\provisionalNotice\ProvisionalNoticeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
