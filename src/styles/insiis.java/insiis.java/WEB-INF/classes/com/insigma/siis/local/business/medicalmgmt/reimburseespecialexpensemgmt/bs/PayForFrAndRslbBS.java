/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class PayForFrAndRslbBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/*  40 */     List<Object[]> newList = new ArrayList();
/*  41 */     StringBuffer sql = new StringBuffer();
/*  42 */     sql.append("select a.aac001,a.aac003,a.akc021,a.eke054,sum(a.akb081),sum(a.elc007),sum(a.ake034),sum(a.ake043) from Kc24 a where 1=1");
/*  43 */     if (pfesdto.getAac001() != null && !pfesdto.getAac001().equals("")) {
/*  44 */       sql.append(" and a.aac001 = " + pfesdto.getAac001());
/*     */     }
/*  46 */     if (pfesdto.getAkc021() == null || pfesdto.getAkc021().equals("")) {
/*  47 */       sql.append(" and a.akc021 in('31','35','13','19','23','27')");
/*     */     }
/*  49 */     else if (pfesdto.getAkc021().equals("1")) {
/*  50 */       sql.append(" and a.akc021 in('31','35')");
/*     */     } else {
/*  52 */       sql.append(" and a.akc021 in('13','19','23','27')");
/*     */     } 
/*     */     
/*  55 */     sql.append(" and a.eke054 = " + pfesdto.getAae001());
/*  56 */     sql.append(" group by a.aac001,a.aac003,a.akc021,a.eke054");
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     Query query = sess.createQuery(sql.toString());
/*  59 */     List<?> queryList = query.list();
/*  60 */     Iterator<?> it = queryList.iterator();
/*  61 */     while (it.hasNext()) {
/*  62 */       StringBuffer sql1 = new StringBuffer();
/*  63 */       Object[] obj = (Object[])it.next();
/*  64 */       Long aac001 = (Long)obj[0];
/*  65 */       String aae001 = pfesdto.getAae001();
/*  66 */       sql1.append("select count(b.ekz009) from Kci9 b where b.aac001 = " + aac001 + " and b.aae001 = '" + aae001 + "'");
/*  67 */       Query query1 = sess.createQuery(sql1.toString());
/*  68 */       List<?> queryList1 = query1.list();
/*  69 */       if (((Long)queryList1.get(0)).longValue() == 0L) {
/*  70 */         newList.add(obj);
/*     */       }
/*     */     } 
/*  73 */     if (newList.size() == 0) {
/*  74 */       throw new AppException("娌℃煡鍒颁俊鎭?");
/*     */     }
/*  76 */     return newList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PayForEspeialServantDTO calcNorm(PayForEspeialServantDTO pfesdto) throws AppException {
/*  86 */     String dqyf = DateUtil.sysDateToNum().toString().substring(0, 5);
/*     */ 
/*     */ 
/*     */     
/*  90 */     Long eaa021 = new Long(dqyf);
/*     */     
/*  92 */     YearPolicyParaBS yppbs = new YearPolicyParaBS();
/*  93 */     double eka020_ey = yppbs.getYearPolicyPara("31", eaa021);
/*  94 */     pfesdto.setEka020_ey(eka020_ey);
/*  95 */     double eka020_lx = yppbs.getYearPolicyPara("32", eaa021);
/*  96 */     pfesdto.setEka020_lx(eka020_lx);
/*  97 */     return pfesdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PayForEspeialServantDTO pfesdto) throws AppException {
/*     */     Long aaz308;
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 108 */     PersonnelInsuranceBS pibs = new PersonnelInsuranceBS();
/*     */     
/* 110 */     eventDto.setAaz002(pfesdto.getAaz002());
/* 111 */     eventDto.setAaz309("KCI9");
/* 112 */     Long aac001 = pfesdto.getAac001();
/* 113 */     String eae020 = MedicalCommonBS.getQualification(aac001, HBUtil.getSysdate()).get(Integer.valueOf(1)).toString();
/* 114 */     PersonnelInsuranceDTO pidto = pibs.getPersonnelInsuranceOne(aac001.longValue(), eae020);
/*     */     
/*     */     try {
/* 117 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 118 */     } catch (Exception e) {
/* 119 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 121 */     Long ekz009 = new Long(HBUtil.getSequence("SQ_EKZ009"));
/* 122 */     Kci9 kci9 = new Kci9();
/* 123 */     CopyIgnoreProperty.copy(pfesdto, kci9);
/*     */ 
/*     */     
/* 126 */     Double txje = pfesdto.getTxje();
/* 127 */     kci9.setAae001(pfesdto.getEke054());
/* 128 */     if (txje.doubleValue() <= 0.0D) {
/* 129 */       kci9.setElc007(Double.valueOf(0.0D));
/* 130 */       kci9.setAae016("1");
/*     */     } else {
/* 132 */       kci9.setElc007(txje);
/* 133 */       kci9.setAae016("0");
/*     */     } 
/* 135 */     kci9.setEkz009(ekz009);
/* 136 */     kci9.setAaz308(aaz308);
/*     */ 
/*     */ 
/*     */     
/* 140 */     kci9.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 141 */     kci9.setAae036(HBUtil.getSysdate());
/* 142 */     sess.save(kci9);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForFrAndRslbBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
