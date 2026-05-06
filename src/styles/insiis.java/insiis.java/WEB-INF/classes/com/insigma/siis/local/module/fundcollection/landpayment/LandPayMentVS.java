/*     */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentBS;
/*     */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.FourParameter;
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
/*     */ 
/*     */ 
/*     */ public class LandPayMentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public String nongbao(Long aac001) {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     List<Ac60> li_ac60 = sess.createQuery("from Ac60 where eae003='14' and aac001=" + aac001).list();
/*  53 */     String tip = "";
/*  54 */     if (li_ac60.size() > 0) {
/*  55 */       if (((Ac60)li_ac60.get(0)).getAae116().equals("0")) {
/*  56 */         tip = "璇ヤ汉鍛樺瓨鍦ㄦ甯稿啘淇濆緟閬?;
/*     */       }
/*  58 */       if (((Ac60)li_ac60.get(0)).getAae116().equals("1")) {
/*  59 */         tip = "璇ヤ汉鍛樺瓨鍦ㄥ啘淇濆緟閬囨殏鍋?;
/*     */       }
/*  61 */       if (((Ac60)li_ac60.get(0)).getAae116().equals("2")) {
/*  62 */         tip = "璇ヤ汉鍛樺瓨鍦ㄥ啘淇濆緟閬囩粓姝?;
/*     */       }
/*     */     } 
/*  65 */     return tip;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001Ac45(Long aac001) throws AppException {
/*  71 */     LandPayMentBS bs = new LandPayMentBS();
/*  72 */     return bs.checkAac001Ac45(aac001);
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
/*     */   public boolean checkAaz001(Long aac001) throws AppException {
/* 118 */     Query query = HBUtil.getHBSession().createQuery(
/* 119 */         "from Ac20 a where   a.aac001=:aac001 and a.aaz001 in (10101,10102,10116,10118) and a.aae140='13'");
/* 120 */     query.setLong("aac001", aac001.longValue());
/* 121 */     List<Ac20> ac20Lst = query.list();
/* 122 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 123 */       return true;
/*     */     }
/* 125 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<MedicareBackDTO> checkPersonInsureInfo(Long aac001, String aaa121, Double aaa122, Double aic020, Long aae002, Long aae001) throws AppException {
/* 136 */     List<MedicareBackDTO> list = new ArrayList<MedicareBackDTO>();
/* 137 */     MedicareBackDTO dto = new MedicareBackDTO();
/* 138 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 139 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/* 140 */     PersonnelShuXingDTO dto1 = bs.getPersonnelShuXing(aac001);
/* 141 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/*     */     
/* 143 */     String aac004 = null;
/* 144 */     Long aac006 = null;
/* 145 */     aac006 = Long.valueOf(dto1.getAac006());
/* 146 */     aac004 = dto1.getAac004();
/* 147 */     List<Ac02> ac02Lst = bs.findAc02(aac001, "10");
/* 148 */     Long sum = Long.valueOf(0L);
/* 149 */     Long aic003 = Long.valueOf(0L);
/* 150 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 151 */       Long aaz159 = ((Ac02)ac02Lst.get(0)).getAaz159();
/* 152 */       List<Ic10> ic10lst = bs.getAic162two(aac001);
/* 153 */       if (ic10lst != null && !ic10lst.isEmpty()) {
/* 154 */         dto.setAic162(Long.valueOf(DateUtil.dateToCompactString(((Ic10)ic10lst.get(0)).getAic162())));
/*     */         
/* 156 */         sum = Long.valueOf(180L);
/* 157 */         dto.setEac070("2");
/*     */       } else {
/* 159 */         dto.setAic162(Long.valueOf(0L));
/* 160 */         FourParameter<Long, Long, Long, String> fpdto = pcbs.getPersonPaymentMonthTong(aaz159, "1", "10");
/*     */         
/* 162 */         sum = Long.valueOf(180L);
/* 163 */         dto.setEac070(((Ac02)ac02Lst.get(0)).getEac070());
/*     */       } 
/* 165 */       dto.setAic001(sum);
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
/* 181 */       if (sum.longValue() <= 240L) {
/* 182 */         aic003 = Long.valueOf(240L - sum.longValue());
/*     */       }
/*     */     } else {
/* 185 */       sum = Long.valueOf(180L);
/* 186 */       dto.setAic001(sum);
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
/* 202 */       if (sum.longValue() <= 240L) {
/* 203 */         aic003 = Long.valueOf(240L - sum.longValue());
/*     */       }
/*     */     } 
/*     */     
/* 207 */     boolean flag = bs.checkAac001Aae140(aac001);
/* 208 */     if (flag) {
/* 209 */       dto.setAic003(Long.valueOf(0L));
/* 210 */       dto.setAic011(Double.valueOf(0.0D));
/*     */     } else {
/* 212 */       dto.setAic003(aic003);
/*     */       
/* 214 */       if (aae001.longValue() == 2020L) {
/* 215 */         aaa122 = Double.valueOf(0.038D);
/*     */       } else {
/* 217 */         aaa122 = Double.valueOf(0.041D);
/*     */       } 
/* 219 */       aic020 = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("95", (new SysCal()).getOpym()));
/* 220 */       Double a = Double.valueOf(Arith.mul(aic020.doubleValue(), aaa122.doubleValue()));
/* 221 */       if (a.doubleValue() == 174.195D) {
/* 222 */         a = Double.valueOf(174.2D);
/*     */       }
/*     */ 
/*     */       
/* 226 */       a = Double.valueOf(Arith.round(a.doubleValue(), 2));
/*     */       
/* 228 */       dto.setAic011(Double.valueOf(Arith.mul(a.doubleValue(), aic003.longValue())));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     dto.setAae002(aae002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 245 */     list.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001(Long aac001) throws AppException {
/* 259 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 260 */     List<Ac02> ac02Lst = bs.checkInsureInfotwo(aac001, "12");
/* 261 */     if (ac02Lst != null && !ac02Lst.isEmpty())
/*     */     {
/* 263 */       return true;
/*     */     }
/* 265 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc38Info(Long aac001) throws AppException {
/* 274 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 275 */     return bs.checkAc38Info(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(LandPayMentDTO dto) throws AppException {
/* 285 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 286 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/*     */     try {
/* 289 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 290 */       dto.setAaz002(this.sno);
/* 291 */     } catch (Exception e) {
/* 292 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 294 */     LandPayMentBS bs = new LandPayMentBS();
/*     */ 
/*     */     
/* 297 */     if (dto.getYbbj().equalsIgnoreCase("1")) {
/* 298 */       bs.saveYb(dto.getGridLst().get(0), dto.getAaz002());
/*     */     }
/*     */ 
/*     */     
/* 302 */     AuditManager.addAudit(this.sno);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 307 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 313 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 314 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 315 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\LandPayMentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
