/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa09;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CodeParameterDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CodeParameterItemDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class CodeParameterBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<CodeParameterItemDTO> list;
/*     */   private List<CodeParameterItemDTO> list2;
/*     */   private List<CodeParameterItemDTO> delList;
/*     */   
/*     */   public List<CodeParameterItemDTO> getList() {
/*  27 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<CodeParameterItemDTO> list) {
/*  31 */     this.list = list;
/*     */   }
/*     */   
/*     */   public List<CodeParameterItemDTO> getDelList() {
/*  35 */     return this.delList;
/*     */   }
/*     */   
/*     */   public void setDelList(List<CodeParameterItemDTO> delList) {
/*  39 */     this.delList = delList;
/*     */   }
/*     */   
/*     */   public List<CodeParameterItemDTO> getList2() {
/*  43 */     return this.list2;
/*     */   }
/*     */   
/*     */   public void setList2(List<CodeParameterItemDTO> list2) {
/*  47 */     this.list2 = list2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CodeParameterDTO> loadBasicMessage() throws AppException {
/*  56 */     HBSession session = HBUtil.getHBSession();
/*  57 */     String hql = "From Aa10 Where aaa100='AAB301' And aaa102 In ('330402','330403','330411') Order By aaa102";
/*  58 */     Query query = session.createQuery(hql);
/*  59 */     List<Aa10> list = query.list();
/*     */     
/*  61 */     List<CodeParameterDTO> items = new ArrayList<CodeParameterDTO>();
/*     */     
/*  63 */     for (Aa10 a : list) {
/*  64 */       CodeParameterDTO dto = new CodeParameterDTO();
/*  65 */       BeanUtil.propertyCopy(a, dto);
/*  66 */       items.add(dto);
/*     */     } 
/*     */     
/*  69 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CodeParameterItemDTO> loadParameterMessage(String aaa100, String aaa102) throws AppException {
/*  78 */     HBSession session = HBUtil.getHBSession();
/*  79 */     String hql = "from Aa10 a where a.aaa100=:aaa100 and a.aaa105=:aaa102 order by a.aaa102";
/*  80 */     Query query = session.createQuery(hql);
/*  81 */     query.setString("aaa100", aaa100);
/*  82 */     query.setString("aaa102", aaa102);
/*  83 */     List<Aa10> list = query.list();
/*     */     
/*  85 */     List<CodeParameterItemDTO> items = new ArrayList<CodeParameterItemDTO>();
/*     */     
/*  87 */     for (Aa10 a : list) {
/*  88 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/*  89 */       BeanUtil.propertyCopy(a, dto);
/*  90 */       dto.setFlag(new Long(0L));
/*  91 */       items.add(dto);
/*     */     } 
/*     */     
/*  94 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteParameter(String aaa100) throws AppException {
/* 105 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 107 */     String hql = "from Aa10 a where a.aaa100=:aaa100";
/* 108 */     Query query = session.createQuery(hql);
/* 109 */     query.setString("aaa100", aaa100);
/* 110 */     List<Aa10> list = query.list();
/*     */     
/* 112 */     for (Aa10 a : list) {
/* 113 */       session.delete(a);
/*     */     }
/*     */     
/* 116 */     hql = "from Aa09 a where a.aaa100=:aaa100";
/* 117 */     query = session.createQuery(hql);
/* 118 */     query.setString("aaa100", aaa100);
/* 119 */     Aa09 aa09 = (Aa09)query.uniqueResult();
/*     */     
/* 121 */     session.delete(aa09);
/* 122 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 131 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 133 */     for (CodeParameterItemDTO dto : this.delList) {
/* 134 */       if (dto.getFlag().longValue() != 1L) {
/* 135 */         Aa10 aa10 = new Aa10();
/* 136 */         BeanUtil.propertyCopy(dto, aa10);
/* 137 */         session.delete(aa10);
/* 138 */         session.flush();
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     for (CodeParameterItemDTO dto : this.list) {
/* 143 */       if (dto.getFlag().longValue() == 1L) {
/* 144 */         Aa10 aa10 = new Aa10();
/* 145 */         BeanUtil.propertyCopy(dto, aa10);
/* 146 */         aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ093"))));
/* 147 */         session.save(aa10);
/* 148 */         session.flush(); continue;
/* 149 */       }  if (dto.getFlag().longValue() == 2L) {
/* 150 */         Aa10 aa10 = new Aa10();
/* 151 */         BeanUtil.propertyCopy(dto, aa10);
/* 152 */         session.update(aa10);
/* 153 */         session.flush();
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     for (CodeParameterItemDTO dto : this.list2) {
/* 158 */       if (dto.getFlag().longValue() == 1L) {
/* 159 */         Aa10 aa10 = new Aa10();
/* 160 */         BeanUtil.propertyCopy(dto, aa10);
/* 161 */         aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ093"))));
/* 162 */         session.save(aa10);
/* 163 */         session.flush(); continue;
/* 164 */       }  if (dto.getFlag().longValue() == 2L) {
/* 165 */         Aa10 aa10 = new Aa10();
/* 166 */         BeanUtil.propertyCopy(dto, aa10);
/* 167 */         session.update(aa10);
/* 168 */         session.flush();
/*     */       } 
/*     */     } 
/* 171 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\CodeParameterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
