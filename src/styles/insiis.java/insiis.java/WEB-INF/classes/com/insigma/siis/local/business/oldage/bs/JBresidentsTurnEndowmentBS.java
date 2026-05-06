/*      */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBTransaction;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa05;
/*      */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ac70;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ac70Affiliated;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*      */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedDTO;
/*      */ import com.insigma.siis.local.module.oldagemgmt.jbresidentsturnendowment.JBresidentsTurnEndowmentDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class JBresidentsTurnEndowmentBS
/*      */   extends BSSupport
/*      */ {
/*      */   private Long aaz002;
/*      */   
/*      */   public JBresidentsTurnEndowmentBS(Long aaz002) {
/*   62 */     this.aaz002 = aaz002;
/*      */   }
/*      */ 
/*      */   
/*      */   public JBresidentsTurnEndowmentBS() {}
/*      */ 
/*      */   
/*      */   public BenefitTerminateDTO calculateBenefit(BenefitChangedDTO benefitChangedDTO) throws AppException {
/*   70 */     BenefitTerminateDTO benefitTerminateDTO = new BenefitTerminateDTO();
/*      */     
/*   72 */     HBSession sess = HBUtil.getHBSession();
/*   73 */     HBTransaction trans = null;
/*      */ 
/*      */     
/*      */     try {
/*   77 */       trans = sess.beginTransaction();
/*      */ 
/*      */       
/*   80 */       calculatePsAccount(benefitChangedDTO.getAac001(), benefitChangedDTO.getAaz159(), benefitChangedDTO.getAaz159s(), benefitChangedDTO.getEac061(), "2");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*   90 */       List<StatAccountMaintainDTO> list = ArchivesCommonBS.getIncumbencyPersonnelAccount2(benefitChangedDTO.getAaz159(), Long.valueOf(2015L));
/*   91 */       List<StatAccountMaintainDTO> list1 = ArchivesCommonBS.getIncumbencyPersonnelAccount2(benefitChangedDTO.getAaz159s(), Long.valueOf(2015L));
/*   92 */       List<StatAccountMaintainDTO> list2 = ArchivesCommonBS.getIncumbencyPersonnelAccount(benefitChangedDTO.getAaz159());
/*   93 */       List<StatAccountMaintainDTO> list3 = ArchivesCommonBS.getIncumbencyPersonnelAccount(benefitChangedDTO.getAaz159s());
/*   94 */       if (list2 == null || list2.isEmpty() || list3 == null || list3.isEmpty()) {
/*   95 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*      */       }
/*      */ 
/*      */       
/*   99 */       StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*  100 */       StatAccountMaintainDTO statAccountMaintainDTO_s = list1.get(0);
/*  101 */       double eic007 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/*  102 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac027().doubleValue());
/*  103 */       eic007 = Arith.add(eic007, statAccountMaintainDTO.getEac029().doubleValue());
/*      */       
/*  105 */       double eic007s = Arith.add(statAccountMaintainDTO.getAae259().doubleValue(), statAccountMaintainDTO.getAae260().doubleValue());
/*  106 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae263().doubleValue());
/*  107 */       eic007s = Arith.add(eic007s, statAccountMaintainDTO.getAae265().doubleValue());
/*  108 */       double eic008 = Arith.add(statAccountMaintainDTO_s.getEac028().doubleValue(), statAccountMaintainDTO_s.getEac030().doubleValue());
/*  109 */       benefitTerminateDTO.setEac027l(Double.valueOf(Arith.add(statAccountMaintainDTO_s.getEac027().doubleValue(), statAccountMaintainDTO_s.getEac031().doubleValue())));
/*      */       
/*  111 */       benefitTerminateDTO.setEic007(Double.valueOf(Arith.round(Arith.sub(eic007, eic007s), 2)));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  116 */       Query aa05info = sess.createQuery("from Aa05 where aaz289='1002' and aae100='1'");
/*  117 */       List<Aa05> aa05lst = aa05info.list();
/*  118 */       benefitTerminateDTO.setEic005sss(Double.valueOf(((Aa05)aa05lst.get(0)).getEaa007().doubleValue() + ((Aa05)aa05lst.get(0)).getEaa010().doubleValue()));
/*  119 */       benefitTerminateDTO.setEic005sss(Double.valueOf(488.0D));
/*      */       
/*  121 */       benefitTerminateDTO.setEic007s(Double.valueOf(Arith.round(eic007s, 2)));
/*      */ 
/*      */       
/*  124 */       benefitTerminateDTO.setEac046(Double.valueOf(Arith.round(eic007, 2)));
/*  125 */       benefitTerminateDTO.setEic008(Double.valueOf(Arith.round(eic008, 2)));
/*  126 */       benefitTerminateDTO.setEac058(statAccountMaintainDTO.getEac058());
/*      */ 
/*      */       
/*  129 */       StatAccountMaintainDTO dto = list.get(0);
/*  130 */       StatAccountMaintainDTO dto1 = list1.get(0);
/*  131 */       StatAccountMaintainDTO dto2 = list2.get(0);
/*  132 */       StatAccountMaintainDTO dto3 = list3.get(0);
/*  133 */       double eic007t = Arith.add(dto2.getEac028().doubleValue(), dto2.getEac030().doubleValue());
/*  134 */       eic007t = Arith.add(eic007t, dto2.getEac027().doubleValue());
/*  135 */       eic007t = Arith.add(eic007t, dto2.getEac029().doubleValue());
/*      */       
/*  137 */       eic007t = Arith.sub(eic007t, dto.getEac028().doubleValue());
/*  138 */       eic007t = Arith.sub(eic007t, dto.getEac030().doubleValue());
/*  139 */       eic007t = Arith.sub(eic007t, dto.getEac027().doubleValue());
/*  140 */       eic007t = Arith.sub(eic007t, dto.getEac029().doubleValue());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  152 */       benefitTerminateDTO.setEic007t(Double.valueOf(Arith.round(eic007t, 2)));
/*  153 */       double eic008t = Arith.add(dto3.getEac028().doubleValue(), dto3.getEac030().doubleValue());
/*      */       
/*  155 */       eic008t = Arith.sub(eic008t, dto1.getEac028().doubleValue());
/*  156 */       eic008t = Arith.sub(eic008t, dto1.getEac030().doubleValue());
/*      */       
/*  158 */       benefitTerminateDTO.setEic008t(Double.valueOf(Arith.round(eic008t, 2)));
/*      */       
/*  160 */       Double Eac027lt = Double.valueOf(Arith.add(dto3.getEac027().doubleValue(), dto3.getEac031().doubleValue()));
/*  161 */       Eac027lt = Double.valueOf(Arith.sub(Eac027lt.doubleValue(), dto1.getEac027().doubleValue()));
/*  162 */       Eac027lt = Double.valueOf(Arith.sub(Eac027lt.doubleValue(), dto1.getEac031().doubleValue()));
/*      */       
/*  164 */       benefitTerminateDTO.setEac027lt(Eac027lt);
/*      */     }
/*  166 */     catch (Exception e) {
/*  167 */       if (e instanceof AppException) {
/*  168 */         throw (AppException)e;
/*      */       }
/*  170 */       throw new AppException("璁＄畻寰呴亣澶辫触", e);
/*      */     } finally {
/*      */       
/*  173 */       if (trans != null) trans.rollback();
/*      */     
/*      */     } 
/*  176 */     return benefitTerminateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void save(JBresidentsTurnEndowmentDTO JBCalcDTO) throws AppException {
/*  182 */     HBSession sess = HBUtil.getHBSession();
/*  183 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*      */     
/*  185 */     eventDto.setAaz002(JBCalcDTO.getAaz002());
/*  186 */     eventDto.setAaz309("AC70");
/*  187 */     Long aaz308 = null;
/*      */     try {
/*  189 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  190 */     } catch (Exception e) {
/*  191 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */     } 
/*      */     
/*  194 */     JSONArray jList3 = JSONArray.fromObject(JBCalcDTO.getGrid1Data());
/*  195 */     String jj = "";
/*  196 */     for (int i = 0; i < jList3.size(); i++) {
/*  197 */       JSONObject jo = jList3.getJSONObject(i);
/*  198 */       jj = String.valueOf(jj) + jo.getString("zsnx") + ",";
/*      */     } 
/*  200 */     jj = jj.substring(0, jj.length() - 1);
/*  201 */     Ac70 ac70 = new Ac70();
/*  202 */     ac70.setAaz002(JBCalcDTO.getAaz002());
/*  203 */     ac70.setAaz308(aaz308);
/*  204 */     ac70.setAac001(JBCalcDTO.getAac001());
/*  205 */     ac70.setEac046(Double.valueOf(JBCalcDTO.geteac046()));
/*  206 */     ac70.setEac048(Double.valueOf(JBCalcDTO.geteac048()));
/*  207 */     ac70.setEic007(Double.valueOf(JBCalcDTO.geteic007()));
/*  208 */     ac70.setAac177(Long.valueOf(JBCalcDTO.geteac061()));
/*  209 */     ac70.setAac178(Double.valueOf(JBCalcDTO.getqtzf1()));
/*  210 */     ac70.setAac179(Double.valueOf(JBCalcDTO.getqtzf4().longValue()));
/*  211 */     ac70.setAac180(Long.valueOf(JBCalcDTO.getqtzf3()));
/*  212 */     ac70.setAac181(JBCalcDTO.getaae013());
/*  213 */     ac70.setAac182(Double.valueOf(JBCalcDTO.getqtzf()));
/*  214 */     ac70.setAac183(Double.valueOf(JBCalcDTO.getqtzf2()));
/*  215 */     ac70.setAac184(jj);
/*  216 */     if (JBCalcDTO.getbiaoji().equals("true"))
/*  217 */     { ac70.setFlag(Long.valueOf(1L)); }
/*  218 */     else { ac70.setFlag(Long.valueOf(0L)); }
/*      */ 
/*      */     
/*  221 */     ac70.setAae145(JBCalcDTO.getAae145());
/*  222 */     ac70.setEac014(JBCalcDTO.getEac014());
/*  223 */     ac70.setEac015(JBCalcDTO.getEac015());
/*  224 */     ac70.setEac016(JBCalcDTO.getEac016());
/*  225 */     ac70.setEae021(JBCalcDTO.getEae021());
/*  226 */     ac70.setAae133(JBCalcDTO.getAae133());
/*  227 */     ac70.setAae136(JBCalcDTO.getAae136());
/*  228 */     ac70.setAae008(JBCalcDTO.getAae008());
/*  229 */     ac70.setAae010(JBCalcDTO.getAae010());
/*  230 */     ac70.setAae005(JBCalcDTO.getAae0052());
/*  231 */     ac70.setEaz049(JBCalcDTO.getEaz049());
/*  232 */     ac70.setAae009(JBCalcDTO.getAae009());
/*  233 */     sess.save(ac70);
/*      */ 
/*      */     
/*  236 */     Ac70Affiliated ac70_affiliated = new Ac70Affiliated();
/*  237 */     ac70_affiliated.setAaz308(aaz308);
/*  238 */     ac70_affiliated.setAac001(JBCalcDTO.getAac001());
/*      */ 
/*      */ 
/*      */     
/*  242 */     System.out.println(JBCalcDTO.getQtzf31());
/*      */ 
/*      */ 
/*      */     
/*  246 */     ac70_affiliated.setEac046(Double.valueOf(JBCalcDTO.getQtzf31()));
/*  247 */     ac70_affiliated.setEic007(Double.valueOf(JBCalcDTO.getEic007t()));
/*  248 */     ac70_affiliated.setEac048(Double.valueOf(JBCalcDTO.getEic008t()));
/*  249 */     ac70_affiliated.setAac182(Double.valueOf(JBCalcDTO.getEac027lt()));
/*  250 */     ac70_affiliated.setAaz002(JBCalcDTO.getAaz002());
/*      */     
/*  252 */     sess.save(ac70_affiliated);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  402 */     sess.flush();
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Ac20> getPerAaz001(Long aac001) throws AppException {
/*  407 */     StringBuffer sb = new StringBuffer();
/*  408 */     sb.append("select aaz159,aaz001 from ac20 where aac001=" + aac001 + " and aae140 in ('12','17') order by aae140 ");
/*  409 */     HBSession session = HBUtil.getHBSession();
/*  410 */     CommonQueryBS query = new CommonQueryBS();
/*  411 */     query.setConnection(session.connection());
/*  412 */     query.setQuerySQL(sb.toString());
/*  413 */     List<Ac20> list = null;
/*  414 */     Vector<?> vector = query.query();
/*  415 */     Iterator<?> iterator = vector.iterator();
/*  416 */     if (iterator.hasNext()) {
/*  417 */       list = new LinkedList<Ac20>();
/*  418 */       while (iterator.hasNext()) {
/*  419 */         Ac20 dto = new Ac20();
/*  420 */         HashMap tmp = (HashMap)iterator.next();
/*  421 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  422 */         dto.getAac001();
/*  423 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  426 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<JBPaymentApprovedDTO> getPersonInfo(Long aac001) throws AppException {
/*  431 */     StringBuffer sb = new StringBuffer();
/*  432 */     sb.append("select a.aac009,b.aaz289,b.aic020 from ac01 a,ac20 b where a.aac001=b.aac001 and a.aac001=" + aac001 + " and b.aae140='12' order by b.aae140");
/*  433 */     HBSession session = HBUtil.getHBSession();
/*  434 */     CommonQueryBS query = new CommonQueryBS();
/*  435 */     query.setConnection(session.connection());
/*  436 */     query.setQuerySQL(sb.toString());
/*  437 */     List<JBPaymentApprovedDTO> list = null;
/*  438 */     Vector<?> vector = query.query();
/*  439 */     Iterator<?> iterator = vector.iterator();
/*  440 */     if (iterator.hasNext()) {
/*  441 */       list = new LinkedList<JBPaymentApprovedDTO>();
/*  442 */       while (iterator.hasNext()) {
/*  443 */         JBPaymentApprovedDTO dto = new JBPaymentApprovedDTO();
/*  444 */         HashMap tmp = (HashMap)iterator.next();
/*  445 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  446 */         dto.getAac001();
/*  447 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  450 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveAc43(int year, double qtzf3, Long aac001, Long aaz308, Long date_s) throws NumberFormatException, AppException {
/*  456 */     HBSession sess = HBUtil.getHBSession();
/*  457 */     Query query = sess.createQuery("from Ac20 i where i.aac001=:aac001 and i.aae140='10' ");
/*      */     
/*  459 */     query.setLong("aac001", aac001.longValue());
/*  460 */     List<Ac20> ac20List = query.list();
/*  461 */     Long aaz157 = ((Ac20)ac20List.get(0)).getAaz157();
/*  462 */     Long aaz159_s = ((Ac20)ac20List.get(0)).getAaz159();
/*      */ 
/*      */ 
/*      */     
/*  466 */     Double aic020 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("97", Long.valueOf(date_s.longValue())));
/*  467 */     Query aa05info = sess.createQuery("from Aa05 where aaz289='1002' and aae100='1'");
/*  468 */     List<Aa05> aa05lst = aa05info.list();
/*      */ 
/*      */     
/*  471 */     Double aae022 = Double.valueOf(216.96D);
/*  472 */     Double aae020 = Double.valueOf(271.04D);
/*  473 */     Ac43 ac43 = new Ac43();
/*  474 */     Ac43DTO dto = new Ac43DTO();
/*  475 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/*  476 */     dto.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/*  477 */     dto.setEaz058(Long.valueOf(0L));
/*  478 */     dto.setEaz035(Long.valueOf(0L));
/*  479 */     dto.setAaa027("330400");
/*  480 */     dto.setAae002(Long.valueOf(date_s.longValue()));
/*  481 */     dto.setAae003(Long.valueOf(year));
/*  482 */     dto.setAaa115("1");
/*  483 */     dto.setAab033("0");
/*  484 */     dto.setAac001(aac001);
/*  485 */     dto.setAaz001(Long.valueOf(17207L));
/*  486 */     dto.setAae140("10");
/*  487 */     dto.setEac002("0");
/*  488 */     dto.setEac003(Long.valueOf(1L));
/*  489 */     dto.setAic020(Double.valueOf(2712.0D));
/*  490 */     dto.setAae020(Double.valueOf(0.0D));
/*  491 */     dto.setAae022(Double.valueOf(aae022.doubleValue() + aae020.doubleValue()));
/*  492 */     dto.setAae023(aae022);
/*  493 */     dto.setAae058(Double.valueOf(aae022.doubleValue() + aae020.doubleValue()));
/*  494 */     dto.setAae021(Double.valueOf(0.0D));
/*  495 */     dto.setAae024(Double.valueOf(0.0D));
/*  496 */     dto.setAae025(Double.valueOf(0.0D));
/*  497 */     dto.setAae026(Double.valueOf(0.0D));
/*  498 */     dto.setAae027(Double.valueOf(0.0D));
/*  499 */     dto.setAae028(Double.valueOf(0.0D));
/*  500 */     dto.setAae029(Double.valueOf(0.0D));
/*  501 */     dto.setAac013("2");
/*  502 */     dto.setAaz289(Long.valueOf(1002L));
/*  503 */     dto.setAae017("0");
/*  504 */     dto.setEzd001("00");
/*  505 */     dto.setAaz308(aaz308);
/*  506 */     dto.setAae078("1");
/*  507 */     dto.setAaa121("T20009");
/*  508 */     dto.setEaz137("0");
/*  509 */     dto.setAaz157(aaz157);
/*  510 */     dto.setAaz159(aaz159_s);
/*  511 */     dto.setEac066("50");
/*  512 */     dto.setAae300("9");
/*  513 */     CopyEventBeanExtends.copy(dto, ac43);
/*      */     
/*  515 */     sess.save(ac43);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveAc43_2(long aae002, double eac046, Long aac001, Long aaz308) throws NumberFormatException, AppException {
/*  522 */     HBSession sess = HBUtil.getHBSession();
/*  523 */     Query query = sess.createQuery("from Ac20 i where i.aac001=:aac001 and i.aae140='10' ");
/*      */     
/*  525 */     query.setLong("aac001", aac001.longValue());
/*  526 */     List<Ac20> ac20List = query.list();
/*  527 */     Long aaz157 = ((Ac20)ac20List.get(0)).getAaz157();
/*  528 */     Long aaz159_s = ((Ac20)ac20List.get(0)).getAaz159();
/*      */ 
/*      */     
/*  531 */     Ac43 ac43 = new Ac43();
/*  532 */     Ac43DTO dto = new Ac43DTO();
/*  533 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/*  534 */     dto.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/*  535 */     dto.setEaz058(Long.valueOf(0L));
/*  536 */     dto.setEaz035(Long.valueOf(0L));
/*  537 */     dto.setAaa027("330400");
/*  538 */     dto.setAae002(Long.valueOf(aae002));
/*  539 */     dto.setAae003(Long.valueOf(aae002));
/*  540 */     dto.setAaa115("1");
/*  541 */     dto.setAab033("0");
/*  542 */     dto.setAac001(aac001);
/*  543 */     dto.setAaz001(Long.valueOf(197341L));
/*  544 */     dto.setAae140("10");
/*  545 */     dto.setEac002("0");
/*  546 */     dto.setEac003(Long.valueOf(0L));
/*  547 */     dto.setAic020(Double.valueOf(0.0D));
/*  548 */     dto.setAae020(Double.valueOf(0.0D));
/*  549 */     dto.setAae022(Double.valueOf(eac046));
/*  550 */     dto.setAae023(Double.valueOf(eac046));
/*  551 */     dto.setAae058(Double.valueOf(eac046));
/*  552 */     dto.setAae021(Double.valueOf(0.0D));
/*  553 */     dto.setAae024(Double.valueOf(0.0D));
/*  554 */     dto.setAae025(Double.valueOf(0.0D));
/*  555 */     dto.setAae026(Double.valueOf(0.0D));
/*  556 */     dto.setAae027(Double.valueOf(0.0D));
/*  557 */     dto.setAae028(Double.valueOf(0.0D));
/*  558 */     dto.setAae029(Double.valueOf(0.0D));
/*  559 */     dto.setAac013("2");
/*  560 */     dto.setAaz289(Long.valueOf(1002L));
/*  561 */     dto.setAae017("0");
/*  562 */     dto.setEzd001("00");
/*  563 */     dto.setAaz308(aaz308);
/*  564 */     dto.setAae078("1");
/*  565 */     dto.setAaa121("T20016");
/*  566 */     dto.setEaz137("0");
/*  567 */     dto.setAaz157(aaz157);
/*  568 */     dto.setAaz159(aaz159_s);
/*  569 */     dto.setEac066("50");
/*  570 */     dto.setAae300("9");
/*  571 */     CopyEventBeanExtends.copy(dto, ac43);
/*      */     
/*  573 */     sess.save(ac43);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<Ac43> getAc43info(Long aac001) {
/*  580 */     HBSession sess = HBUtil.getHBSession();
/*  581 */     Query query = sess.createQuery("from Ac43 i where i.aac001=:aac001 and  i.aae140='10' order by i.aae003 desc ");
/*      */     
/*  583 */     query.setLong("aac001", aac001.longValue());
/*  584 */     List<Ac43> ac43List = query.list();
/*  585 */     return ac43List;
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
/*      */   public static List<Ac43> getAc43infozd(Long aac001) {
/*  599 */     HBSession sess = HBUtil.getHBSession();
/*  600 */     Query query = sess.createQuery("from Ac43 i where i.aac001=:aac001 and  i.aae140='13' order by i.aae003 desc ");
/*      */     
/*  602 */     query.setLong("aac001", aac001.longValue());
/*  603 */     List<Ac43> ac43List = query.list();
/*  604 */     return ac43List;
/*      */   }
/*      */   
/*      */   public void audit() throws AppException {
/*  608 */     HBSession session = HBUtil.getHBSession();
/*  609 */     List<ItemDTO> listi = new ArrayList<ItemDTO>();
/*  610 */     Query query1 = session.createQuery("from Ac70 i where i.aaz002=:aaz002");
/*  611 */     query1.setLong("aaz002", this.aaz002.longValue());
/*  612 */     List<Ac70> ac70List = query1.list();
/*  613 */     Long aac001 = ((Ac70)ac70List.get(0)).getAac001();
/*  614 */     String aac184 = ((Ac70)ac70List.get(0)).getAac184();
/*  615 */     Long aaz001 = Long.valueOf(0L);
/*  616 */     Long aaz159 = Long.valueOf(0L);
/*  617 */     int date_s = Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)).intValue();
/*  618 */     List<Ac43> ac43lst = getAc43info(aac001);
/*      */     try {
/*  620 */       aaz001 = ((Ac20)getPerAaz001(aac001).get(0)).getAaz001();
/*      */     }
/*  622 */     catch (Exception e) {
/*      */       
/*  624 */       throw new AppException("璇ヤ汉鍛樻棤灞呬繚缁勭粐ID锛堝崟浣嶏級");
/*      */     } 
/*      */     
/*  627 */     try { aaz159 = ((Ac20)getPerAaz001(aac001).get(0)).getAaz159(); } catch (Exception e)
/*  628 */     { throw new AppException("璇ヤ汉鍛樻棤灞呬繚鍙備繚鍏崇郴"); }
/*      */     
/*  630 */     String[] date = (String[])null;
/*  631 */     date = aac184.split(",");
/*  632 */     for (int i = 0; i < date.length; i++) {
/*  633 */       saveAc43(Long.valueOf(date[i]).intValue(), Double.valueOf(((Ac70)ac70List.get(0)).getAac180().longValue()).doubleValue(), aac001, ((Ac70)ac70List.get(0)).getAaz308(), Long.valueOf(date_s));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  640 */     SQLQuery query = session.createSQLQuery("Select e.aaa121,a.aaz002,a.aac177, a.aac183,a.aac001,b.eac001,b.aac003,g.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,g.aae140,a.aac178,a.eac046,g.aac013,round(a.aac178*(a.eic007/a.eac046),2),round(a.aac178*(a.eac048/a.eac046),2), round(a.aac178*(a.aac182/a.eac046),2),round(a.aac183*(a.eic007/a.eac046),2),a.eae021,a.aae133,a.aae136,a.aae008,a.aae010,a.eaz049,a.aae009 From ac70 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f,ac20 g Where a.aac001 = b.aac001 and a.aac001=g.aac001 and g.aae140='10' And g.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 And a.aaz002 = :aaz002");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  647 */     query.setLong("aaz002", this.aaz002.longValue());
/*  648 */     Iterator<Object[]> ite = query.list().iterator();
/*  649 */     if (!ite.hasNext()) {
/*  650 */       throw new AppException("鏈壘鍒板眳淇濊浆鑱屼繚浜嬩欢");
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
/*  661 */     if (ite.hasNext()) {
/*      */       
/*  663 */       Object[] obj = ite.next();
/*  664 */       String aaa121 = obj[0].toString();
/*  665 */       Long aaz002 = Long.valueOf(obj[1].toString());
/*  666 */       Long aae002 = Long.valueOf(obj[2].toString());
/*  667 */       Double aac183 = Double.valueOf(obj[3].toString());
/*      */       
/*  669 */       String eac001 = obj[5].toString();
/*  670 */       String aac003 = obj[6].toString();
/*  671 */       Long aaz001_s = Long.valueOf(obj[7].toString());
/*  672 */       String aab001 = obj[8].toString();
/*  673 */       String aab004 = obj[9].toString();
/*  674 */       String aab019 = obj[10].toString();
/*  675 */       String aab020 = obj[11].toString();
/*  676 */       String aae140 = obj[12].toString();
/*  677 */       Double aac178 = Double.valueOf(Double.valueOf(obj[16].toString()).doubleValue() + Double.valueOf(obj[17].toString()).doubleValue() + Double.valueOf(obj[18].toString()).doubleValue());
/*  678 */       Double eac046 = Double.valueOf(obj[14].toString());
/*  679 */       String aac013 = obj[15].toString();
/*  680 */       Double eic007 = Double.valueOf(obj[16].toString());
/*  681 */       Double eac048 = Double.valueOf(obj[17].toString());
/*  682 */       Double aac182 = Double.valueOf(obj[18].toString());
/*  683 */       Double aac183_1 = Double.valueOf(obj[19].toString());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  696 */       FinancePayDTO ft = new FinancePayDTO();
/*  697 */       List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*  698 */       FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*      */       
/*  700 */       if (obj[23] != null) {
/*  701 */         String aae008 = obj[23].toString();
/*  702 */         ft.setAae008(aae008);
/*      */       } 
/*  704 */       if (obj[24] != null) {
/*  705 */         String aae010 = obj[24].toString();
/*  706 */         ft.setAae010(aae010);
/*      */       } 
/*  708 */       if (obj[25] != null) {
/*  709 */         String str = obj[25].toString();
/*      */       }
/*  711 */       if (obj[26] != null) {
/*  712 */         String aae009 = obj[26].toString();
/*  713 */         ft.setAae009(aae009);
/*      */       } 
/*  715 */       if (obj[20] != null) {
/*  716 */         String eae021 = obj[20].toString();
/*  717 */         fpa.setEae021(eae021);
/*      */       } 
/*  719 */       if (obj[21] != null) {
/*  720 */         String aae133 = obj[21].toString();
/*  721 */         fpa.setAae133(aae133);
/*      */       } 
/*  723 */       if (obj[22] != null) {
/*  724 */         String aae136 = obj[22].toString();
/*  725 */         fpa.setAae136(aae136);
/*      */       } 
/*      */       
/*  728 */       ItemDTO dto = new ItemDTO();
/*  729 */       if (aac013 != null && aac013.equals("2")) {
/*  730 */         dto.setAaa157("120571");
/*      */       } else {
/*      */         
/*  733 */         dto.setAaa157("120570");
/*      */       } 
/*  735 */       dto.setEad018(aac183_1);
/*  736 */       listi.add(dto);
/*      */ 
/*      */       
/*  739 */       ft.setAaa121("T20009");
/*  740 */       ft.setAaz002(this.aaz002);
/*  741 */       ft.setAae002(aae002);
/*  742 */       if (ft.getEad031() != null)
/*  743 */       { ft.setEad031(Double.valueOf(Arith.add(aac183_1.doubleValue(), ft.getEad031().doubleValue()))); }
/*  744 */       else { ft.setEad031(Double.valueOf(aac183_1.doubleValue())); }
/*      */       
/*  746 */       ft.setAac001(aac001);
/*  747 */       ft.setAaz001(aaz001_s);
/*      */       
/*  749 */       fpa.setAab004(aab004);
/*  750 */       fpa.setAab001(aab001);
/*  751 */       fpa.setEac001(eac001);
/*  752 */       fpa.setAac003(aac003);
/*  753 */       fpa.setAab019(aab019);
/*  754 */       fpa.setAab020(aab020);
/*      */       
/*  756 */       List<ItemDTO> list = listi;
/*  757 */       if (list != null && !list.isEmpty()) {
/*  758 */         fundList.addAll(list);
/*      */       }
/*  760 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  761 */       StringBuffer sb = new StringBuffer();
/*  762 */       JSONObject jsonin = JSONObject.fromObject(ft);
/*  763 */       sb.append(jsonin.toString());
/*  764 */       sb.append(";");
/*  765 */       JSONArray jsonarr = JSONArray.fromObject(fundList);
/*  766 */       sb.append(jsonarr.toString());
/*  767 */       sb.append(";");
/*  768 */       jsonin = JSONObject.fromObject(fpa);
/*  769 */       sb.append(jsonin.toString());
/*      */       
/*  771 */       String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/*  772 */       JSONObject jsonobj = JSONObject.fromObject(jsonout);
/*  773 */       if (jsonobj.getInt("ri_ret") != 0) {
/*  774 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*      */       }
/*      */ 
/*      */       
/*  778 */       ft = new FinancePayDTO();
/*  779 */       fundList = new ArrayList<ItemDTO>();
/*  780 */       fpa = new FinanacePayAssistantDTO();
/*      */       
/*  782 */       if (obj[23] != null) {
/*  783 */         String aae008 = obj[23].toString();
/*  784 */         ft.setAae008(aae008);
/*      */       } 
/*  786 */       if (obj[24] != null) {
/*  787 */         String aae010 = obj[24].toString();
/*  788 */         ft.setAae010(aae010);
/*      */       } 
/*  790 */       if (obj[25] != null) {
/*  791 */         String str = obj[25].toString();
/*      */       }
/*  793 */       if (obj[26] != null) {
/*  794 */         String aae009 = obj[26].toString();
/*  795 */         ft.setAae009(aae009);
/*      */       } 
/*  797 */       if (obj[20] != null) {
/*  798 */         String eae021 = obj[20].toString();
/*  799 */         fpa.setEae021(eae021);
/*      */       } 
/*  801 */       if (obj[21] != null) {
/*  802 */         String aae133 = obj[21].toString();
/*  803 */         fpa.setAae133(aae133);
/*      */       } 
/*  805 */       if (obj[22] != null) {
/*  806 */         String aae136 = obj[22].toString();
/*  807 */         fpa.setAae136(aae136);
/*      */       } 
/*      */ 
/*      */       
/*  811 */       List<ItemDTO> list1 = new ArrayList<ItemDTO>();
/*  812 */       List<ItemDTO> list2 = new ArrayList<ItemDTO>();
/*  813 */       List<ItemDTO> list3 = new ArrayList<ItemDTO>();
/*      */       
/*  815 */       if (eic007.doubleValue() != 0.0D && eic007 != null) {
/*  816 */         ItemDTO dto1 = new ItemDTO();
/*  817 */         if (aac013 != null && aac013.equals("2"))
/*  818 */         { dto1.setAaa157("120564"); }
/*  819 */         else { dto1.setAaa157("12056E"); }
/*      */         
/*  821 */         dto1.setEad018(eic007);
/*  822 */         list1.add(dto1);
/*      */       } 
/*  824 */       if (eac048.doubleValue() != 0.0D && eac048 != null) {
/*  825 */         ItemDTO dto2 = new ItemDTO();
/*  826 */         if (aac013 != null && aac013.equals("2")) {
/*  827 */           dto2.setAaa157("120565");
/*      */         } else {
/*  829 */           dto2.setAaa157("12056H");
/*      */         } 
/*  831 */         dto2.setEad018(eac048);
/*  832 */         list2.add(dto2);
/*      */       } 
/*  834 */       if (aac182.doubleValue() != 0.0D && aac182 != null) {
/*  835 */         ItemDTO dto3 = new ItemDTO();
/*  836 */         if (aac013 != null && aac013.equals("2")) {
/*  837 */           dto3.setAaa157("120555");
/*      */         } else {
/*  839 */           dto3.setAaa157("12055E");
/*      */         } 
/*  841 */         dto3.setEad018(aac182);
/*  842 */         list3.add(dto3);
/*      */       } 
/*      */       
/*  845 */       ft.setAaa121("T20012");
/*  846 */       ft.setAaz002(this.aaz002);
/*  847 */       ft.setAae002(aae002);
/*  848 */       if (ft.getEad031() != null)
/*  849 */       { ft.setEad031(Double.valueOf(Arith.add(aac178.doubleValue(), ft.getEad031().doubleValue()))); }
/*  850 */       else { ft.setEad031(Double.valueOf(aac178.doubleValue())); }
/*      */       
/*  852 */       ft.setAac001(aac001);
/*  853 */       ft.setAaz001(aaz001_s);
/*      */       
/*  855 */       fpa.setAab004(aab004);
/*  856 */       fpa.setAab001(aab001);
/*  857 */       fpa.setEac001(eac001);
/*  858 */       fpa.setAac003(aac003);
/*  859 */       fpa.setAab019(aab019);
/*  860 */       fpa.setAab020(aab020);
/*      */       
/*  862 */       if (list1 != null && !list1.isEmpty())
/*  863 */         fundList.addAll(list1); 
/*  864 */       if (list2 != null && !list2.isEmpty())
/*  865 */         fundList.addAll(list2); 
/*  866 */       if (list3 != null && !list3.isEmpty())
/*  867 */         fundList.addAll(list3); 
/*  868 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  869 */       sb = new StringBuffer();
/*  870 */       jsonin = JSONObject.fromObject(ft);
/*  871 */       sb.append(jsonin.toString());
/*  872 */       sb.append(";");
/*  873 */       jsonarr = JSONArray.fromObject(fundList);
/*  874 */       sb.append(jsonarr.toString());
/*  875 */       sb.append(";");
/*  876 */       jsonin = JSONObject.fromObject(fpa);
/*  877 */       sb.append(jsonin.toString());
/*      */       
/*  879 */       jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/*  880 */       jsonobj = JSONObject.fromObject(jsonout);
/*  881 */       if (jsonobj.getInt("ri_ret") != 0) {
/*  882 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  887 */       ft = new FinancePayDTO();
/*  888 */       fundList = new ArrayList<ItemDTO>();
/*  889 */       fpa = new FinanacePayAssistantDTO();
/*      */ 
/*      */       
/*  892 */       if (obj[23] != null) {
/*  893 */         String aae008 = obj[23].toString();
/*  894 */         ft.setAae008(aae008);
/*      */       } 
/*  896 */       if (obj[24] != null) {
/*  897 */         String aae010 = obj[24].toString();
/*  898 */         ft.setAae010(aae010);
/*      */       } 
/*  900 */       if (obj[25] != null) {
/*  901 */         String str = obj[25].toString();
/*      */       }
/*  903 */       if (obj[26] != null) {
/*  904 */         String aae009 = obj[26].toString();
/*  905 */         ft.setAae009(aae009);
/*      */       } 
/*  907 */       if (obj[20] != null) {
/*  908 */         String eae021 = obj[20].toString();
/*  909 */         fpa.setEae021(eae021);
/*      */       } 
/*  911 */       if (obj[21] != null) {
/*  912 */         String aae133 = obj[21].toString();
/*  913 */         fpa.setAae133(aae133);
/*      */       } 
/*  915 */       if (obj[22] != null) {
/*  916 */         String aae136 = obj[22].toString();
/*  917 */         fpa.setAae136(aae136);
/*      */       } 
/*      */       
/*  920 */       List<ItemDTO> list4 = new ArrayList<ItemDTO>();
/*  921 */       ItemDTO dto4 = new ItemDTO();
/*  922 */       dto4.setAaa157("100006");
/*  923 */       dto4.setEad018(aac178);
/*  924 */       list4.add(dto4);
/*      */ 
/*      */       
/*  927 */       ft.setAaa121("I20016");
/*  928 */       ft.setAaz002(this.aaz002);
/*  929 */       ft.setAae002(aae002);
/*  930 */       ft.setAab033("0");
/*  931 */       ft.setAae020("0");
/*  932 */       ft.setAae140("10");
/*  933 */       ft.setAae022(aac178);
/*  934 */       ft.setAae024("0");
/*  935 */       ft.setAae026("0");
/*  936 */       ft.setAae028("0");
/*  937 */       ft.setEzd001("00");
/*  938 */       ft.setEab024("0");
/*  939 */       ft.setAab084("0");
/*  940 */       ft.setAae145("21");
/*  941 */       ft.setAae008("");
/*  942 */       ft.setAae009("");
/*  943 */       ft.setAae010("");
/*  944 */       if (ft.getEad031() != null)
/*  945 */       { ft.setEad031(Double.valueOf(Arith.add(aac178.doubleValue(), ft.getEad031().doubleValue()))); }
/*  946 */       else { ft.setEad031(Double.valueOf(aac178.doubleValue())); }
/*      */       
/*  948 */       ft.setAac001(aac001);
/*  949 */       ft.setAaz001(aaz001_s);
/*      */       
/*  951 */       fpa.setAab004(aab004);
/*  952 */       fpa.setAab001(aab001);
/*  953 */       fpa.setEac001(eac001);
/*  954 */       fpa.setAac003(aac003);
/*  955 */       fpa.setAab019(aab019);
/*  956 */       fpa.setAab020(aab020);
/*      */       
/*  958 */       if (list4 != null && !list4.isEmpty())
/*  959 */         fundList.addAll(list4); 
/*  960 */       ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  961 */       sb = new StringBuffer();
/*  962 */       jsonin = JSONObject.fromObject(ft);
/*  963 */       sb.append(jsonin.toString());
/*  964 */       sb.append(";");
/*  965 */       jsonarr = JSONArray.fromObject(fundList);
/*  966 */       sb.append(jsonarr.toString());
/*  967 */       sb.append(";");
/*  968 */       jsonin = JSONObject.fromObject(fpa);
/*  969 */       sb.append(jsonin.toString());
/*      */       
/*  971 */       jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/*  972 */       jsonobj = JSONObject.fromObject(jsonout);
/*  973 */       if (jsonobj.getInt("ri_ret") != 0) {
/*  974 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  984 */     Query query2 = session.createQuery("from Ac70Affiliated where aaz002=:aaz002");
/*  985 */     query2.setLong("aaz002", this.aaz002.longValue());
/*  986 */     List<Ac70Affiliated> ac70_affiliatedList = query2.list();
/*  987 */     if (ac70_affiliatedList.size() > 0) {
/*  988 */       Double eac046 = ((Ac70Affiliated)ac70_affiliatedList.get(0)).getEac046();
/*  989 */       Long aaz308 = ((Ac70Affiliated)ac70_affiliatedList.get(0)).getAaz308();
/*  990 */       SysCal syscal = new SysCal();
/*  991 */       saveAc43_2(syscal.getOpym().longValue(), eac046.doubleValue(), aac001, aaz308);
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
/*      */   public void calculatePsAccount(Long aac001, Long aaz159, Long aaz159s, Long eac038, String eac040) throws AppException {
/* 1017 */     Connection conn = HBUtil.getHBSession().connection();
/*      */     
/*      */     try {
/* 1020 */       CallableStatement proc = conn.prepareCall("{ call SBP_NTBAccount.P_CalculatePsAccountMain(?,?,?,?,?) }");
/* 1021 */       proc.setLong(1, aac001.longValue());
/* 1022 */       proc.setLong(2, aaz159.longValue());
/* 1023 */       proc.setLong(3, aaz159s.longValue());
/* 1024 */       proc.setLong(4, eac038.longValue());
/* 1025 */       proc.setString(5, "2");
/* 1026 */       proc.execute();
/* 1027 */     } catch (Exception e) {
/* 1028 */       if (e instanceof AppException) {
/* 1029 */         throw (AppException)e;
/*      */       }
/* 1031 */       throw new AppException("涓汉璐︽埛缁撴伅澶辫触", e);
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
/*      */   public String ArePaymentInformation(Long aac001) throws AppException {
/* 1043 */     HBSession sess = HBUtil.getHBSession();
/* 1044 */     Query query = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='12' and a.aae003>=201407").setLong("aac001", aac001.longValue());
/* 1045 */     List<Ac02> list = query.list();
/*      */     
/* 1047 */     if (list.size() >= 1) {
/* 1048 */       return "1";
/*      */     }
/* 1050 */     return "0";
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBresidentsTurnEndowmentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
