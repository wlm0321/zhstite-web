/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.Date;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public final class DateUtil
/*     */   extends DateUtil
/*     */ {
/*     */   public static final String COMPACT_DATE_FORMAT = "yyyyMMdd";
/*     */   public static final String NORMAL_DATE_FORMAT = "yyyy-MM-dd";
/*     */   public static final String NORMAL_DATE_FORMAT_NEW = "yyyy-MM-dd HH:mm:ss";
/*     */   
/*     */   public static Long strDateToNum(String strDate) throws AppException {
/*  46 */     if (strDate == null) {
/*  47 */       return null;
/*     */     }
/*  49 */     String[] date = (String[])null;
/*  50 */     String newDate = "";
/*  51 */     if (strDate.indexOf("-") >= 0) {
/*     */       
/*  53 */       date = strDate.split("-");
/*  54 */       for (int i = 0; i < date.length; i++) {
/*  55 */         newDate = String.valueOf(newDate) + date[i];
/*     */       }
/*  57 */       return Long.valueOf(Long.parseLong(newDate));
/*     */     } 
/*     */     
/*  60 */     return Long.valueOf(Long.parseLong(strDate));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long strDateToNum1(String strDate) throws AppException {
/*  70 */     if (strDate == null) {
/*  71 */       return null;
/*     */     }
/*  73 */     String[] date = (String[])null;
/*  74 */     String newDate = "";
/*  75 */     if (strDate.indexOf("-") >= 0) {
/*     */       
/*  77 */       date = strDate.split("-");
/*  78 */       for (int i = 0; i < date.length; i++) {
/*  79 */         if (date[i].length() == 1) {
/*  80 */           newDate = String.valueOf(newDate) + "0" + date[i];
/*     */         } else {
/*  82 */           newDate = String.valueOf(newDate) + date[i];
/*     */         } 
/*     */       } 
/*  85 */       return Long.valueOf(Long.parseLong(newDate));
/*     */     } 
/*     */     
/*  88 */     return Long.valueOf(Long.parseLong(strDate));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String numDateToStr(Long numDate) {
/*  97 */     if (numDate == null) {
/*  98 */       return null;
/*     */     }
/* 100 */     String strDate = null;
/* 101 */     strDate = String.valueOf(numDate.toString().substring(0, 4)) + "-" + numDate.toString().substring(4, 6) + "-" + 
/* 102 */       numDate.toString().substring(6, 8);
/* 103 */     return strDate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long sysDateToNum() throws AppException {
/* 113 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 114 */     return strDateToNum(sdf.format(HBUtil.getSysdate()));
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
/*     */   public static Date stringToDate(String str, String format) throws AppException {
/* 126 */     SimpleDateFormat sdf = new SimpleDateFormat(format);
/*     */     try {
/* 128 */       return sdf.parse(str);
/* 129 */     } catch (ParseException e) {
/* 130 */       throw new AppException("瑙ｆ瀽鏃ユ湡瀛楃涓叉椂鍑洪敊锛?);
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
/*     */   public static String dateToString(Date date, String format) {
/* 142 */     SimpleDateFormat sdf = new SimpleDateFormat(format);
/* 143 */     return sdf.format(date);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date compactStringToDate(String str) throws AppException {
/* 154 */     return stringToDate(str, "yyyyMMdd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String dateToCompactString(Date date) {
/* 164 */     return dateToString(date, "yyyyMMdd");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String dateToNormalString(Date date) {
/* 174 */     return dateToString(date, "yyyy-MM-dd");
/*     */   }
/*     */   
/*     */   public static String dateToNormalStringNew(Date date) {
/* 178 */     return dateToString(date, "yyyy-MM-dd HH:mm:ss");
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
/*     */   public static String compactStringDateToNormal(String str) throws AppException {
/* 191 */     return dateToNormalString(compactStringToDate(str));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getDaysBetween(Date date_str, Date date_end) throws AppException {
/* 202 */     Calendar d1 = Calendar.getInstance();
/* 203 */     Calendar d2 = Calendar.getInstance();
/* 204 */     d1.setTime(date_str);
/* 205 */     d2.setTime(date_end);
/* 206 */     if (d1.after(d2)) {
/* 207 */       throw new AppException("璧峰鏃ユ湡灏忎簬缁堟鏃ユ湡!");
/*     */     }
/* 209 */     int days = d2.get(6) - 
/* 210 */       d1.get(6);
/* 211 */     int y2 = d2.get(1);
/* 212 */     if (d1.get(1) != y2) {
/* 213 */       d1 = (Calendar)d1.clone();
/*     */       do {
/* 215 */         days += d1.getActualMaximum(6);
/* 216 */         d1.add(1, 1);
/* 217 */       } while (d1.get(1) != y2);
/*     */     } 
/* 219 */     return days;
/*     */   }
/*     */   public static int getDaysBetween_SQL(Date date_str, Date date_end) throws AppException {
/* 222 */     String sDate1 = dateToString(date_str, "YYYY-MM-DD");
/* 223 */     String sDate2 = dateToString(date_end, "YYYY-MM-DD");
/* 224 */     HBSession sess = HBUtil.getHBSession();
/* 225 */     String hql = "select to_date(:sDate2,'yyyy-mm-dd') -to_date(:sDate1,'yyyy-mm-dd') from dual";
/* 226 */     SQLQuery sQLQuery = sess.createSQLQuery(hql);
/* 227 */     sQLQuery.setString("sDate2", sDate2);
/* 228 */     sQLQuery.setString("sDate1", sDate1);
/* 229 */     Long days = Long.valueOf(sQLQuery.list().get(0).toString());
/*     */     
/* 231 */     return days.intValue();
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
/*     */   public static Date addDays(Date date, int days) throws AppException {
/* 243 */     Calendar calendar = Calendar.getInstance();
/* 244 */     calendar.setTime(date);
/* 245 */     int days1 = calendar.get(6);
/* 246 */     calendar.set(6, days1 + days);
/* 247 */     return calendar.getTime();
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
/*     */   public static Date addDays(String str, String format, int days) throws AppException {
/* 260 */     Calendar calendar = Calendar.getInstance();
/* 261 */     Date date = stringToDate(str, format);
/* 262 */     calendar.setTime(date);
/* 263 */     int days1 = calendar.get(6);
/* 264 */     calendar.set(6, days1 + days);
/* 265 */     return calendar.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date getSqlDate(Date date) throws AppException {
/* 276 */     Date sqlDate = new Date(date.getTime());
/* 277 */     return sqlDate;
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
/*     */   public static Long addMonths(SysCal syscal, int add, int flag) throws AppException {
/* 290 */     int ym = 0;
/* 291 */     switch (flag) { case 1:
/* 292 */         ym = syscal.getBjym().intValue(); break;
/*     */       case 2:
/* 294 */         ym = syscal.getPjym().intValue(); break;
/*     */       case 3:
/* 296 */         ym = syscal.getOpym().intValue(); break;
/*     */       case 4:
/* 298 */         ym = syscal.getPyym().intValue(); break; }
/*     */     
/* 300 */     return Long.valueOf(addMonths(ym, add));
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
/*     */   public static int monthsBetween_L(Long max_hd, Long min_hd) throws AppException {
/* 312 */     String sql = "select months_between(to_date('" + max_hd + "','YYYYMM'),to_date('" + min_hd + "','YYYYMM')) as months from dual";
/* 313 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 314 */     int months = 0;
/* 315 */     if (hmLst.size() > 0) {
/* 316 */       HashMap hp = hmLst.get(0);
/* 317 */       months = Integer.parseInt((String)hp.get("months"));
/*     */     } 
/* 319 */     return months;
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
/*     */   public static int monthsBetween_D(Long max_d, Long min_d) throws AppException {
/* 331 */     String sql = "select floor(months_between(to_date('" + max_d + "','YYYYMMdd'),to_date('" + min_d + "','YYYYMMdd'))) as months from dual";
/* 332 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 333 */     int months = 0;
/* 334 */     if (hmLst.size() > 0) {
/* 335 */       HashMap hp = hmLst.get(0);
/* 336 */       months = Integer.parseInt((String)hp.get("months"));
/*     */     } 
/* 338 */     return months;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Long getYmdByYm(Long ym) throws AppException {
/* 349 */     String sql = "select to_char(last_day(to_date(" + ym.toString() + ",'yyyymm')),'yyyymmdd') as ymd from dual";
/* 350 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 351 */     Long ymd = null;
/* 352 */     if (hmLst.size() > 0) {
/* 353 */       HashMap hp = hmLst.get(0);
/* 354 */       ymd = Long.valueOf((String)hp.get("ymd"));
/*     */     } 
/* 356 */     return ymd;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\DateUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
