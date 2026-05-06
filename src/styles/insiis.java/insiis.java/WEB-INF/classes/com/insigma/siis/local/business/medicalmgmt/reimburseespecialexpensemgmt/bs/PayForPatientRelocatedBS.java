/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.payforpatientrelocatedmgmt.entity.Kc94;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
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
/*     */ public class PayForPatientRelocatedBS
/*     */ {
/*     */   Long aaz002;
/*     */   Long aaz308;
/*     */   
/*     */   public boolean isTheMan(Long aac001) throws NumberFormatException, AppException {
/*  42 */     Long nowDay = Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  43 */     StringBuffer sql = new StringBuffer();
/*  44 */     sql.append("select count(a.aac001) from Kc41 a where 1=1 ");
/*  45 */     sql.append(" and a.aka083 = '31'");
/*  46 */     sql.append(" and a.aae016 = '1'");
/*  47 */     sql.append(" and a.aac001 = " + aac001);
/*  48 */     sql.append(" and a.aae030 <=" + nowDay);
/*  49 */     sql.append(" and (a.aae031 >=" + nowDay + " or a.aae031 is null)");
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     Query query = sess.createQuery(sql.toString());
/*  52 */     Long num = query.list().get(0);
/*  53 */     if (num.longValue() == 0L) {
/*  54 */       return false;
/*     */     }
/*  56 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double showMedAcc(Long aac001) throws AppException {
/*     */     Double ekc001, akc087;
/*  66 */     HBSession session = HBUtil.getHBSession();
/*  67 */     String errMsg = null;
/*     */ 
/*     */     
/*     */     try {
/*  71 */       CallableStatement proc = session.connection().prepareCall("{ call Sim_Medpublic.P_GetAccountBalance(?,?,?,?,?) }");
/*  72 */       proc.setLong(1, aac001.longValue());
/*  73 */       proc.registerOutParameter(2, 8);
/*  74 */       proc.registerOutParameter(3, 8);
/*  75 */       proc.registerOutParameter(4, 4);
/*  76 */       proc.registerOutParameter(5, 12);
/*  77 */       proc.execute();
/*  78 */       ekc001 = Double.valueOf(proc.getDouble(2));
/*  79 */       akc087 = Double.valueOf(proc.getDouble(3));
/*  80 */       int retcode = proc.getInt(4);
/*  81 */       if (retcode < 0) {
/*  82 */         errMsg = proc.getString(5);
/*     */       }
/*  84 */       if (proc != null) {
/*  85 */         proc.close();
/*     */       }
/*  87 */     } catch (SQLException e) {
/*  88 */       throw new AppException(errMsg, e);
/*     */     } 
/*     */     
/*  91 */     return Double.valueOf(ekc001.doubleValue() + akc087.doubleValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(PayForEspeialServantDTO pfesdto) throws AppException {
/* 100 */     PersonnelInsuranceBS pibs = new PersonnelInsuranceBS();
/* 101 */     Kc94 kc94 = new Kc94();
/* 102 */     MedCollectApplyDTO mcadto = new MedCollectApplyDTO();
/* 103 */     CopyIgnoreProperty.copy(pfesdto, mcadto);
/* 104 */     Long aac001 = pfesdto.getAac001();
/* 105 */     String akc021 = getAkc021(aac001);
/* 106 */     this.aaz308 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308")));
/*     */     
/* 108 */     String eae020 = MedicalCommonBS.getQualification(aac001, HBUtil.getSysdate()).get(Integer.valueOf(1)).toString();
/* 109 */     PersonnelInsuranceDTO pidto = pibs.getPersonnelInsuranceOne(aac001.longValue(), eae020);
/* 110 */     mcadto.setEae020(eae020);
/* 111 */     mcadto.setAae008("0");
/* 112 */     mcadto.setAae009("0");
/* 113 */     mcadto.setAae019(pfesdto.getElc007());
/* 114 */     mcadto.setAae239(Double.valueOf(0.0D));
/* 115 */     mcadto.setAae145("0");
/* 116 */     mcadto.setAac001(pfesdto.getAac001());
/* 117 */     mcadto.setAaz159(pidto.getAaz159());
/* 118 */     mcadto.setAaz001(pidto.getAaz001());
/* 119 */     mcadto.setAaa097("020");
/* 120 */     mcadto.setEad001(new Long(0L));
/* 121 */     mcadto.setAae160(akc021);
/* 122 */     CopyIgnoreProperty.copy(mcadto, kc94);
/* 123 */     OrgInfoPublicBS opBS = new OrgInfoPublicBS();
/* 124 */     kc94.setAab019(opBS.getInfoByAaz001(kc94.getAaz001()).getAab019());
/* 125 */     kc94.setAaz308(this.aaz308);
/* 126 */     kc94.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 127 */     kc94.setAae036(HBUtil.getSysdate());
/* 128 */     kc94.setAae016("0");
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     sess.save(kc94);
/*     */     
/* 132 */     MedicalAccountBS.medAccountDraw(kc94.getAac001(), kc94.getEae020(), kc94.getAaa097(), kc94.getAae019(), kc94.getAae239(), kc94.getAaz308());
/* 133 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAkc021(Long aac001) throws AppException {
/* 138 */     HBSession sess = HBUtil.getHBSession();
/* 139 */     StringBuffer sql = new StringBuffer();
/* 140 */     sql.append("from Kc51 a where a.aac001=" + aac001);
/* 141 */     Query query = sess.createQuery(sql.toString());
/* 142 */     List<Kc51> list = query.list();
/* 143 */     if (list.size() == 0) {
/* 144 */       throw new AppException("姝や汉娌℃湁鍖讳繚韬唤AKC021");
/*     */     }
/* 146 */     return ((Kc51)list.get(0)).getAkc021();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForPatientRelocatedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
