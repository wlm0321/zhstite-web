/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.aloneinjury;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.aloneinjury.AloneInjuryBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AloneInjuryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  49 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  50 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Value() throws AppException {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     Query query = sess.createQuery("from Aa02 a where a.eaa022='46' order by a.eaa021 asc");
/*  58 */     List<Aa02> aa02Lst = query.list();
/*  59 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/*  69 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  70 */     return bs.checkaaz001(aaz001);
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
/*     */   public List<UnitsInsureDTO> getysUnits(Long aaz001, String aae140) throws AppException {
/*  82 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  83 */     return bs.findUnits(aaz001, aae140);
/*     */   }
/*     */   
/*     */   public void checkAac001(Long aac001) throws AppException {
/*  87 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkesAac001(Long aac001, Long aaz001) throws AppException {
/*  94 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  95 */     bs.checkInjurytwo(aac001, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(UmemploymentInsureDTO vsdto) throws AppException {
/* 105 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 106 */     logDto.setAaa121("A20105");
/* 107 */     Long aaz002 = null;
/*     */     try {
/* 109 */       aaz002 = BusinessLogBS.initializeBusLog("A20105", "1");
/* 110 */     } catch (Exception e) {
/* 111 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 113 */     vsdto.setAaz002(aaz002);
/* 114 */     AloneInjuryBS bs = new AloneInjuryBS();
/* 115 */     bs.save(vsdto);
/* 116 */     AuditManager.addAudit(aaz002);
/* 117 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 133 */     HBSession session = HBUtil.getHBSession();
/* 134 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 135 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 136 */     query.setLong("aaz002", aaz002.longValue());
/* 137 */     List<Aa50> listAa50 = query.list();
/* 138 */     if (listAa50.size() <= 0) {
/* 139 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 141 */     for (int i = 0; i < listAa50.size(); i++) {
/* 142 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 144 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 145 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 146 */         Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001=:aac001 and a.aae140='30'");
/* 147 */         query_ac02.setLong("aac001", ac21.getAac001().longValue());
/* 148 */         if (query_ac02.list().size() > 0) {
/* 149 */           Ac02 ac02old = query_ac02.list().get(0);
/* 150 */           session.delete(ac02old);
/* 151 */           session.flush();
/*     */         } 
/*     */ 
/*     */         
/* 155 */         Ac02 ac02 = new Ac02();
/* 156 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 157 */         ac02.setEaz132("1");
/* 158 */         ac02.setEac070("0");
/* 159 */         ac02.setAac008("1");
/* 160 */         session.save(ac02);
/* 161 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 162 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 163 */         Query query_ac20 = session.createQuery(" from Ac20 a where a.aaz159=:aaz159 and a.aac031<>'1' and a.aae140='30'");
/* 164 */         query_ac20.setLong("aaz159", ac22.getAaz159().longValue());
/* 165 */         List<Ac20> ac20Lst = query_ac20.list();
/* 166 */         String eaz132 = "1";
/* 167 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 168 */           Ea31 ea31 = new Ea31();
/* 169 */           CopyEventBeanExtends.copy(ac20Lst.get(0), ea31);
/* 170 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_Eac123")));
/* 171 */           ea31.setAae031(ac22.getAae030());
/* 172 */           eaz132 = "2";
/* 173 */           ea31.setEaz132(eaz132);
/* 174 */           ea31.setAac031("3");
/* 175 */           session.save(ea31);
/* 176 */           Ac20 ac20old = ac20Lst.get(0);
/* 177 */           session.delete(ac20old);
/* 178 */           session.flush();
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 184 */         Ac20 ac20 = new Ac20();
/* 185 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 186 */         ac20.setEaz132(eaz132);
/* 187 */         ac20.setAac031("1");
/* 188 */         session.save(ac20);
/* 189 */         session.flush();
/*     */         
/* 191 */         SysCal syscal = new SysCal();
/* 192 */         DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 193 */         Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 194 */         SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 195 */         ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 196 */         PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(ac20.getAac001(), ac20.getAaz001());
/* 197 */         if (propertydto.getEab014().equals("0") && 
/* 198 */           ac20.getAae140().equals("30") && (
/* 199 */           ac20.getAae030().longValue() < maxmonth.longValue() || ac20.getAae030().longValue() == maxmonth.longValue())) {
/*     */           
/* 201 */           scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */           
/* 205 */           scdto.setAaa115("8");
/* 206 */           scdto.setAab033("2");
/* 207 */           scdto.setAaa121("A20065");
/* 208 */           if (propertydto.getEab014().equals("0")) {
/* 209 */             scdto.setEaz133("1");
/*     */           } else {
/* 211 */             scdto.setEaz133("2");
/*     */           } 
/* 213 */           scdto.setSno(aaz002);
/* 214 */           scdto.setParameters(ac20.getAaz159(), ac20.getAaz157(), ac20.getAaz001(), ac20.getAac001(), propertydto.getAac003(), ac20.getAae140(), ac20.getEzd001(), ac20.getAic020().doubleValue(), ac20.getAic020().doubleValue(), "7", ac20.getAae030(), maxmonth);
/*     */         } 
/*     */ 
/*     */         
/* 218 */         dcbs.save(aaz002, scdto);
/* 219 */         List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 224 */       else if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 225 */         sxbs.load(aa50.getAaz308());
/* 226 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 231 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\aloneinjury\AloneInjuryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
