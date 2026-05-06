/*    */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.transfer.bs.TemporaryReceiptDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC93;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC94;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC94entity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC94;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.temporaryReceipt.TemporaryReceiptForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TemporaryReciptBS {
/*    */   public TemporaryReceiptDTO seleInfo(String aac001, String aac002) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     String str = "from IC93 where aac001='" + aac001 + "' and aac002='" + aac002 + "'";
/* 23 */     List<IC93> li_ic93 = sess.createQuery(str).list();
/* 24 */     TemporaryReceiptDTO tr = new TemporaryReceiptDTO();
/* 25 */     if (li_ic93.size() > 0)
/* 26 */     { CopyIgnoreProperty.copy(li_ic93.get(0), tr); }
/* 27 */     else { throw new AppException("鏈笅杞借浜哄憳鐨勪复鏃惰浆绉昏仈绯诲嚱"); }
/* 28 */      return tr;
/*    */   }
/*    */   public String save(TemporaryReceiptForm form) throws AppException {
/* 31 */     IC94 ic94 = new IC94();
/* 32 */     CopyIgnoreProperty.copy(form, ic94);
/* 33 */     ic94.setAaz341((String)DateFactory.getAaz341());
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     ic94.setLxhlx("T04021");
/* 36 */     sess.save(ic94);
/* 37 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     List<IC94> li_ic94 = sess.createQuery("from IC94 where aaz002=" + aaz002).list();
/* 42 */     jiaoyi(li_ic94.get(0));
/*    */   }
/*    */   public String jiaoyi(IC94 ic94) throws AppException {
/* 45 */     String baowen = "upFile;,110;#T04021;#" + DateFactory.getXuLieName("T04021") + ";#[HEAD]\n";
/* 46 */     IC94entity ic = new IC94entity();
/* 47 */     CopyIgnoreProperty.copy(ic94, ic);
/* 48 */     HeadEntity he = new HeadEntity();
/* 49 */     he.setBaowenbanhao("01");
/* 50 */     he.setJilushu(1);
/* 51 */     he.setJiluzongshu(1);
/* 52 */     he.setGongneng("T04021");
/* 53 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 54 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC94]\n";
/* 55 */     PingBaoWenTi<IC94entity> ping = new PingBaoWenTi();
/* 56 */     baowen = String.valueOf(baowen) + ping.ping(ic, "|") + "\n" + "[SITRBEND]";
/* 57 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 58 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 59 */     SBPZ_IC94 ic94f = new SBPZ_IC94();
/* 60 */     CopyIgnoreProperty.copy(ic94, ic94f);
/* 61 */     HBSession sess = HBUtil.getHBSession();
/* 62 */     sess.save(ic94f);
/* 63 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\TemporaryReciptBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
