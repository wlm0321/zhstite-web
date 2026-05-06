/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.dependant.bs.SurvivalRegDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca4;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ public class SurvivalRegBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private SurvivalRegDTO RegDTO;
/*     */   private Long aaz308;
/*     */   
/*     */   public SurvivalRegDTO getRegDTO() {
/*  38 */     return this.RegDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRegDTO(SurvivalRegDTO regDTO) {
/*  43 */     this.RegDTO = regDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public SurvivalRegDTO findPersonInfo(Long aac001, Long aae001) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query query = sess.createQuery("select a from Lca5 a,Lca4 b where a.id.aac001=:aac001 and a.id.aaz308=b.aaz308 and b.aae001=:aae001");
/*  50 */     query.setLong("aac001", aac001.longValue());
/*  51 */     query.setLong("aae001", aae001.longValue());
/*  52 */     if (query.list().size() > 0) {
/*  53 */       throw new AppException("璇ヤ汉鍛樿骞村害宸茶繘琛岀櫥璁帮紒");
/*     */     }
/*  55 */     query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 like '9%'");
/*  56 */     query.setLong("aac001", aac001.longValue());
/*  57 */     List<Ac60> list = query.list();
/*  58 */     if (list.size() < 1)
/*  59 */       throw new AppException("鏈壘鍒颁汉鍛樼殑绀句細鏁戝姪淇℃伅锛?); 
/*  60 */     if (list.size() > 1) {
/*  61 */       throw new AppException("鎵惧埌浜哄憳瀛樺湪澶氭潯绀句細鏁戝姪淇℃伅锛?);
/*     */     }
/*  63 */     Ac60 ac60 = list.get(0);
/*  64 */     if (ac60.getAae116().equals("2")) {
/*  65 */       throw new AppException("璇ヤ汉鍛樼ぞ浼氭晳鍔╁緟閬囦负缁堟鐘舵€侊紒");
/*     */     }
/*  67 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/*  68 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ac60.getAaz001());
/*  69 */     SurvivalRegDTO dto = new SurvivalRegDTO();
/*  70 */     dto.setAaz001(ac60.getAaz001());
/*  71 */     dto.setAab001(ab01.getAab001());
/*  72 */     dto.setAab004(ae10.getAab004());
/*  73 */     dto.setEae003(ac60.getId().getEae003());
/*  74 */     dto.setAae005(ac60.getAae005());
/*  75 */     dto.setAae006(ac60.getAae006());
/*  76 */     dto.setAae007(ac60.getAae007());
/*  77 */     dto.setEae007(ac60.getEae007());
/*  78 */     dto.setAaz159(ac60.getAaz159());
/*  79 */     dto.setEac015(ac60.getEac015());
/*  80 */     dto.setEac016(ac60.getEac016());
/*     */     
/*  82 */     dto.setAae008(ac60.getAae008());
/*  83 */     dto.setAae010(ac60.getAae010());
/*  84 */     dto.setEaz049(ac60.getEaz049());
/*     */     
/*  86 */     query = sess.createQuery("from Ac80 a where a.aac001=:aac001  ");
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     List<Ac80> list_ac80 = query.list();
/*  89 */     if (list.size() < 1)
/*  90 */       throw new AppException("鏈壘鍒颁汉鍛樼殑绀句細鏁戝姪淇℃伅锛?); 
/*  91 */     if (list.size() > 1) {
/*  92 */       throw new AppException("鎵惧埌浜哄憳瀛樺湪澶氭潯绀句細鏁戝姪淇℃伅锛?);
/*     */     }
/*  94 */     Ac80 ac80 = list_ac80.get(0);
/*  95 */     dto.setEac049(ac80.getEac049());
/*  96 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query query = sess.createQuery("from Lca5  a where a.id.aaz308=:aaz308").setLong("aaz308", this.aaz308.longValue());
/* 104 */     List<Lca5> list = query.list();
/* 105 */     for (Lca5 lca5 : list) {
/* 106 */       query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003=:eae003");
/* 107 */       query.setLong("aac001", lca5.getId().getAac001().longValue());
/* 108 */       query.setString("eae003", lca5.getEae003());
/* 109 */       Ac60 ac60 = (Ac60)query.uniqueResult();
/* 110 */       ac60.setAae005(lca5.getAae005());
/* 111 */       ac60.setAae006(lca5.getAae006());
/* 112 */       ac60.setAae007(lca5.getAae007());
/* 113 */       sess.save(ac60);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 121 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 126 */     HBSession sess = HBUtil.getHBSession();
/* 127 */     Lca4 lca4 = new Lca4();
/* 128 */     CopyIgnoreProperty.copy(this.RegDTO, lca4);
/* 129 */     sess.save(lca4);
/* 130 */     Lca5 lca5 = new Lca5();
/* 131 */     Lca5Id lca5id = new Lca5Id();
/* 132 */     lca5id.setAac001(this.RegDTO.getAac001());
/* 133 */     lca5id.setAaz308(this.RegDTO.getAaz308());
/* 134 */     lca5.setId(lca5id);
/* 135 */     lca5.setAaz159(Long.valueOf(0L));
/* 136 */     lca5.setEae003(this.RegDTO.getEae003());
/* 137 */     lca5.setAaz001(this.RegDTO.getAaz001());
/* 138 */     lca5.setAae005(this.RegDTO.getAae005());
/* 139 */     lca5.setAae006(this.RegDTO.getAae006());
/* 140 */     lca5.setAae007(this.RegDTO.getAae007());
/* 141 */     sess.save(lca5);
/* 142 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getAaz308() {
/* 147 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 152 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\SurvivalRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
