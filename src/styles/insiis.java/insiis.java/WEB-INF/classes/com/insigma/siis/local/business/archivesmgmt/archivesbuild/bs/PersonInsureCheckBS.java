/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelPropertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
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
/*     */ public class PersonInsureCheckBS
/*     */ {
/*     */   public boolean insureAgeCheck(Long aac001) throws AppException {
/*  27 */     PersonPublicBS bs = new PersonPublicBS();
/*  28 */     String sex = bs.findPersonInfo(aac001).getAac004();
/*  29 */     Long age = bs.getAge(aac001);
/*  30 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/*  40 */     if (sex.equalsIgnoreCase("1") && 
/*  41 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/*  42 */       return true;
/*     */     }
/*     */     
/*  45 */     if (sex.equalsIgnoreCase("2") && 
/*  46 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/*  47 */       return true;
/*     */     }
/*     */     
/*  50 */     return false;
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
/*     */   public boolean checkPersonAndOrgInsureState(Long aac001, String aac008, String aac031) throws AppException {
/*  65 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  66 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, null);
/*  67 */     if (pLst.size() > 0) {
/*  68 */       return true;
/*     */     }
/*  70 */     return false;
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
/*     */   public boolean checkPersonInsureState(Long aac001) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     Query query_ac02 = sess
/*  85 */       .createQuery("from Ac02 a where a.aac001=:aac001");
/*  86 */     query_ac02.setLong("aac001", aac001.longValue());
/*  87 */     List<Ac02> ac02Lst = query_ac02.list();
/*  88 */     String aac008 = null;
/*  89 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  90 */       aac008 = ((Ac02)ac02Lst.get(i)).getAac008();
/*  91 */       if (aac008.equalsIgnoreCase("2")) {
/*  92 */         throw new AppException("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/*     */       }
/*     */     } 
/*  95 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkRetirePersonIsJoinTownInsure(Long aac001) throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='20' and a.aac031 in ('1','4')");
/* 108 */     query.setLong("aac001", aac001.longValue());
/* 109 */     List<Ac20> ac20Lst = query.list();
/* 110 */     if (ac20Lst.size() == 0) {
/* 111 */       return "nothing";
/*     */     }
/* 113 */     PersonPublicBS bs = new PersonPublicBS();
/* 114 */     PersonnelPropertyDTO propertyDto = bs.getPersonnelProperty(aac001);
/* 115 */     if (propertyDto.getEac113() != null && (propertyDto.getEac113().equalsIgnoreCase("1") || propertyDto.getEac113().equalsIgnoreCase("2"))) {
/* 116 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' order by a.aaz157 desc");
/* 117 */       query_ac20.setLong("aac001", aac001.longValue());
/* 118 */       List<Ac20> ac20Lst2 = query_ac20.list();
/* 119 */       if (ac20Lst2.size() <= 0) {
/* 120 */         return "marker";
/*     */       }
/*     */     } else {
/* 123 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' and a.aac031 in ('1','4')");
/* 124 */       query_ac20.setLong("aac001", aac001.longValue());
/* 125 */       List<Ac20> ac20Lst2 = query_ac20.list();
/* 126 */       if (ac20Lst2.size() <= 0) {
/* 127 */         return "nomarker";
/*     */       }
/*     */     } 
/* 130 */     return "nothing";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonIs200808Person(Long aac001) throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC113'");
/* 142 */     query_ac10.setLong("aac001", aac001.longValue());
/* 143 */     Ac10 ac10 = (Ac10)query_ac10.uniqueResult();
/* 144 */     if (ac10 != null && ac10.getAac156() != null && (
/* 145 */       ac10.getAac156().equalsIgnoreCase("1") || ac10.getAac156().equalsIgnoreCase("2"))) {
/* 146 */       return true;
/*     */     }
/* 148 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkOldInsureIsTerminateOrNot(Long aac001) throws AppException {
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     Query query_ac02 = sess
/* 161 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='4' and a.aae140 in ('10','11','13')");
/* 162 */     query_ac02.setLong("aac001", aac001.longValue());
/* 163 */     List<Ac02> ac02Lst = query_ac02.list();
/* 164 */     if (ac02Lst.size() > 0) {
/* 165 */       return true;
/*     */     }
/* 167 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsureCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
