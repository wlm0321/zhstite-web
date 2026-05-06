/*    */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.transfer.bs.ProvisionalNoticeDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC92;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC92entity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC92;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.provisionalNotice.ProvisionalNoticeForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ProvisinalNoticeBS
/*    */ {
/*    */   public ProvisionalNoticeDTO seleInfo(String aae135) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 25 */     ProvisionalNoticeDTO pn = new ProvisionalNoticeDTO();
/* 26 */     if (li_ac01.size() > 0) {
/* 27 */       List<Ac20> li_ac20ac25 = sess.createQuery("from Ac20 where aac001=" + ((Ac01)li_ac01.get(0)).getAac001() + "and aae140='10' and aac031='1'").list();
/* 28 */       if (li_ac20ac25.size() == 0)
/*    */       {
/* 30 */         pn.setTip("璇ヤ汉娌℃湁浼佷笟鍏昏€?);
/*    */       }
/* 32 */       pn.setAac010(((Ac01)li_ac01.get(0)).getAac010());
/*    */     } 
/* 34 */     pn.setAae270(DateFactory.getAae270());
/* 35 */     return pn;
/*    */   }
/*    */   public String save(ProvisionalNoticeForm form) throws AppException {
/* 38 */     IC92 ic92 = new IC92();
/* 39 */     CopyIgnoreProperty.copy(form, ic92);
/* 40 */     ic92.setAaz341(DateFactory.getAae270());
/* 41 */     ic92.setLxhlx("T02011");
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     sess.save(ic92);
/* 44 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 47 */     HBSession sess = HBUtil.getHBSession();
/* 48 */     List<IC92> li_92 = sess.createQuery("from IC92 where aaz002=" + aaz002).list();
/* 49 */     jiaoyi(li_92.get(0));
/*    */   }
/*    */   public String jiaoyi(IC92 ic92) throws AppException {
/* 52 */     String baowen = "upFile;,110;#T02011;#" + DateFactory.getXuLieName("T02011") + ";#[HEAD]\n";
/* 53 */     IC92entity ic = new IC92entity();
/* 54 */     CopyIgnoreProperty.copy(ic92, ic);
/* 55 */     HeadEntity he = new HeadEntity();
/* 56 */     he.setBaowenbanhao("01");
/* 57 */     he.setJilushu(1);
/* 58 */     he.setJiluzongshu(1);
/* 59 */     he.setGongneng("T02011");
/* 60 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 61 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC92]\n";
/* 62 */     PingBaoWenTi<IC92entity> ping = new PingBaoWenTi();
/* 63 */     baowen = String.valueOf(baowen) + ping.ping(ic, "|") + "\n" + "[SITRBEND]";
/* 64 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 65 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 66 */     SBPZ_IC92 ic92f = new SBPZ_IC92();
/* 67 */     CopyIgnoreProperty.copy(ic92, ic92f);
/* 68 */     HBSession sess = HBUtil.getHBSession();
/* 69 */     sess.save(ic92f);
/* 70 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ProvisinalNoticeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
