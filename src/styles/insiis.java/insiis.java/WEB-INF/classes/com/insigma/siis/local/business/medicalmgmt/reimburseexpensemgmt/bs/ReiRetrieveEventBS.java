/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci5;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci6;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci8;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ public class ReiRetrieveEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private MedReiRegInfDTO mrriDTO;
/*     */   
/*     */   public MedReiRegInfDTO getMrriDTO() {
/*  49 */     return this.mrriDTO;
/*     */   }
/*     */   
/*     */   public void setMrriDTO(MedReiRegInfDTO mrriDTO) {
/*  53 */     this.mrriDTO = mrriDTO;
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
/*  64 */     StringBuffer sql = new StringBuffer();
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     sql.append("select a.eac001,a.aac003,a.aka130,a.akc021,a.ekc005,a.aae030,a.aae031,a.aaz217,a.aaz216,a.akb081,a.aka151,a.ake039 from Kc24 a where a.aka130='21' and a.ake010<20080701 and a.ake035=0 and a.ake029=0 and (a.eke024=0 or a.eke024 is null) and a.ekz042 is null ");
/*  67 */     if (qemDTO.getAaz107() != null) {
/*  68 */       sql.append(" and a.aaz107=" + qemDTO.getAaz107());
/*     */     }
/*  70 */     if (qemDTO.getAac001() != null) {
/*  71 */       sql.append(" and a.aac001=" + qemDTO.getAac001());
/*     */     }
/*  73 */     if (!qemDTO.getAae030().equals("")) {
/*  74 */       Long aae030 = DateUtil.strDateToNum(qemDTO.getAae030());
/*  75 */       sql.append("and a.aae030>=" + aae030);
/*     */     } 
/*  77 */     if (!qemDTO.getAae031().equals("")) {
/*  78 */       Long aae031 = DateUtil.strDateToNum(qemDTO.getAae031());
/*  79 */       sql.append("and a.aae031<=" + aae031);
/*     */     } 
/*  81 */     Query query = sess.createQuery(sql.toString());
/*  82 */     List<?> queryList = query.list();
/*  83 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> queryGrid1Info(Long aaz217) throws AppException {
/*  94 */     StringBuffer sql = new StringBuffer();
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     sql.append("select a.ake006,a.aka074,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.eke006,a.eke008,a.akc268,a.eke022,a.aaz231 from Kc22 a where a.aaz217=" + aaz217);
/*  97 */     Query query = sess.createQuery(sql.toString());
/*  98 */     List<?> queryList = query.list();
/*  99 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO doCount(MedReiRegInfDTO mrriDTO) throws AppException {
/* 109 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 110 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 113 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 116 */       CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.P_ComputeSubsidy(?,?,?,?) }");
/*     */       
/* 118 */       proc.setLong(1, mrriDTO.getAaz217().longValue());
/* 119 */       proc.registerOutParameter(2, 4);
/* 120 */       proc.registerOutParameter(3, 4);
/* 121 */       proc.registerOutParameter(4, 12);
/* 122 */       proc.execute();
/* 123 */       mfpsDTO.setAaz216(Long.valueOf(proc.getLong(2)));
/* 124 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 125 */       if (retcode.intValue() < 0) {
/* 126 */         throw new AppException(proc.getString(4));
/*     */       }
/* 128 */     } catch (SQLException sQLException) {
/* 129 */       throw new AppException(sQLException.toString());
/*     */     } 
/*     */     
/* 132 */     sess.flush();
/* 133 */     List<Kci5> kci5List1 = sess.createQuery("from Kci5 b where b.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 134 */     for (int i = 0; i < kci5List1.size(); i++) {
/* 135 */       sess.refresh(kci5List1.get(i));
/*     */     }
/*     */ 
/*     */     
/* 139 */     List<Kci8> queryList = sess.createQuery("from Kci8 a where a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/*     */     
/* 141 */     mfpsDTO.setKci5List1(kci5List1);
/* 142 */     mfpsDTO.setQueryList(queryList);
/*     */     
/* 144 */     sess.flush();
/* 145 */     Double a = new Double(0.0D);
/* 146 */     List<Kci6> kci6List1 = sess.createQuery("from Kci6 a where a.eka014='02' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 147 */     if (kci6List1.size() <= 0) {
/* 148 */       mfpsDTO.setAae019_b(a);
/*     */     } else {
/* 150 */       for (int j = 0; j < kci6List1.size(); j++)
/*     */       {
/* 152 */         a = Double.valueOf(a.doubleValue() + ((Kci6)kci6List1.get(j)).getAae019().doubleValue());
/*     */       }
/* 154 */       mfpsDTO.setAae019_b(a);
/*     */     } 
/* 156 */     Double b = new Double(0.0D);
/* 157 */     List<Kci6> kci6List2 = sess.createQuery("from Kci6 a where a.eka014='01' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 158 */     if (kci6List2.size() <= 0) {
/* 159 */       mfpsDTO.setAae019_t(b);
/*     */     } else {
/* 161 */       for (int j = 0; j < kci6List2.size(); j++)
/*     */       {
/* 163 */         b = Double.valueOf(b.doubleValue() + ((Kci6)kci6List2.get(j)).getAae019().doubleValue());
/*     */       }
/* 165 */       mfpsDTO.setAae019_t(b);
/*     */     } 
/* 167 */     Double c = new Double(0.0D);
/* 168 */     List<Kci6> kci6List3 = sess.createQuery("from Kci6 a where a.eka014='03' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 169 */     if (kci6List3.size() <= 0) {
/* 170 */       mfpsDTO.setAae019_d(c);
/*     */     } else {
/* 172 */       for (int j = 0; j < kci6List3.size(); j++)
/*     */       {
/* 174 */         c = Double.valueOf(c.doubleValue() + ((Kci6)kci6List3.get(j)).getAae019().doubleValue());
/*     */       }
/* 176 */       mfpsDTO.setAae019_d(c);
/*     */     } 
/* 178 */     Double d = new Double(0.0D);
/* 179 */     List<Kci6> kci6List4 = sess.createQuery("from Kci6 a where a.eka014='06' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 180 */     if (kci6List4.size() <= 0) {
/* 181 */       mfpsDTO.setAae019_z(d);
/*     */     } else {
/* 183 */       for (int j = 0; j < kci6List4.size(); j++)
/*     */       {
/* 185 */         d = Double.valueOf(d.doubleValue() + ((Kci6)kci6List4.get(j)).getAae019().doubleValue());
/*     */       }
/* 187 */       mfpsDTO.setAae019_z(d);
/*     */     } 
/* 189 */     Double e = new Double(0.0D);
/* 190 */     List<Kci6> kci6List5 = sess.createQuery("from Kci6 a where a.eka014='05' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 191 */     if (kci6List5.size() <= 0) {
/* 192 */       mfpsDTO.setAae019_l(e);
/*     */     } else {
/* 194 */       for (int j = 0; j < kci6List5.size(); j++)
/*     */       {
/* 196 */         e = Double.valueOf(e.doubleValue() + ((Kci6)kci6List5.get(j)).getAae019().doubleValue());
/*     */       }
/* 198 */       mfpsDTO.setAae019_l(e);
/*     */     } 
/* 200 */     Double f = new Double(0.0D);
/* 201 */     List<Kci6> kci6List6 = sess.createQuery("from Kci6 a where a.eka014='07' and a.aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 202 */     if (kci6List6.size() <= 0) {
/* 203 */       mfpsDTO.setAae019_g(f);
/*     */     } else {
/* 205 */       for (int j = 0; j < kci6List6.size(); j++)
/*     */       {
/* 207 */         f = Double.valueOf(f.doubleValue() + ((Kci6)kci6List6.get(j)).getAae019().doubleValue());
/*     */       }
/* 209 */       mfpsDTO.setAae019_g(f);
/*     */     } 
/* 211 */     return mfpsDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedFundPaySectionDTO doSave(MedReiRegInfDTO mrriDTO) throws AppException {
/* 216 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 217 */     mfpsDTO.setAaz217(mrriDTO.getAaz217());
/* 218 */     mfpsDTO.setAaz216(mrriDTO.getAaz216());
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     List<Kci5> kci5List = sess.createQuery("from Kci5 where aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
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
/* 235 */     sess.flush();
/*     */     
/* 237 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 240 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_SaveSubsidy(?,?,?) }");
/*     */       
/* 242 */       proc.setLong(1, mrriDTO.getAaz216().longValue());
/* 243 */       proc.registerOutParameter(2, 4);
/* 244 */       proc.registerOutParameter(3, 12);
/* 245 */       proc.execute();
/* 246 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 247 */       if (retcode.intValue() < 0) {
/* 248 */         throw new AppException(proc.getString(3));
/*     */       }
/* 250 */     } catch (SQLException e) {
/* 251 */       throw new AppException(e.toString());
/*     */     } 
/* 253 */     return mfpsDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReiRetrieveEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
