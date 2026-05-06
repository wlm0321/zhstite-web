/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessfundcalc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessFundCalcEventBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandLessFundSeeDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandlessFundCalcDTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.EACDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class LandlessFundCalcVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<LandlessInsureRegDTO> getPersonInfo(Long aac001, Long aaz001, String aae140, Long aae030) throws AppException {
/*  43 */     List<LandlessInsureRegDTO> list = (new LandlessFundCalcEventBS()).getPersonInfo(aac001, aaz001, aae140, aae030);
/*  44 */     if (list == null || list.isEmpty()) {
/*  45 */       throw new AppException("鏈弬鍔犳闄╃鎴栬€呰寰佸湴闄╃宸茬粡缂磋繃涓€娆′簡锛?);
/*     */     }
/*  47 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  48 */     for (int i = 0; i < list.size(); i++) {
/*  49 */       PeopertyDTO dto = bs.getPeopertyDTO1(Long.valueOf(((LandlessInsureRegDTO)list.get(i)).getAac001().longValue()));
/*  50 */       ((LandlessInsureRegDTO)list.get(i)).setEaa082(dto.getEaa082());
/*  51 */       ((LandlessInsureRegDTO)list.get(i)).setEaa083(dto.getEaa083());
/*     */     } 
/*  53 */     return list;
/*     */   }
/*     */   
/*     */   public EACDTO save(LandlessFundCalcDTO FundCalcDTO) throws AppException {
/*  57 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  58 */     logDto.setAaa121(FundCalcDTO.getAaa121());
/*  59 */     Long aaz002 = null;
/*     */     try {
/*  61 */       aaz002 = BusinessLogBS.initializeBusLog(FundCalcDTO.getAaa121(), "1");
/*  62 */     } catch (Exception e) {
/*  63 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  65 */     FundCalcDTO.setAaz002(aaz002);
/*  66 */     LandlessFundCalcEventBS bs = new LandlessFundCalcEventBS();
/*  67 */     bs.save(FundCalcDTO);
/*  68 */     EACDTO aa = new EACDTO();
/*     */     
/*  70 */     audit(aaz002);
/*  71 */     aa.setAaz002(aaz002);
/*  72 */     aa.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/*  73 */     return aa;
/*     */   }
/*     */   public Long getAaz002() {
/*  76 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  80 */     LandlessFundCalcEventBS bs = new LandlessFundCalcEventBS();
/*  81 */     HBSession session = HBUtil.getHBSession();
/*  82 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  83 */     query.setLong("aaz002", aaz002.longValue());
/*  84 */     List<Aa50> listAa50 = query.list();
/*  85 */     if (listAa50.size() <= 0) {
/*  86 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  88 */     for (int i = 0; i < listAa50.size(); i++) {
/*  89 */       Aa50 aa50 = listAa50.get(i);
/*  90 */       if ("AC63".equalsIgnoreCase(aa50.getAaz309())) {
/*  91 */         bs.audit(aa50);
/*     */       }
/*     */     } 
/*  94 */     this.aaz002 = aaz002;
/*     */ 
/*     */     
/*  97 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*  98 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAc43Aae140(Long aac001, String aae140) throws AppException {
/* 108 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 109 */     List<Ac43InfoDTO> ac43Lst = bs.checkAc43Aae140(aac001, aae140);
/* 110 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/* 111 */       return true;
/*     */     }
/* 113 */     return false;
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
/*     */   public CollectRuleDTO getAaz289(Long aaz289) throws AppException {
/* 125 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 126 */     SysCal syscal = new SysCal();
/* 127 */     Long aae035 = syscal.getOpym();
/* 128 */     CollectRuleDTO dto = bs.getAic020ByPayBaseControl(aaz289, aae035);
/* 129 */     return dto;
/*     */   }
/*     */   
/*     */   public List<Long> findAaz289() throws AppException {
/* 133 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 134 */     List<Aa05> aa05Lst = bs.getAaz289too("13");
/* 135 */     List<Long> list = new ArrayList<Long>();
/* 136 */     for (int i = 0; i < aa05Lst.size(); i++) {
/* 137 */       Long aaz289 = ((Aa05)aa05Lst.get(i)).getAaz289();
/* 138 */       list.add(aaz289);
/*     */     } 
/* 140 */     return list;
/*     */   }
/*     */   
/*     */   public List<LandLessFundSeeDTO> getlandlessCollect(Long aaz002) throws AppException {
/* 144 */     LandlessFundCalcEventBS bs = new LandlessFundCalcEventBS();
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 147 */     query.setLong("aaz002", aaz002.longValue());
/* 148 */     List<Aa50> listAa50 = query.list();
/* 149 */     if (listAa50.size() <= 0) {
/* 150 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 152 */     List<LandLessFundSeeDTO> list = new ArrayList<LandLessFundSeeDTO>();
/* 153 */     for (int i = 0; i < listAa50.size(); i++) {
/* 154 */       Aa50 aa50 = listAa50.get(i);
/* 155 */       if ("AC63".equalsIgnoreCase(aa50.getAaz309())) {
/* 156 */         LandLessFundSeeDTO dto = new LandLessFundSeeDTO();
/* 157 */         dto = bs.load(aa50.getAaz308());
/* 158 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 161 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessfundcalc\LandlessFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
