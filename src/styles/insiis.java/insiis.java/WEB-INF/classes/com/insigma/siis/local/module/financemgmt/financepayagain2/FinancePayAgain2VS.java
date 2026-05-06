/*     */ package WEB.com.insigma.siis.local.module.financemgmt.financepayagain2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acnh;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.module.financemgmt.financepayagain2.FinancePayAgain2DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinancePayAgain2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ad11DTO> getFinanceanteDefray(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/*  42 */     PublicDefrayal bs = new PublicDefrayal();
/*  43 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */     
/*  46 */     return list;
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
/*     */   public Long save(FinancePayAgain2DTO dto) throws AppException {
/*  62 */     Long aaz002 = null;
/*     */     try {
/*  64 */       aaz002 = BusinessLogBS.initializeBusLog("Y10014", "1");
/*  65 */     } catch (Exception e) {
/*  66 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  69 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  70 */     eventDto.setAaz002(aaz002);
/*  71 */     eventDto.setAaz309("ACNH");
/*  72 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*     */ 
/*     */     
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/*  77 */     BeanUtil.propertyCopy(dto, ad11dtos);
/*  78 */     ad11dtos.setAae117s(dto.getAae117s());
/*     */     
/*  80 */     Acnh acnh = new Acnh();
/*  81 */     acnh.setAaz308(aaz308);
/*  82 */     acnh.setEad001(dto.getEad001s());
/*  83 */     acnh.setAae008(ad11dtos.getAae008());
/*  84 */     acnh.setAae009(ad11dtos.getAae009());
/*  85 */     acnh.setAae010(ad11dtos.getAae010());
/*  86 */     acnh.setAae036(HBUtil.getSysdate());
/*  87 */     sess.save(acnh);
/*  88 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     Query query_aa50 = sess.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  99 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 100 */     List<Aa50> list_aa50 = query_aa50.list();
/* 101 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/* 103 */       Aa50 aa50 = list_aa50.get(i);
/* 104 */       if ("ACNH".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 106 */         Query query_acne = sess.createQuery("from Acnh a where a.aaz308=:aaz308");
/* 107 */         query_acne.setLong("aaz308", aa50.getAaz308().longValue());
/* 108 */         if (query_acne.list().size() < 0)
/* 109 */           throw new AppException("鑾峰彇鏀粯淇℃伅澶辫触"); 
/* 110 */         Acnh dto = (Acnh)query_acne.uniqueResult();
/* 111 */         Query query = sess.createQuery("from Ad11 a where a.ead001 in (" + dto.getEad001() + ")");
/* 112 */         List<Ad11> list = query.list();
/* 113 */         for (Ad11 ad11 : list) {
/* 114 */           ad11.setAae008(dto.getAae008());
/* 115 */           ad11.setAae009(dto.getAae009());
/* 116 */           ad11.setAae010(dto.getAae010());
/* 117 */           ad11.setAae036(HBUtil.getSysdate());
/* 118 */           ad11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 119 */           sess.update(ad11);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 126 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepayagain2\FinancePayAgain2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
