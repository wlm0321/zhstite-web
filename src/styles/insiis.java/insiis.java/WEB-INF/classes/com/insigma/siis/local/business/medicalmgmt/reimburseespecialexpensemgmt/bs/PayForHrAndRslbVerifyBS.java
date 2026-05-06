/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcl8;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class PayForHrAndRslbVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/*  43 */     StringBuffer sql = new StringBuffer();
/*     */     
/*  45 */     if (pfesdto.getAae016().equals("1"))
/*     */     {
/*  47 */       sql.append("select a.ekz009,a.elc007,a.aae133,a.aae136,a.eke103    ,a.aae001,d.aab004 ,o.opseno from kcl9 a,Operationaudit o,Sbds_Userlog s, kcl8 b  ,ae10 d where a.ekz009=b.ekz009 and o.opseno=s.opseno and o.seno=a.aaz002 and o.seno=a.aaz002  and a.aaz001=d.aaz001  and a.aae016=" + pfesdto.getAae016());
/*     */     }
/*  49 */     if (pfesdto.getAae016().equals("0") || pfesdto.getAae016().equals("2"))
/*     */     {
/*  51 */       sql.append("select a.ekz009,a.elc007,a.aae133,a.aae136,a.eke103   ,a.aae001,d.aab004 ,o.opseno from kci9 a,Operationaudit o,Sbds_Userlog s, kcib b  ,ae10 d where a.ekz009=b.ekz009 and o.opseno=s.opseno and o.seno=a.aaz002 and o.seno=a.aaz002  and a.aaz001=d.aaz001  and a.aae016=" + pfesdto.getAae016());
/*     */     }
/*  53 */     if (pfesdto.getAac001() != null && !pfesdto.getAac001().equals("")) {
/*  54 */       sql.append(" and a.aac001 = " + pfesdto.getAac001());
/*     */     }
/*  56 */     if (pfesdto.getAaz001() != null && !pfesdto.getAaz001().equals("")) {
/*  57 */       sql.append(" and a.aaz001 = " + pfesdto.getAaz001());
/*     */     }
/*  59 */     if (pfesdto.getAae036_str() != null && !pfesdto.getAae036_str().equals(""))
/*     */     {
/*  61 */       sql.append(" and  TO_CHAR(a.aae036,'yyyymmdd' )>= '" + pfesdto.getAae036_str() + "'");
/*     */     }
/*  63 */     if (pfesdto.getAke010_ed() != null && !pfesdto.getAke010_ed().equals(""))
/*     */     {
/*  65 */       sql.append(" and TO_CHAR(a.aae036,'yyyymmdd' )< '" + pfesdto.getAae036_end() + "'");
/*     */     }
/*     */     
/*  68 */     sql.append(" group by a.ekz009,a.elc007,a.aae133,a.aae136,a.eke103 ,a.aae001,d.aab004 ,o.opseno ");
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  71 */     List<?> queryList = sQLQuery.list();
/*  72 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kcl9 audit(Long ekz009, String eke103) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     Query query1 = sess.createQuery("from Kci9 a where a.ekz009 = '" + ekz009 + "'");
/*  84 */     List<Kci9> queryList1 = query1.list();
/*  85 */     Kci9 kci9 = queryList1.get(0);
/*  86 */     kci9.setAae016("1");
/*  87 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */     kci9.setAae015(HBUtil.getSysdate());
/*  89 */     sess.update(kci9);
/*  90 */     Kcl9 kcl9 = new Kcl9();
/*  91 */     CopyIgnoreProperty.copy(kci9, kcl9);
/*  92 */     sess.save(kcl9);
/*  93 */     sess.delete(kci9);
/*  94 */     query1 = sess.createQuery("from Kcib a where a.ekz009 = '" + ekz009 + "'");
/*  95 */     List<Kcib> queryList = query1.list();
/*  96 */     Kcib kcib = queryList.get(0);
/*  97 */     Kcl8 kcl8 = new Kcl8();
/*  98 */     CopyIgnoreProperty.copy(kcib, kcl8);
/*  99 */     sess.save(kcl8);
/* 100 */     sess.delete(kcib);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, kci9.getAaz002());
/*     */     
/* 111 */     OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/*     */     
/* 113 */     FinancePayDTO fp = new FinancePayDTO();
/* 114 */     fp.setAaa121(ae02.getAaa121());
/* 115 */     fp.setAaz002(ae02.getAaz002());
/* 116 */     fp.setAae002(ae02.getAae002());
/* 117 */     fp.setAae145(eke103);
/* 118 */     fp.setEad031(kci9.getElc007());
/* 119 */     if (kci9.getEke103().equals("3")) {
/* 120 */       fp.setAac001(kcib.getAac001());
/*     */     } else {
/* 122 */       fp.setAac001(new Long(0L));
/*     */     } 
/*     */     
/* 125 */     fp.setAaz001(kci9.getAaz001());
/* 126 */     fp.setAae011(kci9.getAae011());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 133 */     PersonPublicBS ppbs = new PersonPublicBS();
/* 134 */     fpa.setAab019(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab019());
/* 135 */     fpa.setAab020(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab020());
/* 136 */     fpa.setAab004(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab004());
/* 137 */     fpa.setAab001(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab001());
/* 138 */     fpa.setEac001(ppbs.findPersonInfo(kcib.getAac001()).getEac001());
/* 139 */     fpa.setAac003(ppbs.findPersonInfo(kcib.getAac001()).getAac003());
/* 140 */     fpa.setEae021(kcib.getAaz159().toString());
/* 141 */     fpa.setAae133(kci9.getAae133());
/* 142 */     fpa.setAae136(kci9.getAae136());
/* 143 */     fpa.setAaa121(ae02.getAaa121());
/*     */     
/* 145 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 146 */     String subAab019 = fpa.getAab019().substring(0, 1);
/* 147 */     if (subAab019.equals("1") || subAab019.equals("2") || 
/* 148 */       subAab019.equals("3")) {
/*     */       
/* 150 */       if (subAab019.equals("2")) {
/* 151 */         fpidto.setAaa157("203125");
/*     */       }
/* 153 */       if (subAab019.equals("3")) {
/* 154 */         fpidto.setAaa157("203124");
/*     */       }
/* 156 */       if (subAab019.equals("1"))
/*     */       {
/* 158 */         if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 159 */           fpa.getAab020().substring(0, 1).equals("2") || 
/* 160 */           fpa.getAab020().substring(0, 1).equals("3")) {
/* 161 */           if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 162 */             fpa.getAab020().substring(0, 1).equals("2")) {
/* 163 */             fpidto.setAaa157("203121");
/*     */           }
/* 165 */           if (fpa.getAab020().substring(0, 1).equals("3")) {
/* 166 */             fpidto.setAaa157("203122");
/*     */           }
/*     */         } else {
/* 169 */           fpidto.setAaa157("203126");
/*     */         } 
/*     */       }
/*     */     } else {
/*     */       
/* 174 */       fpidto.setAaa157("203126");
/*     */     } 
/* 176 */     fpidto.setEad018(kci9.getElc007());
/*     */ 
/*     */ 
/*     */     
/* 180 */     StringBuffer sb = new StringBuffer();
/* 181 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 182 */     sb.append(jsonin.toString());
/* 183 */     sb.append(";");
/* 184 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 185 */     sb.append(jsonarr.toString());
/* 186 */     sb.append(";");
/* 187 */     jsonin = JSONObject.fromObject(fpa);
/* 188 */     sb.append(jsonin.toString());
/* 189 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 190 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 191 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 192 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     return kcl9;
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
/*     */   public void unAudit(Long ekz009) throws AppException {
/* 278 */     HBSession sess = HBUtil.getHBSession();
/* 279 */     Query query1 = sess.createQuery("from Kci9 a where a.ekz009 = '" + ekz009 + "'");
/* 280 */     List<Kci9> queryList1 = query1.list();
/* 281 */     Kci9 kci9 = queryList1.get(0);
/* 282 */     kci9.setAae016("2");
/* 283 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 284 */     kci9.setAae015(HBUtil.getSysdate());
/* 285 */     sess.update(kci9);
/*     */   }
/*     */   public List queryDetailDept(PayForEspeialServantDTO pfesdto) {
/* 288 */     HBSession sess = HBUtil.getHBSession();
/* 289 */     if (pfesdto.getAae016().equals("1")) {
/* 290 */       SQLQuery sQLQuery1 = sess.createSQLQuery("select  b.elc007, c.eac001, c.aac003   ,d.aab004  from kcl8 b,ae10 d ,ac01 c where b.aaz001=d.aaz001 and c.aac001=b.aac001 and   ekz009=" + pfesdto.getEkz009());
/*     */     }
/* 292 */     SQLQuery sQLQuery = sess.createSQLQuery("select  b.elc007, c.eac001, c.aac003   ,d.aab004  from kcib b,ae10 d ,ac01 c where b.aaz001=d.aaz001 and c.aac001=b.aac001 and   ekz009=" + pfesdto.getEkz009());
/* 293 */     List<?> queryList = sQLQuery.list();
/* 294 */     return queryList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForHrAndRslbVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
