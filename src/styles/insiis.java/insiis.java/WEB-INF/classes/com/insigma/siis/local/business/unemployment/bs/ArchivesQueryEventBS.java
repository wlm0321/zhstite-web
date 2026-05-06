/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc22;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class ArchivesQueryEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   ArchivesQueryDTO archivesQueryDTO;
/*     */   
/*     */   public Long retriveAac001(String ejc001) throws AppException {
/*  29 */     Query query = HBUtil.getHBSession().createQuery("select a.aac001 from Ac01 a,Jc20 b where a.aac001=b.aac001 and b.ejc001=:ejc001").setString("ejc001", ejc001);
/*  30 */     if (query.list().isEmpty()) {
/*  31 */       throw new AppException("璇ュけ涓氳瘉涓嶅瓨鍦?);
/*     */     }
/*  33 */     Long aac001 = query.list().get(0);
/*  34 */     return aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchivesQueryDTO retrieveArchives(Long aac001) throws AppException {
/*  45 */     this.archivesQueryDTO = new ArchivesQueryDTO();
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  48 */     Query jc20Query = sess.createQuery("from Jc20 t where t.aac001=:aac001");
/*  49 */     jc20Query.setLong("aac001", aac001.longValue());
/*  50 */     if (!jc20Query.list().isEmpty()) {
/*  51 */       Jc20 jc20 = jc20Query.list().get(0);
/*  52 */       BeanUtil.propertyCopy(jc20, this.archivesQueryDTO);
/*     */     } 
/*     */     
/*  55 */     Query jc10Query = sess.createQuery("from Jc10 t where t.aac001=:aac001");
/*  56 */     jc10Query.setLong("aac001", aac001.longValue());
/*  57 */     if (!jc10Query.list().isEmpty()) {
/*  58 */       Jc10 jc10 = jc10Query.list().get(0);
/*  59 */       BeanUtil.propertyCopy(jc10, this.archivesQueryDTO);
/*     */     } 
/*     */     
/*  62 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003=:eae003");
/*  63 */     ac60Query.setLong("aac001", aac001.longValue());
/*  64 */     ac60Query.setString("eae003", "50");
/*  65 */     Ac60 ac60 = new Ac60();
/*  66 */     if (!ac60Query.list().isEmpty()) {
/*  67 */       ac60 = ac60Query.list().get(0);
/*  68 */       BeanUtil.propertyCopy(ac60, this.archivesQueryDTO);
/*  69 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, ac60.getAaz001());
/*  70 */       this.archivesQueryDTO.setAab001(ab01.getAab001());
/*     */     } 
/*     */     
/*  73 */     this.archivesQueryDTO.setAjc151(Double.valueOf(0.0D));
/*  74 */     this.archivesQueryDTO.setAjc076(Double.valueOf(0.0D));
/*     */     
/*  76 */     Query ac61Query = sess.createQuery("from Ac61 t where t.aac001=:aac001 and t.aaa036 like '50%'");
/*  77 */     ac61Query.setLong("aac001", aac001.longValue());
/*  78 */     List<Ac61> list = ac61Query.list();
/*     */     
/*  80 */     if (!list.isEmpty()) {
/*  81 */       for (Ac61 ac61 : list) {
/*  82 */         if (ac61.getAaa036().equals("500001")) {
/*  83 */           this.archivesQueryDTO.setAjc151(ac61.getAae019()); continue;
/*  84 */         }  if (ac61.getAaa036().equals("500002")) {
/*  85 */           this.archivesQueryDTO.setAjc076(ac61.getAae019());
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  90 */     return this.archivesQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001) throws AppException {
/*  99 */     Query query = HBUtil.getHBSession().createQuery("select t.aae002,t.aae145,m.eac064,m.aaa036,m.aae019,x.aaa037 from Ac82 t,Ac83 m,Aa17 x where t.eae003='50' and t.aac001=:aac001 and t.eaz047=m.eaz047 and m.aaa036=x.aaa036 order by t.aae002,t.aae145,m.eac064,m.aaa036");
/* 100 */     query.setLong("aac001", aac001.longValue());
/* 101 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 102 */     if (!query.list().isEmpty()) {
/* 103 */       List<?> list = query.list();
/* 104 */       for (int i = 0; i < list.size(); i++) {
/* 105 */         HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 106 */         historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 107 */         historyPayInfoDTO.setAae145(String.valueOf(((Object[])list.get(i))[1]));
/* 108 */         historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/* 109 */         historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[3]));
/* 110 */         historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[5]));
/* 111 */         historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 112 */         hisPayInfoLst.add(historyPayInfoDTO);
/*     */       } 
/*     */     } 
/*     */     
/* 116 */     return hisPayInfoLst;
/*     */   }
/*     */   
/*     */   public List<UnemploymentRegDTO> retrieveRegInfo(Long aac001) throws AppException {
/* 120 */     List<UnemploymentRegDTO> regLst = new ArrayList<UnemploymentRegDTO>();
/* 121 */     Query query = HBUtil.getHBSession().createQuery("from Jc20 t where  t.aac001=:aac001 order by t.ajc090");
/* 122 */     query.setLong("aac001", aac001.longValue());
/* 123 */     if (!query.list().isEmpty()) {
/* 124 */       List<Jc20> jc20Lst = query.list();
/* 125 */       for (int i = 0; i < jc20Lst.size(); i++) {
/* 126 */         UnemploymentRegDTO unemploymentRegDTO = new UnemploymentRegDTO();
/* 127 */         BeanUtil.propertyCopy(jc20Lst.get(i), unemploymentRegDTO);
/* 128 */         regLst.add(unemploymentRegDTO);
/*     */       } 
/*     */     } 
/* 131 */     return regLst;
/*     */   }
/*     */   
/*     */   public List<UnemploymentBenefitDTO> retriveConfirmInfo(Long aac001) throws AppException {
/* 135 */     List<UnemploymentBenefitDTO> benefitLst = new ArrayList<UnemploymentBenefitDTO>();
/* 136 */     Query query = HBUtil.getHBSession().createQuery("from Jc22 t where  t.aac001=:aac001 order by t.eae007");
/* 137 */     query.setLong("aac001", aac001.longValue());
/* 138 */     if (!query.list().isEmpty()) {
/* 139 */       List<Jc22> jc22Lst = query.list();
/* 140 */       for (int i = 0; i < jc22Lst.size(); i++) {
/* 141 */         UnemploymentBenefitDTO unemploymentBenefitDTO = new UnemploymentBenefitDTO();
/* 142 */         BeanUtil.propertyCopy(jc22Lst.get(i), unemploymentBenefitDTO);
/* 143 */         Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, unemploymentBenefitDTO.getAaz001());
/* 144 */         unemploymentBenefitDTO.setAab001(ab01.getAab001());
/* 145 */         benefitLst.add(unemploymentBenefitDTO);
/*     */       } 
/*     */     } 
/* 148 */     return benefitLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\ArchivesQueryEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
