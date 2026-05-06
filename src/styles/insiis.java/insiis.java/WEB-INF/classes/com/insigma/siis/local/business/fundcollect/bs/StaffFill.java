/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BalanceBillBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class StaffFill
/*     */ {
/*     */   public List<Ac45DTO> calculate(SubsequentCollectionDTO dto, SubsequentCollectionCalculateIntFace ifs, boolean flag) throws AppException {
/*  46 */     if (dto.getList().size() < 1)
/*  47 */       return null; 
/*  48 */     HBSession session = HBUtil.getHBSession();
/*  49 */     for (int i = 0; i < dto.getList().size(); i++) {
/*  50 */       ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).setAab033(dto.getAab033());
/*  51 */       if (ifs.getNoSubsequentCollectionInsurance().contains(((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) {
/*  52 */         throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) + "涓嶈兘缂磋垂锛?);
/*     */       }
/*     */     } 
/*  55 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/*  56 */     DeferredParaBS bs = new DeferredParaBS();
/*  57 */     List<Aa51DTO> list_aa51 = new ArrayList<Aa51DTO>();
/*  58 */     Ac01 ac01 = null;
/*  59 */     Long aaa054 = new Long(0L);
/*  60 */     for (int j = 0; j < dto.getList().size(); j++) {
/*  61 */       isRepeatPayment(dto.getList().get(j));
/*  62 */       ifs.checkBegin(((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140());
/*  63 */       list_aa51.clear();
/*  64 */       Query query = session.createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/*  65 */       query.setLong("aaz159", ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159().longValue());
/*  66 */       if (((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140().startsWith("2")) {
/*  67 */         ac01 = query.list().get(0);
/*  68 */         aaa054 = Long.valueOf(String.valueOf((int)Arith.div(DateUtil.monthsBetween_D(DateUtil.sysDateToNum(), ac01.getAac006()), 12.0D)));
/*     */       } 
/*  70 */       list_aa51 = bs.get_DeferredPara(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAic020(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaa048(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), aaa054, flag);
/*  71 */       if (flag) {
/*  72 */         list.addAll(calculate(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAac001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*     */       } else {
/*  74 */         list.addAll(calculate(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     return list;
/*     */   }
/*     */   
/*     */   public List<Ac45DTO> calculate(String aaa121, Long aaz157, Long aaz159, Long aaz001, Long aac001, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/*  82 */     if (lst == null || lst.size() < 1)
/*  83 */       return null; 
/*  84 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/*  85 */     for (int i = 0; i < lst.size(); i++) {
/*  86 */       Ac45DTO ac45 = new Ac45DTO();
/*  87 */       ac45.setAaa121(aaa121);
/*  88 */       ac45.setAaz157(aaz157);
/*  89 */       ac45.setAaz159(aaz159);
/*  90 */       ac45.setAaz001(aaz001);
/*  91 */       ac45.setAac001(aac001);
/*  92 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/*  93 */       ac45.setAab033(aab033);
/*  94 */       ac45.setEac003(eac003);
/*  95 */       ac45.setAaa115(aaa115);
/*  96 */       ac45.setEaa035(eaa035);
/*  97 */       ac45.setEaz133(eaz133);
/*  98 */       ac45.setEzd001(ezd001);
/*  99 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 100 */       list.add(ac45);
/*     */     } 
/* 102 */     return list;
/*     */   }
/*     */   
/*     */   public List<Ac45DTO> calculate(String aaa121, Long aaz157, Long aaz159, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 106 */     HBSession session = HBUtil.getHBSession();
/* 107 */     Ac20ac25 ac20 = (Ac20ac25)session.get(Ac20ac25.class, aaz157);
/* 108 */     if (ac20 == null)
/* 109 */       throw new AppException("浜哄憳鏈弬淇濈即璐癸紝濮旀墭鍏崇郴ID锛? + aaz157); 
/* 110 */     if (lst == null || lst.size() < 1)
/* 111 */       return null; 
/* 112 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 113 */     for (int i = 0; i < lst.size(); i++) {
/* 114 */       Ac45DTO ac45 = new Ac45DTO();
/* 115 */       ac45.setAaa121(aaa121);
/* 116 */       ac45.setAaz157(aaz157);
/* 117 */       ac45.setAaz159(aaz159);
/* 118 */       ac45.setAaz001(ac20.getAaz001());
/* 119 */       ac45.setAac001(ac20.getAac001());
/* 120 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/* 121 */       ac45.setAab033(aab033);
/* 122 */       ac45.setEac003(eac003);
/* 123 */       ac45.setAaa115(aaa115);
/* 124 */       ac45.setEaa035(eaa035);
/* 125 */       ac45.setEaz133(eaz133);
/* 126 */       ac45.setEzd001(ezd001);
/* 127 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 128 */       list.add(ac45);
/*     */     } 
/* 130 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void isRepeatPayment(SubsequentCollectionDTO.Inner inner) throws AppException {
/* 140 */     HBSession session = HBUtil.getHBSession();
/* 141 */     Query query = null;
/* 142 */     List<Ac43> list = null;
/* 143 */     if (inner.getAac003() == null || "".equals(inner.getAac003())) {
/* 144 */       query = session.createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/* 145 */       query.setLong("aaz159", inner.getAaz159().longValue());
/* 146 */       Ac01 ac01 = query.list().get(0);
/* 147 */       if (ac01 != null)
/* 148 */         inner.setAac003(ac01.getAac003()); 
/*     */     } 
/* 150 */     if (inner.getAae140().startsWith("2")) {
/* 151 */       Ac02 ac02 = (Ac02)session.load(Ac02.class, inner.getAaz159());
/* 152 */       query = session.createQuery("from Ac43 where  aac001=:aac001 and aae140=:aae140 and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029') and eac003>0 and aae003 between :eaz036 and :eaz037");
/*     */       
/* 154 */       query.setLong("aac001", ac02.getAac001().longValue());
/* 155 */       query.setString("aae140", ac02.getAae140());
/* 156 */       query.setLong("eaz036", inner.getEaz036().longValue());
/* 157 */       query.setLong("eaz037", inner.getEaz037().longValue());
/* 158 */       list = query.list();
/* 159 */     } else if (inner.getAae140().startsWith("3")) {
/* 160 */       list = null;
/*     */     } else {
/* 162 */       query = session.createQuery("from Ac43 where aaz159=:aaz159  and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029')  and eac003>0 and aae003 between :eaz036 and :eaz037 and (aaa121<>'A20079' or aaa121 is null) ");
/*     */       
/* 164 */       query.setLong("aaz159", inner.getAaz159().longValue());
/* 165 */       query.setLong("eaz036", inner.getEaz036().longValue());
/* 166 */       query.setLong("eaz037", inner.getEaz037().longValue());
/* 167 */       list = query.list();
/*     */     } 
/* 169 */     if (list == null || list.size() < 1)
/*     */       return; 
/* 171 */     StringBuffer buffer = new StringBuffer();
/* 172 */     buffer.append("濮撳悕锛? + inner.getAac003() + "    " + "闄╃锛? + CodeManager.getValueByCode("AAE140", inner.getAae140()));
/* 173 */     buffer.append("鍦?);
/* 174 */     for (int i = 0; i < list.size(); i++) {
/* 175 */       buffer.append(((Ac43)list.get(i)).getAae003());
/* 176 */       if (i != list.size() - 1)
/* 177 */         buffer.append(","); 
/*     */     } 
/* 179 */     buffer.append("   宸叉湁缂磋垂璁板綍锛屾棤闇€缂磋垂锛?);
/* 180 */     throw new AppException(buffer.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public Long audit(List<Ac45> list, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 185 */     if (list == null || list.size() < 1)
/* 186 */       return Long.valueOf(0L); 
/* 187 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 188 */     List<Ac45> lst = new ArrayList<Ac45>();
/* 189 */     SysCal sys = new SysCal();
/* 190 */     for (int i = 0; i < list.size(); i++) {
/* 191 */       dto.setParameters(((Ac45)list.get(i)).getAaz159(), ((Ac45)list.get(i)).getAaz157(), "", ((Ac45)list.get(i)).getAae140(), ((Ac45)list.get(i)).getEzd001(), 0.0D, 0.0D, "", ((Ac45)list.get(i)).getEaz036(), ((Ac45)list.get(i)).getEaz037());
/* 192 */       if (!"A20098".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121()) && !"A21006".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121()) && !"A21120".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121()) && !"A21121".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121())) {
/* 193 */         isRepeatPayment(dto.getList().get(0));
/*     */       }
/* 195 */       dto.getList().clear();
/* 196 */       lst.addAll(ifs.PersonCollectPattern(list.get(i)));
/*     */     } 
/* 198 */     Long eaz035 = ac45ToAc43(lst, sys.getOpym());
/* 199 */     String username = "";
/*     */     try {
/* 201 */       username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 202 */     } catch (Exception e) {
/* 203 */       username = "hzzdsh";
/*     */     } 
/*     */     
/* 206 */     BalanceBillBS bs = new BalanceBillBS();
/* 207 */     bs.creatBalanceBill(eaz035, ((Ac45)lst.get(0)).getAaa121(), sys.getOpym(), username, ((Ac45)lst.get(0)).getEaz133());
/*     */     
/* 209 */     if (((Ac45)lst.get(0)).getAaa121().equalsIgnoreCase("A21006") || ((Ac45)lst.get(0)).getAaa121().equalsIgnoreCase("A21009")) {
/*     */       
/* 211 */       HBSession session = HBUtil.getHBSession();
/* 212 */       Query query = session.createQuery(" from Ac38 a where a.aac001=:aac001 and a.aaa121 in ('A21001') ");
/* 213 */       query.setLong("aac001", ((Ac45)lst.get(0)).getAac001().longValue());
/* 214 */       List<Ac38> ac38Lst = query.list();
/* 215 */       if (ac38Lst != null && !ac38Lst.isEmpty()) {
/* 216 */         SysCal syscal = new SysCal();
/* 217 */         Ac38 ac38 = new Ac38();
/* 218 */         ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 219 */         ac38.setAaa121(((Ac45)lst.get(0)).getAaa121());
/* 220 */         ac38.setAac001(((Ac45)lst.get(0)).getAac001());
/* 221 */         ac38.setAae020(Double.valueOf(0.0D));
/* 222 */         ac38.setAae022(Double.valueOf(Arith.mul(((Ac45)list.get(0)).getAae020().doubleValue() + ((Ac45)list.get(0)).getAae022().doubleValue(), 0.44D)));
/* 223 */         ac38.setEaz035(eaz035);
/* 224 */         ac38.setAaz001(((Ac45)list.get(0)).getAaz001());
/* 225 */         ac38.setAae002(syscal.getOpym());
/* 226 */         ac38.setAae078("0");
/* 227 */         ac38.setAae011(username);
/* 228 */         ac38.setAae036(HBUtil.getSysdate());
/* 229 */         session.save(ac38);
/*     */       } else {
/* 231 */         SysCal syscal = new SysCal();
/* 232 */         Ac38 ac38 = new Ac38();
/* 233 */         ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 234 */         ac38.setAaa121(((Ac45)lst.get(0)).getAaa121());
/* 235 */         ac38.setAac001(((Ac45)lst.get(0)).getAac001());
/* 236 */         ac38.setAae020(((Ac45)list.get(0)).getAae020());
/* 237 */         ac38.setAae022(((Ac45)list.get(0)).getAae022());
/* 238 */         ac38.setEaz035(eaz035);
/* 239 */         ac38.setAaz001(((Ac45)list.get(0)).getAaz001());
/* 240 */         ac38.setAae002(syscal.getOpym());
/* 241 */         ac38.setAae078("0");
/* 242 */         ac38.setAae011(username);
/* 243 */         ac38.setAae036(HBUtil.getSysdate());
/* 244 */         session.save(ac38);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 267 */       String flag = ((Ac45)list.get(0)).getEaa035();
/* 268 */       if ("2".equals(flag)) {
/* 269 */         bs.atifycollectPeson(eaz035, ((Ac45)list.get(0)).getEaz133(), username);
/*     */         
/* 271 */         FinanceTradeInterface ftce = new FinanceTradeInterface();
/* 272 */         List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/* 273 */         HBSession session = HBUtil.getHBSession();
/* 274 */         Query query = session.createQuery(" from Ab10 a where a.eaz035=:eaz035 ");
/* 275 */         query.setLong("eaz035", eaz035.longValue());
/* 276 */         List<Ab10> ab10Lst = query.list();
/* 277 */         if (ab10Lst != null && !ab10Lst.isEmpty()) {
/* 278 */           for (int j = 0; j < ab10Lst.size(); j++) {
/* 279 */             FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 280 */             dto1.setEad001(((Ab10)ab10Lst.get(j)).getEad001());
/* 281 */             dto1.setFlag("0");
/* 282 */             ftdtolist.add(dto1);
/*     */           } 
/*     */         }
/*     */         
/* 286 */         if (((Ac45)list.get(0)).getEaz133().equals("1")) {
/* 287 */           ftce.FinanceCZ615Trade(Long.valueOf(0L), ((Ac45)lst.get(0)).getAaz001(), ftdtolist, ((Ac45)lst.get(0)).getEab009());
/*     */         } else {
/* 289 */           ftce.FinanceCZ615Trade(((Ac45)lst.get(0)).getAac001(), Long.valueOf(0L), ftdtolist, ((Ac45)lst.get(0)).getEab009());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 297 */     return eaz035;
/*     */   }
/*     */   public String getEab014(Long aaz001) throws AppException {
/* 300 */     HBSession session = HBUtil.getHBSession();
/* 301 */     Ab01 ab01 = (Ab01)session.get(Ab01.class, aaz001);
/* 302 */     return ab01.getEab014();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Long ac45ToAc43(List<Ac45> list, Long aae002) throws AppException {
/* 307 */     HBSession session = HBUtil.getHBSession();
/* 308 */     if (list == null || list.size() < 1)
/* 309 */       return Long.valueOf(0L); 
/* 310 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035").toString());
/* 311 */     for (int i = 0; i < list.size(); i++) {
/* 312 */       Ac43 ac43 = new Ac43();
/* 313 */       Ac20 ac20 = new Ac20();
/* 314 */       ac20 = (Ac20)session.get(Ac20.class, ((Ac45)list.get(i)).getAaz157());
/* 315 */       if (ac20 == null) {
/* 316 */         ac43.setEac066(null);
/* 317 */         ac43.setAac013(null);
/* 318 */         ac43.setAaz289(Long.valueOf(0L));
/*     */       } else {
/* 320 */         ac43.setEac066(ac20.getEac066());
/* 321 */         ac43.setAac013(ac20.getAac013());
/* 322 */         ac43.setAaz289(ac20.getAaz289());
/*     */       } 
/* 324 */       CopyEventBeanExtends.copy(list.get(i), ac43);
/* 325 */       ac43.setAaa027("330400");
/* 326 */       ac43.setEac002("0");
/*     */       
/* 328 */       ac43.setEaz058(Long.valueOf(0L));
/* 329 */       ac43.setEaz035(eaz035);
/* 330 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 331 */       ac43.setAae002(aae002);
/* 332 */       ac43.setAae003(((Ac45)list.get(i)).getEaz036());
/*     */       
/* 334 */       if ((ac43.getAaa121().equals("A21006") || ac43.getAaa121().equals("A21009")) && i == 0) {
/* 335 */         Double aae058 = Double.valueOf(0.0D);
/* 336 */         Query query = session.createQuery("from Ac45 a where   a.aaz308=:aaz308 ");
/* 337 */         query.setLong("aaz308", ((Ac45)list.get(i)).getAaz308().longValue());
/* 338 */         List<Ac45> ac45Lst = query.list();
/* 339 */         if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 340 */           aae058 = Double.valueOf(Arith.round(((Ac45)ac45Lst.get(0)).getAae020().doubleValue(), 2) + Arith.round(((Ac45)ac45Lst.get(0)).getAae022().doubleValue(), 2));
/*     */         }
/*     */         
/* 343 */         ac43.setAae020(Double.valueOf(((Ac45)list.get(i)).getAae020().doubleValue() - Arith.mul(((Ac45)list.get(i)).getAae020().doubleValue() + ((Ac45)list.get(i)).getAae022().doubleValue(), list.size()) + aae058.doubleValue()));
/* 344 */         ac43.setAae058(Double.valueOf(ac43.getAae020().doubleValue() + ((Ac45)list.get(i)).getAae022().doubleValue() + ((Ac45)list.get(i)).getAae024().doubleValue() + ((Ac45)list.get(i)).getAae026().doubleValue() + ((Ac45)list.get(i)).getAae028().doubleValue()));
/*     */       } else {
/*     */         
/* 347 */         ac43.setAae058(Double.valueOf(((Ac45)list.get(i)).getAae020().doubleValue() + ((Ac45)list.get(i)).getAae022().doubleValue() + ((Ac45)list.get(i)).getAae024().doubleValue() + ((Ac45)list.get(i)).getAae026().doubleValue() + ((Ac45)list.get(i)).getAae028().doubleValue()));
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 352 */       ac43.setAae017("0");
/* 353 */       ac43.setAae078("0");
/* 354 */       if ((("A20030".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121()) || 
/* 355 */         "A20032".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121())) && 
/* 356 */         "20".equalsIgnoreCase(((Ac45)list.get(i)).getAae140())) || 
/* 357 */         "A20098".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121())) {
/* 358 */         ac43.setEac003(Long.valueOf(0L));
/*     */       }
/* 360 */       if ("A20098".equalsIgnoreCase(((Ac45)list.get(i)).getAaa121())) {
/* 361 */         ac43.setAic020(Double.valueOf(0.0D));
/*     */       }
/* 363 */       session.save(ac43);
/*     */     } 
/* 365 */     session.flush();
/* 366 */     return eaz035;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTreatment(Long aac001, Long eaz036, Long eaz037) throws AppException {
/* 371 */     HBSession session = HBUtil.getHBSession();
/* 372 */     Query query = null;
/* 373 */     query = session.createQuery("from Ac82 a where a.aac001=:aac001 and a.eae003='50' and a.aae002 between :eaz036 and :eaz037");
/* 374 */     query.setLong("aac001", aac001.longValue());
/* 375 */     query.setLong("eaz036", eaz036.longValue());
/* 376 */     query.setLong("eaz037", eaz037.longValue());
/* 377 */     List<Ac82> list = query.list();
/* 378 */     if (list.size() > 0 || !list.isEmpty()) {
/* 379 */       return true;
/*     */     }
/* 381 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\StaffFill.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
