/*      */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepay;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.VSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.odin.framework.sys.print.PrintManager;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureEventDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*      */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*      */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.Yg90;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayCalcDTO;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.OtherInfo;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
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
/*      */ public class BenefitOncePayVS
/*      */   extends VSSupport
/*      */ {
/*      */   public List<KeyAndValueDTO<String, String>> findEac044() throws AppException {
/*   77 */     return (new BenefitOncePayBS()).getEac044();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OtherInfo getOtherInfo(String aac003, String aae135, Long aac001) {
/*   87 */     HBSession sess = HBUtil.getHBSession();
/*   88 */     List<Object> li = sess.createSQLQuery("select to_char(DE_DATE,'yyyy-mm-dd') from adf6 where DE_NAME='" + aac003 + "' and DE_CARDID='" + aae135 + "'").list();
/*   89 */     OtherInfo oi = new OtherInfo();
/*   90 */     if (li.size() > 0) {
/*   91 */       oi.setEac157(li.get(0).toString());
/*   92 */       return oi;
/*      */     } 
/*   94 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001) throws AppException {
/*  104 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/*  105 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/*  106 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛涓€娆℃€ф敮浠橈紒");
/*      */     }
/*  108 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  109 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "10");
/*  110 */     if (ac02Lst.size() == 0) {
/*  111 */       ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "11");
/*      */     }
/*  113 */     String aaa121 = null;
/*  114 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  115 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/*  116 */       if (p.getAae140().equalsIgnoreCase("10")) {
/*  117 */         aaa121 = "A20027";
/*      */         break;
/*      */       } 
/*  120 */       if (p.getAae140().equalsIgnoreCase("11")) {
/*  121 */         aaa121 = "A20028";
/*      */         break;
/*      */       } 
/*      */     } 
/*  125 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/*  126 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*      */     }
/*  128 */     AccoutPublicBS bs = new AccoutPublicBS();
/*  129 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(Long aac001, Long aae042, String eac044) throws AppException {
/*  139 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  140 */     return bs.getCalcAvgWageIndex(aac001, aae042, eac044);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEad184(Long aac001) throws AppException {
/*  150 */     return (new BenefitOncePayBS()).getEad184(aac001);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001) throws AppException {
/*  160 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "210");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BankAccountInfoDTO getBankAccountInfo1(Long aaz001) throws AppException {
/*  170 */     return BankAccountInfoBS.getBankAccountInfo(aaz001, "211");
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
/*      */   public ArchiveInsureDTO checkJoinInsurance(Long aac001, String param1) throws AppException {
/*  183 */     ArchiveInsureDTO archiveInsureDTO = new ArchiveInsureDTO();
/*  184 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  185 */     PeopleInsuranceDTO personelDto = null;
/*  186 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  187 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus4((new BenefitOncePayBS()).getAaz159(aac001));
/*  188 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  189 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/*  190 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/*  191 */       personelDto = personnelCollectBS.getPersonInsureInfoBy(aac001);
/*  192 */       if (!personelDto.getEac070().equals("0")) {
/*  193 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄湪鑱岀姸鎬侊紒");
/*      */       }
/*  195 */       if (personelDto.getEac070().equals("0") && !personelDto.getAac008().equals("4")) {
/*  196 */         throw new AppException("璇峰厛鍔炵悊浜哄憳缁堟涓氬姟锛?);
/*      */       }
/*      */     } else {
/*  199 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*      */     } 
/*      */     
/*  202 */     if (param1.equals("RTTRMT_CALC_CORP") || param1.equals("RTTRMT_CALC_GOV")) {
/*  203 */       if (!personelDto.getEac070().equals("2") && !personelDto.getEac070().equals("4")) {
/*  204 */         throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄€€浼戞垨閫€鑱岀姸鎬侊紒");
/*      */       }
/*  206 */       if ((personelDto.getEac070().equals("2") || personelDto.getEac070().equals("4")) && personelDto.getAac008().equals("4")) {
/*  207 */         throw new AppException("璇ヤ汉鍛樺凡缁忕粓姝紒");
/*      */       }
/*  209 */       (new BenefitOncePayBS()).checkNewRetire(aac001);
/*      */     } 
/*      */     
/*  212 */     BeanUtil.propertyCopy(personelDto, archiveInsureDTO);
/*  213 */     archiveInsureDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  214 */     archiveInsureDTO.setAac001(aac001);
/*      */     
/*  216 */     if (archiveInsureDTO.getEac070().equals("2") || personelDto.getEac070().equals("4")) {
/*  217 */       archiveInsureDTO = (new BenefitOncePayBS()).getAic161(archiveInsureDTO);
/*      */     }
/*      */     
/*  220 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  221 */       if (!BenefitPublicBS.isUserArea(archiveInsureDTO.getAaz001())) {
/*  222 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */       }
/*  224 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  225 */       !BenefitPublicBS.isUserAreaSYYL(archiveInsureDTO.getAaz001())) {
/*  226 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*      */     } 
/*      */ 
/*      */     
/*  230 */     Long eie999 = null;
/*      */     
/*  232 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  233 */       eie999 = (new BenefitOncePayBS()).getAaz159s(aac001);
/*      */     }
/*      */     
/*  236 */     archiveInsureDTO.setEie999(eie999);
/*      */ 
/*      */     
/*  239 */     String aae140 = "";
/*  240 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  241 */       aae140 = "10";
/*  242 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  243 */       aae140 = "11";
/*  244 */     } else if (param1.equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/*  245 */       aae140 = "";
/*      */     } else {
/*  247 */       throw new AppException("缁堟鏀粯涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*      */     } 
/*  249 */     HBSession sess = HBUtil.getHBSession();
/*  250 */     CommonQueryBS query = new CommonQueryBS();
/*  251 */     query.setConnection(sess.connection());
/*  252 */     String sql = "select to_char(eic022) eic022 from ic10 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/*  253 */     query.setQuerySQL(sql);
/*  254 */     Vector<?> vector = query.query();
/*  255 */     Iterator<?> iterator = vector.iterator();
/*  256 */     if (iterator != null)
/*      */     {
/*  258 */       while (iterator.hasNext()) {
/*      */         
/*  260 */         HashMap tmp = (HashMap)iterator.next();
/*  261 */         Long eic022 = Long.valueOf(Long.parseLong(tmp.get("eic022").toString()));
/*  262 */         archiveInsureDTO.setEic022(eic022);
/*      */       } 
/*      */     }
/*  265 */     List<Ic30> li_ic30 = sess.createQuery("from Ic30 where aac001=" + aac001).list();
/*  266 */     if (li_ic30.size() > 0) {
/*  267 */       archiveInsureDTO.setErr("0");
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
/*  278 */     archiveInsureDTO.setEis011("0");
/*  279 */     return archiveInsureDTO;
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
/*      */   public void checkAlreadyConfirm(Long aac001, Long aaz159) throws AppException {
/*  293 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/*  294 */     benefitCalculateDTO.setAac001(aac001);
/*  295 */     benefitCalculateDTO.setAaz159(aaz159);
/*      */     
/*  297 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  298 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/*      */   public BenefitCalculateDTO calculateBenefit(BenefitOncePayCalcDTO benefitOncePayCalcDTO) throws AppException {
/*  316 */     if ((benefitOncePayCalcDTO.getEac070().equals("2") || benefitOncePayCalcDTO.getEac070().equals("4")) && (
/*  317 */       benefitOncePayCalcDTO.getAae140().equals("10") || benefitOncePayCalcDTO.getAae140().equals("11"))) {
/*  318 */       OldageAccountBS.calculatertOldAgeAccount(benefitOncePayCalcDTO.getAaz159(), benefitOncePayCalcDTO.getAae042(), "2");
/*      */     }
/*      */     
/*  321 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/*  322 */     BeanUtil.propertyCopy(benefitOncePayCalcDTO, benefitCalculateDTO);
/*      */     
/*  324 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  325 */     return benefitOncePayBS.calculateBenefit(benefitCalculateDTO);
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
/*      */   public BenefitCalculateDTO calculateBenefitbzd(BenefitOncePayCalcDTO benefitOncePayCalcDTO) throws AppException {
/*  344 */     if ((benefitOncePayCalcDTO.getEac070().equals("2") || benefitOncePayCalcDTO.getEac070().equals("4")) && (
/*  345 */       benefitOncePayCalcDTO.getAae140().equals("10") || benefitOncePayCalcDTO.getAae140().equals("11"))) {
/*  346 */       OldageAccountBS.calculatertOldAgeAccount(benefitOncePayCalcDTO.getAaz159(), benefitOncePayCalcDTO.getAae042(), "2");
/*      */     }
/*      */     
/*  349 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/*  350 */     BeanUtil.propertyCopy(benefitOncePayCalcDTO, benefitCalculateDTO);
/*      */     
/*  352 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  353 */     return benefitOncePayBS.calculateBenefitbzd(benefitCalculateDTO);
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
/*      */   public Long save(BenefitOncePayFormDTO benefitOncePayFormDTO) throws AppException {
/*  367 */     YgDTO ygdto = new YgDTO();
/*  368 */     ygdto.setAaa121("F09");
/*  369 */     ygdto.setAac001((String)benefitOncePayFormDTO.getAac001());
/*  370 */     ygdto.setFunctionid("5a14680b7d4a10815182618a415b841f");
/*  371 */     ygdto.setSyncStatus("I");
/*  372 */     ygdto.setSystemid("003");
/*  373 */     ygdto.setFromdata("0");
/*  374 */     ygdto.setEae024("0");
/*      */     
/*  376 */     YgBS bs = new YgBS();
/*      */ 
/*      */     
/*  379 */     if ("05".equals(benefitOncePayFormDTO.getEac044())) {
/*  380 */       HBSession sess = HBUtil.getHBSession();
/*  381 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140 in ('20','25') and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/*  382 */       queryKc51.setLong("aac001", benefitOncePayFormDTO.getAac001().longValue());
/*  383 */       List<Kc51> kc51List = queryKc51.list();
/*  384 */       if (kc51List.size() > 0) {
/*  385 */         for (Kc51 kc51 : kc51List) {
/*  386 */           kc51.setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  387 */           kc51.setAae013("浜哄憳姝讳骸");
/*  388 */           kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  389 */           kc51.setAae036(HBUtil.getSysdate());
/*  390 */           sess.update(kc51);
/*  391 */           sess.flush();
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  401 */     Long aaz002 = null;
/*  402 */     if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  403 */       aaz002 = BusinessLogBS.initializeBusLog("I10014", "2");
/*      */     } else {
/*  405 */       aaz002 = BusinessLogBS.initializeBusLog("I10009", "2");
/*      */     } 
/*      */ 
/*      */     
/*  409 */     SysCal syscal = new SysCal();
/*      */     
/*  411 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC05");
/*  412 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  421 */     if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06") || 
/*  422 */       benefitOncePayFormDTO.getEac044().equals("11") || benefitOncePayFormDTO.getEac044().equals("12")) {
/*  423 */       BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  424 */       BeanUtil.propertyCopy(benefitOncePayFormDTO, benefitChangeDTO);
/*  425 */       benefitChangeDTO.setAaz002(aaz002);
/*  426 */       benefitChangeDTO.setAaz308(aaz308);
/*  427 */       benefitChangeDTO.setAae002(syscal.getPyym());
/*  428 */       benefitChangeDTO.setEae003(benefitOncePayFormDTO.getAae140());
/*  429 */       benefitChangeDTO.setEac059("1003");
/*  430 */       if (benefitOncePayFormDTO.getEac044().equals("05")) {
/*  431 */         benefitChangeDTO.setEac060("100301");
/*  432 */       } else if (benefitOncePayFormDTO.getEac044().equals("06")) {
/*  433 */         benefitChangeDTO.setEac060("100302");
/*  434 */       } else if (benefitOncePayFormDTO.getEac044().equals("12")) {
/*  435 */         benefitChangeDTO.setEac060("100303");
/*      */       } else {
/*  437 */         benefitChangeDTO.setEac060("100304");
/*      */       } 
/*  439 */       benefitChangeDTO.setEac061(benefitOncePayFormDTO.getAae042());
/*  440 */       benefitOncePayBS.setBenefitChangeDTO(benefitChangeDTO);
/*      */     } 
/*      */     
/*  443 */     BenefitOncePaySaveDTO benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/*  444 */     benefitOncePaySaveDTO.setAaz002(aaz002);
/*  445 */     benefitOncePaySaveDTO.setAaz308(aaz308);
/*  446 */     benefitOncePaySaveDTO.setAae002(syscal.getPyym());
/*  447 */     CopyIgnoreProperty.copy(benefitOncePayFormDTO, benefitOncePaySaveDTO);
/*  448 */     benefitOncePaySaveDTO.setEic014(benefitOncePayFormDTO.getEic300());
/*      */     
/*  450 */     benefitOncePaySaveDTO.setEae009(new Long(0L));
/*  451 */     benefitOncePayBS.setBenefitOncePaySaveDTO(benefitOncePaySaveDTO);
/*      */ 
/*      */     
/*  454 */     benefitOncePayBS.save();
/*      */     
/*  456 */     if (!benefitOncePayFormDTO.getEac044().equals("06") && 
/*  457 */       !benefitOncePayFormDTO.getEac044().equals("11") && !benefitOncePayFormDTO.getEac044().equals("12")) {
/*      */       
/*  459 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*      */       
/*  461 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*      */       
/*  463 */       BenefitItemDTO benefitItemDTO = null;
/*  464 */       OnceBenefitItemDTO onceBenefitItemDTO = null;
/*      */ 
/*      */       
/*  467 */       if (benefitOncePayFormDTO.getAic249().doubleValue() != 0.0D) {
/*  468 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  469 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  470 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/*  471 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  472 */             onceBenefitItemDTO.setAaa036("111330");
/*  473 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  474 */             onceBenefitItemDTO.setAaa036("131930");
/*  475 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  476 */             onceBenefitItemDTO.setAaa036("161930");
/*      */           } else {
/*  478 */             onceBenefitItemDTO.setAaa036("101930");
/*      */           }
/*      */         
/*  481 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  482 */           onceBenefitItemDTO.setAaa036("111330");
/*  483 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  484 */           onceBenefitItemDTO.setAaa036("131930");
/*  485 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  486 */           onceBenefitItemDTO.setAaa036("161930");
/*      */         } else {
/*  488 */           onceBenefitItemDTO.setAaa036("109010");
/*      */         } 
/*      */         
/*  491 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  492 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  493 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic249());
/*  494 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  495 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  496 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  497 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic249());
/*  498 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */       
/*  501 */       if (benefitOncePayFormDTO.getAic250().doubleValue() != 0.0D) {
/*  502 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  503 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  504 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/*  505 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  506 */             onceBenefitItemDTO.setAaa036("111340");
/*  507 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  508 */             onceBenefitItemDTO.setAaa036("131930");
/*  509 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  510 */             onceBenefitItemDTO.setAaa036("161930");
/*      */           } else {
/*  512 */             onceBenefitItemDTO.setAaa036("101940");
/*      */           }
/*      */         
/*  515 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  516 */           onceBenefitItemDTO.setAaa036("111340");
/*  517 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  518 */           onceBenefitItemDTO.setAaa036("131930");
/*  519 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  520 */           onceBenefitItemDTO.setAaa036("161930");
/*      */         } else {
/*  522 */           onceBenefitItemDTO.setAaa036("109020");
/*      */         } 
/*      */         
/*  525 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  526 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  527 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic250());
/*  528 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  529 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  530 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  531 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic250());
/*  532 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */       
/*  535 */       if (benefitOncePayFormDTO.getEic007().doubleValue() != 0.0D) {
/*  536 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  537 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  538 */         if (benefitOncePayFormDTO.getEac044().equals("05") || benefitOncePayFormDTO.getEac044().equals("06")) {
/*  539 */           if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  540 */             onceBenefitItemDTO.setAaa036("111320");
/*  541 */           } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  542 */             onceBenefitItemDTO.setAaa036("139030");
/*  543 */           } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  544 */             onceBenefitItemDTO.setAaa036("169030");
/*      */           } else {
/*  546 */             onceBenefitItemDTO.setAaa036("109030");
/*      */           }
/*      */         
/*  549 */         } else if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  550 */           onceBenefitItemDTO.setAaa036("111320");
/*  551 */         } else if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  552 */           onceBenefitItemDTO.setAaa036("139030");
/*  553 */         } else if (benefitOncePayFormDTO.getAae140().equals("16")) {
/*  554 */           onceBenefitItemDTO.setAaa036("169030");
/*      */         } else {
/*  556 */           onceBenefitItemDTO.setAaa036("109031");
/*      */         } 
/*      */         
/*  559 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  560 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  561 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic007());
/*  562 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  563 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  564 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  565 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic007());
/*  566 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */ 
/*      */       
/*  570 */       if (benefitOncePayFormDTO.getEic300().doubleValue() != 0.0D) {
/*  571 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  572 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  573 */         if (benefitOncePayFormDTO.getAae140().equals("11")) {
/*  574 */           onceBenefitItemDTO.setAaa036("119060");
/*      */         } else {
/*  576 */           onceBenefitItemDTO.setAaa036("109060");
/*      */         } 
/*  578 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  579 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  580 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic300());
/*  581 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  582 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  583 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  584 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic300());
/*  585 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */       
/*  588 */       if (benefitOncePayFormDTO.getAic251().doubleValue() != 0.0D) {
/*  589 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  590 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  591 */         onceBenefitItemDTO.setAaa036("111803");
/*  592 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  593 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  594 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getAic251());
/*  595 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  596 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  597 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  598 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getAic251());
/*  599 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */ 
/*      */       
/*  603 */       if (benefitOncePayFormDTO.getEic008().doubleValue() != 0.0D) {
/*  604 */         onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  605 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  606 */         if (benefitOncePayFormDTO.getAae140().equals("13")) {
/*  607 */           onceBenefitItemDTO.setAaa036("139805");
/*      */         } else {
/*  609 */           onceBenefitItemDTO.setAaa036("109805");
/*      */         } 
/*  611 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  612 */         onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  613 */         onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic008());
/*  614 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  615 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  616 */         onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  617 */         onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic008());
/*  618 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */       
/*  621 */       if (benefitOncePayFormDTO.getEic015().doubleValue() != 0.0D) {
/*  622 */         if (benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  623 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  624 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  625 */           onceBenefitItemDTO.setAaa036("131920");
/*  626 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  627 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  628 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/*  629 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  630 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  631 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  632 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/*  633 */           onceBenefitList.add(onceBenefitItemDTO);
/*  634 */         } else if (benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  635 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  636 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  637 */           onceBenefitItemDTO.setAaa036("161920");
/*  638 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  639 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  640 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/*  641 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  642 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  643 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  644 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/*  645 */           onceBenefitList.add(onceBenefitItemDTO);
/*  646 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("30")) {
/*  647 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  648 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  649 */           onceBenefitItemDTO.setAaa036("101920");
/*  650 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  651 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  652 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/*  653 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  654 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  655 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  656 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/*  657 */           onceBenefitList.add(onceBenefitItemDTO);
/*  658 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && benefitOncePayFormDTO.getAic161().equals("10")) {
/*  659 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  660 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  661 */           onceBenefitItemDTO.setAaa036("101922");
/*  662 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  663 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  664 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/*  665 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  666 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  667 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  668 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/*  669 */           onceBenefitList.add(onceBenefitItemDTO);
/*  670 */         } else if (benefitOncePaySaveDTO.getAae140().equals("10") && !benefitOncePayFormDTO.getAic161().equals("10") && !benefitOncePayFormDTO.getAic161().equals("30")) {
/*  671 */           onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  672 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  673 */           onceBenefitItemDTO.setAaa036("101921");
/*  674 */           benefitItemDTO = BenefitPayBS.getFixBenefitItem(onceBenefitItemDTO.getAaa036());
/*  675 */           onceBenefitItemDTO.setAaa037(benefitItemDTO.getAaa037());
/*  676 */           onceBenefitItemDTO.setAae019(benefitOncePayFormDTO.getEic015());
/*  677 */           onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  678 */           onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  679 */           onceBenefitItemDTO.setEac062(Long.valueOf(1L));
/*  680 */           onceBenefitItemDTO.setEac063(benefitOncePayFormDTO.getEic015());
/*  681 */           onceBenefitList.add(onceBenefitItemDTO);
/*      */         } else {
/*  683 */           List<BenefitItemDTO> items = benefitOncePayBS.queryAnnuitiesItems(benefitOncePayFormDTO.getAac001(), benefitOncePayFormDTO.getAae140(), 
/*  684 */               benefitOncePayFormDTO.getAae042());
/*      */           
/*  686 */           for (int i = 0; i < items.size(); i++) {
/*  687 */             OnceBenefitItemDTO onceBenefitItemDTO_old = new OnceBenefitItemDTO();
/*  688 */             onceBenefitItemDTO_old.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  689 */             onceBenefitItemDTO_old.setAaa036(((BenefitItemDTO)items.get(i)).getAaa036());
/*  690 */             benefitItemDTO = BenefitPayBS.getFixBenefitItem(((BenefitItemDTO)items.get(i)).getAaa036());
/*  691 */             onceBenefitItemDTO_old.setAaa037(benefitItemDTO.getAaa037());
/*  692 */             onceBenefitItemDTO_old.setAae019(new Double(0.0D));
/*  693 */             onceBenefitItemDTO_old.setAae041(new Long(DateUtil.addMonths(benefitOncePayFormDTO.getAae042().intValue(), 1)));
/*  694 */             onceBenefitItemDTO_old.setAae042(Long.valueOf(Long.parseLong(((BenefitItemDTO)items.get(i)).getAaa037())));
/*  695 */             onceBenefitItemDTO_old.setEac062(new Long(0L));
/*  696 */             onceBenefitItemDTO_old.setEac063(new Double(0.0D));
/*  697 */             onceBenefitList.add(onceBenefitItemDTO_old);
/*      */           } 
/*      */         } 
/*      */       }
/*      */       
/*  702 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*  703 */       onceBenefitEventBS.setItems(onceBenefitList);
/*      */       
/*  705 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  706 */       BeanUtil.propertyCopy(benefitOncePaySaveDTO, onceBenefitDTO);
/*  707 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  708 */       onceBenefitDTO.setEae003(benefitOncePaySaveDTO.getAae140());
/*  709 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*  710 */       onceBenefitEventBS.save();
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
/*  745 */     AuditManager.addAudit(aaz002);
/*  746 */     System.out.println(aaz002);
/*      */     
/*  748 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP"))
/*      */     {
/*  750 */       if (benefitOncePayFormDTO.getFlag2() != null && benefitOncePayFormDTO.getFlag2().equals("1")) {
/*      */ 
/*      */ 
/*      */         
/*  754 */         PrintManager.addBillPrint("JX02010250", "", "YWRZID " + aaz002, false, 1);
/*  755 */         PrintManager.addBillPrint("JX02010251", "", "YWRZID " + aaz002, false, 2);
/*  756 */         PrintManager.addBillPrint("JX02010252", "", "YWRZID " + aaz002, false, 3);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  761 */         PrintManager.addBillPrint("JX02010250", "", "YWRZID " + aaz002, false, 1);
/*  762 */         PrintManager.addBillPrint("JX02010251", "", "YWRZID " + aaz002, false, 2);
/*  763 */         PrintManager.addBillPrint("JX02010252", "", "YWRZID " + aaz002, false, 3);
/*      */       } 
/*      */     }
/*  766 */     if (benefitOncePayFormDTO.getAae145().trim().equals("21") && benefitOncePayFormDTO.getEac044().equals("05") && benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_GOV")) {
/*      */ 
/*      */       
/*  769 */       PrintManager.addBillPrint("JX02010037", "", "YWRZID " + aaz002, false, 1);
/*  770 */       PrintManager.addBillPrint("JX02010038", "", "YWRZID " + aaz002, false, 2);
/*  771 */       PrintManager.addBillPrint("JX02010039", "", "YWRZID " + aaz002, false, 3);
/*      */     } 
/*      */ 
/*      */     
/*  775 */     if (benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP_ONCEPAY")) {
/*  776 */       PrintManager.addBillPrint("JX01051601", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/*  777 */       PrintManager.addBillPrint("JX01051602", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/*  778 */       PrintManager.addBillPrint("JX01051603", "", " AAC001 " + benefitOncePayFormDTO.getAac001() + " GRCBID " + benefitOncePayFormDTO.getAaz159(), true, 1);
/*      */     } 
/*      */     
/*  781 */     BankAccountInfoBS.setInsureStateIsTerminate1(benefitOncePaySaveDTO.getAac001(), benefitOncePaySaveDTO.getAaz308(), benefitOncePaySaveDTO.getAaz002());
/*      */     try {
/*  783 */       MedicalCommonBS.getChangeQualification(
/*  784 */           String.valueOf(benefitOncePaySaveDTO.getAac001()), "4", "0", "0", 
/*  785 */           "0", "0", HBUtil.getSysdate(), 
/*  786 */           SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*  787 */     } catch (Exception e) {
/*  788 */       if (e instanceof AppException) {
/*  789 */         throw (AppException)e;
/*      */       }
/*  791 */       throw new AppException("鍖讳繚寰呴亣缁堟澶辫触!", e);
/*      */     } 
/*  793 */     if (benefitOncePayFormDTO.getParam1().equals("RTTRMT_CALC_CORP")) {
/*  794 */       Yg90 yg90 = new Yg90();
/*  795 */       yg90.setAaz002(aaz002);
/*  796 */       yg90.setFunctionidsb("F09");
/*  797 */       yg90.setFunctionidbl("5a14680b7d4a10815182618a415b841f");
/*  798 */       yg90.setFunctionidbj("424911c5656b6ce920bbcbd865d675fa");
/*  799 */       yg90.setFunctionidsl("F0901");
/*  800 */       HBSession sess = HBUtil.getHBSession();
/*  801 */       sess.save(yg90);
/*      */       
/*      */       try {
/*  804 */         bs.jfjlbanli(ygdto);
/*  805 */       } catch (Exception e) {
/*  806 */         throw new AppException(e.getMessage());
/*      */       } 
/*      */     } 
/*      */     
/*  810 */     return aaz002;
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
/*      */   public void audit(Long aaz002) throws AppException {
/*  823 */     YgDTO ygdto = new YgDTO();
/*  824 */     ygdto.setAaa121("F09");
/*      */     
/*  826 */     ygdto.setFunctionid("424911c5656b6ce920bbcbd865d675fa");
/*  827 */     ygdto.setSyncStatus("I");
/*  828 */     ygdto.setSystemid("003");
/*  829 */     ygdto.setFromdata("0");
/*  830 */     ygdto.setEae024("0");
/*  831 */     YgBS ygbs = new YgBS();
/*      */ 
/*      */     
/*  834 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, ygdto));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  897 */     HBSession sess = HBUtil.getHBSession();
/*  898 */     List<Yg90> li_yg90 = sess.createQuery("from Yg90 where aaz002=" + aaz002).list();
/*      */     
/*  900 */     if (li_yg90.size() > 0) {
/*      */       
/*      */       try {
/*  903 */         ygbs.jfjlbanjie(ygdto);
/*  904 */         Thread.sleep(2000L);
/*  905 */         ygdto.setFunctionid("F0902");
/*  906 */         ygdto.setAaa121("F0902");
/*  907 */         ygbs.jfjlzhixing(ygdto);
/*  908 */       } catch (Exception e) {
/*  909 */         throw new AppException(e.getMessage());
/*      */       } 
/*      */     }
/*  912 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*  913 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkUnemploy(Long aac001) throws AppException {
/*  924 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/*  925 */     return benefitOncePayBS.checkUnemploy(aac001);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/*  936 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac94", "A20043").booleanValue()) {
/*  937 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*      */     }
/*  939 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/*  940 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out2").booleanValue()) {
/*  941 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*      */     }
/*  943 */     PersonPublicBS bs = new PersonPublicBS();
/*  944 */     return bs.getInsureEventInfoFromAc05_2(aac001);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  955 */     PersonPublicBS bs = new PersonPublicBS();
/*  956 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  957 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*      */ 
/*      */     
/*  960 */     Long aaz159 = null;
/*  961 */     HBSession sess = HBUtil.getHBSession();
/*  962 */     CommonQueryBS query = new CommonQueryBS();
/*  963 */     query.setConnection(sess.connection());
/*  964 */     query.setQuerySQL("select * from V_Ac02 a where a.aac001=" + aac001 + "  and a.aae140 ='20'  ");
/*  965 */     Vector<?> vector = query.query();
/*  966 */     Iterator<?> iterator = vector.iterator();
/*  967 */     List<Ac02> ac02Lst = new ArrayList<Ac02>();
/*  968 */     while (iterator.hasNext()) {
/*      */       
/*  970 */       HashMap tmp = (HashMap)iterator.next();
/*  971 */       Ac02 ac02 = new Ac02();
/*  972 */       CopyIgnoreProperty.copyHashMap(tmp, ac02);
/*  973 */       ac02Lst.add(ac02);
/*      */     } 
/*  975 */     if (ac02Lst.size() > 0) {
/*  976 */       aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/*      */     }
/*      */ 
/*      */     
/*  980 */     List<KeyAndValueDTO> keyLst1 = new ArrayList<KeyAndValueDTO>();
/*  981 */     List<KeyAndValueDTO> keyLst2 = new ArrayList<KeyAndValueDTO>();
/*  982 */     List<KeyAndValueDTO> keyLst3 = new ArrayList<KeyAndValueDTO>();
/*  983 */     if (aaz159 != null) {
/*  984 */       keyLst1 = bs.getAae140KeyAndValueOther(aaz159);
/*      */     }
/*  986 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/*  987 */     if (aaz159 != null) {
/*  988 */       keyLst2 = bs.getAae140KeyAndValueOther(aaz159);
/*      */     }
/*  990 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/*  991 */     if (aaz159 != null) {
/*  992 */       keyLst3 = bs.getAae140KeyAndValueOther(aaz159);
/*      */     }
/*  994 */     if (keyLst1.size() > 0) {
/*  995 */       KeyAndValueDTO dto = keyLst1.get(0);
/*  996 */       keyLst.add(dto);
/*      */     } 
/*  998 */     if (keyLst2.size() > 0) {
/*  999 */       KeyAndValueDTO dto = keyLst2.get(0);
/* 1000 */       keyLst.add(dto);
/*      */     } 
/* 1002 */     if (keyLst3.size() > 0) {
/* 1003 */       KeyAndValueDTO dto = keyLst3.get(0);
/* 1004 */       keyLst.add(dto);
/*      */     } 
/* 1006 */     return keyLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 1017 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*      */     
/* 1019 */     String aac008 = null;
/* 1020 */     String aac031 = null;
/* 1021 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, aac008, aac031, aae140);
/* 1022 */     Long aaz159 = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1031 */     if (lst.size() > 0) {
/* 1032 */       aaz159 = ((ArchiveregDTO.ArchiveInsurePara)lst.get(0)).getAaz159();
/*      */     } else {
/* 1034 */       aaz159 = Long.valueOf(0L);
/*      */     } 
/* 1036 */     return aaz159;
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
/*      */   public MedCollectApplyDTO computeMedAccount(Long aac001, String eae020, Double aae241) throws Exception, AppException {
/* 1049 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, eae020);
/* 1050 */     Double principal_d = (Double)hp.get("principal_d");
/* 1051 */     Double principal_l = (Double)hp.get("principal_l");
/* 1052 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 1053 */     Double interest = (Double)hp.get("interest");
/* 1054 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 1055 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 1056 */     medDto.setAae019(principal);
/* 1057 */     medDto.setAae239(interest);
/* 1058 */     money = Double.valueOf(Arith.sub(money.doubleValue(), aae241.doubleValue()));
/* 1059 */     medDto.setMoney(money);
/* 1060 */     return medDto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitOncePayDTO takeBindingBankCard(String aae135) throws AppException {
/* 1070 */     BenefitOncePayBS bs = new BenefitOncePayBS();
/* 1071 */     return bs.takeBindingBankCard(aae135);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepay\BenefitOncePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
