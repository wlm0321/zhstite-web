/*     */ package WEB.com.insigma.siis.local.business.transfer.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE85;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE85entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE86entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE87;
/*     */ import com.insigma.siis.local.business.transfer.entity.AE87entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE85;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE86;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_AE87;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DateFactory
/*     */ {
/*     */   public static List<?> JsonOne(Class c, String json, String weizhui) {
/*  34 */     List<?> l = null;
/*  35 */     CreatOne<?> co = new CreatOne();
/*     */     try {
/*  37 */       l = co.JSONCreate1(json, c, "");
/*  38 */     } catch (Exception e) {
/*     */       
/*  40 */       e.printStackTrace();
/*     */     } 
/*  42 */     return l;
/*     */   }
/*     */   public static String nowDate(String geshi) {
/*  45 */     Date now = new Date();
/*  46 */     SimpleDateFormat dateFormat = new SimpleDateFormat(geshi);
/*  47 */     return dateFormat.format(now);
/*     */   }
/*     */   public static Long getAaz341() throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  52 */     String li_aa = HBUtil.getSequence("BPT_AAZ341");
/*  53 */     String aaz341 = "330499" + nowDate("yyyyMMdd") + li_aa;
/*  54 */     System.out.println(aaz341);
/*  55 */     return Long.valueOf(Long.parseLong(aaz341));
/*     */   }
/*     */   public static Long getNump() throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     String li_aa = HBUtil.getSequence("BTP_NUMP");
/*  61 */     return Long.valueOf(Long.parseLong(li_aa));
/*     */   }
/*     */   public static String getAae270() throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  66 */     String li_aa = HBUtil.getSequence("BPT_AAE270");
/*  67 */     String aae270 = "330499" + nowDate("yyyyMMdd") + li_aa;
/*  68 */     return aae270;
/*     */   }
/*     */   public static Long getJFJSNUMID() throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  73 */     String li_aa = HBUtil.getSequence("JFJS_NUMID");
/*  74 */     return Long.valueOf(Long.parseLong(li_aa));
/*     */   }
/*     */   
/*     */   public static String getXuLieName(String AAE803) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  80 */     String li_aa = HBUtil.getSequence("BPT_BAOWENHAO");
/*  81 */     String str = li_aa;
/*  82 */     for (int i = str.length(); i < 6; i++) {
/*  83 */       str = "0" + str;
/*     */     }
/*  85 */     String XuLieName = "1330499" + nowDate("yyyyMMdd") + str + AAE803 + "0";
/*  86 */     return XuLieName;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getXuLieName2(String AAE803) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  93 */     String li_aa = HBUtil.getSequence("BPT_BAOWENHAO");
/*  94 */     String str = li_aa;
/*  95 */     for (int i = str.length(); i < 6; i++) {
/*  96 */       str = "0" + str;
/*     */     }
/*  98 */     String XuLieName = "4330499" + nowDate("yyyyMMdd") + str + AAE803 + "0";
/*  99 */     return XuLieName;
/*     */   }
/*     */   public static String getAae140My(String aae140) throws AppException {
/* 102 */     if (aae140.equals("10"))
/* 103 */       return "110"; 
/* 104 */     if (aae140.equals("11"))
/* 105 */       return "120"; 
/* 106 */     if (aae140.equals("14"))
/* 107 */       return "150"; 
/* 108 */     if (aae140.equals("50"))
/* 109 */       return "210"; 
/* 110 */     if (aae140.equals("20")) {
/* 111 */       return "310";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 116 */     throw new AppException("鏆傛棤璇ラ櫓绉嶈鑱旂郴鐩稿叧浜哄憳");
/*     */   }
/*     */   public static String getAae140He(String aae140) throws AppException {
/* 119 */     if (aae140.equals("110"))
/* 120 */       return "10"; 
/* 121 */     if (aae140.equals("120"))
/* 122 */       return "11"; 
/* 123 */     if (aae140.equals("150"))
/* 124 */       return "14"; 
/* 125 */     if (aae140.equals("210"))
/* 126 */       return "50"; 
/* 127 */     if (aae140.equals("310")) {
/* 128 */       return "20";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 133 */     throw new AppException("鏆備笉鎺ュ彈璇ラ櫓绉嶈鑱旂郴鐩稿叧浜哄憳");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date tranDate(Long date) throws AppException {
/*     */     Date d;
/* 141 */     Long long_ = date;
/* 142 */     SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
/*     */     
/*     */     try {
/* 145 */       d = format.parse((String)long_);
/* 146 */     } catch (ParseException e) {
/*     */       
/* 148 */       throw new AppException(e);
/*     */     } 
/* 150 */     return d;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date tranDate(String date) throws Exception {
/* 157 */     String dateTime = date;
/* 158 */     SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
/* 159 */     Date d = format.parse(dateTime);
/* 160 */     return d;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date tranDate(String date, String geshi) throws Exception {
/* 167 */     String dateTime = date;
/* 168 */     SimpleDateFormat format = new SimpleDateFormat(geshi);
/* 169 */     Date d = format.parse(dateTime);
/* 170 */     return d;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long DateTranLong8(Date date) {
/* 176 */     DateFormat format = new SimpleDateFormat("yyyyMMdd");
/* 177 */     String str = format.format(date);
/* 178 */     return Long.valueOf(Long.parseLong(str));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long DateTranLong6(Date date) {
/* 184 */     DateFormat format = new SimpleDateFormat("yyyyMM");
/* 185 */     String str = format.format(date);
/* 186 */     return Long.valueOf(Long.parseLong(str));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long DateTranLong(Date date, int weishu) throws AppException {
/* 196 */     String st = "";
/* 197 */     if (weishu == 4)
/* 198 */     { st = "yyyy"; }
/*     */     
/* 200 */     else if (weishu == 6)
/* 201 */     { st = "yyyyMM"; }
/*     */     
/* 203 */     else if (weishu == 8)
/* 204 */     { st = "yyyyMMdd"; }
/* 205 */     else { throw new AppException("鏃ユ湡杞寲鐨勪綅鏁板彧鑳芥槸4銆?銆?"); }
/* 206 */      DateFormat format = new SimpleDateFormat(st);
/* 207 */     String str = format.format(date);
/* 208 */     return Long.valueOf(Long.parseLong(str));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String DateTranString(Date date, String geshi) throws AppException {
/* 218 */     DateFormat format = new SimpleDateFormat(geshi);
/* 219 */     String str = format.format(date);
/* 220 */     return str;
/*     */   }
/*     */   public static String revoke(String refuse) throws AppException {
/* 223 */     String[] str = refuse.split("\\|");
/* 224 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "2");
/* 225 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 226 */     AE86 ae86 = new AE86();
/* 227 */     ae86.setAaz341((String)getAaz341());
/* 228 */     ae86.setAab301("330499");
/* 229 */     ae86.setAab299(str[1]);
/* 230 */     ae86.setAae803(str[2]);
/* 231 */     ae86.setAaz345(str[0]);
/* 232 */     ae86.setAae186("鎾ら攢");
/* 233 */     ae86.setAae011("330499" + SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 234 */     ae86.setAae013("鍢夊叴鐢宠鎾ら攢");
/* 235 */     Date now = new Date();
/* 236 */     ae86.setAae036(Long.valueOf(Long.parseLong(nowDate("yyyyMMdd"))));
/* 237 */     ae86.setLxhlx(str[3]);
/* 238 */     ae86.setAaz002(aaz002);
/* 239 */     ae86.setAaz308(aaz308);
/* 240 */     IC01B ic01 = new IC01B();
/* 241 */     CopyIgnoreProperty.copy(ae86, ic01);
/* 242 */     ic01.setAaz340("AE86");
/* 243 */     AE86entity ae = new AE86entity();
/* 244 */     CopyIgnoreProperty.copy(ae86, ae);
/* 245 */     String baowen = "upFile;,110;#" + ae86.getLxhlx() + ";#" + getXuLieName(ae86.getLxhlx()) + ";#[HEAD]\n";
/* 246 */     HeadEntity he = new HeadEntity();
/* 247 */     he.setBaowenbanhao("01");
/* 248 */     he.setJilushu(1);
/* 249 */     he.setJiluzongshu(1);
/* 250 */     he.setGongneng(ae86.getLxhlx());
/* 251 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 252 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE86]\n";
/* 253 */     PingBaoWenTi<AE86entity> ping = new PingBaoWenTi();
/* 254 */     baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/* 255 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 256 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 257 */     SBPZ_AE86 ae86f = new SBPZ_AE86();
/* 258 */     CopyIgnoreProperty.copy(ae86, ae86f);
/* 259 */     HBSession sess = HBUtil.getHBSession();
/* 260 */     sess.save(ae86);
/* 261 */     sess.save(ae86f);
/* 262 */     sess.save(ic01);
/* 263 */     return tip;
/*     */   }
/*     */   public static String receipt(String refuse) throws AppException {
/* 266 */     String[] str = refuse.split("\\|");
/* 267 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "2");
/* 268 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 269 */     AE85 ae86 = new AE85();
/* 270 */     ae86.setAaz341((String)getAaz341());
/* 271 */     ae86.setAab301("330499");
/* 272 */     ae86.setAab299(str[1]);
/* 273 */     ae86.setAae270(str[0]);
/* 274 */     ae86.setAae140(getAae140My(str[2]));
/* 275 */     ae86.setAac001(str[3]);
/* 276 */     ae86.setAac003(str[4]);
/* 277 */     ae86.setAac002(str[5]);
/* 278 */     ae86.setAae011("330499" + SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 279 */     ae86.setAae013("鍢夊叴涓氬姟鍔炵粨");
/* 280 */     Date now = new Date();
/* 281 */     ae86.setAae036(Long.valueOf(Long.parseLong(nowDate("yyyyMMdd"))));
/* 282 */     ae86.setLxhlx(str[6]);
/* 283 */     ae86.setAaz002(aaz002);
/* 284 */     ae86.setAaz308(aaz308);
/* 285 */     IC01B ic01 = new IC01B();
/* 286 */     CopyIgnoreProperty.copy(ae86, ic01);
/* 287 */     ic01.setAaz340("AE85");
/* 288 */     AE85entity ae = new AE85entity();
/* 289 */     CopyIgnoreProperty.copy(ae86, ae);
/* 290 */     String baowen = "upFile;,110;#" + ae86.getLxhlx() + ";#" + getXuLieName(ae86.getLxhlx()) + ";#[HEAD]\n";
/* 291 */     HeadEntity he = new HeadEntity();
/* 292 */     he.setBaowenbanhao("01");
/* 293 */     he.setJilushu(1);
/* 294 */     he.setJiluzongshu(1);
/* 295 */     he.setGongneng(ae86.getLxhlx());
/* 296 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 297 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE85]\n";
/* 298 */     PingBaoWenTi<AE85entity> ping = new PingBaoWenTi();
/* 299 */     baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/* 300 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 301 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 302 */     SBPZ_AE85 ae86f = new SBPZ_AE85();
/* 303 */     CopyIgnoreProperty.copy(ae86, ae86f);
/* 304 */     HBSession sess = HBUtil.getHBSession();
/* 305 */     sess.save(ae86);
/* 306 */     sess.save(ae86f);
/* 307 */     sess.save(ic01);
/* 308 */     return tip;
/*     */   }
/*     */   public static String refuse(String refuse) throws AppException {
/* 311 */     String[] str = refuse.split("\\|");
/* 312 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "2");
/* 313 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/* 314 */     AE87 ae86 = new AE87();
/* 315 */     ae86.setAaz341((String)getAaz341());
/* 316 */     ae86.setAab301("330499");
/* 317 */     ae86.setAab299(str[1]);
/* 318 */     ae86.setAae803(str[2]);
/* 319 */     ae86.setAaz345(str[0]);
/* 320 */     ae86.setAae186("鎾ら攢");
/* 321 */     ae86.setAae011("330499" + SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 322 */     ae86.setAae013("鍢夊叴鐢宠鎾ら攢");
/* 323 */     Date now = new Date();
/* 324 */     ae86.setAae036(Long.valueOf(Long.parseLong(nowDate("yyyyMMdd"))));
/* 325 */     ae86.setLxhlx(str[3]);
/* 326 */     ae86.setAaz002(aaz002);
/* 327 */     ae86.setAaz308(aaz308);
/* 328 */     IC01B ic01 = new IC01B();
/* 329 */     CopyIgnoreProperty.copy(ae86, ic01);
/* 330 */     ic01.setAaz340("AE87");
/* 331 */     AE87entity ae = new AE87entity();
/* 332 */     CopyIgnoreProperty.copy(ae86, ae);
/* 333 */     String baowen = "upFile;,110;#" + ae86.getLxhlx() + ";#" + getXuLieName(ae86.getLxhlx()) + ";#[HEAD]\n";
/* 334 */     HeadEntity he = new HeadEntity();
/* 335 */     he.setBaowenbanhao("01");
/* 336 */     he.setJilushu(1);
/* 337 */     he.setJiluzongshu(1);
/* 338 */     he.setGongneng(ae86.getLxhlx());
/* 339 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 340 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[AE87]\n";
/* 341 */     PingBaoWenTi<AE87entity> ping = new PingBaoWenTi();
/* 342 */     baowen = String.valueOf(baowen) + ping.ping(ae, "|") + "\n" + "[SITRBEND]";
/* 343 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 344 */     if (!tip.equals("鎴愬姛璋冪敤\n")) throw new AppException(tip); 
/* 345 */     SBPZ_AE87 ae86f = new SBPZ_AE87();
/* 346 */     CopyIgnoreProperty.copy(ae86, ae86f);
/* 347 */     HBSession sess = HBUtil.getHBSession();
/* 348 */     sess.save(ae86);
/* 349 */     sess.save(ae86f);
/* 350 */     sess.save(ic01);
/* 351 */     return tip;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfe\\util\DateFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
