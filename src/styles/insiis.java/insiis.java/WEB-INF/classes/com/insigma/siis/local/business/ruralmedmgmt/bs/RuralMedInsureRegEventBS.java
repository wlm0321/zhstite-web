/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Aan1;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ 
/*     */ public class RuralMedInsureRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private List<RuralMedInsureDTO> list;
/*     */   
/*     */   public Object save() throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query queryAan1 = sess.createQuery("from Aan1 a");
/*  34 */     List<Aan1> Aan1list = queryAan1.list();
/*  35 */     String eae049 = "";
/*  36 */     for (RuralMedInsureDTO i : this.list) {
/*     */       
/*  38 */       Query queryAc06 = sess.createQuery("from Ac06 a where a.eaz089=:eaz089");
/*  39 */       queryAc06.setLong("eaz089", i.getEaz089().longValue());
/*  40 */       Ac06 ac06 = queryAc06.list().get(0);
/*  41 */       Ac07 ac07 = new Ac07();
/*  42 */       BeanUtil.propertyCopy(ac06, ac07);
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
/*  55 */       if (ac07.getEac094().equals("0") && ac07.getEac048().equals("0") && 
/*  56 */         ac07.getEac095().equals("0") && ac07.getEac096().equals("0") && 
/*  57 */         ac07.getEac097().equals("0") && ac07.getEac098().equals("0")) {
/*  58 */         eae049 = "3";
/*     */       }
/*  60 */       else if (!ac07.getEac097().equals("0") || !ac07.getEac098().equals("0")) {
/*  61 */         eae049 = "2";
/*     */       } else {
/*  63 */         eae049 = "1";
/*     */       } 
/*     */       
/*  66 */       if (i.getEaz090().equals("0")) {
/*  67 */         ac07.setAaz289(Long.valueOf(0L));
/*     */       } else {
/*     */         
/*  70 */         for (Aan1 aan1 : Aan1list) {
/*  71 */           if (aan1.getId().getAae140().equals(i.getEaz090()) && aan1.getId().getEae049().equals(eae049)) {
/*  72 */             ac07.setAaz289(aan1.getAaz289());
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*  77 */       if (ac07.getAaz289() == null) {
/*  78 */         throw new AppException("鎴峰彿锛? + ac07.getEaz088() + ",濮撳悕锛? + 
/*  79 */             ac07.getAac003() + ",韬唤璇侊細" + ac07.getAae135() + "鏈壘鍒板搴旂即璐规。娆★紒");
/*     */       }
/*  81 */       ac07.setEac114(i.getEac114());
/*  82 */       ac07.setEaz090(i.getEaz090());
/*  83 */       ac07.setEac099(i.getEac099());
/*  84 */       ac07.setAaz308(i.getAaz308());
/*  85 */       sess.save(ac07);
/*  86 */       ac06.setEac100("1");
/*  87 */       sess.update(ac06);
/*     */     } 
/*     */     
/*  90 */     return null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralMedInsureDTO> getList() {
/* 224 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<RuralMedInsureDTO> list) {
/* 228 */     this.list = list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedInsureRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
