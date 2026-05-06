/*    */ package WEB.com.insigma.siis.local.module.transfer.temporaryContactLetter;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryContactLetterBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryContactLetterDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC93;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC93;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.temporaryContactLetter.TemporaryContactLetterFrom;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class TemporaryContactLetterVS extends VSSupport {
/*    */   public TemporaryContactLetterDTO seleInfo(String aae135) throws AppException {
/* 21 */     return (new TemporaryContactLetterBS()).seleInfo(aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String save(TemporaryContactLetterFrom form) throws AppException {
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14926", "2");
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 30 */     form.setAaz002(aaz002);
/* 31 */     form.setAaz308(aaz308);
/* 32 */     AuditManager.addAudit(aaz002);
/* 33 */     return (new TemporaryContactLetterBS()).save(form);
/*    */   }
/*    */   public String jiaoyi(IC93 ic93) throws AppException {
/* 36 */     String baowen = "upFile;,110;#T04011;#" + DateFactory.getXuLieName("T04011") + ";#[HEAD]\n";
/* 37 */     HeadEntity he = new HeadEntity();
/* 38 */     he.setBaowenbanhao("01");
/* 39 */     he.setJilushu(1);
/* 40 */     he.setJiluzongshu(1);
/* 41 */     he.setGongneng("T04011");
/* 42 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 43 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC93]\n";
/* 44 */     PingBaoWenTi<IC93> ping = new PingBaoWenTi();
/* 45 */     baowen = String.valueOf(baowen) + ping.ping(ic93, "|") + "\n" + "[SITRBEND]";
/* 46 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 47 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 48 */     SBPZ_IC93 ic93f = new SBPZ_IC93();
/* 49 */     CopyIgnoreProperty.copy(ic93, ic93f);
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     sess.save(ic93);
/* 52 */     sess.save(ic93f);
/* 53 */     return tip;
/*    */   }
/*    */   public Object check(String str) {
/* 56 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     (new TemporaryContactLetterBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\temporaryContactLetter\TemporaryContactLetterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
