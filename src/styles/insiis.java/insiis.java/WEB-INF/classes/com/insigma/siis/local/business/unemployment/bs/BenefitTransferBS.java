/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransferDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitTransferBS extends BSSupport {
/*     */   private BenefitTransferDTO dto;
/*     */   
/*     */   public List<BenefitTransferDTO> getItems() {
/*  30 */     return this.items;
/*     */   }
/*     */   private List<BenefitTransferDTO> items;
/*     */   public void setItems(List<BenefitTransferDTO> items) {
/*  34 */     this.items = items;
/*     */   }
/*     */   
/*     */   public BenefitTransferDTO getDto() {
/*  38 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(BenefitTransferDTO dto) {
/*  42 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TotalMonthsDTO calcTotalMonth(Long aac001) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     TotalMonthsDTO totalMonthsDTO = new TotalMonthsDTO();
/*     */     
/*  51 */     totalMonthsDTO = (new UnemploymentRegEventBS()).calcTotalMonth(aac001);
/*     */     
/*  53 */     List<UnemploymentPayFeeDTO> list2 = totalMonthsDTO.getPayFeeLst();
/*     */     
/*  55 */     Query query = sess.createQuery("from Jc20 a where a.aac001=:aac001 order by a.aae002 desc").setLong("aac001", aac001.longValue());
/*  56 */     List<Jc20> jc20List = query.list();
/*     */ 
/*     */     
/*  59 */     if (jc20List.size() > 0) {
/*     */       
/*  61 */       totalMonthsDTO.setAae013(((Jc20)jc20List.get(0)).getAae013());
/*     */     }
/*     */     else {
/*     */       
/*  65 */       totalMonthsDTO.setAae013("");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  72 */     CommonQueryBS query1 = new CommonQueryBS();
/*  73 */     query1.setConnection(sess.connection());
/*  74 */     query1.setQuerySQL("select * from jca2 a ,jc21 b where a.aaz308=b.aaz308 and a.eac071 in ('2','3') and a.aac001=" + aac001);
/*  75 */     Vector<?> vector1 = query1.query();
/*  76 */     Iterator<?> iterator1 = vector1.iterator();
/*     */ 
/*     */ 
/*     */     
/*  80 */     List<UnemploymentPayFeeDTO> list3 = new ArrayList<UnemploymentPayFeeDTO>();
/*  81 */     while (iterator1.hasNext()) {
/*  82 */       UnemploymentPayFeeDTO dto3 = new UnemploymentPayFeeDTO();
/*  83 */       HashMap tmp1 = (HashMap)iterator1.next();
/*  84 */       CopyIgnoreProperty.copyHashMap(tmp1, dto3);
/*     */       
/*  86 */       list3.add(dto3);
/*     */     } 
/*     */     
/*  89 */     for (UnemploymentPayFeeDTO dto : list2) {
/*  90 */       for (UnemploymentPayFeeDTO dto2 : list3) {
/*  91 */         if (dto.getAae041().intValue() == dto2.getAae041().intValue() && dto.getAae042().intValue() == dto2.getAae042().intValue()) {
/*  92 */           dto.setAaa101("宸茶浆绉?);
/*  93 */           dto.setFlag("1");
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*  99 */     CommonQueryBS query2 = new CommonQueryBS();
/* 100 */     query2.setConnection(sess.connection());
/*     */ 
/*     */     
/* 103 */     query2.setQuerySQL("select distinct a.aac001,b.aaz001,b.aae041,b.aae042,b.ajc092,b.ejc006 from (select aac001,aaz308 from jca6 union select aac001,aaz308 from jc20 union select aac001,aaz308 from jca2) a,jc21 b where a.aaz308=b.aaz308 and a.aac001=" + aac001 + " order by b.aae041");
/*     */     
/* 105 */     Vector<?> vector = query2.query();
/* 106 */     Iterator<?> iterator = vector.iterator();
/* 107 */     List<UnemploymentPayFeeDTO> payFeeLst1 = new ArrayList<UnemploymentPayFeeDTO>();
/* 108 */     while (iterator.hasNext()) {
/* 109 */       UnemploymentPayFeeDTO dto3 = new UnemploymentPayFeeDTO();
/* 110 */       HashMap tmp = (HashMap)iterator.next();
/* 111 */       CopyIgnoreProperty.copyHashMap(tmp, dto3);
/* 112 */       payFeeLst1.add(dto3);
/*     */     } 
/*     */     
/* 115 */     List<UnemploymentPayFeeDTO> upfList_new = new ArrayList<UnemploymentPayFeeDTO>();
/*     */     
/* 117 */     for (int i = 0; i < payFeeLst1.size(); i++) {
/* 118 */       UnemploymentPayFeeDTO dto1 = new UnemploymentPayFeeDTO();
/* 119 */       CopyIgnoreProperty.copy(payFeeLst1.get(i), dto1);
/* 120 */       Long aaz001_1 = ((UnemploymentPayFeeDTO)payFeeLst1.get(i)).getAaz001();
/*     */       
/* 122 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 123 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(aaz001_1);
/*     */ 
/*     */       
/* 126 */       dto1.setFlag("1");
/* 127 */       upfList_new.add(dto1);
/*     */     } 
/*     */     
/* 130 */     totalMonthsDTO.setPayFeeLst(list2);
/* 131 */     return totalMonthsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 138 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 140 */     Jca2 jca2 = new Jca2();
/* 141 */     CopyIgnoreProperty.copy(this.dto, jca2);
/* 142 */     sess.save(jca2);
/*     */     
/* 144 */     for (int i = 0; i < this.items.size(); i++) {
/* 145 */       Jc21 jc21 = new Jc21();
/* 146 */       Jc21Id id = new Jc21Id();
/* 147 */       id.setAaz308(((BenefitTransferDTO)this.items.get(i)).getAaz308());
/* 148 */       id.setAaz001(((BenefitTransferDTO)this.items.get(i)).getAaz001());
/* 149 */       id.setAae041(((BenefitTransferDTO)this.items.get(i)).getAae041());
/* 150 */       jc21.setAae042(((BenefitTransferDTO)this.items.get(i)).getAae042());
/* 151 */       jc21.setAjc092(((BenefitTransferDTO)this.items.get(i)).getAjc092());
/* 152 */       jc21.setEjc006(((BenefitTransferDTO)this.items.get(i)).getEjc006());
/* 153 */       jc21.setEjc013(((BenefitTransferDTO)this.items.get(i)).getEjc013());
/* 154 */       jc21.setId(id);
/* 155 */       sess.save(jc21);
/*     */     } 
/* 157 */     sess.flush();
/* 158 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitTransferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
