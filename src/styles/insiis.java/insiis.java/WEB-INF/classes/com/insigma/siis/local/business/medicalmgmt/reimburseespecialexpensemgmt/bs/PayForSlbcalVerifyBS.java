/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspeialServantDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcl8;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class PayForSlbcalVerifyBS
/*     */ {
/*     */   public List<?> query(PayForEspeialServantDTO pfesdto) throws AppException {
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     if (pfesdto.getAae016().equals("1")) {
/*  39 */       sql.append("select a.ekz009,a.elc007,a.aae133,a.aae136,a.eke103 ,c.eac001  ,a.aae001,d.aab004 ,o.opseno,c.aac003 ,e.aab004 aab0041,e.aae044  from kcl9 a,Operationaudit o,Sbds_Userlog s, kcl8 b  ,ae10 d ,ac01 c,ke10_lx e where b.aac001=e.aac001 and  a.ekz009=b.ekz009 and c.aac001=b.aac001   and o.opseno=s.opseno and o.seno=a.aaz002 and o.seno=a.aaz002  and a.aaz001=d.aaz001 ");
/*     */     } else {
/*     */       
/*  42 */       sql.append("select a.ekz009,a.elc007,a.aae133,a.aae136,a.eke103 ,c.eac001  ,a.aae001,d.aab004 ,o.opseno,c.aac003 ,e.aab004 aab0041,e.aae044  from kci9 a,Operationaudit o,Sbds_Userlog s, kcib b  ,ae10 d ,ac01 c,ke10_lx e where b.aac001=e.aac001 and  a.ekz009=b.ekz009 and c.aac001=b.aac001   and o.opseno=s.opseno and o.seno=a.aaz002 and o.seno=a.aaz002  and a.aaz001=d.aaz001 ");
/*     */     } 
/*     */ 
/*     */     
/*  46 */     if (pfesdto.getAac001() != null && !pfesdto.getAac001().equals("")) {
/*  47 */       sql.append(" and a.aac001 = " + pfesdto.getAac001());
/*     */     }
/*  49 */     if (pfesdto.getAaz001() != null && !pfesdto.getAaz001().equals("")) {
/*  50 */       sql.append(" and a.aaz001 = " + pfesdto.getAaz001());
/*     */     }
/*  52 */     if (pfesdto.getAae001() != null && !pfesdto.getAae001().equals("")) {
/*  53 */       sql.append(" and a.aae001 = " + pfesdto.getAae001());
/*     */     }
/*  55 */     if (pfesdto.getEke103() != null && !pfesdto.getEke103().equals("")) {
/*  56 */       sql.append(" and a.EKE103 = " + pfesdto.getEke103());
/*     */     }
/*  58 */     if (pfesdto.getAae016() != null && !pfesdto.getAae016().equals("")) {
/*  59 */       sql.append(" and a.aae016 = " + pfesdto.getAae016());
/*     */     }
/*     */     
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  64 */     List<?> queryList = sQLQuery.list();
/*  65 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public Kcl9 auditYL(Long ekz009, String eke103) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     Query query1 = sess.createQuery("from Kci9 a where a.ekz009 = '" + ekz009 + "'");
/*  72 */     List<Kci9> queryList1 = query1.list();
/*  73 */     Kci9 kci9 = queryList1.get(0);
/*     */     
/*  75 */     Kcl9 kcl9 = new Kcl9();
/*  76 */     CopyIgnoreProperty.copy(kci9, kcl9);
/*  77 */     kci9.setAae016("1");
/*  78 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  79 */     kci9.setAae015(HBUtil.getSysdate());
/*  80 */     sess.update(kci9);
/*  81 */     sess.save(kcl9);
/*  82 */     return kcl9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kcl9 audit(Long ekz009, String eke103) throws AppException {
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     Query query1 = sess.createQuery("from Kci9 a where a.ekz009 = '" + ekz009 + "'");
/*  95 */     List<Kci9> queryList1 = query1.list();
/*  96 */     Kci9 kci9 = queryList1.get(0);
/*  97 */     kci9.setAae016("1");
/*  98 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  99 */     kci9.setAae015(HBUtil.getSysdate());
/* 100 */     sess.update(kci9);
/* 101 */     Kcl9 kcl9 = new Kcl9();
/* 102 */     CopyIgnoreProperty.copy(kci9, kcl9);
/* 103 */     sess.save(kcl9);
/* 104 */     sess.flush();
/*     */     
/* 106 */     query1 = sess.createQuery("from Kcib a where a.ekz009 = '" + ekz009 + "'");
/* 107 */     List<Kcib> queryList = query1.list();
/* 108 */     Kcib kcib = queryList.get(0);
/* 109 */     Kcl8 kcl8 = new Kcl8();
/* 110 */     CopyIgnoreProperty.copy(kcib, kcl8);
/* 111 */     sess.save(kcl8);
/* 112 */     sess.delete(kcib);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     if (eke103.equals("2")) {
/* 118 */       MedicalOnceBenefitEventBS bs = new MedicalOnceBenefitEventBS();
/* 119 */       MedicalOnceBenefitDTO DTO = new MedicalOnceBenefitDTO();
/* 120 */       MedicalOnceBenefitItemDTO itemDTO = new MedicalOnceBenefitItemDTO();
/* 121 */       itemDTO.setAac001(kcl8.getAac001());
/* 122 */       itemDTO.setEac046(kcl9.getElc007());
/* 123 */       itemDTO.setAaa111("2");
/* 124 */       itemDTO.setAaa036("101332");
/* 125 */       List<MedicalOnceBenefitItemDTO> list = new ArrayList<MedicalOnceBenefitItemDTO>();
/* 126 */       list.add(itemDTO);
/* 127 */       DTO.setAaz002(kci9.getAaz002());
/* 128 */       DTO.setList(list);
/* 129 */       bs.setMedicalOnceBenefitDTO(DTO);
/* 130 */       bs.save();
/* 131 */       StringBuffer sql = new StringBuffer();
/* 132 */       sql.append(" update aa50 set aae016='1' where aaz002=" + kci9.getAaz002());
/* 133 */       HBUtil.executeUpdate(sql.toString());
/*     */     } else {
/* 135 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, kci9.getAaz002());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 140 */       OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/*     */       
/* 142 */       FinancePayDTO fp = new FinancePayDTO();
/* 143 */       fp.setAaa121(ae02.getAaa121());
/* 144 */       fp.setAaz002(ae02.getAaz002());
/* 145 */       fp.setAae002(ae02.getAae002());
/* 146 */       if (eke103.equals("1")) {
/* 147 */         fp.setAae145("21");
/*     */       } else {
/* 149 */         fp.setAae145(eke103);
/*     */       } 
/*     */       
/* 152 */       fp.setEad031(kci9.getElc007());
/*     */       
/* 154 */       fp.setAac001(kcib.getAac001());
/*     */ 
/*     */       
/* 157 */       fp.setAaz001(kci9.getAaz001());
/* 158 */       fp.setAae011(kci9.getAae011());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 165 */       PersonPublicBS ppbs = new PersonPublicBS();
/* 166 */       fpa.setAab019(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab019());
/* 167 */       fpa.setAab020(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab020());
/* 168 */       fpa.setAab004(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab004());
/* 169 */       fpa.setAab001(oipbs.getInfoByAaz001(kci9.getAaz001()).getAab001());
/* 170 */       fpa.setEac001(ppbs.findPersonInfo(kcib.getAac001()).getEac001());
/* 171 */       fpa.setAac003(ppbs.findPersonInfo(kcib.getAac001()).getAac003());
/* 172 */       fpa.setEae021(kcib.getAaz159().toString());
/* 173 */       fpa.setAae133(kci9.getAae133());
/* 174 */       fpa.setAae136(kci9.getAae136());
/* 175 */       fpa.setAaa121(ae02.getAaa121());
/*     */       
/* 177 */       FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 178 */       String subAab019 = fpa.getAab019().substring(0, 1);
/* 179 */       if (subAab019.equals("1") || subAab019.equals("2") || 
/* 180 */         subAab019.equals("3")) {
/*     */         
/* 182 */         if (subAab019.equals("2")) {
/* 183 */           fpidto.setAaa157("203125");
/*     */         }
/* 185 */         if (subAab019.equals("3")) {
/* 186 */           fpidto.setAaa157("203124");
/*     */         }
/* 188 */         if (subAab019.equals("1"))
/*     */         {
/* 190 */           if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 191 */             fpa.getAab020().substring(0, 1).equals("2") || 
/* 192 */             fpa.getAab020().substring(0, 1).equals("3")) {
/* 193 */             if (fpa.getAab020().substring(0, 1).equals("1") || 
/* 194 */               fpa.getAab020().substring(0, 1).equals("2")) {
/* 195 */               fpidto.setAaa157("203121");
/*     */             }
/* 197 */             if (fpa.getAab020().substring(0, 1).equals("3")) {
/* 198 */               fpidto.setAaa157("203122");
/*     */             }
/*     */           } else {
/* 201 */             fpidto.setAaa157("203126");
/*     */           } 
/*     */         }
/*     */       } else {
/*     */         
/* 206 */         fpidto.setAaa157("203126");
/*     */       } 
/* 208 */       fpidto.setEad018(kci9.getElc007());
/*     */ 
/*     */ 
/*     */       
/* 212 */       StringBuffer sb = new StringBuffer();
/* 213 */       JSONObject jsonin = JSONObject.fromObject(fp);
/* 214 */       sb.append(jsonin.toString());
/* 215 */       sb.append(";");
/* 216 */       JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 217 */       sb.append(jsonarr.toString());
/* 218 */       sb.append(";");
/* 219 */       jsonin = JSONObject.fromObject(fpa);
/* 220 */       sb.append(jsonin.toString());
/* 221 */       String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 222 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 223 */       if (jsonobj.getInt("ri_ret") != 0) {
/* 224 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     return kcl9;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unAudit(Long ekz009) throws AppException {
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     Query query1 = sess.createQuery("from Kci9 a where a.ekz009 = '" + ekz009 + "'");
/* 239 */     List<Kci9> queryList1 = query1.list();
/* 240 */     Kci9 kci9 = queryList1.get(0);
/* 241 */     kci9.setAae016(null);
/* 242 */     kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 243 */     kci9.setAae015(HBUtil.getSysdate());
/* 244 */     sess.update(kci9);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForSlbcalVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
