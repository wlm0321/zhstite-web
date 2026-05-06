/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.VerifyEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz5;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class VerifyEspeciallyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> getPerCaseChk(VerifyEspeciallyDTO vedto) {
/*  28 */     StringBuffer sql = new StringBuffer();
/*  29 */     sql.append("select a.aka130,b.aae044,a.aaz107,a.aae235,a.aae236,a.akc264,a.eaz030,a.aae013,a.aae011,a.aae036,a.eaz031,a.akc190            ,a.eke009 from Kcz3 a,Kb01 b where 1=1 ");
/*     */ 
/*     */     
/*  32 */     sql.append(" and a.aaz107 = b.aaz107");
/*  33 */     sql.append(" and a.aac001 = " + vedto.getAac001());
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     Query query = sess.createQuery(sql.toString());
/*  36 */     List<?> queryList = query.list();
/*  37 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kcz5> getInfo(VerifyEspeciallyDTO vedto) {
/*  46 */     StringBuffer sql = new StringBuffer();
/*  47 */     sql.append("from Kcz5 a where 1=1 and a.eaz031=" + vedto.getEaz031());
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query query = sess.createQuery(sql.toString());
/*  50 */     List<Kcz5> queryList = query.list();
/*  51 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(VerifyEspeciallyDTO vedto) throws NumberFormatException, AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Kcz3 kcz3 = new Kcz3();
/*  63 */     vedto.setAae235(vedto.getAae235().replace("-", ""));
/*  64 */     vedto.setAae236(vedto.getAae236().replace("-", ""));
/*  65 */     vedto.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  66 */     vedto.setAae036(HBUtil.getSysdate());
/*  67 */     CopyIgnoreProperty.copy(vedto, kcz3);
/*  68 */     kcz3.setAkc264(vedto.getAkc264());
/*  69 */     kcz3.setAae140("20");
/*  70 */     kcz3.setEaz031(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ031"))));
/*  71 */     sess.save(kcz3);
/*     */     
/*  73 */     Kcz5 kcz5 = new Kcz5();
/*  74 */     CopyIgnoreProperty.copy(kcz3, kcz5);
/*  75 */     kcz5.setEke085("0");
/*  76 */     kcz5.setEkz032(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ032"))));
/*  77 */     sess.save(kcz5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(VerifyEspeciallyDTO vedto) throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     vedto.setAae235(vedto.getAae235().replace("-", ""));
/*  87 */     vedto.setAae236(vedto.getAae236().replace("-", ""));
/*  88 */     vedto.setAae140("20");
/*  89 */     vedto.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  90 */     vedto.setAae036(HBUtil.getSysdate());
/*  91 */     Kcz5 kcz5 = new Kcz5();
/*  92 */     Long eaz031 = vedto.getEaz031();
/*  93 */     Kcz3 kcz3 = (Kcz3)sess.load(Kcz3.class, eaz031);
/*  94 */     StringBuffer sql = new StringBuffer();
/*  95 */     sql.append("from Kcz5 a where 1=1 and a.ekz032 in (select max(b.ekz032) from Kcz5 b where b.eaz031=" + eaz031 + ")");
/*  96 */     HBSession sess1 = HBUtil.getHBSession();
/*  97 */     Query query = sess1.createQuery(sql.toString());
/*  98 */     if (query.list().size() == 0) {
/*  99 */       CopyIgnoreProperty.copy(kcz3, kcz5);
/* 100 */       kcz5.setEke085(kcz3.getEaz030());
/*     */     } else {
/* 102 */       Kcz5 kcz5_old = query.list().get(0);
/* 103 */       CopyIgnoreProperty.copy(vedto, kcz5);
/* 104 */       kcz5.setEke085(kcz5_old.getEaz030());
/*     */     } 
/* 106 */     kcz5.setEkz032(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ032"))));
/* 107 */     sess.save(kcz5);
/* 108 */     CopyIgnoreProperty.copy(vedto, kcz3);
/* 109 */     sess.update(kcz3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kcz3 isCheckPerson(VerifyEspeciallyDTO vedto) {
/* 117 */     Kcz3 kcz3 = new Kcz3();
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     StringBuffer sql = new StringBuffer();
/* 120 */     sql.append("from Kcz3 a where 1=1 and a.eaz030 = '2' ");
/* 121 */     sql.append(" and a.aac001 = " + vedto.getAac001());
/* 122 */     Query query = sess.createQuery(sql.toString());
/* 123 */     kcz3 = (Kcz3)query.uniqueResult();
/* 124 */     return kcz3;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\VerifyEspeciallyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
