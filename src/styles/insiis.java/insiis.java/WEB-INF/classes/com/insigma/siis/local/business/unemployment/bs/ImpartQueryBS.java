/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.ImpartQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImpartQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ImpartQueryDTO> personQuery(Long aac001, String eab036, String aac004, Long num, String aac011, String aac005, String aac033, String aac006, String aac006_1, String ejc016, Long aae002, Long aae002_1, String aae116, String ajc090, String ajc090_1) throws AppException {
/*  22 */     List<ImpartQueryDTO> payFeeLst = new ArrayList<ImpartQueryDTO>();
/*  23 */     String sql = "select distinct  a.aac001,c.ejc001,substr(to_char(c.aae002),1,4)||'-'||substr(to_char(c.aae002),5,2) aae002,b.aae135,b.aac003,b.aac004 , c.eae007,c.eae008,c.ajc151,c.ajc076,(c.ajc151+c.ajc076) hz, decode(nvl(c.eae008,0),0,c.eae008,Months_between(Add_months(to_date(c.eae008,'yyyy-mm'),1),to_date(c.eae007,'yyyy-mm')  ) )  hjlq , a.aae116 ,c.eab036  from ac60 a ,ac01 b,jcb1 c,jca4 d,jc20 e where a.aac001=b.aac001 and   b.aac001=c.aac001   and a.eae003='50' and c.aae002=d.aae002  and e.aac001=a.aac001 and e.ejc001=c.ejc001";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  31 */     if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/*  32 */       sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */     }
/*  34 */     if (eab036 != null && !eab036.trim().equals("")) {
/*  35 */       sql = String.valueOf(sql) + " and c.eab036='" + eab036 + "'";
/*     */     }
/*  37 */     if (aac004 != null && !aac004.trim().equals("")) {
/*  38 */       sql = String.valueOf(sql) + " and b.aac004='" + aac004 + "'";
/*     */     }
/*  40 */     if (aac011 != null && !aac011.trim().equals("")) {
/*  41 */       sql = String.valueOf(sql) + " and e.aac011='" + aac011 + "'";
/*     */     }
/*     */     
/*  44 */     if (aac033 != null && !aac033.trim().equals("")) {
/*  45 */       sql = String.valueOf(sql) + " and e.aac033='" + aac033 + "'";
/*     */     }
/*  47 */     if (aac006 != null && !aac006.trim().equals("")) {
/*  48 */       sql = String.valueOf(sql) + " and b.aac006>='" + Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7) + aac006.substring(8, 10)) + "'";
/*     */     }
/*  50 */     if (aac006_1 != null && !aac006_1.trim().equals("")) {
/*  51 */       sql = String.valueOf(sql) + " and b.aac006<='" + Long.valueOf(String.valueOf(aac006_1.substring(0, 4)) + aac006_1.substring(5, 7) + aac006_1.substring(8, 10)) + "'";
/*     */     }
/*  53 */     if (ajc090 != null && !ajc090.trim().equals("")) {
/*  54 */       sql = String.valueOf(sql) + " and  to_char(c.ajc090,'YYYY-MM-dd')>='" + ajc090 + "'";
/*     */     }
/*  56 */     if (ajc090_1 != null && !ajc090_1.trim().equals("")) {
/*  57 */       sql = String.valueOf(sql) + " and  to_char(c.ajc090,'YYYY-MM-dd')<='" + ajc090_1 + "'";
/*     */     }
/*  59 */     if (num != null && !num.equals("") && num.longValue() != 0L) {
/*  60 */       sql = String.valueOf(sql) + " and  decode(nvl(c.eae007,0),0,c.eae007,decode(nvl(c.eae008,0),0,c.eae008, Months_between(Add_months(to_date(c.eae008,'yyyy-mm'),1),to_date(c.eae007,'yyyymm')  )   )) = '" + num + "'";
/*     */     }
/*     */     
/*  63 */     if (ejc016 != null && !ejc016.trim().equals("")) {
/*  64 */       sql = String.valueOf(sql) + " and d.ejc016='" + ejc016 + "'";
/*     */     }
/*     */     
/*  67 */     if (aae116 != null && !aae116.trim().equals("")) {
/*  68 */       sql = String.valueOf(sql) + " and a.aae116='" + aae116 + "'";
/*     */     }
/*  70 */     if (aae002 != null) {
/*  71 */       sql = String.valueOf(sql) + " and  c.aae002>=" + aae002 + " ";
/*     */     }
/*  73 */     if (aae002_1 != null) {
/*  74 */       sql = String.valueOf(sql) + " and c.aae002<= " + aae002_1 + " ";
/*     */     }
/*     */     
/*  77 */     sql = String.valueOf(sql) + " order by  c.ejc001";
/*  78 */     System.out.println(sql);
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     CommonQueryBS query = new CommonQueryBS();
/*  81 */     query.setConnection(sess.connection());
/*  82 */     query.setQuerySQL(sql);
/*  83 */     Vector<?> vector = query.query();
/*  84 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  86 */     while (iterator.hasNext()) {
/*  87 */       HashMap tmp = (HashMap)iterator.next();
/*  88 */       ImpartQueryDTO dto = new ImpartQueryDTO();
/*  89 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  90 */       payFeeLst.add(dto);
/*     */     } 
/*  92 */     return payFeeLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CountQuery(Long aac001, String eab036, String aac004, Long num, String aac011, String aac005, String aac033, String aac006, String aac006_1, String ejc016, Long aae002, Long aae002_1, String aae116, String ajc090, String ajc090_1) throws AppException {
/*  99 */     String sql = " select count(1) cunt  from  (select distinct  a.aac001,c.ejc001,substr(to_char(c.aae002),1,4)||'-'||substr(to_char(c.aae002),5,2) aae002,b.aae135,b.aac003,b.aac004 , c.eae007,c.eae008,c.ajc151,c.ajc076,(c.ajc151+c.ajc076) hz, decode(nvl(c.eae008,0),0,c.eae008,Months_between(Add_months(to_date(c.eae008,'yyyy-mm'),1),to_date(c.eae007,'yyyy-mm')  ) )  hjlq , a.aae116 ,c.eab036  from ac60 a ,ac01 b,jcb1 c,jca4 d,jc20 e where a.aac001=b.aac001 and   b.aac001=c.aac001   and a.eae003='50' and c.aae002=d.aae002  and e.aac001=a.aac001 and e.ejc001=c.ejc001 ";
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
/* 110 */     if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 111 */       sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */     }
/* 113 */     if (eab036 != null && !eab036.trim().equals("")) {
/* 114 */       sql = String.valueOf(sql) + " and c.eab036='" + eab036 + "'";
/*     */     }
/* 116 */     if (aac004 != null && !aac004.trim().equals("")) {
/* 117 */       sql = String.valueOf(sql) + " and b.aac004='" + aac004 + "'";
/*     */     }
/* 119 */     if (aac011 != null && !aac011.trim().equals("")) {
/* 120 */       sql = String.valueOf(sql) + " and e.aac011='" + aac011 + "'";
/*     */     }
/*     */     
/* 123 */     if (aac033 != null && !aac033.trim().equals("")) {
/* 124 */       sql = String.valueOf(sql) + " and e.aac033='" + aac033 + "'";
/*     */     }
/* 126 */     if (aac006 != null && !aac006.trim().equals("")) {
/* 127 */       sql = String.valueOf(sql) + " and b.aac006>='" + Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7) + aac006.substring(8, 10)) + "'";
/*     */     }
/* 129 */     if (aac006_1 != null && !aac006_1.trim().equals("")) {
/* 130 */       sql = String.valueOf(sql) + " and b.aac006<='" + Long.valueOf(String.valueOf(aac006_1.substring(0, 4)) + aac006_1.substring(5, 7) + aac006_1.substring(8, 10)) + "'";
/*     */     }
/* 132 */     if (ajc090 != null && !ajc090.trim().equals("")) {
/* 133 */       sql = String.valueOf(sql) + " and  to_char(c.ajc090,'YYYY-MM-dd')>='" + ajc090 + "'";
/*     */     }
/* 135 */     if (ajc090_1 != null && !ajc090_1.trim().equals("")) {
/* 136 */       sql = String.valueOf(sql) + " and  to_char(c.ajc090,'YYYY-MM-dd')<='" + ajc090_1 + "'";
/*     */     }
/* 138 */     if (num != null && !num.equals("") && num.longValue() != 0L) {
/* 139 */       sql = String.valueOf(sql) + " and  decode(nvl(c.eae007,0),0,c.eae007,decode(nvl(c.eae008,0),0,c.eae008, Months_between(Add_months(to_date(c.eae008,'yyyy-mm'),1),to_date(c.eae007,'yyyymm')  )   )) = '" + num + "'";
/*     */     }
/*     */     
/* 142 */     if (ejc016 != null && !ejc016.trim().equals("")) {
/* 143 */       sql = String.valueOf(sql) + " and d.ejc016='" + ejc016 + "'";
/*     */     }
/*     */     
/* 146 */     if (aae116 != null && !aae116.trim().equals("")) {
/* 147 */       sql = String.valueOf(sql) + " and a.aae116='" + aae116 + "'";
/*     */     }
/* 149 */     if (aae002 != null) {
/* 150 */       sql = String.valueOf(sql) + " and  c.aae002>=" + aae002 + " ";
/*     */     }
/* 152 */     if (aae002_1 != null) {
/* 153 */       sql = String.valueOf(sql) + " and c.aae002<= " + aae002_1 + " ";
/*     */     }
/*     */     
/* 156 */     sql = String.valueOf(sql) + " order by  c.ejc001  )";
/* 157 */     System.out.println(sql);
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     CommonQueryBS query = new CommonQueryBS();
/* 160 */     query.setConnection(sess.connection());
/* 161 */     query.setQuerySQL(sql);
/* 162 */     Vector<?> vector = query.query();
/* 163 */     Iterator<?> iterator = vector.iterator();
/* 164 */     Long count_1 = new Long(0L);
/* 165 */     while (iterator.hasNext()) {
/* 166 */       HashMap tmp = (HashMap)iterator.next();
/* 167 */       String aa = (String)tmp.get("cunt");
/* 168 */       count_1 = Long.valueOf(aa);
/*     */     } 
/* 170 */     System.out.println(count_1);
/* 171 */     return count_1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\ImpartQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
