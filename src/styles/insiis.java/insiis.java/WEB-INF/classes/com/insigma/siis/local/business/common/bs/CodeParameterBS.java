/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CodeParameterDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CodeParameterItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa09;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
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
/*     */   private List<CodeParameterItemDTO> delList;
/*     */   
/*     */   public List<CodeParameterItemDTO> getList() {
/*  26 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<CodeParameterItemDTO> list) {
/*  30 */     this.list = list;
/*     */   }
/*     */   
/*     */   public List<CodeParameterItemDTO> getDelList() {
/*  34 */     return this.delList;
/*     */   }
/*     */   
/*     */   public void setDelList(List<CodeParameterItemDTO> delList) {
/*  38 */     this.delList = delList;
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
/*     */   public List<CodeParameterDTO> loadBasicMessage() throws AppException {
/*  51 */     HBSession session = HBUtil.getHBSession();
/*  52 */     String hql = "from Aa09 a order by a.aaa100";
/*  53 */     Query query = session.createQuery(hql);
/*  54 */     List<Aa09> list = query.list();
/*     */     
/*  56 */     List<CodeParameterDTO> items = new ArrayList<CodeParameterDTO>();
/*     */     
/*  58 */     for (Aa09 a : list) {
/*  59 */       CodeParameterDTO dto = new CodeParameterDTO();
/*  60 */       BeanUtil.propertyCopy(a, dto);
/*  61 */       items.add(dto);
/*     */     } 
/*     */     
/*  64 */     return items;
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
/*     */   public List<CodeParameterItemDTO> loadParameterMessage(String aaa100) throws AppException {
/*  77 */     HBSession session = HBUtil.getHBSession();
/*  78 */     String hql = "from Aa10 a where a.aaa100=:aaa100 order by a.aaa102";
/*  79 */     Query query = session.createQuery(hql);
/*  80 */     query.setString("aaa100", aaa100);
/*  81 */     List<Aa10> list = query.list();
/*     */     
/*  83 */     List<CodeParameterItemDTO> items = new ArrayList<CodeParameterItemDTO>();
/*     */     
/*  85 */     for (Aa10 a : list) {
/*  86 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/*  87 */       BeanUtil.propertyCopy(a, dto);
/*  88 */       dto.setFlag(new Long(0L));
/*  89 */       items.add(dto);
/*     */     } 
/*     */     
/*  92 */     return items;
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
/*     */   public void addParameter(CodeParameterDTO dto) throws AppException {
/* 105 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 107 */     String hql = "from Aa09 a where a.aaa100=:aaa100";
/* 108 */     Query query = session.createQuery(hql);
/* 109 */     query.setString("aaa100", dto.getAaa100());
/* 110 */     Aa09 aa09 = (Aa09)query.uniqueResult();
/*     */     
/* 112 */     if (aa09 != null) {
/* 113 */       throw new AppException("鏂板鐨勪唬鐮佸凡缁忓瓨鍦紒");
/*     */     }
/*     */     
/* 116 */     aa09 = new Aa09();
/* 117 */     aa09.setAaa100(dto.getAaa100());
/* 118 */     aa09.setAaa101(dto.getAaa101());
/* 119 */     aa09.setAaa104("1");
/* 120 */     session.save(aa09);
/* 121 */     session.flush();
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
/*     */   public void deleteParameter(String aaa100) throws AppException {
/* 135 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 137 */     String hql = "from Aa10 a where a.aaa100=:aaa100";
/* 138 */     Query query = session.createQuery(hql);
/* 139 */     query.setString("aaa100", aaa100);
/* 140 */     List<Aa10> list = query.list();
/*     */     
/* 142 */     for (Aa10 a : list) {
/* 143 */       session.delete(a);
/*     */     }
/*     */     
/* 146 */     hql = "from Aa09 a where a.aaa100=:aaa100";
/* 147 */     query = session.createQuery(hql);
/* 148 */     query.setString("aaa100", aaa100);
/* 149 */     Aa09 aa09 = (Aa09)query.uniqueResult();
/*     */     
/* 151 */     session.delete(aa09);
/* 152 */     session.flush();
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
/*     */   public Object save() throws AppException {
/* 165 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 167 */     for (CodeParameterItemDTO dto : this.delList) {
/* 168 */       if (dto.getFlag().longValue() != 1L) {
/* 169 */         Aa10 aa10 = new Aa10();
/* 170 */         BeanUtil.propertyCopy(dto, aa10);
/* 171 */         session.delete(aa10);
/* 172 */         session.flush();
/*     */       } 
/*     */     } 
/*     */     
/* 176 */     for (CodeParameterItemDTO dto : this.list) {
/* 177 */       if (dto.getFlag().longValue() == 1L) {
/* 178 */         Aa10 aa10 = new Aa10();
/* 179 */         BeanUtil.propertyCopy(dto, aa10);
/* 180 */         aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ093"))));
/* 181 */         session.save(aa10);
/* 182 */         session.flush(); continue;
/* 183 */       }  if (dto.getFlag().longValue() == 2L) {
/* 184 */         Aa10 aa10 = new Aa10();
/* 185 */         BeanUtil.propertyCopy(dto, aa10);
/* 186 */         session.update(aa10);
/* 187 */         session.flush();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 193 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\CodeParameterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
