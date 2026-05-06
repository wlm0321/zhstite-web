/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Acda;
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
/*     */ public class BankBackNbBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  43 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  47 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  63 */     Query query = sess.createQuery(hql);
/*  64 */     query.setLong("aac001", aac001.longValue());
/*  65 */     query.setString("eae003", "14");
/*  66 */     List<Ac60> list = query.list();
/*  67 */     Long now_time = (new SysCal()).getPyym();
/*  68 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*  69 */     if (list.size() == 0)
/*  70 */       throw new AppException("璇ヤ汉鍩庝埂灞呮皯鍏昏€佹湭閫€浼?"); 
/*  71 */     if (list.size() > 0) {
/*     */       
/*  73 */       Ac60 ac60 = list.get(0);
/*  74 */       BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*     */       
/*  76 */       hql = "from Icn4 ic where ic.id.aac001=:aac001 and ic.id.aae140='14'";
/*  77 */       query = sess.createQuery(hql);
/*  78 */       query.setLong("aac001", aac001.longValue());
/*  79 */       Icn4 icn4 = (Icn4)query.uniqueResult();
/*     */       
/*  81 */       allAroundQueryDTO.setAic162(DateUtil.formatDate(icn4.getAic162()));
/*     */ 
/*     */       
/*  84 */       allAroundQueryDTO.setAae013s(icn4.getAae013());
/*     */ 
/*     */       
/*  87 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='14')";
/*     */       
/*  89 */       query = sess.createQuery(hql);
/*  90 */       query.setLong("aac001", aac001.longValue());
/*  91 */       List<Ac61> list_ac61 = query.list();
/*     */       
/*  93 */       List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/*  94 */       BenefitItemDTO benefitItemDTO = null;
/*  95 */       Double double_ = Double.valueOf(0.0D);
/*  96 */       for (Ac61 ac61 : list_ac61) {
/*  97 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/*  98 */         BeanUtil.propertyCopy(ac61, dto);
/*  99 */         dto.setFlag("0");
/* 100 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 101 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 102 */         if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/* 103 */           ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/* 104 */           double_ = Double.valueOf(double_.doubleValue() + ac61.getAae019().doubleValue());
/*     */         }
/*     */         
/* 107 */         grid2.add(dto);
/*     */       } 
/*     */       
/* 110 */       OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 111 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 112 */       allAroundQueryDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 113 */       allAroundQueryDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */       
/* 116 */       String hqlq = "from Ac01 a where a.aac001=:aac001";
/* 117 */       Query query2 = sess.createQuery(hqlq);
/* 118 */       query2.setLong("aac001", aac001.longValue());
/* 119 */       List<Ac01> list_ac01 = query2.list();
/*     */       
/* 121 */       if (list_ac01.isEmpty()) {
/* 122 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */       }
/*     */       
/* 125 */       CommonQueryBS query1 = new CommonQueryBS();
/* 126 */       query1.setConnection(sess.connection());
/* 127 */       StringBuffer sql1 = new StringBuffer();
/* 128 */       sql1.append("SELECT y.aaa036,y.aaa037,x.ksny aae041,x.jsny aae042,x.aae019,'1' flag FROM (SELECT b.aaa036,min(b.eac064) ksny,MAX(b.eac064) jsny,sum(b.aae019) aae019 FROM ac82 a,ac83 b WHERE a.aac001=" + 
/*     */           
/* 130 */           aac001 + " AND a.aae002=" + (new SysCal()).getPyym() + " AND a.eae014='1'" + 
/* 131 */           " AND a.eae003 IN ('14') AND a.eaz047=b.eaz047 and a.aae145='11' and a.eaz035 <> 4379787    " + 
/* 132 */           " GROUP BY b.aaa036) x,aa17 y WHERE x.aaa036=y.aaa036 and y.eae003 IN ('14') order by x.aaa036");
/*     */ 
/*     */ 
/*     */       
/* 136 */       query1.setQuerySQL(sql1.toString());
/* 137 */       Vector<?> vector = query1.query();
/* 138 */       Iterator<?> iterator = vector.iterator();
/* 139 */       while (iterator.hasNext()) {
/* 140 */         HashMap tmp = (HashMap)iterator.next();
/* 141 */         BenefitPayQueryDTO dto1 = new BenefitPayQueryDTO();
/* 142 */         CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 143 */         grid2.add(dto1);
/*     */       } 
/*     */ 
/*     */       
/* 147 */       Ac01 ac01 = list_ac01.get(0);
/* 148 */       CopyIgnoreProperty.copy(ac01, allAroundQueryDTO);
/*     */       
/* 150 */       allAroundQueryDTO.setEic009(Double.valueOf(Arith.round(double_.doubleValue(), 2)));
/* 151 */       allAroundQueryDTO.setGrid2(grid2);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 156 */     NewBenefitConfirmBS bs1 = new NewBenefitConfirmBS();
/*     */     
/* 158 */     Double aa = Double.valueOf(0.0D);
/* 159 */     String bb = null;
/*     */     
/* 161 */     aa = bs1.findac82_1(aac001);
/* 162 */     allAroundQueryDTO.setCounteac046(aa);
/* 163 */     bb = bs1.findac82eic013_1(aac001);
/* 164 */     allAroundQueryDTO.setEic013s(bb);
/*     */     
/* 166 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='14' ";
/* 167 */     Query query_1 = sess.createQuery(hql_1);
/* 168 */     query_1.setLong("aac001", aac001.longValue());
/* 169 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 170 */     if (ac20 != null) {
/* 171 */       CopyIgnoreProperty.copy(ac20, allAroundQueryDTO);
/*     */     }
/*     */     
/* 174 */     String hql22 = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003 in('90','91','92') and ac.aae116='0'";
/* 175 */     Query query22 = sess.createQuery(hql22);
/* 176 */     query22.setLong("aac001", aac001.longValue());
/*     */     
/* 178 */     List<Ac60> list22 = query22.list();
/* 179 */     if (list22.size() > 0) {
/* 180 */       allAroundQueryDTO.setAa(new Long(0L));
/*     */     } else {
/* 182 */       allAroundQueryDTO.setAa(new Long(1L));
/*     */     } 
/*     */ 
/*     */     
/* 186 */     return allAroundQueryDTO;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 190 */     HBSession session = HBUtil.getHBSession();
/* 191 */     String hql = "from Acda a where a.eaz047=:eaz047 ";
/* 192 */     Query query = session.createQuery(hql);
/* 193 */     for (BankAccountInfoDTO dto : this.items) {
/* 194 */       query.setLong("eaz047", dto.getEaz047().longValue());
/* 195 */       List<Acda> list = query.list();
/* 196 */       if (!list.isEmpty()) {
/* 197 */         Acda acda = list.get(0);
/* 198 */         acda.setEaz999("1");
/* 199 */         session.update(acda);
/* 200 */         session.flush(); continue;
/*     */       } 
/* 202 */       Acda acda1 = new Acda();
/* 203 */       BeanUtil.propertyCopy(dto, acda1);
/* 204 */       acda1.setEae003("14");
/* 205 */       acda1.setEaz999("1");
/* 206 */       acda1.setAac001(dto.getAac001());
/* 207 */       session.save(acda1);
/*     */     } 
/*     */     
/* 210 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BankBackNbBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
