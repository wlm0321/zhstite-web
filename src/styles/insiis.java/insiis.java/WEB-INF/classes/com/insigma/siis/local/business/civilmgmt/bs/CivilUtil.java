/*      */ package WEB.com.insigma.siis.local.business.civilmgmt.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceInfoDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceListDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.QueryInfoDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.RepBusinessDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.RepSectionDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.bs.RepStandardDTO;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk25;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk29;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk30;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk43;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk57;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hk58;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4Id;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5Id;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*      */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcd;
/*      */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*      */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*      */ import com.insigma.siis.local.util.CompareUtil;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.beans.Introspector;
/*      */ import java.beans.PropertyDescriptor;
/*      */ import java.math.BigDecimal;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CivilUtil
/*      */ {
/*      */   List<ArchivesAlterDetailDTO> items;
/*      */   
/*      */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/*   80 */     List<Aa10> list = new ArrayList<Aa10>();
/*   81 */     HBSession session = HBUtil.getHBSession();
/*   82 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*      */ 
/*      */       
/*   85 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/*   86 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*   87 */     for (Object[] obj : it) {
/*   88 */       if (obj != null) {
/*   89 */         Aa10 aa10 = new Aa10();
/*   90 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/*   91 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/*   92 */         list.add(aa10);
/*      */       } 
/*      */     } 
/*   95 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void saveHK25(HK25DTO dto) throws AppException {
/*  105 */     HBSession session = HBUtil.getHBSession();
/*  106 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  107 */     Sysfunction sfun = SysfunctionManager.getModuleSysfunction();
/*  108 */     String title = sfun.getTitle();
/*  109 */     String functionid = sfun.getFunctionid();
/*      */ 
/*      */ 
/*      */     
/*  113 */     if (dto != null) {
/*      */       
/*  115 */       List<Hk25> list_hk25 = null;
/*      */       
/*  117 */       if (dto.getHkc310() != null && (
/*  118 */         dto.getHkc310().equals("1") || dto.getHkc310().equals("2") || dto.getHkc310().equals("3"))) {
/*  119 */         list_hk25 = session.createQuery("from Hk25 where hkc310=" + dto.getHkc310() + " and hkc001=" + dto.getHkc001()).list();
/*  120 */       } else if (dto.getHkc311() != null && dto.getHkc311().intValue() != 0) {
/*  121 */         list_hk25 = session.createQuery("from Hk25 where  hkc311=" + dto.getHkc311()).list();
/*  122 */       } else if (dto.getAaz308() != null) {
/*  123 */         list_hk25 = session.createQuery("from Hk25 where  aaz308=" + dto.getAaz308()).list();
/*      */       } 
/*  125 */       if (list_hk25 != null) {
/*  126 */         for (Hk25 hk251 : list_hk25) {
/*  127 */           if (hk251.getHkc312().equals("1")) {
/*  128 */             dto.setHkc311(hk251.getHkc311());
/*  129 */             hk251.setHkc312("0");
/*  130 */             session.update(hk251);
/*      */           } 
/*  132 */           if (hk251.getFunctionid().equals(functionid)) {
/*  133 */             hk251.setHkc314("0");
/*  134 */             session.update(hk251);
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  143 */     dto.setTitle(title);
/*  144 */     dto.setFunctionid(functionid);
/*  145 */     dto.setOpseno(opseno);
/*  146 */     dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  147 */     dto.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  148 */     dto.setHkc037((new com.insigma.siis.local.business.civilmgmt.bs.CivilUtil()).takeUserArea());
/*  149 */     dto.setAae217(HBUtil.getSysdate());
/*  150 */     Hk25 hk25 = new Hk25();
/*  151 */     BeanUtil.propertyCopy(dto, hk25);
/*      */     
/*  153 */     session.save(hk25);
/*  154 */     session.flush();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void changeHkc4(HKC4DTO dto) throws AppException {
/*  165 */     HBSession session = HBUtil.getHBSession();
/*  166 */     Hkc4 hkc4 = (Hkc4)session.createQuery("from Hkc4 where aac001=" + dto.getAac001() + " and hkc001=" + dto.getHkc001()).uniqueResult();
/*  167 */     if (hkc4 == null) {
/*  168 */       hkc4 = new Hkc4();
/*  169 */       Hkc4Id id = new Hkc4Id();
/*  170 */       BeanUtil.propertyCopy(dto, id);
/*  171 */       hkc4.setId(id);
/*      */     } 
/*  173 */     if (dto.getAaz002() != null && dto.getAaz002().intValue() != 0) {
/*  174 */       hkc4.setAaz002(dto.getAaz002());
/*      */     }
/*  176 */     if (dto.getHkc050() != null && !dto.getHkc050().equals("")) {
/*  177 */       hkc4.setHkc050(dto.getHkc050());
/*      */     }
/*  179 */     if (dto.getHkc051() != null && !dto.getHkc051().equals("")) {
/*  180 */       hkc4.setHkc051(dto.getHkc051());
/*      */     }
/*  182 */     hkc4.setHkc184(dto.getHkc184());
/*  183 */     session.saveOrUpdate(hkc4);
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
/*      */   public List<HK25DTO> takeHK20(HK25DTO dto, String filter) throws AppException {
/*  198 */     HBSession sess = HBUtil.getHBSession();
/*  199 */     List<HK25DTO> list_hk25 = new ArrayList<HK25DTO>();
/*  200 */     StringBuffer sql = new StringBuffer("select a.aac001,a.hkc001,a.opseno,a.functionid,a.title,a.aae011,a.aae217,a.aae012,b.aac003,b.aae135,b.aac004,c.hkc142,a.hkc052,a.hkc184,a.hkc037,d.ekc001 from Hk25 a,Ac01 b,Hk01 c,ea51 d where a.hkc001=c.hkc001 and a.aac001=b.aac001 and c.hkc001=d.hkc001(+)");
/*      */     
/*  202 */     StringBuffer sql1 = new StringBuffer("select a.aac001,a.hkc001,a.opseno,a.functionid,a.title,a.aae011,a.aae217,a.aae012,b.aac003,b.aae135,b.aac004,'' hkc142,a.hkc052,a.hkc184,a.hkc037,d.ekc001 from Hk25 a,Ac01 b,Hkc1 c,ea51 d where a.hkc001=c.hkc001 and a.aac001=b.aac001 and c.hkc001=d.hkc001(+)");
/*      */ 
/*      */     
/*  205 */     if (dto != null) {
/*  206 */       if (dto.getAac001() != null) {
/*  207 */         sql.append(" and a.aac001=" + dto.getAac001());
/*  208 */         sql1.append(" and a.aac001=" + dto.getAac001());
/*      */       } 
/*  210 */       if (dto.getHkc001() != null) {
/*  211 */         sql.append(" and a.hkc001=" + dto.getHkc001());
/*  212 */         sql1.append(" and a.hkc001=" + dto.getHkc001());
/*      */       } 
/*  214 */       if (dto.getTitle() != null) {
/*  215 */         sql.append(" and a.title='" + dto.getTitle() + "'");
/*  216 */         sql1.append(" and a.title='" + dto.getTitle() + "'");
/*      */       } 
/*  218 */       if (dto.getFunctionid() != null) {
/*  219 */         sql.append(" and a.functionid in (" + dto.getFunctionid() + ")");
/*  220 */         sql1.append(" and a.functionid in (" + dto.getFunctionid() + ")");
/*      */       } 
/*      */     } 
/*      */     
/*  224 */     if (filter != null && !filter.trim().equals("")) {
/*  225 */       sql.append(filter);
/*  226 */       sql1.append(filter);
/*      */     } 
/*      */     
/*  229 */     sql1.append(" order by aae217 desc ");
/*  230 */     sql.append(" union all ");
/*  231 */     sql.append(sql1);
/*      */     
/*  233 */     CommonQueryBS query = new CommonQueryBS();
/*  234 */     query.setConnection(sess.connection());
/*  235 */     query.setQuerySQL(sql.toString());
/*  236 */     Vector<?> vector = query.query();
/*  237 */     Iterator<?> iterator = vector.iterator();
/*      */     
/*  239 */     while (iterator.hasNext()) {
/*  240 */       HashMap tmp = (HashMap)iterator.next();
/*  241 */       HK25DTO hk25dto = new HK25DTO();
/*  242 */       CopyIgnoreProperty.copyHashMap(tmp, hk25dto);
/*  243 */       list_hk25.add(hk25dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  253 */     return list_hk25;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double takeHkc098(String hkc009) throws AppException {
/*  263 */     Long aae003 = Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L);
/*  264 */     if (hkc009 == null || hkc009.trim().equals(""))
/*  265 */       throw new AppException("璇峰厛閫夋嫨浣庝繚鐢宠绫诲瀷锛?); 
/*  266 */     if (hkc009.equals("1")) {
/*  267 */       return Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("800", aae003));
/*      */     }
/*  269 */     return Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("801", aae003));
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
/*      */   public String takeUserArea() throws AppException {
/*  296 */     String hkc037 = SysUtil.getCacheCurrentUser().getUser().getDept();
/*  297 */     return hkc037;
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
/*      */   public void checkUserArea(String aac001) throws AppException {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public personInfoDTO takeUserInfo() throws AppException {
/*  377 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void takeInterface(InterfaceQueryDTO dto) throws AppException {
/*  388 */     HBSession session = HBUtil.getHBSession();
/*  389 */     String flag = dto.getFlag();
/*  390 */     Long aac001 = dto.getAac001();
/*      */     try {
/*  392 */       Connection conn = session.connection();
/*  393 */       CallableStatement proc = conn.prepareCall("{ call sbp_mztb.P_TakeInterfaceAll(?,?,?)}");
/*  394 */       proc.setLong(1, dto.getHkc001().longValue());
/*  395 */       proc.setLong(2, dto.getAac001().longValue());
/*  396 */       proc.setString(3, dto.getFlag());
/*  397 */       proc.execute();
/*  398 */     } catch (Exception e) {
/*  399 */       e.printStackTrace();
/*  400 */       if (flag == "0" || flag.equals("0"))
/*  401 */         throw new AppException("鑾峰彇鎺ュ彛鏁版嵁澶辫触锛?" + aac001 + ":" + e.toString() + ")"); 
/*  402 */       if (flag == "1" || flag.equals("1")) {
/*  403 */         throw new AppException("閲嶆柊鑾峰彇鎺ュ彛鏁版嵁澶辫触锛?" + aac001 + ":" + e.toString() + ")");
/*      */       }
/*  405 */       throw new AppException("鍏朵粬鑾峰彇鎺ュ彛鏁版嵁澶辫触锛?" + aac001 + ":" + e.toString() + ")");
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
/*      */   public List<QueryInfoDTO> queryInfo(InterfaceQueryDTO ifdto) throws AppException {
/*  419 */     Long aac001 = Long.valueOf(0L);
/*  420 */     Long hkc001 = ifdto.getHkc001();
/*  421 */     String hkc142 = ifdto.getHkc142();
/*  422 */     List<QueryInfoDTO> list = new ArrayList<QueryInfoDTO>();
/*  423 */     QueryInfoDTO dto = new QueryInfoDTO();
/*  424 */     List<InterfaceInfoDTO> ifinfo = new ArrayList<InterfaceInfoDTO>();
/*  425 */     List<InterfaceListDTO> iflist = new ArrayList<InterfaceListDTO>();
/*  426 */     HBSession session = HBUtil.getHBSession();
/*  427 */     if (hkc142 != null && hkc142 != "" && !hkc142.equals("")) {
/*  428 */       Aa10 aa10 = (Aa10)session.createQuery("from Aa10 where aaa100='HKC142' and aaa102='" + hkc142 + "'").uniqueResult();
/*  429 */       if (aa10 == null) {
/*  430 */         throw new AppException("鏍稿鐢宠绫诲瀷涓嶅瓨鍦紒");
/*      */       }
/*  432 */       Hk01 hk01 = (Hk01)session.createQuery("from Hk01 where hkc001=" + hkc001 + " and aae100='1' and hkc142=" + hkc142).uniqueResult();
/*  433 */       if (hk01 == null) {
/*  434 */         throw new AppException("鏍稿鐢宠绫诲瀷涓?" + aa10.getAaa103() + ">鐨勬牳瀵圭敵璇蜂笉瀛樺湪锛?);
/*      */       }
/*  436 */       aac001 = hk01.getAac001();
/*      */     } else {
/*  438 */       Hk01 hk01 = (Hk01)session.createQuery("from Hk01 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/*  439 */       if (hk01 == null) {
/*  440 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*      */       }
/*  442 */       aac001 = hk01.getAac001();
/*      */     } 
/*      */     
/*  445 */     Ac01 ac01 = (Ac01)session.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  446 */     if (ac01 == null) {
/*  447 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦紒");
/*      */     }
/*      */     
/*  450 */     List<Hk29> list_hk29 = session.createQuery("from Hk29 where hkc001=" + hkc001).list();
/*  451 */     if (list_hk29 != null) {
/*  452 */       for (Hk29 hk29 : list_hk29) {
/*  453 */         InterfaceInfoDTO dtoinfo = new InterfaceInfoDTO();
/*  454 */         BeanUtil.propertyCopy(hk29.getId(), dtoinfo);
/*  455 */         BeanUtil.propertyCopy(hk29, dtoinfo);
/*  456 */         ifinfo.add(dtoinfo);
/*      */         
/*  458 */         InterfaceListDTO dtolist = new InterfaceListDTO();
/*  459 */         List<Hk30> list_hk30 = session.createQuery("from Hk30 where hkc198=" + hk29.getHkc198() + " and aae100='1'").list();
/*  460 */         if (list_hk30 != null) {
/*  461 */           for (Hk30 hk30 : list_hk30) {
/*  462 */             if (hk30 == null) {
/*  463 */               throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勬帴鍙ｆ槑缁嗕俊鎭?(hkc198=" + hk29.getHkc198() + ")");
/*      */             }
/*  465 */             BeanUtil.propertyCopy(hk30, dtolist);
/*  466 */             iflist.add(dtolist);
/*      */           } 
/*      */         }
/*      */       } 
/*      */     }
/*  471 */     dto.setInterfaceInfo(ifinfo);
/*  472 */     dto.setInterfaceList(iflist);
/*  473 */     list.add(dto);
/*  474 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ArchivesAlterDetailDTO> compare(InfoRegFormDTO dto) throws AppException {
/*  484 */     Query hkc1Query = HBUtil.getHBSession().createQuery(" from Hkc1  where hkc001=:hkc001 and aae100='1'");
/*  485 */     hkc1Query.setLong("hkc001", dto.getHkc001().longValue());
/*      */     
/*  487 */     Hkc1 oldHkc1 = hkc1Query.list().get(0);
/*      */     
/*  489 */     Query hkc3Query = HBUtil.getHBSession().createQuery(" from Hkc3  where hkc001=:hkc001");
/*  490 */     hkc3Query.setLong("hkc001", dto.getHkc001().longValue());
/*  491 */     Hkc3 oldHkc3 = hkc3Query.list().get(0);
/*      */     
/*  493 */     Query hkc8Query = HBUtil.getHBSession().createQuery(" from Hkc8  where hkc001=:hkc001");
/*  494 */     hkc8Query.setLong("hkc001", dto.getHkc001().longValue());
/*  495 */     Hkc8 oldHkc8 = hkc8Query.list().get(0);
/*      */     
/*  497 */     Hkc1 newHkc1 = new Hkc1();
/*  498 */     Hkc3 newHkc3 = new Hkc3();
/*  499 */     Hkc8 newHkc8 = new Hkc8();
/*  500 */     BeanUtil.propertyCopy(oldHkc1, newHkc1);
/*  501 */     BeanUtil.propertyCopy(oldHkc3, newHkc3);
/*  502 */     BeanUtil.propertyCopy(oldHkc8, newHkc8);
/*  503 */     BeanUtil.propertyCopy(dto, newHkc1);
/*      */ 
/*      */     
/*  506 */     newHkc1.setAaz002(oldHkc1.getAaz002());
/*  507 */     newHkc1.setHkc178(oldHkc1.getHkc178());
/*      */     
/*  509 */     newHkc1.setAae100(oldHkc1.getAae100());
/*  510 */     newHkc1.setAae012(oldHkc1.getAae012());
/*  511 */     newHkc1.setAae217(oldHkc1.getAae217());
/*  512 */     newHkc1.setHkc035(oldHkc1.getHkc035());
/*  513 */     newHkc1.setHkc036(oldHkc1.getHkc036());
/*  514 */     newHkc1.setHkc037(oldHkc1.getHkc037());
/*      */ 
/*      */     
/*  517 */     BeanUtil.propertyCopy(dto, newHkc3);
/*  518 */     BeanUtil.propertyCopy(dto, newHkc8);
/*      */     
/*  520 */     List<ArchivesAlterDetailDTO> hkc1Items = ArchivesAlterEventBS.propertyCompare(oldHkc1, newHkc1, "Hkc1");
/*  521 */     List<ArchivesAlterDetailDTO> hkc3Items = ArchivesAlterEventBS.propertyCompare(oldHkc3, newHkc3, "Hkc3");
/*  522 */     List<ArchivesAlterDetailDTO> hkc8Items = ArchivesAlterEventBS.propertyCompare(oldHkc8, newHkc8, "Hkc8");
/*  523 */     hkc8Items.addAll(hkc1Items);
/*  524 */     hkc8Items.addAll(hkc3Items);
/*  525 */     for (int i = 0; i < hkc8Items.size(); i++) {
/*  526 */       ((ArchivesAlterDetailDTO)hkc8Items.get(i)).setAaz308(dto.getAaz308());
/*      */     }
/*  528 */     return hkc8Items;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/*  538 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  540 */     this.items = new ArrayList<ArchivesAlterDetailDTO>();
/*  541 */     List<Hkcd> hkcdList = sess.createQuery("from Hkcd a where a.id.aaz308=:aaz308")
/*  542 */       .setLong("aaz308", aaz308.longValue()).list();
/*  543 */     for (int i = 0; i < hkcdList.size(); i++) {
/*  544 */       Hkcd hkcd = hkcdList.get(i);
/*  545 */       ArchivesAlterDetailDTO dto = new ArchivesAlterDetailDTO();
/*  546 */       BeanUtil.propertyCopy(hkcd, dto);
/*  547 */       BeanUtil.propertyCopy(hkcd.getId(), dto);
/*  548 */       this.items.add(dto);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNewValue(Object newObj, String tableName) throws AppException {
/*  559 */     tableName = tableName.toUpperCase();
/*      */     try {
/*  561 */       PropertyDescriptor[] props = Introspector.getBeanInfo(newObj.getClass(), Object.class).getPropertyDescriptors();
/*  562 */       for (int i = 0; i < props.length; i++) {
/*  563 */         if (CompareUtil.isBasicClass(props[i].getPropertyType())) {
/*  564 */           String colName = props[i].getName().toUpperCase();
/*  565 */           for (int j = 0; j < this.items.size(); j++) {
/*  566 */             ArchivesAlterDetailDTO dto = this.items.get(j);
/*  567 */             if (dto.getEae001().equalsIgnoreCase(tableName) && dto.getEae015().equalsIgnoreCase(colName)) {
/*  568 */               String newValue = dto.getEae018();
/*  569 */               if (props[i].getPropertyType() == String.class) {
/*  570 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { newValue });
/*  571 */               } else if (props[i].getPropertyType() == Long.class) {
/*  572 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Long(newValue) });
/*  573 */               } else if (props[i].getPropertyType() == Integer.class) {
/*  574 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Integer(newValue) });
/*  575 */               } else if (props[i].getPropertyType() == Short.class) {
/*  576 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Short(newValue) });
/*  577 */               } else if (props[i].getPropertyType() == Float.class) {
/*  578 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Float(newValue) });
/*  579 */               } else if (props[i].getPropertyType() == Double.class) {
/*  580 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Double(newValue) });
/*  581 */               } else if (props[i].getPropertyType() == Date.class) {
/*  582 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : DateUtil.parseDate(newValue) });
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } else {
/*  587 */           Object o = props[i].getReadMethod().invoke(newObj, new Object[0]);
/*  588 */           setNewValue(o, tableName);
/*      */         } 
/*      */       } 
/*  591 */     } catch (Exception e) {
/*  592 */       if (e instanceof AppException) {
/*  593 */         throw (AppException)e;
/*      */       }
/*  595 */       throw new AppException("璧嬪€煎け璐?, e);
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
/*      */   public String filterArea() {
/*  608 */     String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
/*      */     
/*  610 */     String sql = "(Select distinct a.userid From Sysuserarearef a,(select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030')  and aae100 = '1' ) t start with  t.aaa102 In (Select areaid From Sysuserarearef Where  userid ='" + 
/*      */ 
/*      */ 
/*      */       
/*  614 */       userid + "')" + 
/*  615 */       " connect by prior t.aaa102 = t.aaa105) b " + 
/*  616 */       " where a.aaa100=b.aaa100 and a.areaid=b.aaa102)";
/*  617 */     return sql;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String filterArea2() {
/*  627 */     String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
/*      */     
/*  629 */     String sql = "(select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030')  and aae100 = '1' ) t start with  t.aaa102 In (Select areaid From Sysuserarearef Where  userid ='" + 
/*      */ 
/*      */       
/*  632 */       userid + "')" + 
/*  633 */       " connect by prior t.aaa102 = t.aaa105) ";
/*  634 */     return sql;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ArchivesAlterDetailDTO> getItems() {
/*  640 */     return this.items;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setItems(List<ArchivesAlterDetailDTO> items) {
/*  645 */     this.items = items;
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
/*      */   public void RepOrBackBusiness(RepBusinessDTO rbDto) throws AppException {
/*  661 */     Long sq_aaz296 = Long.valueOf(0L);
/*  662 */     Long eac064 = rbDto.getEac064_s();
/*  663 */     String aaa036 = "";
/*  664 */     Double aae019 = Double.valueOf(0.0D);
/*  665 */     Hk57 hk57 = new Hk57();
/*      */     
/*  667 */     HBSession sess = HBUtil.getHBSession();
/*  668 */     List<E> list_aa17 = sess.createSQLQuery("select aaa036 from aa17 where eae004=0 and eae003=" + rbDto.getEae003()).list();
/*  669 */     if (list_aa17.size() == 1) {
/*  670 */       aaa036 = list_aa17.get(0).toString();
/*      */     } else {
/*  672 */       throw new AppException("寰呴亣椤圭洰鑾峰彇澶辫触!");
/*      */     } 
/*      */     
/*  675 */     Hk57 hk57_old = (Hk57)sess.createQuery("from Hk57 where aac001=" + rbDto.getAac001() + " and aaa036=" + aaa036).uniqueResult();
/*  676 */     if (hk57_old != null) {
/*  677 */       sq_aaz296 = hk57_old.getAaz296();
/*      */     } else {
/*  679 */       sq_aaz296 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ296")));
/*  680 */       hk57.setAaa036(aaa036);
/*  681 */       hk57.setAac001(rbDto.getAac001());
/*  682 */       hk57.setAae019(aae019);
/*  683 */       hk57.setAaz296(sq_aaz296);
/*  684 */       hk57.setEae003(rbDto.getEae003());
/*  685 */       sess.save(hk57);
/*      */     } 
/*      */     
/*  688 */     int months = DateUtil.monthsBetween_L(rbDto.getEac064_e(), rbDto.getEac064_s()) + 1;
/*  689 */     for (int i = 0; i < months; i++) {
/*  690 */       Long sq_aaz297 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ297")));
/*  691 */       Double aae019_ls = Double.valueOf(0.0D);
/*  692 */       List<E> list_ac83 = sess.createSQLQuery("select nvl(sum(aae019),0) from ac83 t where t.eaz047 = (select eaz047 from ac82 a where a.eae003 = '" + 
/*  693 */           rbDto.getEae003() + 
/*  694 */           "' and a.aac001 = " + rbDto.getAac001() + " and a.aae002 = '" + eac064 + "')" + 
/*  695 */           "and t.aaa036 = '" + aaa036 + "' and t.eac064 = '" + eac064 + "'").list();
/*  696 */       if (list_ac83.size() == 1) {
/*  697 */         aae019_ls = Double.valueOf(Double.parseDouble(list_ac83.get(0).toString()));
/*      */       } else {
/*  699 */         throw new AppException(eac064 + "鐨勫彂鏀鹃噾棰濊幏鍙栧け璐?");
/*      */       } 
/*  701 */       aae019_ls = Double.valueOf(rbDto.getAae019().doubleValue() - aae019_ls.doubleValue());
/*  702 */       double f1 = aae019_ls.doubleValue();
/*  703 */       BigDecimal b1 = new BigDecimal(f1);
/*  704 */       double f2 = 0.0D;
/*  705 */       BigDecimal b2 = new BigDecimal(f2);
/*  706 */       if (b1.compareTo(b2) != 0) {
/*  707 */         Hk58 hk58 = new Hk58();
/*  708 */         hk58.setAae002(eac064);
/*  709 */         hk58.setAae013(rbDto.getAae013());
/*  710 */         hk58.setAae019(aae019_ls);
/*  711 */         hk58.setAaz296(sq_aaz296);
/*  712 */         hk58.setAaz297(sq_aaz297);
/*  713 */         hk58.setAaz308(rbDto.getAaz308());
/*  714 */         sess.save(hk58);
/*      */       } 
/*      */ 
/*      */       
/*  718 */       eac064 = Long.valueOf(Long.parseLong(String.valueOf(DateUtil.addMonths(Integer.parseInt(eac064.toString()), 1))));
/*  719 */       aae019 = Double.valueOf(aae019.doubleValue() + aae019_ls.doubleValue());
/*      */     } 
/*      */ 
/*      */     
/*  723 */     List<E> list_hk58 = sess.createSQLQuery("select nvl(sum(aae019),0) from hk58 where aaz296=" + sq_aaz296).list();
/*  724 */     Double aae019_ct = Double.valueOf(0.0D);
/*  725 */     if (list_hk58.size() == 1) {
/*  726 */       aae019_ct = Double.valueOf(Double.parseDouble(list_hk58.get(0).toString()));
/*      */     } else {
/*  728 */       throw new AppException("鎬婚噾棰濊幏鍙栧け璐?");
/*      */     } 
/*  730 */     Hk57 hk57_bak = (Hk57)sess.createQuery("from Hk57 where aac001=" + rbDto.getAac001() + " and aaa036=" + aaa036 + " and aaz296=" + sq_aaz296).uniqueResult();
/*  731 */     if (hk57_bak != null) {
/*  732 */       hk57_bak.setAae019(Double.valueOf(aae019_ct.doubleValue() + aae019.doubleValue()));
/*  733 */       sess.update(hk57_bak);
/*      */     } else {
/*  735 */       throw new AppException("璋冩暣淇℃伅鑾峰彇澶辫触!");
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
/*      */   public void CivilOncePay(RepBusinessDTO formDTO) throws AppException {
/*  750 */     BenefitOtherOncePaySaveDTO saveDTO = new BenefitOtherOncePaySaveDTO();
/*  751 */     BeanUtil.propertyCopy(formDTO, saveDTO);
/*      */     
/*  753 */     int months = DateUtil.monthsBetween_L(formDTO.getEac064_e(), formDTO.getEac064_s()) + 1;
/*      */     
/*  755 */     Long aaz002 = formDTO.getAaz002();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  772 */     SysCal syscal = new SysCal();
/*      */     
/*  774 */     saveDTO.setAaz002(aaz002);
/*  775 */     saveDTO.setAae002(formDTO.getAae002());
/*  776 */     saveDTO.setAae140(formDTO.getEae003());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  785 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/*  786 */     BeanUtil.propertyCopy(formDTO, items);
/*  787 */     items.setAaz308(saveDTO.getAaz308());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  793 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  794 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*      */     
/*  796 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  797 */     CopyIgnoreProperty.copy(saveDTO, onceBenefitDTO);
/*  798 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/*  799 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  800 */     onceBenefitDTO.setEae003(formDTO.getEae003());
/*  801 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*      */     
/*  803 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  804 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/*      */     
/*  806 */     if (formDTO.getEic023().equals("60")) {
/*      */       
/*  808 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  809 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  810 */       if (formDTO.getEae003().equals("80")) {
/*  811 */         onceBenefitItemDTO.setAaa036("800001");
/*      */       } else {
/*  813 */         onceBenefitItemDTO.setAaa036("810001");
/*      */       } 
/*  815 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  816 */       onceBenefitItemDTO.setAaa037("姘戞斂涓€娆℃€цˉ鍙?);
/*      */ 
/*      */       
/*  819 */       onceBenefitItemDTO.setAae041(formDTO.getEac064_s());
/*  820 */       onceBenefitItemDTO.setAae042(formDTO.getEac064_e());
/*  821 */       onceBenefitItemDTO.setEac062(new Long(months));
/*  822 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  823 */       onceBenefitList.add(onceBenefitItemDTO);
/*  824 */       onceBenefitEventBS.setItems(onceBenefitList);
/*  825 */     } else if (formDTO.getEic023().equals("62")) {
/*      */       
/*  827 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  828 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  829 */       if (formDTO.getEae003().equals("82")) {
/*  830 */         onceBenefitItemDTO.setAaa036("820001");
/*      */       } else {
/*  832 */         onceBenefitItemDTO.setAaa036("820001");
/*      */       } 
/*  834 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  835 */       onceBenefitItemDTO.setAaa037("姘戞斂鏁戝姪鎶ラ攢");
/*      */ 
/*      */       
/*  838 */       onceBenefitItemDTO.setAae041(formDTO.getEac064_s());
/*  839 */       onceBenefitItemDTO.setAae042(formDTO.getEac064_e());
/*  840 */       onceBenefitItemDTO.setEac062(new Long(months));
/*  841 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  842 */       onceBenefitList.add(onceBenefitItemDTO);
/*  843 */       onceBenefitEventBS.setItems(onceBenefitList);
/*      */     } else {
/*      */       
/*  846 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  847 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*      */       
/*  849 */       if (formDTO.getEae003().equals("80")) {
/*  850 */         onceBenefitItemDTO.setAaa036("800001");
/*      */       } else {
/*  852 */         onceBenefitItemDTO.setAaa036("810001");
/*      */       } 
/*  854 */       onceBenefitItemDTO.setAae019(Double.valueOf(formDTO.getEac046().toString()));
/*  855 */       onceBenefitItemDTO.setAaa037("姘戞斂浣庝繚鍏朵粬涓€娆℃€ф敮浠樹簨浠?);
/*      */ 
/*      */       
/*  858 */       onceBenefitItemDTO.setAae041(formDTO.getEac064_s());
/*  859 */       onceBenefitItemDTO.setAae042(formDTO.getEac064_e());
/*  860 */       onceBenefitItemDTO.setEac062(new Long(months));
/*  861 */       onceBenefitItemDTO.setEac063(Double.valueOf(formDTO.getEac046().toString()));
/*  862 */       onceBenefitList.add(onceBenefitItemDTO);
/*  863 */       onceBenefitEventBS.setItems(onceBenefitList);
/*      */     } 
/*      */ 
/*      */     
/*  867 */     onceBenefitEventBS.save();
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
/*      */   public List<RepSectionDTO> getStandard(RepSectionDTO dto, RepStandardDTO sdto) throws AppException {
/*  885 */     List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/*  886 */     Double hkc182 = sdto.getHkc182();
/*  887 */     Double hkc183 = sdto.getHkc183();
/*  888 */     Long eac064 = dto.getEac064_e();
/*  889 */     Long eac064_s = dto.getEac064_s();
/*  890 */     Long eac064_e = dto.getEac064_e();
/*  891 */     Double hkc182_ls = Double.valueOf(0.0D);
/*  892 */     Double hkc183_ls = Double.valueOf(0.0D);
/*  893 */     Double aae019 = dto.getAae019();
/*  894 */     int sCount = 0;
/*  895 */     int num = DateUtil.monthsBetween_L(dto.getEac064_e(), dto.getEac064_s()) + 1;
/*  896 */     for (int i = 1; i <= num; i++) {
/*  897 */       HBSession sess = HBUtil.getHBSession();
/*  898 */       CommonQueryBS query = new CommonQueryBS();
/*  899 */       query.setConnection(sess.connection());
/*  900 */       String sql = "select * from aa02 t where t.eaa022 in ('800', '801') and t.eaa021 = (select max(eaa021) from aa02 where eaa022 in ('800', '801') and eaa021<=" + eac064 + ")";
/*  901 */       query.setQuerySQL(sql);
/*  902 */       Vector<?> vector = query.query();
/*  903 */       Iterator<?> iterator = vector.iterator();
/*  904 */       if (iterator != null) {
/*      */         
/*  906 */         while (iterator.hasNext()) {
/*  907 */           HashMap tmp = (HashMap)iterator.next();
/*      */           
/*  909 */           if (tmp.get("eaa022").toString().equals("800")) {
/*  910 */             hkc183_ls = Double.valueOf(tmp.get("eaa023").toString());
/*      */           }
/*  912 */           if (tmp.get("eaa022").toString().equals("801")) {
/*  913 */             hkc182_ls = Double.valueOf(tmp.get("eaa023").toString());
/*      */           }
/*      */         } 
/*      */       } else {
/*  917 */         throw new AppException("浣庝繚鏍囧噯鑾峰彇澶辫触!");
/*      */       } 
/*  919 */       double f1 = hkc182_ls.doubleValue();
/*  920 */       BigDecimal b1 = new BigDecimal(f1);
/*  921 */       hkc182_ls = Double.valueOf(b1.setScale(4, 4).doubleValue());
/*  922 */       double f2 = hkc183_ls.doubleValue();
/*  923 */       BigDecimal b2 = new BigDecimal(f2);
/*  924 */       hkc183_ls = Double.valueOf(b2.setScale(4, 4).doubleValue());
/*  925 */       double f3 = hkc182.doubleValue();
/*  926 */       BigDecimal b3 = new BigDecimal(f3);
/*  927 */       hkc182 = Double.valueOf(b3.setScale(4, 4).doubleValue());
/*  928 */       double f4 = hkc183.doubleValue();
/*  929 */       BigDecimal b4 = new BigDecimal(f4);
/*  930 */       hkc183 = Double.valueOf(b4.setScale(4, 4).doubleValue());
/*      */ 
/*      */       
/*  933 */       if (b1.compareTo(b3) != 0 || b2.compareTo(b4) != 0) {
/*  934 */         if (eac064 == dto.getEac064_e()) {
/*  935 */           aae019 = Double.valueOf(aae019.doubleValue() + (hkc182_ls.doubleValue() - hkc182.doubleValue()) * sdto.getHkc180().longValue() + (hkc183_ls.doubleValue() - hkc183.doubleValue()) * sdto.getHkc181().longValue());
/*      */         } else {
/*  937 */           RepSectionDTO repSectionDTO = new RepSectionDTO();
/*  938 */           repSectionDTO.setEac064_e(eac064_e);
/*  939 */           repSectionDTO.setEac064_s(eac064_s);
/*  940 */           repSectionDTO.setAae019(aae019);
/*  941 */           lst.add(repSectionDTO);
/*  942 */           aae019 = Double.valueOf(aae019.doubleValue() + (hkc182_ls.doubleValue() - hkc182.doubleValue()) * sdto.getHkc180().longValue() + (hkc183_ls.doubleValue() - hkc183.doubleValue()) * sdto.getHkc181().longValue());
/*  943 */           hkc182 = hkc182_ls;
/*  944 */           hkc183 = hkc183_ls;
/*  945 */           eac064_s = dto.getEac064_s();
/*  946 */           eac064_e = eac064;
/*  947 */           sCount++;
/*      */         } 
/*      */       } else {
/*  950 */         eac064_s = eac064;
/*      */       } 
/*      */       
/*  953 */       eac064 = Long.valueOf(Long.parseLong(String.valueOf(DateUtil.addMonths(Integer.parseInt(eac064.toString()), -1))));
/*      */     } 
/*  955 */     RepSectionDTO odto = new RepSectionDTO();
/*  956 */     odto.setEac064_e(eac064_e);
/*  957 */     odto.setEac064_s(eac064_s);
/*  958 */     odto.setAae019(aae019);
/*  959 */     lst.add(odto);
/*  960 */     return lst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long dataTrans(InterfaceQueryDTO dto) throws AppException {
/*  970 */     HBSession sess = HBUtil.getHBSession();
/*  971 */     Long hkc001_hk0_ = dto.getHkc001();
/*  972 */     Long hkc001 = null;
/*  973 */     Hkc1 hkc1old = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + hkc001_hk0_).uniqueResult();
/*  974 */     if (hkc1old == null) {
/*  975 */       hkc001 = dto.getHkc001();
/*      */     } else {
/*  977 */       hkc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC001")));
/*      */     } 
/*      */     
/*  980 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hkc001_hk0_).uniqueResult();
/*  981 */     Hkc1 hkc1 = new Hkc1();
/*  982 */     BeanUtil.propertyCopy(hk40, hkc1);
/*  983 */     hkc1.setHkc001(hkc001);
/*  984 */     hkc1.setAae100("1");
/*  985 */     hkc1.setHkc320("0");
/*  986 */     sess.save(hkc1);
/*  987 */     sess.flush();
/*      */ 
/*      */     
/*  990 */     List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc023 = '1' and hkc001=" + hkc001_hk0_).list();
/*  991 */     if (list_hk41 != null && list_hk41.size() > 0) {
/*  992 */       for (Hk41 hk41 : list_hk41) {
/*  993 */         CommonQueryBS query = new CommonQueryBS();
/*  994 */         query.setConnection(sess.connection());
/*  995 */         String sql = "select a.aac001 from Hkc2 a,Hkc1 b where a.hkc001=b.hkc001 and b.aae100='1' and a.aac001=" + hk41.getId().getAac001() + " and (hkc305 is null or hkc305 ='1')";
/*  996 */         query.setQuerySQL(sql);
/*  997 */         Vector<?> vector = query.query();
/*  998 */         Iterator<?> iterator = vector.iterator();
/*  999 */         if (iterator != null && 
/* 1000 */           iterator.hasNext()) {
/* 1001 */           HashMap tmp = (HashMap)iterator.next();
/* 1002 */           Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/* 1003 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 1004 */           throw new AppException("濮撳悕:" + ac01.getAac003() + "韬唤璇?" + ac01.getAae135() + ",璇ヤ汉鍛樺凡瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭?");
/*      */         } 
/*      */         
/* 1007 */         Hkc2 hkc2 = new Hkc2();
/* 1008 */         BeanUtil.propertyCopy(hk41, hkc2);
/* 1009 */         hkc2.getId().setHkc001(hkc001);
/* 1010 */         hkc2.setHkc305("1");
/* 1011 */         sess.save(hkc2);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1016 */     Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + hkc001_hk0_).uniqueResult();
/* 1017 */     Hkc3 hkc3 = new Hkc3();
/* 1018 */     BeanUtil.propertyCopy(hk42, hkc3);
/* 1019 */     hkc3.getId().setHkc001(hkc001);
/* 1020 */     sess.save(hkc3);
/*      */ 
/*      */     
/* 1023 */     Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + hkc001_hk0_).uniqueResult();
/* 1024 */     Hkc8 hkc8 = new Hkc8();
/* 1025 */     BeanUtil.propertyCopy(hk43, hkc8);
/* 1026 */     hkc8.setHkc001(hkc001);
/* 1027 */     sess.save(hkc8);
/*      */ 
/*      */     
/* 1030 */     Hk06 hk06 = (Hk06)sess.createQuery("from Hk06 where hkc001=" + hkc001_hk0_).uniqueResult();
/* 1031 */     Hkc5 hkc5 = new Hkc5();
/* 1032 */     Hkc5Id hkc5id = new Hkc5Id();
/* 1033 */     hkc5id.setAac001(hk06.getAac001());
/* 1034 */     hkc5id.setHkc001(hkc001);
/* 1035 */     hkc5.setId(hkc5id);
/* 1036 */     BeanUtil.propertyCopy(hk06, hkc5);
/* 1037 */     sess.save(hkc5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1053 */     Hk01 hk01_ = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001_hk0_).uniqueResult();
/* 1054 */     hk01_.setAae100("0");
/* 1055 */     sess.update(hk01_);
/*      */     
/* 1057 */     sess.flush();
/* 1058 */     return hkc001;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\bs\CivilUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
