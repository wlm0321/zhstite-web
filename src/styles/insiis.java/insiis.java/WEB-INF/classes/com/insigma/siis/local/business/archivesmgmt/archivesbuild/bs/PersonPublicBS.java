/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.comm.CommQueryBS;
/*      */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureEventDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelBasePropertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelPropertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*      */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.PhotoDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.XxCzrkxp;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearCal;
/*      */ import com.insigma.siis.local.business.common.entity.Aa01;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.common.entity.Aa50;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae02;
/*      */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad91;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*      */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*      */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.organizationmgmt.archivequery.StatsEmployeeInfoDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBean;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.beans.BeanInfo;
/*      */ import java.beans.Introspector;
/*      */ import java.beans.PropertyDescriptor;
/*      */ import java.sql.Blob;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PersonPublicBS
/*      */   extends BSSupport
/*      */ {
/*      */   public boolean checkIdCardRepeated(String aae135) throws AppException {
/*   85 */     HBSession sess = HBUtil.getHBSession();
/*   86 */     Query queryIdCardRepeated = sess.createQuery("from Ac01 a where a.aae135=:aae135");
/*   87 */     queryIdCardRepeated.setString("aae135", aae135);
/*   88 */     List<Ac01> list = queryIdCardRepeated.list();
/*   89 */     if (list.size() <= 0) {
/*   90 */       return false;
/*      */     }
/*      */ 
/*      */     
/*   94 */     return true;
/*      */   }
/*      */   
/*      */   public boolean judgePersonState(Long aac001) throws AppException {
/*   98 */     HBSession sess = HBUtil.getHBSession();
/*   99 */     String sql = "select a.eac070,a.aab008,c.aac031 from ac02 a,ac20 c where a.aaz001=c.aaz001 and e.aaz001=c.aaz001 and c.aac001=" + 
/*  100 */       aac001 + " order by a.aae140 asc";
/*  101 */     CommonQueryBS query = new CommonQueryBS();
/*  102 */     query.setConnection(sess.connection());
/*  103 */     query.setQuerySQL(sql);
/*  104 */     Vector<?> vector = query.query();
/*  105 */     Iterator<?> iterator = vector.iterator();
/*  106 */     String eac070 = null;
/*  107 */     String aab008 = null;
/*  108 */     String aac031 = null;
/*  109 */     while (iterator.hasNext()) {
/*  110 */       HashMap tmp = (HashMap)iterator.next();
/*  111 */       eac070 = tmp.get(Integer.valueOf(0)).toString();
/*  112 */       aab008 = tmp.get(Integer.valueOf(1)).toString();
/*  113 */       aac031 = tmp.get(Integer.valueOf(2)).toString();
/*      */     } 
/*  115 */     if ("1".equalsIgnoreCase(aac031) && "0".equalsIgnoreCase(eac070))
/*  116 */       throw new AppException("姝や汉澶勪簬鍦ㄨ亴銆佹甯哥即璐圭姸鎬?); 
/*  117 */     if ("2".equalsIgnoreCase(aac031) && "0".equalsIgnoreCase(eac070))
/*  118 */       throw new AppException("姝や汉澶勪簬鍦ㄨ亴銆佹殏鍋滅即璐圭姸鎬?); 
/*  119 */     if ("3".equalsIgnoreCase(aac031) && "0".equalsIgnoreCase(eac070))
/*  120 */       throw new AppException("姝や汉澶勪簬涓柇鐘舵€?); 
/*  121 */     if ("1".equalsIgnoreCase(eac070) || "2".equalsIgnoreCase(eac070) || "4".equalsIgnoreCase(eac070))
/*  122 */       throw new AppException("姝や汉澶勪簬寰呴€€浼戙€侀€€浼戞垨鍦ㄨ亴鐘舵€?); 
/*  123 */     return true;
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
/*      */   public PersonPublicDTO findPersonInfo(Long aac001) throws AppException {
/*  135 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aac001=:aac001");
/*  136 */     query.setLong("aac001", aac001.longValue());
/*  137 */     List<Ac01> ac01Lst = query.list();
/*  138 */     PersonPublicDTO dto = new PersonPublicDTO();
/*  139 */     if (ac01Lst.isEmpty()) {
/*  140 */       return null;
/*      */     }
/*      */     
/*  143 */     BeanUtil.propertyCopy(ac01Lst.get(0), dto);
/*  144 */     return dto;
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
/*      */   public Blob findPersonPhotoInfo(Long aac001, int index) throws AppException {
/*  157 */     HBSession sess = HBUtil.getHBSession();
/*  158 */     PersonPublicDTO dto = findPersonInfo(aac001);
/*  159 */     Query query = sess.createQuery("from XxCzrkxp a where a.czrkgmsfhm=:aae135 and a.czrk2dxpbj='1' order by a.czrkxpid desc");
/*  160 */     query.setString("aae135", dto.getAae135());
/*  161 */     List<XxCzrkxp> xpList = query.list();
/*  162 */     if (xpList.size() > 0) {
/*  163 */       XxCzrkxp xp = xpList.get(0);
/*  164 */       return xp.getCzrkxp();
/*      */     } 
/*  166 */     query = sess.createQuery("from XxCzrkxp a where a.czrkgmsfhm=:aae135  order by a.czrkxpid desc");
/*  167 */     query.setString("aae135", dto.getAae135());
/*  168 */     xpList = query.list();
/*  169 */     if (xpList.size() > 0) {
/*  170 */       XxCzrkxp xp = xpList.get(0);
/*  171 */       return xp.getCzrkxp();
/*      */     } 
/*      */     
/*  174 */     return null;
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
/*      */   public PersonPublicDTO findPersonInfoByIdCard(String aae135) throws AppException {
/*  186 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aae135=:aae135");
/*  187 */     query.setString("aae135", aae135.trim());
/*  188 */     List<Ac01> ac01Lst = query.list();
/*  189 */     PersonPublicDTO dto = new PersonPublicDTO();
/*  190 */     if (ac01Lst.isEmpty()) {
/*  191 */       return null;
/*      */     }
/*      */     
/*  194 */     BeanUtil.propertyCopy(ac01Lst.get(0), dto);
/*  195 */     return dto;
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
/*      */   public boolean checkPersonInseur(Long aac001) throws AppException {
/*  209 */     String sql = "select a.* from Ac60 a where a.eae003 in ('10','11') and a.aac001=" + aac001;
/*  210 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  211 */     if (hpLst.size() > 0) {
/*  212 */       return true;
/*      */     }
/*  214 */     return false;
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
/*      */   public boolean checkPersonInseurtwo(Long aac001) throws AppException {
/*  230 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aae140 in ('10','11','20') and a.aac008='1'  and a.aac001=:aac001");
/*  231 */     query.setLong("aac001", aac001.longValue());
/*  232 */     List<Ac02> ac02Lst = query.list();
/*  233 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  234 */       return true;
/*      */     }
/*  236 */     return false;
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
/*      */   public List<Ac01> findcheckPersonInfoByIdCard(String aae135) throws AppException {
/*  249 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aae135=:aae135");
/*  250 */     query.setString("aae135", aae135.trim());
/*  251 */     List<Ac01> ac01Lst = query.list();
/*  252 */     if (ac01Lst == null || ac01Lst.isEmpty()) {
/*  253 */       return null;
/*      */     }
/*      */     
/*  256 */     return ac01Lst;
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
/*      */   public Long findPersonBasicInfoByCheckIsInsureOrNot(String aae135, String aac003) throws AppException {
/*  269 */     String sql = "select nvl(a.aac001,0) aac001 from Ac02 a,Ac20 b where a.aaz159=b.aaz159 and a.aac008='1' and b.aac031 in ('1','4') and a.aae140 in ('10','11','20') and a.aac001 in (select c.aac001 from Ac01 c where c.aae135='" + 
/*  270 */       aae135 + "' and c.aac003='" + aac003 + "')";
/*  271 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  272 */     Long aac001 = null;
/*  273 */     if (hpLst.size() > 0) {
/*  274 */       HashMap hp = hpLst.get(0);
/*  275 */       aac001 = Long.valueOf(hp.get("aac001").toString());
/*      */     } 
/*  277 */     return aac001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAge(Long aac001) throws AppException {
/*  288 */     PersonPublicDTO dto = findPersonInfo(aac001);
/*  289 */     Long birthday = dto.getAac006();
/*  290 */     Long sysdate = DateUtil.sysDateToNum();
/*  291 */     Long age = Long.valueOf(sysdate.longValue() - birthday.longValue());
/*  292 */     return age;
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
/*      */   public Long getAac001(String eac001) throws AppException {
/*  304 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.eac001=:eac001");
/*  305 */     query.setString("eac001", eac001);
/*  306 */     List<Ac01> ac01Lst = query.list();
/*  307 */     if (ac01Lst.size() > 0) {
/*  308 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*      */     }
/*  310 */     throw new AppException("鑾峰彇浜哄憳ID澶辫触");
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
/*      */   public Long getAac001ByIdCard(String aae135) throws AppException {
/*  323 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aae135=:aae135");
/*  324 */     query.setString("aae135", aae135.trim());
/*  325 */     List<Ac01> ac01Lst = query.list();
/*  326 */     if (ac01Lst.size() > 0) {
/*  327 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*      */     }
/*  329 */     throw new AppException("鑾峰彇浜哄憳ID澶辫触");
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
/*      */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/*  342 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.eac001=:eac001");
/*  343 */     query.setString("eac001", eac001);
/*  344 */     List<Ac01> ac01Lst = query.list();
/*  345 */     if (ac01Lst.size() <= 0) {
/*  346 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*      */     }
/*  348 */     Ac01 ac01 = ac01Lst.get(0);
/*  349 */     PersonInfoDTO dto = new PersonInfoDTO();
/*  350 */     CopyIgnoreProperty.copy(ac01, dto);
/*  351 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PersonInfoDTO> getPersonInfo(Long aac001) throws AppException {
/*  361 */     Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aac001=:aac001");
/*  362 */     query.setLong("aac001", aac001.longValue());
/*  363 */     List<Ac01> ac01Lst = query.list();
/*  364 */     Ac01 ac01 = ac01Lst.get(0);
/*  365 */     PersonInfoDTO dto = new PersonInfoDTO();
/*  366 */     if (ac01Lst.size() <= 0) {
/*  367 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*      */     }
/*  369 */     CopyIgnoreProperty.copy(ac01, dto);
/*  370 */     List<PersonInfoDTO> list = new ArrayList<PersonInfoDTO>();
/*  371 */     list.add(dto);
/*  372 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PersonnelPropertyDTO getPersonnelProperty(Long aac001) throws AppException {
/*  383 */     HBSession sess = HBUtil.getHBSession();
/*  384 */     Query query = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/*  385 */     query.setLong("aac001", aac001.longValue());
/*  386 */     List<Ac10> ac10Lst = query.list();
/*  387 */     PersonnelPropertyDTO dto = new PersonnelPropertyDTO();
/*  388 */     for (int i = 0; i < ac10Lst.size(); i++) {
/*  389 */       CopyEventBean.eventCopyToBasicFinally(dto, ((Ac10)ac10Lst.get(i)).getAac155(), ((Ac10)ac10Lst.get(i)).getAac156());
/*      */     }
/*  391 */     Query query_ac34 = sess.createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  392 */     query_ac34.setLong("aac001", aac001.longValue());
/*  393 */     Ac34 ac34 = (Ac34)query_ac34.uniqueResult();
/*  394 */     if (ac34 != null) {
/*  395 */       dto.setAaa154(ac34.getAaa154());
/*  396 */       dto.setAaa054(ac34.getAac054());
/*      */     } 
/*  398 */     return dto;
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
/*      */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/*  415 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008=:aac008");
/*  416 */     query.setLong("aac001", aac001.longValue());
/*  417 */     query.setString("aae140", aae140);
/*  418 */     query.setString("aac008", "1");
/*  419 */     List<Ac02> ac02Lst = query.list();
/*  420 */     Long aaz159 = null;
/*  421 */     if (ac02Lst.size() > 0) {
/*  422 */       String eac070 = ((Ac02)ac02Lst.get(0)).getEac070();
/*  423 */       if (eac070.equalsIgnoreCase("1") || eac070.equalsIgnoreCase("2") || eac070.equalsIgnoreCase("5") || eac070.equalsIgnoreCase("6")) {
/*  424 */         throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", aae140)) + "宸茬粡鏄? + CodeManager.getValueByCode("EAC070", eac070) + "锛岃纭畾鏄惁瑕佸弬淇濊闄╃锛侊紒");
/*      */       }
/*  426 */       aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*      */     } else {
/*      */       
/*  429 */       aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*      */     } 
/*  431 */     return aaz159;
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
/*      */   public Long getAaz157(Long aac001, String aae140) throws AppException {
/*  444 */     return Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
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
/*      */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/*  461 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  464 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  465 */     Long aaz159 = accoutBs.getPersonMedicalInsureId(aac001);
/*  466 */     InsureEventDTO dto = new InsureEventDTO();
/*  467 */     if (aaz159 != null) {
/*  468 */       Query query = sess.createQuery("from Ac05 a where a.aaz159 = :aaz159 and a.aaz308 = (select max(b.aaz308) from Ac05 b where b.aaz159 = :aaz159) ");
/*  469 */       query.setLong("aaz159", aaz159.longValue());
/*  470 */       Ac05 ac05 = (Ac05)query.uniqueResult();
/*  471 */       if (ac05 != null) {
/*  472 */         CopyIgnoreProperty.copy(ac05, dto);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */       else {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  494 */         Ac20 ac201 = new Ac20();
/*  495 */         Query query2 = sess.createQuery("from Ac20 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 and b.aac031='3') ");
/*  496 */         query2.setLong("aaz159", aaz159.longValue());
/*  497 */         List<Ac20> ac20Lst = query2.list();
/*  498 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  499 */           Ac20 ac20 = ac20Lst.get(0);
/*  500 */           CopyIgnoreProperty.copy(ac20, ac201);
/*      */         } else {
/*  502 */           Query query3 = sess.createQuery("from Ac25 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac25 b where b.aaz159 = :aaz159 and b.aac031='3') ");
/*  503 */           query3.setLong("aaz159", aaz159.longValue());
/*  504 */           List<Ac25> ac25Lst = query3.list();
/*  505 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/*  506 */             Ac25 ac25 = ac25Lst.get(0);
/*  507 */             CopyIgnoreProperty.copy(ac25, ac201);
/*      */           } else {
/*  509 */             ac201 = null;
/*      */           } 
/*      */         } 
/*      */         
/*  513 */         dto.setAaz001(ac201.getAaz001());
/*  514 */         dto.setAaz159(ac201.getAaz159());
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  519 */       Query queryAc02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.eac070 not in ('0','1') and a.aae140 in ('10','11')").setLong("aac001", aac001.longValue());
/*  520 */       List<Ac02> ac02list = queryAc02.list();
/*  521 */       Ac02 ac02 = new Ac02();
/*  522 */       if (ac02list.size() > 0) {
/*  523 */         ac02 = ac02list.get(0);
/*  524 */         if (ac02.getEac070().equals("2")) {
/*  525 */           Query queryAc60 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11')").setLong("aac001", aac001.longValue());
/*  526 */           List<Ac60> ac60list = queryAc60.list();
/*  527 */           if (ac60list.size() == 1) {
/*  528 */             Ac60 ac60 = ac60list.get(0);
/*  529 */             Long aaz001 = ac60.getAaz001();
/*      */             
/*  531 */             if (ac60.getId().getEae003().equals("11")) {
/*  532 */               if (!BenefitPublicBS.isUserAreaSYYL(aaz001)) {
/*  533 */                 throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */               }
/*      */             }
/*  536 */             else if (!BenefitPublicBS.isUserArea(aaz001)) {
/*  537 */               throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */             }
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  549 */       throw new AppException("璇ヤ汉鍛樻病鏈夋彁鐜扮殑鍖讳繚闄╃鎴栬€呯敱浜庡鍏ユ暟鎹棶棰樿鍖荤枟闄╃娌℃湁缁堟骞存湀锛岃鏍￠獙!");
/*      */     } 
/*  551 */     return dto;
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
/*      */   public InsureEventDTO getInsureEventInfoFromAc052(Long aac001) throws AppException {
/*  569 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  572 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  573 */     Long aaz159 = accoutBs.getPersonMedicalInsureId2(aac001);
/*  574 */     InsureEventDTO dto = new InsureEventDTO();
/*  575 */     if (aaz159 != null) {
/*  576 */       Query query = sess.createQuery("from Ac05 a where a.aaz159 = :aaz159 and a.aaz308 = (select max(b.aaz308) from Ac05 b where b.aaz159 = :aaz159) ");
/*  577 */       query.setLong("aaz159", aaz159.longValue());
/*  578 */       Ac05 ac05 = (Ac05)query.uniqueResult();
/*  579 */       if (ac05 != null) {
/*  580 */         CopyIgnoreProperty.copy(ac05, dto);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */       else {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  602 */         Ac20 ac201 = new Ac20();
/*  603 */         Query query2 = sess.createQuery("from Ac20 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 and b.aac031='3') ");
/*  604 */         query2.setLong("aaz159", aaz159.longValue());
/*  605 */         List<Ac20> ac20Lst = query2.list();
/*  606 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  607 */           Ac20 ac20 = ac20Lst.get(0);
/*  608 */           CopyIgnoreProperty.copy(ac20, ac201);
/*      */         } else {
/*  610 */           Query query3 = sess.createQuery("from Ac25 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac25 b where b.aaz159 = :aaz159 and b.aac031='3') ");
/*  611 */           query3.setLong("aaz159", aaz159.longValue());
/*  612 */           List<Ac25> ac25Lst = query3.list();
/*  613 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/*  614 */             Ac25 ac25 = ac25Lst.get(0);
/*  615 */             CopyIgnoreProperty.copy(ac25, ac201);
/*      */           } else {
/*  617 */             ac201 = null;
/*      */           } 
/*      */         } 
/*      */         
/*  621 */         dto.setAaz001(ac201.getAaz001());
/*  622 */         dto.setAaz159(ac201.getAaz159());
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  627 */       Query queryAc02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.eac070 not in ('0','1') and a.aae140 in ('10','11')").setLong("aac001", aac001.longValue());
/*  628 */       List<Ac02> ac02list = queryAc02.list();
/*  629 */       Ac02 ac02 = new Ac02();
/*  630 */       if (ac02list.size() > 0) {
/*  631 */         ac02 = ac02list.get(0);
/*  632 */         if (ac02.getEac070().equals("2")) {
/*  633 */           Query queryAc60 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11')").setLong("aac001", aac001.longValue());
/*  634 */           List<Ac60> ac60list = queryAc60.list();
/*  635 */           if (ac60list.size() == 1) {
/*  636 */             Ac60 ac60 = ac60list.get(0);
/*  637 */             Long aaz001 = ac60.getAaz001();
/*      */             
/*  639 */             if (ac60.getId().getEae003().equals("11")) {
/*  640 */               if (!BenefitPublicBS.isUserAreaSYYL(aaz001)) {
/*  641 */                 throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */               }
/*      */             }
/*  644 */             else if (!BenefitPublicBS.isUserArea(aaz001)) {
/*  645 */               throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */             }
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  657 */       throw new AppException("璇ヤ汉鍛樻病鏈夋彁鐜扮殑鍖讳繚闄╃鎴栬€呯敱浜庡鍏ユ暟鎹棶棰樿鍖荤枟闄╃娌℃湁缁堟骞存湀锛岃鏍￠獙!");
/*      */     } 
/*  659 */     return dto;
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
/*      */   public InsureEventDTO getInsureEventInfoFromAc05_2(Long aac001) throws AppException {
/*  674 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  677 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*      */     
/*  679 */     Long aaz159 = null;
/*  680 */     CommonQueryBS query11 = new CommonQueryBS();
/*  681 */     query11.setConnection(sess.connection());
/*  682 */     query11.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='20' ");
/*  683 */     Vector<?> vector = query11.query();
/*  684 */     Iterator<?> iterator = vector.iterator();
/*  685 */     List<Ac02> hpLst = new ArrayList<Ac02>();
/*  686 */     while (iterator.hasNext()) {
/*      */       
/*  688 */       HashMap tmp = (HashMap)iterator.next();
/*  689 */       Ac02 ac02 = new Ac02();
/*  690 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/*  691 */       hpLst.add(ac02);
/*      */     } 
/*  693 */     if (hpLst.size() > 0 && !hpLst.isEmpty()) {
/*  694 */       aaz159 = ((Ac02)hpLst.get(0)).getAaz159();
/*      */     }
/*      */ 
/*      */     
/*  698 */     InsureEventDTO dto = new InsureEventDTO();
/*  699 */     if (aaz159 != null) {
/*  700 */       Query query = sess.createQuery("from Ac05 a where a.aaz159 = :aaz159 and a.aaz308 = (select max(b.aaz308) from Ac05 b where b.aaz159 = :aaz159) ");
/*  701 */       query.setLong("aaz159", aaz159.longValue());
/*  702 */       Ac05 ac05 = (Ac05)query.uniqueResult();
/*  703 */       if (ac05 != null) {
/*  704 */         CopyIgnoreProperty.copy(ac05, dto);
/*      */       } else {
/*  706 */         Ac20 ac201 = new Ac20();
/*  707 */         Query query2 = sess.createQuery("from Ac20 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac20 b where b.aaz159 = :aaz159 ) ");
/*  708 */         query2.setLong("aaz159", aaz159.longValue());
/*  709 */         List<Ac20> ac20Lst = query2.list();
/*  710 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  711 */           Ac20 ac20 = ac20Lst.get(0);
/*  712 */           CopyIgnoreProperty.copy(ac20, ac201);
/*      */         } else {
/*  714 */           Query query3 = sess.createQuery("from Ac25 a where a.aaz159 = :aaz159 and a.aaz157 = (select max(b.aaz157) from Ac25 b where b.aaz159 = :aaz159 ) ");
/*  715 */           query3.setLong("aaz159", aaz159.longValue());
/*  716 */           List<Ac25> ac25Lst = query3.list();
/*  717 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/*  718 */             Ac25 ac25 = ac25Lst.get(0);
/*  719 */             CopyIgnoreProperty.copy(ac25, ac201);
/*      */           } else {
/*  721 */             ac201 = null;
/*      */           } 
/*      */         } 
/*  724 */         dto.setAaz001(ac201.getAaz001());
/*  725 */         dto.setAaz159(ac201.getAaz159());
/*      */       } 
/*      */       
/*  728 */       Query queryAc02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.eac070 not in ('0','1') and a.aae140 in ('10','11')").setLong("aac001", aac001.longValue());
/*  729 */       List<Ac02> ac02list = queryAc02.list();
/*  730 */       Ac02 ac02 = new Ac02();
/*  731 */       if (ac02list.size() > 0) {
/*  732 */         ac02 = ac02list.get(0);
/*  733 */         if (ac02.getEac070().equals("2")) {
/*  734 */           Query queryAc60 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11')").setLong("aac001", aac001.longValue());
/*  735 */           List<Ac60> ac60list = queryAc60.list();
/*  736 */           if (ac60list.size() == 1) {
/*  737 */             Ac60 ac60 = ac60list.get(0);
/*  738 */             Long aaz001 = ac60.getAaz001();
/*      */             
/*  740 */             if (ac60.getId().getEae003().equals("11")) {
/*  741 */               if (!BenefitPublicBS.isUserAreaSYYL(aaz001)) {
/*  742 */                 throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */               }
/*      */             }
/*  745 */             else if (!BenefitPublicBS.isUserArea(aaz001)) {
/*  746 */               throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  754 */     return dto;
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
/*      */   public ArchiveQueryDTO getMedicalAccumulativeInfo(Long aac001, Long year, String medicalAccountState) throws AppException {
/*  768 */     HBSession sess = HBUtil.getHBSession();
/*  769 */     YearCal bs = new YearCal();
/*  770 */     SysCal sysCal = new SysCal();
/*  771 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*  772 */     String hql = "from Kc40 k where k.aac001=:aac001 and k.aae001=:aae001";
/*  773 */     if (medicalAccountState.equalsIgnoreCase("city")) {
/*  774 */       hql = String.valueOf(hql) + " and k.aaz159 in (select a.aaz159 from Ac02 a where a.aac001=:aac001 and a.aae140 in ('20','22','23'))";
/*      */     } else {
/*  776 */       hql = String.valueOf(hql) + " and k.aaz159 in (select a.aaz159 from Ac02 a where a.aac001=:aac001 and a.aae140 in ('25','26'))";
/*      */     } 
/*  778 */     if (year == null || year.toString().equalsIgnoreCase("") || year.toString().equalsIgnoreCase("0")) {
/*  779 */       year = bs.getYear("20", sysCal.getOpym());
/*  780 */       Query query_kc40 = sess.createQuery(hql);
/*  781 */       query_kc40.setLong("aac001", aac001.longValue());
/*  782 */       query_kc40.setLong("aae001", year.longValue());
/*  783 */       archiveQueryDTO.setKc40Lst(query_kc40.list());
/*      */     } else {
/*  785 */       Query query_kc40 = sess.createQuery(hql);
/*  786 */       query_kc40.setLong("aac001", aac001.longValue());
/*  787 */       query_kc40.setLong("aae001", year.longValue());
/*  788 */       archiveQueryDTO.setKc40Lst(query_kc40.list());
/*      */     } 
/*  790 */     return archiveQueryDTO;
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
/*      */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001, String flag) throws AppException {
/*  813 */     HBSession sess = HBUtil.getHBSession();
/*  814 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*      */     
/*  816 */     if (flag.equalsIgnoreCase("change")) {
/*  817 */       List<ArchiveQueryDTO.ArchiveQueryInsurePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsurePara>();
/*  818 */       CommonQueryBS query_person = new CommonQueryBS();
/*  819 */       query_person.setConnection(sess.connection());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  833 */       query_person.setQuerySQL("select /*+rule*/s.opseno,s.aae002,a.aae284,s.aac001,(select t.operatorname from sysuser t where lower(username)=lower(s.aae011)) aae011,(select t.operatorname from sysuser t where lower(username)=lower(a.aae014)) aae014,to_char(a.aae217,'yyyy-mm-dd hh24:mi:ss') as aae217,to_char(a.aae218,'yyyy-mm-dd hh24:mi:ss') as aae218,a.aaz002,a.aaa121,f.title,s.functionid, to_char(s.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036 from operationaudit o,sbds_userlog s,Ae02 a,sysfunction f where o.opseno(+)=s.opseno and s.aac001='" + 
/*      */ 
/*      */ 
/*      */           
/*  837 */           aac001 + "' and o.seno=a.aaz002(+) and s.functionid=f.functionid(+) and s.eae024='0' order by s.opseno desc");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  845 */       Vector<?> vector_person = query_person.query();
/*  846 */       Iterator<?> iterator_person = vector_person.iterator();
/*  847 */       ArchiveQueryDTO dto = new ArchiveQueryDTO();
/*  848 */       while (iterator_person.hasNext()) {
/*      */         
/*  850 */         HashMap tmp = (HashMap)iterator_person.next();
/*  851 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsurePara p = new ArchiveQueryDTO.ArchiveQueryInsurePara(dto);
/*  852 */         CopyIgnoreProperty.copyHashMap(tmp, p);
/*  853 */         p.setAae217(DateUtil.parseDateTime((String)tmp.get("aae217")));
/*  854 */         p.setAae218(DateUtil.parseDateTime((String)tmp.get("aae218")));
/*  855 */         p.setAae036(DateUtil.parseDateTime((String)tmp.get("aae036")));
/*  856 */         if (p.getAaz002() != null) {
/*  857 */           Query query_ae02_A20005 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121=:aaa121");
/*  858 */           query_ae02_A20005.setLong("aaz002", p.getAaz002().longValue());
/*  859 */           query_ae02_A20005.setString("aaa121", "A20005");
/*  860 */           if (query_ae02_A20005.list().size() > 0) {
/*  861 */             Ae02 ae02 = query_ae02_A20005.list().get(0);
/*  862 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(true), Boolean.valueOf(false), Boolean.valueOf(false));
/*  863 */             if (queryDto.getAc24Lst().size() > 0) {
/*  864 */               p.setChangeFlag(true);
/*      */             }
/*      */           } 
/*  867 */           Query query_ae02_A20010 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and (a.aaa121=:aaa121 or a.aaa121=:aaa121_2)");
/*  868 */           query_ae02_A20010.setLong("aaz002", p.getAaz002().longValue());
/*  869 */           query_ae02_A20010.setString("aaa121", "A20010");
/*  870 */           query_ae02_A20010.setString("aaa121_2", "A40002");
/*  871 */           if (query_ae02_A20010.list().size() > 0) {
/*  872 */             Ae02 ae02 = query_ae02_A20010.list().get(0);
/*  873 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(false), Boolean.valueOf(true), Boolean.valueOf(false));
/*  874 */             if (queryDto.getAc31Lst().size() > 0) {
/*  875 */               p.setArchiveFlag(true);
/*      */             }
/*      */           } 
/*      */           
/*  879 */           Query query_ae02_A20055 = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121=:aaa121");
/*  880 */           query_ae02_A20055.setLong("aaz002", p.getAaz002().longValue());
/*  881 */           query_ae02_A20055.setString("aaa121", "A20055");
/*  882 */           if (query_ae02_A20055.list().size() > 0) {
/*  883 */             Ae02 ae02 = query_ae02_A20055.list().get(0);
/*  884 */             ArchiveQueryDTO queryDto = getPersonChangeInfo(ae02.getAaz002(), Boolean.valueOf(false), Boolean.valueOf(false), Boolean.valueOf(true));
/*  885 */             if (queryDto.getAc31Lst().size() > 0) {
/*  886 */               p.setPropertyFlag(true);
/*      */             }
/*      */           } 
/*      */         } else {
/*  890 */           p.setAaa121(p.getTitle());
/*  891 */           p.setAae014(p.getAae011());
/*  892 */           p.setAae217(p.getAae036());
/*  893 */           p.setAae218(p.getAae036());
/*  894 */           p.setAaa121(p.getAaa121());
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  908 */         queryLst.add(p);
/*      */       } 
/*  910 */       archiveQueryDTO.setPersonInsureChangeLst(queryLst);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  967 */     if (flag.equalsIgnoreCase("black")) {
/*  968 */       Query query_kc53 = sess.createQuery("from Kc53 k where k.aac001=:aac001 order by k.aaz308 desc");
/*  969 */       query_kc53.setLong("aac001", aac001.longValue());
/*  970 */       List<Kc53> kc53Lst = query_kc53.list();
/*  971 */       archiveQueryDTO.setKc53Lst(kc53Lst);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  979 */     return archiveQueryDTO;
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
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001, String aac008) throws AppException {
/*  991 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008=:aac008 order by a.aae140 asc");
/*  992 */     query.setLong("aac001", aac001.longValue());
/*  993 */     query.setString("aac008", aac008);
/*  994 */     List<Ac02> ac02Lst = query.list();
/*  995 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  996 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  997 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  998 */       dto.setKey(((Ac02)ac02Lst.get(i)).getAae140());
/*  999 */       dto.setValue(CodeManager.getValueByCode("AAE140", ((Ac02)ac02Lst.get(i)).getAae140()));
/* 1000 */       keyLst.add(dto);
/*      */     } 
/* 1002 */     return keyLst;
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
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/* 1015 */     Query query = HBUtil.getHBSession().createQuery("select distinct a.aae140 from Ac02 a where a.aac001=:aac001 order by a.aae140 asc");
/* 1016 */     query.setLong("aac001", aac001.longValue());
/* 1017 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/* 1018 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 1019 */     Iterator<?> iterator = query.iterate();
/* 1020 */     while (iterator.hasNext()) {
/* 1021 */       Object obj = iterator.next();
/* 1022 */       Ac02 ac02 = new Ac02();
/* 1023 */       ac02.setAae140((String)obj);
/* 1024 */       ac02Lst.add(ac02);
/*      */     } 
/* 1026 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 1027 */       Ac02 ac02 = ac02Lst.get(i);
/* 1028 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 1029 */       dto.setKey(ac02.getAae140());
/* 1030 */       dto.setValue(CodeManager.getValueByCode("AAE140", ac02.getAae140()));
/* 1031 */       keyLst.add(dto);
/*      */     } 
/* 1033 */     return keyLst;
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
/*      */   public List<KeyAndValueDTO> getMedicalInsureKeyAndValue(Long aac001, String medicalAccountState) throws AppException {
/* 1045 */     Query query = HBUtil.getHBSession().createQuery("select distinct a.aae140 from Ac02 a where a.aac001=:aac001 order by a.aae140 asc");
/* 1046 */     query.setLong("aac001", aac001.longValue());
/* 1047 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/* 1048 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 1049 */     Iterator<?> iterator = query.iterate();
/* 1050 */     while (iterator.hasNext()) {
/* 1051 */       Object obj = iterator.next();
/* 1052 */       Ac02 ac02 = new Ac02();
/* 1053 */       String aae140 = (String)obj;
/* 1054 */       if (medicalAccountState.equalsIgnoreCase("city") && (
/* 1055 */         aae140.equalsIgnoreCase("20") || aae140.equalsIgnoreCase("22") || aae140.equalsIgnoreCase("23"))) {
/* 1056 */         ac02.setAae140(aae140);
/* 1057 */         ac02Lst.add(ac02);
/*      */       } 
/*      */       
/* 1060 */       if (medicalAccountState.equalsIgnoreCase("country") && (
/* 1061 */         aae140.equalsIgnoreCase("25") || aae140.equalsIgnoreCase("26"))) {
/* 1062 */         ac02.setAae140(aae140);
/* 1063 */         ac02Lst.add(ac02);
/*      */       } 
/*      */     } 
/*      */     
/* 1067 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 1068 */       Ac02 ac02 = ac02Lst.get(i);
/* 1069 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 1070 */       dto.setKey(ac02.getAae140());
/* 1071 */       dto.setValue(CodeManager.getValueByCode("AAE140", ac02.getAae140()));
/* 1072 */       keyLst.add(dto);
/*      */     } 
/* 1074 */     return keyLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValueOther(Long aaz159) throws AppException {
/* 1085 */     HBSession sess = HBUtil.getHBSession();
/* 1086 */     Query query = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 1087 */     query.setLong("aaz159", aaz159.longValue());
/* 1088 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/* 1089 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*      */     
/* 1091 */     if (ac02.getAae140().equalsIgnoreCase("20") || ac02.getAae140().equalsIgnoreCase("25") || ac02.getAae140().equalsIgnoreCase("26")) {
/* 1092 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 1093 */       dto.setKey(ac02.getAae140());
/* 1094 */       dto.setValue(CodeManager.getValueByCode("AAE140", ac02.getAae140()));
/* 1095 */       keyLst.add(dto);
/*      */     } 
/* 1097 */     return keyLst;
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
/*      */   public ArchiveQueryDTO getPersonChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag, Boolean propertyFlag) throws AppException {
/* 1126 */     HBSession sess = HBUtil.getHBSession();
/* 1127 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1128 */     if (changeFlag.booleanValue()) {
/* 1129 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 1130 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 1131 */       query_aa50.setString("aaz309", "AC05");
/* 1132 */       List<Aa50> aa50Lst = query_aa50.list();
/* 1133 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*      */       
/* 1135 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 1136 */         Aa50 aa50 = aa50Lst.get(i);
/* 1137 */         Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308 and a.aae160=:aae160");
/* 1138 */         query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 1139 */         query_ac05.setString("aae160", "332");
/* 1140 */         List<Ac05> ac05Lst = query_ac05.list();
/* 1141 */         if (ac05Lst.size() > 0) {
/* 1142 */           Ac05 ac05 = ac05Lst.get(0);
/* 1143 */           Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 1144 */           query_ac24.setLong("aaz308", ac05.getAaz308().longValue());
/* 1145 */           List<Ac24> ac24Lst = query_ac24.list();
/* 1146 */           for (int j = 0; j < ac24Lst.size(); j++) {
/* 1147 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 1148 */             Ac24 ac24 = ac24Lst.get(j);
/* 1149 */             p.setAae123(ac24.getAae123());
/* 1150 */             p.setAae124(ac24.getAae124());
/* 1151 */             if (ac24.getAae122().equalsIgnoreCase("AAC013")) {
/* 1152 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac24.getAae123()));
/* 1153 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac24.getAae124()));
/*      */             } 
/* 1155 */             if (ac24.getAae122().equalsIgnoreCase("AAZ289")) {
/* 1156 */               p.setAae123(CodeManager.getValueByCode("AAZ289", ac24.getAae123()));
/* 1157 */               p.setAae124(CodeManager.getValueByCode("AAZ289", ac24.getAae124()));
/*      */             } 
/* 1159 */             if (ac24.getAae122().equalsIgnoreCase("AAB033")) {
/* 1160 */               p.setAae123(CodeManager.getValueByCode("AAB033", ac24.getAae123()));
/* 1161 */               p.setAae124(CodeManager.getValueByCode("AAB033", ac24.getAae124()));
/*      */             } 
/* 1163 */             if (ac24.getAae122().equalsIgnoreCase("EAC066")) {
/* 1164 */               p.setAae123(CodeManager.getValueByCode("EAC066", ac24.getAae123()));
/* 1165 */               p.setAae124(CodeManager.getValueByCode("EAC066", ac24.getAae124()));
/*      */             } 
/* 1167 */             p.setAae121(ac24.getAae121());
/* 1168 */             pLst.add(p);
/*      */           } 
/*      */         } 
/*      */       } 
/* 1172 */       dto.setAc24Lst(pLst);
/*      */     } 
/* 1174 */     if (archiveFlag.booleanValue()) {
/* 1175 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 1176 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 1177 */       query_aa50.setString("aaz309", "AC30");
/* 1178 */       List<Aa50> aa50Lst = query_aa50.list();
/* 1179 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*      */       
/* 1181 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 1182 */         Aa50 aa50 = aa50Lst.get(i);
/* 1183 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 1184 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 1185 */         List<Ac30> ac30Lst = query_ac30.list();
/* 1186 */         if (ac30Lst.size() > 0) {
/* 1187 */           Ac30 ac30 = ac30Lst.get(0);
/* 1188 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 1189 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 1190 */           List<Ac31> ac31Lst = query_ac31.list();
/* 1191 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 1192 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 1193 */             Ac31 ac31 = ac31Lst.get(j);
/* 1194 */             p.setAae123(ac31.getAae123());
/* 1195 */             p.setAae124(ac31.getAae124());
/* 1196 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA029")) {
/* 1197 */               p.setAae123(CodeManager.getValueByCode("AAA029", ac31.getAae123()));
/* 1198 */               p.setAae124(CodeManager.getValueByCode("AAA029", ac31.getAae124()));
/*      */             } 
/* 1200 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA130")) {
/* 1201 */               p.setAae123(CodeManager.getValueByCode("AAA130", ac31.getAae123()));
/* 1202 */               p.setAae124(CodeManager.getValueByCode("AAA130", ac31.getAae124()));
/*      */             } 
/* 1204 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC004")) {
/* 1205 */               p.setAae123(CodeManager.getValueByCode("AAC004", ac31.getAae123()));
/* 1206 */               p.setAae124(CodeManager.getValueByCode("AAC004", ac31.getAae124()));
/*      */             } 
/* 1208 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC009")) {
/* 1209 */               p.setAae123(CodeManager.getValueByCode("AAC009", ac31.getAae123()));
/* 1210 */               p.setAae124(CodeManager.getValueByCode("AAC009", ac31.getAae124()));
/*      */             } 
/* 1212 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC012")) {
/* 1213 */               p.setAae123(CodeManager.getValueByCode("AAC012", ac31.getAae123()));
/* 1214 */               p.setAae124(CodeManager.getValueByCode("AAC012", ac31.getAae124()));
/*      */             } 
/* 1216 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC014")) {
/* 1217 */               p.setAae123(CodeManager.getValueByCode("AAC014", ac31.getAae123()));
/* 1218 */               p.setAae124(CodeManager.getValueByCode("AAC014", ac31.getAae124()));
/*      */             } 
/* 1220 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC015")) {
/* 1221 */               p.setAae123(CodeManager.getValueByCode("AAC015", ac31.getAae123()));
/* 1222 */               p.setAae124(CodeManager.getValueByCode("AAC015", ac31.getAae124()));
/*      */             } 
/* 1224 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC017")) {
/* 1225 */               p.setAae123(CodeManager.getValueByCode("AAC017", ac31.getAae123()));
/* 1226 */               p.setAae124(CodeManager.getValueByCode("AAC017", ac31.getAae124()));
/*      */             } 
/* 1228 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC020")) {
/* 1229 */               p.setAae123(CodeManager.getValueByCode("AAC020", ac31.getAae123()));
/* 1230 */               p.setAae124(CodeManager.getValueByCode("AAC020", ac31.getAae124()));
/*      */             } 
/* 1232 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC011")) {
/* 1233 */               p.setAae123(CodeManager.getValueByCode("AAC011", ac31.getAae123()));
/* 1234 */               p.setAae124(CodeManager.getValueByCode("AAC011", ac31.getAae124()));
/*      */             } 
/* 1236 */             p.setAae121(ac31.getAae121());
/* 1237 */             pLst.add(p);
/*      */           } 
/*      */         } 
/*      */       } 
/* 1241 */       dto.setAc31Lst(pLst);
/*      */     } 
/* 1243 */     if (propertyFlag.booleanValue()) {
/* 1244 */       Query query_aa50_2 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 1245 */       query_aa50_2.setLong("aaz002", aaz002.longValue());
/* 1246 */       query_aa50_2.setString("aaz309", "AC30");
/* 1247 */       List<Aa50> aa50_2Lst = query_aa50_2.list();
/* 1248 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> p2Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*      */       
/* 1250 */       for (int i = 0; i < aa50_2Lst.size(); i++) {
/* 1251 */         Aa50 aa50 = aa50_2Lst.get(i);
/* 1252 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 1253 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 1254 */         List<Ac30> ac30Lst = query_ac30.list();
/* 1255 */         if (ac30Lst.size() > 0) {
/* 1256 */           Ac30 ac30 = ac30Lst.get(0);
/* 1257 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 1258 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 1259 */           List<Ac31> ac31Lst = query_ac31.list();
/* 1260 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 1261 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 1262 */             Ac31 ac31 = ac31Lst.get(j);
/* 1263 */             p.setAae123(ac31.getAae123());
/* 1264 */             p.setAae124(ac31.getAae124());
/* 1265 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC019")) {
/* 1266 */               p.setAae123(CodeManager.getValueByCode("AAC019", ac31.getAae123()));
/* 1267 */               p.setAae124(CodeManager.getValueByCode("AAC019", ac31.getAae124()));
/*      */             } 
/* 1269 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC076")) {
/* 1270 */               p.setAae123(CodeManager.getValueByCode("EAC076", ac31.getAae123()));
/* 1271 */               p.setAae124(CodeManager.getValueByCode("EAC076", ac31.getAae124()));
/*      */             } 
/* 1273 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC013")) {
/* 1274 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac31.getAae123()));
/* 1275 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac31.getAae124()));
/*      */             } 
/* 1277 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA152")) {
/* 1278 */               p.setAae123(CodeManager.getValueByCode("AAA152", ac31.getAae123()));
/* 1279 */               p.setAae124(CodeManager.getValueByCode("AAA152", ac31.getAae124()));
/*      */             } 
/* 1281 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA154")) {
/* 1282 */               p.setAae123(CodeManager.getValueByCode("AAA154", ac31.getAae123()));
/* 1283 */               p.setAae124(CodeManager.getValueByCode("AAA154", ac31.getAae124()));
/*      */             } 
/* 1285 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC075")) {
/* 1286 */               p.setAae123(CodeManager.getValueByCode("EAC075", ac31.getAae123()));
/* 1287 */               p.setAae124(CodeManager.getValueByCode("EAC075", ac31.getAae124()));
/*      */             } 
/* 1289 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC078")) {
/* 1290 */               p.setAae123(CodeManager.getValueByCode("EAC078", ac31.getAae123()));
/* 1291 */               p.setAae124(CodeManager.getValueByCode("EAC078", ac31.getAae124()));
/*      */             } 
/* 1293 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC077")) {
/* 1294 */               p.setAae123(CodeManager.getValueByCode("EAC077", ac31.getAae123()));
/* 1295 */               p.setAae124(CodeManager.getValueByCode("EAC077", ac31.getAae124()));
/*      */             } 
/* 1297 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AKC021")) {
/* 1298 */               p.setAae123(CodeManager.getValueByCode("AKC021", ac31.getAae123()));
/* 1299 */               p.setAae124(CodeManager.getValueByCode("AKC021", ac31.getAae124()));
/*      */             } 
/* 1301 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA179")) {
/* 1302 */               p.setAae123(CodeManager.getValueByCode("AAA179", ac31.getAae123()));
/* 1303 */               p.setAae124(CodeManager.getValueByCode("AAA179", ac31.getAae124()));
/*      */             } 
/* 1305 */             p.setAae121(ac31.getAae121());
/* 1306 */             p2Lst.add(p);
/*      */           } 
/*      */         } 
/*      */       } 
/* 1310 */       dto.setAc31Lst(p2Lst);
/*      */     } 
/* 1312 */     return dto;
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
/*      */   public OrgArchiveQueryDTO getPersonInfoByAaz001(String aae140, Long aaz001, String aac031) throws AppException {
/* 1325 */     HBSession sess = HBUtil.getHBSession();
/* 1326 */     OrgArchiveQueryDTO orgArchiveQueryDTO = new OrgArchiveQueryDTO();
/* 1327 */     List<OrgArchiveQueryDTO.PersonArchiveQueryPara> queryLst = new ArrayList<OrgArchiveQueryDTO.PersonArchiveQueryPara>();
/*      */     
/* 1329 */     CommonQueryBS query_org = new CommonQueryBS();
/* 1330 */     query_org.setConnection(sess.connection());
/* 1331 */     String sql = "select /*+rule*/distinct a.aac001,a.aae180,b.aac003,b.eac001,b.aae135,b.aac007,c.aae041,c.aac008,a.aac031 from ac20 a, ac01 b,ac02 c where  a.aac001=b.aac001 and a.aaz159=c.aaz159  and a.aaz001=" + 
/* 1332 */       aaz001 + " and c.eac070='0' and c.aac008='1'";
/* 1333 */     if (aae140 != null && !aae140.equalsIgnoreCase("")) {
/* 1334 */       sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "'";
/*      */     }
/* 1336 */     if (aac031 != null && !aac031.equalsIgnoreCase("")) {
/* 1337 */       sql = String.valueOf(sql) + " and a.aac031='" + aac031 + "'";
/*      */     }
/* 1339 */     query_org.setQuerySQL(sql);
/* 1340 */     Vector<?> vector_org = query_org.query();
/* 1341 */     Iterator<?> iterator_org = vector_org.iterator();
/* 1342 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/* 1343 */     while (iterator_org.hasNext()) {
/*      */       
/* 1345 */       HashMap tmp = (HashMap)iterator_org.next();
/* 1346 */       dto.getClass(); OrgArchiveQueryDTO.PersonArchiveQueryPara p = new OrgArchiveQueryDTO.PersonArchiveQueryPara(dto);
/* 1347 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/* 1348 */       queryLst.add(p);
/*      */     } 
/* 1350 */     orgArchiveQueryDTO.setPersonLst(queryLst);
/* 1351 */     return orgArchiveQueryDTO;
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
/*      */   public PageQueryData getPersonInfoByAaz001(SearchDTO searchDTO, String tablename, String aae140, Long aaz001, String aac031, String ezd001) throws AppException {
/* 1366 */     StringBuffer sql = new StringBuffer();
/* 1367 */     sql.append("select a.aac001,a.aic020,a.aae140,b.aac003,b.eac001,b.aae135,b.aac007,c.aac033,c.aab050,a.aae030,c.aac008,a.aac031,a.ezd001,a.aaz289 from " + 
/* 1368 */         tablename + " a, ac01 b,ac02 c " + 
/* 1369 */         "where a.aac001=b.aac001 and a.aaz159=c.aaz159  and a.aaz001=" + aaz001 + " and c.eac070 in ('0','1')  and c.aac008='1'");
/* 1370 */     if (aae140 != null && !aae140.equalsIgnoreCase("")) {
/* 1371 */       sql = sql.append(" and a.aae140='" + aae140 + "'");
/*      */     }
/* 1373 */     if (aac031 != null && !aac031.equalsIgnoreCase("")) {
/* 1374 */       sql = sql.append(" and a.aac031='" + aac031 + "'");
/*      */     }
/* 1376 */     if (ezd001 != null && !ezd001.equalsIgnoreCase("")) {
/* 1377 */       sql = sql.append(" and a.ezd001='" + ezd001 + "'");
/*      */     }
/* 1379 */     CommQueryBS bs = new CommQueryBS();
/* 1380 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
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
/*      */   public StatsEmployeeInfoDTO getAllPersonTotalInfo(String tablename, String aae140, Long aaz001, String ezd001, String aac031, String eac070, String aac008) throws AppException {
/* 1394 */     HBSession sess = HBUtil.getHBSession();
/* 1395 */     StatsEmployeeInfoDTO dto = new StatsEmployeeInfoDTO();
/* 1396 */     StringBuffer sql = new StringBuffer();
/* 1397 */     sql.append("select nvl(sum(s.allperson),0) allperson,nvl(sum(s.allaic020),0) allaic020,nvl(sum(s.townperson),0) townperson,nvl(sum(s.countryperson),0) countryperson, nvl(sum(s.otherperson),0) otherperson from (select count(distinct a.aac001) allperson,sum(a.aic020) allaic020,decode(a2.aaz289,'5001',count(distinct a.aac001),'12',count(distinct a.aac001),0) townperson,decode(a2.aaz289,'5002',count(distinct a.aac001),'22',count(distinct a.aac001),0) countryperson,decode(a2.aaz289,'5001',0,'5002',0,count(distinct a.aac001)) otherperson from " + 
/*      */ 
/*      */ 
/*      */         
/* 1401 */         tablename + " a,ac02 b,ac01 c,ac20ac25 a2 where a.aaz001=:aaz001 and a.aaz159=b.aaz159 and a.aac001 = c.aac001  ");
/* 1402 */     if (aae140 != null && !aae140.equalsIgnoreCase("")) {
/* 1403 */       sql.append(" and a.aae140='");
/* 1404 */       sql.append(aae140);
/* 1405 */       sql.append("'");
/*      */     } 
/* 1407 */     if ("0".equalsIgnoreCase(eac070)) {
/* 1408 */       sql.append(" and b.eac070  in ('0','1')");
/*      */     }
/*      */     else {
/*      */       
/* 1412 */       sql.append(" and b.eac070 not in ('0','1')");
/*      */     } 
/* 1414 */     if (aac008 != null && !aac008.equalsIgnoreCase("")) {
/* 1415 */       sql.append(" and b.aac008='");
/* 1416 */       sql.append(aac008);
/* 1417 */       sql.append("'");
/*      */     } 
/* 1419 */     if (aac031 != null && !aac031.equalsIgnoreCase("")) {
/* 1420 */       sql.append(" and a.aac031='");
/* 1421 */       sql.append(aac031);
/* 1422 */       sql.append("'");
/*      */     } 
/* 1424 */     if (ezd001 != null && !ezd001.equalsIgnoreCase("")) {
/* 1425 */       sql.append(" and a.ezd001='");
/* 1426 */       sql.append(ezd001);
/* 1427 */       sql.append("'");
/*      */     } 
/* 1429 */     sql.append(" and a2.aac001(+)=a.aac001 and a2.aaz001(+)=");
/* 1430 */     sql.append(aaz001);
/* 1431 */     sql.append(" and a2.aae140(+)='50' ");
/* 1432 */     sql.append(" group by a2.aaz289 ) s");
/* 1433 */     SQLQuery query = sess.createSQLQuery(sql.toString());
/* 1434 */     query.setLong("aaz001", aaz001.longValue());
/* 1435 */     Iterator<?> iterator = query.list().iterator();
/* 1436 */     while (iterator.hasNext()) {
/* 1437 */       Object[] tmp = (Object[])iterator.next();
/* 1438 */       dto.setAllperson(tmp[0].toString());
/* 1439 */       dto.setAllaic020(tmp[1].toString());
/* 1440 */       dto.setTownperson(tmp[2].toString());
/* 1441 */       dto.setCountryperson(tmp[3].toString());
/* 1442 */       dto.setOtherperson(tmp[4].toString());
/*      */     } 
/* 1444 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OrgArchiveQueryDTO getRetireInfo(Long aaz001, String aae116) throws AppException {
/* 1455 */     HBSession sess = HBUtil.getHBSession();
/* 1456 */     OrgArchiveQueryDTO orgArchiveQueryDTO = new OrgArchiveQueryDTO();
/* 1457 */     List<OrgArchiveQueryDTO.PersonArchiveQueryPara> queryLst = new ArrayList<OrgArchiveQueryDTO.PersonArchiveQueryPara>();
/*      */     
/* 1459 */     String sql = null;
/*      */     
/* 1461 */     SysCal sysCal = new SysCal();
/* 1462 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/* 1463 */     sql = "select c.eac001,c.aac003,c.aae135,a.aae140,c.aac007,a.aic161,c.aac001, to_char(a.aic162,'yyyy-mm-dd') aic162, floor((a.aae200+a.aae201)/12)||'骞?||mod((a.aae200+a.aae201),12)||'鏈? jfnx,decode(d.aae019,null,a.ekc008,d.aae019) aae019 from ic10 a,ac60 b,ac01 c, (select x.aac001,sum(x.aae019) aae019 from ac61 x,aa17 y where x.aaa036=y.aaa036 and y.eae003 in ('10','11','20') and x.aae041<=" + 
/*      */ 
/*      */       
/* 1466 */       ym + " and (x.aae042>=" + ym + " or x.aae042 is null)  group by x.aac001  ) d " + 
/* 1467 */       "where a.aac001=b.aac001 and a.aae140 in ('10','11','20') and b.eae003 in ('10','11','20') and a.aac001=c.aac001  and a.aac001=d.aac001(+) " + 
/* 1468 */       "and b.aaz001=" + aaz001;
/* 1469 */     if (aae116 != null && !aae116.equalsIgnoreCase("")) {
/* 1470 */       sql = String.valueOf(sql) + " and b.aae116='" + aae116 + "'";
/*      */     }
/* 1472 */     CommonQueryBS query_org = new CommonQueryBS();
/* 1473 */     query_org.setConnection(sess.connection());
/* 1474 */     query_org.setQuerySQL(sql);
/* 1475 */     Vector<?> vector_org = query_org.query();
/* 1476 */     Iterator<?> iterator_org = vector_org.iterator();
/* 1477 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/* 1478 */     while (iterator_org.hasNext()) {
/*      */       
/* 1480 */       HashMap tmp = (HashMap)iterator_org.next();
/* 1481 */       dto.getClass(); OrgArchiveQueryDTO.PersonArchiveQueryPara p = new OrgArchiveQueryDTO.PersonArchiveQueryPara(dto);
/* 1482 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/* 1483 */       queryLst.add(p);
/*      */     } 
/* 1485 */     orgArchiveQueryDTO.setPersonLst(queryLst);
/* 1486 */     return orgArchiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAae140ByAaz159(Long aaz159) throws AppException {
/* 1497 */     HBSession sess = HBUtil.getHBSession();
/* 1498 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/* 1499 */     if (ac02 != null) {
/* 1500 */       return ac02.getAae140();
/*      */     }
/* 1502 */     throw new AppException("浜哄憳鍙備繚鍏崇郴ID涓嶅瓨鍦?");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getPersonBasePropertyInfo(String idCard) throws AppException {
/* 1513 */     HBSession sess = HBUtil.getHBSession();
/* 1514 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aae135=:aae135");
/* 1515 */     query_ac01.setString("aae135", idCard);
/* 1516 */     List<Ac01> lst = query_ac01.list();
/* 1517 */     Long aac001 = null;
/* 1518 */     if (lst.size() > 0) {
/* 1519 */       aac001 = ((Ac01)lst.get(0)).getAac001();
/*      */     }
/* 1521 */     PersonPublicDTO dto = findPersonInfo(aac001);
/* 1522 */     PersonnelBasePropertyDTO personBaseDto = new PersonnelBasePropertyDTO();
/* 1523 */     CopyIgnoreProperty.copy(dto, personBaseDto);
/* 1524 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 1529 */       BeanInfo fromBeanInfo = Introspector.getBeanInfo(personBaseDto.getClass(), Object.class);
/* 1530 */       PropertyDescriptor[] fromProperties = fromBeanInfo.getPropertyDescriptors();
/* 1531 */       for (int i = 0; i < fromProperties.length; i++) {
/* 1532 */         KeyAndValueDTO keyDto = new KeyAndValueDTO();
/* 1533 */         CommonQueryBS query = new CommonQueryBS();
/* 1534 */         query.setConnection(HBUtil.getHBSession().connection());
/* 1535 */         query.setQuerySQL("select s.comments from user_col_comments s where s.table_name ='AC01' and s.column_name ='" + fromProperties[i].getName().toUpperCase() + "'");
/* 1536 */         Vector<?> vector = query.query();
/* 1537 */         String comments = null;
/* 1538 */         Iterator<?> iterator = vector.iterator();
/* 1539 */         if (iterator.hasNext()) {
/*      */           
/* 1541 */           HashMap tmp = (HashMap)iterator.next();
/* 1542 */           comments = (String)tmp.get("comments");
/*      */         } 
/* 1544 */         keyDto.setKey(comments);
/* 1545 */         Object fromVaule = fromProperties[i].getReadMethod().invoke(personBaseDto, new Object[0]);
/* 1546 */         String value = null;
/* 1547 */         if (fromVaule != null) {
/* 1548 */           value = fromVaule.toString();
/* 1549 */           if (fromProperties[i].getName().equalsIgnoreCase("aac004")) {
/* 1550 */             value = CodeManager.getValueByCode("AAC004", fromProperties[i].getReadMethod().invoke(personBaseDto, new Object[0]).toString());
/*      */           }
/* 1552 */           if (fromProperties[i].getName().equalsIgnoreCase("aac005")) {
/* 1553 */             value = CodeManager.getValueByCode("AAC005", fromProperties[i].getReadMethod().invoke(personBaseDto, new Object[0]).toString());
/*      */           }
/* 1555 */           if (fromProperties[i].getName().equalsIgnoreCase("aac011")) {
/* 1556 */             value = CodeManager.getValueByCode("AAC011", fromProperties[i].getReadMethod().invoke(personBaseDto, new Object[0]).toString());
/*      */           }
/* 1558 */           if (fromProperties[i].getName().equalsIgnoreCase("aac012")) {
/* 1559 */             value = CodeManager.getValueByCode("AAC012", fromProperties[i].getReadMethod().invoke(personBaseDto, new Object[0]).toString());
/*      */           }
/*      */         } 
/*      */         
/* 1563 */         keyDto.setValue(value);
/* 1564 */         keyLst.add(keyDto);
/*      */       } 
/* 1566 */     } catch (Exception e) {
/* 1567 */       throw new AppException("鏌ヨ浜哄憳淇℃伅鍑洪敊锛?);
/*      */     } 
/* 1569 */     return keyLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OrgArchiveQueryDTO getReadyToRetireInfo(Long aaz001) throws AppException {
/* 1576 */     HBSession sess = HBUtil.getHBSession();
/* 1577 */     SQLQuery query = sess.createSQLQuery("select distinct a.eac001, a.aac001 ,a.aac003,a.aae135,a.aac007,b.aac031,b.aae030  from ac01 a ,ac20ac25 b where a.aac001 = b.aac001 and b.aaz001 = :aaz001 and b.aac031 in ('1','2') and ((Months_between(sysdate,sbp_public.To_Dates(a.AAC006,'yyyymmdd')) > 660 and a.aac004 = '2' ) or (Months_between(sysdate, sbp_public.To_Dates(a.AAC006,'yyyymmdd'))> 720 and a.aac004 <> '2'))");
/*      */ 
/*      */ 
/*      */     
/* 1581 */     OrgArchiveQueryDTO orgArchiveQueryDTO = new OrgArchiveQueryDTO();
/* 1582 */     List<OrgArchiveQueryDTO.PersonArchiveQueryPara> queryLst = new ArrayList<OrgArchiveQueryDTO.PersonArchiveQueryPara>();
/* 1583 */     query.setLong("aaz001", aaz001.longValue());
/* 1584 */     Iterator<Object[]> ite = query.list().iterator();
/* 1585 */     while (ite.hasNext()) {
/* 1586 */       Object[] obj = ite.next();
/* 1587 */       orgArchiveQueryDTO.getClass(); OrgArchiveQueryDTO.PersonArchiveQueryPara dto = new OrgArchiveQueryDTO.PersonArchiveQueryPara(orgArchiveQueryDTO);
/* 1588 */       dto.setEac001(obj[0].toString());
/* 1589 */       dto.setAac001(Long.valueOf(obj[1].toString()));
/* 1590 */       dto.setAac003(obj[2].toString());
/* 1591 */       dto.setAae135(obj[3].toString());
/* 1592 */       if (obj[4] != null)
/* 1593 */         dto.setAac007(Long.valueOf(obj[4].toString())); 
/* 1594 */       dto.setAac031(obj[5].toString());
/* 1595 */       queryLst.add(dto);
/*      */     } 
/* 1597 */     orgArchiveQueryDTO.setPersonLst(queryLst);
/* 1598 */     return orgArchiveQueryDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getArchivePersonMedicalBase(Long aac001) throws AppException {
/* 1609 */     HBSession sess = HBUtil.getHBSession();
/* 1610 */     Query ac06Query = sess.createQuery("from Ac06 a where a.aae135=(select b.aae135 from Ac01 b where b.aac001=:aac001) order by a.aae001 desc");
/* 1611 */     ac06Query.setLong("aac001", aac001.longValue());
/* 1612 */     List<Ac06> ac06Lst = ac06Query.list();
/* 1613 */     Query ac47Query = sess.createQuery("from Ac47 a where a.aac001=:aac001 order by a.aae001 desc");
/* 1614 */     ac47Query.setLong("aac001", aac001.longValue());
/* 1615 */     List<Ac47> ac47Lst = ac47Query.list();
/*      */     
/* 1617 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1618 */     List<ArchiveQueryDTO.ArchivePersonMedicalBasePara> lst = new ArrayList<ArchiveQueryDTO.ArchivePersonMedicalBasePara>();
/* 1619 */     for (int i = 0; i < ac06Lst.size(); i++) {
/* 1620 */       Ac06 ac06 = ac06Lst.get(i);
/* 1621 */       dto.getClass(); ArchiveQueryDTO.ArchivePersonMedicalBasePara p = new ArchiveQueryDTO.ArchivePersonMedicalBasePara(dto);
/* 1622 */       CopyIgnoreProperty.copy(ac06, p);
/* 1623 */       String sql = "select a.aaa105 from aa10 a where a.aaa100='EAZ076' and a.aaa102='" + p.getEaz076() + "'";
/* 1624 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 1625 */       if (hpLst.size() > 0) {
/* 1626 */         HashMap hp = hpLst.get(0);
/* 1627 */         p.setEab009((String)hp.get("aaa105"));
/*      */       } 
/* 1629 */       lst.add(p);
/*      */     } 
/* 1631 */     dto.setArchivePersonMedicalBaseParaLst(lst);
/*      */     
/* 1633 */     List<ArchiveQueryDTO.ArchivePersonYearMedicalBasePara> lst2 = new ArrayList<ArchiveQueryDTO.ArchivePersonYearMedicalBasePara>();
/* 1634 */     for (int j = 0; j < ac47Lst.size(); j++) {
/* 1635 */       Ac47 ac47 = ac47Lst.get(j);
/* 1636 */       dto.getClass(); ArchiveQueryDTO.ArchivePersonYearMedicalBasePara p = new ArchiveQueryDTO.ArchivePersonYearMedicalBasePara(dto);
/* 1637 */       CopyIgnoreProperty.copy(ac47, p);
/* 1638 */       lst2.add(p);
/*      */     } 
/* 1640 */     dto.setArchivePersonYearMedicalBaseParaLst(lst2);
/*      */ 
/*      */     
/* 1643 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkIdCardChangeOrNot(Long aac001) throws AppException {
/* 1653 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1655 */     Query queryac30 = sess.createQuery("from Ac30 a where a.aac001=:aac001");
/* 1656 */     queryac30.setLong("aac001", aac001.longValue());
/* 1657 */     List<Ac30> ac30List = queryac30.list();
/* 1658 */     if (ac30List.size() < 0) {
/* 1659 */       throw new AppException("璇ヤ汉鍛樼殑濮撳悕鎴栬韩浠借瘉宸茬粡鍋氳繃淇敼,涓嶅厑璁歌繘琛屽娆′慨鏀?");
/*      */     }
/* 1661 */     for (int i = 0; i < ac30List.size(); i++) {
/* 1662 */       Query queryAc31 = sess.createQuery("from Ac31 a where a.aaz308=" + ((Ac30)ac30List.get(i)).getAaz308() + " and a.aae122 in('AAC003','AAE135')");
/* 1663 */       List<Ac31> ac31List = queryAc31.list();
/* 1664 */       if (ac31List.size() > 0) {
/* 1665 */         throw new AppException("璇ヤ汉鍛樼殑濮撳悕鎴栬韩浠借瘉宸茬粡鍋氳繃淇敼,涓嶅厑璁歌繘琛屽娆′慨鏀?");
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
/*      */   public ArchiveQueryDTO getPersonInfoChangedInfo(Long aac001) throws AppException {
/* 1677 */     HBSession sess = HBUtil.getHBSession();
/* 1678 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1679 */     List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/* 1680 */     CommonQueryBS query_org = new CommonQueryBS();
/* 1681 */     query_org.setConnection(sess.connection());
/* 1682 */     query_org.setQuerySQL("select b.aae121,b.aae122,b.aae123,b.aae124 from ac30 a ,ac31 b where a.aaz308=b.aaz308 and a.aac001=" + aac001 + " and b.aae122 in('AAC003','AAE135')");
/* 1683 */     Vector<?> vector_org = query_org.query();
/* 1684 */     Iterator<?> iterator_org = vector_org.iterator();
/* 1685 */     while (iterator_org.hasNext()) {
/* 1686 */       HashMap tmp = (HashMap)iterator_org.next();
/* 1687 */       dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 1688 */       CopyIgnoreProperty.copyHashMap(tmp, p);
/* 1689 */       queryLst.add(p);
/*      */     } 
/* 1691 */     dto.setAc31Lst(queryLst);
/* 1692 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PersonPublicDTO getArchiveInfoFromZyk(String aae135) throws AppException {
/* 1702 */     HBSession sess = HBUtil.getHBSession();
/* 1703 */     Query query = sess.createQuery("from Aa10 a where a.aaa100='ZYK'");
/* 1704 */     Aa10 aa10 = (Aa10)query.uniqueResult();
/* 1705 */     if (aa10 != null && aa10.getAaa102().equalsIgnoreCase("1")) {
/*      */       try {
/* 1707 */         sess.flush();
/* 1708 */         CallableStatement proc = sess.connection().prepareCall("{ call Sbp_Ywzyk.Archivequery(?,?) }");
/* 1709 */         proc.setString(1, aae135);
/*      */         
/* 1711 */         proc.execute();
/* 1712 */         ResultSet rs = (ResultSet)proc.getObject(2);
/* 1713 */         PersonPublicDTO dto = null;
/* 1714 */         if (rs.next()) {
/* 1715 */           dto = new PersonPublicDTO();
/* 1716 */           dto.setAae135(rs.getString("aac002"));
/* 1717 */           dto.setAac003(rs.getString("aac003"));
/* 1718 */           dto.setAac004(rs.getString("aac004"));
/*      */           
/* 1720 */           if (rs.getDate("aac007") != null && !"".equals(rs.getDate("aac007"))) {
/* 1721 */             dto.setAac007(Long.valueOf(DateUtil.dateToString(rs.getDate("aac007"), "yyyyMMdd")));
/*      */           } else {
/* 1723 */             dto.setAac007(Long.valueOf(DateUtil.sysDateToNum().longValue()));
/*      */           } 
/* 1725 */           dto.setAac009(rs.getString("aac009"));
/* 1726 */           dto.setAac005(rs.getString("aac005"));
/* 1727 */           dto.setAac010(rs.getString("aac010"));
/* 1728 */           dto.setAac011(rs.getString("aac011"));
/* 1729 */           dto.setAae005(rs.getString("aae005"));
/* 1730 */           dto.setEac101(rs.getString("eae033"));
/* 1731 */           dto.setAae006(rs.getString("aae006"));
/* 1732 */           dto.setAae007(rs.getString("aae007"));
/* 1733 */           dto.setAae159(rs.getString("eae034"));
/* 1734 */           dto.setAac001(Long.valueOf(rs.getString("eac001")));
/*      */         } 
/* 1736 */         if (proc != null) {
/* 1737 */           proc.close();
/*      */         }
/* 1739 */         return dto;
/* 1740 */       } catch (Exception e) {
/* 1741 */         if (e instanceof AppException) {
/* 1742 */           throw (AppException)e;
/*      */         }
/* 1744 */         throw new AppException("浠庤祫婧愬簱鑾峰彇浜哄憳淇℃伅澶辫触", e);
/*      */       } 
/*      */     }
/* 1747 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<PhotoDTO> findPersonPhotoInfoFromCzrkxp(Long aac001) throws AppException {
/* 1758 */     HBSession sess = HBUtil.getHBSession();
/* 1759 */     PersonPublicDTO dto = findPersonInfo(aac001);
/* 1760 */     Query query = sess.createQuery("from XxCzrkxp a where a.czrkgmsfhm=:aae135 order by a.czrkxpid desc");
/* 1761 */     query.setString("aae135", dto.getAae135());
/* 1762 */     List<XxCzrkxp> xpList = query.list();
/* 1763 */     PhotoDTO photoDto = null;
/* 1764 */     List<PhotoDTO> photoDtoLst = new ArrayList<PhotoDTO>();
/* 1765 */     for (int i = 0; i < xpList.size(); i++) {
/* 1766 */       photoDto = new PhotoDTO();
/* 1767 */       XxCzrkxp xp = xpList.get(i);
/* 1768 */       CopyIgnoreProperty.copy(xp, photoDto);
/* 1769 */       photoDto.setCzrkxxtqsj(photoDto.getCzrkxxtqsj().substring(0, 8));
/* 1770 */       photoDtoLst.add(photoDto);
/*      */     } 
/* 1772 */     return photoDtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPersonTransinWarrantInfo(Long aac001) throws AppException {
/* 1783 */     HBSession sess = HBUtil.getHBSession();
/* 1784 */     Query query = sess.createQuery("from Ad91 a where a.aac001=:aac001 order by a.aaz308 desc");
/* 1785 */     query.setLong("aac001", aac001.longValue());
/* 1786 */     List<Ad91> ad91Lst = query.list();
/* 1787 */     String info = "";
/* 1788 */     for (int i = 0; i < ad91Lst.size(); i++) {
/* 1789 */       Ad91 ad91 = ad91Lst.get(i);
/* 1790 */       info = String.valueOf(info) + "[涓氬姟骞存湀涓? + ad91.getAae002() + ",闄╃涓? + CodeManager.getValueByCode("AAE140", ad91.getAae140()) + "]";
/*      */     } 
/* 1792 */     return info;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String createEac001() throws AppException {
/* 1801 */     String eac001 = null;
/* 1802 */     for (int i = 0;; i++) {
/*      */       try {
/* 1804 */         eac001 = HBUtil.getSequence("SQ_EAC001");
/* 1805 */       } catch (Exception e) {
/* 1806 */         throw new AppException("鐢熸垚浜哄憳缂栧彿鍑洪敊!", e);
/*      */       } 
/* 1808 */       if (eac001.length() < 10)
/*      */       {
/* 1810 */         for (int j = 0; j < 10 - eac001.length(); j++)
/* 1811 */           eac001 = "0" + eac001; 
/*      */       }
/* 1813 */       PersonPublicDTO dto = new PersonPublicDTO();
/*      */       try {
/* 1815 */         Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.eac001=:eac001");
/* 1816 */         query.setString("eac001", eac001);
/* 1817 */         dto = (PersonPublicDTO)query.uniqueResult();
/* 1818 */       } catch (Exception exception) {}
/*      */ 
/*      */       
/* 1821 */       if (dto == null) {
/*      */         break;
/*      */       }
/*      */     } 
/* 1825 */     return eac001;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long createAac001() throws AppException {
/* 1834 */     Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 1835 */     return aac001;
/*      */   }
/*      */   
/*      */   public String getAaa005() throws AppException {
/* 1839 */     Query query = HBUtil.getHBSession().createQuery("from Aa01 a where a.aaa001='BZDZH'");
/* 1840 */     Aa01 aa01 = (Aa01)query.uniqueResult();
/* 1841 */     String aaa005 = null;
/* 1842 */     if (aa01 != null && aa01.getAaa005() != null) {
/* 1843 */       aaa005 = aa01.getAaa005();
/*      */     } else {
/* 1845 */       aaa005 = "0";
/*      */     } 
/* 1847 */     return aaa005;
/*      */   }
/*      */ 
/*      */   
/*      */   public char getProvisionalPersonnel(String aac004, String aac009, String aac006_str) throws AppException {
/* 1852 */     IdCardManageBS bs = new IdCardManageBS();
/* 1853 */     if (aac009 != null && !aac009.equals("") && 
/* 1854 */       bs.checkAge(aac004, aac006_str)) {
/* 1855 */       return '1';
/*      */     }
/*      */     
/* 1858 */     return '0';
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Ac60> checkAc60Info(String aae135) throws AppException {
/* 1863 */     HBSession sess = HBUtil.getHBSession();
/* 1864 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 1865 */     List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/* 1866 */     CommonQueryBS query_org = new CommonQueryBS();
/* 1867 */     query_org.setConnection(sess.connection());
/* 1868 */     query_org.setQuerySQL("select a.* from ac60 a,ac01 b where a.aac001=b.aac001 and  a.eae003='12' and a.aae116='0' and b.aae135='" + aae135 + "'");
/* 1869 */     Vector<?> vector_org = query_org.query();
/* 1870 */     Iterator<?> iterator_org = vector_org.iterator();
/* 1871 */     List<Ac60> ac60Lst = new ArrayList<Ac60>();
/* 1872 */     if (iterator_org.hasNext()) {
/* 1873 */       while (iterator_org.hasNext()) {
/* 1874 */         HashMap tmp = (HashMap)iterator_org.next();
/* 1875 */         Ac60 ac60 = new Ac60();
/* 1876 */         CopyIgnoreProperty.copyHashMap(tmp, ac60);
/* 1877 */         ac60Lst.add(ac60);
/*      */       } 
/* 1879 */       return ac60Lst;
/*      */     } 
/* 1881 */     return null;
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
/*      */   public PersonInfoDTO getPerInfo_Qmcb(String aae135) throws AppException {
/* 1893 */     (new QmcbService()).qmcb_6320(null, null, null, aae135, null);
/* 1894 */     HBSession session = HBUtil.getHBSession();
/* 1895 */     CommonQueryBS query = new CommonQueryBS();
/* 1896 */     query.setConnection(session.connection());
/* 1897 */     String sql = "select t.aac003 from QMCB_CX_BC31 t where t.aac002='" + aae135 + "'";
/* 1898 */     query.setQuerySQL(sql);
/* 1899 */     Vector<?> vector = query.query();
/* 1900 */     Iterator<?> iterator = vector.iterator();
/* 1901 */     PersonInfoDTO dto = new PersonInfoDTO();
/* 1902 */     dto.setAac003("");
/* 1903 */     if (iterator.hasNext()) {
/* 1904 */       while (iterator.hasNext()) {
/* 1905 */         HashMap tmp = (HashMap)iterator.next();
/* 1906 */         if (tmp.get("aac003") != null) {
/* 1907 */           dto.setAac003(tmp.get("aac003").toString());
/*      */         }
/*      */       } 
/*      */     }
/* 1911 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
