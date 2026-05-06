/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MinorAilmentsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.MinorAilmentsSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic15;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MinorAilmentsBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<MinorAilmentsSaveDTO> list_dto;
/*     */   
/*     */   public List<MinorAilmentsSaveDTO> getList_dto() {
/*  30 */     return this.list_dto;
/*     */   }
/*     */   
/*     */   public void setList_dto(List<MinorAilmentsSaveDTO> list_dto) {
/*  34 */     this.list_dto = list_dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<MinorAilmentsDTO> searchPersonInfo(String aaa111, String param1, String aaa036) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  41 */     String sql = "select t.aaz308,a.eac001 ,a.aac001,a.aac003,a.aae135 ,t.eac046 ,t.aaa036,b.aaa037,c.eae003,d.aab001,e.aab004 ,c.aae116 from IC15 t ,Ac01  a ,  aa17 b,ac60 c,ab01  d,ae10 e    where   t.aac001=a.aac001  and d.aaz001=e.aaz001 and d.aaz001=c.aaz001  and t.aaa036=b.aaa036  and a.aac001=c.aac001 and t.aae100='0' and c.aae116='0' ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  51 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*     */       
/*  53 */       if (aaa036 == null || aaa036.equals("")) {
/*  54 */         sql = String.valueOf(sql) + " and c.eae003 in ('10','13','16') and t.aaa036 in ('101332','101449','101346','101320','106002')  ";
/*     */       } else {
/*     */         
/*  57 */         sql = String.valueOf(sql) + " and c.eae003 in ('10','13','16') and  t.aaa036='" + aaa036 + "'";
/*     */       } 
/*  59 */       sql = String.valueOf(sql) + "and exists (select 1 from ab03 f where f.aaz001=d.aaz001 and f.aaz312='AAA111' /*and f.aaz313='" + aaa111 + "'*/)";
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  64 */     if (param1.equals("RTTRMT_CALC_GOV")) {
/*     */ 
/*     */       
/*  67 */       if (aaa036 == null || aaa036.equals("")) {
/*  68 */         sql = String.valueOf(sql) + "  and c.eae003 in ('11') and t.aaa036 in ('111332','111449')  ";
/*     */       } else {
/*  70 */         String aaa036s = aaa036.substring(2);
/*  71 */         sql = String.valueOf(sql) + "  and c.eae003 in ('11') and  t.aaa036='11" + aaa036s + "'";
/*     */       } 
/*     */       
/*  74 */       sql = String.valueOf(sql) + "and exists (select 1 from ae10 f,aa10 g where f.aaz001=d.aaz001  and g.aaa100='AAA112' and f.aab301=g.aaa102 and g.aaa105='" + aaa111 + "')";
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     List<MinorAilmentsDTO> items = new ArrayList<MinorAilmentsDTO>();
/*  85 */     MinorAilmentsDTO dto = null;
/*     */     
/*  87 */     CommonQueryBS query = new CommonQueryBS();
/*  88 */     query.setConnection(sess.connection());
/*  89 */     query.setQuerySQL(sql);
/*  90 */     Vector<?> vector = query.query();
/*  91 */     Iterator<?> iterator = vector.iterator();
/*  92 */     while (iterator.hasNext()) {
/*  93 */       HashMap tmp = (HashMap)iterator.next();
/*  94 */       dto = new MinorAilmentsDTO();
/*  95 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  96 */       items.add(dto);
/*     */     } 
/*     */     
/*  99 */     return items;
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
/*     */   public Object save() throws AppException {
/* 113 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 116 */     for (MinorAilmentsSaveDTO dto : this.list_dto) {
/*     */       
/* 118 */       StringBuffer sb = new StringBuffer(" from Ic15 a where a.aac001=" + dto.getAac001() + " and a.aaz308= " + dto.getAaz308());
/* 119 */       String hql = sb.toString();
/* 120 */       Query query = session.createQuery(hql);
/*     */       
/* 122 */       List<Ic15> list = query.list();
/* 123 */       Ic15 ic15 = list.get(0);
/* 124 */       ic15.setAae100("1");
/* 125 */       ic15.setAaz308old(dto.getAaz308old());
/* 126 */       session.update(ic15);
/*     */     } 
/*     */     
/* 129 */     session.flush();
/* 130 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MinorAilmentsDTO findac60(Long aac001) throws AppException {
/* 141 */     MinorAilmentsDTO dto = new MinorAilmentsDTO();
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='11'";
/* 144 */     Query query = sess.createQuery(hql);
/* 145 */     query.setLong("aac001", aac001.longValue());
/* 146 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 147 */     CopyIgnoreProperty.copy(ac60, dto);
/* 148 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MinorAilmentsDTO findac602(Long aac001) throws AppException {
/* 157 */     MinorAilmentsDTO dto = new MinorAilmentsDTO();
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10'";
/* 160 */     Query query = sess.createQuery(hql);
/* 161 */     query.setLong("aac001", aac001.longValue());
/* 162 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/* 163 */     CopyIgnoreProperty.copy(ac60, dto);
/* 164 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\MinorAilmentsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
