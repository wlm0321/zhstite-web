/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac09;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WindowInsureModifyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedTypeAlterDTO rurmedalertDTO;
/*     */   private Ac09 ac09;
/*     */   
/*     */   public Object save() throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     Ac09 ac09 = new Ac09();
/*  30 */     BeanUtil.propertyCopy(this.rurmedalertDTO, ac09);
/*  31 */     ac09.setAae035(DateUtil.sysDateToNum());
/*  32 */     if (this.rurmedalertDTO.getEaz090().equals("0")) {
/*  33 */       ac09.setAaz289(Long.valueOf(0L));
/*     */     } else {
/*     */       
/*  36 */       Ac06 ac06 = (Ac06)sess.load(Ac06.class, ac09.getEaz089());
/*  37 */       String eae049 = "";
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
/*  48 */       if (ac06.getEac094().equals("0") && ac06.getEac048().equals("0") && 
/*  49 */         ac06.getEac095().equals("0") && ac06.getEac096().equals("0") && 
/*  50 */         ac06.getEac097().equals("0") && ac06.getEac098().equals("0")) {
/*  51 */         eae049 = "3";
/*     */       
/*     */       }
/*  54 */       else if (!ac06.getEac097().equals("0") || !ac06.getEac098().equals("0")) {
/*  55 */         eae049 = "2";
/*     */       } else {
/*     */         
/*  58 */         eae049 = "1";
/*     */       } 
/*     */       
/*  61 */       Query queryAan1 = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/*  62 */       queryAan1.setString("aae140", ac09.getEaz090());
/*  63 */       queryAan1.setString("eae049", eae049);
/*  64 */       List<Long> listAaz289 = queryAan1.list();
/*  65 */       if (listAaz289.size() <= 0) {
/*  66 */         throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*     */       }
/*  68 */       ac09.setAaz289(listAaz289.get(0));
/*  69 */       sess.save(ac09);
/*     */     } 
/*  71 */     return null;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     this.ac09 = (Ac09)sess.load(Ac09.class, aaz308);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Query query = sess.createQuery("from Ac07 a where a.eaz089=:eaz089 and a.aae001=:aae001");
/*  81 */     query.setLong("eaz089", this.ac09.getEaz089().longValue());
/*  82 */     query.setLong("aae001", this.ac09.getAae001().longValue());
/*  83 */     List<Ac07> listAc07 = query.list();
/*  84 */     if (listAc07.size() <= 0) {
/*  85 */       throw new AppException("鏈壘鍒拌骞村害浜哄憳鍙備繚淇℃伅锛?);
/*     */     }
/*  87 */     Ac07 ac07 = listAc07.get(0);
/*  88 */     ac07.setEaz090(this.ac09.getEaz090());
/*  89 */     ac07.setAaz289(this.ac09.getAaz289());
/*  90 */     ac07.setEac114("0");
/*  91 */     sess.update(ac07);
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
/*     */   public RuralMedInsureDTO getInsInfo(String aae135, Long aae001) throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/* 104 */     Query query = sess.createQuery("from Ac07 a where a.aae135=:aae135 and a.aae001=:aae001");
/* 105 */     query.setString("aae135", aae135);
/* 106 */     query.setLong("aae001", aae001.longValue());
/* 107 */     List<Ac07> listAc07 = query.list();
/* 108 */     if (listAc07.size() <= 0) {
/* 109 */       throw new AppException("鏈壘鍒拌骞村害浜哄憳鍙備繚淇℃伅锛?);
/*     */     }
/* 111 */     RuralMedInsureDTO dto = new RuralMedInsureDTO();
/* 112 */     BeanUtil.propertyCopy(listAc07.get(0), dto);
/* 113 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/* 114 */     queryEab009.setString("aaa102", dto.getEaz076());
/* 115 */     List<String> list = queryEab009.list();
/* 116 */     if (list.size() <= 0) {
/* 117 */       throw new AppException("鏈壘鍒伴晣琛椾俊鎭?);
/*     */     }
/* 119 */     dto.setEab009(list.get(0));
/* 120 */     return dto;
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
/*     */   public Long getAaz289(String eaz090, String eae049) throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     Query query = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/* 134 */     query.setString("aae140", eaz090);
/* 135 */     query.setString("eae049", eae049);
/* 136 */     List<Long> list = query.list();
/* 137 */     if (list.size() <= 0) {
/* 138 */       throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*     */     }
/* 140 */     return list.get(0);
/*     */   }
/*     */   
/*     */   public RuralMedTypeAlterDTO getRurmedalertDTO() {
/* 144 */     return this.rurmedalertDTO;
/*     */   }
/*     */   public void setRurmedalertDTO(RuralMedTypeAlterDTO rurmedalertDTO) {
/* 147 */     this.rurmedalertDTO = rurmedalertDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\WindowInsureModifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
