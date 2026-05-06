/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE87;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE87;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.revoke.RevokeDownDTO;
/*     */ import com.insigma.siis.local.module.transfer.revoke.RevokeDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RevokeDownBS
/*     */   extends BSSupport {
/*     */   public String save2(RevokeDownForm form) throws AppException {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     String lxhlx = form.getLxhlx();
/*  29 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  30 */     CreatOne<AE86> co = new CreatOne();
/*  31 */     List<AE86> li = null;
/*     */     try {
/*  33 */       li = co.JSONCreate1(form.getStr2(), AE86.class, "f");
/*  34 */     } catch (Exception e) {
/*     */       
/*  36 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  38 */     for (int i = 0; i < li.size(); i++) {
/*  39 */       List<AE86> li_ae86 = sess.createQuery("from AE86 where aaz341 ='" + ((AE86)li.get(i)).getAaz341() + "'").list();
/*  40 */       if (li_ae86.size() > 0) throw new AppException(String.valueOf(((AE86)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  41 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  42 */       ((AE86)li.get(i)).setLxhlx2(lxhlx);
/*  43 */       ((AE86)li.get(i)).setAaz002(form.getAaz002());
/*  44 */       ((AE86)li.get(i)).setAaz308(aaz308);
/*  45 */       IC01B ic01 = new IC01B();
/*  46 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  47 */       ic01.setAaz340("AE86");
/*  48 */       sess.save(ic01);
/*  49 */       sess.save(li.get(i));
/*     */     } 
/*  51 */     return null;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String save21(RevokeDownForm form) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     String lxhlx = form.getLxhlx();
/*  81 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  82 */     CreatOne<AE87> co = new CreatOne();
/*  83 */     List<AE87> li = null;
/*     */     try {
/*  85 */       li = co.JSONCreate1(form.getStr2(), AE87.class, "f");
/*  86 */     } catch (Exception e) {
/*     */       
/*  88 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  90 */     for (int i = 0; i < li.size(); i++) {
/*  91 */       List<AE87> li_ae87 = sess.createQuery("from AE87 where aaz341 ='" + ((AE87)li.get(i)).getAaz341() + "'").list();
/*  92 */       if (li_ae87.size() > 0) throw new AppException(String.valueOf(((AE87)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  93 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  94 */       ((AE87)li.get(i)).setLxhlx2(lxhlx);
/*  95 */       ((AE87)li.get(i)).setAaz002(form.getAaz002());
/*  96 */       ((AE87)li.get(i)).setAaz308(aaz308);
/*  97 */       IC01B ic01 = new IC01B();
/*  98 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  99 */       ic01.setAaz340("AE87");
/* 100 */       sess.save(ic01);
/* 101 */       sess.save(li.get(i));
/*     */     } 
/* 103 */     return null;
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
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     List<IC01B> li_ic01 = sess.createQuery("from IC01B where aaz002=" + aaz002).list();
/* 132 */     for (int i = 0; i < li_ic01.size(); i++) {
/* 133 */       if (((IC01B)li_ic01.get(i)).getAaz340().equals("AE86")) {
/* 134 */         List<AE86> li_ae86 = sess.createQuery("from AE86 where aaz002=" + aaz002).list();
/* 135 */         jiaoyi1(li_ae86);
/*     */       } 
/* 137 */       if (((IC01B)li_ic01.get(i)).getAaz340().equals("AE87")) {
/* 138 */         List<AE87> li_ae87 = sess.createQuery("from AE87 where aaz002=" + aaz002).list();
/* 139 */         jiaoyi2(li_ae87);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public String jiaoyi1(List<AE86> li_ae86) throws AppException {
/* 144 */     HBSession sess = HBUtil.getHBSession();
/* 145 */     SBPZ_AE86 ae86 = new SBPZ_AE86();
/* 146 */     for (int i = 0; i < li_ae86.size(); i++) {
/* 147 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 148 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 149 */       HeadEntity he = new HeadEntity();
/* 150 */       he.setJilushu(1);
/* 151 */       he.setJiluzongshu(1);
/* 152 */       he.setGongneng("C03011");
/* 153 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 154 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ((AE86)li_ae86.get(i)).getAab299() + 
/* 155 */         "|" + ((AE86)li_ae86.get(i)).getAae803() + "|" + ((AE86)li_ae86.get(i)).getAaz341() + "|" + ((AE86)li_ae86.get(i)).getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 156 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*     */ 
/*     */       
/* 159 */       CopyIgnoreProperty.copy(li_ae86.get(i), ae86);
/* 160 */       sess.save(ae86);
/*     */     } 
/* 162 */     return null;
/*     */   }
/*     */   public String jiaoyi2(List<AE87> li_ae86) throws AppException {
/* 165 */     HBSession sess = HBUtil.getHBSession();
/* 166 */     SBPZ_AE87 ae86 = new SBPZ_AE87();
/* 167 */     for (int i = 0; i < li_ae86.size(); i++) {
/* 168 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 169 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 170 */       HeadEntity he = new HeadEntity();
/* 171 */       he.setJilushu(1);
/* 172 */       he.setJiluzongshu(1);
/* 173 */       he.setGongneng("C03011");
/* 174 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 175 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + ((AE87)li_ae86.get(i)).getAab299() + 
/* 176 */         "|" + ((AE87)li_ae86.get(i)).getAae803() + "|" + ((AE87)li_ae86.get(i)).getAaz341() + "|" + ((AE87)li_ae86.get(i)).getAae011() + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 177 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*     */ 
/*     */       
/* 180 */       CopyIgnoreProperty.copy(li_ae86.get(i), ae86);
/* 181 */       sess.save(ae86);
/*     */     } 
/* 183 */     return null;
/*     */   }
/*     */   public String downAe86(String str) throws AppException {
/* 186 */     String[] gong = str.split(";");
/* 187 */     List<RevokeDownDTO> li_ae86 = new ArrayList<RevokeDownDTO>();
/* 188 */     String[] ae = gong[1].split("\n");
/* 189 */     String stri = "";
/* 190 */     for (int i = 0; i < ae.length; i++) {
/* 191 */       AE86 ae86 = new AE86();
/* 192 */       String[] aa = ae[i].split("\\|");
/* 193 */       ae86.setAaz341(aa[0]);
/* 194 */       ae86.setAab301(aa[1]);
/* 195 */       ae86.setAab299(aa[2]);
/* 196 */       ae86.setAae803(aa[3]);
/* 197 */       ae86.setAaz345(aa[4]);
/* 198 */       ae86.setAae186(aa[5]);
/* 199 */       ae86.setAae011(aa[6]);
/* 200 */       ae86.setAae036(Long.valueOf(Long.parseLong(aa[7])));
/* 201 */       ae86.setAae013(aa[8]);
/* 202 */       ae86.setLxhlx2(aa[3]);
/* 203 */       String baowen = "downFile;,falgDown;!110;#" + 
/* 204 */         DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 205 */       HeadEntity he = new HeadEntity();
/* 206 */       he.setJilushu(1);
/* 207 */       he.setJiluzongshu(1);
/* 208 */       he.setGongneng("C03011");
/* 209 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 210 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[2] + 
/* 211 */         "|" + aa[3] + "|" + aa[0] + "|" + aa[6] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 212 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 213 */       String tip = ttod.jiaoyi(45, baowen);
/* 214 */       if (tip.equals("涓嬭浇澶辫触\n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 215 */       SBPZ_AE86 ae86f = new SBPZ_AE86();
/* 216 */       CopyIgnoreProperty.copy(ae86, ae86f);
/* 217 */       HBSession sess = HBUtil.getHBSession();
/* 218 */       sess.save(ae86);
/* 219 */       sess.save(ae86f);
/* 220 */       stri = String.valueOf(stri) + tip;
/* 221 */       gong[0].equals("C02012");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 226 */     return stri;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\RevokeDownBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
