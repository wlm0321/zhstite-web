/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace4;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace4Id;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustItemSaveDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BatchAdjustItemSettingBS
/*     */   extends BSSupport implements IEvent {
/*     */   private BatchAdjustItemSaveDTO saveDTO;
/*     */   
/*     */   public BatchAdjustItemSaveDTO getSaveDTO() {
/*  21 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BatchAdjustItemSaveDTO saveDTO) {
/*  25 */     this.saveDTO = saveDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchAdjustItemDTO> loadAllBatchAdjustItems(String eae003) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     String hql = "from Ace4 a where a.id.eae003=:eae003 and a.id.eae015 like 'ac61.a%'";
/*  37 */     Query query = sess.createQuery(hql);
/*  38 */     if (eae003 == null || eae003.equals("null")) {
/*  39 */       query.setString("eae003", "RT");
/*     */     } else {
/*  41 */       query.setString("eae003", eae003);
/*     */     } 
/*  43 */     List<Ace4> list_ace4 = query.list();
/*     */     
/*  45 */     List<BatchAdjustItemDTO> list = new ArrayList<BatchAdjustItemDTO>();
/*     */     
/*  47 */     for (Ace4 ace4 : list_ace4) {
/*  48 */       BatchAdjustItemDTO dto = new BatchAdjustItemDTO();
/*  49 */       dto.setEae015(ace4.getId().getEae015());
/*  50 */       dto.setEae016(ace4.getEae016());
/*  51 */       dto.setFlag("0");
/*  52 */       list.add(dto);
/*     */     } 
/*     */     
/*  55 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     if (this.saveDTO.getAaa000().trim().equals("1")) {
/*  62 */       for (BatchAdjustItemDTO dto : this.saveDTO.getDeleteList()) {
/*  63 */         Ace4 ace4 = new Ace4();
/*  64 */         Ace4Id id = new Ace4Id();
/*  65 */         id.setEae003(this.saveDTO.getEae003());
/*  66 */         id.setEae015(dto.getEae015());
/*  67 */         ace4.setId(id);
/*  68 */         ace4.setEae016(dto.getEae016());
/*  69 */         ace4.setEae032("2");
/*  70 */         sess.delete(ace4);
/*     */       } 
/*  72 */       sess.flush();
/*     */       
/*  74 */       for (BatchAdjustItemDTO dto : this.saveDTO.getList()) {
/*  75 */         Ace4 ace4 = new Ace4();
/*  76 */         Ace4Id id = new Ace4Id();
/*  77 */         id.setEae003(this.saveDTO.getEae003());
/*  78 */         id.setEae015(dto.getEae015());
/*  79 */         ace4.setId(id);
/*  80 */         ace4.setEae016(dto.getEae016());
/*  81 */         ace4.setEae032("2");
/*  82 */         sess.save(ace4);
/*     */       } 
/*  84 */     } else if (this.saveDTO.getAaa000().trim().equals("0")) {
/*  85 */       for (BatchAdjustItemDTO dto : this.saveDTO.getDeleteList()) {
/*  86 */         Ace4 ace4 = new Ace4();
/*  87 */         Ace4Id id = new Ace4Id();
/*  88 */         id.setEae003("RT");
/*  89 */         id.setEae015(dto.getEae015());
/*  90 */         ace4.setId(id);
/*  91 */         ace4.setEae016(dto.getEae016());
/*  92 */         ace4.setEae032("2");
/*  93 */         sess.delete(ace4);
/*     */       } 
/*  95 */       sess.flush();
/*     */       
/*  97 */       for (BatchAdjustItemDTO dto : this.saveDTO.getList()) {
/*  98 */         Ace4 ace4 = new Ace4();
/*  99 */         Ace4Id id = new Ace4Id();
/* 100 */         id.setEae003("RT");
/* 101 */         id.setEae015(dto.getEae015());
/* 102 */         ace4.setId(id);
/* 103 */         ace4.setEae016(dto.getEae016());
/* 104 */         ace4.setEae032("2");
/* 105 */         sess.save(ace4);
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BatchAdjustItemSettingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
