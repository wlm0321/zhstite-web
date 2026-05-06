/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kai1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConceitedMaintainEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private ConceitedMaintainDTO maindto;
/*     */   private List<Kai1> kai1list;
/*     */   private Long aaz308;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  31 */     eventDto.setAaz002(this.maindto.getAaz002());
/*  32 */     eventDto.setAaz309("KAI1");
/*     */     
/*     */     try {
/*  35 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  36 */     } catch (Exception e) {
/*  37 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  39 */     Kai1 kai1 = new Kai1();
/*  40 */     kai1.setAaz308(aaz308);
/*  41 */     kai1.setAaz002(this.maindto.getAaz002());
/*  42 */     kai1.setAaz237(Long.valueOf(this.maindto.getAaa102()));
/*  43 */     kai1.setAka065(this.maindto.getAaa103());
/*  44 */     kai1.setAka069(this.maindto.getAaa105());
/*  45 */     kai1.setAaz093(this.maindto.getAaz093());
/*  46 */     kai1.setAae127(this.maindto.getSxsj());
/*  47 */     kai1.setAae100("1");
/*  48 */     kai1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  49 */     kai1.setAae036(HBUtil.getSysdate());
/*  50 */     session.save(kai1);
/*  51 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  59 */     Query query = HBUtil.getHBSession().createQuery(
/*  60 */         "from Kai1 a where a.aaz308=:aaz308");
/*  61 */     query.setLong("aaz308", aaz308.longValue());
/*  62 */     this.kai1list = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  70 */     HBSession session = HBUtil.getHBSession();
/*  71 */     ConceitedMaintainBS bs = new ConceitedMaintainBS();
/*  72 */     if (this.kai1list.size() > 0) {
/*  73 */       for (int i = 0; i < this.kai1list.size(); i++) {
/*  74 */         Kai1 kai1 = new Kai1();
/*  75 */         kai1 = this.kai1list.get(i);
/*  76 */         ConceitedMaintainDTO dto = new ConceitedMaintainDTO();
/*  77 */         dto.setAaa102(kai1.getAaz237().toString());
/*  78 */         dto.setAaa103(kai1.getAka065());
/*  79 */         dto.setAaa105(kai1.getAka069());
/*  80 */         dto.setSxsj(kai1.getAae127());
/*  81 */         dto.setAaz093(kai1.getAaz093());
/*  82 */         Query aa10query = session.createQuery("from Aa10 a where a.aaa100='AKA065' and a.aaa102=:aaa102 and a.aae100='1'");
/*  83 */         aa10query.setString("aaa102", dto.getAaa102());
/*  84 */         List<Aa10> aa10List = aa10query.list();
/*  85 */         if (aa10List.size() > 0) {
/*     */           try {
/*  87 */             bs.update(dto);
/*  88 */           } catch (SQLException e) {
/*     */             
/*  90 */             e.printStackTrace();
/*     */           } 
/*     */         } else {
/*  93 */           bs.save(dto);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConceitedMaintainDTO getMaindto() {
/* 103 */     return this.maindto;
/*     */   }
/*     */   
/*     */   public void setMaindto(ConceitedMaintainDTO maindto) {
/* 107 */     this.maindto = maindto;
/*     */   }
/*     */   
/*     */   public List<Kai1> getKai1list() {
/* 111 */     return this.kai1list;
/*     */   }
/*     */   
/*     */   public void setKai1list(List<Kai1> kai1list) {
/* 115 */     this.kai1list = kai1list;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 119 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 123 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\ConceitedMaintainEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
