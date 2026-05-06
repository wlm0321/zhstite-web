/*     */ package WEB.com.insigma.siis.local.module.transfer.Information;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.InformationTableDownBS2;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC91;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC91;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.Information.IC91DTO;
/*     */ import com.insigma.siis.local.module.transfer.Information.InformationDown;
/*     */ import com.insigma.siis.local.module.transfer.Information.InformationDownForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InformationTableDown extends VSSupport {
/*     */   public List<InformationDown> sele(String str1) throws Exception {
/*  28 */     String[] str2 = str1.split(";;");
/*  29 */     String str3 = str2[0];
/*  30 */     String baowen = "selectFile;,110;#" + str3 + "2;#";
/*  31 */     if (str2.length > 1)
/*  32 */     { String str = str2[1];
/*  33 */       if (str != null && !str.equals(""))
/*     */       {
/*  35 */         str = str.substring(0, str.length() - 1); } 
/*  36 */       if (str == null || str.equals(""))
/*  37 */       { baowen = String.valueOf(baowen) + " "; }
/*  38 */       else { baowen = String.valueOf(baowen) + str; }  }
/*  39 */     else { baowen = String.valueOf(baowen) + " "; }
/*  40 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<InformationDown> jiaoyi(String baowen) throws Exception {
/*  43 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  44 */     String str = ttod.jiaoyi(300, baowen);
/*  45 */     JieBaoWen<InformationDown, IC91DTO> jbw = new JieBaoWen();
/*  46 */     List<Object> li = jbw.Jietwo(str, InformationDown.class, IC91DTO.class);
/*  47 */     List<InformationDown> li_ic90 = (List<InformationDown>)li.get(0);
/*  48 */     List<IC91DTO> li_ic91 = (List<IC91DTO>)li.get(1);
/*  49 */     for (int i = 0; i < li_ic90.size(); i++) {
/*  50 */       List<IC91DTO> li_ic91d = new ArrayList<IC91DTO>();
/*  51 */       for (int j = 0; j < li_ic91.size(); j++) {
/*  52 */         if (((InformationDown)li_ic90.get(i)).getAaz341().equals(((IC91DTO)li_ic91.get(j)).getAaz341())) {
/*  53 */           if (((InformationDown)li_ic90.get(i)).getIc91baowen() != null) {
/*  54 */             ((InformationDown)li_ic90.get(i)).setIc91baowen(String.valueOf(((InformationDown)li_ic90.get(i)).getIc91baowen()) + "\n" + ((IC91DTO)li_ic91.get(j)).getBaowen());
/*     */           } else {
/*  56 */             ((InformationDown)li_ic90.get(i)).setIc91baowen(((IC91DTO)li_ic91.get(j)).getBaowen());
/*     */           } 
/*  58 */           li_ic91d.add(li_ic91.get(j));
/*     */         } 
/*     */       } 
/*  61 */       ((InformationDown)li_ic90.get(i)).setIc91(li_ic91d);
/*     */     } 
/*  63 */     return li_ic90;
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
/*     */   public String save2(InformationDownForm form) throws AppException {
/* 210 */     Long aaz002 = BusinessLogBS.initializeBusLog("A23432", "1");
/* 211 */     form.setAaz002(aaz002);
/* 212 */     AuditManager.addAudit(aaz002);
/* 213 */     return (new InformationTableDownBS2()).save2(form);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 217 */     (new InformationTableDownBS2()).audit(aaz002);
/* 218 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   public String down(String str1) throws AppException {
/* 221 */     HBSession sess = HBUtil.getHBSession();
/* 222 */     String[] str2 = str1.split(";;");
/* 223 */     String lxhlx = str2[0];
/* 224 */     if (str2.length < 2) throw new AppException("鏈€変笅杞戒汉鍛?); 
/* 225 */     String str = str2[1];
/* 226 */     String[] aaa = str.split(";&");
/* 227 */     String stri = "";
/* 228 */     for (int i = 0; i < aaa.length; i++) {
/* 229 */       String[] bb = aaa[i].split(";#");
/* 230 */       String[] aa = bb[0].split("\\|");
/* 231 */       SBPZ_IC90 ic90 = new SBPZ_IC90();
/* 232 */       ic90.setAaz341(aa[0]);
/* 233 */       ic90.setAab301(aa[1]);
/* 234 */       ic90.setAab299(aa[2]);
/* 235 */       ic90.setAae270(aa[3]);
/* 236 */       ic90.setAae405(aa[4]);
/* 237 */       ic90.setAae140(DateFactory.getAae140He(aa[5]));
/* 238 */       ic90.setAic113(aa[6]);
/* 239 */       ic90.setAae173(aa[7]);
/* 240 */       ic90.setAae473(aa[8]);
/* 241 */       ic90.setAac028(aa[9]);
/* 242 */       ic90.setAac001(aa[10]);
/* 243 */       ic90.setAac003(aa[11]);
/* 244 */       ic90.setAac004(aa[12]);
/* 245 */       if (!aa[13].equals("") && aa[13] != null && !aa[13].equals(" "))
/* 246 */         ic90.setAac006(Long.valueOf(Long.parseLong(aa[13]))); 
/* 247 */       ic90.setAac002(aa[14]);
/* 248 */       ic90.setAac010(aa[15]);
/* 249 */       ic90.setAab004(aa[16]);
/* 250 */       if (!aa[17].equals("") && aa[17] != null && !aa[17].equals(" "))
/* 251 */         ic90.setAac007(Long.valueOf(Long.parseLong(aa[17]))); 
/* 252 */       if (!aa[18].equals("") && aa[18] != null && !aa[18].equals(" "))
/* 253 */         ic90.setAab305(Long.valueOf(Long.parseLong(aa[18]))); 
/* 254 */       if (!aa[19].equals("") && aa[19] != null && !aa[19].equals(" "))
/* 255 */         ic90.setAac049(Long.valueOf(Long.parseLong(aa[19]))); 
/* 256 */       if (!aa[20].equals("") && aa[20] != null && !aa[20].equals(" "))
/* 257 */         ic90.setAac032(Long.valueOf(Long.parseLong(aa[20]))); 
/* 258 */       if (!aa[21].equals("") && aa[21] != null && !aa[21].equals(" "))
/* 259 */         ic90.setAae030(Long.valueOf(Long.parseLong(aa[21]))); 
/* 260 */       if (!aa[22].equals("") && aa[22] != null && !aa[22].equals(" "))
/* 261 */         ic90.setAae031(Long.valueOf(Long.parseLong(aa[22]))); 
/* 262 */       if (!aa[23].equals("") && aa[23] != null && !aa[23].equals(" "))
/* 263 */         ic90.setAae201(Long.valueOf(Long.parseLong(aa[23]))); 
/* 264 */       if (!aa[24].equals("") && aa[24] != null && !aa[24].equals(" "))
/* 265 */         ic90.setAae035(Long.valueOf(Long.parseLong(aa[24]))); 
/* 266 */       ic90.setAae011(aa[25]);
/* 267 */       if (!aa[26].equals("") && aa[26] != null && !aa[26].equals(" "))
/* 268 */         ic90.setAae036(Long.valueOf(Long.parseLong(aa[26]))); 
/* 269 */       ic90.setAic093(Double.valueOf(Double.parseDouble(aa[27])));
/* 270 */       ic90.setAic089(Double.valueOf(Double.parseDouble(aa[28])));
/* 271 */       ic90.setAic082(Double.valueOf(Double.parseDouble(aa[29])));
/* 272 */       ic90.setAic083(Double.valueOf(Double.parseDouble(aa[30])));
/* 273 */       ic90.setAic084(Double.valueOf(Double.parseDouble(aa[31])));
/* 274 */       ic90.setAic102(Double.valueOf(Double.parseDouble(aa[32])));
/* 275 */       ic90.setAad109(aa[33]);
/* 276 */       ic90.setAae013(aa[34]);
/* 277 */       IC90 ic90f = new IC90();
/* 278 */       ic90f.setLxhlx2(lxhlx);
/* 279 */       CopyIgnoreProperty.copy(ic90, ic90f);
/* 280 */       sess.save(ic90);
/* 281 */       sess.save(ic90f);
/* 282 */       String[] liic91 = bb[1].split("\n");
/* 283 */       for (int j = 0; j < liic91.length; j++) {
/* 284 */         if (liic91[j] != null && !liic91[j].equals("") && !liic91[j].equals("null")) {
/* 285 */           String[] aa1 = liic91[j].split("\\|");
/* 286 */           SBPZ_IC91 ic91 = new SBPZ_IC91();
/* 287 */           ic91.setAaz341(aa1[0]);
/* 288 */           ic91.setAac001(aa1[1]);
/* 289 */           ic91.setAab301(aa1[2]);
/* 290 */           ic91.setAab299(aa1[3]);
/* 291 */           ic91.setAab300(aa1[4]);
/* 292 */           if (!aa1[5].equals("") && aa1[5] != null && !aa1[5].equals(" "))
/* 293 */             ic91.setAae001(Long.valueOf(Long.parseLong(aa1[5]))); 
/* 294 */           if (!aa1[6].equals("") && aa1[6] != null && !aa1[6].equals(" "))
/* 295 */             ic91.setAae041(Long.valueOf(Long.parseLong(aa1[6]))); 
/* 296 */           if (!aa1[7].equals("") && aa1[7] != null && !aa1[7].equals(" "))
/* 297 */             ic91.setAae042(Long.valueOf(Long.parseLong(aa1[7]))); 
/* 298 */           if (!aa1[8].equals("") && aa1[8] != null && !aa1[8].equals(" "))
/* 299 */             ic91.setAae202(Long.valueOf(Long.parseLong(aa1[8]))); 
/* 300 */           if (!aa1[9].equals("") && aa1[9] != null && !aa1[9].equals(" "))
/* 301 */             ic91.setAae180(Double.valueOf(Double.parseDouble(aa1[9]))); 
/* 302 */           if (!aa1[10].equals("") && aa1[10] != null && !aa1[10].equals(" "))
/* 303 */             ic91.setAaa042(Double.valueOf(Double.parseDouble(aa1[10]))); 
/* 304 */           if (!aa1[11].equals("") && aa1[11] != null && !aa1[11].equals(" "))
/* 305 */             ic91.setAaa043(Double.valueOf(Double.parseDouble(aa1[11]))); 
/* 306 */           if (!aa1[12].equals("") && aa1[12] != null && !aa1[12].equals(" "))
/* 307 */             ic91.setAaa041(Double.valueOf(Double.parseDouble(aa1[12]))); 
/* 308 */           if (!aa1[13].equals("") && aa1[13] != null && !aa1[13].equals(" "))
/* 309 */             ic91.setAae381(Double.valueOf(Double.parseDouble(aa1[13]))); 
/* 310 */           if (!aa1[14].equals("") && aa1[14] != null && !aa1[14].equals(" "))
/* 311 */             ic91.setAae264(Double.valueOf(Double.parseDouble(aa1[14]))); 
/* 312 */           if (!aa1[15].equals("") && aa1[15] != null && !aa1[15].equals(" "))
/* 313 */             ic91.setAae269(Double.valueOf(Double.parseDouble(aa1[15]))); 
/* 314 */           if (!aa1[16].equals("") && aa1[16] != null && !aa1[16].equals(" "))
/* 315 */             ic91.setAae265(Double.valueOf(Double.parseDouble(aa1[16]))); 
/* 316 */           if (!aa1[17].equals("") && aa1[17] != null && !aa1[17].equals(" "))
/* 317 */             ic91.setAae382(Double.valueOf(Double.parseDouble(aa1[17]))); 
/* 318 */           if (!aa1[18].equals("") && aa1[18] != null && !aa1[18].equals(" "))
/* 319 */             ic91.setAae273(Double.valueOf(Double.parseDouble(aa1[18]))); 
/* 320 */           ic91.setAae013(aa1[19]);
/* 321 */           ic91.setNump(DateFactory.getNump());
/* 322 */           IC91 ic91f = new IC91();
/* 323 */           CopyIgnoreProperty.copy(ic91, ic91f);
/* 324 */           sess.save(ic91);
/* 325 */           sess.save(ic91f);
/*     */         } 
/* 327 */       }  String baowen = "downFile;,falgDown;!" + aa[5] + 
/* 328 */         ";#" + DateFactory.getXuLieName("C03011") + ";#[HEAD]\n";
/* 329 */       HeadEntity he = new HeadEntity();
/* 330 */       he.setJilushu(1);
/* 331 */       he.setJiluzongshu(1);
/* 332 */       he.setGongneng("C03011");
/* 333 */       PingBaoWenTi<HeadEntity> head = new PingBaoWenTi();
/* 334 */       baowen = String.valueOf(baowen) + head.ping(he, "|") + "\n[AE90]\n" + DateFactory.getAaz341() + "|" + "330499" + "|" + aa[1] + 
/* 335 */         "|" + lxhlx + "|" + aa[0] + "|" + aa[25] + "|" + DateFactory.nowDate("yyyyMMdd") + "|涓嬭浇涓氬姟\n[SITRBEND]";
/* 336 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 337 */       String tip = ttod.jiaoyi(45, baowen);
/* 338 */       if (tip.equals("涓嬭浇澶辫触")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + aa[0]); 
/* 339 */       stri = String.valueOf(stri) + tip;
/*     */     } 
/* 341 */     sess.flush();
/* 342 */     return stri;
/*     */   }
/*     */   public String revoke(String str) throws AppException {
/* 345 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 348 */     return DateFactory.refuse(str);
/*     */   }
/*     */   public String receipt(String str) throws AppException {
/* 351 */     return DateFactory.receipt(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\Information\InformationTableDown.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
