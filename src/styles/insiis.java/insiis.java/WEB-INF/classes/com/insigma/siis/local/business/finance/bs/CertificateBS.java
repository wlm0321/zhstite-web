/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad42DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.CertificateDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad42;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class CertificateBS
/*     */   extends BSSupport {
/*     */   public CertificateDTO getCdto() {
/*  26 */     return this.cdto;
/*     */   } private CertificateDTO cdto;
/*     */   public void setCdto(CertificateDTO cdto) {
/*  29 */     this.cdto = cdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CertificateDTO> count(String eac064) throws AppException {
/*  39 */     HBSession session = HBUtil.getHBSession();
/*  40 */     String sql = "select a.ead004,(select d.aad006 from aa16 d where d.aaa157=b.aaa157) aaa157s,b.aaa157,sum(c.ead018) ead018,a.ead011 from ad45 a,ad12 b,ad14 c where  c.ead027=b.ead027 and a.aaa157=b.aaa157 and c.ead028 in (select f.ead028 from ad10 f where to_char(f.aae079,'yyyymm')='" + eac064 + "')  group by  b.aaa157,a.ead004,a.ead011";
/*  41 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/*  42 */     List<?> list = sQLQuery.list();
/*  43 */     List<CertificateDTO> listDTO = new ArrayList<CertificateDTO>();
/*  44 */     if (list.size() > 0) {
/*  45 */       for (int i = 0; i < list.size(); i++) {
/*  46 */         CertificateDTO dto = new CertificateDTO();
/*  47 */         CopyIgnoreProperty.copy(list.get(i), dto);
/*  48 */         dto.setEad004((String)((Object[])list.get(i))[0]);
/*  49 */         dto.setAaa157s((String)((Object[])list.get(i))[1]);
/*  50 */         dto.setAaa157((String)((Object[])list.get(i))[2]);
/*  51 */         dto.setEad018(Long.valueOf(((BigDecimal)((Object[])list.get(i))[3]).longValue()));
/*  52 */         dto.setEad011(((Character)((Object[])list.get(i))[4]).toString());
/*  53 */         listDTO.add(dto);
/*     */       } 
/*     */     }
/*  56 */     return listDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad42DTO> select(String eac064) throws AppException {
/*  65 */     HBSession session = HBUtil.getHBSession();
/*  66 */     String hql = "from Ad42 a where a.eac064='" + eac064 + "' and a.ead005='203'";
/*  67 */     Query query = session.createQuery(hql);
/*  68 */     List<?> list = query.list();
/*  69 */     List<Ad42DTO> listAd42DTO = new ArrayList<Ad42DTO>();
/*  70 */     if (list.size() > 0) {
/*  71 */       for (int i = 0; i < list.size(); i++) {
/*  72 */         Ad42DTO dto = new Ad42DTO();
/*  73 */         CopyIgnoreProperty.copy(list.get(i), dto);
/*  74 */         listAd42DTO.add(dto);
/*     */       } 
/*     */     }
/*     */     
/*  78 */     return listAd42DTO;
/*     */   }
/*     */   public void save() throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     JSONArray jList = JSONArray.fromObject(this.cdto.getAd42Data());
/*  83 */     Ad42 ad42 = new Ad42();
/*  84 */     CopyIgnoreProperty.copy(this.cdto, ad42);
/*  85 */     ad42.setEad149("0");
/*  86 */     ad42.setAae036(HBUtil.getSysdate());
/*  87 */     ad42.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */     ad42.setEaz002("0");
/*  89 */     ad42.setEad028(Long.valueOf(HBUtil.getSequence("SQ_EAD028")));
/*  90 */     ad42.setEad212(Long.valueOf(HBUtil.getSequence("SQ_EAD212")));
/*  91 */     ad42.setEad014(new Long("9"));
/*  92 */     for (int i = 0; i < jList.size(); i++) {
/*  93 */       JSONObject jObj = jList.getJSONObject(i);
/*  94 */       ad42.setEad004(jObj.getString("ead004"));
/*  95 */       ad42.setEad142(jObj.getString("ead142"));
/*  96 */       ad42.setEad144(Double.valueOf(jObj.getDouble("ead144")));
/*  97 */       ad42.setEad143(Double.valueOf(jObj.getDouble("ead143")));
/*     */     } 
/*  99 */     sess.save(ad42);
/* 100 */     sess.flush();
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 104 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 107 */     String hql = "select a.ead028,a.ead142,a.ead004,a.ead143,a.ead144,a.ead145,a.ead146,a.ead147,a.ead148,a.ead149,a.ead213,a.ead212 from Ad42 a where a.aaz308='" + aaz308 + "'";
/* 108 */     SQLQuery sQLQuery1 = session.createSQLQuery(hql);
/* 109 */     List<?> list = sQLQuery1.list();
/* 110 */     for (int i = 0; i < list.size(); i++) {
/* 111 */       Ad15 dto = new Ad15();
/* 112 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 113 */       dto.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 114 */       dto.setEad028(Long.valueOf(((BigDecimal)((Object[])list.get(i))[0]).longValue()));
/* 115 */       dto.setEad142((String)((Object[])list.get(i))[1]);
/* 116 */       dto.setEad004((String)((Object[])list.get(i))[2]);
/* 117 */       dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()));
/* 118 */       dto.setEad144(Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()));
/* 119 */       dto.setEad145((String)((Object[])list.get(i))[5]);
/* 120 */       dto.setEad146((String)((Object[])list.get(i))[6]);
/* 121 */       dto.setEad147((String)((Object[])list.get(i))[7]);
/* 122 */       dto.setEad148((String)((Object[])list.get(i))[8]);
/* 123 */       dto.setEad149("0");
/* 124 */       session.save(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 129 */       List<?> list2 = sQLQuery1.list();
/* 130 */       Ad42 ad42_get = new Ad42();
/* 131 */       CopyIgnoreProperty.copy(list2.get(i), ad42_get);
/* 132 */       Ad42 ad42 = (Ad42)session.load(Ad42.class, Long.valueOf(((BigDecimal)((Object[])list.get(i))[11]).longValue()));
/* 133 */       ad42.setEaz002("1");
/* 134 */       ad42.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 135 */       ad42.setEaz004(HBUtil.getSysdate());
/* 136 */       session.update(ad42);
/*     */     } 
/* 138 */     String hql1 = "select a.ead028,a.aaz308,sum(a.ead143) ead143,sum(a.ead144) ead144 ,a.ead149,(select b.aad006 from aa16 b,ad45 c where c.ead004='1040101' and c.aaa157=b.aaa157) ead142 from ad42 a where a.aaz308='" + aaz308 + "' group by a.ead028,a.aaz308,ead143,ead144 ,a.ead149 ";
/* 139 */     Ad15 ad15 = new Ad15();
/* 140 */     SQLQuery sQLQuery2 = session.createSQLQuery(hql1);
/* 141 */     List<?> lists = sQLQuery2.list();
/* 142 */     for (int j = 0; j < lists.size(); j++) {
/* 143 */       CopyIgnoreProperty.copy(list.get(j), ad15);
/* 144 */       ad15.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/* 145 */       ad15.setEad028(Long.valueOf(((BigDecimal)((Object[])list.get(j))[0]).longValue()));
/* 146 */       ad15.setEad142((String)((Object[])list.get(j))[5]);
/* 147 */       ad15.setEad004("1040101");
/* 148 */       ad15.setEad143(Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list.get(j))[3]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(j))[2]).doubleValue()).doubleValue()));
/* 149 */       ad15.setEad144(new Double("0.0"));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 154 */       ad15.setEad149("0");
/* 155 */       session.save(ad15);
/*     */     } 
/*     */ 
/*     */     
/* 159 */     String sql = "select a.ead028,a.ead014,a.aaz308,a.aae036,a.ead005,a.eac064,a.ead144,a.ead143  from ad42 A where a.aaz308='" + aaz308 + "'";
/* 160 */     SQLQuery sQLQuery3 = session.createSQLQuery(sql);
/* 161 */     List<?> list1 = sQLQuery3.list();
/*     */     
/* 163 */     if (list1.size() > 0) {
/* 164 */       Ad13 dto = new Ad13();
/* 165 */       CopyIgnoreProperty.copy(list1.get(0), dto);
/* 166 */       dto.setEad030(new Long("0"));
/* 167 */       dto.setAaa121("D10057");
/* 168 */       dto.setEad040("002");
/* 169 */       dto.setEad130("1");
/* 170 */       dto.setEad028(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[0]).longValue()));
/* 171 */       dto.setEad041(Double.valueOf(((BigDecimal)((Object[])list1.get(0))[6]).doubleValue()));
/*     */       
/* 173 */       dto.setEad014(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[1]).longValue()));
/* 174 */       dto.setAaz308(Long.valueOf(((BigDecimal)((Object[])list1.get(0))[2]).longValue()));
/* 175 */       dto.setEad005((String)((Object[])list1.get(0))[4]);
/*     */       
/* 177 */       String time = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/* 178 */       String datatime = time.substring(0, 10);
/* 179 */       dto.setEad131(DateUtil.stringToDate(datatime, "yyyy-MM-dd"));
/* 180 */       dto.setAae036(HBUtil.getSysdate());
/* 181 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */       session.save(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit() {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CertificateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
