/*     */ package WEB.com.insigma.siis.local.module.transfer.revoke;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.RevokeDownBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE86;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.revoke.RevokeDownDTO;
/*     */ import com.insigma.siis.local.module.transfer.revoke.RevokeDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RevokeDownVS
/*     */   extends VSSupport {
/*     */   public List<RevokeDownDTO> seleAe86(String str1) throws Exception {
/*  26 */     String[] str2 = str1.split("\\|");
/*  27 */     String str = str2[1];
/*  28 */     String baowen = "selectFile;,110;#" + str2[0] + ";#";
/*  29 */     if (str != null && !str.equals(""))
/*     */     {
/*  31 */       str = str.substring(0, str.length() - 1); } 
/*  32 */     if (str == null || str.equals(""))
/*  33 */     { baowen = String.valueOf(baowen) + " "; }
/*  34 */     else { baowen = String.valueOf(baowen) + str; }
/*  35 */      if (str2[0].equals("C02012")) {
/*  36 */       return jiaoyi2(baowen);
/*     */     }
/*  38 */     return jiaoyi1(baowen);
/*     */   }
/*     */   
/*     */   public List<RevokeDownDTO> jiaoyi1(String baowen) throws Exception {
/*  42 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  43 */     String str = ttod.jiaoyi(180, baowen);
/*  44 */     JieBaoWen<RevokeDownDTO, Object> jbw = new JieBaoWen();
/*  45 */     List<RevokeDownDTO> li = jbw.JieOne(str, RevokeDownDTO.class);
/*  46 */     return li;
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
/*     */   
/*     */   public List<RevokeDownDTO> jiaoyi2(String baowen) throws Exception {
/*  71 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  72 */     String str = ttod.jiaoyi(45, baowen);
/*  73 */     JieBaoWen<RevokeDownDTO, Object> jbw = new JieBaoWen();
/*  74 */     List<RevokeDownDTO> li = jbw.JieOne(str, RevokeDownDTO.class);
/*  75 */     return li;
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
/*     */   public String save2(RevokeDownForm form) throws AppException {
/*  98 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "1");
/*  99 */     form.setAaz002(aaz002);
/*     */     
/* 101 */     if (form.getStr().equals("C02012")) {
/* 102 */       (new RevokeDownBS()).save21(form);
/*     */     } else {
/*     */       
/* 105 */       (new RevokeDownBS()).save2(form);
/* 106 */     }  AuditManager.addAudit(aaz002);
/* 107 */     return null;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 110 */     (new RevokeDownBS()).audit(aaz002);
/* 111 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String downAe86(String str) throws AppException {
/* 114 */     String[] gong = str.split(";");
/* 115 */     List<RevokeDownDTO> li_ae86 = new ArrayList<RevokeDownDTO>();
/* 116 */     String[] ae = gong[1].split("\n");
/* 117 */     String stri = "";
/* 118 */     for (int i = 0; i < ae.length; i++) {
/* 119 */       AE86 ae86 = new AE86();
/* 120 */       String[] aa = ae[i].split("\\|");
/* 121 */       ae86.setAaz341(aa[0]);
/* 122 */       ae86.setAab301(aa[1]);
/* 123 */       ae86.setAab299(aa[2]);
/* 124 */       ae86.setAae803(aa[3]);
/* 125 */       ae86.setAaz345(aa[4]);
/* 126 */       ae86.setAae186(aa[5]);
/* 127 */       ae86.setAae011(aa[6]);
/* 128 */       ae86.setAae036(Long.valueOf(Long.parseLong(aa[7])));
/* 129 */       ae86.setAae013(aa[8]);
/* 130 */       ae86.setLxhlx2(aa[3]);
/* 131 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 132 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 133 */       HeadEntity he = new HeadEntity();
/* 134 */       he.setJilushu(1);
/* 135 */       he.setJiluzongshu(1);
/* 136 */       he.setGongneng("C03011");
/* 137 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 138 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 139 */         "|" + aa[3] + "|" + aa[0] + "|" + aa[6] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 140 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 141 */       String tip = ttod.jiaoyi(45, baowen);
/* 142 */       if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 143 */       SBPZ_AE86 ae86f = new SBPZ_AE86();
/* 144 */       CopyIgnoreProperty.copy(ae86, ae86f);
/* 145 */       HBSession sess = HBUtil.getHBSession();
/* 146 */       sess.save(ae86);
/* 147 */       sess.save(ae86f);
/* 148 */       stri = String.valueOf(stri) + tip;
/* 149 */       gong[0].equals("C02012");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 154 */     return stri;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 157 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 160 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\revoke\RevokeDownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
