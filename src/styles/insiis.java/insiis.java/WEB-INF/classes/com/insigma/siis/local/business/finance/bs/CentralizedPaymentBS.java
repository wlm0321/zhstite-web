/*      */ package WEB.com.insigma.siis.local.business.finance.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*      */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*      */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*      */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.HttpConnection;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.dom4j.Document;
/*      */ import org.dom4j.DocumentHelper;
/*      */ import org.dom4j.Element;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CentralizedPaymentBS
/*      */   extends BSSupport
/*      */ {
/*      */   public List<FinancePayDTO> queryPayInfo(String balanceproject, Long begin, Long end) throws AppException {
/*   41 */     HBSession sess = HBUtil.getHBSession();
/*   42 */     StringBuffer hql = new StringBuffer("select a from Adf7 a where  a.resultcode='0' ");
/*      */     
/*   44 */     if (balanceproject != null && !balanceproject.equals("")) {
/*   45 */       hql.append(" and a.balanceproject='" + balanceproject + "'");
/*      */     }
/*   47 */     hql.append(" and to_char(a.transdate, 'yyyymmdd') between " + begin + " and " + end);
/*   48 */     hql.append(" order by a.ezd001");
/*      */     
/*   50 */     Query query = sess.createQuery(hql.toString());
/*      */     
/*   52 */     List<Adf7> listAdf7 = query.list();
/*   53 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*      */     
/*   55 */     for (Adf7 i : listAdf7) {
/*   56 */       FinancePayDTO dto = new FinancePayDTO();
/*   57 */       BeanUtil.propertyCopy(i, dto);
/*   58 */       list.add(dto);
/*      */     } 
/*   60 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfo(String balanceproject, Long begin, Long end, String aac003, String aae135) throws AppException {
/*   86 */     HBSession session = HBUtil.getHBSession();
/*   87 */     CommonQueryBS query = new CommonQueryBS();
/*   88 */     query.setConnection(session.connection());
/*      */     
/*   90 */     StringBuffer hql = new StringBuffer("select a.ead001,a.aac003,a.aae135,a.aae008,a.aae009,a.aae010,bac046,ezd001,a.balanceproject ");
/*   91 */     hql.append(" from ACDH a, WE23 b Where 1=1 ");
/*   92 */     hql.append(" and a.EAD001 = b.SBNO ");
/*   93 */     hql.append(" and a.aae117 = '2' ");
/*      */     
/*   95 */     if (balanceproject != null && !balanceproject.equals("")) {
/*   96 */       hql.append(" and a.balanceproject='" + balanceproject + "'");
/*      */     }
/*   98 */     if (begin.toString() != null && !begin.toString().equals("")) {
/*   99 */       hql.append(" and b.dealdate>='" + begin.toString() + "'");
/*      */     }
/*  101 */     if (end.toString() != null && !end.toString().equals("")) {
/*  102 */       hql.append(" and b.dealdate<='" + end.toString() + "'");
/*      */     }
/*  104 */     if (aac003 != null && !aac003.equals("")) {
/*  105 */       hql.append(" and a.aac003='" + aac003 + "'");
/*      */     }
/*  107 */     if (aae135 != null && !aae135.equals("")) {
/*  108 */       hql.append(" and a.aae135='" + aae135 + "'");
/*      */     }
/*      */     
/*  111 */     hql.append(" order by a.ezd001");
/*      */     
/*  113 */     System.out.println(hql.toString());
/*      */     
/*  115 */     query.setQuerySQL(hql.toString());
/*  116 */     List<FinancePayDTO> list = null;
/*  117 */     Vector<?> vector = query.query();
/*  118 */     Iterator<?> iterator = vector.iterator();
/*  119 */     if (iterator.hasNext()) {
/*  120 */       list = new LinkedList<FinancePayDTO>();
/*  121 */       while (iterator.hasNext()) {
/*  122 */         FinancePayDTO dto = new FinancePayDTO();
/*  123 */         HashMap tmp = (HashMap)iterator.next();
/*  124 */         if (tmp.get("ead001") != null)
/*  125 */           dto.setEad001(tmp.get("ead001").toString()); 
/*  126 */         if (tmp.get("aac003") != null)
/*  127 */           dto.setAac003(tmp.get("aac003").toString()); 
/*  128 */         if (tmp.get("aae135") != null)
/*  129 */           dto.setAae135(tmp.get("aae135").toString()); 
/*  130 */         if (tmp.get("bac046") != null)
/*  131 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString())); 
/*  132 */         if (tmp.get("aae008") != null)
/*  133 */           dto.setAae008(tmp.get("aae008").toString()); 
/*  134 */         if (tmp.get("aae009") != null)
/*  135 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  136 */         if (tmp.get("aae010") != null)
/*  137 */           dto.setAae010(tmp.get("aae010").toString()); 
/*  138 */         if (tmp.get("ezd001") != null)
/*  139 */           dto.setEzd001(Long.valueOf(tmp.get("ezd001").toString())); 
/*  140 */         if (tmp.get("balanceproject") != null)
/*  141 */           dto.setBalanceproject(tmp.get("balanceproject").toString()); 
/*  142 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  145 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfoWe24(String balanceproject, Long begin, Long end, String aac003, String aae135) throws AppException {
/*  172 */     HBSession session = HBUtil.getHBSession();
/*  173 */     CommonQueryBS query = new CommonQueryBS();
/*  174 */     query.setConnection(session.connection());
/*      */     
/*  176 */     StringBuffer hql = new StringBuffer("select a.ead001,c.aac003,c.aae135,b.COLLECTBANKNO aae008,b.COLLECTNAME aae009,b.COLLECTNO aae010,b.DEALMONEY/100 bac046,trim(b.BALANCECODE) balanceproject,b.dealdate,d.vouno, trim(substr(e.remark,34)) remark ");
/*  177 */     hql.append(" from ad11 a, we24 b,ac01 c,acdh d,adf7 e Where 1=1 ");
/*  178 */     hql.append(" and a.EAD001 = trim(b.SBNO) ");
/*  179 */     hql.append(" and b.aae117 = '0' ");
/*  180 */     hql.append(" and a.aac001 = c.aac001 ");
/*  181 */     hql.append(" and a.ead001 = d.ead001 ");
/*  182 */     hql.append(" and b.DEALMONEY >0 ");
/*  183 */     hql.append(" and d.ezd001 = e.ezd001 ");
/*      */     
/*  185 */     if (balanceproject != null && !balanceproject.equals("")) {
/*  186 */       hql.append(" and trim(b.BALANCECODE)='" + balanceproject + "'");
/*      */     }
/*  188 */     if (begin.toString() != null && !begin.toString().equals("")) {
/*  189 */       hql.append(" and b.dealdate>='" + begin.toString() + "'");
/*      */     }
/*  191 */     if (end.toString() != null && !end.toString().equals("")) {
/*  192 */       hql.append(" and b.dealdate<='" + end.toString() + "'");
/*      */     }
/*  194 */     if (aac003 != null && !aac003.equals("")) {
/*  195 */       hql.append(" and c.aac003 like'%" + aac003 + "%'");
/*      */     }
/*  197 */     if (aae135 != null && !aae135.equals("")) {
/*  198 */       hql.append(" and c.aae135='" + aae135 + "'");
/*      */     }
/*      */     
/*  201 */     hql.append(" order by b.dealdate,b.DEALTIME,d.vouno ");
/*      */     
/*  203 */     System.out.println(hql.toString());
/*      */     
/*  205 */     query.setQuerySQL(hql.toString());
/*  206 */     List<FinancePayDTO> list = null;
/*  207 */     Vector<?> vector = query.query();
/*  208 */     Iterator<?> iterator = vector.iterator();
/*  209 */     if (iterator.hasNext()) {
/*  210 */       list = new LinkedList<FinancePayDTO>();
/*  211 */       while (iterator.hasNext()) {
/*  212 */         FinancePayDTO dto = new FinancePayDTO();
/*  213 */         HashMap tmp = (HashMap)iterator.next();
/*  214 */         if (tmp.get("ead001") != null)
/*  215 */           dto.setEad001(tmp.get("ead001").toString()); 
/*  216 */         if (tmp.get("aac003") != null)
/*  217 */           dto.setAac003(tmp.get("aac003").toString()); 
/*  218 */         if (tmp.get("aae135") != null)
/*  219 */           dto.setAae135(tmp.get("aae135").toString()); 
/*  220 */         if (tmp.get("bac046") != null)
/*  221 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString())); 
/*  222 */         if (tmp.get("aae008") != null)
/*  223 */           dto.setAae008(tmp.get("aae008").toString()); 
/*  224 */         if (tmp.get("aae009") != null)
/*  225 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  226 */         if (tmp.get("aae010") != null)
/*  227 */           dto.setAae010(tmp.get("aae010").toString()); 
/*  228 */         if (tmp.get("dealdate") != null)
/*  229 */           dto.setDealdate(tmp.get("dealdate").toString()); 
/*  230 */         if (tmp.get("vouno") != null)
/*  231 */           dto.setVouno(tmp.get("vouno").toString()); 
/*  232 */         if (tmp.get("balanceproject") != null)
/*  233 */           dto.setBalanceproject(tmp.get("balanceproject").toString()); 
/*  234 */         if (tmp.get("remark") != null)
/*  235 */           dto.setRemark(tmp.get("remark").toString()); 
/*  236 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  239 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfoWe24Fail(String balanceproject, Long ead185, String aac003, String aae135) throws AppException {
/*  265 */     HBSession session = HBUtil.getHBSession();
/*  266 */     CommonQueryBS query = new CommonQueryBS();
/*  267 */     query.setConnection(session.connection());
/*      */     
/*  269 */     StringBuffer hql = new StringBuffer("select a.ead001,a.ezd001,a.aac003,a.aae135,b.COLLECTBANKNO aae008,b.COLLECTNAME aae009,b.COLLECTNO aae010,b.DEALMONEY/100 bac046,trim(b.BALANCECODE) balanceproject,a.vouno,b.dealdate, trim(substr(c.remark,34)) remark ");
/*  270 */     hql.append(" from acdh a, we24 b,adf7 c Where 1=1 ");
/*  271 */     hql.append(" and a.EAD001 = trim(b.SBNO) ");
/*  272 */     hql.append(" and b.aae117 = '0' ");
/*  273 */     hql.append(" and b.dealmoney<0 ");
/*  274 */     hql.append(" and a.ezd001 = c.ezd001 ");
/*      */     
/*  276 */     if (balanceproject != null && !balanceproject.equals("")) {
/*  277 */       hql.append(" and trim(b.BALANCECODE)='" + balanceproject + "'");
/*      */     }
/*  279 */     if (ead185.toString() != null && !ead185.toString().equals("")) {
/*  280 */       hql.append(" and b.dealdate='" + ead185.toString() + "'");
/*      */     }
/*  282 */     if (aac003 != null && !aac003.equals("")) {
/*  283 */       hql.append(" and c.aac003 like '%" + aac003 + "%'");
/*      */     }
/*  285 */     if (aae135 != null && !aae135.equals("")) {
/*  286 */       hql.append(" and c.aae135='" + aae135 + "'");
/*      */     }
/*      */     
/*  289 */     hql.append(" order by b.dealdate,b.DEALTIME,a.vouno ");
/*      */     
/*  291 */     System.out.println(hql.toString());
/*      */     
/*  293 */     query.setQuerySQL(hql.toString());
/*  294 */     List<FinancePayDTO> list = null;
/*  295 */     Vector<?> vector = query.query();
/*  296 */     Iterator<?> iterator = vector.iterator();
/*  297 */     if (iterator.hasNext()) {
/*  298 */       list = new LinkedList<FinancePayDTO>();
/*  299 */       while (iterator.hasNext()) {
/*  300 */         FinancePayDTO dto = new FinancePayDTO();
/*  301 */         HashMap tmp = (HashMap)iterator.next();
/*  302 */         if (tmp.get("ead001") != null)
/*  303 */           dto.setEad001(tmp.get("ead001").toString()); 
/*  304 */         if (tmp.get("aac003") != null)
/*  305 */           dto.setAac003(tmp.get("aac003").toString()); 
/*  306 */         if (tmp.get("aae135") != null)
/*  307 */           dto.setAae135(tmp.get("aae135").toString()); 
/*  308 */         if (tmp.get("bac046") != null)
/*  309 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString())); 
/*  310 */         if (tmp.get("aae008") != null)
/*  311 */           dto.setAae008(tmp.get("aae008").toString()); 
/*  312 */         if (tmp.get("aae009") != null)
/*  313 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  314 */         if (tmp.get("aae010") != null)
/*  315 */           dto.setAae010(tmp.get("aae010").toString()); 
/*  316 */         if (tmp.get("ezd001") != null)
/*  317 */           dto.setEzd001(Long.valueOf(tmp.get("ezd001").toString())); 
/*  318 */         if (tmp.get("vouno") != null)
/*  319 */           dto.setVouno(tmp.get("vouno").toString()); 
/*  320 */         if (tmp.get("dealdate") != null)
/*  321 */           dto.setDealdate(tmp.get("dealdate").toString()); 
/*  322 */         if (tmp.get("balanceproject") != null)
/*  323 */           dto.setBalanceproject(tmp.get("balanceproject").toString()); 
/*  324 */         if (tmp.get("remark") != null)
/*  325 */           dto.setRemark(tmp.get("remark").toString()); 
/*  326 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  329 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfoacdh(Long begin, Long end, String aaz030) throws AppException {
/*  355 */     HBSession session = HBUtil.getHBSession();
/*  356 */     CommonQueryBS query = new CommonQueryBS();
/*  357 */     query.setConnection(session.connection());
/*      */     
/*  359 */     StringBuffer hql = new StringBuffer(" select b.bsb001,b.aaz030,count(0) bac043,sum(bac046) bac046 from acdh a,we21 b where a.aaz030=b.aaz030  ");
/*  360 */     hql.append(" and a.aae117 = '0' ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  368 */     if (aaz030.toString() != null && !aaz030.toString().equals("")) {
/*  369 */       hql.append(" and b.aaz030='" + aaz030.toString() + "'");
/*      */     }
/*      */     
/*  372 */     hql.append(" group by b.bsb001,b.aaz030 ");
/*      */     
/*  374 */     System.out.println(hql.toString());
/*      */     
/*  376 */     query.setQuerySQL(hql.toString());
/*  377 */     List<FinancePayDTO> list = null;
/*  378 */     Vector<?> vector = query.query();
/*  379 */     Iterator<?> iterator = vector.iterator();
/*  380 */     if (iterator.hasNext()) {
/*  381 */       list = new LinkedList<FinancePayDTO>();
/*  382 */       while (iterator.hasNext()) {
/*  383 */         FinancePayDTO dto = new FinancePayDTO();
/*  384 */         HashMap tmp = (HashMap)iterator.next();
/*  385 */         if (tmp.get("bsb001") != null)
/*  386 */           dto.setBsb001(tmp.get("bsb001").toString()); 
/*  387 */         if (tmp.get("aaz030") != null)
/*  388 */           dto.setAaz030(tmp.get("aaz030").toString()); 
/*  389 */         if (tmp.get("bac043") != null)
/*  390 */           dto.setBac043(tmp.get("bac043").toString()); 
/*  391 */         if (tmp.get("bac046") != null) {
/*  392 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString()));
/*      */         }
/*  394 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  397 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfoacdhFail(Long begin, Long end, String aaz030) throws AppException {
/*  423 */     HBSession session = HBUtil.getHBSession();
/*  424 */     CommonQueryBS query = new CommonQueryBS();
/*  425 */     query.setConnection(session.connection());
/*      */     
/*  427 */     StringBuffer hql = new StringBuffer(" select b.bsb001,b.aaz030,count(0) bac043,sum(bac046) bac046 from acdh a,we21 b where a.aaz030=b.aaz030  ");
/*  428 */     hql.append(" and a.aae117 = '2' ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  436 */     if (aaz030.toString() != null && !aaz030.toString().equals("")) {
/*  437 */       hql.append(" and b.aaz030='" + aaz030.toString() + "'");
/*      */     }
/*      */     
/*  440 */     hql.append(" group by b.bsb001,b.aaz030 ");
/*      */     
/*  442 */     System.out.println(hql.toString());
/*      */     
/*  444 */     query.setQuerySQL(hql.toString());
/*  445 */     List<FinancePayDTO> list = null;
/*  446 */     Vector<?> vector = query.query();
/*  447 */     Iterator<?> iterator = vector.iterator();
/*  448 */     if (iterator.hasNext()) {
/*  449 */       list = new LinkedList<FinancePayDTO>();
/*  450 */       while (iterator.hasNext()) {
/*  451 */         FinancePayDTO dto = new FinancePayDTO();
/*  452 */         HashMap tmp = (HashMap)iterator.next();
/*  453 */         if (tmp.get("bsb001") != null)
/*  454 */           dto.setBsb001(tmp.get("bsb001").toString()); 
/*  455 */         if (tmp.get("aaz030") != null)
/*  456 */           dto.setAaz030(tmp.get("aaz030").toString()); 
/*  457 */         if (tmp.get("bac043") != null)
/*  458 */           dto.setBac043(tmp.get("bac043").toString()); 
/*  459 */         if (tmp.get("bac046") != null) {
/*  460 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString()));
/*      */         }
/*  462 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  465 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FinancePayDTO> queryPayInfo(String balanceproject, String ead185_str, String ead185_end, String aac003, String aae135) throws AppException {
/*  471 */     HBSession session = HBUtil.getHBSession();
/*  472 */     CommonQueryBS query = new CommonQueryBS();
/*  473 */     query.setConnection(session.connection());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  495 */     StringBuffer hql2 = new StringBuffer("select a.bankno,a.sbno,a.payno,a.payname,a.collectbankno aae008,a.collectno aae010,a.collectname aae009,a.DEALMONEY/100 bac046,trim(a.balancecode) balanceproject,a.dealdate,b.vouno, trim(substr(c.remark,34)) remark ");
/*  496 */     hql2.append(" from we24 a,acdh b,adf7 c Where 1=1  and trim(a.sbno)=trim(b.ead001) and b.ezd001=c.ezd001 ");
/*      */     
/*  498 */     if (balanceproject != null && !balanceproject.equals("")) {
/*  499 */       hql2.append(" and trim(a.BALANCECODE)='" + balanceproject + "'");
/*      */     }
/*  501 */     if (ead185_str.toString() != null && !ead185_str.toString().equals("")) {
/*  502 */       hql2.append(" and trim(a.dealdate)>='" + ead185_str.toString() + "'");
/*      */     }
/*  504 */     if (ead185_end.toString() != null && !ead185_end.toString().equals("")) {
/*  505 */       hql2.append(" and trim(a.dealdate)<='" + ead185_end.toString() + "'");
/*      */     }
/*  507 */     if (aac003 != null && !aac003.equals("")) {
/*  508 */       hql2.append(" and trim(b.aae009) like'%" + aac003 + "%'");
/*      */     }
/*  510 */     if (aae135 != null && !aae135.equals("")) {
/*  511 */       hql2.append(" and trim(b.bac046)='" + aae135 + "'");
/*      */     }
/*      */     
/*  514 */     StringBuffer hql3 = new StringBuffer(" Union all ");
/*      */ 
/*      */     
/*  517 */     System.out.println(hql2.toString());
/*      */ 
/*      */     
/*  520 */     query.setQuerySQL(hql2.toString());
/*  521 */     List<FinancePayDTO> list = null;
/*  522 */     Vector<?> vector = query.query();
/*  523 */     Iterator<?> iterator = vector.iterator();
/*  524 */     if (iterator.hasNext()) {
/*  525 */       list = new LinkedList<FinancePayDTO>();
/*  526 */       while (iterator.hasNext()) {
/*  527 */         FinancePayDTO dto = new FinancePayDTO();
/*  528 */         HashMap tmp = (HashMap)iterator.next();
/*  529 */         if (tmp.get("bankno") != null)
/*  530 */           dto.setBankno(tmp.get("bankno").toString()); 
/*  531 */         if (tmp.get("sbno") != null)
/*  532 */           dto.setSbno(tmp.get("sbno").toString()); 
/*  533 */         if (tmp.get("payno") != null)
/*  534 */           dto.setPayno(tmp.get("payno").toString()); 
/*  535 */         if (tmp.get("payname") != null)
/*  536 */           dto.setPayname(tmp.get("payname").toString()); 
/*  537 */         if (tmp.get("bac046") != null)
/*  538 */           dto.setMoney(Double.valueOf(tmp.get("bac046").toString())); 
/*  539 */         if (tmp.get("aae008") != null)
/*  540 */           dto.setAae008(tmp.get("aae008").toString()); 
/*  541 */         if (tmp.get("aae009") != null)
/*  542 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  543 */         if (tmp.get("aae010") != null)
/*  544 */           dto.setAae010(tmp.get("aae010").toString()); 
/*  545 */         if (tmp.get("vouno") != null)
/*  546 */           dto.setVouno(tmp.get("vouno").toString()); 
/*  547 */         if (tmp.get("dealdate") != null)
/*  548 */           dto.setDealdate(tmp.get("dealdate").toString()); 
/*  549 */         if (tmp.get("balanceproject") != null)
/*  550 */           dto.setBalanceproject(tmp.get("balanceproject").toString()); 
/*  551 */         if (tmp.get("remark") != null)
/*  552 */           dto.setRemark(tmp.get("remark").toString()); 
/*  553 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  556 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void save(String ezd001s) throws AppException {
/*  563 */     HBSession sess = HBUtil.getHBSession();
/*  564 */     Query query = sess.createQuery("select a from Adf7 a where  a.resultcode='0'  and a.ezd001 in (" + 
/*  565 */         ezd001s + ") order by a.ezd001");
/*      */     
/*  567 */     List<Adf7> listAdf7 = query.list();
/*  568 */     for (Adf7 adf7 : listAdf7) {
/*  569 */       Long numcount = Long.valueOf(0L);
/*  570 */       adf7.setProcdate(HBUtil.getSysdate());
/*  571 */       adf7.setTransdate(HBUtil.getSysdate());
/*  572 */       adf7.setTransno("TNO" + DateUtil.dateToCompactString(HBUtil.getSysdate()) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ")));
/*  573 */       sess.update(adf7);
/*  574 */       RequestMessage rm = new RequestMessage();
/*  575 */       String xml = rm.CZ614(adf7.getEzd001());
/*  576 */       ResponseMessage rms = new ResponseMessage();
/*  577 */       rms.setXml(xml);
/*  578 */       String eaz052s = rms.fromXmlByPay();
/*  579 */       if (eaz052s == null || eaz052s == "") {
/*  580 */         throw new AppException("鏁版嵁浼犺緭閿欒:VouNo璐㈡斂鏈繑鍥?);
/*      */       }
/*      */       
/*  583 */       adf7.setVouno(eaz052s);
/*  584 */       adf7.setResultcode("1");
/*  585 */       sess.update(adf7);
/*      */       
/*  587 */       numcount = Long.valueOf(numcount.longValue() + 1L);
/*  588 */       if (numcount.longValue() == 500L) {
/*  589 */         sess.flush();
/*  590 */         numcount = Long.valueOf(0L);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void savehz(String ezd001s) throws AppException {
/*  599 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  601 */     Query query = sess.createQuery("select a from Adf7 a where  a.resultcode='0' and a.recebanknodename is null  and a.ezd001 in (" + 
/*  602 */         ezd001s + ") order by a.ezd001");
/*      */     
/*  604 */     List<Adf7> listAdf7 = query.list();
/*  605 */     if (listAdf7.size() > 0) {
/*  606 */       throw new AppException("瀛樺湪閾惰绫诲瀷涓虹┖鏁版嵁锛岃鏍稿疄!");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  632 */     String sql_insert = "insert into acdh (ead001,aac003,aae135,aac001,aaz030,aaz031,aaa027,bac046,aae145,aaz065,aae008,aae009,aae010,bac049,aaz198,aae117,balanceproject,bad014,ezd001)  select a.ead001,d.aac003,d.aae135,a.aac001,0 aaz030,0 aaz031,330499 aaa027,b.money bac046,11 aae145,880 aaz065,a.aae008,a.aae009,a.aae010,b.recebanknodename bac049,'330499' aaz198,'0' aae117, balanceproject,'582' ead014,b.ezd001  from ad11 a,adf7 b,adf8 c,ac01 d where b.ezd001=c.ezd001 and a.ead001 =c.ead001 and a.aac001=d.aac001 and b.ezd001 in (" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  638 */       ezd001s + ")";
/*  639 */     System.out.println(sql_insert);
/*  640 */     HBUtil.executeUpdate(sql_insert);
/*  641 */     sess.flush();
/*      */ 
/*      */     
/*  644 */     String czhzsql = "";
/*  645 */     czhzsql = " Select sum(money) money, balanceproject,PAYMENTTYPE,RECEBANKNODECODE,isend from ADF7 t where ezd001 in (" + ezd001s + ") group by balanceproject,PAYMENTTYPE,RECEBANKNODECODE,isend ";
/*  646 */     SQLQuery sQLQuery = sess.createSQLQuery(czhzsql.toString());
/*  647 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  648 */     Integer i = Integer.valueOf(1);
/*  649 */     while (ite.hasNext()) {
/*  650 */       Object[] obj = ite.next();
/*  651 */       Adf7 adf7 = new Adf7();
/*  652 */       adf7.setProcdate(HBUtil.getSysdate());
/*  653 */       adf7.setTransdate(HBUtil.getSysdate());
/*  654 */       adf7.setTransno("TNO" + DateUtil.dateToCompactString(HBUtil.getSysdate()) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ")));
/*  655 */       adf7.setMoney(new Double(obj[0].toString()));
/*  656 */       adf7.setBalanceproject(obj[1].toString());
/*  657 */       adf7.setPaymenttype(obj[2].toString());
/*  658 */       adf7.setRecebanknodecode(obj[3].toString());
/*  659 */       adf7.setIsend(obj[4].toString());
/*      */       
/*  661 */       adf7.setRemark(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*      */       
/*  663 */       RequestMessage rm = new RequestMessage();
/*  664 */       String xml = rm.CZ614Hz(adf7);
/*  665 */       ResponseMessage rms = new ResponseMessage();
/*  666 */       rms.setXml(xml);
/*      */ 
/*      */       
/*  669 */       String eaz052s = rms.fromXmlByPay();
/*  670 */       if (eaz052s == null || "".equals(eaz052s)) {
/*  671 */         throw new AppException("鏁版嵁浼犺緭閿欒:VouNo璐㈡斂鏈繑鍥?);
/*      */       }
/*      */       
/*  674 */       System.out.println(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd hh:mm:ss"));
/*  675 */       String UpdateSql1 = "Update adf7 set Procdate=to_date('" + DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd hh:mm:ss") + "','yyyy-mm-dd hh24:mi:ss'),Transdate=to_date('" + DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd hh:mm:ss") + "','yyyy-mm-dd hh24:mi:ss'),Transno='" + adf7.getTransno() + "'," + 
/*  676 */         "Vouno='" + eaz052s + "',Resultcode='1' Where balanceproject='" + adf7.getBalanceproject() + "' and ezd001 in (" + ezd001s + ")";
/*  677 */       System.out.println(UpdateSql1);
/*  678 */       HBUtil.executeUpdate(UpdateSql1);
/*  679 */       String UpdateSql2 = "Update acdh set VOUNO='" + eaz052s + "' Where balanceproject='" + adf7.getBalanceproject() + "' and ezd001 in (" + ezd001s + ")";
/*  680 */       System.out.println(UpdateSql2);
/*  681 */       HBUtil.executeUpdate(UpdateSql2);
/*      */     } 
/*      */     
/*  684 */     Long aaz030 = Long.valueOf(HBUtil.getSequence("SB_AAZ030"));
/*  685 */     HBUtil.executeUpdate("update acdh set aaz030='" + aaz030 + "' where aaz030='0' and ezd001 in (" + ezd001s + ")");
/*  686 */     String msg = "";
/*  687 */     String bsb001 = "";
/*      */     try {
/*  689 */       CallableStatement proc = sess.connection().prepareCall(
/*  690 */           "{ call SBP_BANK_JX.Save_we20(?,?,?,?,?,?) }");
/*  691 */       proc.setString(1, "0120001");
/*  692 */       proc.setLong(2, aaz030.longValue());
/*  693 */       proc.setLong(3, 581L);
/*  694 */       proc.registerOutParameter(4, 12);
/*  695 */       proc.registerOutParameter(5, 12);
/*  696 */       proc.registerOutParameter(6, 12);
/*  697 */       proc.execute();
/*  698 */       String ret = proc.getString(4);
/*  699 */       bsb001 = proc.getString(6);
/*  700 */       msg = proc.getString(5);
/*  701 */       if (ret.equals("-1")) {
/*  702 */         throw new AppException(msg);
/*      */       }
/*  704 */       if (proc != null) {
/*  705 */         proc.close();
/*      */       }
/*  707 */     } catch (Exception e) {
/*  708 */       throw new AppException(msg, e);
/*      */     } 
/*      */     
/*  711 */     sess.flush();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void savehz(String bsb001, String file_type) throws AppException {
/*  994 */     String fromOrgCode = "334099";
/*  995 */     String toOrgCode = "880";
/*  996 */     String bank_ip = "172.16.0.49";
/*  997 */     String bank_port = "9986";
/*  998 */     String reback = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1014 */     String cdate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 1015 */     String ctime = DateUtil.dateToString(HBUtil.getSysdate(), "hhmmss");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1027 */     StringBuffer str = new StringBuffer();
/* 1028 */     str.append("<?xml version=");
/* 1029 */     str.append("\"");
/* 1030 */     str.append("1.0");
/* 1031 */     str.append("\"");
/* 1032 */     str.append(" encoding=");
/* 1033 */     str.append("\"");
/* 1034 */     str.append("UTF-8");
/* 1035 */     str.append("\"");
/* 1036 */     str.append("?>");
/* 1037 */     str.append("<MsgText>");
/* 1038 */     str.append("<GrpHdr>");
/* 1039 */     str.append("<Version>1.0.0</Version>");
/* 1040 */     str.append("<Ref>");
/* 1041 */     str.append(bsb001);
/* 1042 */     str.append("</Ref>");
/* 1043 */     str.append("<BusCd>0120001</BusCd>");
/* 1044 */     str.append("<TradSrc>Y</TradSrc>");
/* 1045 */     str.append("<Sender>");
/* 1046 */     str.append("<InstId>");
/* 1047 */     str.append(fromOrgCode);
/* 1048 */     str.append("</InstId>");
/* 1049 */     str.append("</Sender>");
/* 1050 */     str.append("<Recver>");
/* 1051 */     str.append("<InstId>");
/* 1052 */     str.append("880");
/* 1053 */     str.append("</InstId>");
/* 1054 */     str.append("</Recver>");
/* 1055 */     str.append("<Resend>N</Resend>");
/* 1056 */     str.append("<Date>");
/* 1057 */     str.append(cdate);
/* 1058 */     str.append("</Date>");
/* 1059 */     str.append("<Time>");
/* 1060 */     str.append(ctime);
/* 1061 */     str.append("</Time>");
/* 1062 */     str.append("<Dgst>鎵归噺鏂囦欢灏辩华閫氱煡</Dgst>");
/* 1063 */     str.append("<Rst>");
/* 1064 */     str.append("<Code>0001</Code>");
/* 1065 */     str.append("<Info>寰呭鐞?/Info>");
/* 1066 */     str.append("</Rst>");
/* 1067 */     str.append("</GrpHdr>");
/* 1068 */     str.append("<BusiText>");
/* 1069 */     str.append("<YbSeqNo>");
/* 1070 */     str.append(bsb001);
/* 1071 */     str.append("</YbSeqNo>");
/* 1072 */     str.append("<FileName></FileName>");
/* 1073 */     str.append("<FileMD5></FileMD5>");
/* 1074 */     str.append("</BusiText>");
/* 1075 */     str.append("</MsgText>");
/*      */ 
/*      */     
/* 1078 */     String xmlmsg = str.toString();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1093 */     HashMap<String, String> datas = new HashMap<String, String>();
/*      */     try {
/* 1095 */       datas.put("xmlmsg", xmlmsg);
/* 1096 */       datas.put("fromOrgCode", fromOrgCode);
/* 1097 */       datas.put("toOrgCode", toOrgCode);
/* 1098 */       datas.put("bsb001", bsb001);
/* 1099 */       datas.put("ip", bank_ip);
/* 1100 */       datas.put("port", bank_port);
/* 1101 */       datas.put("file_type", file_type);
/*      */ 
/*      */       
/* 1104 */       HttpConnection conn = new HttpConnection();
/*      */       
/* 1106 */       String EPLINK_API_URL = "http://10.82.2.107:8090/eplink2/trade/forwardAPI";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1120 */       System.out.println("鍙戦€佺粰eplink鐨勬暟鎹负锛? + xmlmsg);
/* 1121 */       conn.doPost(EPLINK_API_URL, datas, "UTF-8");
/* 1122 */       String res = conn.getResponseText("UTF-8");
/* 1123 */       System.out.println("eplink杩斿洖鐨勫搷搴旀姤鏂囦负锛? + res);
/* 1124 */       JSONObject resJson = JSONObject.fromObject(res);
/* 1125 */       String code = resJson.getString("code");
/* 1126 */       String message = resJson.getString("message");
/* 1127 */       System.out.println("鍝嶅簲浠ｇ爜code锛? + code + "   鍝嶅簲淇℃伅message:" + message);
/* 1128 */       if (!"1".equals(code)) {
/* 1129 */         throw new AppException(message);
/*      */       }
/* 1131 */       if ("1".equals(code)) {
/*      */         
/* 1133 */         String bwe014 = resJson.getString("data");
/* 1134 */         System.out.println("EPLINK杩斿洖鏁版嵁淇℃伅锛?" + bwe014);
/*      */ 
/*      */         
/* 1137 */         Document document = DocumentHelper.parseText(bwe014);
/* 1138 */         Element root = document.getRootElement();
/* 1139 */         Element hdr = root.element("BusiText");
/* 1140 */         Element rst = hdr.element("Rst");
/* 1141 */         String bwe015 = rst.element("Code").getText();
/* 1142 */         String bwe016 = rst.element("Info").getText();
/* 1143 */         System.out.println("瑙ｆ瀽浠ｇ爜:" + bwe015 + "瑙ｆ瀽淇℃伅:" + bwe016);
/* 1144 */         reback = "瑙ｆ瀽浠ｇ爜:" + bwe015 + "瑙ｆ瀽淇℃伅:" + bwe016;
/* 1145 */         if (!"0000".equals(bwe015)) {
/* 1146 */           throw new AppException(reback);
/*      */         }
/*      */       } else {
/* 1149 */         throw new AppException(message);
/*      */       }
/*      */     
/* 1152 */     } catch (Exception e) {
/* 1153 */       throw new AppException("鍙戦€佹暟鎹け璐ワ紝璇烽噸鏂板彂閫侊紒" + e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveYh(String ezd001s) throws AppException {
/* 1164 */     HBSession sess = HBUtil.getHBSession();
/* 1165 */     Long aaz030 = Long.valueOf(HBUtil.getSequence("SB_AAZ030"));
/* 1166 */     HBUtil.executeUpdate("update acdh set aaz030='" + aaz030 + "' where  ezd001 in (" + ezd001s + ")");
/* 1167 */     String msg = "";
/* 1168 */     String bsb001 = "";
/*      */     try {
/* 1170 */       CallableStatement proc = sess.connection().prepareCall(
/* 1171 */           "{ call SBP_BANK_JX.Save_we20(?,?,?,?,?,?) }");
/* 1172 */       proc.setString(1, "0120003");
/* 1173 */       proc.setLong(2, aaz030.longValue());
/* 1174 */       proc.setLong(3, 581L);
/* 1175 */       proc.registerOutParameter(4, 12);
/* 1176 */       proc.registerOutParameter(5, 12);
/* 1177 */       proc.registerOutParameter(6, 12);
/* 1178 */       proc.execute();
/* 1179 */       String ret = proc.getString(4);
/* 1180 */       bsb001 = proc.getString(6);
/* 1181 */       msg = proc.getString(5);
/* 1182 */       if (ret.equals("-1")) {
/* 1183 */         throw new AppException(msg);
/*      */       }
/* 1185 */       if (proc != null) {
/* 1186 */         proc.close();
/*      */       }
/* 1188 */     } catch (Exception e) {
/* 1189 */       throw new AppException(msg, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void monthsendfinanace(Long begin, Long end) throws AppException {
/* 1360 */     HBSession session = HBUtil.getHBSession();
/* 1361 */     CallableStatement proc = null;
/* 1362 */     String msg = "";
/*      */     try {
/* 1364 */       proc = session.connection().prepareCall(
/* 1365 */           "{ call sbm_medcare.P_MONTHSENDFINANCE(?,?) }");
/*      */       
/* 1367 */       proc.setLong(1, begin.longValue());
/* 1368 */       proc.setLong(2, end.longValue());
/* 1369 */       proc.execute();
/* 1370 */     } catch (Exception e) {
/* 1371 */       throw new AppException("鐢熸垚鏈堢粨绠楃洿鎺ユ敮浠樺紓甯? + msg, e);
/*      */     } finally {
/*      */       try {
/* 1374 */         if (proc != null)
/* 1375 */           proc.close(); 
/* 1376 */       } catch (SQLException ex) {
/* 1377 */         throw new AppException("", ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void updateAcdh(String ead001, String aae008, String aae009, String aae010) throws AppException {
/* 1383 */     StringBuffer hql = new StringBuffer("Update acdh set aae008='" + aae008 + "',aae009='" + aae009 + "',aae010='" + aae010 + "' where 1=1 ");
/* 1384 */     hql.append(" and ead001='" + ead001 + "' and aae117='2' ");
/* 1385 */     System.out.println(hql.toString());
/* 1386 */     HBUtil.executeUpdate(hql.toString());
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CentralizedPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
