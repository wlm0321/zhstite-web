/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.PersonQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PersonQueryDTO> personQuery(Long aac001, String ajc093, String eab036, String aac004, String aac011, String aac005, String aac033, String aab004, String aac006, String aac006_1, Long num, String ajc090, String ajc090_1, String ejc004) throws AppException {
/*  27 */     List<PersonQueryDTO> payFeeLst = new ArrayList<PersonQueryDTO>();
/*     */     
/*  29 */     String sql = "select  d.ejc001 ejc001,a.aac003 aac003 ,a.aac004 aac004 , a.aae135 aae135 ,a.aac006 aac006 ,e.aab004 aab004 ,c.ejc006 ejc006 ,c.ajc092 ajc092 ,c.ajc093 ajc093 ,c.ejc004 ejc004,d.ajc097 ajc097 ,d.ajc059 ajc059 ,decode(nvl(d.eae007,0),0,d.eae007,decode(nvl(d.eae008,0),0,d.eae008,Months_between(Add_months(to_date(d.eae008,'yyyy-mm'),1),to_date(d.eae007,'yyyy-mm')  ) ))  HJLQ,d.ajc151 + d.ajc076 hz,d.eae007 eae007 ,d.eae008 eae008,c.aac011 aac011 ,c.aac005 aac005 ,c.aac033 aac033 ,d.aae005 aae005 ,d.aae006 aae006 ,d.eab036 eab036 ,c.aae013 aae013   from ac01 a  ,jc20 c ,jc22 d,ae10 e ,ae02 f  where  d.ejc001=c.ejc001  and a.aac001=c.aac001 and c.aaz002= f.aaz002 and c.aae002>201007  and f.aaa121='J10001'and d.aac001=c.aac001  and  c.aaz001=e.aaz001 ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  38 */     if (aab004 != null && !aab004.trim().equals("")) {
/*  39 */       sql = String.valueOf(sql) + "and e.aab004 like '%" + aab004 + "%'";
/*     */     }
/*  41 */     if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/*  42 */       sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */     }
/*     */     
/*  45 */     if (ejc004 != null && !ejc004.trim().equals("")) {
/*  46 */       sql = String.valueOf(sql) + " and c.ejc004='" + ejc004 + "'";
/*     */     }
/*     */     
/*  49 */     if (ajc093 != null && !ajc093.trim().equals("")) {
/*  50 */       sql = String.valueOf(sql) + " and c.ajc093='" + ajc093 + "'";
/*     */     }
/*  52 */     if (eab036 != null && !eab036.trim().equals("")) {
/*  53 */       sql = String.valueOf(sql) + " and d.eab036='" + eab036 + "'";
/*     */     }
/*  55 */     if (aac004 != null && !aac004.trim().equals("")) {
/*  56 */       sql = String.valueOf(sql) + " and a.aac004='" + aac004 + "'";
/*     */     }
/*  58 */     if (aac011 != null && !aac011.trim().equals("")) {
/*  59 */       sql = String.valueOf(sql) + " and a.aac011='" + aac011 + "'";
/*     */     }
/*  61 */     if (aac005 != null && !aac005.trim().equals("")) {
/*  62 */       sql = String.valueOf(sql) + " and c.aac005='" + aac005 + "'";
/*     */     }
/*  64 */     if (aac033 != null && !aac033.trim().equals("")) {
/*  65 */       sql = String.valueOf(sql) + " and c.aac033='" + aac033 + "'";
/*     */     }
/*  67 */     if (aac006 != null && !aac006.trim().equals("")) {
/*  68 */       sql = String.valueOf(sql) + " and a.aac006>='" + Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7) + aac006.substring(8, 10)) + "'";
/*     */     }
/*  70 */     if (aac006_1 != null && !aac006_1.trim().equals("")) {
/*  71 */       sql = String.valueOf(sql) + " and a.aac006<='" + Long.valueOf(String.valueOf(aac006_1.substring(0, 4)) + aac006_1.substring(5, 7) + aac006_1.substring(8, 10)) + "'";
/*     */     }
/*  73 */     if (ajc090 != null && !ajc090.trim().equals("")) {
/*  74 */       sql = String.valueOf(sql) + " and  to_char(f.aae217,'YYYY-MM-dd')>='" + ajc090 + "'";
/*     */     }
/*  76 */     if (ajc090_1 != null && !ajc090_1.trim().equals("")) {
/*  77 */       sql = String.valueOf(sql) + " and  to_char(f.aae217,'YYYY-MM-dd')<='" + ajc090_1 + "'";
/*     */     }
/*  79 */     if (num != null && !num.equals("") && num.longValue() != 0L) {
/*  80 */       sql = String.valueOf(sql) + " and  decode(nvl(d.eae007,0),0,d.eae007,decode(nvl(d.eae008,0),0,d.eae008, Months_between(Add_months(to_date(d.eae008,'yyyy-mm'),1),to_date(d.eae007,'yyyymm')  )   )) = '" + num + "'";
/*     */     }
/*     */     
/*  83 */     sql = String.valueOf(sql) + " order by  c.ejc001";
/*     */ 
/*     */     
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     CommonQueryBS query = new CommonQueryBS();
/*  88 */     query.setConnection(sess.connection());
/*  89 */     query.setQuerySQL(sql);
/*  90 */     Vector<?> vector = query.query();
/*  91 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  93 */     while (iterator.hasNext()) {
/*  94 */       HashMap tmp = (HashMap)iterator.next();
/*  95 */       PersonQueryDTO dto = new PersonQueryDTO();
/*  96 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  97 */       payFeeLst.add(dto);
/*     */     } 
/*     */     
/* 100 */     return payFeeLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CountQuery(Long aac001, String ajc093, String eab036, String aac004, String aac011, String aac005, String aac033, String aab004, String aac006, String aac006_1, Long num, String ajc090, String ajc090_1, String ejc004) throws AppException {
/* 110 */     String sql = "select count(*) cunt from ac01 a ,jc20 c ,jc22 d,ae10 e  ,ae02 f where    a.aac001=c.aac001  and c.ejc001=d.ejc001  and  d.aaz001=e.aaz001  and c.aaz002=f.aaz002 and c.aae002>201007  and f.aaa121='J10001'";
/*     */ 
/*     */     
/* 113 */     if (aab004 != null && !aab004.trim().equals("")) {
/* 114 */       sql = String.valueOf(sql) + "and e.aab004 like '%" + aab004 + "%'";
/*     */     }
/* 116 */     if (aac001 != null && !aac001.equals("") && aac001.longValue() != 0L) {
/* 117 */       sql = String.valueOf(sql) + " and a.aac001='" + aac001 + "'";
/*     */     }
/* 119 */     if (ejc004 != null && !ejc004.equals("")) {
/* 120 */       sql = String.valueOf(sql) + " and c.ejc004='" + ejc004 + "'";
/*     */     }
/*     */ 
/*     */     
/* 124 */     if (ajc093 != null && !ajc093.trim().equals("")) {
/* 125 */       sql = String.valueOf(sql) + " and c.ajc093='" + ajc093 + "'";
/*     */     }
/* 127 */     if (eab036 != null && !eab036.trim().equals("")) {
/* 128 */       sql = String.valueOf(sql) + " and d.eab036='" + eab036 + "'";
/*     */     }
/* 130 */     if (aac004 != null && !aac004.trim().equals("")) {
/* 131 */       sql = String.valueOf(sql) + " and a.aac004='" + aac004 + "'";
/*     */     }
/* 133 */     if (aac011 != null && !aac011.trim().equals("")) {
/* 134 */       sql = String.valueOf(sql) + " and a.aac011='" + aac011 + "'";
/*     */     }
/* 136 */     if (aac005 != null && !aac005.trim().equals("")) {
/* 137 */       sql = String.valueOf(sql) + " and c.aac005='" + aac005 + "'";
/*     */     }
/* 139 */     if (aac033 != null && !aac033.trim().equals("")) {
/* 140 */       sql = String.valueOf(sql) + " and c.aac033='" + aac033 + "'";
/*     */     }
/* 142 */     if (aac006 != null && !aac006.trim().equals("")) {
/* 143 */       sql = String.valueOf(sql) + " and a.aac006>='" + Long.valueOf(String.valueOf(aac006.substring(0, 4)) + aac006.substring(5, 7) + aac006.substring(8, 10)) + "'";
/*     */     }
/* 145 */     if (aac006_1 != null && !aac006_1.trim().equals("")) {
/* 146 */       sql = String.valueOf(sql) + " and a.aac006<='" + Long.valueOf(String.valueOf(aac006_1.substring(0, 4)) + aac006_1.substring(5, 7) + aac006_1.substring(8, 10)) + "'";
/*     */     }
/* 148 */     if (ajc090 != null && !ajc090.trim().equals("")) {
/* 149 */       sql = String.valueOf(sql) + " and  to_char(f.aae217,'YYYY-MM-dd')>='" + ajc090 + "'";
/*     */     }
/* 151 */     if (ajc090_1 != null && !ajc090_1.trim().equals("")) {
/* 152 */       sql = String.valueOf(sql) + " and  to_char(f.aae217,'YYYY-MM-dd')<='" + ajc090_1 + "'";
/*     */     }
/* 154 */     if (num != null && !num.equals("") && num.longValue() != 0L) {
/* 155 */       sql = String.valueOf(sql) + " and  decode(nvl(d.eae007,0),0,d.eae007,decode(nvl(d.eae008,0),0,d.eae008, Months_between(Add_months(to_date(d.eae008,'yyyy-mm'),1),to_date(d.eae007,'yyyymm')  )   )) = '" + num + "'";
/*     */     }
/*     */     
/* 158 */     sql = String.valueOf(sql) + " order by  c.ejc001";
/*     */ 
/*     */     
/* 161 */     HBSession sess = HBUtil.getHBSession();
/* 162 */     CommonQueryBS query = new CommonQueryBS();
/* 163 */     query.setConnection(sess.connection());
/* 164 */     query.setQuerySQL(sql);
/* 165 */     Vector<?> vector = query.query();
/* 166 */     Iterator<?> iterator = vector.iterator();
/* 167 */     Long count_1 = new Long(0L);
/* 168 */     while (iterator.hasNext()) {
/* 169 */       HashMap tmp = (HashMap)iterator.next();
/* 170 */       String aa = (String)tmp.get("cunt");
/* 171 */       count_1 = Long.valueOf(aa);
/*     */     } 
/*     */     
/* 174 */     return count_1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\PersonQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
