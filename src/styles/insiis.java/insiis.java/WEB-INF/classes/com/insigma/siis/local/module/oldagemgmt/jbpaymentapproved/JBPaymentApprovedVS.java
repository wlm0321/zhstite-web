/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac65DTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessFundCalcEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBPaymentApprovedBS;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandLessFundSeeDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBPaymentApprovedVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<JBPaymentApprovedDTO> getPersonInfo(Long aac001, Long aaz001, String aae140, Long aae030) throws AppException {
/*  61 */     List<JBPaymentApprovedDTO> list = (new JBPaymentApprovedBS()).getPersonInfo(aac001, aaz001, aae140, aae030);
/*  62 */     if (list == null || list.isEmpty()) {
/*  63 */       throw new AppException("鏈弬鍔犳闄╃鎴栬€呮闄╃宸茬粡缂磋繃涓€娆′簡锛?);
/*     */     }
/*  65 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  66 */     for (int i = 0; i < list.size(); i++) {
/*  67 */       PeopertyDTO peopertyDTO = bs.getPeopertyDTO1(Long.valueOf(((JBPaymentApprovedDTO)list.get(i)).getAac001().longValue()));
/*     */     }
/*     */     
/*  70 */     return list;
/*     */   }
/*     */   
/*     */   public List<Ac65DTO> save(JBPaymentApprovedDTO FundCalcDTO) throws AppException {
/*  74 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  75 */     logDto.setAaa121(FundCalcDTO.getAaa121());
/*  76 */     Long aaz002 = null;
/*     */     try {
/*  78 */       aaz002 = BusinessLogBS.initializeBusLog(FundCalcDTO.getAaa121(), "1");
/*  79 */     } catch (Exception e) {
/*  80 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  82 */     FundCalcDTO.setAaz002(aaz002);
/*  83 */     JBPaymentApprovedBS bs = new JBPaymentApprovedBS();
/*  84 */     bs.save(FundCalcDTO);
/*     */     
/*  86 */     List<Ac65DTO> list = FundCalcDTO.getGridDataList();
/*  87 */     for (int i = 0; i < list.size(); i++) {
/*  88 */       Ac65DTO dto = list.get(i);
/*  89 */       Long aac001 = dto.getAac001();
/*  90 */       dto.setFlag(check(aac001));
/*     */     } 
/*     */ 
/*     */     
/*  94 */     AuditManager.addAudit(aaz002);
/*  95 */     audit(aaz002);
/*  96 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   private String check(Long aac001) {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     Query query = sess.createQuery("from  Ac02 where aac001 = :aac001 and aae140 in ('10', '11') and aac008 = '1'");
/* 103 */     Query query1 = sess.createQuery("from  Ac02 where aac001 = :aac001 and aae140 ='12' and aac008 = '1'");
/* 104 */     query.setLong("aac001", aac001.longValue());
/* 105 */     query1.setLong("aac001", aac001.longValue());
/* 106 */     List<Ac02> list = query.list();
/* 107 */     List<Ac02> list1 = query1.list();
/*     */     
/* 109 */     if (list != null && !list.isEmpty() && list1 != null && !list1.isEmpty()) {
/* 110 */       return "1";
/*     */     }
/* 112 */     return "0";
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getAaz002() {
/* 117 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     SysCal syscal = new SysCal();
/* 125 */     CallableStatement proc = null;
/* 126 */     String msg = "";
/* 127 */     sess.flush();
/*     */ 
/*     */     
/*     */     try {
/* 131 */       proc = sess
/* 132 */         .connection()
/* 133 */         .prepareCall(
/* 134 */           "{ call SBP_FUNDCOLLECT.p_Residentoldcollect(?,?,?,?,?,?)}");
/* 135 */       proc.setLong(1, aaz002.longValue());
/* 136 */       proc.setString(2, "A20080");
/* 137 */       proc.setLong(3, syscal.getOpym().longValue());
/* 138 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 139 */       proc.registerOutParameter(5, 4);
/* 140 */       proc.registerOutParameter(6, 12);
/* 141 */       proc.execute();
/* 142 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 143 */       msg = proc.getString(6);
/* 144 */       if (ret.intValue() == -1) {
/* 145 */         throw new AppException(msg);
/*     */       }
/* 147 */       sess.flush();
/* 148 */     } catch (Exception e) {
/* 149 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/* 152 */         if (proc != null)
/* 153 */           proc.close(); 
/* 154 */       } catch (SQLException ex) {
/* 155 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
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
/*     */   public boolean checkAc43Aae140(Long aac001, String aae140) throws AppException {
/* 294 */     JBPaymentApprovedBS bs = new JBPaymentApprovedBS();
/* 295 */     List<Ac43InfoDTO> ac43Lst = bs.checkAc43Aae140(aac001, aae140);
/* 296 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 297 */       return true;
/*     */     }
/* 299 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int PcheckAc43Aae140(Long aac001, String aae140) throws AppException {
/* 309 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 310 */     return bs.findinsurecheck(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CollectRuleDTO getAaz289(Long aaz289) throws AppException {
/* 321 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 322 */     SysCal syscal = new SysCal();
/* 323 */     Long aae035 = syscal.getOpym();
/* 324 */     CollectRuleDTO dto = bs.getAic020ByPayBaseControl(aaz289, aae035);
/* 325 */     return dto;
/*     */   }
/*     */   
/*     */   public List<Long> findAaz289() throws AppException {
/* 329 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 330 */     List<Aa05> aa05Lst = bs.getAaz289too("13");
/* 331 */     List<Long> list = new ArrayList<Long>();
/* 332 */     for (int i = 0; i < aa05Lst.size(); i++) {
/* 333 */       Long aaz289 = ((Aa05)aa05Lst.get(i)).getAaz289();
/* 334 */       list.add(aaz289);
/*     */     } 
/* 336 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<LandLessFundSeeDTO> getlandlessCollect(Long aaz002) throws AppException {
/* 341 */     LandlessFundCalcEventBS bs = new LandlessFundCalcEventBS();
/* 342 */     HBSession session = HBUtil.getHBSession();
/* 343 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 344 */     query.setLong("aaz002", aaz002.longValue());
/* 345 */     List<Aa50> listAa50 = query.list();
/* 346 */     if (listAa50.size() <= 0) {
/* 347 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 349 */     List<LandLessFundSeeDTO> list = new ArrayList<LandLessFundSeeDTO>();
/* 350 */     for (int i = 0; i < listAa50.size(); i++) {
/* 351 */       Aa50 aa50 = listAa50.get(i);
/* 352 */       if ("AC63".equalsIgnoreCase(aa50.getAaz309())) {
/* 353 */         LandLessFundSeeDTO dto = new LandLessFundSeeDTO();
/* 354 */         dto = bs.load(aa50.getAaz308());
/* 355 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 358 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbpaymentapproved\JBPaymentApprovedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
