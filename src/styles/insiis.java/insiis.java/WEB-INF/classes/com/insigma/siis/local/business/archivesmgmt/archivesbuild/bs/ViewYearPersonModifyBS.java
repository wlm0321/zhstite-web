/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ViewYearDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ViewYearPersonModifyBSDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class ViewYearPersonModifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Ac02> findById(Long aac001, String aae140) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     StringBuffer sql = new StringBuffer();
/*  32 */     sql.append("select t.aaz159,t.aae140,t.aae030,floor(t.aic001/12),mod(t.aic001,12),t.aac033,t.aae206,t.eac070,t.aac008,t.aab050,t.eac115 from Ac02 t ");
/*  33 */     if (!aac001.equals("")) {
/*  34 */       sql.append(" where t.aac001 = '" + aac001 + "' and t.aae140 = '" + aae140 + "'");
/*     */     }
/*  36 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  37 */     List<Ac02> queryList = sQLQuery.list();
/*  38 */     if (queryList.size() <= 0) {
/*  39 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/*  41 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac02> findAae140ById(Long aac001) throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     StringBuffer sql = new StringBuffer();
/*  48 */     sql.append("select t.aae140 from Ac02 t ");
/*  49 */     if (!aac001.equals("")) {
/*  50 */       sql.append(" where t.aac001 = '" + aac001 + "'");
/*     */     }
/*  52 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  53 */     List<Ac02> queryList = sQLQuery.list();
/*  54 */     if (queryList.size() <= 0) {
/*  55 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濋櫓绉嶏紒");
/*     */     }
/*  57 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ViewYearPersonModifyBSDTO dto) throws AppException {
/*  68 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  69 */     eventDto.setAaz002(dto.getAaz002());
/*  70 */     eventDto.setAaz309("AC05");
/*  71 */     Long aaz308 = null;
/*  72 */     List<ViewYearDTO> dtolist = new ArrayList<ViewYearDTO>();
/*  73 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  74 */     for (int i = 0; i < jList.size(); i++) {
/*     */       try {
/*  76 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  77 */       } catch (Exception e) {
/*  78 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  80 */       JSONObject jObj = jList.getJSONObject(i);
/*  81 */       boolean checked = jObj.getBoolean("check");
/*  82 */       if (checked) {
/*  83 */         ViewYearDTO yeardto = new ViewYearDTO();
/*  84 */         yeardto.setAaz308(aaz308);
/*  85 */         yeardto.setAac001(dto.getAac001());
/*  86 */         yeardto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  87 */         yeardto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*  88 */         yeardto.setAae160(jObj.getString("aae160"));
/*  89 */         Long aic0001 = Long.valueOf(jObj.getLong("aic0001"));
/*  90 */         Long aic0002 = Long.valueOf(jObj.getLong("aic0002"));
/*  91 */         Long aic001 = Long.valueOf(aic0001.longValue() * 12L + aic0002.longValue());
/*     */ 
/*     */         
/*  94 */         yeardto.setAic001(aic001);
/*  95 */         dtolist.add(yeardto);
/*     */       } 
/*     */     } 
/*  98 */     saveViewPersonInfo(dtolist);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTo(ViewYearPersonModifyBSDTO ac05dto) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Ac02 ac02 = new Ac02();
/* 107 */     ac02.setAaz159(ac05dto.getAaz159());
/* 108 */     ac02.setAaz308(ac05dto.getAaz308());
/* 109 */     ac02.setEaz132("2");
/* 110 */     sess.save(ac02);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac02 getPropertieBefore(Long aac001) throws AppException {
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     Ac02 ac02 = new Ac02();
/* 118 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001");
/* 119 */     query.setLong("aac001", aac001.longValue());
/* 120 */     List<Ac02> list = query.list();
/* 121 */     if (list.size() > 0) {
/* 122 */       ac02 = list.get(0);
/*     */     }
/* 124 */     return ac02;
/*     */   }
/*     */   
/*     */   public void saveViewPersonInfo(List<ViewYearDTO> newlist) throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     Date date = HBUtil.getSysdate();
/* 130 */     for (int i = 0; i < newlist.size(); i++) {
/*     */       
/* 132 */       ViewYearDTO newdto = newlist.get(i);
/* 133 */       Ac05 ac05 = new Ac05();
/* 134 */       ac05.setAac050("26");
/* 135 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/* 137 */       ac05.setAae035(newdto.getAae035());
/* 138 */       ac05.setAae036(date);
/* 139 */       ac05.setAae160(newdto.getAae160());
/* 140 */       ac05.setAaz159(newdto.getAaz159());
/* 141 */       ac05.setAaz308(newdto.getAaz308());
/* 142 */       sess.save(ac05);
/*     */       
/* 144 */       Ac02 ac02 = (Ac02)sess.get(Ac02.class, newdto.getAaz159());
/* 145 */       Ac02DTO ac02dto = new Ac02DTO();
/* 146 */       CopyEventBeanExtends.copy(ac02, ac02dto);
/* 147 */       CopyEventBeanExtends.copy(newdto, ac02dto);
/* 148 */       List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, ac02, ac02dto, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 158 */       if (ac24Lst.size() > 0)
/* 159 */         for (int j = 0; j < ac24Lst.size(); j++) {
/* 160 */           ((Ac24)ac24Lst.get(j)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 161 */           ((Ac24)ac24Lst.get(j)).setAaz308(newdto.getAaz308());
/* 162 */           sess.save(ac24Lst.get(j));
/* 163 */           sess.flush();
/*     */         }  
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\ViewYearPersonModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
