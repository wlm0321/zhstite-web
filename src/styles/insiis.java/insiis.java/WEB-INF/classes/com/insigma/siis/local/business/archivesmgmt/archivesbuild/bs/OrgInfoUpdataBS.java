/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae18;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class OrgInfoUpdataBS
/*     */   extends BSSupport
/*     */ {
/*  30 */   OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FindOrgInfoRtnDTO dto) throws AppException {
/*  36 */     if (dto.getEab034() != null && !"".equalsIgnoreCase(dto.getEab034().toString()) && 
/*  37 */       dto.getEab035() != null && !"".equalsIgnoreCase(dto.getEab035().toString())) {
/*     */       
/*  39 */       Long eab034_year = Long.valueOf(dto.getEab034().toString().substring(0, 4));
/*  40 */       Long eab034_month = Long.valueOf(dto.getEab034().toString().substring(4, 6));
/*  41 */       Long eab035_year = Long.valueOf(dto.getEab035().toString().substring(0, 4));
/*  42 */       Long eab035_month = Long.valueOf(dto.getEab035().toString().substring(4, 6));
/*  43 */       Long aab009 = Long.valueOf((eab035_year.longValue() * 12L + eab035_month.longValue() - eab034_year.longValue() * 12L - eab034_month.longValue()) / 12L);
/*  44 */       dto.setAab009(Long.valueOf(aab009.toString()));
/*     */     } else {
/*     */       
/*  47 */       dto.setAab009(Long.valueOf(0L));
/*  48 */     }  dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  49 */     dto.setAae036((new SysCal()).getSysdate());
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     List<Ab03> li_ab03 = sess.createQuery("from Ab03 where aaz312='AEA001' and aaz001=" + dto.getAaz001()).list();
/*  52 */     if (li_ab03.size() > 0) {
/*  53 */       if (dto.getAea001() != null && 
/*  54 */         !dto.getAea001().equals(((Ab03)li_ab03.get(0)).getAaz313()) && 
/*  55 */         !dto.getAea001().equals("")) {
/*  56 */         ((Ab03)li_ab03.get(0)).setAaz313(dto.getAea001());
/*  57 */         sess.update(li_ab03.get(0));
/*     */       } 
/*  59 */     } else if (dto.getAea001() != null && !dto.getAea001().equals("")) {
/*  60 */       Ab03 ab03 = new Ab03();
/*  61 */       ab03.setAaz001(dto.getAaz001());
/*  62 */       ab03.setAaz312("AEA001");
/*  63 */       ab03.setAaz313(dto.getAea001());
/*  64 */       ab03.setEab017(Long.valueOf(Long.parseLong((new StringBuilder(String.valueOf(HBUtil.getSequence("SQ_EAB017")))).toString())));
/*  65 */       sess.save(ab03);
/*     */     } 
/*     */ 
/*     */     
/*  69 */     save_OrgInfo(dto);
/*  70 */     save_ae51(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_OrgInfo(FindOrgInfoRtnDTO dto) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  80 */       dto.setAaz308(this.bs.getAaz308(dto.getAaz002(), "AE18"));
/*  81 */     } catch (Exception e) {
/*  82 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  84 */     Ae18 ae18 = new Ae18();
/*  85 */     CopyEventBeanExtends.copy(dto, ae18);
/*  86 */     ae18.setAaz308(dto.getAaz308());
/*  87 */     ae18.setAaa058("2");
/*  88 */     sess.save(ae18);
/*  89 */     if (!"".equalsIgnoreCase(dto.getTcq001()) && dto.getTcq001() != null) {
/*  90 */       Ae19 ae19 = new Ae19();
/*  91 */       ae19.setAaz019(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ019"))));
/*  92 */       ae19.setAae121("缁熺鍐呭");
/*  93 */       ae19.setAae122("tcq001");
/*  94 */       Query query_ab03 = sess.createQuery("from Ab03 where aaz001=:aaz001 and aaz312='tcq001'");
/*  95 */       query_ab03.setLong("aaz001", dto.getAaz001().longValue());
/*  96 */       if (query_ab03.list().size() > 0) {
/*  97 */         Ab03 ab03 = query_ab03.list().get(0);
/*  98 */         if (!ab03.getAaz313().equalsIgnoreCase(dto.getTcq001())) {
/*  99 */           ae19.setAae123(ab03.getAaz313());
/*     */         }
/*     */       } else {
/* 102 */         ae19.setAae123("0");
/*     */       } 
/* 104 */       ae19.setAae124(dto.getTcq001());
/* 105 */       ae19.setAaz308(dto.getAaz308());
/* 106 */       ae19.setEae001("AB03");
/* 107 */       sess.save(ae19);
/*     */     } 
/*     */     
/* 110 */     Query query_ab58 = sess.createQuery("from Ab58 where aaz001=:aaz001");
/* 111 */     query_ab58.setLong("aaz001", dto.getAaz001().longValue());
/* 112 */     if (query_ab58.list().size() > 0) {
/* 113 */       Ab58 ab58 = query_ab58.list().get(0);
/* 114 */       dto.setAab038("4");
/* 115 */       dto.setAab452(ab58.getAab452());
/* 116 */       dto.setAaz306(ab58.getAaz306().toString());
/* 117 */       dto.setAaz198(null);
/* 118 */       if (dto.getAab036() != null) {
/* 119 */         dto.setAab036(dto.getAab036().replace("-", ""));
/*     */       }
/*     */       
/* 122 */       save(ab58, dto);
/*     */     } 
/*     */     
/* 125 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, dto.getAaz001());
/* 126 */     save(ab01, dto);
/* 127 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, dto.getAaz001());
/* 128 */     save(ae10, dto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_ae51(FindOrgInfoRtnDTO dto) throws AppException {
/* 134 */     SaveOrgInsDTO soidto = new SaveOrgInsDTO();
/* 135 */     CopyEventBeanExtends.copy(dto, soidto);
/* 136 */     this.bs.save_Bank(soidto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <objecttype> void save(objecttype object, FindOrgInfoRtnDTO dto) throws AppException {
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     List<Ae19> ae19Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, object, dto, Ae19.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     if (ae19Lst.size() > 0) {
/*     */       
/* 155 */       for (int i = 0; i < ae19Lst.size(); i++) {
/* 156 */         ((Ae19)ae19Lst.get(i)).setAaz308(dto.getAaz308());
/* 157 */         ((Ae19)ae19Lst.get(i)).setAaz019(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ019"))));
/* 158 */         sess.save(ae19Lst.get(i));
/*     */       } 
/*     */     } else {
/*     */       
/* 162 */       throw new AppException("娌℃湁鍙洿鏂扮殑淇℃伅");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/* 170 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 173 */     Query query = sess.createQuery("from Ae18 a where a.aaz308=:aaz308");
/* 174 */     query.setLong("aaz308", aaz308.longValue());
/* 175 */     List<Ae18> ae18Lst = query.list();
/* 176 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, ((Ae18)ae18Lst.get(0)).getAaz001());
/* 177 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, ((Ae18)ae18Lst.get(0)).getAaz001());
/*     */     
/* 179 */     Query ae19query = sess.createQuery("from Ae19 a where a.aaz308=:aaz308");
/* 180 */     ae19query.setLong("aaz308", aaz308.longValue());
/* 181 */     List<Ae19> ae19Lst = ae19query.list();
/* 182 */     ab01 = (Ab01)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ab01, "aae122", "aae124");
/* 183 */     ae10 = (Ae10)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ae10, "aae122", "aae124");
/*     */     
/* 185 */     Ab58 ab58 = new Ab58();
/* 186 */     Query ab58query = sess.createQuery("from Ab58 a where a.aaz001=:aaz001");
/* 187 */     ab58query.setLong("aaz001", ab01.getAaz001().longValue());
/* 188 */     if (ab58query.list().size() > 0) {
/* 189 */       ab58 = (Ab58)ab58query.uniqueResult();
/* 190 */       ab58 = (Ab58)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ab58, "aae122", "aae124");
/* 191 */       sess.update(ab58);
/*     */     } else {
/*     */       
/* 194 */       CopyIgnoreProperty.copy(ab01, ab58);
/* 195 */       CopyIgnoreProperty.copy(ae10, ab58);
/* 196 */       ab58 = (Ab58)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ab58, "aae122", "aae124");
/* 197 */       if (!"".equalsIgnoreCase(ab58.getAab002()) && ab58.getAab002() != null) {
/*     */ 
/*     */ 
/*     */         
/* 201 */         ab58.setAaz306(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ306"))));
/* 202 */         ab58.setAaz198(null);
/* 203 */         ab58.setAab452("1");
/* 204 */         ab58.setAab038(Long.valueOf(Long.parseLong("4")));
/* 205 */         sess.save(ab58);
/*     */       } 
/*     */     } 
/*     */     
/* 209 */     for (int i = 0; i < ae19Lst.size(); i++) {
/*     */       
/* 211 */       if ("tcq001".equalsIgnoreCase(((Ae19)ae19Lst.get(i)).getAae122())) {
/*     */         
/* 213 */         Ab03 ab03 = new Ab03();
/* 214 */         if ("0".equalsIgnoreCase(((Ae19)ae19Lst.get(i)).getAae123())) {
/* 215 */           ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 216 */           ab03.setAaz001(ab01.getAaz001());
/* 217 */           ab03.setAaz312("tcq001");
/*     */         } else {
/*     */           
/* 220 */           Query query_ab03 = sess.createQuery("from Ab03 where aaz001=:aaz001 and aaz312='tcq001'");
/* 221 */           query_ab03.setLong("aaz001", ab01.getAaz001().longValue());
/* 222 */           ab03 = (Ab03)query_ab03.uniqueResult();
/*     */         } 
/* 224 */         ab03.setAaz313(((Ae19)ae19Lst.get(i)).getAae124());
/* 225 */         sess.saveOrUpdate(ab03);
/*     */       } 
/*     */     } 
/* 228 */     if (ab01 != null)
/* 229 */       sess.update(ab01); 
/* 230 */     if (ae10 != null) {
/* 231 */       sess.update(ae10);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void UpdateBankInfo(List<Ae51> list_ae51) throws AppException {
/* 241 */     HBSession sess = HBUtil.getHBSession();
/* 242 */     for (int i = 0; i < list_ae51.size(); i++) {
/*     */       
/* 244 */       Ae51 ae51 = list_ae51.get(i);
/* 245 */       Ae52 ae52 = new Ae52();
/* 246 */       CopyEventBeanExtends.copy(ae51, ae52);
/* 247 */       if ("1".equalsIgnoreCase(ae51.getEaz132()))
/* 248 */         sess.save(ae52); 
/* 249 */       if ("2".equalsIgnoreCase(ae51.getEaz132()))
/* 250 */         sess.update(ae52); 
/* 251 */       if ("3".equalsIgnoreCase(ae51.getEaz132()))
/* 252 */         sess.delete(ae52); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgInfoUpdataBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
