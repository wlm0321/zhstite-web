/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmSyzrDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmItemInfoChangeBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa1;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic11;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterGovbenefitConfirmEventBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmSyzrDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  37 */     return this.relationDTO;
/*     */   } private List<AcceptItemsDTO> iaa2ItemLst; RelationDTO relationDTO;
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  40 */     this.relationDTO = relationDTO;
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
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*     */     PeopleInsuranceDTO personelDto;
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  56 */     List<Ic11> ic11List = sess.createQuery("from Ic11 a where a.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  57 */     if (ic11List.size() > 0)
/*     */     {
/*  59 */       ((Ic11)ic11List.get(0)).getAae100().equals("0");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*  67 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/*  68 */     dto.setEab009(ac01_temp.getEab009());
/*  69 */     dto.setEab030(ac01_temp.getEab030());
/*  70 */     dto.setAac014(ac01_temp.getAac014());
/*  71 */     dto.setAac015(ac01_temp.getAac015());
/*  72 */     dto.setAac020(ac01_temp.getAac020());
/*  73 */     dto.setAae005(ac01_temp.getAae005());
/*  74 */     dto.setAae006(ac01_temp.getAae006());
/*  75 */     dto.setAae007(ac01_temp.getAae007());
/*  76 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/*  78 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */     
/*  80 */     if (!param1.equals("RTTRMT_CALC_GOV_COMP")) {
/*  81 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "10");
/*     */     } else {
/*  83 */       personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/*     */     } 
/*     */ 
/*     */     
/*  87 */     if (param1.equals("RTTRMT_CALC_SYZRSY")) {
/*  88 */       PeopleInsuranceDTO personelDto1 = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/*  89 */       Long aaz001 = ((Ac20ac25)personelDto1.getAc20List().get(0)).getAaz001();
/*  90 */       dto.setAaz001(aaz001);
/*  91 */       if (personelDto1.getEac070().equals("0")) {
/*  92 */         throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */       }
/*     */     } else {
/*  95 */       dto.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*     */     } 
/*     */ 
/*     */     
/*  99 */     dto.setAae200(new Long(0L));
/* 100 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 101 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */     
/* 104 */     dto.setAaz159(personelDto.getAaz159());
/* 105 */     dto.setAic161("20");
/*     */     
/* 107 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 108 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 110 */     if (personelDto.getEac070().equals("0")) {
/* 111 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/* 113 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */     
/* 115 */     if (aic162 == null) {
/* 116 */       dto.setAic162t((new SysCal()).getPjym());
/* 117 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 119 */       dto.setAic162t(aic162);
/* 120 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */     
/* 123 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String param1) throws AppException {
/* 133 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 134 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 135 */     aa01query.setString("param1", param1);
/* 136 */     String aaa005 = aa01query.list().get(0).toString();
/* 137 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 138 */     query.setString("aaa005", aaa005);
/* 139 */     List<Iaa1> iaa1It = query.list();
/* 140 */     if (!iaa1It.isEmpty()) {
/* 141 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 142 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 143 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 144 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 145 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 146 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 147 */         if (aaa036 != null && aaa036 != "") {
/* 148 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 149 */           newQuery.setString("aaa036", aaa036);
/* 150 */           List<String> aaa037Lst = newQuery.list();
/* 151 */           if (!aaa037Lst.isEmpty()) {
/* 152 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 155 */         calRuleDTO.setEia003(eia003);
/* 156 */         calRuleDTO.setEia004(eia004);
/* 157 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 160 */     return iaa1Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 170 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10','11')");
/* 171 */     query.setLong("aac001", aac001.longValue());
/* 172 */     List<Ic10> oldLst = query.list();
/* 173 */     RecalDTO recalDTO = new RecalDTO();
/* 174 */     if (!oldLst.isEmpty()) {
/* 175 */       Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/* 176 */       if (aic162 == null) {
/* 177 */         aic162 = (new SysCal()).getPjym();
/*     */       }
/* 179 */       (new EnterbenefitConfirmEventBS()).newElementInfo(aac001, aic162);
/* 180 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 181 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 182 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 183 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11')").setLong("aac001", aac001.longValue());
/* 184 */       if (ac60Query.list().isEmpty()) {
/* 185 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 187 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/*     */       
/* 189 */       Query ac61Query = HBUtil.getHBSession().createQuery("from Ac61 t where t.aac001=:aac001 and t.aaa036='111014'").setLong("aac001", aac001.longValue());
/* 190 */       List<Ac61> ac61list = ac61Query.list();
/* 191 */       if (ac61list.isEmpty()) {
/* 192 */         recalDTO.setGwylj(new Double(0.0D));
/*     */       } else {
/* 194 */         recalDTO.setGwylj(((Ac61)ac61list.get(0)).getAae019());
/*     */       } 
/*     */ 
/*     */       
/* 198 */       return recalDTO;
/*     */     } 
/* 200 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 202 */     return recalDTO;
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
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 214 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/*     */     
/* 216 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 217 */     oldAgeBenefitCalcBS.calc();
/* 218 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 220 */     calcResultDTO.setRuleList(ruleList);
/* 221 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 222 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 223 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/* 224 */     calcResultDTO.setOldAgeAccountList(BenefitConfirmItemInfoChangeBS.loadOldAgeAccount(ruleList));
/*     */     
/* 226 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 245 */     Ic11 ic11 = new Ic11();
/* 246 */     BeanUtil.propertyCopy(this.ic09DTO, ic11);
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     ic11.setAkc021("1");
/*     */     
/* 250 */     if (this.ic09DTO.getParams().equals("RTTRMT_CALC_SYZRQY")) {
/* 251 */       ic11.setAae140("10");
/*     */     } else {
/* 253 */       ic11.setAae140("11");
/*     */     } 
/* 255 */     ic11.setAae100("0");
/* 256 */     sess.save(ic11);
/*     */     
/* 258 */     Ac72 ac72 = new Ac72();
/* 259 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 260 */     sess.save(ac72);
/* 261 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 262 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 263 */       Iaa2 iaa2 = new Iaa2();
/* 264 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 265 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 266 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 267 */       iaa2Id.setAaz308(aaz308);
/* 268 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 269 */       iaa2.setId(iaa2Id);
/* 270 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 273 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 274 */       Ac73 ac73 = new Ac73();
/* 275 */       Ac73Id ac73Id = new Ac73Id();
/* 276 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 277 */       ac73Id.setAaz308(aaz308);
/* 278 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 279 */       ac73.setId(ac73Id);
/* 280 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 283 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public AcceptConfirmSyzrDTO getIc09DTO() {
/* 288 */     return this.ic09DTO;
/*     */   }
/*     */   public void setIc09DTO(AcceptConfirmSyzrDTO ic09DTO) {
/* 291 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 294 */     return this.ac73ItemLst;
/*     */   }
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 297 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/* 300 */     return this.iaa2ItemLst;
/*     */   }
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/* 303 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterGovbenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
