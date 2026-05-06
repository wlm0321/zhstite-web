/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.WorkQuery1DTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.WorkQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ public class WorkQueyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public WorkQueryDTO personQuery(Long aac001, String aab003, String aab030, String workplace1, String aab020, String aab021, String aac004, String eab009, String aab019, String aac009, String cbsj, String cbsj_1, String tbsj, String tbsj_1, String aab001) throws AppException {
/*  22 */     List<WorkQuery1DTO> payFeeLst1 = new ArrayList<WorkQuery1DTO>();
/*  23 */     WorkQueryDTO dto = new WorkQueryDTO();
/*     */ 
/*     */ 
/*     */     
/*  27 */     if (workplace1.equals("1")) {
/*  28 */       String sql = "select distinct c.aab004 ,b.aab001,d.aac003 ,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae030 ,0 aae031,d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(a.aaz289,5001,1,5002,2,3) flag from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e   where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001 and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  36 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/*  37 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/*     */ 
/*     */       
/*  41 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/*  42 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/*  44 */       if (aab003 != null && !aab003.equals("")) {
/*  45 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/*  47 */       if (aab020 != null && !aab020.equals("")) {
/*  48 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/*  50 */       if (aab021 != null && !aab021.equals("")) {
/*  51 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/*  53 */       if (aac004 != null && !aac004.equals("")) {
/*  54 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/*  56 */       if (eab009 != null && !eab009.equals("")) {
/*  57 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/*  59 */       if (aab019 != null && !aab019.equals("")) {
/*  60 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/*  62 */       if (aac009 != null && !aac009.equals("")) {
/*  63 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/*  65 */       if (cbsj != null && !cbsj.trim().equals("")) {
/*  66 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/*  68 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/*  69 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/*  72 */       System.out.println(sql);
/*  73 */       HBSession sess = HBUtil.getHBSession();
/*  74 */       CommonQueryBS query = new CommonQueryBS();
/*  75 */       query.setConnection(sess.connection());
/*  76 */       query.setQuerySQL(sql);
/*  77 */       Vector<?> vector = query.query();
/*  78 */       Iterator<?> iterator = vector.iterator();
/*  79 */       while (iterator.hasNext()) {
/*  80 */         HashMap tmp = (HashMap)iterator.next();
/*  81 */         WorkQuery1DTO dto1 = new WorkQuery1DTO();
/*  82 */         CopyIgnoreProperty.copyHashMap(tmp, dto1);
/*  83 */         payFeeLst1.add(dto1);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  88 */       String sql_1 = "select  count(a.aac001) allperson,sum(decode(a.aaz289,5001,1,0)) townperson  ,sum(decode(a.aaz289,5002,1,0)) countryperson  from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e      where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001  and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */       
/*  91 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/*  92 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/*  94 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/*  95 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/*  97 */       if (aab003 != null && !aab003.equals("")) {
/*  98 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 100 */       if (aab020 != null && !aab020.equals("")) {
/* 101 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 103 */       if (aab021 != null && !aab021.equals("")) {
/* 104 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 106 */       if (aac004 != null && !aac004.equals("")) {
/* 107 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 109 */       if (eab009 != null && !eab009.equals("")) {
/* 110 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 112 */       if (aab019 != null && !aab019.equals("")) {
/* 113 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 115 */       if (aac009 != null && !aac009.equals("")) {
/* 116 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 118 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 119 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 121 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 122 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 125 */       System.out.println(sql_1);
/* 126 */       HBSession sess_1 = HBUtil.getHBSession();
/* 127 */       CommonQueryBS query_1 = new CommonQueryBS();
/* 128 */       query.setConnection(sess_1.connection());
/* 129 */       query.setQuerySQL(sql_1);
/* 130 */       Vector<?> vector_1 = query_1.query();
/* 131 */       Iterator<?> iterator_1 = vector_1.iterator();
/* 132 */       while (iterator.hasNext()) {
/* 133 */         HashMap tmp = (HashMap)iterator_1.next();
/* 134 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     if (workplace1.equals("2")) {
/* 143 */       String sql = "select distinct aab004,aab001,aac003,aae135,aac009,aae160,aac001,aae030,aae031,aac004,aac006,flag from (select distinct c.aab004,b.aab001,d.aac003,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(f.aae030),1,4)||'-'||substr(to_char(f.aae030),5,2) aae030,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae031, d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(a.aaz289,5001,1,5002,2,3) flag from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f    where  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157  and a.aae140='50' and a.aac001=d.aac001 and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001 ";
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 149 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 151 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 152 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 154 */       if (aab003 != null && !aab003.equals("")) {
/* 155 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 157 */       if (aab020 != null && !aab020.equals("")) {
/* 158 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 160 */       if (aab021 != null && !aab021.equals("")) {
/* 161 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 163 */       if (aac004 != null && !aac004.equals("")) {
/* 164 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 166 */       if (eab009 != null && !eab009.equals("")) {
/* 167 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 169 */       if (aab019 != null && !aab019.equals("")) {
/* 170 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 172 */       if (aac009 != null && !aac009.equals("")) {
/* 173 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 175 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 176 */         sql = String.valueOf(sql) + " and substr(to_char(f.aae030),1,4) || substr(to_char(f.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 178 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 179 */         sql = String.valueOf(sql) + " and substr(to_char(f.aae030),1,4) || substr(to_char(f.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 181 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 182 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 184 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 185 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 188 */       sql = String.valueOf(sql) + "union all ";
/*     */ 
/*     */       
/* 191 */       sql = String.valueOf(sql) + "select distinct c.aab004 ,b.aab001,d.aac003 ,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae030 ,substr(to_char(a.aae031),1,4)||'-'||substr(to_char(a.aae031),5,2) aae031  ,d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(aaz289,5001,1,5002,2,3) flag    " + 
/* 192 */         "from   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e " + 
/* 193 */         "where a.aaz001=b.aaz001 and b.aaz001=c.aaz001 and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50'  ";
/*     */ 
/*     */       
/* 196 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 197 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 199 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 200 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 202 */       if (aab003 != null && !aab003.equals("")) {
/* 203 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 205 */       if (aab030 != null && !aab030.equals("")) {
/* 206 */         sql = String.valueOf(sql) + " and b.aab030='" + aab030 + "'";
/*     */       }
/* 208 */       if (aab020 != null && !aab020.equals("")) {
/* 209 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 211 */       if (aab021 != null && !aab021.equals("")) {
/* 212 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 214 */       if (aac004 != null && !aac004.equals("")) {
/* 215 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 217 */       if (eab009 != null && !eab009.equals("")) {
/* 218 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 220 */       if (aab019 != null && !aab019.equals("")) {
/* 221 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 223 */       if (aac009 != null && !aac009.equals("")) {
/* 224 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 226 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 227 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 229 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 230 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 232 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 233 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae031),1,4) || substr(to_char(a.aae031),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 235 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 236 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae031),1,4) || substr(to_char(a.aae031),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 238 */       sql = String.valueOf(sql) + " ) ";
/* 239 */       System.out.println(sql);
/* 240 */       HBSession sess = HBUtil.getHBSession();
/* 241 */       CommonQueryBS query = new CommonQueryBS();
/* 242 */       query.setConnection(sess.connection());
/* 243 */       query.setQuerySQL(sql);
/* 244 */       Vector<?> vector = query.query();
/* 245 */       Iterator<?> iterator = vector.iterator();
/* 246 */       while (iterator.hasNext()) {
/* 247 */         HashMap tmp = (HashMap)iterator.next();
/* 248 */         WorkQuery1DTO dto1 = new WorkQuery1DTO();
/* 249 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 250 */         payFeeLst1.add(dto1);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 255 */       String sql_1 = "select count(a.aac001) allperson,sum(decode(a.aaz289,5001,1,0)) townperson  ,sum(decode(a.aaz289,5002,1,0)) countryperson  from (select  a.aac001,a.aaz289 from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f     where  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157   and a.aae140='50' and a.aac001=d.aac001 and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001     ";
/*     */       
/* 257 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 258 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 260 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 261 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 263 */       if (aab003 != null && !aab003.equals("")) {
/* 264 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 266 */       if (aab020 != null && !aab020.equals("")) {
/* 267 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 269 */       if (aab021 != null && !aab021.equals("")) {
/* 270 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 272 */       if (aac004 != null && !aac004.equals("")) {
/* 273 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 275 */       if (eab009 != null && !eab009.equals("")) {
/* 276 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 278 */       if (aab019 != null && !aab019.equals("")) {
/* 279 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 281 */       if (aac009 != null && !aac009.equals("")) {
/* 282 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 284 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 285 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 287 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 288 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 290 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 291 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 293 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 294 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 298 */       sql_1 = String.valueOf(sql_1) + "  union all    select  a.aac001  ,a.aaz289  from   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e \t\twhere a.aaz001=b.aaz001 and b.aaz001=c.aaz001   and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50'   ";
/*     */ 
/*     */       
/* 301 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 302 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 304 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 305 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 307 */       if (aab003 != null && !aab003.equals("")) {
/* 308 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 310 */       if (aab020 != null && !aab020.equals("")) {
/* 311 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 313 */       if (aab021 != null && !aab021.equals("")) {
/* 314 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 316 */       if (aac004 != null && !aac004.equals("")) {
/* 317 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 319 */       if (eab009 != null && !eab009.equals("")) {
/* 320 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 322 */       if (aab019 != null && !aab019.equals("")) {
/* 323 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 325 */       if (aac009 != null && !aac009.equals("")) {
/* 326 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 328 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 329 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 331 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 332 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 334 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 335 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 337 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 338 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 341 */       sql_1 = String.valueOf(sql_1) + " ) a ";
/* 342 */       System.out.println(sql_1);
/* 343 */       HBSession sess_1 = HBUtil.getHBSession();
/* 344 */       CommonQueryBS query_1 = new CommonQueryBS();
/* 345 */       query.setConnection(sess_1.connection());
/* 346 */       query.setQuerySQL(sql_1);
/* 347 */       Vector<?> vector_1 = query_1.query();
/* 348 */       Iterator<?> iterator_1 = vector_1.iterator();
/* 349 */       while (iterator.hasNext()) {
/* 350 */         HashMap tmp = (HashMap)iterator_1.next();
/* 351 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 357 */     if (workplace1.equals("3")) {
/* 358 */       String sql = " (  select distinct c.aab004 ,b.aab001,d.aac003 ,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae030 ,'0' aae031,d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(a.aaz289,5001,1,5002,2,3) flag from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e   where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001 and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 365 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 366 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 368 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 369 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 371 */       if (aab003 != null && !aab003.equals("")) {
/* 372 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 374 */       if (aab020 != null && !aab020.equals("")) {
/* 375 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 377 */       if (aab021 != null && !aab021.equals("")) {
/* 378 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 380 */       if (aac004 != null && !aac004.equals("")) {
/* 381 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 383 */       if (eab009 != null && !eab009.equals("")) {
/* 384 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 386 */       if (aab019 != null && !aab019.equals("")) {
/* 387 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 389 */       if (aac009 != null && !aac009.equals("")) {
/* 390 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 392 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 393 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 395 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 396 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 399 */       sql = String.valueOf(sql) + "  )   union all  (";
/*     */       
/* 401 */       sql = String.valueOf(sql) + "select distinct aab004,aab001,aac003,aae135,aac009,aae160,aac001,aae030,aae031,aac004,aac006,flag from (" + 
/* 402 */         "select distinct c.aab004,b.aab001,d.aac003,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(f.aae030),1,4)||'-'||substr(to_char(f.aae030),5,2) aae030,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae031, d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(a.aaz289,5001,1,5002,2,3) flag " + 
/* 403 */         "from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f    " + 
/* 404 */         "where  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157  and a.aae140='50' and a.aac001=d.aac001 and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001 ";
/*     */       
/* 406 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 407 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 409 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 410 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 412 */       if (aab003 != null && !aab003.equals("")) {
/* 413 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 415 */       if (aab020 != null && !aab020.equals("")) {
/* 416 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 418 */       if (aab021 != null && !aab021.equals("")) {
/* 419 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 421 */       if (aac004 != null && !aac004.equals("")) {
/* 422 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 424 */       if (eab009 != null && !eab009.equals("")) {
/* 425 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 427 */       if (aab019 != null && !aab019.equals("")) {
/* 428 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 430 */       if (aac009 != null && !aac009.equals("")) {
/* 431 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 433 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 434 */         sql = String.valueOf(sql) + " and substr(to_char(f.aae030),1,4) || substr(to_char(f.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 436 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 437 */         sql = String.valueOf(sql) + " and substr(to_char(f.aae030),1,4) || substr(to_char(f.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 439 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 440 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 442 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 443 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 446 */       sql = String.valueOf(sql) + "union all ";
/*     */ 
/*     */       
/* 449 */       sql = String.valueOf(sql) + "  select distinct c.aab004 ,b.aab001,d.aac003 ,d.aae135,d.aac009,e.aae160,a.aac001,substr(to_char(a.aae030),1,4)||'-'||substr(to_char(a.aae030),5,2) aae030 ,substr(to_char(a.aae031),1,4)||'-'||substr(to_char(a.aae031),5,2) aae031  ,d.aac004,substr(to_char(d.aac006),1,4)||'-'|| substr(to_char(d.aac006),5,2)  ||'-'||  substr(to_char(d.aac006),7,2) aac006,decode(aaz289,5001,1,5002,2,3) flag    " + 
/* 450 */         "from   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e " + 
/* 451 */         "where a.aaz001=b.aaz001 and b.aaz001=c.aaz001 and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50'  ";
/*     */ 
/*     */       
/* 454 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 455 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 457 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 458 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 460 */       if (aab003 != null && !aab003.equals("")) {
/* 461 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 463 */       if (aab030 != null && !aab030.equals("")) {
/* 464 */         sql = String.valueOf(sql) + " and b.aab030='" + aab030 + "'";
/*     */       }
/* 466 */       if (aab020 != null && !aab020.equals("")) {
/* 467 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 469 */       if (aab021 != null && !aab021.equals("")) {
/* 470 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 472 */       if (aac004 != null && !aac004.equals("")) {
/* 473 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 475 */       if (eab009 != null && !eab009.equals("")) {
/* 476 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 478 */       if (aab019 != null && !aab019.equals("")) {
/* 479 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 481 */       if (aac009 != null && !aac009.equals("")) {
/* 482 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 484 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 485 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 487 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 488 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 490 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 491 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae031),1,4) || substr(to_char(a.aae031),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 493 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 494 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae031),1,4) || substr(to_char(a.aae031),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 496 */       sql = String.valueOf(sql) + " ) )";
/*     */       
/* 498 */       System.out.println(sql);
/* 499 */       HBSession sess = HBUtil.getHBSession();
/* 500 */       CommonQueryBS query = new CommonQueryBS();
/* 501 */       query.setConnection(sess.connection());
/* 502 */       query.setQuerySQL(sql);
/* 503 */       Vector<?> vector = query.query();
/* 504 */       Iterator<?> iterator = vector.iterator();
/* 505 */       while (iterator.hasNext()) {
/* 506 */         HashMap tmp = (HashMap)iterator.next();
/* 507 */         WorkQuery1DTO dto1 = new WorkQuery1DTO();
/* 508 */         CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 509 */         payFeeLst1.add(dto1);
/*     */       } 
/*     */ 
/*     */       
/* 513 */       String sql_1 = " select count(k.aac001) allperson,sum(decode(k.aaz289,5001,1,0)) townperson  ,sum(decode(k.aaz289,5002,1,0)) countryperson  from ( ( select  a.aac001  ,a.aaz289  from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e    where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001 and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */       
/* 516 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 517 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 519 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 520 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 522 */       if (aab003 != null && !aab003.equals("")) {
/* 523 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 525 */       if (aab020 != null && !aab020.equals("")) {
/* 526 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 528 */       if (aab021 != null && !aab021.equals("")) {
/* 529 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 531 */       if (aac004 != null && !aac004.equals("")) {
/* 532 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 534 */       if (eab009 != null && !eab009.equals("")) {
/* 535 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 537 */       if (aab019 != null && !aab019.equals("")) {
/* 538 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 540 */       if (aac009 != null && !aac009.equals("")) {
/* 541 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 543 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 544 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 546 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 547 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 549 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 550 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 552 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 553 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 557 */       sql_1 = String.valueOf(sql_1) + "    )   union all  (  select  a.aac001  ,a.aaz289 \tfrom ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f    \twhere  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157  and a.aae140='50' and a.aac001=d.aac001  and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001 ";
/*     */ 
/*     */       
/* 560 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 561 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 563 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 564 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 566 */       if (aab003 != null && !aab003.equals("")) {
/* 567 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 569 */       if (aab020 != null && !aab020.equals("")) {
/* 570 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 572 */       if (aab021 != null && !aab021.equals("")) {
/* 573 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 575 */       if (aac004 != null && !aac004.equals("")) {
/* 576 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 578 */       if (eab009 != null && !eab009.equals("")) {
/* 579 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 581 */       if (aab019 != null && !aab019.equals("")) {
/* 582 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 584 */       if (aac009 != null && !aac009.equals("")) {
/* 585 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 587 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 588 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 590 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 591 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 593 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 594 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 596 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 597 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 603 */       sql_1 = String.valueOf(sql_1) + "union all \t  select  a.aac001  ,a.aaz289 \tfrom   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e \twhere a.aaz001=b.aaz001 and b.aaz001=c.aaz001 and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50' ";
/*     */ 
/*     */ 
/*     */       
/* 607 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 608 */         sql_1 = String.valueOf(sql_1) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 610 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 611 */         sql_1 = String.valueOf(sql_1) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 613 */       if (aab003 != null && !aab003.equals("")) {
/* 614 */         sql_1 = String.valueOf(sql_1) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 616 */       if (aab020 != null && !aab020.equals("")) {
/* 617 */         sql_1 = String.valueOf(sql_1) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 619 */       if (aab021 != null && !aab021.equals("")) {
/* 620 */         sql_1 = String.valueOf(sql_1) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 622 */       if (aac004 != null && !aac004.equals("")) {
/* 623 */         sql_1 = String.valueOf(sql_1) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 625 */       if (eab009 != null && !eab009.equals("")) {
/* 626 */         sql_1 = String.valueOf(sql_1) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 628 */       if (aab019 != null && !aab019.equals("")) {
/* 629 */         sql_1 = String.valueOf(sql_1) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 631 */       if (aac009 != null && !aac009.equals("")) {
/* 632 */         sql_1 = String.valueOf(sql_1) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 634 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 635 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 637 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 638 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 640 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 641 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 643 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 644 */         sql_1 = String.valueOf(sql_1) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 648 */       sql_1 = String.valueOf(sql_1) + "   )   )  k";
/*     */       
/* 650 */       System.out.println(sql_1);
/* 651 */       HBSession sess_1 = HBUtil.getHBSession();
/* 652 */       CommonQueryBS query_1 = new CommonQueryBS();
/* 653 */       query.setConnection(sess_1.connection());
/* 654 */       query.setQuerySQL(sql_1);
/* 655 */       Vector<?> vector_1 = query_1.query();
/* 656 */       Iterator<?> iterator_1 = vector_1.iterator();
/* 657 */       while (iterator.hasNext()) {
/* 658 */         HashMap tmp = (HashMap)iterator_1.next();
/* 659 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */     
/* 663 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WorkQueryDTO CountQuery(Long aac001, String aab003, String aab030, String workplace1, String aab020, String aab021, String aac004, String eab009, String aab019, String aac009, String cbsj, String cbsj_1, String tbsj, String tbsj_1, String aab001) throws AppException {
/* 670 */     WorkQueryDTO dto = new WorkQueryDTO();
/*     */ 
/*     */     
/* 673 */     if (workplace1.equals("1")) {
/* 674 */       String sql = "select  count(a.aac001) allperson,sum(decode(a.aaz289,5001,1,0)) townperson  ,sum(decode(a.aaz289,5002,1,0)) countryperson  from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e      where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001  and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */       
/* 677 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 678 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 680 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 681 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 683 */       if (aab003 != null && !aab003.equals("")) {
/* 684 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 686 */       if (aab020 != null && !aab020.equals("")) {
/* 687 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 689 */       if (aab021 != null && !aab021.equals("")) {
/* 690 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 692 */       if (aac004 != null && !aac004.equals("")) {
/* 693 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 695 */       if (eab009 != null && !eab009.equals("")) {
/* 696 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 698 */       if (aab019 != null && !aab019.equals("")) {
/* 699 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 701 */       if (aac009 != null && !aac009.equals("")) {
/* 702 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 704 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 705 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 707 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 708 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */       
/* 711 */       System.out.println(sql);
/* 712 */       HBSession sess = HBUtil.getHBSession();
/* 713 */       CommonQueryBS query = new CommonQueryBS();
/* 714 */       query.setConnection(sess.connection());
/* 715 */       query.setQuerySQL(sql);
/* 716 */       Vector<?> vector = query.query();
/* 717 */       Iterator<?> iterator = vector.iterator();
/* 718 */       while (iterator.hasNext()) {
/* 719 */         HashMap tmp = (HashMap)iterator.next();
/* 720 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 726 */     if (workplace1.equals("2")) {
/* 727 */       String sql = "select count(a.aac001) allperson,sum(decode(a.aaz289,5001,1,0)) townperson  ,sum(decode(a.aaz289,5002,1,0)) countryperson  from (select  a.aac001,a.aaz289 from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f     where  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157   and a.aae140='50' and a.aac001=d.aac001 and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001     ";
/*     */       
/* 729 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 730 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 732 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 733 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 735 */       if (aab003 != null && !aab003.equals("")) {
/* 736 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 738 */       if (aab020 != null && !aab020.equals("")) {
/* 739 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 741 */       if (aab021 != null && !aab021.equals("")) {
/* 742 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 744 */       if (aac004 != null && !aac004.equals("")) {
/* 745 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 747 */       if (eab009 != null && !eab009.equals("")) {
/* 748 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 750 */       if (aab019 != null && !aab019.equals("")) {
/* 751 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 753 */       if (aac009 != null && !aac009.equals("")) {
/* 754 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 756 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 757 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 759 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 760 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 762 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 763 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 765 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 766 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 770 */       sql = String.valueOf(sql) + "  union all    select  a.aac001  ,a.aaz289  from   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e \t\twhere a.aaz001=b.aaz001 and b.aaz001=c.aaz001   and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50'   ";
/*     */ 
/*     */       
/* 773 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 774 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 776 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 777 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 779 */       if (aab003 != null && !aab003.equals("")) {
/* 780 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 782 */       if (aab020 != null && !aab020.equals("")) {
/* 783 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 785 */       if (aab021 != null && !aab021.equals("")) {
/* 786 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 788 */       if (aac004 != null && !aac004.equals("")) {
/* 789 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 791 */       if (eab009 != null && !eab009.equals("")) {
/* 792 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 794 */       if (aab019 != null && !aab019.equals("")) {
/* 795 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 797 */       if (aac009 != null && !aac009.equals("")) {
/* 798 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 800 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 801 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 803 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 804 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 806 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 807 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 809 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 810 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 814 */       sql = String.valueOf(sql) + " ) a ";
/*     */       
/* 816 */       System.out.println(sql);
/* 817 */       HBSession sess = HBUtil.getHBSession();
/* 818 */       CommonQueryBS query = new CommonQueryBS();
/* 819 */       query.setConnection(sess.connection());
/* 820 */       query.setQuerySQL(sql);
/* 821 */       Vector<?> vector = query.query();
/* 822 */       Iterator<?> iterator = vector.iterator();
/* 823 */       while (iterator.hasNext()) {
/* 824 */         HashMap tmp = (HashMap)iterator.next();
/* 825 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 831 */     if (workplace1.equals("3")) {
/* 832 */       String sql = " select count(k.aac001) allperson,sum(decode(k.aaz289,5001,1,0)) townperson  ,sum(decode(k.aaz289,5002,1,0)) countryperson  from ( ( select  a.aac001  ,a.aaz289  from ac20 a,ab01 b,ae10 c,ac01 d,ac05 e    where a.aaz159=e.aaz159(+)  and a.aaz001=b.aaz001 and a.aac031='1' and a.aae140='50'  and d.aac001=a.aac001 and a.aac001= d.aac001 and b.aaz001=c.aaz001";
/*     */ 
/*     */       
/* 835 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 836 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 838 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 839 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 841 */       if (aab003 != null && !aab003.equals("")) {
/* 842 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 844 */       if (aab020 != null && !aab020.equals("")) {
/* 845 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 847 */       if (aab021 != null && !aab021.equals("")) {
/* 848 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 850 */       if (aac004 != null && !aac004.equals("")) {
/* 851 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 853 */       if (eab009 != null && !eab009.equals("")) {
/* 854 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 856 */       if (aab019 != null && !aab019.equals("")) {
/* 857 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 859 */       if (aac009 != null && !aac009.equals("")) {
/* 860 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 862 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 863 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 865 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 866 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 868 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 869 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 871 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 872 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 876 */       sql = String.valueOf(sql) + "    )   union all  (  select  a.aac001  ,a.aaz289 \tfrom ac20 a,ab01 b,ae10 c,ac01 d,ac05 e , ea31 f    \twhere  a.aaz001=b.aaz001 and a.aac031='3' and a.aaz157=f.aaz157  and a.aae140='50' and a.aac001=d.aac001  and b.aaz001=c.aaz001 and a.aaz159=e.aaz159(+)  and f.aac001 = a.aac001 ";
/*     */ 
/*     */       
/* 879 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 880 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 882 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 883 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 885 */       if (aab003 != null && !aab003.equals("")) {
/* 886 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 888 */       if (aab020 != null && !aab020.equals("")) {
/* 889 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 891 */       if (aab021 != null && !aab021.equals("")) {
/* 892 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 894 */       if (aac004 != null && !aac004.equals("")) {
/* 895 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 897 */       if (eab009 != null && !eab009.equals("")) {
/* 898 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 900 */       if (aab019 != null && !aab019.equals("")) {
/* 901 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 903 */       if (aac009 != null && !aac009.equals("")) {
/* 904 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 906 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 907 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 909 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 910 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 912 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 913 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 915 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 916 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 922 */       sql = String.valueOf(sql) + "union all \t  select  a.aac001  ,a.aaz289 \tfrom   ea31 a ,ab01 b,ae10 c,ac01 d,ac05 e \twhere a.aaz001=b.aaz001 and b.aaz001=c.aaz001 and a.aac001=d.aac001 and a.aaz159=e.aaz159(+) and a.aae140='50' ";
/*     */ 
/*     */ 
/*     */       
/* 926 */       if (aab001 != null && !aab001.equals("") && !aab001.equals("0")) {
/* 927 */         sql = String.valueOf(sql) + "  and b.aab001='" + aab001 + "'";
/*     */       }
/* 929 */       if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 930 */         sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */       }
/* 932 */       if (aab003 != null && !aab003.equals("")) {
/* 933 */         sql = String.valueOf(sql) + " and c.aab003='" + aab003 + "'";
/*     */       }
/* 935 */       if (aab020 != null && !aab020.equals("")) {
/* 936 */         sql = String.valueOf(sql) + " and b.aab020='" + aab020 + "'";
/*     */       }
/* 938 */       if (aab021 != null && !aab021.equals("")) {
/* 939 */         sql = String.valueOf(sql) + " and b.aab021='" + aab021 + "'";
/*     */       }
/* 941 */       if (aac004 != null && !aac004.equals("")) {
/* 942 */         sql = String.valueOf(sql) + " and d.aac004='" + aac004 + "'";
/*     */       }
/* 944 */       if (eab009 != null && !eab009.equals("")) {
/* 945 */         sql = String.valueOf(sql) + " and b.eab009='" + eab009 + "'";
/*     */       }
/* 947 */       if (aab019 != null && !aab019.equals("")) {
/* 948 */         sql = String.valueOf(sql) + " and b.aab019='" + aab019 + "'";
/*     */       }
/* 950 */       if (aac009 != null && !aac009.equals("")) {
/* 951 */         sql = String.valueOf(sql) + " and d.aac009='" + aac009 + "'";
/*     */       }
/* 953 */       if (cbsj != null && !cbsj.trim().equals("")) {
/* 954 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(cbsj.substring(0, 4)) + cbsj.substring(5, 7)) + "'";
/*     */       }
/* 956 */       if (cbsj_1 != null && !cbsj_1.trim().equals("")) {
/* 957 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(cbsj_1.substring(0, 4)) + cbsj_1.substring(5, 7)) + "'";
/*     */       }
/* 959 */       if (tbsj != null && !tbsj.trim().equals("")) {
/* 960 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) >='" + Long.valueOf(String.valueOf(tbsj.substring(0, 4)) + tbsj.substring(5, 7)) + "'";
/*     */       }
/* 962 */       if (tbsj_1 != null && !tbsj_1.trim().equals("")) {
/* 963 */         sql = String.valueOf(sql) + " and substr(to_char(a.aae030),1,4) || substr(to_char(a.aae030),5,2) <='" + Long.valueOf(String.valueOf(tbsj_1.substring(0, 4)) + tbsj_1.substring(5, 7)) + "'";
/*     */       }
/*     */ 
/*     */       
/* 967 */       sql = String.valueOf(sql) + "   )   )  k";
/*     */       
/* 969 */       System.out.println(sql);
/* 970 */       HBSession sess = HBUtil.getHBSession();
/* 971 */       CommonQueryBS query = new CommonQueryBS();
/* 972 */       query.setConnection(sess.connection());
/* 973 */       query.setQuerySQL(sql);
/* 974 */       Vector<?> vector = query.query();
/* 975 */       Iterator<?> iterator = vector.iterator();
/* 976 */       while (iterator.hasNext()) {
/* 977 */         HashMap tmp = (HashMap)iterator.next();
/* 978 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     } 
/*     */     
/* 982 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\WorkQueyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
