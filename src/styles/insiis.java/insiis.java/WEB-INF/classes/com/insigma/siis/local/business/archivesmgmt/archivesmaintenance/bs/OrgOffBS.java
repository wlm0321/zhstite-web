/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoUpdataBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTerminateRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab32;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab43;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgOffBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(OrgTerminateRegDTO dto) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*  41 */     Ab43 ab43 = new Ab43();
/*     */     try {
/*  43 */       ab43.setAaz308(bs.getAaz308(dto.getAaz002(), "AE43"));
/*  44 */     } catch (Exception e) {
/*  45 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  47 */     CopyEventBeanExtends.copy(dto, ab43);
/*  48 */     ab43.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  49 */     ab43.setAae036(HBUtil.getSysdate());
/*  50 */     ab43.setAab100("9");
/*  51 */     sess.save(ab43);
/*  52 */     saveTerminateOrgInfo(dto.getAaz001(), ab43.getAaz308());
/*     */     
/*  54 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/*  55 */     OrgArchiveregEventBS oaebs = new OrgArchiveregEventBS();
/*  56 */     OrgInsureChangeEventBS oicebs = new OrgInsureChangeEventBS();
/*  57 */     List<InsureDTO> list_dto = new ArrayList<InsureDTO>();
/*  58 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  60 */       JSONObject jObj = jList.getJSONObject(i);
/*  61 */       InsureDTO insdto = oaebs.copyInsure(jObj);
/*  62 */       list_dto.add(insdto);
/*  63 */       insdto.setAaz308(bs.getAaz308(dto.getAaz002(), "AB32"));
/*  64 */       save_ab32(insdto);
/*  65 */       insdto.setAab051("3");
/*  66 */       Ab02 ab02 = (Ab02)sess.get(Ab02.class, insdto.getAaz040());
/*  67 */       oicebs.save_ab34(ab02, insdto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTerminateOrgInfo(Long aaz001, Long aaz308) throws AppException {
/*  78 */     FindOrgInfoRtnDTO dto = new FindOrgInfoRtnDTO();
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, aaz001);
/*  81 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, aaz001);
/*  82 */     CopyEventBeanExtends.copy(ab01, dto);
/*  83 */     CopyEventBeanExtends.copy(ae10, dto);
/*  84 */     dto.setEab026("1");
/*  85 */     dto.setAaz308(aaz308);
/*  86 */     OrgInfoUpdataBS bs = new OrgInfoUpdataBS();
/*  87 */     bs.save(ab01, dto);
/*  88 */     bs.save(ae10, dto);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_ab32(InsureDTO dto) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     Ab32 ab32 = new Ab32();
/*  96 */     ab32.setAab100("9");
/*  97 */     ab32.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  98 */     ab32.setAae036(HBUtil.getSysdate());
/*  99 */     CopyEventBeanExtends.copy(dto, ab32);
/* 100 */     sess.save(ab32);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 111 */     Query query = sess.createQuery("from Ab43 a where a.aaz308=:aaz308");
/* 112 */     query.setLong("aaz308", aaz308.longValue());
/* 113 */     List<Ab43> ab43Lst = query.list();
/* 114 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, ((Ab43)ab43Lst.get(0)).getAaz001());
/* 115 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, ((Ab43)ab43Lst.get(0)).getAaz001());
/*     */     
/* 117 */     Query ae19query = sess.createQuery("from Ae19 a where a.aaz308=:aaz308");
/* 118 */     ae19query.setLong("aaz308", aaz308.longValue());
/* 119 */     List<Ae19> ae19Lst = ae19query.list();
/* 120 */     ab01 = (Ab01)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ab01, "aae122", "aae124");
/* 121 */     ae10 = (Ae10)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ae10, "aae122", "aae124");
/*     */     
/* 123 */     Ab58 ab58 = new Ab58();
/* 124 */     Query ab58query = sess.createQuery("from Ab58 a where a.aaz001=:aaz001");
/* 125 */     ab58query.setLong("aaz001", ab01.getAaz001().longValue());
/* 126 */     if (ab58query.list().size() > 0) {
/*     */       
/* 128 */       ab58 = (Ab58)ab58query.uniqueResult();
/* 129 */       ab58 = (Ab58)CopyEventBeanExtends.longitudinalsToSidelongTo(ae19Lst, ab58, "aae122", "aae124");
/* 130 */       ab58.setAab452("2");
/* 131 */       sess.update(ab58);
/*     */     } 
/* 133 */     if (ab01 != null)
/* 134 */       sess.update(ab01); 
/* 135 */     if (ae10 != null)
/* 136 */       sess.update(ae10); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgOffBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
