/*    */ package WEB.com.insigma.siis.local.module.transfer.revoke;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.RevokeBS;
/*    */ import com.insigma.siis.local.business.transfer.entity.AE86;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE86;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.revoke.RevokeUPForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class RevokeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String save(RevokeUPForm form) throws AppException {
/* 23 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "2");
/* 24 */     Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/* 25 */     form.setAaz308(aaz308);
/* 26 */     form.setAaz002(aaz002);
/*    */ 
/*    */ 
/*    */     
/* 30 */     (new RevokeBS()).save(form);
/* 31 */     AuditManager.addAudit(aaz002);
/* 32 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String jiaoyi(AE86 ae86, String str) throws AppException {
/* 38 */     ae86.setAaz341((String)DateFactory.getAaz341());
/* 39 */     String baowen = "upFile;,110;#" + str + ";#" + DateFactory.getXuLieName(str) + ";#[HEAD]\n";
/* 40 */     HeadEntity he = new HeadEntity();
/* 41 */     he.setBaowenbanhao("01");
/* 42 */     he.setJilushu(1);
/* 43 */     he.setJiluzongshu(1);
/* 44 */     he.setGongneng(str);
/* 45 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 46 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE86]\n";
/* 47 */     PingBaoWenTi<AE86> ping = new PingBaoWenTi();
/* 48 */     baowen = String.valueOf(baowen) + ping.ping(ae86, "|") + "\n" + "[SITRBEND]";
/* 49 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 50 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 51 */     SBPZ_AE86 ae86f = new SBPZ_AE86();
/* 52 */     CopyIgnoreProperty.copy(ae86, ae86f);
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     sess.save(ae86);
/* 55 */     sess.save(ae86f);
/* 56 */     return tip;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     (new RevokeBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\revoke\RevokeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
