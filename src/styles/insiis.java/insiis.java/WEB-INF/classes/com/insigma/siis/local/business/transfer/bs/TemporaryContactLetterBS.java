/*    */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryContactLetterDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC93;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC93entity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC93;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.temporaryContactLetter.TemporaryContactLetterFrom;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TemporaryContactLetterBS {
/*    */   public TemporaryContactLetterDTO seleInfo(String aae135) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 24 */     TemporaryContactLetterDTO tcl = new TemporaryContactLetterDTO();
/* 25 */     if (li_ac01.size() > 0)
/* 26 */     { tcl.setAac010(((Ac01)li_ac01.get(0)).getAac010());
/* 27 */       tcl.setAae270(DateFactory.getAae270()); }
/* 28 */     else { throw new AppException("鏌ユ棤姝や汉"); }
/* 29 */      List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aac001=" + ((Ac01)li_ac01.get(0)).getAac001() + " and aae140='10' and aac031='1'").list();
/* 30 */     if (li_ac20.size() <= 0)
/*    */     {
/* 32 */       tcl.setTip("姝や汉鍙備繚鐘舵€佷笉绗﹀悎杞Щ");
/*    */     }
/* 34 */     return tcl;
/*    */   }
/*    */   public String save(TemporaryContactLetterFrom form) throws AppException {
/* 37 */     IC93 ic93 = new IC93();
/* 38 */     CopyIgnoreProperty.copy(form, ic93);
/* 39 */     ic93.setAaz341((String)DateFactory.getAaz341());
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     ic93.setLxhlx("T04011");
/* 42 */     sess.save(ic93);
/* 43 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 46 */     HBSession sess = HBUtil.getHBSession();
/* 47 */     List<IC93> li_ic93 = sess.createQuery("from IC93 where aaz002=" + aaz002).list();
/* 48 */     jiaoyi(li_ic93.get(0));
/*    */   }
/*    */   public String jiaoyi(IC93 ic93) throws AppException {
/* 51 */     String baowen = "upFile;,110;#T04011;#" + DateFactory.getXuLieName("T04011") + ";#[HEAD]\n";
/* 52 */     IC93entity ic = new IC93entity();
/* 53 */     CopyIgnoreProperty.copy(ic93, ic);
/* 54 */     HeadEntity he = new HeadEntity();
/* 55 */     he.setBaowenbanhao("01");
/* 56 */     he.setJilushu(1);
/* 57 */     he.setJiluzongshu(1);
/* 58 */     he.setGongneng("T04011");
/* 59 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 60 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC93]\n";
/* 61 */     PingBaoWenTi<IC93entity> ping = new PingBaoWenTi();
/* 62 */     baowen = String.valueOf(baowen) + ping.ping(ic, "|") + "\n" + "[SITRBEND]";
/* 63 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 64 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 65 */     SBPZ_IC93 ic93f = new SBPZ_IC93();
/* 66 */     CopyIgnoreProperty.copy(ic93, ic93f);
/* 67 */     HBSession sess = HBUtil.getHBSession();
/* 68 */     sess.save(ic93f);
/* 69 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\TemporaryContactLetterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
