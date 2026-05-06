/*    */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC89;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC89entity;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC89;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ContactLetterBS
/*    */ {
/*    */   public Ac01 bestinfo(Long aac001) throws AppException {
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     Ac01 ac01 = null;
/* 27 */     List<Ac02> li_ac20ac25 = sess.createQuery("from Ac02 where aac001=" + aac001 + "and aae140='10' and aac008='1'").list();
/* 28 */     if (li_ac20ac25.size() > 0) {
/* 29 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 30 */       if (li_ac01.size() > 0)
/* 31 */         ac01 = li_ac01.get(0); 
/*    */     } else {
/* 33 */       throw new AppException("璇ヤ汉娌℃湁浼佷笟鍏昏€?);
/* 34 */     }  return ac01;
/*    */   }
/*    */   public String save(IC89 ic89) throws Exception {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     sess.save(ic89);
/* 39 */     return null;
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     List<IC89> li_ic89 = sess.createQuery("from IC89 where aaz002=" + aaz002).list();
/* 44 */     trade(li_ic89.get(0));
/*    */   }
/*    */   public String trade(IC89 ic89) throws AppException {
/* 47 */     SBPZ_IC89 sbpz_ic89 = new SBPZ_IC89();
/* 48 */     CopyIgnoreProperty.copy(ic89, sbpz_ic89);
/* 49 */     IC89entity ic = new IC89entity();
/* 50 */     CopyIgnoreProperty.copy(ic89, ic);
/* 51 */     ic.setAae140(DateFactory.getAae140My(sbpz_ic89.getAae140()));
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     String baowen = "upFile;," + ic.getAae140() + ";#" + ic89.getLxhlx() + ";#" + DateFactory.getXuLieName(ic89.getLxhlx()) + ";#[HEAD]\n";
/* 54 */     HeadEntity he = new HeadEntity();
/* 55 */     he.setJilushu(1);
/* 56 */     he.setJiluzongshu(1);
/* 57 */     he.setGongneng(ic89.getLxhlx());
/* 58 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 59 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC89]\n";
/* 60 */     PingBaoWenTi<IC89entity> pingBoy = new PingBaoWenTi();
/* 61 */     baowen = String.valueOf(baowen) + pingBoy.ping(ic, "|") + "\n[SITRBEND]";
/*    */ 
/*    */     
/* 64 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 65 */     if (!tip.equals("鎴愬姛璋冪敤\n"))
/* 66 */       throw new AppException(tip); 
/* 67 */     sess.save(sbpz_ic89);
/* 68 */     return tip;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\ContactLetterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
