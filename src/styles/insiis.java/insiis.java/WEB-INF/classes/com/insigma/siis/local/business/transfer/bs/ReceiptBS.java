/*    */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.transfer.bs.ReceiptDTO;
/*    */ import com.insigma.siis.local.business.transfer.entity.AE85;
/*    */ import com.insigma.siis.local.business.transfer.entity.AE85entity;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE85;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC90;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.receipt.ReceiptFrom;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ReceiptBS
/*    */ {
/*    */   public ReceiptDTO seleRecei(String aac001) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     List<SBPZ_IC90> li_ic90 = sess.createQuery("from SBPZ_IC90 where aac001=" + aac001).list();
/* 25 */     ReceiptDTO re = new ReceiptDTO();
/* 26 */     if (li_ic90.size() > 0) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 35 */       CopyIgnoreProperty.copy(li_ic90.get(0), re);
/* 36 */       String aab301 = re.getAab299();
/* 37 */       re.setAab299(re.getAab301());
/* 38 */       re.setAab301(aab301);
/*    */     } 
/* 40 */     return re;
/*    */   }
/*    */   public String save(ReceiptFrom from) throws AppException {
/* 43 */     AE85 ae85 = new AE85();
/* 44 */     CopyIgnoreProperty.copy(from, ae85);
/*    */     
/* 46 */     HBSession sess = HBUtil.getHBSession();
/* 47 */     sess.save(ae85);
/* 48 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 51 */     HBSession sess = HBUtil.getHBSession();
/* 52 */     List<AE85> li_ae85 = sess.createQuery("from AE85 where aaz002=" + aaz002).list();
/* 53 */     jiaoyi(li_ae85.get(0));
/*    */   }
/*    */   public String jiaoyi(AE85 ae85) throws AppException {
/* 56 */     AE85entity ae = new AE85entity();
/* 57 */     CopyIgnoreProperty.copy(ae85, ae);
/* 58 */     ae.setAae140(DateFactory.getAae140My(ae85.getAae140()));
/* 59 */     String baowen = "upFile;," + ae.getAae140() + ";#" + ae85.getLxhlx() + ";#" + DateFactory.getXuLieName(ae85.getLxhlx()) + ";#[HEAD]\n";
/* 60 */     HeadEntity he = new HeadEntity();
/* 61 */     he.setBaowenbanhao("01");
/* 62 */     he.setJilushu(1);
/* 63 */     he.setJiluzongshu(1);
/* 64 */     he.setGongneng(ae85.getLxhlx());
/* 65 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 66 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE85]\n";
/* 67 */     PingBaoWenTi<AE85entity> ping = new PingBaoWenTi();
/* 68 */     baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/* 69 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 70 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 71 */     SBPZ_AE85 ae85f = new SBPZ_AE85();
/* 72 */     CopyIgnoreProperty.copy(ae85, ae85f);
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     sess.save(ae85f);
/* 75 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ReceiptBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
