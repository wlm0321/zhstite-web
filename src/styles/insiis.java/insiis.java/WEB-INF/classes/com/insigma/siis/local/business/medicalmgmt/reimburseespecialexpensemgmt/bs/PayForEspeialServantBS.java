/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class PayForEspeialServantBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Kci9 save(PayForEspeialServantDTO reDTO) throws AppException {
/*  47 */     Kci9 kci9 = new Kci9();
/*  48 */     Long ekz009 = new Long(HBUtil.getSequence("SQ_EKZ009"));
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     kci9.setAaz002(reDTO.getAaz002());
/*  51 */     kci9.setAaz308(reDTO.getAaz308());
/*  52 */     kci9.setEkz009(reDTO.getEkz009());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     kci9.setAae011(reDTO.getAae011());
/*  63 */     kci9.setAae036(reDTO.getAae036());
/*  64 */     kci9.setAae013(reDTO.getAae013());
/*  65 */     kci9.setAae016("0");
/*  66 */     kci9.setEkz009(ekz009);
/*  67 */     sess.save(kci9);
/*  68 */     return kci9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> applyQuery(PayForEspeialServantDTO pfesdto) throws AppException {
/*  79 */     StringBuffer sql = new StringBuffer();
/*  80 */     sql.append("select a.aac001,b.aac003,a.elc007,a.aae013,a.aae011,a.aae036,a.ekz009,a.aae016 from Kci9 a,Ac01 b where 1=1 and a.eka019 = '31' and b.aac001 = a.aac001 and a.aae016 = '0' and a.aae001 = " + pfesdto.getAae001());
/*  81 */     if (pfesdto.getAac001() != null) {
/*  82 */       sql.append(" and a.aac001 = " + pfesdto.getAac001());
/*     */     }
/*  84 */     if (pfesdto.getAac003() != null && !pfesdto.getAac003().equals("")) {
/*  85 */       sql.append(" and b.aac003 like '%" + pfesdto.getAac003() + "%'");
/*     */     }
/*  87 */     if (pfesdto.getAae135() != null && !pfesdto.getAae135().equals("")) {
/*  88 */       sql.append(" and c.aae135 like '%" + pfesdto.getAae135() + "%'");
/*     */     }
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     Query query = sess.createQuery(sql.toString());
/*  92 */     if (query.list().isEmpty()) {
/*  93 */       throw new AppException("鎶辨瓑!鏈壘鍒扮浉搴旂殑淇℃伅!");
/*     */     }
/*  95 */     return query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long ekz009) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Kci9 kci9 = new Kci9();
/* 106 */     StringBuffer sql = new StringBuffer();
/* 107 */     sql.append("from Kci9 a where  a.ekz009 = '" + ekz009 + "'");
/* 108 */     Query query = sess.createQuery(sql.toString());
/* 109 */     kci9 = query.list().get(0);
/* 110 */     kci9.setAae016("1");
/* 111 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 112 */     kci9.setAae015(HBUtil.getSysdate());
/* 113 */     sess.update(kci9);
/* 114 */     Kcl9 kcl9 = new Kcl9();
/* 115 */     CopyIgnoreProperty.copy(kci9, kcl9);
/* 116 */     sess.save(kcl9);
/*     */ 
/*     */     
/* 119 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, kci9.getAaz002());
/* 120 */     PersonPublicBS ppbs = new PersonPublicBS();
/* 121 */     OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 122 */     FinancePayDTO fp = new FinancePayDTO();
/* 123 */     fp.setAaa121(ae02.getAaa121());
/* 124 */     fp.setAaz002(ae02.getAaz002());
/* 125 */     fp.setAae002(ae02.getAae002());
/* 126 */     fp.setAae145("0");
/* 127 */     fp.setEad031(kcl9.getElc007());
/* 128 */     fp.setAaz001(kci9.getAaz001());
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
/* 148 */     StringBuffer sb = new StringBuffer();
/* 149 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 150 */     sb.append(jsonin.toString());
/* 151 */     sb.append(";");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     sb.append(jsonin.toString());
/* 157 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 158 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 159 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 160 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean isAppGra(PayForEspeialServantDTO reDTO) {
/* 168 */     Long aac001 = reDTO.getAac001();
/* 169 */     String aae001 = reDTO.getAae001();
/* 170 */     StringBuffer sql = new StringBuffer();
/* 171 */     sql.append("from Kci9 a where  a.aac001 = '" + aac001 + "'");
/* 172 */     sql.append(" and a.aae001 = '" + aae001 + "'");
/* 173 */     HBSession sess = HBUtil.getHBSession();
/* 174 */     Query query = sess.createQuery(sql.toString());
/* 175 */     if (query.list().isEmpty()) {
/* 176 */       return Boolean.valueOf(false);
/*     */     }
/* 178 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double subCardNum(PayForEspeialServantDTO reDTO) throws AppException {
/* 187 */     Long aac001 = reDTO.getAac001();
/* 188 */     String aae001 = reDTO.getAae001();
/* 189 */     StringBuffer sql = new StringBuffer();
/* 190 */     sql.append("select sum(a.akb067) from Kc24 a where a.aac001 = '" + aac001 + "'");
/* 191 */     sql.append(" and a.eke054 = '" + aae001 + "'");
/* 192 */     HBSession sess = HBUtil.getHBSession();
/* 193 */     Query query = sess.createQuery(sql.toString());
/* 194 */     Double ndxjzc = query.list().get(0);
/* 195 */     if (ndxjzc == null) {
/* 196 */       ndxjzc = Double.valueOf(0.0D);
/*     */     }
/* 198 */     StringBuffer sql1 = new StringBuffer();
/* 199 */     sql1.append("select sum(a.aae019) from Ac59 a where a.aac001 = '" + aac001 + "'");
/* 200 */     sql1.append(" and a.aae001 = '" + aae001 + "'");
/* 201 */     sql1.append(" and a.aaa097 in ('001','002','003','004','005')");
/* 202 */     Query query1 = sess.createQuery(sql1.toString());
/* 203 */     Double dnzhhr = query1.list().get(0);
/* 204 */     if (dnzhhr == null) {
/* 205 */       dnzhhr = Double.valueOf(0.0D);
/*     */     }
/* 207 */     return ndxjzc.doubleValue() - dnzhhr.doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double subPro(PayForEspeialServantDTO reDTO) throws AppException {
/* 216 */     Long eaa021 = new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyymm"));
/* 217 */     YearPolicyParaBS yppbs = new YearPolicyParaBS();
/* 218 */     return yppbs.getYearPolicyPara("22", eaa021);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unAudit(Long ekz009) {
/* 225 */     HBSession sess = HBUtil.getHBSession();
/* 226 */     Kci9 kci9 = new Kci9();
/* 227 */     StringBuffer sql = new StringBuffer();
/* 228 */     sql.append("from Kci9 a where  a.ekz009 = '" + ekz009 + "'");
/* 229 */     Query query = sess.createQuery(sql.toString());
/* 230 */     kci9 = query.list().get(0);
/* 231 */     sess.delete(kci9);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForEspeialServantBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
