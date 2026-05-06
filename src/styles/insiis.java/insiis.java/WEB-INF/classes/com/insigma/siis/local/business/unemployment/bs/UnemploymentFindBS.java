/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentFindDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class UnemploymentFindBS
/*     */   extends BSSupport {
/*     */   public List<UnemploymentFindDTO> Search_person(Long aae002, String eab036, Long aac001, Long eae007, Long eae008) throws AppException {
/*  19 */     List<UnemploymentFindDTO> payFeeLst = new ArrayList<UnemploymentFindDTO>();
/*     */ 
/*     */     
/*  22 */     String sql = " select   distinct  t.aac001 aac001 , a.aac003 aac003 ,a.aae135 aae135 ,e.ejc001, t.aae013,r.eae007,r.eae008 ,(select f.aab001  aab001  from ab01 f,ae10 j where f.aaz001=t.aaz001  and f.aaz001=j.aaz001  )  aab001 , (select  j.aab004 aab004  from ab01 f,ae10 j where f.aaz001=t.aaz001   and f.aaz001=j.aaz001  )  aab004,(select h.aab001 aab001_1  from  ab01 h, ae10  k where h.aaz001=b.aaz001 and h.aaz001=k.aaz001 ) aab001_1, (select k.aab004 aab004_1  from  ab01 h, ae10  k where h.aaz001=b.aaz001 and h.aaz001=k.aaz001 ) aab004_1  from acd7 t ,ac01 a ,ac20 b ,jc22 e  ,ac60  r where   t.eae003='50'  and b.aae140='50' and t.aac001=a.aac001  and b.aac001 = t.aac001  and  a.aac001=e.aac001 and r.aac001=t.aac001 and  e.eae007=r.eae007  and r.eae003='50' ";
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
/*  33 */     if (aae002 != null) {
/*  34 */       sql = String.valueOf(sql) + " and t.aae002='" + aae002 + "'";
/*     */     }
/*     */     
/*  37 */     if (eae007 != null && eae007.longValue() != 0L) {
/*  38 */       sql = String.valueOf(sql) + " and r.eae007>='" + eae007 + "'";
/*     */     }
/*  40 */     if (eae008 != null && eae008.longValue() != 0L) {
/*  41 */       sql = String.valueOf(sql) + " and r.eae008<='" + eae008 + "'";
/*     */     }
/*     */ 
/*     */     
/*  45 */     if (eab036 != null && !eab036.trim().equals("")) {
/*  46 */       sql = String.valueOf(sql) + " and e.eab036='" + eab036 + "'";
/*     */     }
/*     */     
/*  49 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  50 */       sql = String.valueOf(sql) + " and t.aac001='" + aac001 + "'";
/*     */     }
/*     */ 
/*     */     
/*  54 */     sql = String.valueOf(sql) + " order by  e.ejc001  desc";
/*  55 */     System.out.println(sql);
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     CommonQueryBS query = new CommonQueryBS();
/*  58 */     query.setConnection(sess.connection());
/*  59 */     query.setQuerySQL(sql);
/*  60 */     Vector<?> vector = query.query();
/*  61 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  63 */     while (iterator.hasNext()) {
/*  64 */       HashMap tmp = (HashMap)iterator.next();
/*  65 */       UnemploymentFindDTO dto = new UnemploymentFindDTO();
/*  66 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  67 */       payFeeLst.add(dto);
/*     */     } 
/*  69 */     return payFeeLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long CountQuery(Long aae002, String eab036, Long aac001, Long eae007, Long eae008) throws AppException {
/*  77 */     String sql = " select    count( distinct  t.aac001) cunt from acd7 t ,ac01 a ,ac20 b ,jc22 e  ,ac60  r where   t.eae003='50'  and b.aae140='50' and t.aac001=a.aac001  and b.aac001 = t.aac001  and  a.aac001=e.aac001 and r.aac001=t.aac001 and  e.eae007=r.eae007  and r.eae003='50' ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  83 */     if (aae002 != null) {
/*  84 */       sql = String.valueOf(sql) + " and t.aae002='" + aae002 + "'";
/*     */     }
/*     */ 
/*     */     
/*  88 */     if (eae007 != null && eae007.longValue() != 0L) {
/*  89 */       sql = String.valueOf(sql) + " and r.eae007>='" + eae007 + "'";
/*     */     }
/*  91 */     if (eae008 != null && eae008.longValue() != 0L) {
/*  92 */       sql = String.valueOf(sql) + " and r.eae008<='" + eae008 + "'";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  97 */     if (eab036 != null && !eab036.trim().equals("")) {
/*  98 */       sql = String.valueOf(sql) + " and e.eab036='" + eab036 + "'";
/*     */     }
/*     */     
/* 101 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 102 */       sql = String.valueOf(sql) + " and t.aac001='" + aac001 + "'";
/*     */     }
/*     */ 
/*     */     
/* 106 */     sql = String.valueOf(sql) + " order by  e.ejc001  desc";
/*     */     
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     CommonQueryBS query = new CommonQueryBS();
/* 110 */     query.setConnection(sess.connection());
/* 111 */     query.setQuerySQL(sql);
/* 112 */     System.out.println(sql);
/* 113 */     Vector<?> vector = query.query();
/* 114 */     Iterator<?> iterator = vector.iterator();
/* 115 */     Long count_1 = new Long(0L);
/* 116 */     while (iterator.hasNext()) {
/* 117 */       HashMap tmp = (HashMap)iterator.next();
/* 118 */       String aa = (String)tmp.get("cunt");
/* 119 */       count_1 = Long.valueOf(aa);
/*     */     } 
/* 121 */     System.out.println(count_1);
/* 122 */     return count_1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentFindBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
