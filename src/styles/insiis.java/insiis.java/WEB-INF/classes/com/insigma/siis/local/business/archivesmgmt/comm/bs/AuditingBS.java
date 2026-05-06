/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Archivealteraudit;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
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
/*     */ public class AuditingBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static Boolean checkPersonAuditingIsDoneOrNot(Long aac001, String tableName, String aaa121) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     CommonQueryBS query = new CommonQueryBS();
/*  40 */     query.setConnection(sess.connection());
/*  41 */     query.setQuerySQL("select a.aaz308 from " + tableName + " a where a.aac001=" + aac001 + " ");
/*  42 */     Vector<?> vector = query.query();
/*  43 */     Iterator<?> iterator = vector.iterator();
/*  44 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/*  45 */     while (iterator.hasNext()) {
/*     */       
/*  47 */       HashMap tmp = (HashMap)iterator.next();
/*  48 */       hpLst.add(tmp);
/*     */     } 
/*  50 */     for (int i = 0; i < hpLst.size(); i++) {
/*  51 */       HashMap tmp = hpLst.get(i);
/*  52 */       Long aaz308 = Long.valueOf((String)tmp.get("aaz308"));
/*  53 */       Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/*  54 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/*  55 */       if (ae02 != null && ae02.getAae016() != null && ae02.getAae016().equalsIgnoreCase("0") && ae02.getAaa121().equalsIgnoreCase(aaa121)) {
/*  56 */         return Boolean.valueOf(false);
/*     */       }
/*     */     } 
/*  59 */     return Boolean.valueOf(true);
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
/*     */   public static Boolean checkPersonAuditingIsDoneOrNot2(Long aac001, String tableName, String aaa121, String aae140) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     CommonQueryBS query = new CommonQueryBS();
/*  77 */     query.setConnection(sess.connection());
/*  78 */     query.setQuerySQL("select a.aaz308 from " + tableName + " a where a.aac001=" + aac001 + " and a.eae020=" + aae140 + " ");
/*  79 */     Vector<?> vector = query.query();
/*  80 */     Iterator<?> iterator = vector.iterator();
/*  81 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/*  82 */     while (iterator.hasNext()) {
/*     */       
/*  84 */       HashMap tmp = (HashMap)iterator.next();
/*  85 */       hpLst.add(tmp);
/*     */     } 
/*  87 */     for (int i = 0; i < hpLst.size(); i++) {
/*  88 */       HashMap tmp = hpLst.get(i);
/*  89 */       Long aaz308 = Long.valueOf((String)tmp.get("aaz308"));
/*  90 */       Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/*  91 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/*  92 */       if (ae02 != null && ae02.getAae016() != null && ae02.getAae016().equalsIgnoreCase("0") && ae02.getAaa121().equalsIgnoreCase(aaa121)) {
/*  93 */         return Boolean.valueOf(false);
/*     */       }
/*     */     } 
/*  96 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean checkPersonAuditing(Long aac001, String aaa121) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     CommonQueryBS query = new CommonQueryBS();
/* 104 */     query.setConnection(sess.connection());
/* 105 */     query.setQuerySQL("select a.aaz308 from MERGEPERSON a where a.first_id=" + aac001 + " ");
/* 106 */     Vector<?> vector = query.query();
/* 107 */     Iterator<?> iterator = vector.iterator();
/* 108 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/* 109 */     while (iterator.hasNext()) {
/*     */       
/* 111 */       HashMap tmp = (HashMap)iterator.next();
/* 112 */       hpLst.add(tmp);
/*     */     } 
/* 114 */     for (int i = 0; i < hpLst.size(); i++) {
/* 115 */       HashMap tmp = hpLst.get(i);
/* 116 */       Long aaz308 = Long.valueOf((String)tmp.get("aaz308"));
/* 117 */       Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/* 118 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/* 119 */       if (ae02 != null && ae02.getAae016() != null && ae02.getAae016().equalsIgnoreCase("0") && ae02.getAaa121().equalsIgnoreCase(aaa121)) {
/* 120 */         return Boolean.valueOf(false);
/*     */       }
/*     */     } 
/* 123 */     return Boolean.valueOf(true);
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
/*     */   public static Boolean checkOrgAuditingIsDoneOrNot(Long aaz001, String tableName, String aaa121) throws AppException {
/* 139 */     HBSession sess = HBUtil.getHBSession();
/* 140 */     CommonQueryBS query = new CommonQueryBS();
/* 141 */     query.setConnection(sess.connection());
/* 142 */     query.setQuerySQL("select a.aaz308 from " + tableName + " a where a.aaz001=" + aaz001 + " ");
/* 143 */     Vector<?> vector = query.query();
/* 144 */     Iterator<?> iterator = vector.iterator();
/* 145 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/* 146 */     while (iterator.hasNext()) {
/*     */       
/* 148 */       HashMap tmp = (HashMap)iterator.next();
/* 149 */       hpLst.add(tmp);
/*     */     } 
/* 151 */     for (int i = 0; i < hpLst.size(); i++) {
/* 152 */       HashMap tmp = hpLst.get(i);
/* 153 */       Long aaz308 = Long.valueOf((String)tmp.get("aaz308"));
/* 154 */       Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/* 155 */       Ae02 ae02 = null;
/* 156 */       if (aa50.getAaz002() != null) {
/* 157 */         ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/*     */       }
/* 159 */       if (ae02 != null && ae02.getAae016() != null && ae02.getAae016().equalsIgnoreCase("0") && ae02.getAaa121().equalsIgnoreCase(aaa121)) {
/* 160 */         return Boolean.valueOf(false);
/*     */       }
/*     */     } 
/* 163 */     return Boolean.valueOf(true);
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
/*     */   public static Boolean checkOrgAuditingIsDoneOrNot2(String aab030, String tableName, String aaa121) throws AppException {
/* 179 */     HBSession sess = HBUtil.getHBSession();
/* 180 */     CommonQueryBS query = new CommonQueryBS();
/* 181 */     query.setConnection(sess.connection());
/* 182 */     query.setQuerySQL("select a.aaz308,a.aaz312,a.aaz313 from " + tableName + " a");
/* 183 */     Vector<?> vector = query.query();
/* 184 */     Iterator<?> iterator = vector.iterator();
/* 185 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/* 186 */     while (iterator.hasNext()) {
/*     */       
/* 188 */       HashMap tmp = (HashMap)iterator.next();
/* 189 */       hpLst.add(tmp);
/*     */     } 
/*     */     
/* 192 */     for (int i = 0; i < hpLst.size(); i++) {
/* 193 */       HashMap tmp = hpLst.get(i);
/* 194 */       Long aaz308 = null;
/* 195 */       if (((String)tmp.get("aaz312")).equalsIgnoreCase("aab030") && ((String)tmp.get("aaz313")).equalsIgnoreCase(aab030)) {
/* 196 */         aaz308 = Long.valueOf((String)tmp.get("aaz308"));
/*     */       }
/* 198 */       if (aaz308 != null) {
/* 199 */         Aa50 aa50 = (Aa50)sess.load(Aa50.class, aaz308);
/* 200 */         Ae02 ae02 = (Ae02)sess.load(Ae02.class, aa50.getAaz002());
/* 201 */         if (ae02 != null && ae02.getAae016() != null && ae02.getAae016().equalsIgnoreCase("0") && ae02.getAaa121().equalsIgnoreCase(aaa121)) {
/* 202 */           return Boolean.valueOf(false);
/*     */         }
/*     */       } 
/*     */     } 
/* 206 */     return Boolean.valueOf(true);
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
/*     */   public static Boolean checkPersonAuditIsDoneFirstOrNot(Long aac001) throws AppException {
/* 219 */     HBSession session = HBUtil.getHBSession();
/* 220 */     Query query = session.createQuery(" from Archivealteraudit a where a.aac001=" + aac001 + " and a.auditflag='2'");
/* 221 */     List<Archivealteraudit> list = query.list();
/* 222 */     if (list.size() > 0) {
/* 223 */       return Boolean.valueOf(false);
/*     */     }
/* 225 */     return Boolean.valueOf(true);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\AuditingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
