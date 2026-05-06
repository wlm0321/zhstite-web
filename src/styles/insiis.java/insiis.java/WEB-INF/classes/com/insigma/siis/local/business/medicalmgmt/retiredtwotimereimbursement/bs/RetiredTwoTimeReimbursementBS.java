/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci5;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci6;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci8;
/*     */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.MedFundPaySectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.retiredtwotimereimbursement.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class RetiredTwoTimeReimbursementBS
/*     */   extends BSSupport
/*     */ {
/*     */   private MedReiRegInfDTO mrriDTO;
/*     */   
/*     */   public MedReiRegInfDTO getMrriDTO() {
/*  27 */     return this.mrriDTO;
/*     */   }
/*     */   
/*     */   public void setMrriDTO(MedReiRegInfDTO mrriDTO) {
/*  31 */     this.mrriDTO = mrriDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> getGridInfo(QueryExpMasterDTO qemDTO) throws AppException {
/*  42 */     StringBuffer sql = new StringBuffer();
/*  43 */     sql.append("select b.eac001,b.aac003,a.aka130,a.akc021,a.aae030,a.aae031,a.aaz217,a.aaz216,a.akc264,a.aka151,a.ake039 from Kc25 a,Ac01 b where a.aac001 = b.aac001 and a.aka130='21' and a.ake035=0 and a.ake029=0 and (a.eke024=0 or a.eke024 is null)");
/*  44 */     if (qemDTO.getAaz107() != null) {
/*  45 */       sql.append(" and a.aaz107=" + qemDTO.getAaz107());
/*     */     }
/*  47 */     if (qemDTO.getAac001() != null) {
/*  48 */       sql.append(" and a.aac001=" + qemDTO.getAac001());
/*     */     }
/*  50 */     if (!qemDTO.getAae030().equals("")) {
/*  51 */       Long aae030 = DateUtil.strDateToNum(qemDTO.getAae030());
/*  52 */       sql.append("and a.aae030>=" + aae030);
/*     */     } 
/*  54 */     if (!qemDTO.getAae031().equals("")) {
/*  55 */       Long aae031 = DateUtil.strDateToNum(qemDTO.getAae031());
/*  56 */       sql.append("and a.aae031<=" + aae031);
/*     */     } 
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Query query = sess.createQuery(sql.toString());
/*  60 */     List<?> queryList = query.list();
/*  61 */     if (queryList.size() == 0) {
/*  62 */       return queryList;
/*     */     }
/*  64 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryGrid1Info(Long aaz216) throws AppException {
/*  75 */     StringBuffer sql = new StringBuffer();
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     sql.append("select a.ake006,a.aka074,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.akc268,a.eke022 from Kc22 a where a.aaz216=" + aaz216);
/*  78 */     Query query = sess.createQuery(sql.toString());
/*  79 */     List<?> queryList = query.list();
/*  80 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO doCount(MedReiRegInfDTO mrriDTO) throws AppException {
/*  90 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  94 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/*  97 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDBIGCARE.P_ComputeSubsidy(?,?,?,?) }");
/*     */       
/*  99 */       proc.setLong(1, mrriDTO.getAaz217().longValue());
/* 100 */       proc.registerOutParameter(2, 4);
/* 101 */       proc.registerOutParameter(3, 4);
/* 102 */       proc.registerOutParameter(4, 12);
/* 103 */       proc.execute();
/* 104 */       mfpsDTO.setAaz216(Long.valueOf(proc.getLong(2)));
/* 105 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 106 */       if (retcode.intValue() < 0) {
/* 107 */         throw new AppException(proc.getString(4));
/*     */       }
/* 109 */     } catch (SQLException sQLException) {
/* 110 */       throw new AppException(sQLException.toString());
/*     */     } 
/*     */     
/* 113 */     sess.flush();
/* 114 */     List<Kci5> kci5List1 = sess.createQuery("from Kci5 b where b.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 115 */     for (int i = 0; i < kci5List1.size(); i++) {
/* 116 */       sess.refresh(kci5List1.get(i));
/*     */     }
/*     */ 
/*     */     
/* 120 */     List<Kci8> queryList = sess.createQuery("from Kci8 a where a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/*     */     
/* 122 */     mfpsDTO.setKci5List1(kci5List1);
/* 123 */     mfpsDTO.setQueryList(queryList);
/*     */     
/* 125 */     sess.flush();
/* 126 */     Double a = new Double(0.0D);
/* 127 */     List<Kci6> kci6List1 = sess.createQuery("from Kci6 a where a.eka014='02' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 128 */     if (kci6List1.size() <= 0) {
/* 129 */       mfpsDTO.setAae019_b(a);
/*     */     } else {
/* 131 */       for (int j = 0; j < kci6List1.size(); j++)
/*     */       {
/* 133 */         a = Double.valueOf(a.doubleValue() + ((Kci6)kci6List1.get(j)).getAae019().doubleValue());
/*     */       }
/* 135 */       mfpsDTO.setAae019_b(a);
/*     */     } 
/* 137 */     Double b = new Double(0.0D);
/* 138 */     List<Kci6> kci6List2 = sess.createQuery("from Kci6 a where a.eka014='01' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 139 */     if (kci6List2.size() <= 0) {
/* 140 */       mfpsDTO.setAae019_t(b);
/*     */     } else {
/* 142 */       for (int j = 0; j < kci6List2.size(); j++)
/*     */       {
/* 144 */         b = Double.valueOf(b.doubleValue() + ((Kci6)kci6List2.get(j)).getAae019().doubleValue());
/*     */       }
/* 146 */       mfpsDTO.setAae019_t(b);
/*     */     } 
/* 148 */     Double c = new Double(0.0D);
/* 149 */     List<Kci6> kci6List3 = sess.createQuery("from Kci6 a where a.eka014='03' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 150 */     if (kci6List3.size() <= 0) {
/* 151 */       mfpsDTO.setAae019_d(c);
/*     */     } else {
/* 153 */       for (int j = 0; j < kci6List3.size(); j++)
/*     */       {
/* 155 */         c = Double.valueOf(c.doubleValue() + ((Kci6)kci6List3.get(j)).getAae019().doubleValue());
/*     */       }
/* 157 */       mfpsDTO.setAae019_d(c);
/*     */     } 
/* 159 */     Double d = new Double(0.0D);
/* 160 */     List<Kci6> kci6List4 = sess.createQuery("from Kci6 a where a.eka014='06' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 161 */     if (kci6List4.size() <= 0) {
/* 162 */       mfpsDTO.setAae019_z(d);
/*     */     } else {
/* 164 */       for (int j = 0; j < kci6List4.size(); j++)
/*     */       {
/* 166 */         d = Double.valueOf(d.doubleValue() + ((Kci6)kci6List4.get(j)).getAae019().doubleValue());
/*     */       }
/* 168 */       mfpsDTO.setAae019_z(d);
/*     */     } 
/* 170 */     Double e = new Double(0.0D);
/* 171 */     List<Kci6> kci6List5 = sess.createQuery("from Kci6 a where a.eka014='05' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 172 */     if (kci6List5.size() <= 0) {
/* 173 */       mfpsDTO.setAae019_l(e);
/*     */     } else {
/* 175 */       for (int j = 0; j < kci6List5.size(); j++)
/*     */       {
/* 177 */         e = Double.valueOf(e.doubleValue() + ((Kci6)kci6List5.get(j)).getAae019().doubleValue());
/*     */       }
/* 179 */       mfpsDTO.setAae019_l(e);
/*     */     } 
/* 181 */     Double f = new Double(0.0D);
/* 182 */     List<Kci6> kci6List6 = sess.createQuery("from Kci6 a where a.eka014='07' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 183 */     if (kci6List6.size() <= 0) {
/* 184 */       mfpsDTO.setAae019_g(f);
/*     */     } else {
/* 186 */       for (int j = 0; j < kci6List6.size(); j++)
/*     */       {
/* 188 */         f = Double.valueOf(f.doubleValue() + ((Kci6)kci6List6.get(j)).getAae019().doubleValue());
/*     */       }
/* 190 */       mfpsDTO.setAae019_g(f);
/*     */     } 
/* 192 */     return mfpsDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO doSave(MedReiRegInfDTO mrriDTO) throws AppException {
/* 197 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 198 */     mfpsDTO.setAaz217(mrriDTO.getAaz217());
/* 199 */     mfpsDTO.setAaz216(mrriDTO.getAaz216());
/* 200 */     HBSession sess = HBUtil.getHBSession();
/* 201 */     List<Kci5> kci5List = sess.createQuery("from Kci5 where aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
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
/* 216 */     sess.flush();
/*     */     
/* 218 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 221 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDBIGCARE.p_SaveSubsidy(?,?,?) }");
/*     */       
/* 223 */       proc.setLong(1, mrriDTO.getAaz216().longValue());
/* 224 */       proc.registerOutParameter(2, 4);
/* 225 */       proc.registerOutParameter(3, 12);
/* 226 */       proc.execute();
/* 227 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 228 */       if (retcode.intValue() < 0) {
/* 229 */         throw new AppException(proc.getString(3));
/*     */       }
/* 231 */     } catch (SQLException e) {
/* 232 */       throw new AppException(e.toString());
/*     */     } 
/* 234 */     return mfpsDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\retiredtwotimereimbursement\bs\RetiredTwoTimeReimbursementBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
