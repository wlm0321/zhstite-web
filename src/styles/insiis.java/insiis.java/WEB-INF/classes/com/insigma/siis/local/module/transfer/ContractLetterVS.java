/*    */ package WEB.com.insigma.siis.local.module.transfer;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.transfer.bs.ContactLetterBS;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC89;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC89;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.MainJiaoyi;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.IC89From;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class ContractLetterVS
/*    */   extends VSSupport {
/*    */   public Ac01 bestinfo(Long aac001) throws AppException {
/* 25 */     return (new ContactLetterBS()).bestinfo(aac001);
/*    */   }
/*    */   public String save(IC89From dto) throws Exception {
/* 28 */     Long aaz002 = BusinessLogBS.initializeBusLog("A78797", "1");
/* 29 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 30 */     IC89 ic89 = new IC89();
/* 31 */     IC01B ic01 = new IC01B();
/* 32 */     dto.setAaz308(aaz308);
/* 33 */     CopyIgnoreProperty.copy(dto, ic89);
/* 34 */     ic89.setAaz341((String)DateFactory.getAaz341());
/* 35 */     ic89.setAae270(DateFactory.getAae270());
/* 36 */     ic89.setAab301("330499");
/* 37 */     ic89.setAaz002(aaz002);
/* 38 */     ic89.setAae100("0");
/* 39 */     ic89.setLxhlx(dto.getLxhlx());
/* 40 */     CopyIgnoreProperty.copy(ic89, ic01);
/*    */     
/* 42 */     ic01.setAaz340("IC89");
/* 43 */     HBSession sess = HBUtil.getHBSession();
/* 44 */     sess.save(ic01);
/* 45 */     AuditManager.addAudit(aaz002);
/* 46 */     return (new ContactLetterBS()).save(ic89);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 49 */     (new ContactLetterBS()).audit(aaz002);
/* 50 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */   public String trade(IC89 ic89, String lxhlx) throws Exception {
/* 53 */     SBPZ_IC89 sbpz_ic89 = new SBPZ_IC89();
/* 54 */     CopyIgnoreProperty.copy(ic89, sbpz_ic89);
/* 55 */     HBSession sess = HBUtil.getHBSession();
/* 56 */     String baowen = "upFile;," + sbpz_ic89.getAae140() + ";#" + lxhlx + ";#" + DateFactory.getXuLieName(lxhlx) + ";#[HEAD]\n";
/* 57 */     HeadEntity he = new HeadEntity();
/* 58 */     he.setJilushu(1);
/* 59 */     he.setJiluzongshu(1);
/* 60 */     he.setGongneng(lxhlx);
/* 61 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 62 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC89]\n";
/* 63 */     PingBaoWenTi<SBPZ_IC89> pingBoy = new PingBaoWenTi();
/* 64 */     baowen = String.valueOf(baowen) + pingBoy.ping(sbpz_ic89, "|") + "\n[SITRBEND]";
/* 65 */     MainJiaoyi mjy = new MainJiaoyi();
/*    */ 
/*    */     
/* 68 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 69 */     if (!tip.equals("璋冪敤鎴愬姛\n")) throw new AppException(tip); 
/* 70 */     sess.save(ic89);
/* 71 */     sess.save(sbpz_ic89);
/* 72 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\ContractLetterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
