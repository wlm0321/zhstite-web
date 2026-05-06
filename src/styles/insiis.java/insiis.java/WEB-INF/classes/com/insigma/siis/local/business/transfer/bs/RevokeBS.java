/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE87;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE87entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE87;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.revoke.RevokeUPForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RevokeBS
/*     */ {
/*     */   public String save(RevokeUPForm form) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  27 */     form.setAaz341((String)DateFactory.getAaz341());
/*  28 */     IC01B ic01 = new IC01B();
/*  29 */     CopyIgnoreProperty.copy(form, ic01);
/*  30 */     if (form.getKind().equals("C02011")) {
/*  31 */       AE87 ae87 = new AE87();
/*  32 */       CopyIgnoreProperty.copy(form, ae87);
/*  33 */       ic01.setAaz340("AE87");
/*  34 */       sess.save(ae87);
/*     */     } else {
/*  36 */       AE86 ae86 = new AE86();
/*  37 */       CopyIgnoreProperty.copy(form, ae86);
/*  38 */       sess.save(ae86);
/*  39 */       ic01.setAaz340("AE86");
/*     */     } 
/*  41 */     sess.save(ic01);
/*  42 */     return null;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     List<IC01B> li_ic01 = sess.createQuery("from IC01B where aaz002=" + aaz002).list();
/*  47 */     if (((IC01B)li_ic01.get(0)).getAaz340().equals("AE87")) {
/*  48 */       List<AE87> li_ae87 = sess.createQuery("from AE87 where aaz002=" + aaz002).list();
/*  49 */       jiaoyi2(li_ae87);
/*     */     } else {
/*     */       
/*  52 */       List<AE86> li_ae86 = sess.createQuery("from AE86 where aaz002=" + aaz002).list();
/*  53 */       jiaoyi1(li_ae86);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String jiaoyi1(List<AE86> li_ae86) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     for (int i = 0; i < li_ae86.size(); i++) {
/*  80 */       AE86entity ae = new AE86entity();
/*  81 */       CopyIgnoreProperty.copy(li_ae86.get(i), ae);
/*  82 */       String baowen = "upFile;,110;#" + ((AE86)li_ae86.get(i)).getLxhlx() + ";#" + DateFactory.getXuLieName(((AE86)li_ae86.get(i)).getLxhlx()) + ";#[HEAD]\n";
/*  83 */       HeadEntity he = new HeadEntity();
/*  84 */       he.setBaowenbanhao("01");
/*  85 */       he.setJilushu(1);
/*  86 */       he.setJiluzongshu(1);
/*  87 */       he.setGongneng(((AE86)li_ae86.get(i)).getLxhlx());
/*  88 */       PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/*  89 */       baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE87]\n";
/*  90 */       PingBaoWenTi<AE86entity> ping = new PingBaoWenTi();
/*  91 */       baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/*  92 */       String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/*  93 */       if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/*  94 */       SBPZ_AE86 ae86 = new SBPZ_AE86();
/*  95 */       CopyIgnoreProperty.copy(li_ae86.get(i), ae86);
/*  96 */       sess.save(ae86);
/*     */     } 
/*  98 */     return null;
/*     */   }
/*     */   public String jiaoyi2(List<AE87> li_ae87) throws AppException {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     for (int i = 0; i < li_ae87.size(); i++) {
/* 103 */       AE87entity ae = new AE87entity();
/* 104 */       CopyIgnoreProperty.copy(li_ae87.get(i), ae);
/* 105 */       String baowen = "upFile;,110;#" + ((AE87)li_ae87.get(i)).getLxhlx() + ";#" + DateFactory.getXuLieName(((AE87)li_ae87.get(i)).getLxhlx()) + ";#[HEAD]\n";
/* 106 */       HeadEntity he = new HeadEntity();
/* 107 */       he.setBaowenbanhao("01");
/* 108 */       he.setJilushu(1);
/* 109 */       he.setJiluzongshu(1);
/* 110 */       he.setGongneng(((AE87)li_ae87.get(i)).getLxhlx());
/* 111 */       PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 112 */       baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE87]\n";
/* 113 */       PingBaoWenTi<AE87entity> ping = new PingBaoWenTi();
/* 114 */       baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/* 115 */       String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 116 */       if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 117 */       SBPZ_AE87 ae87 = new SBPZ_AE87();
/* 118 */       CopyIgnoreProperty.copy(li_ae87.get(i), ae87);
/* 119 */       sess.save(ae87);
/*     */     } 
/* 121 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\RevokeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
