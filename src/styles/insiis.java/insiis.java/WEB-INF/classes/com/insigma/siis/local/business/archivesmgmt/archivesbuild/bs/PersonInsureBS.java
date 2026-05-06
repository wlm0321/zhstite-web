/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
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
/*     */ public class PersonInsureBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean insureAgeCheck(Long aac001) throws AppException {
/*  25 */     PersonPublicBS bs = new PersonPublicBS();
/*  26 */     String sex = bs.findPersonInfo(aac001).getAac004();
/*  27 */     Long age = bs.getAge(aac001);
/*  28 */     return insureAgeCheck(age, sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean insureAgeCheck(Long age, String sex) throws AppException {
/*  38 */     if (sex.equalsIgnoreCase("1") && 
/*  39 */       age.longValue() >= 160000L && age.longValue() <= 600000L) {
/*  40 */       return true;
/*     */     }
/*     */     
/*  43 */     if (sex.equalsIgnoreCase("2") && 
/*  44 */       age.longValue() >= 160000L && age.longValue() <= 500000L) {
/*  45 */       return true;
/*     */     }
/*     */     
/*  48 */     return false;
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
/*  63 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  64 */     List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, null);
/*  65 */     if (pLst.size() > 0) {
/*  66 */       return true;
/*     */     }
/*  68 */     return false;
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
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Query query_ac02 = sess
/*  83 */       .createQuery("from Ac02 a where a.aac001=:aac001");
/*  84 */     query_ac02.setLong("aac001", aac001.longValue());
/*  85 */     List<Ac02> ac02Lst = query_ac02.list();
/*  86 */     String aac008 = null;
/*  87 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  88 */       aac008 = ((Ac02)ac02Lst.get(i)).getAac008();
/*  89 */       if (aac008.equalsIgnoreCase("2")) {
/*  90 */         throw new AppException("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/*     */       }
/*     */     } 
/*  93 */     return false;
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
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='20' and a.aac031 in ('1','4')");
/* 106 */     query.setLong("aac001", aac001.longValue());
/* 107 */     List<Ac20> ac20Lst = query.list();
/* 108 */     if (ac20Lst.size() == 0) {
/* 109 */       return "nothing";
/*     */     }
/* 111 */     PersonPublicBS bs = new PersonPublicBS();
/* 112 */     PersonnelPropertyDTO propertyDto = bs.getPersonnelProperty(aac001);
/* 113 */     if (propertyDto.getEac113() != null && (propertyDto.getEac113().equalsIgnoreCase("1") || propertyDto.getEac113().equalsIgnoreCase("2"))) {
/* 114 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' order by a.aaz157 desc");
/* 115 */       query_ac20.setLong("aac001", aac001.longValue());
/* 116 */       List<Ac20> ac20Lst2 = query_ac20.list();
/* 117 */       if (ac20Lst2.size() <= 0) {
/* 118 */         return "marker";
/*     */       }
/*     */     } else {
/* 121 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' and a.aac031 in ('1','4')");
/* 122 */       query_ac20.setLong("aac001", aac001.longValue());
/* 123 */       List<Ac20> ac20Lst2 = query_ac20.list();
/* 124 */       if (ac20Lst2.size() <= 0) {
/* 125 */         return "nomarker";
/*     */       }
/*     */     } 
/* 128 */     return "nothing";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonIs200808Person(Long aac001) throws AppException {
/* 138 */     HBSession sess = HBUtil.getHBSession();
/* 139 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC113'");
/* 140 */     query_ac10.setLong("aac001", aac001.longValue());
/* 141 */     Ac10 ac10 = (Ac10)query_ac10.uniqueResult();
/* 142 */     if (ac10 != null && ac10.getAac156() != null && (
/* 143 */       ac10.getAac156().equalsIgnoreCase("1") || ac10.getAac156().equalsIgnoreCase("2"))) {
/* 144 */       return true;
/*     */     }
/* 146 */     return false;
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
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     Query query_ac02 = sess
/* 159 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('10','11')");
/* 160 */     query_ac02.setLong("aac001", aac001.longValue());
/* 161 */     List<Ac02> ac02Lst = query_ac02.list();
/* 162 */     if (ac02Lst.size() > 0) {
/* 163 */       return true;
/*     */     }
/* 165 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsureBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
