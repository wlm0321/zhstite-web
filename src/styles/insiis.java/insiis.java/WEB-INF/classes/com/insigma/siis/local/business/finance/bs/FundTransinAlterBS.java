/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad55DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad91DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad54;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad55;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad91;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FundTransinAlterBS extends FundTransInRegEventBS {
/*     */   private FundTransinAlterDTO fundTransinAlterDTO;
/*     */   
/*     */   public List<FundTransinAlterDTO> getAd55List() {
/*  27 */     return this.ad55List;
/*     */   } private List<FundTransinAlterDTO> ad55List;
/*     */   public void setAd55List(List<FundTransinAlterDTO> ad55List) {
/*  30 */     this.ad55List = ad55List;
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
/*     */   public List<Ad54DTO> getAd54Info(String aaa121, String sd, String ed, Double ead041, String aac003, String aae135, Double ead041new, String ead138) throws AppException {
/*  47 */     HBSession session = HBUtil.getHBSession();
/*  48 */     CommonQueryBS query = new CommonQueryBS();
/*  49 */     query.setConnection(session.connection());
/*  50 */     List<Ad54DTO> list = new ArrayList<Ad54DTO>();
/*  51 */     String hql = "select distinct a.aaz308,a.aaa121,a.ead134,a.ead041,a.ead138,a.ead014,a.ead131  from Ad54 a Left Join Ad55 b On a.aaz308=b.aaz308 where 1=1  ";
/*  52 */     if (aaa121 != null && !aaa121.equalsIgnoreCase("")) {
/*  53 */       hql = String.valueOf(hql) + " and Sbp_Public.f_Isbeingintersection('" + aaa121 + "',a.aaa121,',') =1";
/*     */     }
/*  55 */     if (sd != null && !sd.equalsIgnoreCase("")) {
/*  56 */       hql = String.valueOf(hql) + " and a.ead131>=to_date('" + sd + "','YYYY-MM-DD')";
/*     */     }
/*  58 */     if (ed != null && !ed.equalsIgnoreCase("")) {
/*  59 */       hql = String.valueOf(hql) + " and a.ead131<=to_date('" + ed + "','YYYY-MM-DD')";
/*     */     }
/*  61 */     if (ead041 != null && ead041.doubleValue() != 0.0D) {
/*  62 */       hql = String.valueOf(hql) + " and a.ead041=" + ead041;
/*     */     }
/*  64 */     if (aac003 != null && !aac003.equalsIgnoreCase("")) {
/*  65 */       hql = String.valueOf(hql) + " and b.aac003='" + aac003 + "'";
/*     */     }
/*  67 */     if (aae135 != null && !aae135.equalsIgnoreCase("")) {
/*  68 */       hql = String.valueOf(hql) + " and b.aae135='" + aae135 + "'";
/*     */     }
/*  70 */     if (ead041new != null && ead041new.doubleValue() != 0.0D) {
/*  71 */       hql = String.valueOf(hql) + " and b.ead041=" + ead041new;
/*     */     }
/*  73 */     if (ead138 != null && !ead138.equalsIgnoreCase("")) {
/*  74 */       hql = String.valueOf(hql) + " and a.ead138 like '%" + ead138 + "%'";
/*     */     }
/*  76 */     query.setQuerySQL(hql);
/*  77 */     Vector<?> vector = query.query();
/*  78 */     Iterator<?> iterator = vector.iterator();
/*  79 */     if (iterator.hasNext()) {
/*  80 */       while (iterator.hasNext()) {
/*  81 */         Ad54DTO dto = new Ad54DTO();
/*  82 */         HashMap tmp = (HashMap)iterator.next();
/*  83 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  84 */         list.add(dto);
/*     */       } 
/*     */     }
/*  87 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad55DTO> getAd55Info(Long aaz308) throws AppException {
/*  94 */     HBSession session = HBUtil.getHBSession();
/*  95 */     Query ad55Query = session.createQuery("from Ad55 a where a.aaz308=:aaz308");
/*  96 */     ad55Query.setLong("aaz308", aaz308.longValue());
/*  97 */     List<Ad55> ad55List = ad55Query.list();
/*  98 */     List<Ad55DTO> dtolst = new ArrayList<Ad55DTO>();
/*  99 */     if (ad55List.size() > 0) {
/* 100 */       for (int i = 0; i < ad55List.size(); i++) {
/* 101 */         Ad55DTO dto = new Ad55DTO();
/* 102 */         CopyIgnoreProperty.copy(ad55List.get(i), dto);
/* 103 */         dtolst.add(dto);
/*     */       } 
/*     */     }
/* 106 */     return dtolst;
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
/*     */   public List<Ad91DTO> getAd91Name(String aae140, Long aaz001, Long ead014, Long aae002, String ead131, String ead138, String aae135, String aac003) throws AppException {
/* 121 */     HBSession session = HBUtil.getHBSession();
/* 122 */     CommonQueryBS query = new CommonQueryBS();
/* 123 */     query.setConnection(session.connection());
/* 124 */     List<Ad91DTO> list = new ArrayList<Ad91DTO>();
/* 125 */     String sql = "select a.aac003,a.aae135,b.aaz308,b.ead138 from Ac01 a,Ad91 b where a.aac001=b.aac001 and b.aae140='" + aae140 + "' and b.ead014=" + ead014 + " and b.ead164='0'";
/* 126 */     if (aaz001.longValue() != 0.0D && !aaz001.toString().equalsIgnoreCase("")) {
/* 127 */       sql = String.valueOf(sql) + " and b.aaz001=" + aaz001;
/*     */     }
/* 129 */     if (aae002.longValue() != 0.0D && !aae002.toString().equalsIgnoreCase("")) {
/* 130 */       sql = String.valueOf(sql) + " and b.aae002=" + aae002;
/*     */     }
/* 132 */     if (ead131 != null && !ead131.equalsIgnoreCase("")) {
/* 133 */       sql = String.valueOf(sql) + " and To_char(b.ead131,'yyyy-mm-dd')='" + ead131 + "'";
/*     */     }
/* 135 */     if (ead138 != null && !ead138.equalsIgnoreCase("")) {
/* 136 */       sql = String.valueOf(sql) + " and b.ead138 like '%" + ead138 + "%'";
/*     */     }
/* 138 */     if (aac003 != null && !aac003.equalsIgnoreCase("")) {
/* 139 */       sql = String.valueOf(sql) + " and a.aac003 like '%" + aac003 + "%'";
/*     */     }
/* 141 */     if (aae135 != null && !aae135.equalsIgnoreCase("")) {
/* 142 */       sql = String.valueOf(sql) + " and a.aae135 like '%" + aae135 + "%'";
/*     */     }
/* 144 */     query.setQuerySQL(sql);
/* 145 */     Vector<?> vector = query.query();
/* 146 */     Iterator<?> iterator = vector.iterator();
/* 147 */     if (iterator.hasNext()) {
/* 148 */       while (iterator.hasNext()) {
/* 149 */         Ad91DTO dto = new Ad91DTO();
/* 150 */         HashMap tmp = (HashMap)iterator.next();
/* 151 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 152 */         list.add(dto);
/*     */       } 
/*     */     }
/* 155 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/* 163 */     HBSession session = HBUtil.getHBSession();
/* 164 */     Query ad54Query = session.createQuery("from Ad54 a where a.aaz308=:aaz308");
/* 165 */     ad54Query.setLong("aaz308", this.fundTransinAlterDTO.getAaz308().longValue());
/* 166 */     List<Ad54> ad54List = ad54Query.list();
/* 167 */     Ad54 ad54 = new Ad54();
/* 168 */     if (ad54List.size() > 0) {
/* 169 */       ad54 = ad54List.get(0);
/* 170 */       ad54.setEad041(this.fundTransinAlterDTO.getEad041Ad54().doubleValue());
/* 171 */       session.update(ad54);
/*     */     } 
/* 173 */     for (int i = 0; i < this.ad55List.size(); i++) {
/* 174 */       FundTransinAlterDTO dto = new FundTransinAlterDTO();
/* 175 */       dto = this.ad55List.get(i);
/* 176 */       if (dto.getEad137().longValue() == 0L) {
/* 177 */         Ad55 ad55add = new Ad55();
/* 178 */         ad55add.setEad137(Long.valueOf(HBUtil.getSequence("SQ_EAD137")));
/* 179 */         ad55add.setAaz308(this.fundTransinAlterDTO.getAaz308());
/* 180 */         ad55add.setAaa157(dto.getAaa157());
/* 181 */         ad55add.setAac003(dto.getAac003());
/* 182 */         ad55add.setAae135(dto.getAae135());
/* 183 */         ad55add.setEad041(Double.valueOf(dto.getEad041()));
/* 184 */         ad55add.setEad164("0");
/* 185 */         HBUtil.getHBSession().save(ad55add);
/* 186 */         Query ad91Query = session.createQuery("from Ad91 a where a.aaz308=:aaz308");
/* 187 */         ad91Query.setLong("aaz308", dto.getAaz308().longValue());
/* 188 */         List<Ad91> ad91list = ad91Query.list();
/* 189 */         if (ad91list.size() > 0) {
/* 190 */           Ad91 ad91 = new Ad91();
/* 191 */           ad91 = ad91list.get(0);
/* 192 */           ad91.setEad164("1");
/* 193 */           HBUtil.getHBSession().update(ad91);
/*     */         } 
/*     */       } else {
/*     */         
/* 197 */         Ad55 ad55update = new Ad55();
/* 198 */         ad55update.setEad137(dto.getEad137());
/* 199 */         ad55update.setAaz308(dto.getAaz308());
/* 200 */         ad55update.setAaa157(dto.getAaa157());
/* 201 */         ad55update.setAac003(dto.getAac003());
/* 202 */         ad55update.setAae135(dto.getAae135());
/* 203 */         ad55update.setEad041(Double.valueOf(dto.getEad041()));
/* 204 */         ad55update.setEad164(dto.getEad164());
/* 205 */         HBUtil.getHBSession().update(ad55update);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public FundTransinAlterDTO getFundTransinAlterDTO() {
/* 211 */     return this.fundTransinAlterDTO;
/*     */   }
/*     */   public void setFundTransinAlterDTO(FundTransinAlterDTO fundTransinAlterDTO) {
/* 214 */     this.fundTransinAlterDTO = fundTransinAlterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FundTransinAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
