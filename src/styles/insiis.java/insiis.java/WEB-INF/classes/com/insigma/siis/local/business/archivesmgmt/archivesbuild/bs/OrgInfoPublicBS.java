/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrganizationBasePropertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae53;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ea05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab32;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab34;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab70;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab71;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae18;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*      */ import com.insigma.siis.local.business.common.entity.Aa05;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.common.entity.Aa50;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae02;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.common.entity.Ea33;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import java.beans.BeanInfo;
/*      */ import java.beans.Introspector;
/*      */ import java.beans.PropertyDescriptor;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.SQLException;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class OrgInfoPublicBS
/*      */   extends BSSupport
/*      */ {
/*      */   public List<Ab02> getOrgInsureInfo(Long aaz001, String aab051) throws AppException {
/*   68 */     HBSession session = HBUtil.getHBSession();
/*   69 */     String hql = "from Ab02 where aae140 not in ('10','11','12','13','14','16','17','86','30','50')    and aaz001=" + aaz001;
/*   70 */     if (aab051 != null && !"".equalsIgnoreCase(aab051)) {
/*   71 */       hql = String.valueOf(hql) + " and aab051='" + aab051 + "'";
/*      */     } else {
/*   73 */       hql = String.valueOf(hql) + " and aab051 in ('1','2')";
/*   74 */     }  hql = String.valueOf(hql) + " order by aab033 desc, aae140 asc";
/*   75 */     Query query_ab02 = session.createQuery(hql);
/*   76 */     List<Ab02> list_ab02 = query_ab02.list();
/*   77 */     return list_ab02;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getOrgId(String aab001) throws AppException {
/*   87 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   89 */     Query query = session.createQuery(
/*   90 */         "from Ab01 a where a.aab001=:aab001");
/*   91 */     query.setString("aab001", aab001);
/*   92 */     List<Ab01> list = query.list();
/*   93 */     if (list.size() <= 0) {
/*   94 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*      */     }
/*   96 */     Ab01 ab01 = list.get(0);
/*   97 */     Long aaz001 = ab01.getAaz001();
/*   98 */     return aaz001;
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
/*      */   public String getAaa149value(String aaa100, String aaa102) throws AppException {
/*  110 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  112 */     Query query = session.createQuery(
/*  113 */         "from Aa10 a where a.aaa100=:aaa100 and a.aaa102=:aaa102");
/*  114 */     query.setString("aaa100", aaa100);
/*  115 */     query.setString("aaa102", aaa102);
/*  116 */     List<Aa10> list = query.list();
/*  117 */     if (list.size() <= 0) {
/*  118 */       throw new AppException("璇ユ墍灞炶涓氫笉瀛樺湪!");
/*      */     }
/*  120 */     Aa10 aa10 = list.get(0);
/*  121 */     String aaa105 = aa10.getAaa105();
/*  122 */     return aaa105;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SaveOrgInsDTO getOrgIdByAab030(String aab030) throws AppException {
/*  133 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  135 */     Query query = session.createQuery(
/*  136 */         "from Ab01 a where a.aab030=:aab030");
/*  137 */     query.setString("aab030", aab030);
/*  138 */     List<Ab01> ab01Lst = query.list();
/*  139 */     if (ab01Lst.size() <= 0) {
/*  140 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*      */     }
/*  142 */     Ab01 ab01 = ab01Lst.get(0);
/*  143 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, ab01.getAaz001());
/*  144 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/*  145 */     if (ab01 != null) {
/*  146 */       CopyIgnoreProperty.copy(ab01, dto);
/*      */     }
/*  148 */     if (ae10 != null) {
/*  149 */       CopyIgnoreProperty.copy(ae10, dto);
/*      */     }
/*  151 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getelb002(String elb001, String day) throws AppException {
/*  162 */     HBSession session = HBUtil.getHBSession();
/*  163 */     CallableStatement proc = null;
/*  164 */     String elb002 = null;
/*      */     try {
/*  166 */       proc = session
/*  167 */         .connection()
/*  168 */         .prepareCall(
/*  169 */           "{ call P_GETELB002(?,?,?) }");
/*  170 */       proc.setString(1, elb001);
/*  171 */       proc.setInt(2, Integer.parseInt(day));
/*      */       
/*  173 */       proc.registerOutParameter(3, 12);
/*  174 */       proc.execute();
/*      */       
/*  176 */       elb002 = proc.getString(3);
/*      */       
/*  178 */       session.flush();
/*  179 */     } catch (SQLException e) {
/*  180 */       throw new AppException("鑾峰彇绔ｅ伐鏃堕棿澶辫触", e);
/*      */     } finally {
/*      */       try {
/*  183 */         if (proc != null)
/*  184 */           proc.close(); 
/*  185 */       } catch (SQLException ex) {
/*  186 */         throw new AppException("", ex);
/*      */       } 
/*      */     } 
/*      */     
/*  190 */     return elb002;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SaveOrgInsDTO getInfoByAaz001(Long aaz001) throws AppException {
/*  201 */     HBSession session = HBUtil.getHBSession();
/*  202 */     Ab01 ab01 = (Ab01)session.get(Ab01.class, aaz001);
/*      */ 
/*      */     
/*  205 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/*  206 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/*  207 */     if (ab01 != null)
/*  208 */       CopyEventBeanExtends.copy(ab01, dto); 
/*  209 */     if (ae10 != null)
/*  210 */       CopyEventBeanExtends.copy(ae10, dto); 
/*  211 */     if (dto == null)
/*  212 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦紝璇风‘璁ゅ悗鍐嶈緭鍏?); 
/*  213 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SaveOrgInsDTO getAaz306ByAaz001(Long aaz001) throws AppException {
/*  224 */     HBSession session = HBUtil.getHBSession();
/*  225 */     Ab58 ab58 = new Ab58();
/*  226 */     ab58 = session.createQuery("from Ab58 a where a.aaz001 = '" + aaz001 + "'").list().get(0);
/*  227 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/*  228 */     dto.setAaz306(ab58.getAaz306());
/*  229 */     return dto;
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
/*      */   public SaveOrgInsDTO getOrgInfo(String aab001) throws AppException {
/*  241 */     Long aaz001 = getOrgId(aab001);
/*  242 */     return getInfoByAaz001(aaz001);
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
/*      */   public List<InsureRulesDTO> getEa33Info(String eab014, String aab019, String eab031, String aab022) throws AppException {
/*  268 */     String hql = null;
/*  269 */     if ("1".equalsIgnoreCase(eab031)) {
/*  270 */       hql = "from Ea33 a where a.aab019='" + aab019 + "' and a.eab014='" + eab014 + "' and (a.aab022 is null or a.aab022='" + aab022 + "') and a.aae100='1' and a.aae140 not in ('10','11','12','13','14','16','17','86','30','50')  " + 
/*  271 */         "order by a.eaa018 desc,a.aab033 desc,a.aae140 asc,a.aaz289 asc";
/*      */     } else {
/*  273 */       hql = "from Ea33 a where a.aab019='" + aab019 + "' and a.eab014='" + eab014 + "' and (a.aab022 is null or a.aab022='" + aab022 + "') and a.ezd001!='10' and a.aae140 not in ('10','11','12','13','14','16','17','86','30','50') " + 
/*  274 */         "and a.aae100='1' order by a.eaa018 desc,a.aab033 desc,a.aae140 asc,a.aaz289 asc";
/*  275 */     }  List<Ea33> list_ea33 = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/*  276 */     List<InsureRulesDTO> list_dto = new ArrayList<InsureRulesDTO>();
/*  277 */     if (list_ea33 != null && list_ea33.size() > 0) {
/*  278 */       for (int i = 0; i < list_ea33.size(); i++) {
/*      */         
/*  280 */         InsureRulesDTO dto = new InsureRulesDTO();
/*  281 */         CopyEventBeanExtends.copy(list_ea33.get(i), dto);
/*  282 */         list_dto.add(dto);
/*      */       } 
/*      */     }
/*  285 */     return list_dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String createAab001() throws AppException {
/*  294 */     String aab001 = null;
/*  295 */     for (int i = 0;; i++) {
/*      */       
/*      */       try {
/*  298 */         aab001 = HBUtil.getSequence("SQ_AAB001");
/*  299 */       } catch (Exception e) {
/*  300 */         throw new AppException("鐢熸垚鍗曚綅缂栧彿鍑洪敊!", e);
/*      */       } 
/*  302 */       if (checkAab001(aab001) != null)
/*      */         break; 
/*      */     } 
/*  305 */     return aab001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String produceAab001() throws AppException {
/*  314 */     String aab001 = null;
/*  315 */     String aab001_seq = null;
/*  316 */     HBSession sess = HBUtil.getHBSession();
/*  317 */     CommonQueryBS query = new CommonQueryBS();
/*  318 */     query.setConnection(sess.connection());
/*  319 */     String sql = "select last_number from user_sequences where sequence_name='SQ_AUTOAAB001'";
/*      */     
/*  321 */     for (int i = 0;; i++) {
/*      */ 
/*      */       
/*      */       try {
/*  325 */         query.setQuerySQL(sql);
/*  326 */         Vector<?> vector = query.query();
/*  327 */         Iterator<?> iterator = vector.iterator();
/*  328 */         if (iterator != null)
/*      */         {
/*  330 */           while (iterator.hasNext()) {
/*      */             
/*  332 */             HashMap tmp = (HashMap)iterator.next();
/*  333 */             aab001 = tmp.get("last_number").toString();
/*      */           } 
/*      */         }
/*  336 */       } catch (Exception e) {
/*  337 */         throw new AppException("鐢熸垚鍗曚綅缂栧彿鍑洪敊!", e);
/*      */       } 
/*  339 */       if (checkProAab001(aab001) != null) {
/*      */         break;
/*      */       }
/*  342 */       aab001_seq = HBUtil.getSequence("SQ_AUTOAAB001");
/*      */     } 
/*      */ 
/*      */     
/*  346 */     return aab001;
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
/*      */   public String checkProAab001(String aab001) throws AppException {
/*  367 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*      */     try {
/*  369 */       bs.getOrgInfo(aab001);
/*  370 */     } catch (Exception e) {
/*      */       try {
/*  372 */         checkAe53(aab001);
/*  373 */       } catch (Exception ex) {
/*  374 */         return aab001;
/*      */       } 
/*      */     } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String checkAab001(String aab001) throws AppException {
/*  403 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*      */     try {
/*  405 */       bs.getOrgInfo(aab001);
/*  406 */     } catch (Exception e) {
/*  407 */       return aab001;
/*      */     } 
/*  409 */     return null;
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
/*      */   public Ae53 checkAe53(String aab001) throws AppException {
/*  425 */     HBSession session = HBUtil.getHBSession();
/*  426 */     Query query = session.createQuery("from Ae53 a where a.aaz312 = 'aab001' and a.aaz313 ='" + aab001 + "'");
/*  427 */     if (query.list().size() <= 0) {
/*  428 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*      */     }
/*  430 */     Ae53 Ae53 = query.list().get(0);
/*  431 */     return Ae53;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String createAab002() throws AppException {
/*  440 */     String aab002 = null;
/*  441 */     for (int i = 0;; i++) {
/*      */       
/*      */       try {
/*  444 */         aab002 = HBUtil.getSequence("SQ_AAB002");
/*  445 */       } catch (Exception e) {
/*  446 */         throw new AppException("鐢熸垚鍗曚綅缂栧彿鍑洪敊!", e);
/*      */       } 
/*  448 */       OrganizationPublicBS bs = new OrganizationPublicBS();
/*  449 */       Ab58 ab58 = bs.getOrgInfoByAab002(aab002);
/*  450 */       if (ab58 == null)
/*      */         break; 
/*      */     } 
/*  453 */     return aab002;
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
/*      */   public boolean checkTaxid(String aab030) throws AppException {
/*  465 */     Query query = HBUtil.getHBSession().createQuery(
/*  466 */         "from Ab01 a where a.aab030=:aab030");
/*  467 */     query.setString("aab030", aab030);
/*  468 */     List<Ab01> ab01Lst = query.list();
/*  469 */     if (ab01Lst.size() > 0) {
/*  470 */       return false;
/*      */     }
/*  472 */     return true;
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
/*      */   public KeyAndValueDTO getAab001KeyAndValue(Long aaz001) throws AppException {
/*  486 */     Query query = HBUtil.getHBSession().createQuery("from Ab01 a where a.aaz001=:aaz001");
/*  487 */     query.setLong("aaz001", aaz001.longValue());
/*  488 */     List<Ab01> ab01Lst = query.list();
/*  489 */     if (ab01Lst.size() > 0) {
/*  490 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  491 */       dto.setKey("aab001");
/*  492 */       dto.setValue(((Ab01)ab01Lst.get(0)).getAab001());
/*  493 */       return dto;
/*      */     } 
/*  495 */     throw new AppException("缁勭粐ID涓? + aaz001 + "鐨勫崟浣嶅湪鍗曚綅鍩烘湰琛ㄩ噷娌℃暟鎹?);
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
/*      */   public List<KeyAndValueDTO> getAab001ConveneKeyAndValue(Long aac001) throws AppException {
/*  508 */     HBSession sess = HBUtil.getHBSession();
/*  509 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  510 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031=:aac031 and a.aae140 not in ('12','13','14') order by aaz001 desc");
/*      */     
/*  512 */     query_ac20.setLong("aac001", aac001.longValue());
/*  513 */     query_ac20.setString("aac031", "1");
/*  514 */     List<Ac20> ac20Lst = query_ac20.list();
/*  515 */     Long aaz001 = null;
/*  516 */     if (ac20Lst.size() > 0) {
/*  517 */       aaz001 = ((Ac20)ac20Lst.get(0)).getAaz001();
/*      */     } else {
/*      */       
/*  520 */       throw new AppException("鑱屽伐鐜板湪鏄腑鏂姸鎬侊紝娌℃湁涓庡崟浣嶇殑濮旀墭鍏崇郴锛?);
/*      */     } 
/*  522 */     com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS bs = new com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS();
/*  523 */     KeyAndValueDTO keyDto = bs.getAab001KeyAndValue(aaz001);
/*  524 */     keyLst.add(keyDto);
/*  525 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  526 */       Ac20 ac20 = ac20Lst.get(i);
/*  527 */       Long aaz001_new = ac20.getAaz001();
/*  528 */       if (!aaz001_new.toString().equalsIgnoreCase(aaz001.toString())) {
/*  529 */         aaz001 = aaz001_new;
/*  530 */         keyDto = bs.getAab001KeyAndValue(aaz001);
/*  531 */         keyLst.add(keyDto);
/*      */       } 
/*      */     } 
/*      */     
/*  535 */     return keyLst;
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
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aaz001) throws AppException {
/*  550 */     HBSession sess = HBUtil.getHBSession();
/*  551 */     CommonQueryBS query = new CommonQueryBS();
/*  552 */     query.setConnection(sess.connection());
/*  553 */     String sql = "select distinct(a.aae140) from Ab02 a where a.aaz001=" + aaz001 + " order by a.aae140 asc";
/*  554 */     query.setQuerySQL(sql);
/*  555 */     Vector<?> vector = query.query();
/*  556 */     Iterator<?> iterator = vector.iterator();
/*  557 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  558 */     if (iterator != null)
/*      */     {
/*  560 */       while (iterator.hasNext()) {
/*      */         
/*  562 */         HashMap tmp = (HashMap)iterator.next();
/*  563 */         String aae140 = tmp.get("aae140").toString();
/*  564 */         KeyAndValueDTO dto = new KeyAndValueDTO();
/*  565 */         dto.setKey(aae140);
/*  566 */         dto.setValue(CodeManager.getValueByCode("AAE140", aae140));
/*  567 */         keyLst.add(dto);
/*      */       } 
/*      */     }
/*  570 */     return keyLst;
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
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001, Long aaz001, String aac031) throws AppException {
/*  597 */     HBSession sess = HBUtil.getHBSession();
/*  598 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  599 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aac031=:aac031 order by a.aaz308 desc,a.aae036 desc");
/*  600 */     query_ac20.setLong("aac001", aac001.longValue());
/*  601 */     query_ac20.setString("aac031", aac031);
/*  602 */     List<Ac20> ac20Lst = query_ac20.list();
/*  603 */     Long aaz001_old = null;
/*  604 */     if (ac20Lst.size() > 0) {
/*  605 */       aaz001_old = ((Ac20)ac20Lst.get(0)).getAaz001();
/*      */     } else {
/*      */       
/*  608 */       throw new AppException("鑱屽伐鐜板湪鏄腑鏂姸鎬侊紝娌℃湁涓庡崟浣嶇殑濮旀墭鍏崇郴锛?);
/*      */     } 
/*  610 */     com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS bs = new com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS();
/*  611 */     KeyAndValueDTO keyDto = bs.getAab001KeyAndValue(aaz001_old);
/*  612 */     keyLst.add(keyDto);
/*  613 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  614 */       Ac20 ac20 = ac20Lst.get(i);
/*  615 */       Long aaz001_new = ac20.getAaz001();
/*  616 */       if (!aaz001_new.toString().equalsIgnoreCase(aaz001_old.toString())) {
/*  617 */         aaz001_old = aaz001_new;
/*  618 */         keyDto = bs.getAab001KeyAndValue(aaz001_old);
/*  619 */         keyLst.add(keyDto);
/*      */       } 
/*      */     } 
/*      */     
/*  623 */     return keyLst;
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
/*      */   public OrgArchiveQueryDTO getOrgArchiveQuery(Long aaz001) throws AppException {
/*  636 */     HBSession sess = HBUtil.getHBSession();
/*  637 */     OrgArchiveQueryDTO orgArchiveQueryDTO = new OrgArchiveQueryDTO();
/*  638 */     List<OrgArchiveQueryDTO.OrgArchiveQueryPara> queryLst = new ArrayList<OrgArchiveQueryDTO.OrgArchiveQueryPara>();
/*      */     
/*  640 */     CommonQueryBS query_org = new CommonQueryBS();
/*  641 */     query_org.setConnection(sess.connection());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  646 */     query_org.setQuerySQL("select distinct opseno,aae002,aae284,aae011,aae014,aae217,aae218,aaz002,aaa121  from ( select distinct o.opseno,s.aae002,a.aae284,(select t.operatorname from sysuser t where lower(username)=a.aae011) aae011,(select t.operatorname from sysuser t where lower(username)=a.aae014) aae014,a.aae217,a.aae218,a.aaz002,a.aaa121 from operationaudit o,sbds_userlog s,Ae02 a where o.opseno=s.opseno and s.aab001='" + 
/*      */ 
/*      */         
/*  649 */         aaz001 + "' and o.seno=a.aaz002 " + 
/*  650 */         "union all " + 
/*  651 */         "select distinct o.opseno,a.aae002,a.aae284,(select t.operatorname from sysuser t where lower(username)=a.aae011) aae011," + 
/*  652 */         " (select t.operatorname from sysuser t where lower(username)=a.aae014) aae014,a.aae217,a.aae218,a.aaz002,a.aaa121 " + 
/*  653 */         "from operationaudit o,Ae02 a,v_ac20ac25 b,aa50 c where o.seno=a.aaz002 and a.aaz002=c.aaz002 and c.aaz308=b.aaz308 and b.aaz001=" + aaz001 + " )  order by opseno desc");
/*      */ 
/*      */ 
/*      */     
/*  657 */     Vector<?> vector_org = query_org.query();
/*  658 */     Iterator<?> iterator_org = vector_org.iterator();
/*  659 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/*  660 */     while (iterator_org.hasNext()) {
/*      */       
/*  662 */       HashMap tmp = (HashMap)iterator_org.next();
/*  663 */       dto.getClass(); OrgArchiveQueryDTO.OrgArchiveQueryPara p = new OrgArchiveQueryDTO.OrgArchiveQueryPara(dto);
/*  664 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/*  665 */       Query query_ae02_A10006 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121=:aaa121");
/*  666 */       query_ae02_A10006.setLong("aaz002", p.getAaz002().longValue());
/*  667 */       query_ae02_A10006.setString("aaa121", "A10006");
/*  668 */       if (query_ae02_A10006.list().size() > 0) {
/*  669 */         Ae02 ae02 = query_ae02_A10006.list().get(0);
/*  670 */         OrgArchiveQueryDTO queryDto = getOrgChangeInfo(ae02.getAaz002(), Boolean.valueOf(true), Boolean.valueOf(false));
/*  671 */         if (queryDto.getAb34Lst().size() > 0) {
/*  672 */           p.setChangeFlag(true);
/*      */         }
/*      */       } 
/*  675 */       Query query_ae02_A10005 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and (a.aaa121=:aaa121 or a.aaa121=:aaa121_2)");
/*  676 */       query_ae02_A10005.setLong("aaz002", p.getAaz002().longValue());
/*  677 */       query_ae02_A10005.setString("aaa121", "A10005");
/*  678 */       query_ae02_A10005.setString("aaa121_2", "A40001");
/*  679 */       if (query_ae02_A10005.list().size() > 0) {
/*  680 */         Ae02 ae02 = query_ae02_A10005.list().get(0);
/*  681 */         OrgArchiveQueryDTO queryDto = getOrgChangeInfo(ae02.getAaz002(), Boolean.valueOf(false), Boolean.valueOf(true));
/*  682 */         if (queryDto.getAe19Lst().size() > 0) {
/*  683 */           p.setArchiveFlag(true);
/*      */         }
/*      */       } 
/*  686 */       queryLst.add(p);
/*      */     } 
/*  688 */     orgArchiveQueryDTO.setOrgChangeLst(queryLst);
/*  689 */     return orgArchiveQueryDTO;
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
/*      */   public OrgArchiveQueryDTO getOrgChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag) throws AppException {
/*  702 */     HBSession sess = HBUtil.getHBSession();
/*  703 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/*  704 */     if (changeFlag.booleanValue()) {
/*  705 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/*  706 */       query_aa50.setLong("aaz002", aaz002.longValue());
/*  707 */       query_aa50.setString("aaz309", "AB32");
/*  708 */       List<Aa50> aa50Lst = query_aa50.list();
/*  709 */       List<OrgArchiveQueryDTO.OrgInsureChangePara> plst = new ArrayList<OrgArchiveQueryDTO.OrgInsureChangePara>();
/*  710 */       for (int i = 0; i < aa50Lst.size(); i++) {
/*  711 */         Aa50 aa50 = aa50Lst.get(i);
/*  712 */         Query query_ab32 = sess.createQuery("from Ab32 a where a.aaz308=:aaz308 and a.aae160=:aae160");
/*  713 */         query_ab32.setLong("aaz308", aa50.getAaz308().longValue());
/*  714 */         query_ab32.setString("aae160", "332");
/*  715 */         List<Ab32> ab325Lst = query_ab32.list();
/*  716 */         if (ab325Lst.size() > 0) {
/*  717 */           Ab32 ab32 = ab325Lst.get(0);
/*  718 */           Query query_ab34 = sess.createQuery("from Ab34 a where a.aaz308=:aaz308");
/*  719 */           query_ab34.setLong("aaz308", ab32.getAaz308().longValue());
/*  720 */           List<Ab34> ab34Lst = query_ab34.list();
/*  721 */           for (int j = 0; j < ab34Lst.size(); j++) {
/*  722 */             dto.getClass(); OrgArchiveQueryDTO.OrgInsureChangePara p = new OrgArchiveQueryDTO.OrgInsureChangePara(dto);
/*  723 */             Ab34 ab34 = ab34Lst.get(j);
/*  724 */             if (ab34.getAae122().equalsIgnoreCase("AAZ289")) {
/*  725 */               p.setAae123(CodeManager.getValueByCode("AAZ289", ab34.getAae123()));
/*  726 */               p.setAae124(CodeManager.getValueByCode("AAZ289", ab34.getAae124()));
/*      */             } 
/*  728 */             if (ab34.getAae122().equalsIgnoreCase("AAB033")) {
/*  729 */               p.setAae123(CodeManager.getValueByCode("AAB033", ab34.getAae123()));
/*  730 */               p.setAae124(CodeManager.getValueByCode("AAB033", ab34.getAae124()));
/*      */             } 
/*  732 */             if (ab34.getAae122().equalsIgnoreCase("AAB453")) {
/*  733 */               p.setAae123(CodeManager.getValueByCode("AAB453", ab34.getAae123()));
/*  734 */               p.setAae124(CodeManager.getValueByCode("AAB453", ab34.getAae124()));
/*      */             } 
/*  736 */             Query query_ab02 = sess.createQuery("from Ab02 b where b.aaz040=:aaz040");
/*  737 */             query_ab02.setLong("aaz040", ab32.getAaz040().longValue());
/*  738 */             Ab02 ab02 = (Ab02)query_ab02.uniqueResult();
/*  739 */             if (ab02 != null && ab02.getAae140() != null) {
/*  740 */               p.setAae140(CodeManager.getValueByCode("AAE140", ab02.getAae140()));
/*      */             }
/*  742 */             p.setAae121(ab34.getAae121());
/*  743 */             plst.add(p);
/*      */           } 
/*      */         } 
/*      */       } 
/*  747 */       dto.setAb34Lst(plst);
/*      */     } 
/*  749 */     if (archiveFlag.booleanValue()) {
/*  750 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/*  751 */       query_aa50.setLong("aaz002", aaz002.longValue());
/*  752 */       query_aa50.setString("aaz309", "AE18");
/*  753 */       List<Aa50> aa50Lst = query_aa50.list();
/*  754 */       List<OrgArchiveQueryDTO.OrgInsureChangePara> pLst = new ArrayList<OrgArchiveQueryDTO.OrgInsureChangePara>();
/*  755 */       for (int i = 0; i < aa50Lst.size(); i++) {
/*  756 */         Aa50 aa50 = aa50Lst.get(i);
/*  757 */         Query query_ae18 = sess.createQuery("from Ae18 a where a.aaz308=:aaz308");
/*  758 */         query_ae18.setLong("aaz308", aa50.getAaz308().longValue());
/*  759 */         List<Ae18> ae18Lst = query_ae18.list();
/*  760 */         if (ae18Lst.size() > 0) {
/*  761 */           Ae18 ae18 = ae18Lst.get(0);
/*  762 */           Query query_ae19 = sess.createQuery("from Ae19 a where a.aaz308=:aaz308");
/*  763 */           query_ae19.setLong("aaz308", ae18.getAaz308().longValue());
/*  764 */           List<Ae19> ae19Lst = query_ae19.list();
/*  765 */           for (int j = 0; j < ae19Lst.size(); j++) {
/*  766 */             dto.getClass(); OrgArchiveQueryDTO.OrgInsureChangePara p = new OrgArchiveQueryDTO.OrgInsureChangePara(dto);
/*  767 */             Ae19 ae19 = ae19Lst.get(j);
/*  768 */             CopyIgnoreProperty.copy(ae19, p);
/*  769 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB019")) {
/*  770 */               p.setAae123(CodeManager.getValueByCode("AAB019", ae19.getAae123()));
/*  771 */               p.setAae124(CodeManager.getValueByCode("AAB019", ae19.getAae124()));
/*      */             } 
/*  773 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB020")) {
/*  774 */               p.setAae123(CodeManager.getValueByCode("AAB020", ae19.getAae123()));
/*  775 */               p.setAae124(CodeManager.getValueByCode("AAB020", ae19.getAae124()));
/*      */             } 
/*  777 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB023")) {
/*  778 */               p.setAae123(CodeManager.getValueByCode("AAB023", ae19.getAae123()));
/*  779 */               p.setAae124(CodeManager.getValueByCode("AAB023", ae19.getAae124()));
/*      */             } 
/*  781 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB021")) {
/*  782 */               p.setAae123(CodeManager.getValueByCode("AAB021", ae19.getAae123()));
/*  783 */               p.setAae124(CodeManager.getValueByCode("AAB021", ae19.getAae124()));
/*      */             } 
/*  785 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB006")) {
/*  786 */               p.setAae123(CodeManager.getValueByCode("AAB006", ae19.getAae123()));
/*  787 */               p.setAae124(CodeManager.getValueByCode("AAB006", ae19.getAae124()));
/*      */             } 
/*  789 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB301")) {
/*  790 */               p.setAae123(CodeManager.getValueByCode("AAB301", ae19.getAae123()));
/*  791 */               p.setAae124(CodeManager.getValueByCode("AAB301", ae19.getAae124()));
/*      */             } 
/*  793 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB009")) {
/*  794 */               p.setAae123(CodeManager.getValueByCode("EAB009", ae19.getAae123()));
/*  795 */               p.setAae124(CodeManager.getValueByCode("EAB009", ae19.getAae124()));
/*      */             } 
/*  797 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB030")) {
/*  798 */               p.setAae123(CodeManager.getValueByCode("EAB030", ae19.getAae123()));
/*  799 */               p.setAae124(CodeManager.getValueByCode("EAB030", ae19.getAae124()));
/*      */             } 
/*  801 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB014")) {
/*  802 */               p.setAae123(CodeManager.getValueByCode("EAB014", ae19.getAae123()));
/*  803 */               p.setAae124(CodeManager.getValueByCode("EAB014", ae19.getAae124()));
/*      */             } 
/*  805 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB025")) {
/*  806 */               p.setAae123(CodeManager.getValueByCode("EAB025", ae19.getAae123()));
/*  807 */               p.setAae124(CodeManager.getValueByCode("EAB025", ae19.getAae124()));
/*      */             } 
/*  809 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAB022")) {
/*  810 */               p.setAae123(CodeManager.getValueByCode("AAB022", ae19.getAae123()));
/*  811 */               p.setAae124(CodeManager.getValueByCode("AAB022", ae19.getAae124()));
/*      */             } 
/*  813 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB029")) {
/*  814 */               p.setAae123(CodeManager.getValueByCode("EAB029", ae19.getAae123()));
/*  815 */               p.setAae124(CodeManager.getValueByCode("EAB029", ae19.getAae124()));
/*      */             } 
/*  817 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB010")) {
/*  818 */               p.setAae123(CodeManager.getValueByCode("EAB010", ae19.getAae123()));
/*  819 */               p.setAae124(CodeManager.getValueByCode("EAB010", ae19.getAae124()));
/*      */             } 
/*  821 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAA149")) {
/*  822 */               p.setAae123(CodeManager.getValueByCode("AAA149", ae19.getAae123()));
/*  823 */               p.setAae124(CodeManager.getValueByCode("AAA149", ae19.getAae124()));
/*      */             } 
/*  825 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("AAA148")) {
/*  826 */               p.setAae123(CodeManager.getValueByCode("AAA148", ae19.getAae123()));
/*  827 */               p.setAae124(CodeManager.getValueByCode("AAA148", ae19.getAae124()));
/*      */             } 
/*  829 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB031")) {
/*  830 */               p.setAae123(CodeManager.getValueByCode("EAB031", ae19.getAae123()));
/*  831 */               p.setAae124(CodeManager.getValueByCode("EAB031", ae19.getAae124()));
/*      */             } 
/*  833 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("EAB026")) {
/*  834 */               p.setAae123(CodeManager.getValueByCode("EAB026", ae19.getAae123()));
/*  835 */               p.setAae124(CodeManager.getValueByCode("EAB026", ae19.getAae124()));
/*      */             } 
/*  837 */             if (ae19.getAae122().toUpperCase().equalsIgnoreCase("TCQ001")) {
/*  838 */               p.setAae123(CodeManager.getValueByCode("TCQ001", ae19.getAae123()));
/*  839 */               p.setAae124(CodeManager.getValueByCode("TCQ001", ae19.getAae124()));
/*      */             } 
/*  841 */             p.setAae121(ae19.getAae121());
/*  842 */             pLst.add(p);
/*      */           } 
/*      */         } 
/*      */       } 
/*  846 */       dto.setAe19Lst(pLst);
/*      */     } 
/*  848 */     return dto;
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
/*      */   public String getAaa149ByAab022(String aab022) throws AppException {
/*  860 */     HBSession sess = HBUtil.getHBSession();
/*  861 */     Query query = sess.createQuery("from Ea05 a where a.aab022=:aab022");
/*  862 */     query.setString("aab022", aab022);
/*  863 */     List<Ea05> ea05Lst = query.list();
/*  864 */     if (ea05Lst.size() > 0) {
/*  865 */       return ((Ea05)ea05Lst.get(0)).getAaa149();
/*      */     }
/*  867 */     throw new AppException("璇ヨ涓氭病鏈夊搴旂殑琛屼笟椋庨櫓绫诲埆锛?);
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
/*      */   public void getOrgInsType(Long aaz001) throws AppException {
/*  879 */     HBSession sess = HBUtil.getHBSession();
/*  880 */     Query query = sess.createQuery("from Ab02 a where a.aab051 in('1','2') and a.aaz001=:aaz001");
/*  881 */     query.setLong("aaz001", aaz001.longValue());
/*  882 */     List<Ab02> ab02Lst = query.list();
/*  883 */     if (ab02Lst.size() <= 0) {
/*  884 */       throw new AppException("璇ュ崟浣嶇殑鍙備繚鐘舵€佷笉鏄弬淇濈即璐广€佹殏鍋滅即璐圭姸鎬侊紝鏃犳硶娉ㄩ攢");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean getOrgFundType(Long aaz001) throws AppException {
/*  895 */     HBSession sess = HBUtil.getHBSession();
/*  896 */     Query query = sess.createQuery("from Ab10 a where a.aaz001=:aaz001 and a.aae078=:aae078");
/*  897 */     query.setLong("aaz001", aaz001.longValue());
/*  898 */     query.setString("aae078", "0");
/*  899 */     List<Ab10> ab10Lst = query.list();
/*  900 */     if (ab10Lst.size() >= 1)
/*      */     {
/*  902 */       return Boolean.valueOf(true);
/*      */     }
/*  904 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getOrgPersonType(Long aaz001) throws AppException {
/*  915 */     HBSession sess = HBUtil.getHBSession();
/*  916 */     CommonQueryBS query = new CommonQueryBS();
/*  917 */     query.setConnection(sess.connection());
/*  918 */     String sql = "select sum(s.count) count from (Select Count(a.aac001)  as count From ac02 a ,ac20 b Where a.Aaz159 = b.Aaz159 And a.aac008 = '1'And a.Eac070 = '0' And b.aaz001='" + 
/*  919 */       aaz001 + "' And b.aac031 In ('1','2')" + 
/*  920 */       " Union All Select Count(a.aac001) as count  From ac02 a ,ac20 b Where a.Aaz159 = b.Aaz159 And a.aac008 = '1'" + 
/*  921 */       "And a.Eac070 <> '0' And b.aaz001='" + aaz001 + "') s";
/*  922 */     query.setQuerySQL(sql);
/*  923 */     Vector<?> vector = query.query();
/*  924 */     Iterator<?> iterator = vector.iterator();
/*  925 */     if (iterator.hasNext()) {
/*  926 */       HashMap tmp = (HashMap)iterator.next();
/*  927 */       Long count = Long.valueOf(tmp.get("count").toString());
/*  928 */       if (count.longValue() > 0L) {
/*  929 */         throw new AppException("璇ュ崟浣嶅瓨鍦ㄥ湪鑱岃亴宸ユ垨閫€浼戣亴宸?);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getOrgBasePropertyInfo(String aab030) throws AppException {
/*  941 */     HBSession sess = HBUtil.getHBSession();
/*  942 */     Iterator<?> iterator = sess.createQuery(
/*  943 */         "select b.aab019,b.aab020,b.aab021,b.aab030,b.aab004,a.aae045,b.aab001 from Ae10 a,Ab01 b where a.aaz001=b.aaz001 and b.aab030='" + 
/*  944 */         aab030 + "'").iterate();
/*  945 */     OrganizationBasePropertyDTO organizationBasePropertyDTO = new OrganizationBasePropertyDTO();
/*  946 */     if (iterator.hasNext()) {
/*  947 */       Object[] tmp = (Object[])iterator.next();
/*  948 */       organizationBasePropertyDTO.setAab019((String)tmp[0]);
/*  949 */       organizationBasePropertyDTO.setAab020((String)tmp[1]);
/*  950 */       organizationBasePropertyDTO.setAab021((String)tmp[2]);
/*  951 */       organizationBasePropertyDTO.setAab030(aab030);
/*  952 */       organizationBasePropertyDTO.setAab004((String)tmp[4]);
/*  953 */       organizationBasePropertyDTO.setAae045((String)tmp[5]);
/*  954 */       organizationBasePropertyDTO.setAab001((String)tmp[6]);
/*      */     } else {
/*      */       
/*  957 */       throw new AppException("鍗曚綅淇℃伅涓嶅瓨鍦紒");
/*      */     } 
/*  959 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*      */ 
/*      */     
/*      */     try {
/*  963 */       BeanInfo fromBeanInfo = Introspector.getBeanInfo(organizationBasePropertyDTO.getClass(), Object.class);
/*  964 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/*  965 */       for (int i = 0; i < fromProperties.length; i++) {
/*  966 */         KeyAndValueDTO keyDto = new KeyAndValueDTO();
/*  967 */         CommonQueryBS query = new CommonQueryBS();
/*  968 */         query.setConnection(HBUtil.getHBSession().connection());
/*  969 */         query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='AB01' and s.column_name ='" + fromProperties[i].getName().toUpperCase() + "'");
/*      */         
/*  971 */         Vector<?> vector = query.query();
/*  972 */         String comments = null;
/*  973 */         Iterator<?> iterator2 = vector.iterator();
/*  974 */         if (iterator2.hasNext()) {
/*      */           
/*  976 */           HashMap tmp = (HashMap)iterator2.next();
/*  977 */           comments = (String)tmp.get("comments");
/*      */         } 
/*  979 */         query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='AE10' and s.column_name ='" + fromProperties[i].getName().toUpperCase() + "'");
/*  980 */         vector = query.query();
/*  981 */         iterator2 = vector.iterator();
/*  982 */         if (iterator2.hasNext()) {
/*      */           
/*  984 */           HashMap tmp = (HashMap)iterator2.next();
/*  985 */           comments = (String)tmp.get("comments");
/*      */         } 
/*      */         
/*  988 */         keyDto.setKey(comments);
/*  989 */         Object fromVaule = fromProperties[i].getReadMethod().invoke(organizationBasePropertyDTO, new Object[0]);
/*  990 */         String value = null;
/*  991 */         if (fromVaule != null) {
/*  992 */           value = fromVaule.toString();
/*  993 */           if (fromProperties[i].getName().equalsIgnoreCase("AAB019")) {
/*  994 */             value = CodeManager.getValueByCode("AAB019", fromProperties[i].getReadMethod().invoke(organizationBasePropertyDTO, new Object[0]).toString());
/*      */           }
/*  996 */           if (fromProperties[i].getName().equalsIgnoreCase("AAB020")) {
/*  997 */             value = CodeManager.getValueByCode("AAB020", fromProperties[i].getReadMethod().invoke(organizationBasePropertyDTO, new Object[0]).toString());
/*      */           }
/*  999 */           if (fromProperties[i].getName().equalsIgnoreCase("AAB021")) {
/* 1000 */             value = CodeManager.getValueByCode("AAB021", fromProperties[i].getReadMethod().invoke(organizationBasePropertyDTO, new Object[0]).toString());
/*      */           }
/*      */         } 
/*      */         
/* 1004 */         keyDto.setValue(value);
/* 1005 */         keyLst.add(keyDto);
/*      */       } 
/* 1007 */     } catch (Exception e) {
/* 1008 */       throw new AppException("鏌ヨ鍗曚綅淇℃伅鍑洪敊锛?);
/*      */     } 
/* 1010 */     return keyLst;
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
/*      */   public Boolean checkOrganizationIsLackOfCharge(Long aaz001) throws AppException {
/* 1022 */     HBSession sess = HBUtil.getHBSession();
/* 1023 */     Query query = sess.createQuery("from Ab10 a where a.aaz001=:aaz001 and a.aae078='0'");
/* 1024 */     query.setLong("aaz001", aaz001.longValue());
/* 1025 */     List<Ab10> ab10Lst = query.list();
/* 1026 */     if (ab10Lst.size() > 0) {
/* 1027 */       return Boolean.valueOf(true);
/*      */     }
/* 1029 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<InspectRegDTO> getInspectRegInfo(Long aaz001) throws AppException {
/* 1039 */     HBSession sess = HBUtil.getHBSession();
/* 1040 */     Query query = sess
/* 1041 */       .createQuery("select b.aaz306,b.aab341,b.aae001,b.aae011,b.aae036,b.aae013 from Ab58 a,Ab22 b where a.aaz306=b.aaz306 and a.aaz001=:aaz001 order by b.aae001 desc");
/*      */     
/* 1043 */     query.setLong("aaz001", aaz001.longValue());
/* 1044 */     Iterator<?> iterator = query.iterate();
/* 1045 */     List<InspectRegDTO> inspectRegList = new ArrayList<InspectRegDTO>();
/* 1046 */     while (iterator.hasNext()) {
/* 1047 */       Object[] obj = (Object[])iterator.next();
/* 1048 */       InspectRegDTO dto = new InspectRegDTO();
/* 1049 */       dto.setAaz306((Long)obj[0]);
/* 1050 */       dto.setAab341((String)obj[1]);
/* 1051 */       dto.setAae001((Long)obj[2]);
/* 1052 */       dto.setAae011((String)obj[3]);
/* 1053 */       dto.setAae036((Date)obj[4]);
/* 1054 */       dto.setAae013((String)obj[5]);
/* 1055 */       inspectRegList.add(dto);
/*      */     } 
/* 1057 */     return inspectRegList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OrgArchiveQueryDTO getCollectAmountAlterInfo(Long aaz001) throws AppException {
/* 1068 */     HBSession sess = HBUtil.getHBSession();
/* 1069 */     Query query = sess.createQuery("from Ab70 a where a.aaz001=:aaz001 order by a.eaz071 desc");
/* 1070 */     query.setLong("aaz001", aaz001.longValue());
/* 1071 */     List<Ab70> ab70Lst = query.list();
/* 1072 */     List<OrgArchiveQueryDTO.OrgCollectAmountAlterPara> amountLst = new ArrayList<OrgArchiveQueryDTO.OrgCollectAmountAlterPara>();
/* 1073 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/* 1074 */     for (int i = 0; i < ab70Lst.size(); i++) {
/* 1075 */       Ab70 ab70 = ab70Lst.get(i);
/* 1076 */       dto.getClass(); OrgArchiveQueryDTO.OrgCollectAmountAlterPara p = new OrgArchiveQueryDTO.OrgCollectAmountAlterPara(dto);
/* 1077 */       CopyIgnoreProperty.copy(ab70, p);
/* 1078 */       amountLst.add(p);
/*      */     } 
/* 1080 */     dto.setAmountLst(amountLst);
/* 1081 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OrgArchiveQueryDTO getCollectAmountAlterInfoByAaz308(Long aaz308) throws AppException {
/* 1092 */     HBSession sess = HBUtil.getHBSession();
/* 1093 */     Query query = sess.createQuery("from Ab71 a where a.aaz308=:aaz308 order by a.aae140 asc");
/* 1094 */     query.setLong("aaz308", aaz308.longValue());
/* 1095 */     List<Ab71> ab71Lst = query.list();
/* 1096 */     List<OrgArchiveQueryDTO.OrgCollectAmountAlterPara> amountLst = new ArrayList<OrgArchiveQueryDTO.OrgCollectAmountAlterPara>();
/* 1097 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/* 1098 */     for (int i = 0; i < ab71Lst.size(); i++) {
/* 1099 */       Ab71 ab71 = ab71Lst.get(i);
/* 1100 */       dto.getClass(); OrgArchiveQueryDTO.OrgCollectAmountAlterPara p = new OrgArchiveQueryDTO.OrgCollectAmountAlterPara(dto);
/* 1101 */       CopyIgnoreProperty.copy(ab71, p);
/* 1102 */       amountLst.add(p);
/*      */     } 
/* 1104 */     dto.setAmountLst(amountLst);
/* 1105 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SaveOrgInsDTO getBuildInjuryInfo(Long aaz001) throws AppException {
/* 1116 */     HBSession session = HBUtil.getHBSession();
/* 1117 */     Query query = session.createQuery("from Ab01 a where a.aaz001=:aaz001");
/* 1118 */     query.setLong("aaz001", aaz001.longValue());
/* 1119 */     List<Ab01> ab01Lst = query.list();
/* 1120 */     if (ab01Lst.size() <= 0) {
/* 1121 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*      */     }
/* 1123 */     Ab01 ab01 = ab01Lst.get(0);
/* 1124 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/*      */     
/* 1126 */     query = session.createQuery("from Ab02 a where a.aaz001=:aaz001");
/* 1127 */     query.setLong("aaz001", aaz001.longValue());
/* 1128 */     List<Ab02> ab02Lst = query.list();
/*      */     
/* 1130 */     if (!"97".equals(ab01.getAab019())) {
/* 1131 */       throw new AppException("璇ュ崟浣嶆湭鍙傚姞寤鸿宸ヤ激锛岃鏍稿锛?);
/*      */     }
/* 1133 */     if (ab02Lst.size() <= 0) {
/* 1134 */       throw new AppException("璇ュ崟浣嶆湭鍙傚姞寤鸿宸ヤ激锛岃鏍稿");
/*      */     }
/* 1136 */     Ab02 ab02 = ab02Lst.get(0);
/*      */     
/* 1138 */     query = session.createQuery("from Ab10 a where a.aaz001=:aaz001");
/* 1139 */     query.setLong("aaz001", aaz001.longValue());
/* 1140 */     List<Ab10> ab10Lst = query.list();
/* 1141 */     if (ab10Lst.size() > 0) {
/* 1142 */       throw new AppException("璇ュ崟浣嶅凡缁忓仛杩囧缓璁惧伐浼ゅ緟閬囨牳瀹?);
/*      */     }
/* 1144 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/* 1145 */     Ab05 ab05 = (Ab05)session.get(Ab05.class, aaz001);
/* 1146 */     if (ab05 != null) {
/* 1147 */       CopyIgnoreProperty.copy(ab05, dto);
/*      */     } else {
/* 1149 */       throw new AppException("鏈壘鍒板缓璁惧伐浼ら」鐩俊鎭紒");
/*      */     } 
/*      */     
/* 1152 */     if (ab01 != null) {
/* 1153 */       CopyIgnoreProperty.copy(ab01, dto);
/*      */     }
/* 1155 */     if (ab02 != null) {
/* 1156 */       CopyIgnoreProperty.copy(ab02, dto);
/*      */     }
/* 1158 */     if (ae10 != null) {
/* 1159 */       CopyIgnoreProperty.copy(ae10, dto);
/*      */     }
/*      */     
/* 1162 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public Double buildInjuryCalc(Long aaz289, Double aae019) throws AppException {
/* 1167 */     HBSession session = HBUtil.getHBSession();
/* 1168 */     Query query = session.createQuery("from Aa05 a where a.aaz289=:aaz289");
/* 1169 */     query.setLong("aaz289", aaz289.longValue());
/* 1170 */     List<Aa05> aa05Lst = query.list();
/* 1171 */     if (aa05Lst.size() <= 0) {
/* 1172 */       throw new AppException("鏈壘鍒拌浜哄憳缂磋垂璐圭巼锛?);
/*      */     }
/* 1174 */     Aa05 aa05 = aa05Lst.get(0);
/*      */     
/* 1176 */     Double total_aae019 = Double.valueOf(Arith.round(Arith.mul(aae019.doubleValue(), aa05.getAaa042().doubleValue()), 2));
/* 1177 */     return total_aae019;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Ab10> getNoAccount(Long aaz001) throws AppException {
/* 1182 */     HBSession session = HBUtil.getHBSession();
/* 1183 */     Query query = session.createQuery("from Ab10 a where a.aaz001=:aaz001 and a.aae078 = '0'");
/* 1184 */     query.setLong("aaz001", aaz001.longValue());
/* 1185 */     List<Ab10> queryList = query.list();
/* 1186 */     if (queryList.size() <= 0) {
/* 1187 */       throw new AppException("娌℃湁鏈埌璐︿俊鎭紒");
/*      */     }
/* 1189 */     return queryList;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgInfoPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
