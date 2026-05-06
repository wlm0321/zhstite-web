/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.oldage.bs.DeadPersonReturnDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.DeadPersonReturnSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac82return;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac83return;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeadPersonReturnBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<DeadPersonReturnSaveDTO> items;
/*     */   
/*     */   public List<DeadPersonReturnSaveDTO> getItems() {
/*  31 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<DeadPersonReturnSaveDTO> items) {
/*  35 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public DeadPersonReturnDTO basicVerify(Long aac001) throws AppException {
/*  40 */     DeadPersonReturnDTO dto = new DeadPersonReturnDTO();
/*     */     
/*  42 */     HBSession session = HBUtil.getHBSession();
/*  43 */     String hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10','11','13','16')";
/*  44 */     Query query = session.createQuery(hql);
/*  45 */     query.setLong("aac001", aac001.longValue());
/*  46 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  48 */     if (ic10 == null) {
/*  49 */       throw new AppException("璇ヤ汉鍛樺湪绂婚€€浼戜汉鍛樺熀纭€妗ｆ鏈壘鍒帮紒");
/*     */     }
/*     */ 
/*     */     
/*  53 */     String hql1 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','13','16')";
/*  54 */     Query query1 = session.createQuery(hql1);
/*  55 */     query1.setLong("aac001", aac001.longValue());
/*     */     
/*  57 */     Ac60 ac60 = (Ac60)query1.uniqueResult();
/*     */     
/*  59 */     if (ac60 == null) {
/*  60 */       throw new AppException("璇ヤ汉鍛樺湪瀹氭湡寰呴亣鍙戞斁妗ｆ鏈壘鍒帮紒");
/*     */     }
/*     */     
/*  63 */     CopyIgnoreProperty.copy(ac60, dto);
/*  64 */     CopyIgnoreProperty.copy(ic10, dto);
/*     */     
/*  66 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  67 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  68 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  69 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/*  71 */     return dto;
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
/*     */   public Object save() throws AppException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 124 */     for (int i = 0; i < this.items.size(); i++) {
/* 125 */       Query ac82Query = HBUtil.getHBSession().createQuery(" from Ac82 t where  t.eaz047=:eaz047");
/* 126 */       ac82Query.setLong("eaz047", ((DeadPersonReturnSaveDTO)this.items.get(i)).getEaz047().longValue());
/* 127 */       Ac82 ac82 = ac82Query.list().get(0);
/*     */       
/* 129 */       Long eaz047 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ047")));
/* 130 */       Ac82return ac82return = new Ac82return();
/* 131 */       CopyIgnoreProperty.copy(ac82, ac82return);
/* 132 */       ac82return.setAaz308back(((DeadPersonReturnSaveDTO)this.items.get(i)).getAaz308());
/* 133 */       ac82return.setAaz002(((DeadPersonReturnSaveDTO)this.items.get(i)).getAaz002());
/* 134 */       ac82return.setAaz408(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ408"))));
/* 135 */       ac82return.setEac046(Double.valueOf(ac82return.getEac046().doubleValue() * -1.0D));
/* 136 */       ac82return.setEaz047(eaz047);
/* 137 */       sess.save(ac82return);
/*     */       
/* 139 */       Ac82 ac82new = new Ac82();
/* 140 */       CopyIgnoreProperty.copy(ac82return, ac82new);
/* 141 */       ac82new.setAaz308(ac82return.getAaz308back());
/* 142 */       sess.save(ac82new);
/*     */       
/* 144 */       Query ac83Query = HBUtil.getHBSession().createQuery("from Ac83 t where t.eaz047=:eaz047");
/* 145 */       ac83Query.setLong("eaz047", ((DeadPersonReturnSaveDTO)this.items.get(i)).getEaz047().longValue());
/* 146 */       List<Ac83> ac83Lst = ac83Query.list();
/* 147 */       for (int j = 0; j < ac83Lst.size(); j++) {
/* 148 */         Ac83 ac83 = ac83Lst.get(j);
/* 149 */         Ac83return ac83return = new Ac83return();
/* 150 */         CopyIgnoreProperty.copy(ac83, ac83return);
/* 151 */         ac83return.setAaz408(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ408"))));
/* 152 */         ac83return.setAae019(Double.valueOf(ac83return.getAae019().doubleValue() * -1.0D));
/* 153 */         ac83return.setEaz047(eaz047);
/* 154 */         sess.save(ac83return);
/*     */         
/* 156 */         Ac83 ac83new = new Ac83();
/* 157 */         CopyIgnoreProperty.copy(ac83return, ac83new);
/* 158 */         ac83new.setEaz048(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ048"))));
/* 159 */         sess.save(ac83new);
/*     */       } 
/*     */     } 
/*     */     
/* 163 */     sess.flush();
/* 164 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\DeadPersonReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
