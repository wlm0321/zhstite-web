/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralLogoutDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralLogoutSaveDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RuralLogoutBS
/*     */   extends BSSupport implements IEvent {
/*     */   private List<RuralLogoutSaveDTO> items;
/*     */   
/*     */   public List<RuralLogoutSaveDTO> getItems() {
/*  26 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RuralLogoutSaveDTO> items) {
/*  30 */     this.items = items;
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
/*     */   public List<RuralLogoutDTO> loadBasicMessage(Long aaz001) throws AppException {
/*  44 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  46 */     CommonQueryBS query = new CommonQueryBS();
/*  47 */     query.setConnection(session.connection());
/*     */     
/*  49 */     query.setQuerySQL("select a.aac001,a.eac001,a.aac003,a.aac004,a.aae135, floor(a.aac006/10000)||'-'||floor(mod(a.aac006,10000)/100)||'-'||mod(a.aac006,100) aac006, b.aac008,d.aae058,to_char(d.eae046,'yyyy-MM-dd') eae046,a.aae006,a.aae013 from ac01 a,ac02 b,ac20 c,acn1 d where c.aaz001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  54 */         aaz001 + " and c.aac001=b.aac001 and a.aac001=b.aac001 and d.aac001=a.aac001 and b.aae140='14' and c.aae140='14' and d.aae140='14' and b.eac070='0' and b.aac008='1' order by a.eac001");
/*     */     
/*  56 */     Vector<?> vector = query.query();
/*  57 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  59 */     List<RuralLogoutDTO> list = new ArrayList<RuralLogoutDTO>();
/*     */     
/*  61 */     while (iterator.hasNext()) {
/*  62 */       HashMap obj = (HashMap)iterator.next();
/*  63 */       RuralLogoutDTO dto = new RuralLogoutDTO();
/*  64 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/*  65 */       list.add(dto);
/*     */     } 
/*     */     
/*  68 */     return list;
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
/*     */   public List<RuralLogoutDTO> loadBasicMessage1(Long aac001) throws AppException {
/*  82 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  84 */     CommonQueryBS query = new CommonQueryBS();
/*  85 */     query.setConnection(session.connection());
/*     */     
/*  87 */     query.setQuerySQL("select a.aac001,a.eac001,a.aac003,a.aac004,a.aae135, floor(a.aac006/10000)||'-'||floor(mod(a.aac006,10000)/100)||'-'||mod(a.aac006,100) aac006, b.aac008,d.aae058,to_char(d.eae046,'yyyy-MM-dd') eae046,a.aae006,a.aae013 from ac01 a,ac02 b,ac20 c,acn1 d where a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  92 */         aac001 + " and c.aac001=b.aac001 and a.aac001=b.aac001 and d.aac001=a.aac001 and b.aae140='14' and c.aae140='14' and d.aae140='14' and b.eac070='0' and b.aac008='1' order by a.eac001");
/*     */     
/*  94 */     Vector<?> vector = query.query();
/*  95 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  97 */     List<RuralLogoutDTO> list = new ArrayList<RuralLogoutDTO>();
/*     */     
/*  99 */     while (iterator.hasNext()) {
/* 100 */       HashMap obj = (HashMap)iterator.next();
/* 101 */       RuralLogoutDTO dto = new RuralLogoutDTO();
/* 102 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/* 103 */       list.add(dto);
/*     */     } 
/*     */     
/* 106 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 111 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 113 */     String hql = null;
/* 114 */     Query query = null;
/*     */     
/* 116 */     for (RuralLogoutSaveDTO dto : this.items) {
/*     */       
/* 118 */       hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 ='14'";
/* 119 */       query = session.createQuery(hql);
/* 120 */       query.setLong("aac001", dto.getAac001().longValue());
/* 121 */       Ac02 ac02 = (Ac02)query.uniqueResult();
/* 122 */       ac02.setAac008("4");
/* 123 */       session.update(ac02);
/*     */       
/* 125 */       hql = "from Ac20 a where a.aaz159=:aaz159";
/* 126 */       query = session.createQuery(hql);
/* 127 */       query.setLong("aaz159", ac02.getAaz159().longValue());
/* 128 */       Ac20 ac20 = (Ac20)query.uniqueResult();
/* 129 */       ac20.setAac031("3");
/* 130 */       session.update(ac20);
/*     */       
/* 132 */       session.flush();
/*     */     } 
/*     */     
/* 135 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralLogoutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
