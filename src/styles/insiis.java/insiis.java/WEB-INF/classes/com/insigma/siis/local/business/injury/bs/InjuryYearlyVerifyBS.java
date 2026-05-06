/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryYearlyFinanceDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.MonthSettlementDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf27;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf33;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InjuryYearlyVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(InjuryYearlyDTO redto) throws AppException {
/*  35 */     String sql = "";
/*  36 */     String sql1 = "";
/*  37 */     if (redto.getAaz107() != null) {
/*  38 */       sql1 = String.valueOf(sql1) + " and a.aaz107=" + redto.getAaz107();
/*     */     }
/*  40 */     if (redto.getAka018() != null && !redto.getAka018().equals("")) {
/*  41 */       sql1 = String.valueOf(sql1) + " and a.aka018=" + redto.getAka018();
/*     */     }
/*  43 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030().substring(0, 7));
/*  44 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031().substring(0, 7));
/*  45 */     sql = " select b.aaz107,b.akb020,b.aae044 ,a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042, a.aka028 ,a.aka018 ,ekz002 from kf27 a  ,kb01 b  where a.aka018 in('1','2' ) and a.aae140='20' and aka028='0' and a.aaz107=b.aaz107 and  ((a.aae041<=" + 
/*     */ 
/*     */ 
/*     */       
/*  49 */       aae030 + " and a.aae042>" + aae030 + ") or " + 
/*  50 */       " (a.aae041<=" + aae031 + " and a.aae042>=" + aae031 + ") or (a.aae041>" + aae030 + " and a.aae042<" + aae031 + "))" + 
/*  51 */       " and  b.akb022 = '1'  " + sql1;
/*     */ 
/*     */     
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  56 */     List<?> queryList = sQLQuery.list();
/*     */ 
/*     */     
/*  59 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InjuryYearlyDTO redto) throws Exception {
/*  68 */     StringBuffer sql = new StringBuffer();
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     sql.append(" from Kf27 a where a.ekz002 = " + redto.getEkz002());
/*  71 */     Kf27 kf27 = (Kf27)sess.createQuery(sql.toString()).uniqueResult();
/*  72 */     kf27.setAka018("2");
/*  73 */     kf27.setAae016("1");
/*  74 */     kf27.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  75 */     kf27.setAae015(HBUtil.getSysdate());
/*  76 */     Kf33 kf33 = new Kf33();
/*     */     
/*  78 */     CopyIgnoreProperty.copy(kf27, kf33);
/*  79 */     kf33.setAkc264(redto.getAkc264());
/*  80 */     kf33.setEkb011(redto.getEkb011());
/*  81 */     sess.save(kf33);
/*  82 */     kf27.setAkc264(redto.getAkc264());
/*  83 */     kf27.setEkb011(redto.getEkb011());
/*  84 */     sess.save(kf27);
/*  85 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, kf27.getAaz002());
/*  86 */     FinancePayDTO fp = new FinancePayDTO();
/*  87 */     fp.setAaa121(ae02.getAaa121());
/*  88 */     fp.setAaz002(ae02.getAaz002());
/*  89 */     fp.setAae002(ae02.getAae002());
/*  90 */     fp.setAae145("");
/*  91 */     fp.setEad031(kf33.getAkc264());
/*  92 */     fp.setAae003(kf33.getAke056());
/*  93 */     fp.setAae011(kf33.getAae011());
/*     */     
/*  95 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*  96 */     fpidto.setEad018(kf33.getAkc264());
/*  97 */     String s = "select aaa157 from Ka25 where eka014='99' and eke107='" + kf33.getAaz107() + "' ";
/*  98 */     String aaa157 = sess.createSQLQuery(s).uniqueResult().toString();
/*  99 */     fpidto.setAaa157(aaa157);
/*     */     
/* 101 */     InjuryYearlyFinanceDTO ayf = new InjuryYearlyFinanceDTO();
/* 102 */     s = "from Kb01 where aaz107=" + kf33.getAaz107();
/* 103 */     List<Kb01> kb01List = sess.createQuery(s).list();
/* 104 */     if (kb01List.size() == 0);
/*     */ 
/*     */     
/* 107 */     Kb01 kb01 = kb01List.get(0);
/* 108 */     ayf.setAaz107(kb01.getAaz107());
/* 109 */     ayf.setAkb020(kb01.getAkb020());
/* 110 */     ayf.setAae044(kb01.getAae044());
/*     */     
/* 112 */     StringBuffer sb = new StringBuffer();
/* 113 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 114 */     sb.append(jsonin.toString());
/* 115 */     sb.append(";");
/* 116 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 117 */     sb.append(jsonarr.toString());
/* 118 */     sb.append(";");
/* 119 */     jsonin = JSONObject.fromObject(ayf);
/* 120 */     sb.append(jsonin.toString());
/* 121 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 122 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 123 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 124 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsave(InjuryYearlyDTO redto) {
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     StringBuffer sql = new StringBuffer();
/* 135 */     sql.append(" from Kf27 a where a.ekz002 = " + redto.getEkz002());
/* 136 */     Kf27 kf27 = (Kf27)sess.createQuery(sql.toString()).uniqueResult();
/* 137 */     kf27.setAka018("3");
/* 138 */     kf27.setAae016("2");
/* 139 */     sess.update(kf27);
/*     */   }
/*     */   
/*     */   public List allocateYearlyList(InjuryYearlyDTO redto) throws AppException {
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     List<MonthSettlementDTO> return_List = new ArrayList<MonthSettlementDTO>();
/* 145 */     Long aae030 = DateUtil.strDateToNum(redto.getAae030());
/* 146 */     Long aae031 = DateUtil.strDateToNum(redto.getAae031());
/* 147 */     String sql = "  from Kf30 where eke108='30' and (SUBSTR(To_Char(aae030),1,6)>='" + aae030 + "' and SUBSTR(To_Char(aae030),1,6)<='" + aae031 + "'   or aae031 is null ) and aka018 ='2' and aaz107=" + redto.getAaz107() + " ";
/* 148 */     List<Kf30> list = sess.createQuery(sql).list();
/* 149 */     if (list.size() == 0);
/*     */ 
/*     */ 
/*     */     
/* 153 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryYearlyVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
