/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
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
/*     */ public class NewQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   ArchivesQueryDTO archivesQueryDTO;
/*     */   
/*     */   public ArchivesQueryDTO retrieveArchives(Long aac001) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     String sql_ic10 = null;
/*  45 */     sql_ic10 = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11','13','16')";
/*  46 */     Query ic10Query = sess.createQuery(sql_ic10);
/*  47 */     ic10Query.setLong("aac001", aac001.longValue());
/*  48 */     if (!ic10Query.list().isEmpty()) {
/*  49 */       Ic10 ic10 = ic10Query.list().get(0);
/*  50 */       this.archivesQueryDTO = new ArchivesQueryDTO();
/*  51 */       this.archivesQueryDTO.setAac001(ic10.getId().getAac001());
/*  52 */       this.archivesQueryDTO.setAae140(ic10.getId().getAae140());
/*     */       
/*  54 */       this.archivesQueryDTO.setAic161(ic10.getAic161());
/*  55 */       this.archivesQueryDTO.setAic162(ic10.getAic162());
/*  56 */       this.archivesQueryDTO.setEic022(ic10.getEic022());
/*  57 */       this.archivesQueryDTO.setAae200(ic10.getAae200());
/*  58 */       this.archivesQueryDTO.setAae201(ic10.getAae201());
/*  59 */       this.archivesQueryDTO.setEic071(ic10.getEic071());
/*  60 */       this.archivesQueryDTO.setEic016(ic10.getEic016());
/*  61 */       this.archivesQueryDTO.setEic017(ic10.getEic017());
/*     */       
/*  63 */       this.archivesQueryDTO.setAac019(ic10.getAac019());
/*  64 */       this.archivesQueryDTO.setEac065(ic10.getEac065());
/*  65 */       this.archivesQueryDTO.setAae204(ic10.getAae204());
/*     */       
/*  67 */       this.archivesQueryDTO.setAaa152(ic10.getAaa152());
/*  68 */       this.archivesQueryDTO.setAac022(ic10.getAac022());
/*  69 */       this.archivesQueryDTO.setAae203(ic10.getAae203());
/*     */       
/*  71 */       this.archivesQueryDTO.setEic024(ic10.getEic024());
/*  72 */       this.archivesQueryDTO.setEic025(ic10.getEic025());
/*  73 */       this.archivesQueryDTO.setEic036(ic10.getEic036());
/*     */       
/*  75 */       this.archivesQueryDTO.setAae030(String.valueOf(ic10.getAae030()));
/*  76 */       this.archivesQueryDTO.setAae031(String.valueOf(ic10.getAae031()));
/*  77 */       this.archivesQueryDTO.setEic019(ic10.getEic019());
/*  78 */       this.archivesQueryDTO.setEic020(ic10.getEic020());
/*     */       
/*  80 */       this.archivesQueryDTO.setAaa154(ic10.getAaa154());
/*  81 */       this.archivesQueryDTO.setAac054(ic10.getAac054());
/*     */       
/*  83 */       this.archivesQueryDTO.setAac014(ic10.getAac014());
/*  84 */       this.archivesQueryDTO.setAac015(ic10.getAac015());
/*  85 */       this.archivesQueryDTO.setAac020(ic10.getAac020());
/*     */       
/*  87 */       this.archivesQueryDTO.setEic009(ic10.getEic009());
/*  88 */       this.archivesQueryDTO.setAic164(ic10.getAic164());
/*  89 */       this.archivesQueryDTO.setAic165(ic10.getAic165());
/*  90 */       this.archivesQueryDTO.setAic167(ic10.getAic167());
/*     */       
/*  92 */       this.archivesQueryDTO.setEic072(ic10.getEic072());
/*  93 */       this.archivesQueryDTO.setEac152(ic10.getEac152());
/*  94 */       this.archivesQueryDTO.setEic027(ic10.getEic027());
/*     */       
/*  96 */       if (!ic10.getEac115().equals("0")) {
/*  97 */         this.archivesQueryDTO.setEac115(ic10.getEac115());
/*     */       }
/*  99 */       this.archivesQueryDTO.setEae035(ic10.getEae035());
/* 100 */       this.archivesQueryDTO.setEic035(ic10.getEic035());
/*     */       
/* 102 */       this.archivesQueryDTO.setAae013(ic10.getAae013());
/*     */     } else {
/*     */       
/* 105 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬?);
/*     */     } 
/*     */     
/* 108 */     String sql_ac60 = null;
/* 109 */     sql_ac60 = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11','13','16')";
/* 110 */     Query ac60Query = sess.createQuery(sql_ac60);
/* 111 */     ac60Query.setLong("aac001", aac001.longValue());
/* 112 */     Ac60 ac60 = new Ac60();
/* 113 */     if (ac60Query.list().isEmpty()) {
/* 114 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬?);
/*     */     }
/* 116 */     ac60 = ac60Query.list().get(0);
/*     */     
/* 118 */     this.archivesQueryDTO.setEae003(ac60.getId().getEae003());
/* 119 */     this.archivesQueryDTO.setEae007(ac60.getEae007());
/* 120 */     this.archivesQueryDTO.setAae116(ac60.getAae116());
/* 121 */     this.archivesQueryDTO.setEab009(ac60.getEab009());
/* 122 */     this.archivesQueryDTO.setEab030(ac60.getEab030());
/* 123 */     this.archivesQueryDTO.setAae006(ac60.getAae006());
/* 124 */     this.archivesQueryDTO.setAae005(ac60.getAae005());
/* 125 */     this.archivesQueryDTO.setAae007(ac60.getAae007());
/* 126 */     this.archivesQueryDTO.setAae008(ac60.getAae008());
/* 127 */     this.archivesQueryDTO.setAae010(ac60.getAae010());
/* 128 */     this.archivesQueryDTO.setEaz049(ac60.getEaz049());
/*     */     
/* 130 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/* 131 */     this.archivesQueryDTO.setAab001(ab01.getAab001());
/*     */     
/* 133 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(
/* 134 */         aac001, ac60.getId().getEae003());
/* 135 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*     */     
/* 137 */     for (FixBenefitItemDTO fixBenefitItemDTO : oldLst) {
/*     */       
/* 139 */       BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/* 140 */       benefitItemDTO.setAaa036(fixBenefitItemDTO.getAaa036());
/* 141 */       benefitItemDTO.setAae019(fixBenefitItemDTO.getAae019());
/*     */       
/* 143 */       String sql_aa17 = "from Aa17 t where t.aaa036=:aaa036";
/* 144 */       Query Query_aa17 = sess.createQuery(sql_aa17);
/* 145 */       Query_aa17.setString("aaa036", fixBenefitItemDTO.getAaa036());
/* 146 */       Aa17 aa17 = (Aa17)Query_aa17.uniqueResult();
/* 147 */       benefitItemDTO.setAaa037(aa17.getAaa037());
/* 148 */       benefitItemDTO.setEae005(aa17.getEae005());
/*     */       
/* 150 */       Ac61 ac61 = HBUtil.getHBSession().createQuery(
/* 151 */           "from Ac61 where aac001=:aac001 and aaa036=:aaa036")
/* 152 */         .setLong("aac001", aac001.longValue()).setString("aaa036", 
/* 153 */           fixBenefitItemDTO.getAaa036()).list().get(0);
/* 154 */       benefitItemDTO.setAae041(ac61.getAae041());
/* 155 */       benefitItemDTO.setAae042(ac61.getAae042());
/* 156 */       benefitItemDTO.setAae013(ac61.getAae013());
/* 157 */       benefitItemDTO.setFlag("0");
/*     */       
/* 159 */       items.add(benefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 163 */     CommonQueryBS query = new CommonQueryBS();
/* 164 */     query.setConnection(sess.connection());
/* 165 */     StringBuffer sql = new StringBuffer();
/* 166 */     sql.append("SELECT y.aaa036,y.aaa037,x.ksny aae041,x.jsny aae042,x.aae019,'1' flag FROM (SELECT b.aaa036,min(b.eac064) ksny,MAX(b.eac064) jsny,sum(b.aae019) aae019 FROM ac82 a,ac83 b WHERE a.aac001=" + 
/*     */         
/* 168 */         aac001 + " AND a.aae002=" + (new SysCal()).getPyym() + " AND a.eae014='1'" + 
/* 169 */         " AND a.eae003 IN ('10','11','13','16') AND a.eaz047=b.eaz047" + 
/* 170 */         " GROUP BY b.aaa036) x,aa17 y WHERE x.aaa036=y.aaa036 order by x.aaa036");
/*     */     
/* 172 */     System.out.println(sql.toString());
/*     */     
/* 174 */     query.setQuerySQL(sql.toString());
/* 175 */     Vector<?> vector = query.query();
/* 176 */     Iterator<?> iterator = vector.iterator();
/* 177 */     while (iterator.hasNext()) {
/* 178 */       HashMap tmp = (HashMap)iterator.next();
/* 179 */       BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/* 180 */       CopyIgnoreProperty.copyHashMap(tmp, benefitItemDTO);
/* 181 */       items.add(benefitItemDTO);
/*     */     } 
/*     */     
/* 184 */     this.archivesQueryDTO.setOldLst(items);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 190 */     BankAccountInfoBS bankbs = new BankAccountInfoBS();
/* 191 */     LandlessInfoDTO dto = bankbs.loadLandFeeList(aac001);
/* 192 */     this.archivesQueryDTO.setEic019(dto.getEic019());
/* 193 */     this.archivesQueryDTO.setEic020(dto.getEic020());
/* 194 */     this.archivesQueryDTO.setAae030(dto.getAae030());
/* 195 */     this.archivesQueryDTO.setAae031(dto.getAae031());
/*     */     
/* 197 */     return this.archivesQueryDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\NewQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
