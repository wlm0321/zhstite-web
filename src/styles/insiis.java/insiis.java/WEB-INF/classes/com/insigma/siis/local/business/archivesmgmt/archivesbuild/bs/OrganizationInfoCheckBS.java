/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab60;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import java.util.List;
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
/*     */ public class OrganizationInfoCheckBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Boolean checkAab030IsPaternityOrNot(Long aaz001, String aab030) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     Query query = sess
/*  32 */       .createQuery("from Ab01 a where a.aab030=:aab030");
/*  33 */     query.setString("aab030", aab030);
/*  34 */     List<Ab01> ab01Lst = query.list();
/*  35 */     if (ab01Lst.size() == 0)
/*  36 */       return Boolean.valueOf(true); 
/*  37 */     if (ab01Lst.size() == 1) {
/*  38 */       Ab01 ab01 = ab01Lst.get(0);
/*  39 */       Query query_1 = sess.createQuery("from Ab60 a where a.eab012=:eab012 and a.eab013=:eab013");
/*  40 */       query_1.setLong("eab012", aaz001.longValue());
/*  41 */       query_1.setLong("eab013", ab01.getAaz001().longValue());
/*  42 */       Ab60 ab60 = (Ab60)query_1.uniqueResult();
/*  43 */       if (ab60 != null) {
/*  44 */         return Boolean.valueOf(true);
/*     */       }
/*  46 */       query_1.setLong("eab012", ab01.getAaz001().longValue());
/*  47 */       query_1.setLong("eab013", aaz001.longValue());
/*  48 */       ab60 = (Ab60)query_1.uniqueResult();
/*  49 */       if (ab60 != null) {
/*  50 */         return Boolean.valueOf(true);
/*     */       }
/*  52 */     } else if (ab01Lst.size() >= 2) {
/*  53 */       for (int i = 0; i < ab01Lst.size(); i++) {
/*  54 */         Ab01 ab01 = ab01Lst.get(i);
/*  55 */         if (!ab01.getAaz001().toString().equalsIgnoreCase(aaz001.toString())) {
/*  56 */           Query query_1 = sess.createQuery("from Ab60 a where a.eab012=:eab012 and a.eab013=:eab013");
/*  57 */           query_1.setLong("eab012", aaz001.longValue());
/*  58 */           query_1.setLong("eab013", ab01.getAaz001().longValue());
/*  59 */           Ab60 ab60 = (Ab60)query_1.uniqueResult();
/*  60 */           if (ab60 != null) {
/*  61 */             return Boolean.valueOf(true);
/*     */           }
/*  63 */           query_1.setLong("eab012", ab01.getAaz001().longValue());
/*  64 */           query_1.setLong("eab013", aaz001.longValue());
/*  65 */           ab60 = (Ab60)query_1.uniqueResult();
/*  66 */           if (ab60 != null) {
/*  67 */             return Boolean.valueOf(true);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*  72 */     return Boolean.valueOf(false);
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
/*     */   public Boolean checkTwoOrganizationInsureState(Long aaz001_from, Long aaz001_to) throws AppException {
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     Query query_from = sess
/*  86 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051='1' order by a.aae140 asc");
/*  87 */     query_from.setLong("aaz001", aaz001_from.longValue());
/*  88 */     List<Ab02> ab02Lst_from = query_from.list();
/*     */     
/*  90 */     Query query_to = sess
/*  91 */       .createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051='1' order by a.aae140 asc");
/*  92 */     query_to.setLong("aaz001", aaz001_to.longValue());
/*  93 */     List<Ab02> ab02Lst_to = query_to.list();
/*     */     
/*  95 */     for (int i = 0; i < ab02Lst_from.size(); i++) {
/*  96 */       Ab02 ab02_from = ab02Lst_from.get(i);
/*  97 */       for (int j = 0; j < ab02Lst_to.size(); j++) {
/*  98 */         Ab02 ab02_to = ab02Lst_to.get(j);
/*  99 */         if (ab02_from.getAae140().equalsIgnoreCase(ab02_to.getAae140())) {
/* 100 */           if (ab02_from.getAab033().equalsIgnoreCase(ab02_to.getAab033()) && ab02_from.getAaz289() == ab02_to.getAaz289()) {
/*     */             break;
/*     */           }
/* 103 */           return Boolean.valueOf(false);
/*     */         } 
/*     */         
/* 106 */         if (j == ab02Lst_to.size() - 1) {
/* 107 */           return Boolean.valueOf(false);
/*     */         }
/*     */       } 
/*     */     } 
/* 111 */     return Boolean.valueOf(true);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrganizationInfoCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
