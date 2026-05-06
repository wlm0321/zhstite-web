/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.dependant.bs.ArchivesQueryDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.DeadRelationDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.DependantPersonDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac62;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class ArchivesQueryEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   ArchivesQueryDTO archivesQueryDTO;
/*     */   
/*     */   public ArchivesQueryDTO retrieveArchives(Long aac001) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     Long now_time = (new SysCal()).getPyym();
/*  56 */     Query ac62Query = sess.createQuery("from Ac62 t where t.aac001=:aac001");
/*  57 */     ac62Query.setLong("aac001", aac001.longValue());
/*  58 */     if (!ac62Query.list().isEmpty()) {
/*  59 */       Ac62 ac62 = ac62Query.list().get(0);
/*  60 */       this.archivesQueryDTO = new ArchivesQueryDTO();
/*  61 */       BeanUtil.propertyCopy(ac62, this.archivesQueryDTO);
/*     */     } else {
/*  63 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣");
/*     */     } 
/*  65 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93') ");
/*  66 */     ac60Query.setLong("aac001", aac001.longValue());
/*  67 */     Ac60 ac60 = new Ac60();
/*  68 */     if (ac60Query.list().isEmpty()) {
/*  69 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣");
/*     */     }
/*  71 */     ac60 = ac60Query.list().get(0);
/*  72 */     BeanUtil.propertyCopy(ac60, this.archivesQueryDTO);
/*  73 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/*  74 */     if (ac60.getAaz001().longValue() != 0L) {
/*  75 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  76 */       SaveOrgInsDTO saveOrgInsDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  77 */       this.archivesQueryDTO.setAab001(saveOrgInsDTO.getAab001());
/*  78 */       this.archivesQueryDTO.setAab004(saveOrgInsDTO.getAab004());
/*     */     } else {
/*  80 */       this.archivesQueryDTO.setAab001("0");
/*  81 */       this.archivesQueryDTO.setAab004("0");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     String hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003  in ('90','91','92','93') )";
/*     */     
/*  90 */     Query query = sess.createQuery(hql);
/*  91 */     query.setLong("aac001", aac001.longValue());
/*  92 */     List<Ac61> list_ac61 = query.list();
/*  93 */     Double aa = Double.valueOf(0.0D);
/*  94 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/*  95 */     BenefitItemDTO benefitItemDTO = null;
/*  96 */     for (Ac61 ac61 : list_ac61) {
/*  97 */       BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/*  98 */       BeanUtil.propertyCopy(ac61, dto);
/*  99 */       dto.setFlag("0");
/* 100 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 101 */       dto.setAaa037(benefitItemDTO.getAaa037());
/* 102 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 103 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 104 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*     */       
/* 107 */       grid2.add(dto);
/*     */     } 
/* 109 */     CommonQueryBS query1 = new CommonQueryBS();
/* 110 */     query1.setConnection(sess.connection());
/* 111 */     StringBuffer sql1 = new StringBuffer();
/* 112 */     sql1.append("SELECT y.aaa036,y.aaa037,x.ksny aae041,x.jsny aae042,x.aae019,'1' flag FROM (SELECT b.aaa036,min(b.eac064) ksny,MAX(b.eac064) jsny,sum(b.aae019) aae019 FROM ac82 a,ac83 b WHERE a.aac001=" + 
/*     */         
/* 114 */         aac001 + " AND a.aae002=" + (new SysCal()).getPyym() + " AND a.eae014='1'" + 
/* 115 */         " AND a.eae003  in ('90','91','92','93')  AND a.eaz047=b.eaz047 and a.aae145='11' and a.eaz035 <> 4379787    " + 
/* 116 */         " GROUP BY b.aaa036) x,aa17 y WHERE x.aaa036=y.aaa036 and y.eae003  in ('90','91','92','93')  order by x.aaa036");
/*     */ 
/*     */ 
/*     */     
/* 120 */     query1.setQuerySQL(sql1.toString());
/* 121 */     Vector<?> vector = query1.query();
/* 122 */     Iterator<?> iterator = vector.iterator();
/* 123 */     while (iterator.hasNext()) {
/* 124 */       HashMap tmp = (HashMap)iterator.next();
/* 125 */       BenefitPayQueryDTO dto1 = new BenefitPayQueryDTO();
/* 126 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 127 */       grid2.add(dto1);
/*     */     } 
/*     */ 
/*     */     
/* 131 */     Query ac80Query = sess.createQuery("from Ac80 t where t.aac001=:aac001");
/* 132 */     ac80Query.setLong("aac001", aac001.longValue());
/* 133 */     if (!ac80Query.list().isEmpty()) {
/* 134 */       Ac80 ac80 = ac80Query.list().get(0);
/* 135 */       this.archivesQueryDTO.setEje003(ac80.getEje003());
/*     */     } 
/*     */     
/* 138 */     this.archivesQueryDTO.setEac050(Double.valueOf(Arith.round(aa.doubleValue(), 2)));
/*     */     
/* 140 */     this.archivesQueryDTO.setGrid2(grid2);
/* 141 */     return this.archivesQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001) {
/* 150 */     Query query = HBUtil.getHBSession().createQuery("select t.aae002,m.eac064,t.aae145,m.aaa036,m.aae019,x.aaa037 from Ac82 t,Ac83 m,Aa17 x where t.eae003 in ('90','91','92','93') and t.aac001=:aac001 and t.eaz047=m.eaz047 and m.aaa036=x.aaa036 order by t.aae002,t.aae145,m.eac064,m.aaa036");
/* 151 */     query.setLong("aac001", aac001.longValue());
/* 152 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 153 */     if (!query.list().isEmpty()) {
/* 154 */       List<?> list = query.list();
/* 155 */       for (int i = 0; i < list.size(); i++) {
/* 156 */         HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 157 */         historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 158 */         historyPayInfoDTO.setAae145(String.valueOf(((Object[])list.get(i))[1]));
/* 159 */         historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/* 160 */         historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[3]));
/* 161 */         historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[5]));
/* 162 */         historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 163 */         hisPayInfoLst.add(historyPayInfoDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     return hisPayInfoLst;
/*     */   }
/*     */   
/*     */   public DeadRelationDTO retrieveDeadRelation(Long aac001) throws AppException {
/* 171 */     DeadRelationDTO deadRelationDTO = new DeadRelationDTO();
/* 172 */     List<DependantPersonDTO> personLst = new ArrayList<DependantPersonDTO>();
/* 173 */     Query personQuery = HBUtil.getHBSession().createQuery("from Ac62 t where t.aaz253=(select m.aaz253 from Ac62 m where m.aac001=:aac001)");
/* 174 */     personQuery.setLong("aac001", aac001.longValue());
/* 175 */     List<Ac62> personInfoLst = personQuery.list();
/* 176 */     for (int m = 0; m < personInfoLst.size(); m++) {
/* 177 */       Long personId = ((Ac62)personInfoLst.get(m)).getAac001();
/* 178 */       DependantPersonDTO dependantPersonDTO = new DependantPersonDTO();
/* 179 */       BeanUtil.propertyCopy(personInfoLst.get(m), dependantPersonDTO);
/* 180 */       Query ac01Query = HBUtil.getHBSession().createQuery("from Ac01 t where t.aac001=:personId");
/* 181 */       ac01Query.setLong("personId", personId.longValue());
/* 182 */       Ac01 ac011 = ac01Query.list().get(0);
/*     */       
/* 184 */       BeanUtil.propertyCopy(ac011, dependantPersonDTO);
/* 185 */       personLst.add(dependantPersonDTO);
/*     */     } 
/* 187 */     Ac01 ac01 = HBUtil.getHBSession().createQuery("from Ac01 t where t.aac001=(select m.aaz253 from Ac62 m where m.aac001=:aac001)").setLong("aac001", aac001.longValue()).list().get(0);
/* 188 */     deadRelationDTO.setEac001(ac01.getEac001());
/* 189 */     deadRelationDTO.setAaa029(ac01.getAaa029());
/* 190 */     deadRelationDTO.setAae135(ac01.getAae135());
/* 191 */     deadRelationDTO.setAac003(ac01.getAac003());
/* 192 */     deadRelationDTO.setAac004(ac01.getAac004());
/* 193 */     deadRelationDTO.setAac006(ac01.getAac006());
/* 194 */     deadRelationDTO.setPersonLst(personLst);
/*     */     
/* 196 */     PersonnelCollectBS bs = new PersonnelCollectBS();
/* 197 */     PeopleInsuranceDTO dto1 = bs.getPersonInsureInfoBy(ac01.getAac001());
/*     */     
/* 199 */     if (dto1 != null) {
/* 200 */       Long aaz001 = ((Ac20ac25)dto1.getAc20List().get(0)).getAaz001();
/* 201 */       if (aaz001 != null && !((Ac20ac25)dto1.getAc20List().get(0)).getAaz001().equals("")) {
/* 202 */         Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, aaz001);
/* 203 */         String eab001 = ab01.getAab001();
/* 204 */         deadRelationDTO.setAab001(eab001);
/*     */       } 
/*     */     } 
/*     */     
/* 208 */     return deadRelationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfoDetail(Long aac001, Long eaz047) {
/* 218 */     Query query = HBUtil.getHBSession().createQuery("select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 from Ac82 a,Ac83 t,Aa17 b where a.aac001=:aac001 and a.eaz047=:eaz047 and a.eaz047=t.eaz047 and t.aaa036=b.aaa036 order by a.aae002,t.eac064,t.aaa036");
/*     */ 
/*     */     
/* 221 */     query.setLong("aac001", aac001.longValue());
/* 222 */     query.setLong("eaz047", eaz047.longValue());
/* 223 */     List<?> list = query.list();
/* 224 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 225 */     for (int i = 0; i < list.size(); i++) {
/* 226 */       HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 227 */       historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 228 */       historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 229 */       historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[2]));
/* 230 */       historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[3]));
/* 231 */       historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 232 */       hisPayInfoLst.add(historyPayInfoDTO);
/*     */     } 
/*     */     
/* 235 */     return hisPayInfoLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\ArchivesQueryEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
