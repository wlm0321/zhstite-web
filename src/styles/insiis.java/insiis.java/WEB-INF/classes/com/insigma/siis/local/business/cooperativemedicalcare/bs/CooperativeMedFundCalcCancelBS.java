/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac42;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class CooperativeMedFundCalcCancelBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  41 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  45 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, Long aac001, String eac132, String aae135) throws AppException {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     StringBuffer sql = new StringBuffer(" select f.eaz088,e.eac001,e.aac003,e.aae135,d.aac001, d.aaz159,d.aaz157,d.aaz289,f.eac132,a.aaz308,a.aae024   from ac45 a, aa50 b, ae02 c,ac20 d,ac01 e,acn2 f  where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002  And a.aac001 = e.aac001  And e.aac001 = f.aac001  And f.aac001 = d.aac001  And d.aae140='25'  and c.aae016 = '0'  and c.aaa121 = 'N20008' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  61 */       sql.append(" and a.aaz001=");
/*  62 */       sql.append(aaz001);
/*     */     } 
/*  64 */     if (eac132 != null && !"".equals(eac132.trim())) {
/*  65 */       sql.append(" and trim(f.eac132)='");
/*  66 */       sql.append(eac132.trim());
/*  67 */       sql.append("' ");
/*     */     } 
/*  69 */     if (aae135 != null && !"".equals(aae135.trim())) {
/*  70 */       sql.append(" and e.aae135='");
/*  71 */       sql.append(aae135.trim());
/*  72 */       sql.append("' ");
/*     */     } 
/*  74 */     sql.append(" order by f.eaz088, e.aae006");
/*     */     
/*  76 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  77 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  78 */     List<CooperativeMedFundCalcDTO> list = new ArrayList<CooperativeMedFundCalcDTO>();
/*  79 */     while (ite.hasNext()) {
/*  80 */       CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/*  81 */       Object[] obj = ite.next();
/*  82 */       if (obj[0] != null)
/*  83 */         dto.setEaz088(obj[0].toString()); 
/*  84 */       if (obj[1] != null)
/*  85 */         dto.setEac001(obj[1].toString()); 
/*  86 */       if (obj[2] != null)
/*  87 */         dto.setAac003(obj[2].toString()); 
/*  88 */       if (obj[3] != null)
/*  89 */         dto.setAae135(obj[3].toString()); 
/*  90 */       if (obj[4] != null)
/*  91 */         dto.setAac001(Long.valueOf(obj[4].toString())); 
/*  92 */       if (obj[5] != null)
/*  93 */         dto.setAaz159(Long.valueOf(obj[5].toString())); 
/*  94 */       if (obj[6] != null)
/*  95 */         dto.setAaz157(Long.valueOf(obj[6].toString())); 
/*  96 */       if (obj[7] != null)
/*  97 */         dto.setAaz289(Long.valueOf(obj[7].toString())); 
/*  98 */       if (obj[8] != null)
/*  99 */         dto.setEac132(obj[8].toString()); 
/* 100 */       if (obj[9] != null)
/* 101 */         dto.setAaz308(Long.valueOf(obj[9].toString())); 
/* 102 */       if (obj[10] != null)
/* 103 */         dto.setEaa013(Double.valueOf(obj[10].toString())); 
/* 104 */       dto.setAaz001(aaz001);
/* 105 */       list.add(dto);
/*     */     } 
/* 107 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(CooperativeMedFundCalcDTO saveDTO) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Ac45 ac45 = (Ac45)sess.load(Ac45.class, saveDTO.getAaz308_old());
/* 114 */     Ac42 ac42 = new Ac42();
/* 115 */     SysCal syscal = new SysCal();
/* 116 */     CopyIgnoreProperty.copy(ac45, ac42);
/* 117 */     ac42.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 118 */     ac42.setAae002(syscal.getOpym());
/* 119 */     ac42.setAae003(syscal.getOpym());
/* 120 */     ac42.setEac002("0");
/* 121 */     ac42.setEzd001("00");
/* 122 */     ac42.setAaa121("N20012");
/* 123 */     ac42.setEaz035(Long.valueOf(0L));
/* 124 */     ac42.setEaz058(Long.valueOf(0L));
/* 125 */     ac42.setAae058(Double.valueOf(0.0D));
/* 126 */     ac42.setAaz289(Long.valueOf(0L));
/* 127 */     ac42.setAae017("1");
/* 128 */     ac42.setAae078("0");
/* 129 */     sess.save(ac42);
/*     */     
/* 131 */     sess.delete(ac45);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\CooperativeMedFundCalcCancelBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
